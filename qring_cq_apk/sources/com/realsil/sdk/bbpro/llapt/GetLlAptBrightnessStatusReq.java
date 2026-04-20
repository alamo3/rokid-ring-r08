package com.realsil.sdk.bbpro.llapt;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class GetLlAptBrightnessStatusReq extends AppReq {

    public static class Builder {
        public GetLlAptBrightnessStatusReq build() {
            return new GetLlAptBrightnessStatusReq();
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3123;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3123;
    }

    @NonNull
    public String toString() {
        return String.format("GetLlAptBrightnessStatusReq(0x%04X) {", Integer.valueOf(getCommandId())) + "\n}";
    }

    public GetLlAptBrightnessStatusReq() {
    }
}
