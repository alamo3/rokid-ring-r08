package com.qcwireless.smart.base.utils;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u001a\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u001a\u000e\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001¨\u0006\u000f"}, d2 = {"cmToIn", "", "cm", "getWholeText", "", "text", "byteCount", "kgToLbs", "kg", "kmToIn", "", "km", "kmToInRoundUp", "lbsToKg", "lbs", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MetricUtilsKt {
    public static final int cmToIn(int i) {
        return MathKt.roundToInt(((double) i) / 2.54d);
    }

    @NotNull
    public static final String getWholeText(@NotNull String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Charset charsetForName = Charset.forName("utf-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = text.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length > i) {
                char[] charArray = text.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                int length = charArray.length;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = 0;
                        break;
                    }
                    char c = charArray[i2];
                    i3 += (c < 0 || c >= 128) ? (128 > c || c >= 2048) ? 3 : 2 : 1;
                    if (i3 > i) {
                        break;
                    }
                    i2++;
                }
                return new String(charArray, 0, i2);
            }
        } catch (UnsupportedEncodingException unused) {
        }
        return text;
    }

    public static final int kgToLbs(int i) {
        return MathKt.roundToInt(new BigDecimal(((double) i) * 2.2046226d).floatValue());
    }

    public static final float kmToIn(float f) {
        return f * 0.6213712f;
    }

    public static final float kmToInRoundUp(float f) {
        return new BigDecimal(((double) f) * 0.6213712d).setScale(2, 4).floatValue();
    }

    public static final int lbsToKg(int i) {
        return MathKt.roundToInt(new BigDecimal(((double) i) * 0.45359d).floatValue());
    }
}
