package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.SkinTemperatureRecord;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class kq {
    public static /* synthetic */ SkinTemperatureRecord.Builder a(Metadata metadata, Instant instant, Instant instant2) {
        return new SkinTemperatureRecord.Builder(metadata, instant, instant2);
    }
}
