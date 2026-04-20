package com.realsil.sdk.bbpro.core.transportlayer;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.ParcelUuid;
import com.realsil.sdk.bbpro.core.Utils;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.realsil.sdk.core.bluetooth.compat.BluetoothDeviceCompat;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.legacy.BluetoothSpp;
import com.realsil.sdk.core.bluetooth.connection.legacy.BluetoothSppCallback;
import com.realsil.sdk.core.bluetooth.connection.legacy.SppConnParameters;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class SppTransportLayer extends TransportLayer {
    public BluetoothSpp u;
    public UUID v;
    public final BluetoothSppCallback w;

    public SppTransportLayer(Context context) {
        super(context);
        this.v = SppTransportConnParams.RTK_VENDOR_SPP_UUID;
        this.w = new BluetoothSppCallback() { // from class: com.realsil.sdk.bbpro.core.transportlayer.SppTransportLayer.1
            @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClientCallback
            public void onConnectionStateChanged(BluetoothClient bluetoothClient, int i, int i2) {
                super.onConnectionStateChanged(bluetoothClient, i, i2);
                if (i2 != 0 || i == 0) {
                    SppTransportLayer.this.b();
                }
                SppTransportLayer.this.dispatchConnectionStateChange(bluetoothClient.getDeviceAddress(), i);
            }

            @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClientCallback
            public void onDataReceive(BluetoothClient bluetoothClient, byte[] bArr) {
                SppTransportLayer.this.appendRxData(bArr);
            }
        };
    }

    public final boolean a(String str, BluetoothSocket bluetoothSocket, UUID uuid, int i) {
        if (str == null) {
            ZLogger.v("address can not be null or empty");
            return false;
        }
        if (h().isConnected(str)) {
            BluetoothSppCallback bluetoothSppCallback = this.w;
            if (bluetoothSppCallback != null) {
                bluetoothSppCallback.onConnectionStateChanged(h(), 2, 0);
            }
            return true;
        }
        initConnector();
        BluetoothDevice bluetoothDeviceA = a(str);
        if (TransportLayer.VDBG) {
            BluetoothDeviceCompat.dumpSupportedUuids(bluetoothDeviceA);
        }
        ParcelUuid uuid2 = Utils.getUuid(bluetoothDeviceA.getUuids(), uuid, true);
        if (uuid2 != null) {
            ZLogger.v(TransportLayer.D, "use pref spp: " + uuid);
        } else {
            if (i == 1) {
                ZLogger.w(TransportLayer.D, "not find pref spp: " + uuid);
                return false;
            }
            uuid2 = SppTransportConnParams.WELL_KNOWN_SPP_UUID;
            ZLogger.v(TransportLayer.D, "use well-known spp: " + uuid2.toString());
        }
        this.v = uuid2.getUuid();
        return h().connect(new SppConnParameters.Builder(str).bluetoothSocket(bluetoothSocket).uuid(uuid2.getUuid()).build());
    }

    @Deprecated
    public boolean connect(BluetoothDevice bluetoothDevice, BluetoothSocket bluetoothSocket) {
        return a(bluetoothDevice.getAddress(), bluetoothSocket, this.v, 0);
    }

    public void destory() {
        destroy();
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void destroy() {
        super.destroy();
        BluetoothSpp bluetoothSpp = this.u;
        if (bluetoothSpp != null) {
            bluetoothSpp.destroy();
            this.u = null;
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void disconnect() {
        super.disconnect();
        BluetoothSpp bluetoothSpp = this.u;
        if (bluetoothSpp != null) {
            bluetoothSpp.stop();
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public int getConnectionState() {
        return h().getConnectionState();
    }

    public final BluetoothSpp h() {
        if (this.u == null) {
            this.u = new BluetoothSpp(this.w);
        }
        return this.u;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isConnected() {
        BluetoothSpp bluetoothSpp = this.u;
        if (bluetoothSpp == null) {
            return false;
        }
        return bluetoothSpp.isConnected();
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isDisConnected() {
        return this.u != null && h().getConnectionState() == 0;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public synchronized boolean transmitCommand(Command command) {
        return h().write(command.encode(), command.isFlushEnabled());
    }

    @Deprecated
    public boolean connect(BluetoothDevice bluetoothDevice, BluetoothSocket bluetoothSocket, UUID uuid) {
        return a(bluetoothDevice.getAddress(), bluetoothSocket, uuid, 0);
    }

    public boolean connect(SppTransportConnParams sppTransportConnParams) {
        if (sppTransportConnParams == null) {
            ZLogger.w("connParams can not be null");
            return false;
        }
        return a(sppTransportConnParams.getDeviceAddress(), sppTransportConnParams.getBluetoothSocket(), sppTransportConnParams.getUuid(), sppTransportConnParams.getTransport());
    }
}
