package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.PlannedExerciseSessionRecord;
import java.time.Duration;
import java.time.LocalDate;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class sq {
    public static /* synthetic */ PlannedExerciseSessionRecord.Builder a(Metadata metadata, int i, LocalDate localDate, Duration duration) {
        return new PlannedExerciseSessionRecord.Builder(metadata, i, localDate, duration);
    }
}
