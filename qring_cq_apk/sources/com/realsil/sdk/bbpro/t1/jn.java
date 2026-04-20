package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.ExerciseCompletionGoal;
import android.health.connect.datatypes.units.Energy;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class jn {
    public static /* synthetic */ ExerciseCompletionGoal.TotalCaloriesBurnedGoal a(Energy energy) {
        return new ExerciseCompletionGoal.TotalCaloriesBurnedGoal(energy);
    }
}
