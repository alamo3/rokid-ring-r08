package com.king.zxing.analyze;

import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.zxing.Result;
import com.king.zxing.DecodeConfig;
import com.king.zxing.DecodeFormatManager;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AreaRectAnalyzer extends ImageAnalyzer {
    public DecodeConfig c;
    public Map d;
    public boolean e;
    public float f;
    public int g;
    public int h;

    public AreaRectAnalyzer(@Nullable DecodeConfig decodeConfig) {
        this.e = true;
        this.f = 0.8f;
        this.g = 0;
        this.h = 0;
        this.c = decodeConfig;
        if (decodeConfig == null) {
            this.d = DecodeFormatManager.f;
            return;
        }
        this.d = decodeConfig.getHints();
        this.e = decodeConfig.isMultiDecode();
        this.f = decodeConfig.getAreaRectRatio();
        this.g = decodeConfig.getAreaRectHorizontalOffset();
        this.h = decodeConfig.getAreaRectVerticalOffset();
    }

    @Override // com.king.zxing.analyze.ImageAnalyzer
    @Nullable
    public Result analyze(byte[] bArr, int i, int i2) {
        DecodeConfig decodeConfig = this.c;
        if (decodeConfig != null) {
            if (decodeConfig.isFullAreaScan()) {
                return analyze(bArr, i, i2, 0, 0, i, i2);
            }
            Rect analyzeAreaRect = this.c.getAnalyzeAreaRect();
            if (analyzeAreaRect != null) {
                return analyze(bArr, i, i2, analyzeAreaRect.left, analyzeAreaRect.top, analyzeAreaRect.width(), analyzeAreaRect.height());
            }
        }
        int iMin = (int) (Math.min(i, i2) * this.f);
        return analyze(bArr, i, i2, ((i - iMin) / 2) + this.g, ((i2 - iMin) / 2) + this.h, iMin, iMin);
    }

    @Nullable
    public abstract Result analyze(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6);
}
