package com.realsil.sdk.bbpro.core;

import com.realsil.sdk.bbpro.core.transportlayer.Command;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AppReq {
    public static final int DUMP_DATA_FORMAT_NORMAL = 0;
    public static final int DUMP_DATA_FORMAT_SEPARATE = 1;
    public boolean dumpDataEnabled = true;
    public int dumpDataFormat = 0;
    public boolean flushEnabled;

    public abstract Command encode();

    public abstract Command encode(int i);

    public abstract int getCommandId();

    public int getEventId() {
        return 0;
    }
}
