package com.realsil.sdk.core.bluetooth.connection;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.bluetooth.BluetoothProfileCallback;
import com.realsil.sdk.core.bluetooth.BluetoothProfileManager;
import com.realsil.sdk.core.bluetooth.RtkBluetoothManager;
import com.realsil.sdk.core.bluetooth.RtkBluetoothManagerCallback;
import com.realsil.sdk.core.bluetooth.compat.BluetoothAdapterCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothDeviceCompat;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothClient {
    public static final int STATE_BONDING = 5;
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_DISCONNECTED = 0;
    public static final int STATE_DISCONNECTING = 3;
    public static final int STATE_LISTEN = 4;
    public static final int STATE_NONE = 0;
    public RtkBluetoothManager g;

    @Keep
    protected BluetoothAdapter mBluetoothAdapter;

    @Keep
    protected BluetoothManager mBluetoothManager;

    @Keep
    protected BluetoothClientCallback mCallback;

    @Keep
    protected Context mContext;

    @Keep
    protected boolean DBG = false;

    @Keep
    protected boolean VDBG = false;

    @Keep
    protected boolean TVDBG = false;

    @Keep
    protected String mDeviceAddress = "";

    @Keep
    protected int mBondState = 10;
    public final Object a = new Object();
    public final Object b = new Object();
    public int c = 0;
    public boolean d = false;
    public int e = 20;
    public final DeviceConfigInfo f = new DeviceConfigInfo();
    public final Object h = new Object();
    public final BluetoothProfileCallback i = new BluetoothProfileCallback() { // from class: com.realsil.sdk.core.bluetooth.connection.BluetoothClient.1
        @Override // com.realsil.sdk.core.bluetooth.BluetoothProfileCallback
        public void onA2dpStateChanged(BluetoothDevice bluetoothDevice, int i) {
            super.onA2dpStateChanged(bluetoothDevice, i);
            if (BluetoothClient.this.isDeviceChanged(bluetoothDevice)) {
                return;
            }
            if (i == 2) {
                ZLogger.v(BluetoothClient.this.DBG, "A2DP connected");
                synchronized (BluetoothClient.this.a) {
                    BluetoothClient.this.a.notifyAll();
                }
                return;
            }
            if (i == 0) {
                ZLogger.v(BluetoothClient.this.DBG, "A2DP disconnected");
                synchronized (BluetoothClient.this.a) {
                    BluetoothClient.this.a.notifyAll();
                }
            }
        }

        @Override // com.realsil.sdk.core.bluetooth.BluetoothProfileCallback
        public void onHfpConnectionStateChanged(BluetoothDevice bluetoothDevice, int i) {
            super.onHfpConnectionStateChanged(bluetoothDevice, i);
            if (BluetoothClient.this.isDeviceChanged(bluetoothDevice)) {
                return;
            }
            if (i == 2) {
                ZLogger.v(BluetoothClient.this.DBG, "HFP connected");
                synchronized (BluetoothClient.this.b) {
                    BluetoothClient.this.b.notifyAll();
                }
                return;
            }
            if (i == 0) {
                ZLogger.v(BluetoothClient.this.DBG, "HFP disconnected");
                synchronized (BluetoothClient.this.b) {
                    BluetoothClient.this.b.notifyAll();
                }
            }
        }
    };
    public final RtkBluetoothManagerCallback j = new RtkBluetoothManagerCallback() { // from class: com.realsil.sdk.core.bluetooth.connection.BluetoothClient.2
        @Override // com.realsil.sdk.core.bluetooth.RtkBluetoothManagerCallback
        public void onBondStateChanged(BluetoothDevice bluetoothDevice, int i) {
            super.onBondStateChanged(bluetoothDevice, i);
            BluetoothClient.this.processBondStateChanged(bluetoothDevice, i);
        }
    };

    public static boolean a(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && bluetoothDevice.getBondState() == 12;
    }

    public final void b() {
        int connectionState = BluetoothProfileManager.getInstance().getConnectionState(1, this.mDeviceAddress);
        boolean z = false;
        if (2 == connectionState) {
            ZLogger.v("HFP already connected");
        } else if (1 == connectionState) {
            ZLogger.d(this.DBG, "HFP already connecting..., wait create hfp result");
            synchronized (this.b) {
                try {
                    this.b.wait(15000L);
                } catch (InterruptedException e) {
                    ZLogger.w(e.getMessage());
                }
            }
            connectionState = BluetoothProfileManager.getInstance().getConnectionState(1, this.mDeviceAddress);
            ZLogger.v(this.VDBG, String.format("hfpState = 0x%02X", Integer.valueOf(connectionState)));
            if (2 != connectionState) {
                ZLogger.d("hfp back connect failed");
                z = true;
            }
        } else {
            z = true;
        }
        if (z) {
            ZLogger.v(this.VDBG, String.format("hfpState = 0x%02X", Integer.valueOf(connectionState)));
            if (!BluetoothProfileManager.getInstance().connectHfpAg(this.mDeviceAddress)) {
                ZLogger.w("connect Hfp failed");
                return;
            }
            ZLogger.v(this.VDBG, "wait create hfp result");
            int connectionState2 = BluetoothProfileManager.getInstance().getConnectionState(1, this.mDeviceAddress);
            ZLogger.v(this.VDBG, String.format("hfpState = 0x%02X", Integer.valueOf(connectionState2)));
            if (2 != connectionState2) {
                ZLogger.d("hfp connect failed");
            }
        }
    }

    public void c() {
        this.DBG = RtkCore.DEBUG;
        this.VDBG = RtkCore.VDBG;
        this.TVDBG = RtkCore.TDBG;
        this.mBluetoothAdapter = BluetoothAdapterCompat.getBluetoothAdapter(this.mContext);
        this.c = 0;
        RtkBluetoothManager rtkBluetoothManager = RtkBluetoothManager.getInstance();
        this.g = rtkBluetoothManager;
        if (rtkBluetoothManager == null) {
            RtkBluetoothManager.initial(this.mContext);
            this.g = RtkBluetoothManager.getInstance();
        }
        RtkBluetoothManager rtkBluetoothManager2 = this.g;
        if (rtkBluetoothManager2 != null) {
            rtkBluetoothManager2.addManagerCallback(this.j);
        } else {
            ZLogger.w(this.DBG, "RtkBluetoothManager not initialized");
        }
        BluetoothProfileManager.getInstance().addManagerCallback(this.i);
    }

    public synchronized void destroy() {
        try {
            if (this.VDBG) {
                ZLogger.v("destroy bluetooth client");
            }
            this.mCallback = null;
            RtkBluetoothManager rtkBluetoothManager = this.g;
            if (rtkBluetoothManager != null) {
                rtkBluetoothManager.removeManagerCallback(this.j);
            }
            BluetoothProfileManager.getInstance().removeManagerCallback(this.i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void disconnect() {
        this.d = false;
    }

    public void dispatchDataReceived(byte[] bArr) {
        BluetoothClientCallback bluetoothClientCallback = this.mCallback;
        if (bluetoothClientCallback != null) {
            bluetoothClientCallback.onDataReceive(this, bArr);
        }
    }

    public int getBondState() {
        BluetoothDevice bluetoothDeviceA = a(this.mDeviceAddress);
        if (bluetoothDeviceA == null) {
            return 10;
        }
        return bluetoothDeviceA.getBondState();
    }

    public int getConnectionState() {
        return this.c;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDeviceAddress() {
        return this.mDeviceAddress;
    }

    public DeviceConfigInfo getDeviceConfigInfo() {
        return this.f;
    }

    public int getMtuSize() {
        return this.e;
    }

    public boolean isConnected() {
        return false;
    }

    public boolean isDeviceChanged(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        if (this.mDeviceAddress == null) {
            return true;
        }
        return !r0.equals(bluetoothDevice.getAddress());
    }

    public void processBondStateChanged(BluetoothDevice bluetoothDevice, int i) {
    }

    public synchronized void updateConnectionState(int i) {
        updateConnectionState(i, 0);
    }

    public final boolean a(BluetoothDevice bluetoothDevice, int i) {
        updateConnectionState(5);
        ZLogger.v(this.DBG, "pending to create bond");
        boolean zCreateBond = BluetoothDeviceCompat.createBond(bluetoothDevice, i);
        if (zCreateBond) {
            try {
                synchronized (this.h) {
                    try {
                        if (!a(bluetoothDevice)) {
                            ZLogger.v(this.VDBG, "wait bond result");
                            this.h.wait(30000L);
                        }
                    } finally {
                    }
                }
                return zCreateBond;
            } catch (InterruptedException e) {
                ZLogger.w(e.getMessage());
            }
        } else if (this.DBG) {
            ZLogger.d("createBond failed, maybe need to confirm pair dialog");
            return zCreateBond;
        }
        return zCreateBond;
    }

    public boolean isConnected(String str) {
        String str2 = this.mDeviceAddress;
        if (str2 == null || !str2.equals(str)) {
            return false;
        }
        return isConnected();
    }

    public synchronized void updateConnectionState(int i, int i2) {
        try {
            int i3 = this.c;
            if (i != i3) {
                ZLogger.v(String.format(Locale.US, "connection sate changed: %02X -> %02X(%d)", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.c = i;
            BluetoothClientCallback bluetoothClientCallback = this.mCallback;
            if (bluetoothClientCallback != null) {
                bluetoothClientCallback.onConnectionStateChanged(this, i, i2);
            } else {
                ZLogger.v(this.VDBG, "no channel callback");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public boolean isConnected(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return isConnected(bluetoothDevice.getAddress());
    }

    public final void a() {
        int connectionState = BluetoothProfileManager.getInstance().getConnectionState(2, this.mDeviceAddress);
        if (2 == connectionState) {
            ZLogger.v("A2DP already connected");
            return;
        }
        if (1 == connectionState) {
            synchronized (this.a) {
                try {
                    ZLogger.d(this.DBG, "A2DP already connecting...");
                    this.a.wait(15000L);
                } catch (InterruptedException e) {
                    ZLogger.w(e.getMessage());
                }
            }
            int connectionState2 = BluetoothProfileManager.getInstance().getConnectionState(2, this.mDeviceAddress);
            ZLogger.v(this.VDBG, String.format("a2dpState = 0x%02X", Integer.valueOf(connectionState2)));
            if (2 == connectionState2) {
                return;
            } else {
                ZLogger.d("A2DP back connect failed");
            }
        } else {
            ZLogger.v(this.VDBG, String.format("a2dpState = 0x%02X", Integer.valueOf(connectionState)));
        }
        if (!BluetoothProfileManager.getInstance().connectA2dpSource(this.mDeviceAddress)) {
            ZLogger.w("connect A2DP failed");
            return;
        }
        ZLogger.v(this.VDBG, "wait create A2DP result");
        synchronized (this.a) {
            try {
                this.a.wait(15000L);
            } catch (InterruptedException e2) {
                ZLogger.w(e2.getMessage());
            }
        }
        int connectionState3 = BluetoothProfileManager.getInstance().getConnectionState(2, this.mDeviceAddress);
        ZLogger.v(this.VDBG, String.format("a2dpState = 0x%02X", Integer.valueOf(connectionState3)));
        if (2 != connectionState3) {
            ZLogger.w(this.DBG, "A2DP connect failed");
        }
    }

    public final boolean b(String str) {
        if (this.mDeviceAddress == null) {
            return true;
        }
        return !r0.equals(str);
    }

    public final BluetoothDevice a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null) {
            ZLogger.w(this.VDBG, "mBluetoothAdapter == null");
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e) {
            ZLogger.w(e.toString());
            return null;
        }
    }
}
