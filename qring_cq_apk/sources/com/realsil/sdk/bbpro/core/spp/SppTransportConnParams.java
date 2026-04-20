package com.realsil.sdk.bbpro.core.spp;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.os.ParcelUuid;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class SppTransportConnParams {
    public static final int TRANSPORT_AUTO = 0;
    public static final int TRANSPORT_VENDOR = 1;
    public String a;
    public BluetoothSocket b;
    public UUID c;
    public boolean d;
    public int e;
    public boolean f;
    public int g;
    public boolean h;
    public static final ParcelUuid WELL_KNOWN_SPP_UUID = ParcelUuid.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public static final UUID RTK_VENDOR_SPP_UUID = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");
    public static final UUID VENDOR_SPP_UUID = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");

    public static final class Builder {
        public String a;
        public BluetoothSocket b;
        public UUID c;
        public boolean d;
        public int e;
        public boolean f;
        public int g;
        public boolean h;

        public Builder(String str) {
            this.a = "";
            this.c = SppTransportConnParams.RTK_VENDOR_SPP_UUID;
            this.d = false;
            this.e = 0;
            this.f = true;
            this.g = 0;
            this.h = true;
            this.a = str;
        }

        public Builder bluetoothDevice(String str) {
            this.a = str;
            return this;
        }

        public Builder bluetoothSocket(BluetoothSocket bluetoothSocket) {
            this.b = bluetoothSocket;
            return this;
        }

        public SppTransportConnParams build() {
            return new SppTransportConnParams(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        public Builder createBond(boolean z, int i) {
            this.f = z;
            this.g = i;
            return this;
        }

        public Builder createConnectionIgnoreBondResult(boolean z) {
            this.h = z;
            return this;
        }

        public Builder freshUuid(boolean z) {
            this.d = z;
            return this;
        }

        public Builder transport(int i) {
            this.e = i;
            return this;
        }

        public Builder uuid(UUID uuid) {
            if (uuid != null) {
                this.c = uuid;
            }
            return this;
        }

        @Deprecated
        public Builder bluetoothDevice(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice.getAddress();
            return this;
        }

        public Builder(BluetoothSocket bluetoothSocket) {
            this.a = "";
            this.c = SppTransportConnParams.RTK_VENDOR_SPP_UUID;
            this.d = false;
            this.e = 0;
            this.f = true;
            this.g = 0;
            this.h = true;
            this.b = bluetoothSocket;
        }
    }

    public BluetoothSocket getBluetoothSocket() {
        return this.b;
    }

    public int getCreateBondTransport() {
        return this.g;
    }

    public String getDeviceAddress() {
        return this.a;
    }

    public int getTransport() {
        return this.e;
    }

    public UUID getUuid() {
        return this.c;
    }

    public boolean isCreateBondBeforeConnection() {
        return this.f;
    }

    public boolean isCreateConnectionIgnoreBondResult() {
        return this.h;
    }

    public boolean isFreshUuid() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SppTransportConnParams {\n");
        sb.append("\n\tdevice:");
        sb.append(BluetoothHelper.formatAddress(this.a, true));
        UUID uuid = this.c;
        if (uuid != null) {
            sb.append(String.format(Locale.US, "\n\tuuid:%s, fresh=%b, transport=%d", uuid.toString(), Boolean.valueOf(this.d), Integer.valueOf(this.e)));
        }
        sb.append(String.format(Locale.US, "\n\tcreateBond,transport=%d, beforeConnection=%b", Integer.valueOf(this.g), Boolean.valueOf(this.f)));
        sb.append("\n}");
        return sb.toString();
    }

    public SppTransportConnParams(String str, BluetoothSocket bluetoothSocket, UUID uuid, boolean z, int i, boolean z2, int i2, boolean z3) {
        this.a = str;
        this.b = bluetoothSocket;
        this.c = uuid;
        this.d = z;
        this.e = i;
        this.f = z2;
        this.g = i2;
        this.h = z3;
    }
}
