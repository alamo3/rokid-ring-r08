package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.SpeedRecord;
import java.time.Instant;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class qq {
    public static /* synthetic */ SpeedRecord.Builder a(Metadata metadata, Instant instant, Instant instant2, List list) {
        return new SpeedRecord.Builder(metadata, instant, instant2, list);
    }
}
