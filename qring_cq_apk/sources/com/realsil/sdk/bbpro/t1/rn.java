package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.MenstruationFlowRecord;
import android.health.connect.datatypes.Metadata;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class rn {
    public static /* synthetic */ MenstruationFlowRecord.Builder a(Metadata metadata, Instant instant, int i) {
        return new MenstruationFlowRecord.Builder(metadata, instant, i);
    }
}
