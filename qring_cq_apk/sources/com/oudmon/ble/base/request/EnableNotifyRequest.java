package com.oudmon.ble.base.request;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.elvishew.xlog.XLog;
import com.realsil.sdk.core.b.c;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class EnableNotifyRequest extends BaseRequest {
    public UUID d;
    public boolean e;
    public ListenerCallback f;

    public interface ListenerCallback {
        void enable(boolean z);
    }

    public EnableNotifyRequest(UUID uuid, UUID uuid2, ListenerCallback listenerCallback) {
        super(uuid, uuid2);
        this.d = UUID.fromString(c.CLIENT_CHARACTERISTIC_CONFIG);
        this.e = true;
        this.f = listenerCallback;
    }

    @Override // com.oudmon.ble.base.request.BaseRequest
    public boolean execute(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (bluetoothGatt == null) {
            ListenerCallback listenerCallback = this.f;
            if (listenerCallback != null) {
                listenerCallback.enable(false);
            }
            return false;
        }
        if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, this.e)) {
            XLog.i("open local notify failed");
            ListenerCallback listenerCallback2 = this.f;
            if (listenerCallback2 != null) {
                listenerCallback2.enable(false);
            }
            return false;
        }
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(this.d);
        if (descriptor == null) {
            XLog.i("descriptor is null, execute failed");
            ListenerCallback listenerCallback3 = this.f;
            if (listenerCallback3 != null) {
                listenerCallback3.enable(false);
            }
            return false;
        }
        descriptor.setValue(this.e ? BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE : BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor);
        ListenerCallback listenerCallback4 = this.f;
        if (listenerCallback4 != null) {
            listenerCallback4.enable(zWriteDescriptor);
        }
        return zWriteDescriptor;
    }

    public boolean isEnable() {
        return this.e;
    }

    public void setEnable(boolean z) {
        this.e = z;
    }

    public EnableNotifyRequest(UUID uuid, UUID uuid2, boolean z) {
        super(uuid, uuid2);
        this.d = UUID.fromString(c.CLIENT_CHARACTERISTIC_CONFIG);
        this.e = z;
    }
}
