package com.realsil.sdk.bbpro.c;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.core.utility.DataConverter;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AppReq {
    public byte[] g;

    public static class b {
        public byte[] a = new byte[24];

        public b a(byte[] bArr) {
            this.a = bArr;
            return this;
        }

        public c a() {
            return new c(this.a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr = this.g;
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length];
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        return new Command.Builder().writeType(3).packet(getCommandId(), bArr2).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 33844;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 33844;
    }

    public String toString() {
        return String.format("ExchangeAuthDataReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tauthData=%s", DataConverter.bytes2Hex(this.g)) + "\n}";
    }

    public c(byte[] bArr) {
        this.g = bArr;
    }
}
