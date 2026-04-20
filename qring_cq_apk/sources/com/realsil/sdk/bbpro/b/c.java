package com.realsil.sdk.bbpro.b;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AppReq {
    public byte g;

    public static class b {
        public byte a;

        public b(int i) {
            this.a = (byte) (i & 255);
        }

        public c a() {
            return new c(this.a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{this.g}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3134;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3134;
    }

    public String toString() {
        return String.format("AssignAptTypeReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\taptType=0x%02X", Byte.valueOf(this.g)) + "\n}";
    }

    public c(byte b2) {
        this.g = b2;
    }
}
