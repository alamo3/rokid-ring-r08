package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.PowerRecord;
import java.time.Instant;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class jq {
    public static /* synthetic */ PowerRecord.Builder a(Metadata metadata, Instant instant, Instant instant2, List list) {
        return new PowerRecord.Builder(metadata, instant, instant2, list);
    }
}
