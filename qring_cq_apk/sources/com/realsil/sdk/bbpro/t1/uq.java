package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.ExerciseSessionRecord;
import android.health.connect.datatypes.Metadata;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class uq {
    public static /* synthetic */ ExerciseSessionRecord.Builder a(Metadata metadata, Instant instant, Instant instant2, int i) {
        return new ExerciseSessionRecord.Builder(metadata, instant, instant2, i);
    }
}
