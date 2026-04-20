package com.qcwireless.smart.ui.home.ecg.utils;

import kotlin.Metadata;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/utils/ECGGenerator;", "", "<init>", "()V", "", "nextValue", "()F", "", "randomStartValue", "", "a", "I", "counter", "", "b", "[F", "getEcgData", "()[F", "ecgData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ECGGenerator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int counter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float[] ecgData = EcgDataGenerator.INSTANCE.generateEcgData(5000);

    @NotNull
    public final float[] getEcgData() {
        return this.ecgData;
    }

    public final float nextValue() {
        int i = this.counter + 1;
        this.counter = i;
        if (i == 3000) {
            this.counter = 0;
        }
        return this.ecgData[this.counter];
    }

    public final void randomStartValue() {
        this.counter = Random.INSTANCE.nextInt(0, 3000);
    }
}
