package com.realsil.sdk.bbpro.apt;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class SetAptPowerOnDelayTimeReq extends AppReq {
    public int time;

    public static class Builder {
        public int a;

        public Builder(int i) {
            this.a = i;
        }

        public SetAptPowerOnDelayTimeReq build() {
            return new SetAptPowerOnDelayTimeReq(this.a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{(byte) this.time}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3130;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3129;
    }

    @NonNull
    public String toString() {
        return String.format("SetAptPowerOnDelayTimeReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format(Locale.US, "\n\ttime=0x%02X(%d)", Integer.valueOf(this.time), Integer.valueOf(this.time)) + "\n}";
    }

    public SetAptPowerOnDelayTimeReq(int i) {
        this.time = i;
    }
}
