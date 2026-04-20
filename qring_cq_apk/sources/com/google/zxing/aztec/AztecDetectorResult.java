package com.google.zxing.aztec;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;

/* JADX INFO: loaded from: classes.dex */
public final class AztecDetectorResult extends DetectorResult {
    public final boolean c;
    public final int d;
    public final int e;
    public final int f;

    public AztecDetectorResult(BitMatrix bitMatrix, ResultPoint[] resultPointArr, boolean z, int i, int i2) {
        this(bitMatrix, resultPointArr, z, i, i2, 0);
    }

    public int getErrorsCorrected() {
        return this.f;
    }

    public int getNbDatablocks() {
        return this.d;
    }

    public int getNbLayers() {
        return this.e;
    }

    public boolean isCompact() {
        return this.c;
    }

    public AztecDetectorResult(BitMatrix bitMatrix, ResultPoint[] resultPointArr, boolean z, int i, int i2, int i3) {
        super(bitMatrix, resultPointArr);
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }
}
