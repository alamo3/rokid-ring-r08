package com.realsil.sdk.bbpro.core.peripheral;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayer;
import com.realsil.sdk.core.bluetooth.BluetoothProfileCallback;
import com.realsil.sdk.core.bluetooth.BluetoothProfileManager;
import com.realsil.sdk.core.bluetooth.RtkBluetoothManager;
import com.realsil.sdk.core.bluetooth.RtkBluetoothManagerCallback;
import com.realsil.sdk.core.bluetooth.compat.BluetoothAdapterCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothDeviceCompat;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BluetoothPeripheral extends Peripheral {
    public final BluetoothAdapter g;
    public final Object h;
    public final Object i;
    public final Object j;
    public boolean k;
    public final BluetoothProfileCallback l;
    public final RtkBluetoothManagerCallback m;

    public BluetoothPeripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        super(context, str, peripheralParameters);
        this.h = new Object();
        this.i = new Object();
        this.j = new Object();
        this.k = false;
        BluetoothProfileCallback bluetoothProfileCallback = new BluetoothProfileCallback() { // from class: com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral.1
            @Override // com.realsil.sdk.core.bluetooth.BluetoothProfileCallback
            public void onA2dpStateChanged(BluetoothDevice bluetoothDevice, int i) {
                super.onA2dpStateChanged(bluetoothDevice, i);
                if (BluetoothPeripheral.this.isDeviceChanged(bluetoothDevice)) {
                    return;
                }
                if (i == 2) {
                    synchronized (BluetoothPeripheral.this.i) {
                        BluetoothPeripheral.this.i.notifyAll();
                    }
                } else if (i == 0) {
                    synchronized (BluetoothPeripheral.this.i) {
                        BluetoothPeripheral.this.i.notifyAll();
                    }
                }
            }

            @Override // com.realsil.sdk.core.bluetooth.BluetoothProfileCallback
            public void onHfpConnectionStateChanged(BluetoothDevice bluetoothDevice, int i) {
                super.onHfpConnectionStateChanged(bluetoothDevice, i);
                if (BluetoothPeripheral.this.isDeviceChanged(bluetoothDevice)) {
                    if (Peripheral.VDBG) {
                        ZLogger.v("ignore inactive device's hfp conn state update");
                    }
                } else if (i == 2) {
                    BluetoothPeripheral.this.a(true);
                } else if (i == 0) {
                    BluetoothPeripheral.this.a(false);
                }
            }
        };
        this.l = bluetoothProfileCallback;
        RtkBluetoothManagerCallback rtkBluetoothManagerCallback = new RtkBluetoothManagerCallback() { // from class: com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral.2
            @Override // com.realsil.sdk.core.bluetooth.RtkBluetoothManagerCallback
            public void onBondStateChanged(BluetoothDevice bluetoothDevice, int i) {
                super.onBondStateChanged(bluetoothDevice, i);
                if (BluetoothPeripheral.this.isActiveDevice(bluetoothDevice)) {
                    int connectionState = BluetoothProfileManager.getInstance().getConnectionState(2, BluetoothPeripheral.this.mDeviceAddress);
                    int bondState = bluetoothDevice.getBondState();
                    ZLogger.v(String.format(Locale.US, "a2dpState=0x%02X, bondState=%d", Integer.valueOf(connectionState), Integer.valueOf(bondState)));
                    BluetoothPeripheral.this.notifyBondStateChanged(bondState);
                    if (bondState == 12 && BluetoothPeripheral.this.k && connectionState != 2) {
                        ZLogger.d("auto connect a2dp when paired");
                        BluetoothPeripheral bluetoothPeripheral = BluetoothPeripheral.this;
                        bluetoothPeripheral.connectA2dp(bluetoothPeripheral.mDeviceAddress);
                    }
                }
            }
        };
        this.m = rtkBluetoothManagerCallback;
        this.g = BluetoothAdapterCompat.getBluetoothAdapter(this.mContext);
        if (BluetoothProfileManager.getInstance() == null) {
            BluetoothProfileManager.initial(context);
        }
        if (BluetoothProfileManager.getInstance() != null) {
            BluetoothProfileManager.getInstance().addManagerCallback(bluetoothProfileCallback);
        }
        if (RtkBluetoothManager.getInstance() == null) {
            RtkBluetoothManager.initial(context);
        }
        if (RtkBluetoothManager.getInstance() != null) {
            RtkBluetoothManager.getInstance().addManagerCallback(rtkBluetoothManagerCallback);
        }
    }

    public void autoConnectA2dp() {
        if (this.mDeviceAddress == null) {
            ZLogger.w("device is null, ignore connect request");
            return;
        }
        int connectionState = BluetoothProfileManager.getInstance().getConnectionState(2, this.mDeviceAddress);
        int bondState = a(this.mDeviceAddress).getBondState();
        ZLogger.v(Peripheral.DBG, String.format(Locale.US, "a2dpState=0x%02X, bondState=%d", Integer.valueOf(connectionState), Integer.valueOf(bondState)));
        if (connectionState == 0) {
            if (bondState == 12) {
                ZLogger.v(Peripheral.DBG, "wait to connect a2dp");
                connectA2dp(this.mDeviceAddress);
            } else {
                ZLogger.d(Peripheral.DBG, "wait paired and then to connect a2dp");
                this.k = true;
            }
        }
    }

    public final /* synthetic */ void c(BluetoothDevice bluetoothDevice) {
        if (!b(bluetoothDevice)) {
            ZLogger.v(Peripheral.DBG, "device not bonded");
            return;
        }
        ZLogger.v("connect necessary profiles");
        a();
        b();
    }

    public void connectA2dp(final String str) {
        this.k = false;
        if (str == null) {
            return;
        }
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.n8.b
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothPeripheral.b(str);
                }
            }, 1000L);
        } catch (Exception e) {
            ZLogger.w(e.toString());
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void destroy() {
        super.destroy();
        if (BluetoothProfileManager.getInstance() != null) {
            BluetoothProfileManager.getInstance().removeManagerCallback(this.l);
        }
        if (RtkBluetoothManager.getInstance() != null) {
            RtkBluetoothManager.getInstance().removeManagerCallback(this.m);
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public BeeError disconnect() {
        if (this.b == 0) {
            ZLogger.d("connection has already disconnected");
            updateConnectionState(this.b);
        } else {
            TransportLayer transportLayer = this.mTransportLayer;
            if (transportLayer == null) {
                ZLogger.d("SppTransportLayer has already been released");
            } else if (transportLayer.getConnectionState() == 2 || this.mTransportLayer.getConnectionState() == 1) {
                updateConnectionState(3);
                this.mTransportLayer.disconnect();
            } else if (this.mTransportLayer.getConnectionState() == 3) {
                updateConnectionState(3);
            }
        }
        return new BeeError(0);
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int getConnectState() {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return 0;
        }
        return transportLayer.getConnectionState();
    }

    public boolean isActiveDevice(BluetoothDevice bluetoothDevice) {
        String str;
        if (bluetoothDevice == null || (str = this.mDeviceAddress) == null) {
            return false;
        }
        return str.equals(bluetoothDevice.getAddress());
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public boolean isConnected() {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return false;
        }
        return transportLayer.isConnected();
    }

    public boolean isDeviceChanged(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        if (this.mDeviceAddress != null) {
            return !r0.equals(bluetoothDevice.getAddress());
        }
        return true;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public boolean isDisConnected() {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return true;
        }
        return transportLayer.isDisConnected();
    }

    public void notifyBondStateChanged(int i) {
        if (i == 12) {
            synchronized (this.h) {
                this.h.notifyAll();
            }
        } else if (i == 10) {
            synchronized (this.h) {
                try {
                    if (this.b == 1) {
                        this.h.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public BeeError sendVendorCommand(Command command) {
        return isDisConnected() ? new BeeError(32) : this.mTransportLayer.sendCommand(command) ? new BeeError(0) : new BeeError(1, "send Cmd failed");
    }

    public boolean b(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && bluetoothDevice.getBondState() == 12;
    }

    public static /* synthetic */ void b(String str) {
        ZLogger.v(Peripheral.VDBG, "connect a2dp");
        boolean zConnectA2dpSource = BluetoothProfileManager.getInstance().connectA2dpSource(str);
        ZLogger.d(Peripheral.DBG, "connectA2dpSource:" + zConnectA2dpSource);
    }

    public BluetoothDevice a(String str) {
        if (TextUtils.isEmpty(str)) {
            ZLogger.w("address can not null or empty");
            return null;
        }
        BluetoothAdapter bluetoothAdapter = this.g;
        if (bluetoothAdapter == null) {
            ZLogger.w("mBluetoothAdapter == null");
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e) {
            ZLogger.w(e.toString());
            return null;
        }
    }

    public void b() {
        int connectionState = BluetoothProfileManager.getInstance().getConnectionState(1, this.mDeviceAddress);
        boolean z = false;
        if (2 == connectionState) {
            ZLogger.v("HFP already connected");
        } else if (1 == connectionState) {
            ZLogger.d(Peripheral.DBG, "HFP already connecting..., wait create hfp result");
            synchronized (this.j) {
                try {
                    this.j.wait(15000L);
                } catch (InterruptedException e) {
                    ZLogger.w(e.getMessage());
                }
            }
            connectionState = BluetoothProfileManager.getInstance().getConnectionState(1, this.mDeviceAddress);
            ZLogger.v(Peripheral.VDBG, String.format("hfpState = 0x%02X", Integer.valueOf(connectionState)));
            if (2 != connectionState) {
                ZLogger.d("hfp back connect failed");
                z = true;
            }
        } else {
            z = true;
        }
        if (z) {
            ZLogger.v(Peripheral.VDBG, String.format("hfpState = 0x%02X", Integer.valueOf(connectionState)));
            if (!BluetoothProfileManager.getInstance().connectHfpAg(this.mDeviceAddress)) {
                ZLogger.w("connect Hfp failed");
                return;
            }
            ZLogger.v(Peripheral.VDBG, "wait create hfp result");
            int connectionState2 = BluetoothProfileManager.getInstance().getConnectionState(1, this.mDeviceAddress);
            ZLogger.v(Peripheral.VDBG, String.format("hfpState = 0x%02X", Integer.valueOf(connectionState2)));
            if (2 != connectionState2) {
                ZLogger.d("hfp connect failed");
            }
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void a(int i) {
        if (i == 0) {
            this.k = false;
        }
        super.a(i);
    }

    public boolean a(BluetoothDevice bluetoothDevice, int i) {
        if (!BluetoothDeviceCompat.createBond(bluetoothDevice, i) && Peripheral.VDBG) {
            ZLogger.d("createBond failed, maybe need to confirm pair dialog");
        }
        try {
            synchronized (this.h) {
                try {
                    if (!b(bluetoothDevice)) {
                        ZLogger.v(Peripheral.VDBG, "wait bond result");
                        this.h.wait(15000L);
                    } else {
                        ZLogger.v(Peripheral.VDBG, "device bond success");
                    }
                } finally {
                }
            }
            return true;
        } catch (InterruptedException e) {
            ZLogger.w(e.getMessage());
            return true;
        }
    }

    public void a(final BluetoothDevice bluetoothDevice) {
        a(new Runnable() { // from class: com.realsil.sdk.bbpro.n8.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(bluetoothDevice);
            }
        });
    }

    public void a() {
        int connectionState = BluetoothProfileManager.getInstance().getConnectionState(2, this.mDeviceAddress);
        if (2 == connectionState) {
            ZLogger.v("A2DP already connected");
            return;
        }
        if (1 == connectionState) {
            ZLogger.d(Peripheral.DBG, "A2DP already connecting..., wait create A2DP result");
            synchronized (this.i) {
                try {
                    this.i.wait(15000L);
                } catch (InterruptedException e) {
                    ZLogger.w(e.getMessage());
                }
            }
            int connectionState2 = BluetoothProfileManager.getInstance().getConnectionState(2, this.mDeviceAddress);
            if (2 != connectionState2) {
                ZLogger.v(Peripheral.DBG, String.format("a2dpState = 0x%02X", Integer.valueOf(connectionState2)));
            } else {
                ZLogger.d(Peripheral.VDBG, "A2DP Connected");
                return;
            }
        } else {
            ZLogger.v(Peripheral.VDBG, String.format("a2dpState = 0x%02X", Integer.valueOf(connectionState)));
        }
        if (!BluetoothProfileManager.getInstance().connectA2dpSource(this.mDeviceAddress)) {
            ZLogger.w("connect A2DP failed");
            return;
        }
        ZLogger.v(Peripheral.VDBG, "wait create A2DP result");
        synchronized (this.i) {
            try {
                this.i.wait(15000L);
            } catch (InterruptedException e2) {
                ZLogger.w(e2.getMessage());
            }
        }
        int connectionState3 = BluetoothProfileManager.getInstance().getConnectionState(2, this.mDeviceAddress);
        ZLogger.v(Peripheral.VDBG, String.format("a2dpState = 0x%02X", Integer.valueOf(connectionState3)));
        if (2 != connectionState3) {
            ZLogger.w(Peripheral.DBG, "A2DP connect failed");
        }
    }

    public final void a(boolean z) {
        synchronized (this.j) {
            this.j.notifyAll();
        }
        synchronized (this.d) {
            try {
                List list = this.e;
                if (list != null && !list.isEmpty()) {
                    Iterator it = this.e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onHfpConnectionStateChanged(this, z);
                    }
                } else {
                    ZLogger.v(Peripheral.VDBG, "no callback registered");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
