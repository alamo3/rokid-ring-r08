package com.realsil.sdk.bbpro.c;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AppReq {
    public byte g;
    public int h;

    public static class b {
        public byte a = 0;
        public int b = 1;

        public b a(byte b) {
            this.a = b;
            return this;
        }

        public f a() {
            return new f(this.a, this.b);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        byte[] bArr = new byte[8];
        bArr[0] = this.g;
        bArr[1] = (byte) (this.h & 255);
        return new Command.Builder().writeType(3).packet(getCommandId(), bArr).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 33842;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 33842;
    }

    public String toString() {
        return String.format("StartAuthenticationReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tdeviceKeyStatus=0x%04X, version=0x%04X", Byte.valueOf(this.g), Integer.valueOf(this.h)) + "\n}";
    }

    public f(byte b2, int i) {
        this.g = b2;
        this.h = i;
    }
}
