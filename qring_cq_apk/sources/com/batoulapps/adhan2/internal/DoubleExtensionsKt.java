package com.batoulapps.adhan2.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0003"}, d2 = {"toDegrees", "", "toRadians", "adhan"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DoubleExtensionsKt {
    public static final double toDegrees(double d) {
        return (d * ((double) 180)) / 3.141592653589793d;
    }

    public static final double toRadians(double d) {
        return (d * 3.141592653589793d) / ((double) 180);
    }
}
