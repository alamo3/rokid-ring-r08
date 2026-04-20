package com.realsil.sdk.bbpro.core.gatt;

import androidx.annotation.NonNull;
import com.realsil.sdk.core.bluetooth.compat.BluetoothUuidCompat;
import com.realsil.sdk.core.bluetooth.connection.le.GattConnParams;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class GattTransportConnParams {
    public static final UUID f = UUID.fromString("000002FD-3C17-D293-8E48-14FE2E4DA212");
    public static final UUID g = BluetoothUuidCompat.fromShortValue(64771);
    public static final UUID h = BluetoothUuidCompat.fromShortValue(64772);
    public String a;
    public UUID b;
    public UUID c;
    public UUID d;
    public GattConnParams e;

    public GattConnParams getConnParams() {
        return this.e;
    }

    public String getDeviceAddress() {
        return this.a;
    }

    public UUID getRxUuid() {
        return this.d;
    }

    public UUID getServiceUuid() {
        return this.b;
    }

    public UUID getTxUuid() {
        return this.c;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GattTransportConnParams {\n");
        sb.append("\n\tdevice:");
        sb.append(BluetoothHelper.formatAddress(this.a, true));
        sb.append(String.format("\n\tserviceUuid=%s", this.b));
        sb.append(String.format("\n\ttxUuid=%s, rxUuid=%s", this.c, this.d));
        GattConnParams gattConnParams = this.e;
        if (gattConnParams != null) {
            sb.append(gattConnParams.toString());
        }
        sb.append("\n}");
        return sb.toString();
    }

    public GattTransportConnParams(String str, UUID uuid, UUID uuid2, UUID uuid3, GattConnParams gattConnParams) {
        this.a = str;
        this.b = uuid;
        this.c = uuid2;
        this.d = uuid3;
        this.e = gattConnParams;
    }

    public static final class Builder {
        public String a;
        public UUID b;
        public UUID c;
        public UUID d;
        public GattConnParams e;

        public Builder() {
            this.a = "";
            this.b = GattTransportConnParams.f;
            this.c = GattTransportConnParams.g;
            this.d = GattTransportConnParams.h;
        }

        public GattTransportConnParams build() {
            if (this.e == null) {
                this.e = new GattConnParams.Builder().address(this.a).build();
            }
            return new GattTransportConnParams(this.a, this.b, this.c, this.d, this.e);
        }

        public Builder connParams(GattConnParams gattConnParams) {
            this.e = gattConnParams;
            return this;
        }

        public Builder rxUuid(UUID uuid) {
            this.d = uuid;
            return this;
        }

        public Builder serviceUuid(UUID uuid) {
            this.b = uuid;
            return this;
        }

        public Builder txUuid(UUID uuid) {
            this.c = uuid;
            return this;
        }

        public Builder(String str) {
            this.a = "";
            this.b = GattTransportConnParams.f;
            this.c = GattTransportConnParams.g;
            this.d = GattTransportConnParams.h;
            this.a = str;
        }
    }
}
