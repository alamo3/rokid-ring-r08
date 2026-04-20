package com.realsil.sdk.core.bluetooth.connection.le;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import androidx.annotation.Keep;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.realsil.sdk.core.b.c;
import com.realsil.sdk.core.bluetooth.GlobalGatt;
import com.realsil.sdk.core.bluetooth.compat.BluetoothGattCompat;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.le.GattConnParams;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothGattClient extends BluetoothClient {
    public static final UUID CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID = UUID.fromString(c.CLIENT_CHARACTERISTIC_CONFIG);
    public static final int GATT_HEADER_SIZE = 3;
    public boolean k = false;
    public int l = 0;
    public boolean m = false;

    @Keep
    protected BluetoothGatt mBluetoothGatt;

    @Keep
    protected GattConnParams mGattConnParams;

    @Keep
    protected GlobalGatt mGlobalGatt;

    public final void a(long j) {
        synchronized (this.h) {
            try {
                try {
                    if (this.TVDBG) {
                        ZLogger.v("waitConnLock");
                    }
                    this.h.wait(j);
                } catch (InterruptedException unused) {
                    if (this.VDBG) {
                        ZLogger.v("wait conn lock interrupted: ");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public final void c() {
        super.c();
        this.mGattConnParams = new GattConnParams.Builder().build();
        GlobalGatt globalGatt = GlobalGatt.getInstance();
        this.mGlobalGatt = globalGatt;
        if (globalGatt == null) {
            GlobalGatt.initial(this.mContext);
            this.mGlobalGatt = GlobalGatt.getInstance();
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public synchronized void destroy() {
        super.destroy();
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public void disconnect() {
        super.disconnect();
        notifyConnLock();
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public boolean isConnected() {
        GlobalGatt globalGatt = this.mGlobalGatt;
        if (globalGatt == null) {
            return false;
        }
        return globalGatt.isConnected(this.mDeviceAddress);
    }

    public void notifyCccdEnabled(boolean z) {
        this.k = z;
        notifyConnLock();
    }

    public void notifyConnLock() {
        synchronized (this.h) {
            if (this.TVDBG) {
                ZLogger.v("notifyConnLock");
            }
            try {
                this.h.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    public void notifyConnLockWithState(int i) {
        synchronized (this.h) {
            try {
                if (this.l == i) {
                    try {
                        if (this.TVDBG) {
                            ZLogger.v("notifyConnLockWithState:" + i);
                        }
                        this.h.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized boolean readCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (bluetoothGattCharacteristic == null) {
            if (this.DBG) {
                ZLogger.w("characteristic can not be null.");
            }
            return false;
        }
        if (isConnected()) {
            this.mGlobalGatt.readCharacteristic(this.mDeviceAddress, bluetoothGattCharacteristic);
            return true;
        }
        if (this.DBG) {
            ZLogger.w("connection disconnected.");
        }
        return false;
    }

    public boolean setCharacteristicNotification(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z) {
        if (bluetoothGattCharacteristic == null) {
            ZLogger.w(this.DBG, "setCharacteristicNotification failed, characteristic can not be null");
            return false;
        }
        int properties = bluetoothGattCharacteristic.getProperties();
        if ((properties & 16) == 0) {
            ZLogger.w(this.DBG, "check properties failed: " + properties);
            return false;
        }
        if (this.mBluetoothGatt == null) {
            ZLogger.v(this.DBG, "device disconnected");
            return false;
        }
        this.k = false;
        if (this.VDBG) {
            ZLogger.v("setCharacteristicNotification(" + BluetoothHelper.formatAddress(this.mDeviceAddress, true) + ") - uuid:" + bluetoothGattCharacteristic.getUuid() + ", enabled:" + z + " ");
        }
        if (!this.mBluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z)) {
            ZLogger.w(this.DBG, "setCharacteristicNotification failed");
            return false;
        }
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(CLIENT_CHARACTERISTIC_CONFIG_DESCRIPTOR_UUID);
        if (descriptor == null) {
            ZLogger.w(this.DBG, "no descriptor exist");
            return false;
        }
        if (!BluetoothGattCompat.writeDescriptor(this.mBluetoothGatt, descriptor, z ? BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE : BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE)) {
            ZLogger.w(this.DBG, "writeDescriptor failed");
            return false;
        }
        if (!this.k) {
            a(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            if (!this.k && this.d) {
                ZLogger.w(this.DBG, "setCharacteristicNotification timeout");
                return false;
            }
        }
        return true;
    }

    public boolean writeCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, boolean z) {
        if (bluetoothGattCharacteristic == null) {
            if (this.DBG) {
                ZLogger.w("characteristic can not be null.");
            }
            return false;
        }
        if (!isConnected()) {
            if (this.DBG) {
                ZLogger.w("connection disconnected.");
            }
            return false;
        }
        if (z) {
            this.mGlobalGatt.writeCharacteristic(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
            return true;
        }
        this.mGlobalGatt.writeCharacteristicSync(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
        return true;
    }
}
