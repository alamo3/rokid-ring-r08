package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.Vo2MaxRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ao {
    public static /* synthetic */ Vo2MaxRecord.Builder a(Metadata metadata, Instant instant, int i, double d) {
        return new Vo2MaxRecord.Builder(metadata, instant, i, d);
    }
}
