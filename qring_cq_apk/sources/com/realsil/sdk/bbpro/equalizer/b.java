package com.realsil.sdk.bbpro.equalizer;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.internal.BaseConnectionManager;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AppReq {

    /* JADX INFO: renamed from: com.realsil.sdk.bbpro.equalizer.b$b, reason: collision with other inner class name */
    public static class C0362b {
        public b a() {
            return new b();
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), null).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return BaseConnectionManager.STATE_DATA_SYNC_PROCESSING;
    }

    public String toString() {
        return "EnableEqReq {\n}";
    }

    public b() {
    }
}
