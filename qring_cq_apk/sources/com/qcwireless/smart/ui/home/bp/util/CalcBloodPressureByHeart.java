package com.qcwireless.smart.ui.home.bp.util;

/* JADX INFO: loaded from: classes4.dex */
public class CalcBloodPressureByHeart {
    public static int a = 37;
    public static int b = 43;
    public static int c = 120;
    public static int d = 100;
    public static int e = 65;
    public static float f = 0.45f;
    public static int[] g = {20, 30, 40, 50, 60};
    public static int[] h = {-10, 5, 15, 20, 25, 30};
    public static int i = 0;
    public static int j = 0;
    public static int k = 0;
    public static int l = -1;
    public static int m = 0;
    public static int n = 0;

    public static int cal_dbp(int i2) {
        return (i2 - a) + ((int) (Math.random() * ((double) (b - a))));
    }

    public static int cal_sbp(int i2, int i3) {
        int i4 = i;
        if (i4 > 0 && i3 == l) {
            int iRandom = j;
            if (i2 > k) {
                int i5 = (int) (iRandom + ((i2 - r1) * f));
                j = ((i4 + i5) + iRandom) / 3;
                iRandom = i5 - ((int) (Math.random() * 4.0d));
            }
            k = i2;
            return iRandom;
        }
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = g;
            if (i7 >= iArr.length) {
                break;
            }
            if (i3 < iArr[i7]) {
                i6 = i7;
                break;
            }
            i7++;
        }
        int iRandom2 = d + ((int) (Math.random() * ((double) ((c - d) + 1)))) + h[i6];
        i = iRandom2;
        int i8 = (iRandom2 + ((int) (i2 < e ? iRandom2 - ((r0 - i2) * f) : iRandom2 + ((i2 - r0) * f)))) / 2;
        j = i8;
        k = i2;
        l = i3;
        return i8;
    }
}
