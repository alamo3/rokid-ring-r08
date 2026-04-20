package com.king.zxing.analyze;

import androidx.annotation.Nullable;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.LuminanceSource;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.common.GlobalHistogramBinarizer;
import com.google.zxing.common.HybridBinarizer;
import com.king.zxing.DecodeConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BarcodeFormatAnalyzer extends AreaRectAnalyzer {
    public Reader i;

    public BarcodeFormatAnalyzer(@Nullable Map<DecodeHintType, Object> map) {
        this(new DecodeConfig().setHints(map));
    }

    private Result decodeInternal(LuminanceSource luminanceSource, boolean z) {
        Result resultDecode;
        try {
            resultDecode = this.i.decode(new BinaryBitmap(new HybridBinarizer(luminanceSource)), this.d);
        } catch (Exception unused) {
            resultDecode = null;
        }
        if (!z || resultDecode != null) {
            return resultDecode;
        }
        try {
            return this.i.decode(new BinaryBitmap(new GlobalHistogramBinarizer(luminanceSource)), this.d);
        } catch (Exception unused2) {
            return resultDecode;
        }
    }

    private void initReader() {
        this.i = createReader();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    @Override // com.king.zxing.analyze.AreaRectAnalyzer
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.Result analyze(byte[] r19, int r20, int r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.king.zxing.analyze.BarcodeFormatAnalyzer.analyze(byte[], int, int, int, int, int, int):com.google.zxing.Result");
    }

    public abstract Reader createReader();

    public BarcodeFormatAnalyzer(@Nullable DecodeConfig decodeConfig) {
        super(decodeConfig);
        initReader();
    }
}
