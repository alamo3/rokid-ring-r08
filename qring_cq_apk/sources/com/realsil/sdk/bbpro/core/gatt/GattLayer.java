package com.realsil.sdk.bbpro.core.gatt;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.gatt.GattTransportConnParams;
import com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClient;
import com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientCallback;
import com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl;
import com.realsil.sdk.core.logger.ZLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class GattLayer extends BluetoothGattClientImpl {
    public BluetoothGattCharacteristic u;
    public BluetoothGattCharacteristic v;
    public GattTransportConnParams w;

    public GattLayer(BluetoothGattClientCallback bluetoothGattClientCallback) {
        super(null, bluetoothGattClientCallback);
        this.w = new GattTransportConnParams.Builder().build();
    }

    public boolean connect(@NonNull GattTransportConnParams gattTransportConnParams) {
        this.w = gattTransportConnParams;
        ZLogger.v(gattTransportConnParams.toString());
        return connect(gattTransportConnParams.getConnParams());
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl
    public boolean enableCccd() {
        super.enableCccd();
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.v;
        if (bluetoothGattCharacteristic != null) {
            return setCharacteristicNotification(bluetoothGattCharacteristic, true);
        }
        return true;
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl
    public void processCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        super.processCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
        if (bluetoothGattCharacteristic.getUuid().equals(this.w.getRxUuid())) {
            dispatchDataReceived(bArr);
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl
    public void processDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        super.processDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
        if (i == 0) {
            if (BluetoothGattClient.CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID.equals(bluetoothGattDescriptor.getUuid()) && bluetoothGattDescriptor.getCharacteristic().getUuid().equals(this.v.getUuid())) {
                notifyCccdEnabled(true);
                return;
            }
            return;
        }
        if (this.DBG) {
            ZLogger.w("Descriptor write error: " + i);
        }
        notifyCccdEnabled(false);
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl
    public boolean processServices(BluetoothGatt bluetoothGatt) {
        BluetoothGattService service = bluetoothGatt.getService(this.w.getServiceUuid());
        if (service == null) {
            ZLogger.w("not find AUDIO_CONNECT_SERVICE_UUID:" + this.w.getServiceUuid());
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(this.w.getTxUuid());
        this.u = characteristic;
        if (characteristic == null) {
            ZLogger.w("not find BBPRO_TX_CHARACTERISTIC_UUID:" + this.w.getTxUuid());
            return false;
        }
        BluetoothGattCharacteristic characteristic2 = service.getCharacteristic(this.w.getRxUuid());
        this.v = characteristic2;
        if (characteristic2 != null) {
            return true;
        }
        ZLogger.w("not find BBPRO_RX_CHARACTERISTIC_UUID:" + this.w.getRxUuid());
        return false;
    }

    public boolean sendData(byte[] bArr) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.u;
        if (bluetoothGattCharacteristic != null) {
            this.mGlobalGatt.writeCharacteristicSync(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
            return true;
        }
        if (!this.DBG) {
            return false;
        }
        ZLogger.w("mTXCharacteristic == null.");
        return false;
    }
}
