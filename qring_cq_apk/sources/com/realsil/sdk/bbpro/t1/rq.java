package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.PlannedExerciseSessionRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class rq {
    public static /* synthetic */ PlannedExerciseSessionRecord.Builder a(Metadata metadata, int i, Instant instant, Instant instant2) {
        return new PlannedExerciseSessionRecord.Builder(metadata, i, instant, instant2);
    }
}
