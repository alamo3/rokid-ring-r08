package com.realsil.sdk.bbpro.llapt;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class SetLlAptScenarioChooseTryReq extends AppReq {
    public static final byte LL_APT_OFF = 0;
    public static final byte LL_APT_ON = 1;
    public byte a;
    public int b;
    public byte c;
    public int d;

    public static class Builder {
        public byte a;
        public int b;
        public byte c;
        public int d;

        public SetLlAptScenarioChooseTryReq build() {
            return new SetLlAptScenarioChooseTryReq(this.a, this.b, this.c, this.d);
        }

        public Builder lch(byte b, int i) {
            this.a = b;
            this.b = i;
            return this;
        }

        public Builder rch(byte b, int i) {
            this.c = b;
            this.d = i;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{this.a, (byte) this.b, this.c, (byte) this.d}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3127;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3127;
    }

    @NonNull
    public String toString() {
        return String.format("SetLlAptScenarioChooseTryReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format(Locale.US, "\n\tL=0x%02x-%d,R=0x%02x-%d)", Byte.valueOf(this.a), Integer.valueOf(this.b), Byte.valueOf(this.c), Integer.valueOf(this.d)) + "\n}";
    }

    public SetLlAptScenarioChooseTryReq(byte b, int i, byte b2, int i2) {
        this.a = b;
        this.b = i;
        this.c = b2;
        this.d = i2;
    }
}
