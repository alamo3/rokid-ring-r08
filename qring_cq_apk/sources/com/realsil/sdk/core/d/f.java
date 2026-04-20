package com.realsil.sdk.core.d;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelUuid;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.bluetooth.BluetoothProfileManager;
import com.realsil.sdk.core.bluetooth.compat.BluetoothAdapterCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothDeviceCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothUuidCompat;
import com.realsil.sdk.core.bluetooth.scanner.ExtendedBluetoothDevice;
import com.realsil.sdk.core.bluetooth.scanner.ScannerCallback;
import com.realsil.sdk.core.bluetooth.scanner.ScannerParams;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.compat.RtkContextCompat;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.StringUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final int STATE_DISCOVERY_FINISHED = 3;
    public static final int STATE_DISCOVERY_STARTED = 2;
    public static final int STATE_DISCOVERY_START_PROCESS = 1;
    public static final int STATE_IDLE = 0;
    public static final ParcelUuid s = ParcelUuid.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");
    public Context d;
    public ScannerParams e;
    public ScannerCallback f;
    public HandlerThread g;
    public Handler h;
    public BluetoothAdapter i;
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;
    public int j = 0;
    public boolean k = false;
    public long l = 0;
    public final ConcurrentHashMap m = new ConcurrentHashMap();
    public final b n = new b(this);
    public final c o = new c(this);
    public final d p = new d(this);
    public boolean q = false;
    public final e r = new e(this);

    public boolean a() {
        if (this.k) {
            ZLogger.w("please call ScannerPresenter.onDestroy() method first");
            return false;
        }
        this.a = RtkCore.DEBUG;
        this.b = RtkCore.VDBG;
        this.c = RtkCore.TDBG;
        this.i = BluetoothAdapterCompat.getBluetoothAdapter(this.d);
        if (this.e == null) {
            ZLogger.v(this.b, "create new ScannerParams");
            this.e = new ScannerParams();
        }
        if (this.h == null) {
            HandlerThread handlerThread = new HandlerThread("ScannerPresenter");
            this.g = handlerThread;
            handlerThread.start();
            this.h = new Handler(this.g.getLooper());
        }
        if (this.f == null) {
            ZLogger.v(this.b, "callback is null");
        }
        RtkContextCompat.registerReceiver(this.d, this.n, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        this.k = true;
        ZLogger.v(this.a, "scan presenter initialized");
        return true;
    }

    public abstract boolean a(BluetoothDevice bluetoothDevice);

    public abstract boolean b();

    public BluetoothDevice getPairedDevice(String str) {
        BluetoothAdapter bluetoothAdapter;
        if (StringUtils.isEmpty(str) || (bluetoothAdapter = this.i) == null) {
            return null;
        }
        for (BluetoothDevice bluetoothDevice : bluetoothAdapter.getBondedDevices()) {
            if (str.equals(bluetoothDevice.getAddress())) {
                return bluetoothDevice;
            }
        }
        return null;
    }

    public List getPairedDevices() {
        ArrayList arrayList = new ArrayList();
        if (this.i != null) {
            if (!this.e.isReusePairedDeviceEnabled()) {
                ZLogger.v(this.a, "don't reuse paired device");
                return arrayList;
            }
            for (BluetoothDevice bluetoothDevice : this.i.getBondedDevices()) {
                if (a(bluetoothDevice, ExtendedBluetoothDevice.NO_RSSI)) {
                    arrayList.add(new ExtendedBluetoothDevice(bluetoothDevice, bluetoothDevice.getName(), ExtendedBluetoothDevice.NO_RSSI, bluetoothDevice.getBondState() == 12, false));
                }
            }
        }
        return arrayList;
    }

    public List getPairedDevicesByProfile(int i) {
        if (i != 1) {
            return getPairedDevices();
        }
        ParcelUuid[] parcelUuidArr = BluetoothUuidCompat.HEADSET_PROFILE_UUIDS;
        ArrayList arrayList = new ArrayList();
        BluetoothAdapter bluetoothAdapter = this.i;
        if (bluetoothAdapter != null) {
            for (BluetoothDevice bluetoothDevice : bluetoothAdapter.getBondedDevices()) {
                if (BluetoothUuidCompat.containsAnyUuid(bluetoothDevice.getUuids(), parcelUuidArr)) {
                    boolean zIsConnected = BluetoothDeviceCompat.isConnected(bluetoothDevice);
                    arrayList.add(new ExtendedBluetoothDevice(bluetoothDevice, bluetoothDevice.getName(), ExtendedBluetoothDevice.NO_RSSI, bluetoothDevice.getBondState() == 12, zIsConnected ? zIsConnected : BluetoothProfileManager.getInstance().getConnectionState(1, bluetoothDevice) == 2 || BluetoothProfileManager.getInstance().getConnectionState(2, bluetoothDevice) == 2));
                }
            }
        }
        return arrayList;
    }

    public boolean isBluetoothEnabled() {
        BluetoothAdapter bluetoothAdapter = this.i;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public abstract boolean isScanning();

    public void onDestroy() {
        ZLogger.d(this.a, "onDestroy");
        Context context = this.d;
        if (context != null) {
            try {
                context.unregisterReceiver(this.n);
            } catch (Exception unused) {
            }
        }
        this.f = null;
        stopScan();
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.h = null;
        }
        HandlerThread handlerThread = this.g;
        if (handlerThread != null) {
            handlerThread.quit();
            this.g = null;
        }
        this.k = false;
        ZLogger.v("scan presenter destroyed");
    }

    public synchronized boolean startScan() {
        if (!this.k) {
            ZLogger.w("presenter not initialized");
            return false;
        }
        if (!isBluetoothEnabled()) {
            ZLogger.w("Bluetooth not enabled, ignore scan process.");
            return false;
        }
        int i = this.j;
        if (i != 1 && i != 2) {
            a(1);
            Handler handler = this.h;
            if (handler != null) {
                handler.removeCallbacks(this.p);
                this.h.removeCallbacks(this.o);
                this.h.removeCallbacks(this.r);
            }
            this.l = 0L;
            ScannerParams scannerParams = this.e;
            if (scannerParams != null) {
                this.q = scannerParams.isAutoDiscovery();
            } else {
                this.q = false;
            }
            if (this.a) {
                ZLogger.v(this.e.toString());
            }
            this.m.clear();
            if (!startScanImpl()) {
                ZLogger.v("scanLeDevice failed");
                stopScan();
                return false;
            }
            if (this.h != null) {
                if (this.c) {
                    Locale locale = Locale.US;
                    ZLogger.v("wait to check scan period(30000)");
                }
                this.h.removeCallbacks(this.o);
                this.h.postDelayed(this.o, 30000L);
            } else {
                ZLogger.v(this.c, "mHandler == null");
            }
            return true;
        }
        ZLogger.w(this.a, "scan procedure is already started.");
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis < this.l) {
            this.l = 0L;
        }
        if (timeInMillis - this.l > 30000) {
            Locale locale2 = Locale.US;
            ZLogger.d("exceed 30000 ms , no scan response received since last time");
            b();
        } else if (this.h != null) {
            if (this.c) {
                Locale locale3 = Locale.US;
                ZLogger.v("wait to check scan period(30000)");
            }
            this.h.removeCallbacks(this.o);
            this.h.postDelayed(this.o, 30000L);
        } else {
            ZLogger.v(this.c, "mHandler == null");
        }
        return true;
    }

    public abstract boolean startScanImpl();

    public abstract boolean stopScan();

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List getPairedDevices(int r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.bluetooth.BluetoothAdapter r1 = r10.i
            if (r1 != 0) goto Lb
            goto L99
        Lb:
            java.util.Set r1 = r1.getBondedDevices()
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L99
            java.lang.Object r2 = r1.next()
            r4 = r2
            android.bluetooth.BluetoothDevice r4 = (android.bluetooth.BluetoothDevice) r4
            android.bluetooth.BluetoothClass r2 = r4.getBluetoothClass()
            int r2 = r2.getMajorDeviceClass()
            r3 = 1024(0x400, float:1.435E-42)
            r5 = 0
            if (r2 == r11) goto L3a
            if (r3 != r11) goto L13
            android.bluetooth.BluetoothClass r2 = r4.getBluetoothClass()
            boolean r2 = com.realsil.sdk.core.bluetooth.compat.BluetoothClassCompat.doesClassMatch(r2, r5, r5)
            if (r2 != 0) goto L3a
            goto L13
        L3a:
            r2 = 1
            if (r3 != r11) goto L78
            com.realsil.sdk.core.bluetooth.BluetoothProfileManager r3 = com.realsil.sdk.core.bluetooth.BluetoothProfileManager.getInstance()
            int r3 = r3.getConnectionState(r2, r4)
            com.realsil.sdk.core.bluetooth.BluetoothProfileManager r6 = com.realsil.sdk.core.bluetooth.BluetoothProfileManager.getInstance()
            r7 = 2
            int r6 = r6.getConnectionState(r7, r4)
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r8 = r4.getAddress()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r8)
            java.lang.String r8 = ", hfpState= "
            r9.append(r8)
            r9.append(r3)
            java.lang.String r8 = ",a2dpState= "
            r9.append(r8)
            r9.append(r6)
            java.lang.String r8 = r9.toString()
            com.realsil.sdk.core.logger.ZLogger.v(r8)
            if (r7 == r3) goto L7a
            if (r7 != r6) goto L78
            goto L7a
        L78:
            r8 = r5
            goto L7b
        L7a:
            r8 = r2
        L7b:
            com.realsil.sdk.core.bluetooth.scanner.ExtendedBluetoothDevice r9 = new com.realsil.sdk.core.bluetooth.scanner.ExtendedBluetoothDevice
            java.lang.String r6 = r4.getName()
            int r3 = r4.getBondState()
            r7 = 12
            if (r3 != r7) goto L8b
            r7 = r2
            goto L8c
        L8b:
            r7 = r5
        L8c:
            r2 = -1000(0xfffffffffffffc18, float:NaN)
            r3 = r9
            r5 = r6
            r6 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            r0.add(r9)
            goto L13
        L99:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.core.d.f.getPairedDevices(int):java.util.List");
    }

    public final void a(int i) {
        int i2 = this.j;
        if (i2 != i) {
            if (this.a) {
                ZLogger.d(String.format(Locale.US, "ScanState 0x%02X >> 0x%02X", Integer.valueOf(i2), Integer.valueOf(i)));
            }
            this.j = i;
            ScannerCallback scannerCallback = this.f;
            if (scannerCallback != null) {
                scannerCallback.onScanStateChanged(i);
            } else {
                ZLogger.v(this.b, "no callback registered");
            }
        }
        int i3 = this.j;
        if (i3 == 0 || i3 == 3) {
            Handler handler = this.h;
            if (handler != null) {
                handler.removeCallbacks(this.p);
                this.h.removeCallbacks(this.o);
                this.h.removeCallbacks(this.r);
            }
            boolean z = this.q;
            if (z) {
                if (this.h != null) {
                    ZLogger.v(this.a, "wait to start auto scan");
                    this.h.postDelayed(this.r, this.e.getAutoScanDelay());
                    return;
                }
                return;
            }
            if (this.b) {
                ZLogger.v("continousScanEnabled=" + z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009b, code lost:
    
        if (r4.e.isNameNullable() == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.bluetooth.BluetoothDevice r5, int r6) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.core.d.f.a(android.bluetooth.BluetoothDevice, int):boolean");
    }

    public final void a(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        this.l = Calendar.getInstance().getTimeInMillis();
        int i2 = this.j;
        if (i2 == 1) {
            a(2);
        } else if (i2 != 2) {
            ZLogger.v(String.format("stop to calibration state: 0x%04X", Integer.valueOf(i2)));
            b();
            return;
        }
        if (bluetoothDevice == null) {
            ZLogger.d("ignore, device is null");
            return;
        }
        String address = bluetoothDevice.getAddress();
        ExtendedBluetoothDevice extendedBluetoothDevice = new ExtendedBluetoothDevice(bluetoothDevice, bluetoothDevice.getName(), i, bluetoothDevice.getBondState() == 12, false, bArr);
        if (this.e.isDuplicateCheckEnabled() && this.m.containsKey(address)) {
            if (!this.e.isExpirationCheckEnabled()) {
                this.m.put(address, extendedBluetoothDevice);
                ZLogger.v(this.b, "ignore duplicate device:" + BluetoothHelper.formatAddress(address, true));
                return;
            }
            ExtendedBluetoothDevice extendedBluetoothDevice2 = (ExtendedBluetoothDevice) this.m.get(address);
            if (extendedBluetoothDevice2 != null && !extendedBluetoothDevice2.isUpdateExpired(10000L)) {
                this.m.put(address, extendedBluetoothDevice);
                ZLogger.v("ignore not expired device:" + address);
                return;
            }
        }
        if (a(bluetoothDevice, i)) {
            this.m.put(address, extendedBluetoothDevice);
            if (this.b) {
                ZLogger.v("notifyNewDeviceFound: " + BluetoothHelper.dumpBluetoothDevice(extendedBluetoothDevice.device));
            }
            ScannerCallback scannerCallback = this.f;
            if (scannerCallback != null) {
                scannerCallback.onNewDevice(extendedBluetoothDevice);
            } else {
                ZLogger.v(this.b, "no callback registered");
            }
            if (this.e.getScanMechanism() == 1) {
                ZLogger.d("SCAN_MECHANISM_FILTER_ONE > scanDevice(false)");
                b();
            }
        }
    }
}
