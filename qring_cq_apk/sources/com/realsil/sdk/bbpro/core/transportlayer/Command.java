package com.realsil.sdk.bbpro.core.transportlayer;

import com.google.android.gms.location.DeviceOrientationRequest;

/* JADX INFO: loaded from: classes4.dex */
public final class Command {
    public static final int DUMP_DATA_FORMAT_NORMAL = 0;
    public static final int DUMP_DATA_FORMAT_SEPARATE = 1;
    public static final int INVALID_OPCODE = 0;
    public static final int WRITE_TYPE_DEFAULT = 2;
    public static final int WRITE_TYPE_NO_RESPONSE = 1;
    public static final int WRITE_TYPE_WITH_RESPONSE = 2;
    public static final int WRITE_TYPE_WITH_RESPONSE_ACK = 2;
    public static final int WRITE_TYPE_WITH_RESPONSE_EVENT = 3;
    public String a;
    public int b;
    public int c;
    public boolean d;
    public boolean dumpDataEnabled;
    public int dumpDataFormat;
    public int e;
    public int f;
    public byte[] g;
    public int h;
    public long i;
    public long j;

    public static class Builder {
        public static final int DUMP_DATA_FORMAT_NORMAL = 0;
        public static final int DUMP_DATA_FORMAT_SEPARATE = 1;
        public String a;
        public byte[] b;
        public int c = 0;
        public int d = 0;
        public int e = 2;
        public boolean f = true;
        public boolean dumpDataEnabled = true;
        public int dumpDataFormat = 0;
        public int g = 2;
        public long h = 1000;
        public long i = DeviceOrientationRequest.OUTPUT_PERIOD_FAST;

        public Command build() {
            return new Command(this.a, this.e, this.f, this.c, this.d, this.b, this.g, this.h, this.dumpDataEnabled, this.dumpDataFormat, this.i);
        }

        public Builder commandId(int i) {
            this.c = i;
            return this;
        }

        public Builder dst(String str) {
            this.a = str;
            return this;
        }

        public Builder dump(boolean z, int i) {
            this.dumpDataEnabled = z;
            this.dumpDataFormat = i;
            return this;
        }

        public Builder eventId(int i) {
            this.d = i;
            return this;
        }

        public Builder flush(boolean z) {
            this.f = z;
            return this;
        }

        public Builder packet(int i, byte[] bArr) {
            this.c = i;
            this.b = TransportLayerPacket.encodePayload(i, bArr);
            return this;
        }

        public Builder payload(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Deprecated
        public Builder retransCount(int i) {
            this.g = i;
            return this;
        }

        public Builder retransmitCount(int i) {
            this.g = i;
            return this;
        }

        public Builder timeout(long j) {
            this.h = j;
            return this;
        }

        public Builder withEvent(long j) {
            this.i = j;
            return this;
        }

        public Builder writeType(int i) {
            this.e = i;
            return this;
        }
    }

    public byte[] encode() {
        return TransportLayerPacket.encode(this.b, this.g);
    }

    public int getCommandId() {
        return this.e;
    }

    public String getDst() {
        return this.a;
    }

    public int getDumpDataFormat() {
        return this.dumpDataFormat;
    }

    public int getEventId() {
        return this.f;
    }

    public byte[] getPayload() {
        return this.g;
    }

    public int getPayloadLength() {
        byte[] bArr = this.g;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public long getResponseTimeout() {
        return this.j;
    }

    public int getRetransmitCount() {
        return this.h;
    }

    public long getTimeout() {
        return this.i;
    }

    public int getWriteType() {
        return this.c;
    }

    public boolean isCommandIdAvailable() {
        return this.e != 0;
    }

    public boolean isDumpDataEnabled() {
        return this.dumpDataEnabled;
    }

    public boolean isFlushEnabled() {
        return this.d;
    }

    public void setSn(int i) {
        this.b = i;
    }

    public Command(String str, int i, boolean z, int i2, int i3, byte[] bArr, int i4, long j, boolean z2, int i5, long j2) {
        this.a = str;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = bArr;
        this.h = i4;
        this.i = j;
        this.dumpDataEnabled = z2;
        this.dumpDataFormat = i5;
        this.j = j2;
    }

    public byte[] encode(int i) {
        return TransportLayerPacket.encode(i, this.g);
    }
}
