package com.realsil.sdk.bbpro.profile;

import com.realsil.sdk.bbpro.core.transportlayer.Command;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AppReq {
    public abstract Command encode();

    public Command encode(int i) {
        return encode();
    }

    public abstract int getCommandId();

    public int getEventId() {
        return 0;
    }
}
