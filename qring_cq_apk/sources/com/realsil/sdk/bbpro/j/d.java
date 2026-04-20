package com.realsil.sdk.bbpro.j;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends AppReq {

    public static class b {
        public d a() {
            return new d();
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3585;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3584;
    }

    public String toString() {
        return String.format("GetGamingModeStatusReq(0x%04X) {", Integer.valueOf(getCommandId())) + "\n}";
    }

    public d() {
    }
}
