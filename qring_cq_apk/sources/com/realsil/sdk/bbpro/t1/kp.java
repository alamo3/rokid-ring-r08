package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.WheelchairPushesRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class kp {
    public static /* synthetic */ WheelchairPushesRecord.Builder a(Metadata metadata, Instant instant, Instant instant2, long j) {
        return new WheelchairPushesRecord.Builder(metadata, instant, instant2, j);
    }
}
