package com.realsil.sdk.bbpro.equalizer;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.ByteArrayConverter;
import com.realsil.sdk.core.utility.DoubleConverter;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class EqParameterInfo {
    public static final double a = Math.pow(2.0d, 10.0d);
    public int accuracy = 16384;
    public int[] biquadType;
    public double[] freq;
    public double[] gains;
    public double globalGain;
    public double[] q;
    public byte samplingFreqIndex;
    public int stageNum;

    public EqParameterInfo(double d, byte b, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        this.globalGain = 0.0d;
        this.freq = AudioEq.FREQ;
        this.q = AudioEq.Q;
        this.gains = AudioEq.GAIN_FLAT;
        this.globalGain = d;
        this.samplingFreqIndex = b;
        this.stageNum = i;
        this.freq = dArr;
        this.q = dArr2;
        this.gains = dArr3;
        this.biquadType = iArr;
    }

    public static double a(int i, double d) {
        return (32768 & i) == 0 ? ((double) i) / d : 0.0d - (((double) (((~i) + 1) & 65535)) / d);
    }

    public static double b(int i, double d) {
        return (i & EqConstants.CodeIndex.GAMING_MODE_EQ) == 0 ? ((double) i) / d : 0.0d - (((double) (((~i) + 1) & 65535)) / d);
    }

    public static EqParameterInfo parse(byte[] bArr) {
        if (bArr != null) {
            int i = 4;
            if (bArr.length >= 4) {
                byte b = bArr[0];
                int i2 = b & 15;
                byte b2 = (byte) ((b >> 4) & 15);
                double dA = a(((bArr[3] << 8) | (bArr[2] & 255)) & 65535, a);
                if (i2 > 10) {
                    ZLogger.v(String.format(Locale.US, "invalid stageNum(%d)", Integer.valueOf(i2)));
                    return null;
                }
                int length = bArr.length - 4;
                if (i2 * 8 > length) {
                    ZLogger.v(String.format(Locale.US, "invalid paramLen(%d),stageNum=%d", Integer.valueOf(length), Integer.valueOf(i2)));
                    return null;
                }
                ZLogger.v(String.format(Locale.US, "parse:stageNum=%d, samplingFreqIndex=%02X, globalGain=%f", Integer.valueOf(i2), Byte.valueOf(b2), Double.valueOf(dA)));
                double[] dArrCopyOf = Arrays.copyOf(AudioEq.FREQ, 10);
                double[] dArrCopyOf2 = Arrays.copyOf(AudioEq.Q, 10);
                double[] dArrCopyOf3 = Arrays.copyOf(AudioEq.GAIN_FLAT, 10);
                int[] iArrCopyOf = Arrays.copyOf(AudioEq.BIQUAD_TYPE, 10);
                for (int i3 = 0; i3 < i2; i3++) {
                    iArrCopyOf[i3] = bArr[i] & 15;
                    dArrCopyOf3[i3] = a(((bArr[i + 3] << 8) | (bArr[i + 2] & 255)) & 65535, a);
                    dArrCopyOf[i3] = (bArr[i + 5] << 8) | (bArr[i + 4] & 255);
                    dArrCopyOf2[i3] = ((bArr[i + 7] << 8) | (bArr[i + 6] & 255)) / 100.0f;
                    i += 8;
                }
                return new EqParameterInfo(dA, b2, i2, dArrCopyOf, dArrCopyOf2, dArrCopyOf3, iArrCopyOf);
            }
        }
        ZLogger.v("invalid packet");
        return null;
    }

    public static EqParameterInfo parseV11(byte[] bArr) {
        if (bArr != null) {
            int i = 4;
            if (bArr.length >= 4) {
                byte b = bArr[0];
                int i2 = b & 15;
                byte b2 = (byte) ((b >> 4) & 15);
                double dA = a(((bArr[3] << 8) | (bArr[2] & 255)) & 65535, 100.0d);
                if (i2 > 10) {
                    ZLogger.v(String.format(Locale.US, "invalid stageNum(%d)", Integer.valueOf(i2)));
                    return null;
                }
                int length = bArr.length - 4;
                if (i2 * 5 > length) {
                    ZLogger.v(String.format(Locale.US, "invalid paramLen(%d),stageNum=%d", Integer.valueOf(length), Integer.valueOf(i2)));
                    return null;
                }
                double[] dArrCopyOf = Arrays.copyOf(AudioEq.FREQ, 10);
                double[] dArrCopyOf2 = Arrays.copyOf(AudioEq.Q, 10);
                double[] dArrCopyOf3 = Arrays.copyOf(AudioEq.GAIN_FLAT, 10);
                int[] iArrCopyOf = Arrays.copyOf(AudioEq.BIQUAD_TYPE, 10);
                for (int i3 = 0; i3 < i2; i3++) {
                    iArrCopyOf[i3] = bArr[i] & 7;
                    byte b3 = bArr[i + 1];
                    dArrCopyOf2[i3] = (((r6 >> 3) & 31) | ((b3 << 5) & 992)) / 100.0f;
                    dArrCopyOf3[i3] = b((((((b3 & 224) >> 5) & 255) | (bArr[i + 2] << 3)) & 2047) | (((bArr[i + 3] & 1) == 0 ? 0 : 255) << 11), 100.0d);
                    dArrCopyOf[i3] = ((bArr[r6] >> 1) & 127) | ((bArr[i + 4] << 7) & 32640);
                    i += 5;
                }
                return new EqParameterInfo(dA, b2, i2, dArrCopyOf, dArrCopyOf2, dArrCopyOf3, iArrCopyOf);
            }
        }
        ZLogger.v("invalid packet");
        return null;
    }

    public static EqParameterInfo parseV30(byte[] bArr) {
        if (bArr != null) {
            int i = 4;
            if (bArr.length >= 4) {
                int i2 = bArr[0] & 15;
                double dFixPoint2Double = DoubleConverter.fixPoint2Double(ByteArrayConverter.toShort(bArr, 2, 0), 7);
                if (i2 > 10) {
                    ZLogger.v(String.format(Locale.US, "invalid stageNum(%d)", Integer.valueOf(i2)));
                    return null;
                }
                int length = bArr.length - 4;
                if (i2 * 10 > length) {
                    ZLogger.v(String.format(Locale.US, "invalid paramLen(%d),stageNum=%d", Integer.valueOf(length), Integer.valueOf(i2)));
                    return null;
                }
                double[] dArrCopyOf = Arrays.copyOf(AudioEq.FREQ, 10);
                double[] dArrCopyOf2 = Arrays.copyOf(AudioEq.Q, 10);
                double[] dArrCopyOf3 = Arrays.copyOf(AudioEq.GAIN_FLAT, 10);
                int[] iArrCopyOf = Arrays.copyOf(AudioEq.BIQUAD_TYPE, 10);
                for (int i3 = 0; i3 < i2; i3++) {
                    dArrCopyOf[i3] = ByteArrayConverter.toInt(bArr, i);
                    dArrCopyOf2[i3] = DoubleConverter.fixPoint2Double(ByteArrayConverter.toShort(bArr, i + 4, 0), 10);
                    dArrCopyOf3[i3] = DoubleConverter.fixPoint2Double(ByteArrayConverter.toShort(bArr, i + 6, 0), 7);
                    iArrCopyOf[i3] = bArr[i + 8];
                    i += 10;
                }
                return new EqParameterInfo(dFixPoint2Double, (byte) 0, i2, dArrCopyOf, dArrCopyOf2, dArrCopyOf3, iArrCopyOf);
            }
        }
        ZLogger.v("invalid packet");
        return null;
    }

    public final byte[] c() {
        int i = this.stageNum;
        int i2 = 4;
        byte[] bArr = new byte[(i * 10) + 4];
        bArr[0] = (byte) (i & 15);
        int iDouble2FixPoint = DoubleConverter.double2FixPoint(this.globalGain, 7);
        bArr[2] = (byte) (iDouble2FixPoint & 255);
        bArr[3] = (byte) ((iDouble2FixPoint >> 8) & 255);
        for (int i3 = 0; i3 < this.stageNum; i3++) {
            int iDouble2FixPoint2 = DoubleConverter.double2FixPoint(this.q[i3], 10);
            int iDouble2FixPoint3 = DoubleConverter.double2FixPoint(this.gains[i3], 7);
            int i4 = (int) this.freq[i3];
            bArr[i2] = (byte) (i4 & 255);
            bArr[i2 + 1] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 2] = (byte) ((i4 >> 16) & 255);
            bArr[i2 + 3] = (byte) ((i4 >> 24) & 255);
            bArr[i2 + 4] = (byte) (iDouble2FixPoint2 & 255);
            bArr[i2 + 5] = (byte) ((iDouble2FixPoint2 >> 8) & 255);
            bArr[i2 + 6] = (byte) (iDouble2FixPoint3 & 255);
            bArr[i2 + 7] = (byte) ((iDouble2FixPoint3 >> 8) & 255);
            bArr[i2 + 8] = (byte) (this.biquadType[i3] & 255);
            i2 += 10;
        }
        return bArr;
    }

    public byte[] encode(int i) {
        if (i >= 768) {
            return c();
        }
        if (i == 256) {
            return a();
        }
        if (i == 257 || i >= 258) {
            return b();
        }
        return null;
    }

    public AudioEq toAudioEq() {
        return new AudioEq(this.stageNum, this.globalGain, this.samplingFreqIndex, this.accuracy, this.freq, this.q, this.gains, this.biquadType, null);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("EqParameterInfo {");
        sb.append(String.format(Locale.US, "\nStageNum=%d, globalGain=%f, sampleRate=%d", Integer.valueOf(this.stageNum), Double.valueOf(this.globalGain), Byte.valueOf(this.samplingFreqIndex)));
        sb.append("\nFreq=" + Arrays.toString(this.freq));
        sb.append("\nGain=" + Arrays.toString(this.gains));
        sb.append("\nQ=" + Arrays.toString(this.q));
        sb.append("\nbiquadType=" + Arrays.toString(this.biquadType));
        sb.append("\n}");
        return sb.toString();
    }

    public final byte[] a() {
        int i = this.stageNum;
        int i2 = 4;
        byte[] bArr = new byte[(i * 8) + 4];
        bArr[0] = (byte) ((i & 15) | ((this.samplingFreqIndex & 15) << 4));
        int i3 = (int) (this.globalGain * a);
        bArr[2] = (byte) (i3 & 255);
        bArr[3] = (byte) ((i3 >> 8) & 255);
        for (int i4 = 0; i4 < this.stageNum; i4++) {
            bArr[i2] = (byte) (this.biquadType[i4] & 15);
            int i5 = (int) (this.gains[i4] * a);
            bArr[i2 + 2] = (byte) (i5 & 255);
            bArr[i2 + 3] = (byte) ((i5 >> 8) & 255);
            int i6 = (int) this.freq[i4];
            bArr[i2 + 4] = (byte) (i6 & 255);
            bArr[i2 + 5] = (byte) ((i6 >> 8) & 255);
            int i7 = (int) (this.q[i4] * 100.0d);
            bArr[i2 + 6] = (byte) (i7 & 255);
            bArr[i2 + 7] = (byte) ((i7 >> 8) & 255);
            i2 += 8;
        }
        return bArr;
    }

    public final byte[] b() {
        int i = this.stageNum;
        int i2 = 4;
        byte[] bArr = new byte[(i * 5) + 4];
        bArr[0] = (byte) ((i & 15) | ((this.samplingFreqIndex & 15) << 4));
        int i3 = (int) (this.globalGain * 100.0d);
        bArr[2] = (byte) (i3 & 255);
        bArr[3] = (byte) ((i3 >> 8) & 255);
        for (int i4 = 0; i4 < this.stageNum; i4++) {
            int i5 = (int) (this.q[i4] * 100.0d);
            int i6 = (int) (this.gains[i4] * 100.0d);
            int i7 = (int) this.freq[i4];
            if (i6 < 0) {
                i6 = (~(-i6)) & 65535;
            }
            int i8 = (i5 << 3) | (this.biquadType[i4] & 7) | ((i6 & 4095) << 13) | ((i7 & 127) << 25);
            bArr[i2] = (byte) (i8 & 255);
            bArr[i2 + 1] = (byte) ((i8 >> 8) & 255);
            bArr[i2 + 2] = (byte) ((i8 >> 16) & 255);
            bArr[i2 + 3] = (byte) ((i8 >> 24) & 255);
            bArr[i2 + 4] = (byte) ((i7 >> 7) & 255);
            i2 += 5;
        }
        return bArr;
    }

    public static EqParameterInfo parse(AudioEq audioEq) {
        return new EqParameterInfo(audioEq.getGlobalGain(), audioEq.getSampleRate(), audioEq.getStageNum(), audioEq.getFreq(), audioEq.getQ(), audioEq.getGains(), audioEq.getBiquadType());
    }
}
