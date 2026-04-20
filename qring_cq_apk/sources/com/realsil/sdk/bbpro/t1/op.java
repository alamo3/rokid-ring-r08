package com.realsil.sdk.bbpro.t1;

import android.health.connect.datatypes.SkinTemperatureRecord;
import android.health.connect.datatypes.units.TemperatureDelta;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class op {
    public static /* synthetic */ SkinTemperatureRecord.Delta a(TemperatureDelta temperatureDelta, Instant instant) {
        return new SkinTemperatureRecord.Delta(temperatureDelta, instant);
    }
}
