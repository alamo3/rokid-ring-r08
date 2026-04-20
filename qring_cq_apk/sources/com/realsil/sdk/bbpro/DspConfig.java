package com.realsil.sdk.bbpro;

import com.realsil.sdk.bbpro.authentication.BindKeyInfo;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class DspConfig {
    static {
        try {
            System.loadLibrary("DspConfig");
        } catch (UnsatisfiedLinkError e) {
            ZLogger.w(e.toString());
            System.err.println("Cannot load libDspConfig:\n " + e.toString());
        }
    }

    public native BindKeyInfo authen();

    public native byte[] calculateEq(double d, double d2, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr);

    public byte[] calculateEqNative(double d, double d2, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        if (i <= 0) {
            ZLogger.w("invalid stageNum <= 0");
            return null;
        }
        if (dArr == null || dArr.length < i) {
            ZLogger.w("invalid gains:" + Arrays.toString(dArr));
            return null;
        }
        if (dArr2 == null || dArr2.length < i) {
            ZLogger.w("invalid freq:" + Arrays.toString(dArr2));
            return null;
        }
        if (dArr3 == null || dArr3.length < i) {
            ZLogger.w("invalid q:" + Arrays.toString(dArr3));
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            double d3 = dArr[i2];
            double d4 = dArr3[i2];
            double d5 = dArr2[i2];
            if (d3 > 24.0d || d3 < -24.0d) {
                ZLogger.w(String.format(Locale.US, "gain should between:[%d~%d]", -24, 24));
                return null;
            }
            if (d4 <= 0.0d) {
                ZLogger.w("q should between:(0, INF]");
                return null;
            }
            if (d5 <= 0.0d) {
                ZLogger.w("freq should between:(0, Fs/2]");
                return null;
            }
        }
        return calculateEq(d, d2, i, dArr, dArr2, dArr3, iArr);
    }

    public native BindKeyInfo calculateShareKey(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public native double[] correctGains(double d, int i, double[] dArr, double[] dArr2, double[] dArr3);

    public native byte[] encryptAuthData(byte[] bArr);

    public native byte[] encryptAuthDataTest(byte[] bArr, byte[] bArr2);

    public native byte[] encryptAuthDataTest2();

    public native String getMessage();

    public native SigProcEQ_T parseEq(byte[] bArr, int i);

    public native boolean verifyEncryptData(byte[] bArr);

    public native byte[] wrapperAuthData(byte[] bArr);

    public static class SigProcEQ_T {
        public static final int MAX_EQ_STAGE_NUM = 10;
        public int Accuracy;
        public int[] BiquadType;
        public double[] Freq;
        public double[] Gain;
        public double GlobalGain;
        public double[] Q;
        public int SampleFreq;
        public int StageNum;

        public SigProcEQ_T() {
            this.Freq = new double[10];
            this.Gain = new double[10];
            this.Q = new double[10];
            this.BiquadType = new int[10];
        }

        public SigProcEQ_T(int i, double d, int i2, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
            this.StageNum = i;
            this.GlobalGain = d;
            this.SampleFreq = i2;
            this.Accuracy = i3;
            this.Freq = dArr;
            this.Gain = dArr2;
            this.Q = dArr3;
            this.BiquadType = iArr;
        }
    }
}
