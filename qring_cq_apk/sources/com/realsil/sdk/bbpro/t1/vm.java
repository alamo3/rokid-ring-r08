package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.CyclingPedalingCadenceRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class vm {
    public static /* synthetic */ CyclingPedalingCadenceRecord.CyclingPedalingCadenceRecordSample a(double d, Instant instant) {
        return new CyclingPedalingCadenceRecord.CyclingPedalingCadenceRecordSample(d, instant);
    }
}
