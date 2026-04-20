package com.king.zxing;

import android.graphics.Rect;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.zxing.DecodeHintType;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DecodeConfig {
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Rect g;
    public int j;
    public int k;
    public Map a = DecodeFormatManager.f;
    public boolean b = true;
    public boolean h = false;
    public float i = 0.8f;

    public Rect getAnalyzeAreaRect() {
        return this.g;
    }

    public int getAreaRectHorizontalOffset() {
        return this.k;
    }

    public float getAreaRectRatio() {
        return this.i;
    }

    public int getAreaRectVerticalOffset() {
        return this.j;
    }

    public Map<DecodeHintType, Object> getHints() {
        return this.a;
    }

    public boolean isFullAreaScan() {
        return this.h;
    }

    public boolean isMultiDecode() {
        return this.b;
    }

    public boolean isSupportLuminanceInvert() {
        return this.c;
    }

    public boolean isSupportLuminanceInvertMultiDecode() {
        return this.d;
    }

    public boolean isSupportVerticalCode() {
        return this.e;
    }

    public boolean isSupportVerticalCodeMultiDecode() {
        return this.f;
    }

    public DecodeConfig setAnalyzeAreaRect(Rect rect) {
        this.g = rect;
        return this;
    }

    public DecodeConfig setAreaRectHorizontalOffset(int i) {
        this.k = i;
        return this;
    }

    public DecodeConfig setAreaRectRatio(@FloatRange(from = 0.5d, to = 1.0d) float f) {
        this.i = f;
        return this;
    }

    public DecodeConfig setAreaRectVerticalOffset(int i) {
        this.j = i;
        return this;
    }

    public DecodeConfig setFullAreaScan(boolean z) {
        this.h = z;
        return this;
    }

    public DecodeConfig setHints(Map<DecodeHintType, Object> map) {
        this.a = map;
        return this;
    }

    public DecodeConfig setMultiDecode(boolean z) {
        this.b = z;
        return this;
    }

    public DecodeConfig setSupportLuminanceInvert(boolean z) {
        this.c = z;
        return this;
    }

    public DecodeConfig setSupportLuminanceInvertMultiDecode(boolean z) {
        this.d = z;
        return this;
    }

    public DecodeConfig setSupportVerticalCode(boolean z) {
        this.e = z;
        return this;
    }

    public DecodeConfig setSupportVerticalCodeMultiDecode(boolean z) {
        this.f = z;
        return this;
    }

    @NonNull
    public String toString() {
        return "DecodeConfig{hints=" + this.a + ", isMultiDecode=" + this.b + ", isSupportLuminanceInvert=" + this.c + ", isSupportLuminanceInvertMultiDecode=" + this.d + ", isSupportVerticalCode=" + this.e + ", isSupportVerticalCodeMultiDecode=" + this.f + ", analyzeAreaRect=" + this.g + ", isFullAreaScan=" + this.h + ", areaRectRatio=" + this.i + ", areaRectVerticalOffset=" + this.j + ", areaRectHorizontalOffset=" + this.k + '}';
    }
}
