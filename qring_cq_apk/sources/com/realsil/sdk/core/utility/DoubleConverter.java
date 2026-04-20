package com.realsil.sdk.core.utility;

/* JADX INFO: loaded from: classes4.dex */
public final class DoubleConverter {
    public static int double2FixPoint(double d, int i) {
        double dPow = d * Math.pow(2.0d, i);
        return (int) (d >= 0.0d ? dPow + 0.5d : dPow - 0.5d);
    }

    public static double fixPoint2Double(double d, int i) {
        return Math.pow(2.0d, -i) * d;
    }
}
