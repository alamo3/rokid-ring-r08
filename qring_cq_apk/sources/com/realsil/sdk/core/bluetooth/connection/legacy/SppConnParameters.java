package com.realsil.sdk.core.bluetooth.connection.legacy;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import androidx.annotation.NonNull;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class SppConnParameters {
    public final String a;
    public final BluetoothSocket b;
    public final UUID c;
    public final boolean d;
    public static final UUID WELL_KNOWN_SPP_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public static final UUID VENDOR_SPP_UUID = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");

    public SppConnParameters(String str, BluetoothSocket bluetoothSocket, UUID uuid, boolean z) {
        this.a = str;
        this.b = bluetoothSocket;
        this.c = uuid;
        this.d = z;
    }

    public BluetoothSocket getBluetoothSocket() {
        return this.b;
    }

    public String getDeviceAddress() {
        return this.a;
    }

    public UUID getUuid() {
        return this.c;
    }

    public boolean isFreshUuid() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SppConnParameters{\n\tdevice:");
        sb.append(BluetoothHelper.formatAddress(this.a, true));
        if (this.c != null) {
            sb.append("\n\tuuid:");
            sb.append(this.c.toString());
        }
        sb.append("\n\tfreshUuid:");
        sb.append(this.d);
        if (this.b != null) {
            sb.append("\n\tsocket:");
            sb.append(this.b.getRemoteDevice());
        }
        sb.append("\n}");
        return sb.toString();
    }

    public static final class Builder {
        public final String a;
        public BluetoothSocket b;
        public UUID c = SppConnParameters.VENDOR_SPP_UUID;
        public boolean d = false;

        @Deprecated
        public Builder(@NonNull BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice.getAddress();
        }

        public Builder bluetoothSocket(BluetoothSocket bluetoothSocket) {
            this.b = bluetoothSocket;
            return this;
        }

        public SppConnParameters build() {
            return new SppConnParameters(this.a, this.b, this.c, this.d);
        }

        public Builder freshUuid(boolean z) {
            this.d = z;
            return this;
        }

        public Builder uuid(UUID uuid) {
            if (uuid != null) {
                this.c = uuid;
            }
            return this;
        }

        public Builder(@NonNull String str) {
            this.a = str;
        }
    }
}
