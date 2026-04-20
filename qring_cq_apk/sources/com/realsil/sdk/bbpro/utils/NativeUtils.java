package com.realsil.sdk.bbpro.utils;

import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class NativeUtils {
    public static int generateRandomNumber(int i) {
        Random random = new Random();
        if (i <= 0) {
            i = 256;
        }
        return random.nextInt(i);
    }

    public static void logDump(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        ZLogger.v(String.format(Locale.US, "<< >> (%d) %s", Integer.valueOf(bArr.length), DataConverter.bytes2Hex(bArr)));
    }
}
