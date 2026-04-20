package com.realsil.sdk.bbpro.g;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends AppReq {
    public byte g;

    public static class b {
        public byte a;

        public b(byte b) {
            this.a = b;
        }

        public a a() {
            return new a(this.a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{this.g}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3106;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3106;
    }

    public String toString() {
        return String.format("GetLlAptInfoReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format(Locale.US, "\n\tType=0x%02x", Byte.valueOf(this.g)) + "\n}";
    }

    public a(byte b2) {
        this.g = b2;
    }
}
