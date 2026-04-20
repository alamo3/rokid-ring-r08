package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.CervicalMucusRecord;
import android.health.connect.datatypes.Metadata;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class xo {
    public static /* synthetic */ CervicalMucusRecord.Builder a(Metadata metadata, Instant instant, int i, int i2) {
        return new CervicalMucusRecord.Builder(metadata, instant, i, i2);
    }
}
