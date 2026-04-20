package com.realsil.sdk.bbpro.core.peripheral;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.realsil.sdk.bbpro.core.Utils;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.realsil.sdk.bbpro.core.transportlayer.SppTransportLayer;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.compat.RtkContextCompat;
import com.realsil.sdk.core.logger.ZLogger;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothSppPeripheral extends BluetoothPeripheral {
    public SppTransportConnParams n;
    public final Object o;
    public InnerBroadcastReceiver p;

    public class InnerBroadcastReceiver extends BroadcastReceiver {
        public InnerBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.device.action.UUID".equals(intent.getAction())) {
                if (BluetoothSppPeripheral.this.isDeviceChanged((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE"))) {
                    return;
                }
                ZLogger.v(Peripheral.DBG, "uuid update.");
                synchronized (BluetoothSppPeripheral.this.o) {
                    BluetoothSppPeripheral.this.o.notifyAll();
                }
            }
        }
    }

    public BluetoothSppPeripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        super(context, str, peripheralParameters);
        this.o = new Object();
        d();
    }

    public synchronized SppTransportLayer c() {
        try {
            if (this.mTransportLayer == null) {
                ZLogger.d(Peripheral.DBG, "create SppTransportLayer");
                SppTransportLayer sppTransportLayer = new SppTransportLayer(this.mContext);
                this.mTransportLayer = sppTransportLayer;
                sppTransportLayer.register(this.mTransportCallback);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (SppTransportLayer) this.mTransportLayer;
    }

    public final boolean d(BluetoothDevice bluetoothDevice) {
        if (!bluetoothDevice.fetchUuidsWithSdp()) {
            ZLogger.d("fetchUuidsWithSdp failed");
            return false;
        }
        try {
            synchronized (this.o) {
                this.o.wait(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            }
            return true;
        } catch (InterruptedException e) {
            ZLogger.w(e.getMessage());
            return true;
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral, com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void destroy() {
        super.destroy();
        e();
    }

    public final void e() {
        try {
            this.mContext.unregisterReceiver(this.p);
        } catch (Exception e) {
            ZLogger.w(e.getMessage());
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int getChannelType() {
        return 1;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int reconnect() {
        SppTransportConnParams sppTransportConnParams = this.n;
        return sppTransportConnParams != null ? startConnect(sppTransportConnParams) : super.reconnect();
    }

    public int startConnect(@NonNull final SppTransportConnParams sppTransportConnParams) {
        ZLogger.v(Peripheral.VDBG, sppTransportConnParams.toString());
        this.n = sppTransportConnParams;
        final BluetoothDevice bluetoothDeviceA = a(sppTransportConnParams.getDeviceAddress());
        if (bluetoothDeviceA == null) {
            return 48;
        }
        if (isActiveDevice(bluetoothDeviceA)) {
            if (isConnected()) {
                if (Peripheral.DBG) {
                    ZLogger.d("device " + BluetoothHelper.formatAddress(bluetoothDeviceA.getAddress(), true) + " already connected");
                }
                updateConnectionState(2);
                return 0;
            }
            if (this.b == 1) {
                if (Peripheral.DBG) {
                    ZLogger.d("device " + BluetoothHelper.formatAddress(bluetoothDeviceA.getAddress(), true) + " is already in connecting");
                }
                return 0;
            }
        } else if (this.b == 1) {
            if (Peripheral.DBG) {
                ZLogger.d("old device " + BluetoothHelper.formatAddress(bluetoothDeviceA.getAddress(), true) + " is already in connecting");
            }
            disconnect();
            return 1;
        }
        a(new Runnable() { // from class: com.realsil.sdk.bbpro.n8.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(bluetoothDeviceA, sppTransportConnParams);
            }
        });
        return 0;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void updateConnectionState(int i) {
        super.updateConnectionState(i);
    }

    public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, SppTransportConnParams sppTransportConnParams) {
        if (!b(bluetoothDevice) && sppTransportConnParams.isCreateBondBeforeConnection()) {
            a(bluetoothDevice, sppTransportConnParams.getCreateBondTransport());
        }
        a(bluetoothDevice);
        if (!b(bluetoothDevice) && !sppTransportConnParams.isCreateConnectionIgnoreBondResult()) {
            updateConnectionState(2);
            return;
        }
        if (!Utils.checkUuid(bluetoothDevice.getUuids(), sppTransportConnParams.getUuid(), true) && sppTransportConnParams.isFreshUuid()) {
            d(bluetoothDevice);
        }
        a(sppTransportConnParams);
    }

    public final void d() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.UUID");
        InnerBroadcastReceiver innerBroadcastReceiver = new InnerBroadcastReceiver();
        this.p = innerBroadcastReceiver;
        RtkContextCompat.registerReceiver(this.mContext, innerBroadcastReceiver, intentFilter);
    }

    public final boolean a(SppTransportConnParams sppTransportConnParams) {
        updateConnectionState(1);
        this.mDeviceAddress = sppTransportConnParams.getDeviceAddress();
        boolean zConnect = c().connect(sppTransportConnParams);
        if (!zConnect) {
            ZLogger.d(Peripheral.DBG, "peripheral connect failed");
            updateConnectionState(0);
        }
        return zConnect;
    }
}
