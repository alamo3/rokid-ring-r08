package com.realsil.sdk.bbpro.core.gatt;

import android.content.Context;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayer;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientCallback;
import com.realsil.sdk.core.logger.ZLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class GattTransportLayer extends TransportLayer {
    public GattLayer u;
    public final BluetoothGattClientCallback v;

    public GattTransportLayer(Context context) {
        super(context);
        this.u = null;
        this.v = new BluetoothGattClientCallback() { // from class: com.realsil.sdk.bbpro.core.gatt.GattTransportLayer.1
            @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClientCallback
            public void onConnectionStateChanged(BluetoothClient bluetoothClient, int i, int i2) {
                super.onConnectionStateChanged(bluetoothClient, i, i2);
                if (i2 != 0 || i == 0) {
                    GattTransportLayer.this.b();
                }
                GattTransportLayer.this.dispatchConnectionStateChange(bluetoothClient.getDeviceAddress(), i);
            }

            @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClientCallback
            public void onDataReceive(BluetoothClient bluetoothClient, byte[] bArr) {
                GattTransportLayer.this.appendRxData(bArr);
            }
        };
        ZLogger.v("create GattTransportLayer");
        h();
    }

    public boolean connect(GattTransportConnParams gattTransportConnParams) {
        initConnector();
        return this.u.connect(gattTransportConnParams);
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void destroy() {
        super.destroy();
        GattLayer gattLayer = this.u;
        if (gattLayer != null) {
            gattLayer.destroy();
            this.u = null;
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void disconnect() {
        super.disconnect();
        GattLayer gattLayer = this.u;
        if (gattLayer != null) {
            gattLayer.closeGatt();
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public int getConnectionState() {
        GattLayer gattLayer = this.u;
        if (gattLayer != null) {
            return gattLayer.getConnectionState();
        }
        ZLogger.w(TransportLayer.D, "GattLayer == null");
        return 0;
    }

    public final GattLayer h() {
        if (this.u == null) {
            this.u = new GattLayer(this.v);
        }
        return this.u;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isConnected() {
        GattLayer gattLayer = this.u;
        if (gattLayer != null) {
            return gattLayer.getConnectionState() == 2;
        }
        ZLogger.w(TransportLayer.D, "GattLayer == null");
        return false;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isDisConnected() {
        GattLayer gattLayer = this.u;
        if (gattLayer != null) {
            return gattLayer.getConnectionState() == 0;
        }
        ZLogger.w(TransportLayer.D, "GattLayer == null");
        return false;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public synchronized boolean sendData(byte[] bArr) {
        GattLayer gattLayer = this.u;
        if (gattLayer == null) {
            return false;
        }
        return gattLayer.sendData(bArr);
    }
}
