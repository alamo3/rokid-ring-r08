package com.google.zxing.maxicode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.DecoderResult;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
final class DecodedBitStreamParser {
    public static final byte[] a = {Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, 43, 44, 45, 46, 47, 48, 37, 38};
    public static final byte[] b = {Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, Mmi.AU_MMI_DISCONNECT_AV_LINK, Mmi.AU_MMI_AV_FASTFORWARD_RELEASE, Mmi.AU_MMI_AV_REWIND_RELEASE, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD};
    public static final byte[] c = {39, 40, 41, 42, 31, 32};
    public static final byte[] d = {Mmi.AU_MMI_HF_VENDOR_CMD_2, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, Mmi.AU_MMI_DEV_MIC_VOL_UP, Mmi.AU_MMI_DEV_MIC_VOL_DOWN, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2};
    public static final byte[][] e = {new byte[]{39, 40, 41, 42, 31, 32}, new byte[]{Mmi.AU_MMI_HF_VENDOR_CMD_2, 34, 35, 36, 25, 26}, new byte[]{27, 28, 29, 30, 19, 20}, new byte[]{Mmi.AU_MMI_DEV_MIC_VOL_UP, Mmi.AU_MMI_DEV_MIC_VOL_DOWN, 23, 24, 13, 14}, new byte[]{15, 16, 17, 18, 7, 8}, new byte[]{9, 10, 11, 12, 1, 2}};
    public static final String[] f = {"\rABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001e\ufffbÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8"};

    private DecodedBitStreamParser() {
    }

    public static DecoderResult decode(byte[] bArr, int i) throws FormatException {
        String postCode3;
        StringBuilder sb = new StringBuilder(GattError.GATT_DUP_REG);
        if (i == 2 || i == 3) {
            if (i == 2) {
                int postCode2 = getPostCode2(bArr);
                int postCode2Length = getPostCode2Length(bArr);
                if (postCode2Length > 10) {
                    throw FormatException.getFormatInstance();
                }
                postCode3 = new DecimalFormat("0000000000".substring(0, postCode2Length)).format(postCode2);
            } else {
                postCode3 = getPostCode3(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String str = decimalFormat.format(getCountry(bArr));
            String str2 = decimalFormat.format(getServiceClass(bArr));
            sb.append(getMessage(bArr, 10, 84));
            if (sb.toString().startsWith("[)>\u001e01\u001d")) {
                sb.insert(9, postCode3 + (char) 29 + str + (char) 29 + str2 + (char) 29);
            } else {
                sb.insert(0, postCode3 + (char) 29 + str + (char) 29 + str2 + (char) 29);
            }
        } else if (i == 4) {
            sb.append(getMessage(bArr, 1, 93));
        } else if (i == 5) {
            sb.append(getMessage(bArr, 1, 77));
        }
        return new DecoderResult(bArr, sb.toString(), null, String.valueOf(i));
    }

    private static int getBit(int i, byte[] bArr) {
        int i2 = i - 1;
        return ((1 << (5 - (i2 % 6))) & bArr[i2 / 6]) == 0 ? 0 : 1;
    }

    private static int getCountry(byte[] bArr) {
        return getInt(bArr, a);
    }

    private static int getInt(byte[] bArr, byte[] bArr2) {
        int bit = 0;
        for (int i = 0; i < bArr2.length; i++) {
            bit += getBit(bArr2[i], bArr) << ((bArr2.length - i) - 1);
        }
        return bit;
    }

    private static String getMessage(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        int i3 = i;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        while (i3 < i + i2) {
            char cCharAt = f[i5].charAt(bArr[i3]);
            switch (cCharAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i6 = i5;
                    i5 = cCharAt - 65520;
                    i4 = 1;
                    break;
                case 65525:
                    i4 = 2;
                    i6 = i5;
                    i5 = 0;
                    break;
                case 65526:
                    i4 = 3;
                    i6 = i5;
                    i5 = 0;
                    break;
                case 65527:
                    i4 = -1;
                    i5 = 0;
                    break;
                case 65528:
                    i4 = -1;
                    i5 = 1;
                    break;
                case 65529:
                    i4 = -1;
                    break;
                case 65530:
                default:
                    sb.append(cCharAt);
                    break;
                case 65531:
                    int i7 = (bArr[i3 + 1] << 24) + (bArr[i3 + 2] << 18) + (bArr[i3 + 3] << 12) + (bArr[i3 + 4] << 6);
                    i3 += 5;
                    sb.append(new DecimalFormat("000000000").format(i7 + bArr[i3]));
                    break;
            }
            int i8 = i4 - 1;
            if (i4 == 0) {
                i5 = i6;
            }
            i3++;
            i4 = i8;
        }
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == 65532) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private static int getPostCode2(byte[] bArr) {
        return getInt(bArr, d);
    }

    private static int getPostCode2Length(byte[] bArr) {
        return getInt(bArr, c);
    }

    private static String getPostCode3(byte[] bArr) {
        byte[][] bArr2 = e;
        StringBuilder sb = new StringBuilder(bArr2.length);
        for (byte[] bArr3 : bArr2) {
            sb.append(f[0].charAt(getInt(bArr, bArr3)));
        }
        return sb.toString();
    }

    private static int getServiceClass(byte[] bArr) {
        return getInt(bArr, b);
    }
}
