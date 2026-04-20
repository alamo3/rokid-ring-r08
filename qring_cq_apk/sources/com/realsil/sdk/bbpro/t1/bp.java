package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.ExerciseSegment;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class bp {
    public static /* synthetic */ ExerciseSegment.Builder a(Instant instant, Instant instant2, int i) {
        return new ExerciseSegment.Builder(instant, instant2, i);
    }
}
