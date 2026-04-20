package com.realsil.sdk.bbpro.apt;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class GetAptVolumeStatusReq extends AppReq {

    public static class Builder {
        public GetAptVolumeStatusReq build() {
            return new GetAptVolumeStatusReq();
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3120;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3120;
    }

    @NonNull
    public String toString() {
        return String.format("GetAptVolumeStatusReq(0x%04X) {", Integer.valueOf(getCommandId())) + "\n}";
    }

    public GetAptVolumeStatusReq() {
    }
}
