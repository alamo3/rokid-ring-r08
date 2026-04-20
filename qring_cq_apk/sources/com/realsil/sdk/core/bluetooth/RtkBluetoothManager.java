package com.realsil.sdk.core.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bumptech.glide.request.target.Target;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.bluetooth.compat.BluetoothAdapterCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothDeviceCompat;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.compat.RtkContextCompat;
import com.realsil.sdk.core.f.a;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class RtkBluetoothManager {
    public static final String EXTRA_REASON = "android.bluetooth.device.extra.REASON";
    public static final int INDICATOR_ACL = 2;
    public static final int INDICATOR_BOND = 4;
    public static final int INDICATOR_BT = 1;
    public static final int INDICATOR_FULL = 255;
    public static RtkBluetoothManager g;
    public final boolean a;
    public final boolean b;
    public final Context c;
    public CopyOnWriteArrayList d;
    public final BluetoothAdapter e;
    public final BluetoothBroadcastReceiver f;

    public class BluetoothBroadcastReceiver extends BroadcastReceiver {
        public BluetoothBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action;
            action = intent.getAction();
            action.getClass();
            switch (action) {
                case "android.bluetooth.adapter.action.STATE_CHANGED":
                    RtkBluetoothManager rtkBluetoothManager = RtkBluetoothManager.this;
                    rtkBluetoothManager.getClass();
                    String action2 = intent.getAction();
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                    int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                    boolean z = rtkBluetoothManager.a;
                    Locale locale = Locale.US;
                    ZLogger.d(z, "action=" + action2 + ", state: " + intExtra2 + "->" + intExtra);
                    CopyOnWriteArrayList copyOnWriteArrayList = rtkBluetoothManager.d;
                    if (copyOnWriteArrayList == null) {
                        ZLogger.v(rtkBluetoothManager.b, "no callback registered");
                        break;
                    } else {
                        ZLogger.v(rtkBluetoothManager.a, "dispatch to " + copyOnWriteArrayList.size() + " receivers");
                        Iterator it = rtkBluetoothManager.d.iterator();
                        while (it.hasNext()) {
                            ((RtkBluetoothManagerCallback) it.next()).onBluetoothStateChanged(intExtra);
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.ACL_CONNECTED":
                    RtkBluetoothManager.e(RtkBluetoothManager.this, intent);
                    break;
                case "android.bluetooth.device.action.PAIRING_REQUEST":
                    RtkBluetoothManager.c(RtkBluetoothManager.this, intent);
                    break;
                case "android.bluetooth.adapter.action.BLE_ACL_CONNECTED":
                    RtkBluetoothManager.a(RtkBluetoothManager.this, intent);
                    break;
                case "android.bluetooth.adapter.action.BLE_ACL_DISCONNECTED":
                    RtkBluetoothManager.b(RtkBluetoothManager.this, intent);
                    break;
                case "android.bluetooth.device.action.ACL_DISCONNECTED":
                    RtkBluetoothManager.f(RtkBluetoothManager.this, intent);
                    break;
                case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                    RtkBluetoothManager.d(RtkBluetoothManager.this, intent);
                    break;
                default:
                    ZLogger.d("action:".concat(action));
                    break;
            }
        }
    }

    public RtkBluetoothManager(Context context) {
        this.a = false;
        this.b = false;
        this.f = null;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        this.a = RtkCore.DEBUG;
        this.b = RtkCore.VDBG;
        if (applicationContext == null) {
            ZLogger.w("not initialized");
            return;
        }
        if (this.e == null) {
            BluetoothAdapter bluetoothAdapter = BluetoothAdapterCompat.getBluetoothAdapter(applicationContext);
            this.e = bluetoothAdapter;
            if (bluetoothAdapter == null) {
                ZLogger.w("Unable to obtain a BluetoothAdapter.");
                return;
            }
        }
        if (this.e == null) {
            ZLogger.w("mBluetoothAdapter == null");
            return;
        }
        BluetoothBroadcastReceiver bluetoothBroadcastReceiver = new BluetoothBroadcastReceiver();
        this.f = bluetoothBroadcastReceiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction(BluetoothAdapterCompat.ACTION_BLE_ACL_CONNECTED);
        intentFilter.addAction(BluetoothAdapterCompat.ACTION_BLE_ACL_DISCONNECTED);
        intentFilter.addAction("android.bluetooth.device.action.PAIRING_REQUEST");
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED");
        RtkContextCompat.registerReceiver(applicationContext, bluetoothBroadcastReceiver, intentFilter, 2);
    }

    public static void a(RtkBluetoothManager rtkBluetoothManager, Intent intent) {
        rtkBluetoothManager.getClass();
        BluetoothDevice bluetoothDevice = (BluetoothDevice) a.a(intent, BluetoothDevice.class);
        if (bluetoothDevice == null) {
            return;
        }
        if (rtkBluetoothManager.a) {
            Locale locale = Locale.US;
            ZLogger.v(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ": action=" + intent.getAction());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = rtkBluetoothManager.d;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((RtkBluetoothManagerCallback) it.next()).onBleAclConnectionStateChanged(bluetoothDevice, true);
            }
        }
    }

    public static void b(RtkBluetoothManager rtkBluetoothManager, Intent intent) {
        rtkBluetoothManager.getClass();
        BluetoothDevice bluetoothDevice = (BluetoothDevice) a.a(intent, BluetoothDevice.class);
        if (bluetoothDevice == null) {
            return;
        }
        if (rtkBluetoothManager.a) {
            Locale locale = Locale.US;
            ZLogger.v(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ": action=" + intent.getAction());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = rtkBluetoothManager.d;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((RtkBluetoothManagerCallback) it.next()).onBleAclConnectionStateChanged(bluetoothDevice, false);
            }
        }
    }

    public static void c(RtkBluetoothManager rtkBluetoothManager, Intent intent) {
        rtkBluetoothManager.getClass();
        BluetoothDevice bluetoothDevice = (BluetoothDevice) a.a(intent, BluetoothDevice.class);
        if (bluetoothDevice == null) {
            return;
        }
        int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", 0);
        if (rtkBluetoothManager.a) {
            Locale locale = Locale.US;
            ZLogger.v(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ": action=" + intent.getAction());
            ZLogger.v("android.bluetooth.device.extra.PAIRING_VARIANT>> " + BluetoothDeviceCompat.pairingVariantToString(intExtra) + " (" + intExtra + ")");
        }
        CopyOnWriteArrayList copyOnWriteArrayList = rtkBluetoothManager.d;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((RtkBluetoothManagerCallback) it.next()).onPairingRequestNotify(bluetoothDevice, intExtra);
            }
        }
        if (bluetoothDevice.getBondState() == 12) {
            ZLogger.d("device already bonded: " + BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true));
        }
    }

    public static void d(RtkBluetoothManager rtkBluetoothManager, Intent intent) {
        rtkBluetoothManager.getClass();
        BluetoothDevice bluetoothDevice = (BluetoothDevice) a.a(intent, BluetoothDevice.class);
        int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", -1);
        int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", Target.SIZE_ORIGINAL);
        int intExtra3 = intent.getIntExtra(EXTRA_REASON, -1);
        if (bluetoothDevice == null) {
            return;
        }
        Locale locale = Locale.US;
        ZLogger.d(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ": action=" + intent.getAction() + ", bondState:" + intExtra + "->" + intExtra2 + ", reason=" + intExtra3);
        CopyOnWriteArrayList copyOnWriteArrayList = rtkBluetoothManager.d;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((RtkBluetoothManagerCallback) it.next()).onBondStateChanged(bluetoothDevice, intExtra2);
            }
        }
    }

    public static void e(RtkBluetoothManager rtkBluetoothManager, Intent intent) {
        rtkBluetoothManager.getClass();
        BluetoothDevice bluetoothDevice = (BluetoothDevice) a.a(intent, BluetoothDevice.class);
        if (bluetoothDevice == null) {
            return;
        }
        if (rtkBluetoothManager.a) {
            Locale locale = Locale.US;
            ZLogger.v(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ": action=" + intent.getAction());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = rtkBluetoothManager.d;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((RtkBluetoothManagerCallback) it.next()).onAclConnectionStateChanged(bluetoothDevice, true);
            }
        }
    }

    public static void f(RtkBluetoothManager rtkBluetoothManager, Intent intent) {
        rtkBluetoothManager.getClass();
        BluetoothDevice bluetoothDevice = (BluetoothDevice) a.a(intent, BluetoothDevice.class);
        if (bluetoothDevice == null) {
            return;
        }
        if (rtkBluetoothManager.a) {
            Locale locale = Locale.US;
            ZLogger.v(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ": action=" + intent.getAction());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = rtkBluetoothManager.d;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((RtkBluetoothManagerCallback) it.next()).onAclConnectionStateChanged(bluetoothDevice, false);
            }
        }
    }

    public static RtkBluetoothManager getInstance() {
        return g;
    }

    public static void initial(Context context) {
        if (g == null) {
            synchronized (RtkBluetoothManager.class) {
                try {
                    if (g == null) {
                        g = new RtkBluetoothManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void addManagerCallback(RtkBluetoothManagerCallback rtkBluetoothManagerCallback) {
        if (this.d == null) {
            this.d = new CopyOnWriteArrayList();
        }
        if (this.d.contains(rtkBluetoothManagerCallback)) {
            return;
        }
        this.d.add(rtkBluetoothManagerCallback);
    }

    public void close() {
        ZLogger.v(this.a, "close()");
        Context context = this.c;
        if (context != null) {
            try {
                context.unregisterReceiver(this.f);
            } catch (Exception e) {
                ZLogger.w(e.toString());
            }
        }
        g = null;
    }

    public boolean isBleEnabled() {
        BluetoothAdapter bluetoothAdapter = this.e;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public boolean isBleSupported() {
        return this.c.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public void removeManagerCallback(RtkBluetoothManagerCallback rtkBluetoothManagerCallback) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(rtkBluetoothManagerCallback);
        }
    }
}
