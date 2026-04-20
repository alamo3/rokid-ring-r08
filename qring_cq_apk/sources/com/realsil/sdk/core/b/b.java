package com.realsil.sdk.core.b;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.realsil.sdk.core.bluetooth.compat.BluetoothProfileCompat;
import com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends BluetoothGattCallback {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    public final void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.a.a) {
            ZLogger.d(String.format(Locale.US, "<< onCharacteristicRead(%s): 0x%02X-%s, %s \n\t(%d)%s", BluetoothHelper.formatAddress(address, true), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid(), GattError.parse(i), Integer.valueOf(bArr.length), DataConverter.bytes2Hex(bArr)));
        }
        synchronized (this.a.k) {
            this.a.j = true;
            this.a.k.notifyAll();
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bArr, i);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        a(bluetoothGatt, bluetoothGattCharacteristic, value);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
        a(bluetoothGatt, bluetoothGattCharacteristic, bArr, i);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.a.b) {
            ZLogger.d(String.format(Locale.US, "<< onCharacteristicWrite(%s):%s 0x%02X-%s", BluetoothHelper.formatAddress(address, true), GattError.parse(i), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid()));
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (value != null) {
                ZLogger.d("<<(" + value.length + ")" + DataConverter.bytes2Hex(value));
            }
        }
        synchronized (this.a.k) {
            this.a.j = true;
            this.a.k.notifyAll();
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        BluetoothDevice device = bluetoothGatt.getDevice();
        if (device == null) {
            return;
        }
        String address = device.getAddress();
        boolean z = this.a.a;
        Locale locale = Locale.US;
        ZLogger.v(z, ">> onConnectionStateChange(" + BluetoothHelper.formatAddress(address, true) + "), status: " + GattError.parseConnectionError(i) + " , newState: " + BluetoothProfileCompat.parseProfileState(i2));
        if (i == 0 && i2 == 2) {
            this.a.i.put(address, 2);
            this.a.g.put(address, bluetoothGatt);
        } else {
            this.a.i.put(address, 0);
        }
        this.a.a(address, bluetoothGatt, i, i2);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        byte[] value = bluetoothGattDescriptor.getValue();
        if (value == null) {
            value = new byte[0];
        }
        a(bluetoothGatt, bluetoothGattDescriptor, i, value);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        String address = bluetoothGatt.getDevice().getAddress();
        UUID uuid = bluetoothGattDescriptor.getCharacteristic().getUuid();
        if (this.a.b) {
            byte[] value = bluetoothGattDescriptor.getValue();
            if (value != null) {
                Locale locale = Locale.US;
                ZLogger.d("<< onDescriptorWrite(" + BluetoothHelper.formatAddress(address, true) + "):" + GattError.parse(i) + " {\n\tCharacteristic:" + uuid + "\n\tDescriptor:" + bluetoothGattDescriptor.getUuid() + "\n\tvalue:(" + value.length + ")" + DataConverter.bytes2Hex(value) + "\n}");
            } else {
                Locale locale2 = Locale.US;
                ZLogger.d("<< onDescriptorWrite(" + BluetoothHelper.formatAddress(address, true) + "):" + GattError.parse(i) + " {\n\tCharacteristic:" + uuid + "\n\tDescriptor:" + bluetoothGattDescriptor.getUuid() + "}");
            }
        }
        synchronized (this.a.k) {
            this.a.j = true;
            this.a.k.notifyAll();
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
        String address = bluetoothGatt.getDevice().getAddress();
        Locale locale = Locale.US;
        ZLogger.d(">> onMtuChanged(" + GattError.parse(i2) + ") mtu=" + i + ", addr=" + BluetoothHelper.formatAddress(address, true));
        List list = (List) this.a.h.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onMtuChanged(bluetoothGatt, i, i2);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onPhyRead(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
        super.onPhyRead(bluetoothGatt, i, i2, i3);
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.a.a) {
            Locale locale = Locale.US;
            ZLogger.d("<< onPhyRead(" + BluetoothHelper.formatAddress(address, true) + ") " + GattError.parse(i3) + ": txPhy=" + i + ", rxPhy=" + i2);
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onPhyRead(bluetoothGatt, i, i2, i3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onPhyUpdate(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
        super.onPhyUpdate(bluetoothGatt, i, i2, i3);
        String address = bluetoothGatt.getDevice().getAddress();
        boolean z = this.a.a;
        Locale locale = Locale.US;
        ZLogger.d(z, ">> onPhyUpdate(" + BluetoothHelper.formatAddress(address, true) + ") " + GattError.parse(i3) + ": txPhy=" + i + ", rxPhy=" + i2);
        List list = (List) this.a.h.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onPhyUpdate(bluetoothGatt, i, i2, i3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
        super.onReadRemoteRssi(bluetoothGatt, i, i2);
        if (this.a.a) {
            String address = bluetoothGatt.getDevice().getAddress();
            Locale locale = Locale.US;
            ZLogger.v("onReadRemoteRssi(" + BluetoothHelper.formatAddress(address, true) + "):rssi=" + i + ", status=" + i2);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i) {
        super.onReliableWriteCompleted(bluetoothGatt, i);
        if (this.a.a) {
            String address = bluetoothGatt.getDevice().getAddress();
            Locale locale = Locale.US;
            ZLogger.v("onReliableWriteCompleted(" + BluetoothHelper.formatAddress(address, true) + "):status=" + i);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServiceChanged(BluetoothGatt bluetoothGatt) {
        super.onServiceChanged(bluetoothGatt);
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.a.a) {
            ZLogger.v("onServiceChanged(" + BluetoothHelper.formatAddress(address, true) + ")");
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onServiceChanged(bluetoothGatt);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        String address = bluetoothGatt.getDevice().getAddress();
        Locale locale = Locale.US;
        ZLogger.d(">> onServicesDiscovered(" + BluetoothHelper.formatAddress(address, true) + "), status=" + GattError.parse(i));
        if (c.DUMP_SERVICE) {
            ZLogger.v(BluetoothHelper.dumpBluetoothGattService(bluetoothGatt));
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onServicesDiscovered(bluetoothGatt, i);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        a(bluetoothGatt, bluetoothGattCharacteristic, value, i);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        a(bluetoothGatt, bluetoothGattCharacteristic, bArr);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i, byte[] bArr) {
        a(bluetoothGatt, bluetoothGattDescriptor, i, bArr);
    }

    public final void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.a.b) {
            ZLogger.d(String.format(Locale.US, ">> onCharacteristicChanged(%s):0x%02X-%s\n\t(%d)%s", BluetoothHelper.formatAddress(address, true), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bArr.length), DataConverter.bytes2Hex(bArr)));
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
        }
    }

    public final void a(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i, byte[] bArr) {
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.a.b) {
            Locale locale = Locale.US;
            ZLogger.d("<< onDescriptorRead(" + BluetoothHelper.formatAddress(address, true) + "):" + GattError.parse(i) + ", " + bluetoothGattDescriptor.getUuid() + "\n\t(" + bArr.length + ")" + DataConverter.bytes2Hex(bArr));
        }
        List list = (List) this.a.h.get(address);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BluetoothGattCallbackCompat) it.next()).onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i, bArr);
        }
    }
}
