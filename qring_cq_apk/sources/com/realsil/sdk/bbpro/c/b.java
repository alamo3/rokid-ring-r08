package com.realsil.sdk.bbpro.c;

import com.realsil.sdk.bbpro.authentication.AuthenticationConfigure;
import com.realsil.sdk.bbpro.authentication.BindKeyInfo;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static BindKeyInfo a(AuthenticationConfigure authenticationConfigure, byte[] bArr) {
        int length;
        int i = 0;
        byte[] bArrCopyOfRange = new byte[0];
        byte[] bArrCopyOfRange2 = new byte[0];
        byte[] bArrCopyOfRange3 = new byte[0];
        if (bArr != null && (length = bArr.length) > 2) {
            while (true) {
                int i2 = i + 1;
                byte b = bArr[i];
                int i3 = i + 2;
                byte b2 = bArr[i2];
                int i4 = length - 2;
                if (b2 > i4) {
                    ZLogger.w("invalidate authenticationKeyData");
                    break;
                }
                if (b == 0) {
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i3 + b2);
                } else if (b == 1) {
                    bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i3, i3 + b2);
                } else if (b == 2) {
                    bArrCopyOfRange3 = Arrays.copyOfRange(bArr, i3, i3 + b2);
                }
                i = i3 + b2;
                length = i4 - b2;
                if (length <= 2) {
                    break;
                }
            }
        }
        BindKeyInfo bindKeyInfo = new BindKeyInfo(bArrCopyOfRange, bArrCopyOfRange2, new byte[24], bArrCopyOfRange3);
        if (authenticationConfigure.forceExchangeEnabled) {
            bindKeyInfo.deviceKeyStatus = (byte) 2;
        }
        return bindKeyInfo;
    }

    public static byte[] a(BindKeyInfo bindKeyInfo, byte[] bArr) {
        if (bindKeyInfo.deviceKeyStatus != 1) {
            return new byte[0];
        }
        byte[] bArr2 = bindKeyInfo.privateKey;
        int length = bArr2.length;
        int length2 = bindKeyInfo.publicKey.length;
        int length3 = bArr.length;
        int i = length + 4;
        int i2 = i + length2;
        int i3 = i2 + 2;
        byte[] bArr3 = new byte[i3 + length3];
        bArr3[0] = 0;
        bArr3[1] = (byte) (length & 255);
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        bArr3[length + 2] = 1;
        bArr3[length + 3] = (byte) (length2 & 255);
        System.arraycopy(bindKeyInfo.publicKey, 0, bArr3, i, length2);
        bArr3[i2] = 2;
        bArr3[i2 + 1] = (byte) (length3 & 255);
        System.arraycopy(bArr, 0, bArr3, i3, length3);
        return bArr3;
    }

    public static byte[] a() {
        byte[] bArr = new byte[24];
        bArr[0] = -83;
        bArr[1] = (byte) new Random().nextInt(254);
        byte[] bArrHex2Bytes = DataConverter.hex2Bytes(a(16));
        System.arraycopy(bArrHex2Bytes, 0, bArr, 2, 16);
        long jCurrentTimeMillis = System.currentTimeMillis();
        bArr[18] = (byte) (jCurrentTimeMillis & 255);
        bArr[19] = (byte) ((jCurrentTimeMillis >> 8) & 255);
        bArr[20] = (byte) ((jCurrentTimeMillis >> 16) & 255);
        bArr[21] = (byte) ((jCurrentTimeMillis >> 24) & 255);
        short sA = a(bArrHex2Bytes, 16);
        bArr[22] = (byte) (sA & 255);
        bArr[23] = (byte) ((sA >> 8) & 255);
        return bArr;
    }

    public static String a(int i) {
        int i2 = i * 2;
        if (i2 <= 0) {
            return "";
        }
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("0123456789ABCDEF".charAt(random.nextInt(16)));
        }
        return sb.toString();
    }

    public static short a(byte[] bArr, int i) {
        short s = 0;
        for (int i2 = 0; i2 < i / 2; i2++) {
            int i3 = i2 * 2;
            s = (short) (s ^ ((short) ((bArr[i3] & 255) | (bArr[i3 + 1] << 8))));
        }
        return (short) (((s & 255) << 8) | ((65280 & s) >> 8));
    }
}
