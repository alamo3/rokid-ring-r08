package com.realsil.sdk.bbpro.apt;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class GetAptNrOnOffReq extends AppReq {

    public static class Builder {
        public GetAptNrOnOffReq build() {
            return new GetAptNrOnOffReq();
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3125;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3124;
    }

    @NonNull
    public String toString() {
        return String.format("GetAptNrOnOffReq(0x%04X) {", Integer.valueOf(getCommandId())) + "\n}";
    }

    public GetAptNrOnOffReq() {
    }
}
