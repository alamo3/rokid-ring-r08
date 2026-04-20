package com.realsil.sdk.core.bluetooth.scanner;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.realsil.sdk.core.bluetooth.compat.BluetoothUuidCompat;
import com.realsil.sdk.core.bluetooth.scanner.compat.CompatScanFilter;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public class ExtendedBluetoothDevice {
    public static final boolean DEVICE_IS_BONDED = true;
    public static final boolean DEVICE_NOT_BONDED = false;
    public static final int NO_RSSI = -1000;
    public static final ParcelUuid c;
    public static final byte[] d;
    public static final byte[] e;
    public int a;
    public boolean b;
    public BluetoothDevice device;
    public boolean isBonded;
    public boolean isConnected;
    public boolean isMatterSupported;
    public String name;
    public int rssi;
    public byte[] scanRecord;
    public SpecScanRecord specScanRecord;
    public long timestamp;
    public long updateTime;

    public static class AddressComparator {
        public String address;

        public boolean equals(Object obj) {
            return obj instanceof ExtendedBluetoothDevice ? this.address.equals(((ExtendedBluetoothDevice) obj).device.getAddress()) : super.equals(obj);
        }
    }

    static {
        new ParcelUuid(BluetoothUuidCompat.fromShortValue(65526));
        ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
        c = ParcelUuid.fromString("0000fff6-0000-1000-8000-00805f9b34fb");
        d = new byte[]{0};
        e = new byte[]{0};
    }

    public ExtendedBluetoothDevice(BluetoothDevice bluetoothDevice, String str) {
        this(bluetoothDevice, str, NO_RSSI, false, false, null);
    }

    public boolean equals(Object obj) {
        return obj instanceof ExtendedBluetoothDevice ? this.device.getAddress().equals(((ExtendedBluetoothDevice) obj).device.getAddress()) : super.equals(obj);
    }

    public int getConnectState() {
        return this.a;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public String getName() {
        return this.name;
    }

    public int getRssi() {
        return this.rssi;
    }

    public byte[] getScanRecord() {
        return this.scanRecord;
    }

    public SpecScanRecord getSpecScanRecord() {
        return this.specScanRecord;
    }

    public boolean isBonded() {
        return this.isBonded;
    }

    public boolean isConnect() {
        return this.isConnected;
    }

    public boolean isHogp() {
        return this.b;
    }

    public boolean isUpdateExpired() {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        long j = this.updateTime;
        return timeInMillis >= j && timeInMillis - j > 10000;
    }

    public void setBonded(boolean z) {
        this.isBonded = z;
    }

    public void setConnect(boolean z) {
        this.isConnected = z;
    }

    public void setConnectState(int i) {
        this.a = i;
        this.isConnected = i == 2;
    }

    public void setDevice(BluetoothDevice bluetoothDevice) {
        this.device = bluetoothDevice;
    }

    public void setHogp(boolean z) {
        this.b = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRssi(int i) {
        this.rssi = i;
    }

    public void setScanRecord(byte[] bArr) {
        this.scanRecord = bArr;
        SpecScanRecord fromBytes = SpecScanRecord.parseFromBytes(bArr);
        this.specScanRecord = fromBytes;
        if (fromBytes != null) {
            if (fromBytes.getServiceUuids() != null) {
                this.b = this.specScanRecord.getServiceUuids().contains(BluetoothUuidCompat.HOGP);
            }
            this.isMatterSupported = CompatScanFilter.matchesPartialData(d, e, this.specScanRecord.getServiceData(c));
        }
    }

    public ExtendedBluetoothDevice(BluetoothDevice bluetoothDevice, String str, int i) {
        this(bluetoothDevice, str, i, false, false, null);
    }

    public ExtendedBluetoothDevice(BluetoothDevice bluetoothDevice, String str, int i, boolean z, boolean z2) {
        this(bluetoothDevice, str, i, z, z2, null);
    }

    public boolean isUpdateExpired(long j) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        long j2 = this.updateTime;
        return timeInMillis >= j2 && timeInMillis - j2 > j;
    }

    public ExtendedBluetoothDevice(BluetoothDevice bluetoothDevice, String str, int i, boolean z, boolean z2, byte[] bArr) {
        this.updateTime = 0L;
        this.isMatterSupported = false;
        this.device = bluetoothDevice;
        this.name = str;
        this.rssi = i;
        this.isBonded = z;
        this.isConnected = z2;
        setScanRecord(bArr);
        this.updateTime = Calendar.getInstance().getTimeInMillis();
    }
}
