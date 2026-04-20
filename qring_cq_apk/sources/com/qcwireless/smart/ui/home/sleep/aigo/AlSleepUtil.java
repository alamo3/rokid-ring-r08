package com.qcwireless.smart.ui.home.sleep.aigo;

/* JADX INFO: loaded from: classes4.dex */
public class AlSleepUtil {
    public static float calScore(float f, float f2, float f3) {
        return f3 * (1.0f - ((f > f2 ? f - f2 : f2 - f) / f2));
    }

    public static int calcSleepScore(int i, int i2, int i3, int i4) {
        float[] fArr = {0.2f, 0.5f, 100.0f, 250.0f, 500.0f};
        double d = 100.0f;
        float f = (float) (0.025d * d);
        float f2 = (float) (0.05d * d);
        float[] fArr2 = {f, f, f2, f2, (float) (0.7d * d), (float) (d * 0.15d)};
        float f3 = i / 60;
        float[] fArr3 = {f / f3, f / f3, f, f, f3};
        float f4 = i2 / 60;
        float f5 = i3 / 60;
        float f6 = 0.0f;
        for (int i5 = 0; i5 < 5; i5++) {
            float fCalScore = calScore(fArr3[i5], fArr[i5], fArr2[i5]);
            if (fCalScore < 0.0f) {
                fCalScore = 0.0f;
            }
            f6 += fCalScore;
        }
        float f7 = fArr2[5];
        float f8 = f7 - ((f7 / 4.0f) * i4);
        return Math.round(f6 + (f8 >= 0.0f ? f8 : 0.0f));
    }
}
