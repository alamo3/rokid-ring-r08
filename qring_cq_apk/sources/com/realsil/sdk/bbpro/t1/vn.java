package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.BasalMetabolicRateRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Power;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class vn {
    public static /* synthetic */ BasalMetabolicRateRecord.Builder a(Metadata metadata, Instant instant, Power power) {
        return new BasalMetabolicRateRecord.Builder(metadata, instant, power);
    }
}
