package com.realsil.sdk.bbpro.u1;

import android.health.connect.AggregateRecordsRequest;
import android.health.connect.TimeRangeFilter;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o {
    public static /* synthetic */ AggregateRecordsRequest.Builder a(TimeRangeFilter timeRangeFilter) {
        return new AggregateRecordsRequest.Builder(timeRangeFilter);
    }
}
