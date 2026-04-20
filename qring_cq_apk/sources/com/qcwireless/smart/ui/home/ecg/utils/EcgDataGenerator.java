package com.qcwireless.smart.ui.home.ecg.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/utils/EcgDataGenerator;", "", "<init>", "()V", "a", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EcgDataGenerator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static float b = 120.0f;
    public static final float c = 5.0f;
    public static final float d = 0.25f;
    public static final float e = 0.25f;
    public static final float f = 1.5f;
    public static final float g = 0.45f;
    public static final float h = 0.35f;
    public static final float i = 0.08f;
    public static final float j = 0.06f;
    public static final float k = 0.12f;
    public static final float l = 0.12f;
    public static final float m = 0.28f;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/utils/EcgDataGenerator$Companion;", "", "()V", "BASE_HEART_RATE", "", "HEART_RATE_VARIABILITY", "PR_INTERVAL", "P_WAVE_AMPLITUDE", "P_WAVE_WIDTH", "QRS_WIDTH", "QT_INTERVAL", "Q_WAVE_AMPLITUDE", "R_WAVE_BASE_AMPLITUDE", "S_WAVE_AMPLITUDE", "T_WAVE_BASE_AMPLITUDE", "T_WAVE_WIDTH", "estimateHeartRate", "ecgData", "", "generateBaselineWander", "totalSamples", "", "samplingRate", "generateCompactEcgData", "generateEcgData", "generateEcgWaveform", "t", "beatPosition", "generateHeartbeatPositions", "", "generateNoise", "sampleIndex", "getEcgStats", "", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final float estimateHeartRate(float[] ecgData) {
            ArrayList arrayList = new ArrayList();
            int length = ecgData.length - 1;
            for (int i = 1; i < length; i++) {
                float f = ecgData[i];
                if (f > 0.7f && f > ecgData[i - 1] && f > ecgData[i + 1]) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (arrayList.size() < 2) {
                return EcgDataGenerator.b;
            }
            float fIntValue = 0.0f;
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                fIntValue += ((Number) arrayList.get(i2)).intValue() - ((Number) arrayList.get(i2 - 1)).intValue();
            }
            return (250 * 60.0f) / (fIntValue / (arrayList.size() - 1));
        }

        private final float[] generateBaselineWander(int totalSamples, int samplingRate) {
            float[] fArr = new float[totalSamples];
            float fNextFloat = (Random.INSTANCE.nextFloat() * 0.15f) + 0.2f;
            for (int i = 0; i < totalSamples; i++) {
                float f = i / samplingRate;
                fArr[i] = (((float) Math.sin(6.2831855f * fNextFloat * f)) * 0.05f) + (((float) Math.sin(0.31415927f * f)) * 0.03f) + (((float) Math.sin(f * 0.06283186f * ((Random.INSTANCE.nextFloat() * 0.2f) + 0.9f))) * 0.01f);
            }
            return fArr;
        }

        public static /* synthetic */ float[] generateCompactEcgData$default(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 1000;
            }
            return companion.generateCompactEcgData(i);
        }

        public static /* synthetic */ float[] generateEcgData$default(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 1000;
            }
            return companion.generateEcgData(i);
        }

        private final float generateEcgWaveform(float t, int beatPosition) {
            float f;
            float f2;
            Random Random = RandomKt.Random(beatPosition);
            float fNextFloat = EcgDataGenerator.f * ((Random.nextFloat() * 0.06f) + 0.97f);
            float fNextFloat2 = EcgDataGenerator.h * ((Random.nextFloat() * 0.1f) + 0.95f);
            float fNextFloat3 = ((Random.nextFloat() * 0.06f) - 0.03f) + 1.0f;
            float fNextFloat4 = 0.0f;
            if (t >= 0.0f && t < EcgDataGenerator.i) {
                fNextFloat4 = 0.0f + (EcgDataGenerator.d * ((float) Math.sin((t * 3.1415927f) / EcgDataGenerator.i)) * ((Random.nextFloat() * 0.1f) + 0.95f));
            }
            if (t >= EcgDataGenerator.i && t < EcgDataGenerator.l) {
                fNextFloat4 += 0.05f;
            }
            float f3 = EcgDataGenerator.l;
            float f4 = EcgDataGenerator.j + f3;
            if (t >= f3) {
                if (t < f3 + (fNextFloat3 * 0.02f)) {
                    fNextFloat4 -= (EcgDataGenerator.e * ((float) Math.sin(((t - f3) * 3.1415927f) / r12))) * ((Random.nextFloat() * 0.2f) + 0.9f);
                }
            }
            if (t >= f3 + (0.02f * fNextFloat3) && t < (fNextFloat3 * 0.04f) + f3) {
                fNextFloat4 += ((float) Math.sin(((t - r12) * 1.5707964f) / r13)) * fNextFloat;
            }
            if (t >= f3 + (0.04f * fNextFloat3) && t < (fNextFloat3 * 0.06f) + f3) {
                fNextFloat4 += fNextFloat * ((float) Math.sin((1 + ((t - r16) / r13)) * 1.5707964f));
            }
            if (t >= f3 + (fNextFloat3 * 0.06f) && t < f4) {
                fNextFloat4 -= (EcgDataGenerator.g * ((float) Math.sin(((t - r8) * 3.1415927f) / r13))) * ((Random.nextFloat() * 0.1f) + 0.95f);
            }
            if (t >= f4 && t < f4 + 0.06f) {
                fNextFloat4 += ((Random.nextFloat() * 0.01f) - 0.005f) + 0.05f;
            }
            float f5 = f4 + 0.06f;
            if (t < f5 || t >= EcgDataGenerator.k + f5) {
                return fNextFloat4;
            }
            if (t < f5 + (EcgDataGenerator.k * 0.4f)) {
                f = EcgDataGenerator.k;
                f2 = 0.5f;
            } else {
                f = EcgDataGenerator.k;
                f2 = 0.6f;
            }
            return fNextFloat4 + (fNextFloat2 * ((float) Math.exp(-((float) Math.pow((t - r11) / (f * f2), 2)))) * ((Random.nextFloat() * 0.1f) + 0.95f));
        }

        private final List<Integer> generateHeartbeatPositions(int totalSamples, int samplingRate) {
            ArrayList arrayList = new ArrayList();
            int iNextFloat = 0;
            while (iNextFloat < totalSamples) {
                arrayList.add(Integer.valueOf(iNextFloat));
                float f = EcgDataGenerator.b;
                Random.Companion companion = Random.INSTANCE;
                float f2 = 2;
                float f3 = 1;
                int iNextFloat2 = (int) ((60.0f / (f + (((companion.nextFloat() * f2) - f3) * EcgDataGenerator.c))) * samplingRate);
                iNextFloat += iNextFloat2 + ((int) (iNextFloat2 * 0.02f * ((companion.nextFloat() * f2) - f3)));
            }
            return arrayList;
        }

        private final float generateNoise(int sampleIndex, int samplingRate) {
            Random.Companion companion = Random.INSTANCE;
            float f = sampleIndex / samplingRate;
            return (((companion.nextFloat() * 2) - 1) * 0.02f) + (companion.nextFloat() < 0.05f ? ((float) Math.sin(f * 314.15927f)) * 0.05f * ((float) Math.exp(-((float) Math.pow((sampleIndex % 100) / 20.0f, 2)))) : 0.0f) + (((float) Math.sin(f * 314.15927f)) * 0.005f);
        }

        @NotNull
        public final float[] generateCompactEcgData(int totalSamples) {
            float f = EcgDataGenerator.b;
            float unused = EcgDataGenerator.i;
            float unused2 = EcgDataGenerator.j;
            float unused3 = EcgDataGenerator.k;
            float unused4 = EcgDataGenerator.l;
            EcgDataGenerator.b = 120.0f;
            float[] fArrGenerateEcgData = generateEcgData(totalSamples);
            EcgDataGenerator.b = f;
            return fArrGenerateEcgData;
        }

        @NotNull
        public final float[] generateEcgData(int totalSamples) {
            float[] fArr = new float[totalSamples];
            float[] fArrGenerateBaselineWander = generateBaselineWander(totalSamples, 250);
            List<Integer> listGenerateHeartbeatPositions = generateHeartbeatPositions(totalSamples, 250);
            for (int i = 0; i < totalSamples; i++) {
                fArr[i] = fArrGenerateBaselineWander[i] * 0.5f;
                Iterator<Integer> it = listGenerateHeartbeatPositions.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    float f = (i - iIntValue) / 250;
                    if (f >= 0.0f && f < 0.6f) {
                        fArr[i] = fArr[i] + generateEcgWaveform(f, iIntValue);
                    }
                }
                float fGenerateNoise = fArr[i] + (generateNoise(i, 250) * 0.7f);
                fArr[i] = fGenerateNoise;
                fArr[i] = RangesKt.coerceIn(fGenerateNoise, -2.0f, 2.0f);
                fArr[i] = ((float) Math.rint(r5 * r6)) / 1000;
            }
            return fArr;
        }

        @NotNull
        public final Map<String, Float> getEcgStats(@NotNull float[] ecgData) {
            Intrinsics.checkNotNullParameter(ecgData, "ecgData");
            float f = 2.0f;
            float f2 = -2.0f;
            float f3 = 0.0f;
            for (float f4 : ecgData) {
                if (f4 < f) {
                    f = f4;
                }
                if (f4 > f2) {
                    f2 = f4;
                }
                f3 += f4;
            }
            return MapsKt.mapOf(TuplesKt.to("min", Float.valueOf(f)), TuplesKt.to("max", Float.valueOf(f2)), TuplesKt.to("avg", Float.valueOf(f3 / ecgData.length)), TuplesKt.to("count", Float.valueOf(ecgData.length)), TuplesKt.to("heartRate", Float.valueOf(estimateHeartRate(ecgData))));
        }

        private Companion() {
        }
    }
}
