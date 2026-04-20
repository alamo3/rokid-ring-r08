package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.ExercisePerformanceGoal;
import android.health.connect.datatypes.units.Velocity;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class jr {
    public static /* synthetic */ ExercisePerformanceGoal.SpeedGoal a(Velocity velocity, Velocity velocity2) {
        return new ExercisePerformanceGoal.SpeedGoal(velocity, velocity2);
    }
}
