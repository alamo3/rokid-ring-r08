package com.king.zxing.analyze;

import androidx.annotation.Nullable;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Result;
import com.google.zxing.common.GlobalHistogramBinarizer;
import com.google.zxing.common.HybridBinarizer;
import com.king.zxing.DecodeConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MultiFormatAnalyzer extends AreaRectAnalyzer {
    public MultiFormatReader i;

    public MultiFormatAnalyzer() {
        this((DecodeConfig) null);
    }

    private Result decodeInternal(LuminanceSource luminanceSource, boolean z) {
        Result resultDecodeWithState;
        try {
            resultDecodeWithState = this.i.decodeWithState(new BinaryBitmap(new HybridBinarizer(luminanceSource)));
        } catch (Exception unused) {
            resultDecodeWithState = null;
        }
        if (!z || resultDecodeWithState != null) {
            return resultDecodeWithState;
        }
        try {
            return this.i.decodeWithState(new BinaryBitmap(new GlobalHistogramBinarizer(luminanceSource)));
        } catch (Exception unused2) {
            return resultDecodeWithState;
        }
    }

    private void initReader() {
        this.i = new MultiFormatReader();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    @Override // com.king.zxing.analyze.AreaRectAnalyzer
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.Result analyze(byte[] r19, int r20, int r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.king.zxing.analyze.MultiFormatAnalyzer.analyze(byte[], int, int, int, int, int, int):com.google.zxing.Result");
    }

    public MultiFormatAnalyzer(@Nullable Map<DecodeHintType, Object> map) {
        this(new DecodeConfig().setHints(map));
    }

    public MultiFormatAnalyzer(@Nullable DecodeConfig decodeConfig) {
        super(decodeConfig);
        initReader();
    }
}
