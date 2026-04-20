package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.SleepSessionRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class xn {
    public static /* synthetic */ SleepSessionRecord.Stage a(Instant instant, Instant instant2, int i) {
        return new SleepSessionRecord.Stage(instant, instant2, i);
    }
}
