package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.FloorsClimbedRecord;
import android.health.connect.datatypes.Metadata;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class tm {
    public static /* synthetic */ FloorsClimbedRecord.Builder a(Metadata metadata, Instant instant, Instant instant2, double d) {
        return new FloorsClimbedRecord.Builder(metadata, instant, instant2, d);
    }
}
