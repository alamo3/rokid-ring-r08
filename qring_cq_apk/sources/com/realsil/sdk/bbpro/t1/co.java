package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.SexualActivityRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class co {
    public static /* synthetic */ SexualActivityRecord.Builder a(Metadata metadata, Instant instant, int i) {
        return new SexualActivityRecord.Builder(metadata, instant, i);
    }
}
