package com.batoulapps.adhan2.internal;

import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/batoulapps/adhan2/internal/DoubleUtil;", "", "()V", "closestAngle", "", "angle", "normalizeWithBound", "value", "max", "unwindAngle", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DoubleUtil {
    public static final DoubleUtil a = new DoubleUtil();

    private DoubleUtil() {
    }

    public final double closestAngle(double angle) {
        return (angle < -180.0d || angle > 180.0d) ? angle - ((double) (MathKt.roundToInt(angle / ((double) 360)) * 360)) : angle;
    }

    public final double normalizeWithBound(double value, double max) {
        return value - (max * Math.floor(value / max));
    }

    public final double unwindAngle(double value) {
        return normalizeWithBound(value, 360.0d);
    }
}
