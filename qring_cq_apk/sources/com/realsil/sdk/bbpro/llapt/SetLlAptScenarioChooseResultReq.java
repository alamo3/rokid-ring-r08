package com.realsil.sdk.bbpro.llapt;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class SetLlAptScenarioChooseResultReq extends AppReq {
    public int a;
    public int b;

    public static class Builder {
        public int a;
        public int b;

        public SetLlAptScenarioChooseResultReq build() {
            return new SetLlAptScenarioChooseResultReq(this.a, this.b);
        }

        public Builder indicator(int i, int i2) {
            this.a = i;
            this.b = i2;
            return this;
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i = this.a;
        int i2 = this.b;
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255), (byte) (i2 & 255), (byte) ((i2 >> 8) & 255), (byte) ((i2 >> 16) & 255), (byte) ((i2 >> 24) & 255)}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3128;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3128;
    }

    @NonNull
    public String toString() {
        return String.format("SetLlAptScenarioChooseResultReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format(Locale.US, "\n\t L(%08X),R(%08X)", Integer.valueOf(this.a), Integer.valueOf(this.b)) + "\n}";
    }

    public SetLlAptScenarioChooseResultReq(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
