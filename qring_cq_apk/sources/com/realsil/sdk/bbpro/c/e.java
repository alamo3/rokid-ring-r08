package com.realsil.sdk.bbpro.c;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.core.utility.DataConverter;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends AppReq {
    public byte[] g;

    public static class b {
        public byte[] a = new byte[48];

        public b a(byte[] bArr) {
            this.a = bArr;
            return this;
        }

        public e a() {
            return new e(this.a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr = this.g;
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (length & 255);
        bArr2[1] = (byte) ((length >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return new Command.Builder().writeType(3).packet(getCommandId(), bArr2).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 33843;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 33843;
    }

    public String toString() {
        return String.format("ExchangeKeyReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tpublicKey=%s", DataConverter.bytes2Hex(this.g)) + "\n}";
    }

    public e(byte[] bArr) {
        this.g = bArr;
    }
}
