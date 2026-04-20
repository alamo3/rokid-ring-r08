package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.ExerciseCompletionGoal;
import android.health.connect.datatypes.units.Length;
import java.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class fn {
    public static /* synthetic */ ExerciseCompletionGoal.DistanceWithVariableRestGoal a(Length length, Duration duration) {
        return new ExerciseCompletionGoal.DistanceWithVariableRestGoal(length, duration);
    }
}
