package com.realsil.sdk.bbpro.core.peripheral;

import android.bluetooth.BluetoothSocket;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.gatt.GattTransportConnParams;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralParameters;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class ConnectionParameters {
    public static final int CHANNEL_TYPE_GATT = 0;
    public static final int CHANNEL_TYPE_SPP = 1;
    public static final int CHANNEL_TYPE_TCP = 2;
    public static final int CHANNEL_TYPE_UDP = 3;
    public String a;
    public int b;
    public GattTransportConnParams c;
    public SppTransportConnParams d;
    public PeripheralParameters e;
    public static final UUID WELL_KNOWN_SPP_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public static final UUID VENDOR_SPP_UUID = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");

    public int getChannelType() {
        return this.b;
    }

    public String getDeviceAddress() {
        return this.a;
    }

    public GattTransportConnParams getGattTransportConnParams() {
        return this.c;
    }

    public PeripheralParameters getPeripheralParameters() {
        return this.e;
    }

    public SppTransportConnParams getSppTransportConnParams() {
        return this.d;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ConnectionParameters{\n");
        sb.append("\n\tdevice:");
        sb.append(BluetoothHelper.formatAddress(this.a, true));
        sb.append("\n\tchannelType=");
        sb.append(this.b);
        if (this.b == 0) {
            GattTransportConnParams gattTransportConnParams = this.c;
            if (gattTransportConnParams != null) {
                sb.append(String.format("\n\t%s", gattTransportConnParams.toString()));
            }
        } else {
            SppTransportConnParams sppTransportConnParams = this.d;
            if (sppTransportConnParams != null) {
                sb.append(String.format("\n\t%s", sppTransportConnParams.toString()));
            }
        }
        PeripheralParameters peripheralParameters = this.e;
        if (peripheralParameters != null) {
            sb.append(String.format("\n\t%s", peripheralParameters.toString()));
        }
        sb.append("\n}");
        return sb.toString();
    }

    public ConnectionParameters(String str, int i, GattTransportConnParams gattTransportConnParams, SppTransportConnParams sppTransportConnParams, PeripheralParameters peripheralParameters) {
        this.a = str;
        this.b = i;
        this.c = gattTransportConnParams;
        this.d = sppTransportConnParams;
        this.e = peripheralParameters;
    }

    public static final class Builder {
        public String a;
        public BluetoothSocket b;
        public int c;
        public GattTransportConnParams d;
        public UUID e;
        public boolean f;
        public int g;
        public SppTransportConnParams h;
        public PeripheralParameters i;

        public Builder(@NonNull String str) {
            this.c = 1;
            this.e = SppTransportConnParams.VENDOR_SPP_UUID;
            this.f = false;
            this.g = 0;
            this.a = str;
        }

        public Builder bluetoothDevice(@NonNull String str) {
            this.a = str;
            return this;
        }

        @Deprecated
        public Builder bluetoothSocket(BluetoothSocket bluetoothSocket) {
            this.b = bluetoothSocket;
            return this;
        }

        public ConnectionParameters build() {
            if (this.d == null) {
                this.d = new GattTransportConnParams.Builder(this.a).build();
            }
            if (this.h == null) {
                this.h = new SppTransportConnParams.Builder(this.a).bluetoothSocket(this.b).uuid(this.e).freshUuid(this.f).transport(this.g).build();
            }
            if (this.i == null) {
                this.i = new PeripheralParameters.Builder().build();
            }
            return new ConnectionParameters(this.a, this.c, this.d, this.h, this.i);
        }

        public Builder channelType(int i) {
            this.c = i;
            return this;
        }

        @Deprecated
        public Builder freshUuid(boolean z) {
            this.f = z;
            return this;
        }

        public Builder gattTransportConnParams(GattTransportConnParams gattTransportConnParams) {
            this.d = gattTransportConnParams;
            return this;
        }

        public Builder peripheralParameters(PeripheralParameters peripheralParameters) {
            this.i = peripheralParameters;
            return this;
        }

        public Builder sppTransportConnParams(SppTransportConnParams sppTransportConnParams) {
            this.h = sppTransportConnParams;
            return this;
        }

        @Deprecated
        public Builder transport(int i) {
            this.g = i;
            return this;
        }

        @Deprecated
        public Builder uuid(UUID uuid) {
            if (uuid != null) {
                this.e = uuid;
            }
            return this;
        }

        public Builder(int i, @NonNull String str) {
            this.c = 1;
            this.e = SppTransportConnParams.VENDOR_SPP_UUID;
            this.f = false;
            this.g = 0;
            this.c = i;
            this.a = str;
        }

        public Builder(@NonNull BluetoothSocket bluetoothSocket) {
            this.c = 1;
            this.e = SppTransportConnParams.VENDOR_SPP_UUID;
            this.f = false;
            this.g = 0;
            this.c = 1;
            this.b = bluetoothSocket;
        }
    }
}
