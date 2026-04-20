package com.realsil.sdk.bbpro.core.transportlayer;

import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;

/* JADX INFO: loaded from: classes4.dex */
public final class TransportLayerPacket {
    public static final int HEADER_LENGTH = 4;
    public static final byte SYNC_WORD = -86;
    public byte[] a;
    public byte b = 0;
    public byte c = 0;
    public int d = 0;
    public byte[] e = null;
    public int f = -1;
    public byte[] g = null;

    public static TransportLayerPacket builderPacket(byte[] bArr) {
        TransportLayerPacket transportLayerPacket = new TransportLayerPacket();
        if (transportLayerPacket.parse(bArr)) {
            return transportLayerPacket;
        }
        return null;
    }

    public static byte[] encode(int i, int i2, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (i2 & 255);
        bArr2[1] = (byte) ((i2 >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return encode(i, bArr2);
    }

    public static byte[] encodePayload(int i, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (i & 255);
        bArr2[1] = (byte) ((i >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return bArr2;
    }

    public int getOpcode() {
        return this.f;
    }

    public int getPacketLength() {
        return this.d + 4;
    }

    public byte[] getParameters() {
        return this.g;
    }

    public byte[] getPayload() {
        return this.e;
    }

    public byte getSeqNum() {
        return this.c;
    }

    public boolean isAckPkt() {
        return this.f == 0;
    }

    public boolean isAckRequired() {
        return this.f != 769;
    }

    public boolean parse(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            ZLogger.v("LT_LENGTH_ERROR");
            return false;
        }
        this.a = bArr;
        byte b = bArr[0];
        this.b = b;
        this.c = bArr[1];
        int i = ((bArr[3] << 8) | (bArr[2] & 255)) & 65535;
        this.d = i;
        if (b != -86) {
            ZLogger.v(String.format("LT_SYNCWORD_ERROR: %s", DataConverter.bytes2Hex(bArr)));
            return false;
        }
        if (i < 2) {
            ZLogger.v(String.format("LT_PAYLOAD_OPCODE_LENGTH_ERROR: %s", DataConverter.bytes2Hex(bArr)));
            return false;
        }
        if (bArr.length < i + 4) {
            ZLogger.v(String.format("LT_PAYLOAD_LENGTH_ERROR: %s", DataConverter.bytes2Hex(bArr)));
            return false;
        }
        byte[] bArr2 = new byte[i];
        this.e = bArr2;
        System.arraycopy(bArr, 4, bArr2, 0, i);
        byte[] bArr3 = this.e;
        this.f = ((bArr3[0] & 255) | (bArr3[1] << 8)) & 65535;
        int i2 = this.d - 2;
        byte[] bArr4 = new byte[i2];
        this.g = bArr4;
        System.arraycopy(bArr, 6, bArr4, 0, i2);
        return true;
    }

    public AckPacket toAckPacket() {
        return AckPacket.builder(this.g);
    }

    public static byte[] encode(int i, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 4];
        bArr2[0] = -86;
        bArr2[1] = (byte) i;
        bArr2[2] = (byte) (length & 255);
        bArr2[3] = (byte) ((length >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 4, length);
        }
        return bArr2;
    }
}
