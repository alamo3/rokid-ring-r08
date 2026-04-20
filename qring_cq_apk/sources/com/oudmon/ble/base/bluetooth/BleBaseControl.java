package com.oudmon.ble.base.bluetooth;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.queue.BleThreadManager;
import com.oudmon.ble.base.communication.Constants;
import com.oudmon.ble.base.scan.BleScannerCompat;
import com.oudmon.ble.base.scan.BleScannerHelper;
import com.oudmon.ble.base.scan.OnTheScanResult;
import com.oudmon.ble.base.util.AppUtil;
import com.oudmon.ble.base.util.LogToFile;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class BleBaseControl {
    public static BleBaseControl x;
    public Context a;
    public BluetoothAdapter b;
    public String d;
    public volatile boolean e;
    public volatile boolean f;
    public IBleListener m;
    public BluetoothDevice s;
    public final Object c = new Object();
    public Map g = new HashMap();
    public boolean h = true;
    public int i = 10;
    public int j = 6;
    public AtomicInteger k = new AtomicInteger(0);
    public AtomicInteger l = new AtomicInteger(0);
    public Handler n = new Handler(Looper.getMainLooper());
    public boolean o = false;
    public HashMap p = new HashMap();
    public SystemProxyTimeoutRunnable q = new SystemProxyTimeoutRunnable();
    public Boolean r = Boolean.FALSE;
    public BluetoothGattCallback t = new BluetoothGattCallback() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.1
        private void reconnectFromStateChangeNoAutoConnect() {
            BleBaseControl.this.n.postDelayed(new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.1.2
                @Override // java.lang.Runnable
                public void run() {
                    BleBaseControl.this.reconnectDevice();
                }
            }, 2000L);
        }

        public void disconnectDeviceNotClose(String str) {
            final BluetoothGatt bluetoothGatt;
            try {
                BleBaseControl.this.f = false;
                BleBaseControl.this.e = false;
                XLog.i(str + "  gatt map size:" + BleBaseControl.this.g.size());
                if (!BleBaseControl.this.g.containsKey(str) || (bluetoothGatt = (BluetoothGatt) BleBaseControl.this.g.get(str)) == null) {
                    return;
                }
                XLog.i("gatt disconnect it");
                bluetoothGatt.disconnect();
                BleBaseControl.this.n.postDelayed(new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BleBaseControl.this.refreshDeviceCache(bluetoothGatt);
                    }
                }, 500L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) throws Throwable {
            XLog.i("w->a：" + DataTransferUtils.getHexString(bluetoothGattCharacteristic.getValue()));
            LogToFile.getInstance().wtfNotify(DataTransferUtils.getHexString(bluetoothGattCharacteristic.getValue()));
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.bleCharacteristicChanged(bluetoothGatt.getDevice().getAddress(), bluetoothGattCharacteristic.getUuid().toString(), bluetoothGattCharacteristic.getValue());
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.bleCharacteristicRead(bluetoothGatt.getDevice().getAddress(), bluetoothGattCharacteristic.getUuid().toString(), i, bluetoothGattCharacteristic.getValue());
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) throws Throwable {
            XLog.i("a->w：" + DataTransferUtils.getHexString(bluetoothGattCharacteristic.getValue()));
            LogToFile.getInstance().wtfWrite(DataTransferUtils.getHexString(bluetoothGattCharacteristic.getValue()));
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.bleCharacteristicWrite(bluetoothGatt.getDevice().getAddress(), bluetoothGattCharacteristic.getUuid().toString(), i, bluetoothGattCharacteristic.getValue());
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            XLog.e("onConnectionStateChange-->status = [" + i + "], newState = [" + i2 + "]");
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.bleStatus(i, i2);
            }
            String address = bluetoothGatt.getDevice().getAddress();
            BleBaseControl.this.s = bluetoothGatt.getDevice();
            BleBaseControl.this.n.removeCallbacks(BleBaseControl.this.u);
            BleBaseControl.this.n.removeCallbacks(BleBaseControl.this.v);
            BleThreadManager.getInstance().clean();
            if (i != 0) {
                BleBaseControl.this.notifyMyAll();
                BleBaseControl.this.e = false;
                try {
                    if (!BleBaseControl.this.r.booleanValue()) {
                        BleBaseControl.this.unBondedDevice(address);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (BleBaseControl.this.m != null) {
                    BleBaseControl.this.m.bleGattDisconnect(bluetoothGatt.getDevice());
                }
                BleBaseControl.this.disconnectDevice(address);
                BleBaseControl.this.l.incrementAndGet();
                reconnectFromStateChangeNoAutoConnect();
                return;
            }
            if (i2 != 2) {
                if (i2 == 0) {
                    BleBaseControl.this.e = false;
                    BleBaseControl.this.notifyMyAll();
                    BleBaseControl.this.disconnectDevice(address);
                    BleBaseControl.this.reconnectDevice();
                    if (BleBaseControl.this.m != null) {
                        BleBaseControl.this.m.bleGattDisconnect(bluetoothGatt.getDevice());
                        return;
                    }
                    return;
                }
                return;
            }
            BleBaseControl.this.p.clear();
            BleBaseControl.this.n.removeCallbacks(BleBaseControl.this.w);
            BleBaseControl.this.waitFor(500L);
            if (bluetoothGatt.discoverServices()) {
                BleBaseControl.this.n.removeCallbacks(BleBaseControl.this.u);
                BleBaseControl.this.n.postDelayed(BleBaseControl.this.u, 40000L);
            } else {
                BleBaseControl.this.waitFor(1000L);
                boolean zDiscoverServices = bluetoothGatt.discoverServices();
                XLog.i("-------1---" + zDiscoverServices);
                if (!zDiscoverServices) {
                    BleBaseControl.this.disconnectDevice(address);
                    return;
                }
            }
            BleBaseControl.this.k.getAndSet(0);
            BleBaseControl.this.l.getAndSet(0);
            BleBaseControl.this.e = true;
            BleBaseControl.this.o = false;
            BleBaseControl.this.n.removeCallbacks(BleBaseControl.this.w);
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.bleGattConnected(bluetoothGatt.getDevice());
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            }
            if (i == 0) {
                BleBaseControl.this.checkIsNotifyConfigAndRegisterCallback(bluetoothGattDescriptor, bluetoothGatt);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onMtuChanged(bluetoothGatt, i, i2);
            XLog.i(i + "");
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.onReadRemoteRssi(bluetoothGatt, i, i2);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            String address = bluetoothGatt.getDevice().getAddress();
            BleBaseControl.this.n.removeCallbacks(BleBaseControl.this.u);
            if (i != 0) {
                BleBaseControl.this.disconnectDevice(address);
                return;
            }
            Iterator<BluetoothGattService> it = bluetoothGatt.getServices().iterator();
            while (it.hasNext()) {
                XLog.i("servicesUUID:" + it.next().getUuid().toString());
            }
            BleBaseControl.this.f = false;
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.bleServiceDiscovered(i, address);
            }
        }
    };
    public Runnable u = new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.4
        @Override // java.lang.Runnable
        public void run() {
            BleBaseControl bleBaseControl = BleBaseControl.this;
            bleBaseControl.disconnectDevice(bleBaseControl.d);
        }
    };
    public Runnable v = new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.6
        @Override // java.lang.Runnable
        public void run() {
            BleBaseControl.this.e = false;
            BleBaseControl.this.f = false;
            XLog.i("没有收到系统回调，直接断开");
            BleBaseControl bleBaseControl = BleBaseControl.this;
            bleBaseControl.disconnectDevice(bleBaseControl.d);
            if (BleBaseControl.this.m != null) {
                BleBaseControl.this.m.bleNoCallback();
            }
        }
    };
    public Runnable w = new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.7
        @Override // java.lang.Runnable
        public void run() {
            if (BleBaseControl.this.k.get() >= BleBaseControl.this.i) {
                BleBaseControl.this.f = false;
                XLog.e("超出了重连次数:" + BleBaseControl.this.k.get());
                return;
            }
            BleBaseControl.this.k.incrementAndGet();
            XLog.e("正在重连,重连次数：" + BleBaseControl.this.k.get() + "," + BleBaseControl.this.d);
            BleBaseControl bleBaseControl = BleBaseControl.this;
            bleBaseControl.connect(bleBaseControl.d);
        }
    };

    public class SystemProxyTimeoutRunnable implements Runnable {
        private SystemProxyTimeoutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BleBaseControl.this.doConnectClone();
        }
    }

    private BleBaseControl(Context context) {
        this.a = context;
        initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIsNotifyConfigAndRegisterCallback(BluetoothGattDescriptor bluetoothGattDescriptor, BluetoothGatt bluetoothGatt) {
        byte[] value;
        IBleListener iBleListener;
        if (bluetoothGattDescriptor.getUuid().compareTo(Constants.d) == 0 && (value = bluetoothGattDescriptor.getValue()) != null && value.length == 2 && value[1] == 0 && value[0] == 1 && (iBleListener = this.m) != null) {
            iBleListener.bleCharacteristicNotification();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doConnect() {
        if (!this.h) {
            this.f = false;
            return;
        }
        if (this.k.get() % 3 == 0 && !this.o) {
            this.n.postDelayed(this.w, 1000L);
            XLog.i("--直连");
            return;
        }
        XLog.i("--扫连" + this.d);
        this.o = false;
        BleScannerHelper.getInstance().scanTheDevice(this.a, this.d, new OnTheScanResult() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.3
            @Override // com.oudmon.ble.base.scan.OnTheScanResult
            public void onResult(BluetoothDevice bluetoothDevice) {
                if (BleBaseControl.this.k.get() >= BleBaseControl.this.i) {
                    BleBaseControl.this.k.getAndSet(0);
                }
                if (bluetoothDevice != null) {
                    BleBaseControl.this.n.postDelayed(BleBaseControl.this.w, 200L);
                    return;
                }
                BleBaseControl.this.f = false;
                BleBaseControl.this.k.incrementAndGet();
                BleBaseControl.this.doConnect();
            }

            @Override // com.oudmon.ble.base.scan.OnTheScanResult
            public void onScanFailed(int i) {
                BleBaseControl.this.f = false;
                BleBaseControl.this.k.incrementAndGet();
                BleBaseControl.this.doConnect();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doConnectClone() {
        boolean zIsBackground = AppUtil.isBackground(this.a);
        boolean zIsApplicationBroughtToBackground = AppUtil.isApplicationBroughtToBackground(this.a);
        if (zIsBackground || zIsApplicationBroughtToBackground) {
            XLog.e("后台重连调用");
            doConnect();
        } else {
            XLog.e("前台重连调用");
            BleScannerHelper.getInstance().scanTheDevice(this.a, this.d, new OnTheScanResult() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.2
                @Override // com.oudmon.ble.base.scan.OnTheScanResult
                public void onResult(BluetoothDevice bluetoothDevice) {
                    if (BleBaseControl.this.k.get() >= BleBaseControl.this.i) {
                        BleBaseControl.this.k.getAndSet(0);
                    }
                    if (bluetoothDevice != null) {
                        BleBaseControl.this.n.postDelayed(BleBaseControl.this.w, 200L);
                        return;
                    }
                    BleBaseControl.this.f = false;
                    BleBaseControl.this.k.incrementAndGet();
                    BleBaseControl.this.doConnect();
                }

                @Override // com.oudmon.ble.base.scan.OnTheScanResult
                public void onScanFailed(int i) {
                    BleBaseControl.this.f = false;
                    BleBaseControl.this.k.incrementAndGet();
                    BleBaseControl.this.doConnect();
                }
            });
        }
    }

    public static BleBaseControl getInstance() {
        return x;
    }

    private BluetoothGattCharacteristic initTheCharacteristic(UUID uuid, UUID uuid2) {
        BluetoothGatt gatt;
        if (!BleOperateManager.getInstance().isConnected()) {
            return null;
        }
        String str = getInstance().getmDeviceAddress();
        if (TextUtils.isEmpty(str) || (gatt = getInstance().getGatt(str)) == null) {
            return null;
        }
        BluetoothGattService service = gatt.getService(uuid);
        if (service != null) {
            return service.getCharacteristic(uuid2);
        }
        Log.e("BleBaseControl", "initTheCharacteristic: can't find service uuid=" + uuid);
        return null;
    }

    private void initialize() {
        BluetoothManager bluetoothManager = (BluetoothManager) this.a.getSystemService("bluetooth");
        if (bluetoothManager != null) {
            this.b = bluetoothManager.getAdapter();
        } else {
            Log.e("BleBaseControl", "Unable to initialize BluetoothManager...");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMyAll() {
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reconnectDevice() {
        synchronized (BleBaseControl.class) {
            try {
                if (!this.h) {
                    this.f = false;
                    return;
                }
                if (BluetoothUtils.isEnabledBluetooth(this.a) && !TextUtils.isEmpty(this.d)) {
                    if (this.l.get() >= this.j) {
                        this.e = false;
                        this.f = false;
                        XLog.i("内部失败循环大于" + this.j + "次直接返回");
                        return;
                    }
                    if (!isConnecting() && !ismIsConnected()) {
                        this.n.removeCallbacks(this.w);
                        if (BleScannerCompat.getScanner(this.a).isScanning()) {
                            return;
                        }
                        doConnectClone();
                        return;
                    }
                    XLog.i("正在连接:" + isConnecting() + " 已经连上:" + ismIsConnected());
                    return;
                }
                this.e = false;
                this.f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void reconnectFromStateChange(String str) {
        this.n.removeCallbacks(this.q);
        this.n.postDelayed(this.q, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitFor(long j) {
        synchronized (this.c) {
            try {
                this.c.wait(j);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void bleCreateBond() {
        try {
            BluetoothDevice bluetoothDevice = this.s;
            if (bluetoothDevice != null) {
                BluetoothDevice macSystemBond = getMacSystemBond(bluetoothDevice.getAddress());
                XLog.i("-----配对状态:" + this.s.getBondState());
                if (this.s.getBondState() == 10 && macSystemBond == null) {
                    this.s.createBond();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"MissingPermission"})
    public boolean cancelScanBluetooth() {
        try {
            return this.b.cancelDiscovery();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean classicBluetoothScan() {
        try {
            if (this.b.isDiscovering()) {
                this.b.cancelDiscovery();
            }
            XLog.i("------扫描");
            return this.b.startDiscovery();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean connect(String str) {
        if (!BluetoothUtils.isEnabledBluetooth(this.a)) {
            this.f = false;
            this.h = false;
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            XLog.i("address 空返回");
            this.e = false;
            this.f = false;
            return false;
        }
        if (isConnecting() || ismIsConnected()) {
            XLog.i("再次检查的时候返回了");
            return false;
        }
        this.n.removeCallbacks(this.v);
        this.n.postDelayed(this.v, 40000L);
        this.f = true;
        this.h = true;
        BleScannerHelper.getInstance().stopScan(this.a);
        this.d = str;
        BluetoothDevice remoteDevice = this.b.getRemoteDevice(str);
        XLog.e("---------------【开始GATT连接】--------------");
        IBleListener iBleListener = this.m;
        if (iBleListener != null) {
            iBleListener.startConnect();
        }
        if (Build.VERSION.SDK_INT >= 31 && ContextCompat.checkSelfPermission(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        BluetoothGatt bluetoothGattConnectGatt = remoteDevice.connectGatt(this.a, false, this.t, 2);
        if (bluetoothGattConnectGatt == null) {
            this.g.remove(str);
            return false;
        }
        this.g.put(str, bluetoothGattConnectGatt);
        return true;
    }

    @SuppressLint({"DiscouragedPrivateApi"})
    public boolean createBond(BluetoothDevice bluetoothDevice, int i) {
        if (bluetoothDevice == null) {
            return false;
        }
        try {
            Method declaredMethod = bluetoothDevice.getClass().getDeclaredMethod("createBond", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(bluetoothDevice, Integer.valueOf(i));
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    public void createBondBlueTooth(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        try {
            if (this.b.isDiscovering()) {
                this.b.cancelDiscovery();
            }
            if (bluetoothDevice.getBondState() == 10) {
                try {
                    XLog.e("是否配对成功：" + bluetoothDevice.createBond());
                } catch (Exception e) {
                    e.printStackTrace();
                    XLog.e("配对失败：");
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void disconnectDevice(String str) {
        try {
            this.f = false;
            this.e = false;
            XLog.i(str + "  gatt map size:" + this.g.size());
            for (final BluetoothGatt bluetoothGatt : this.g.values()) {
                if (bluetoothGatt != null) {
                    XLog.i("gatt disconnect it");
                    if (Build.VERSION.SDK_INT >= 31 && ContextCompat.checkSelfPermission(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
                        return;
                    }
                    bluetoothGatt.disconnect();
                    this.n.postDelayed(new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleBaseControl.5
                        @Override // java.lang.Runnable
                        public void run() {
                            BleBaseControl.this.refreshDeviceCache(bluetoothGatt);
                            if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(BleBaseControl.this.a, "android.permission.BLUETOOTH_CONNECT") == 0) {
                                bluetoothGatt.close();
                            }
                        }
                    }, 500L);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public BluetoothGattCharacteristic findTheGattCharacteristic(UUID uuid, UUID uuid2) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) this.p.get(uuid2);
        if (bluetoothGattCharacteristic != null) {
            return bluetoothGattCharacteristic;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristicInitTheCharacteristic = initTheCharacteristic(uuid, uuid2);
        if (bluetoothGattCharacteristicInitTheCharacteristic != null) {
            this.p.put(uuid2, bluetoothGattCharacteristicInitTheCharacteristic);
        }
        return bluetoothGattCharacteristicInitTheCharacteristic;
    }

    public BluetoothGatt getGatt(String str) {
        BluetoothGatt bluetoothGatt;
        if (!this.g.containsKey(str) || (bluetoothGatt = (BluetoothGatt) this.g.get(str)) == null) {
            return null;
        }
        return bluetoothGatt;
    }

    public IBleListener getListener() {
        return this.m;
    }

    public BluetoothDevice getMacSystemBond(String str) {
        Set<BluetoothDevice> bondedDevices = BluetoothAdapter.getDefaultAdapter().getBondedDevices();
        if (bondedDevices.size() <= 0) {
            return null;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (bluetoothDevice != null && bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null && !TextUtils.isEmpty(str) && str.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                return bluetoothDevice;
            }
        }
        return null;
    }

    public Context getmContext() {
        return this.a;
    }

    public String getmDeviceAddress() {
        return this.d;
    }

    public boolean isConnecting() {
        return this.f;
    }

    public boolean ismIsConnected() {
        return this.e;
    }

    public void reconnectOpeningUp() {
        if (this.k.get() >= this.i) {
            this.k.getAndSet(0);
        }
        if (this.l.get() >= this.j) {
            this.l.getAndSet(0);
        }
        this.h = true;
        reconnectDevice();
    }

    public boolean refreshDeviceCache(BluetoothGatt bluetoothGatt) {
        if (!BluetoothUtils.isEnabledBluetooth(this.a)) {
            return false;
        }
        try {
            Method method = BluetoothGatt.class.getMethod("refresh", null);
            if (method != null) {
                boolean zBooleanValue = ((Boolean) method.invoke(bluetoothGatt, null)).booleanValue();
                XLog.e("Refreshing result: " + zBooleanValue);
                return zBooleanValue;
            }
        } catch (Exception e) {
            XLog.e("An exception occured while refreshing device " + e.toString());
        }
        return false;
    }

    public void setBluetoothTurnOff(boolean z) {
        this.o = z;
        if (z) {
            return;
        }
        this.e = false;
        this.f = false;
    }

    public void setListener(IBleListener iBleListener) {
        this.m = iBleListener;
    }

    public void setNeedReconnect(boolean z) {
        this.h = z;
    }

    public void setRtkBindTag(Boolean bool) {
        this.r = bool;
    }

    public void setmContext(Context context) {
        this.a = context;
    }

    public void setmDeviceAddress(String str) {
        this.d = str;
    }

    public void unBondedDevice(String str) {
        Method method;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            BluetoothDevice remoteDevice = this.b.getRemoteDevice(str);
            XLog.i(remoteDevice);
            Method method2 = null;
            try {
                method = BluetoothDevice.class.getMethod("removeBond", null);
            } catch (IllegalAccessException e) {
                e = e;
            } catch (NoSuchMethodException e2) {
                e = e2;
            } catch (InvocationTargetException e3) {
                e = e3;
            }
            try {
                method.invoke(remoteDevice, null);
            } catch (IllegalAccessException e4) {
                e = e4;
                method2 = method;
                e.printStackTrace();
                method = method2;
            } catch (NoSuchMethodException e5) {
                e = e5;
                method2 = method;
                e.printStackTrace();
                method = method2;
            } catch (InvocationTargetException e6) {
                e = e6;
                method2 = method;
                e.printStackTrace();
                method = method2;
            }
            method.setAccessible(true);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public static BleBaseControl getInstance(Context context) {
        if (x == null) {
            synchronized (BleBaseControl.class) {
                try {
                    if (x == null) {
                        x = new BleBaseControl(context);
                    }
                } finally {
                }
            }
        }
        return x;
    }

    @SuppressLint({"MissingPermission"})
    public boolean createBond(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            return bluetoothDevice.createBond();
        }
        return false;
    }
}
