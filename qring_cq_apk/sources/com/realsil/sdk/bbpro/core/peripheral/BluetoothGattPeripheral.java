package com.realsil.sdk.bbpro.core.peripheral;

import android.content.Context;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.gatt.GattTransportConnParams;
import com.realsil.sdk.bbpro.core.gatt.GattTransportLayer;
import com.realsil.sdk.core.logger.ZLogger;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothGattPeripheral extends BluetoothPeripheral {
    public GattTransportConnParams n;

    public BluetoothGattPeripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        super(context, str, peripheralParameters);
    }

    public final boolean a(GattTransportConnParams gattTransportConnParams) {
        updateConnectionState(1);
        this.mDeviceAddress = gattTransportConnParams.getDeviceAddress();
        boolean zConnect = c().connect(gattTransportConnParams);
        if (!zConnect) {
            ZLogger.d("peripheral connect failed");
            updateConnectionState(0);
        }
        return zConnect;
    }

    public final /* synthetic */ void b(GattTransportConnParams gattTransportConnParams) {
        this.connectProcedureRunning = true;
        a(gattTransportConnParams);
        this.connectProcedureRunning = false;
    }

    public synchronized GattTransportLayer c() {
        try {
            if (this.mTransportLayer == null) {
                GattTransportLayer gattTransportLayer = new GattTransportLayer(this.mContext);
                this.mTransportLayer = gattTransportLayer;
                gattTransportLayer.register(this.mTransportCallback);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (GattTransportLayer) this.mTransportLayer;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int getChannelType() {
        return 0;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int reconnect() {
        GattTransportConnParams gattTransportConnParams = this.n;
        return gattTransportConnParams != null ? startConnect(gattTransportConnParams) : super.reconnect();
    }

    public int startConnect(@NonNull final GattTransportConnParams gattTransportConnParams) {
        if (this.connectProcedureRunning) {
            ZLogger.w("connectProcedureRunning is true");
            return gattTransportConnParams.getDeviceAddress().equals(this.mDeviceAddress) ? 0 : 1;
        }
        this.n = gattTransportConnParams;
        this.mDeviceAddress = gattTransportConnParams.getDeviceAddress();
        a(new Runnable() { // from class: com.realsil.sdk.bbpro.n8.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(gattTransportConnParams);
            }
        });
        return 0;
    }
}
