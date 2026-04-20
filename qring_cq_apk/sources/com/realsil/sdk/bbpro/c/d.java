package com.realsil.sdk.bbpro.c;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.core.utility.DataConverter;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends AppReq {
    public byte[] g;

    public static class b {
        public byte[] a = new byte[32];

        public b a(byte[] bArr) {
            this.a = bArr;
            return this;
        }

        public d a() {
            return new d(this.a);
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
        return new Command.Builder().writeType(2).packet(getCommandId(), bArr2).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 33845;
    }

    public String toString() {
        return String.format("ExchangeEncryptedAuthDataReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tauthData=%s", DataConverter.bytes2Hex(this.g)) + "\n}";
    }

    public d(byte[] bArr) {
        this.g = bArr;
    }
}
