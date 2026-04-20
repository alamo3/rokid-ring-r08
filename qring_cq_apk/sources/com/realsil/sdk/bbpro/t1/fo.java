package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.HeartRateRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class fo {
    public static /* synthetic */ HeartRateRecord.HeartRateSample a(long j, Instant instant) {
        return new HeartRateRecord.HeartRateSample(j, instant);
    }
}
