package com.realsil.sdk.bbpro.core.peripheral;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.Utils;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralParameters;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.core.bluetooth.compat.BluetoothDeviceCompat;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class PeripheralManager {
    public static boolean d = true;
    public static boolean e = true;
    public static PeripheralParameters f;
    public static volatile PeripheralManager g;
    public BluetoothPeripheral b;
    public final PeripheralCallback c = new PeripheralCallback() { // from class: com.realsil.sdk.bbpro.core.peripheral.PeripheralManager.1
        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onConnectionStateChanged(Peripheral peripheral, int i) {
            super.onConnectionStateChanged(peripheral, i);
            if (i == 2 && peripheral.getPeripheralParameters().isConnectA2dp() && (peripheral instanceof BluetoothPeripheral)) {
                ((BluetoothPeripheral) peripheral).autoConnectA2dp();
            }
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onHfpConnectionStateChanged(Peripheral peripheral, boolean z) {
            super.onHfpConnectionStateChanged(peripheral, z);
            if (!z) {
                if (peripheral.getPeripheralParameters().isBindHfpDisconnection() && peripheral.isConnected()) {
                    ZLogger.d(PeripheralManager.d, "auto disconnect spp when hfp disconnected");
                    peripheral.disconnect();
                    return;
                }
                return;
            }
            if (peripheral.getPeripheralParameters().isListenHfp()) {
                if (!peripheral.connectProcedureRunning && peripheral.isDisConnected()) {
                    ZLogger.v(PeripheralManager.e, "auto establish connect when hfp connected");
                    PeripheralManager.this.connect((BluetoothPeripheral) peripheral);
                } else if (PeripheralManager.e) {
                    ZLogger.v(String.format("ignore when spp is not in disconnected state: 0x%04X", Integer.valueOf(peripheral.getConnectState())));
                }
            }
        }
    };
    public ConcurrentHashMap a = new ConcurrentHashMap();

    public static List<BluetoothDevice> getConnectedDevices(int i, int i2, UUID uuid) {
        ArrayList arrayList = new ArrayList();
        List<BluetoothDevice> connectedBluetoothDevices = BluetoothHelper.getConnectedBluetoothDevices(i);
        if (connectedBluetoothDevices.isEmpty()) {
            ZLogger.v(e, "no connected device exist.");
            return arrayList;
        }
        for (BluetoothDevice bluetoothDevice : connectedBluetoothDevices) {
            if (BluetoothDeviceCompat.isConnected(bluetoothDevice)) {
                if (e) {
                    BluetoothDeviceCompat.dumpSupportedUuids(bluetoothDevice);
                }
                if (Utils.getUuid(bluetoothDevice.getUuids(), uuid, true) != null) {
                    arrayList.add(bluetoothDevice);
                } else if (i2 == 0 && Utils.getUuid(bluetoothDevice.getUuids(), ConnectionParameters.WELL_KNOWN_SPP_UUID, true) != null) {
                    arrayList.add(bluetoothDevice);
                }
            }
        }
        return arrayList;
    }

    public static synchronized PeripheralManager getInstance() {
        try {
            if (g == null) {
                synchronized (PeripheralManager.class) {
                    try {
                        if (g == null) {
                            g = new PeripheralManager();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static PeripheralParameters getPeripheralParameters() {
        if (f == null) {
            f = new PeripheralParameters.Builder().build();
        }
        return f;
    }

    public final boolean a(int i, String str) {
        BluetoothPeripheral peripheral = getPeripheral(str);
        if (peripheral == null) {
            return false;
        }
        if (peripheral.getChannelType() != i) {
            ZLogger.w(String.format(Locale.US, "channelType(%d) conflict with exist peripheral(%d):%s", Integer.valueOf(i), Integer.valueOf(peripheral.getChannelType()), str));
            return false;
        }
        ZLogger.v(String.format(Locale.US, "peripheral(%d):%s already registered", Integer.valueOf(i), str));
        return true;
    }

    public BluetoothPeripheral changePeripheral(String str) {
        BluetoothPeripheral peripheral = getPeripheral(str);
        if (peripheral == null) {
            return this.b;
        }
        ZLogger.v("change peripheral to " + str);
        this.b = peripheral;
        return peripheral;
    }

    public BeeError connect(BluetoothPeripheral bluetoothPeripheral) {
        if (!bluetoothPeripheral.isConnected()) {
            return new BeeError(bluetoothPeripheral.reconnect());
        }
        ZLogger.d("already connected");
        return new BeeError(0);
    }

    public void destroy() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((BluetoothPeripheral) it.next()).destroy();
        }
        this.a.clear();
    }

    public BluetoothPeripheral getPeripheral(String str) {
        return (BluetoothPeripheral) this.a.get(str);
    }

    public boolean matchPeripheral(Peripheral peripheral) {
        BluetoothPeripheral bluetoothPeripheral;
        if (peripheral == null || (bluetoothPeripheral = this.b) == null) {
            return false;
        }
        return !bluetoothPeripheral.equals(peripheral);
    }

    public BluetoothPeripheral registerPeripheral(Context context, int i, String str, PeripheralCallback peripheralCallback) {
        return registerPeripheral(context, i, str, getPeripheralParameters(), peripheralCallback);
    }

    public void registerPeripheralCallback(String str, PeripheralCallback peripheralCallback) {
        if (peripheralCallback == null) {
            ZLogger.w("callback should not be null");
            return;
        }
        BluetoothPeripheral peripheral = getPeripheral(str);
        if (peripheral != null) {
            peripheral.registerPeripheralCallback(peripheralCallback);
        }
    }

    @Deprecated
    public BeeError sendCommand(Command command) {
        BluetoothPeripheral bluetoothPeripheral = this.b;
        return bluetoothPeripheral == null ? new BeeError(17) : bluetoothPeripheral.sendVendorCommand(command);
    }

    public void setupPeripheralParameters(PeripheralParameters peripheralParameters) {
        f = peripheralParameters;
    }

    public void unregisterPeripheral(String str) {
        BluetoothPeripheral bluetoothPeripheral = (BluetoothPeripheral) this.a.get(str);
        if (bluetoothPeripheral != null) {
            bluetoothPeripheral.unregisterPeripheralCallback(this.c);
            bluetoothPeripheral.destroy();
        }
        this.a.remove(str);
    }

    public BluetoothPeripheral registerPeripheral(Context context, int i, String str, PeripheralParameters peripheralParameters, PeripheralCallback peripheralCallback) {
        if (a(i, str)) {
            registerPeripheralCallback(str, peripheralCallback);
            changePeripheral(str);
            return this.b;
        }
        unregisterPeripheral(str);
        ZLogger.v(String.format(Locale.US, "register new peripheral(%d):%s ", Integer.valueOf(i), BluetoothHelper.formatAddress(str, true)));
        BluetoothPeripheral bluetoothSppPeripheral = i == 1 ? new BluetoothSppPeripheral(context, str, peripheralParameters) : new BluetoothGattPeripheral(context, str, peripheralParameters);
        this.a.put(str, bluetoothSppPeripheral);
        this.b = bluetoothSppPeripheral;
        registerPeripheralCallback(str, peripheralCallback);
        bluetoothSppPeripheral.registerPeripheralCallback(this.c);
        return bluetoothSppPeripheral;
    }

    @Deprecated
    public BluetoothPeripheral registerPeripheral(String str, BluetoothPeripheral bluetoothPeripheral, PeripheralCallback peripheralCallback) {
        if (!a(bluetoothPeripheral.getChannelType(), str)) {
            unregisterPeripheral(str);
            ZLogger.v("register new peripheral: " + BluetoothHelper.formatAddress(str, true));
            this.a.put(str, bluetoothPeripheral);
            this.b = bluetoothPeripheral;
            registerPeripheralCallback(str, peripheralCallback);
            bluetoothPeripheral.registerPeripheralCallback(this.c);
            return bluetoothPeripheral;
        }
        registerPeripheralCallback(str, peripheralCallback);
        return changePeripheral(str);
    }
}
