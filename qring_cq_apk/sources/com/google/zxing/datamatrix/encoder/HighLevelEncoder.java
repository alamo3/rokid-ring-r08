package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class HighLevelEncoder {
    private HighLevelEncoder() {
    }

    public static int determineConsecutiveDigitCount(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = i;
        while (i2 < length && isDigit(charSequence.charAt(i2))) {
            i2++;
        }
        return i2 - i;
    }

    public static String encodeHighLevel(String str) {
        return encodeHighLevel(str, SymbolShapeHint.FORCE_NONE, null, null, false);
    }

    private static int findMinimums(float[] fArr, int[] iArr, int i, byte[] bArr) {
        for (int i2 = 0; i2 < 6; i2++) {
            int iCeil = (int) Math.ceil(fArr[i2]);
            iArr[i2] = iCeil;
            if (i > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i = iCeil;
            }
            if (i == iCeil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    private static int getMinimumCount(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    public static void illegalCharacter(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean isExtendedASCII(char c) {
        return c >= 128 && c <= 255;
    }

    public static boolean isNativeC40(char c) {
        return c == ' ' || (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z');
    }

    public static boolean isNativeEDIFACT(char c) {
        return c >= ' ' && c <= '^';
    }

    public static boolean isNativeText(char c) {
        return c == ' ' || (c >= '0' && c <= '9') || (c >= 'a' && c <= 'z');
    }

    public static boolean isNativeX12(char c) {
        return isX12TermSep(c) || c == ' ' || (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z');
    }

    private static boolean isSpecialB256(char c) {
        return false;
    }

    private static boolean isX12TermSep(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    public static int lookAheadTest(CharSequence charSequence, int i, int i2) {
        int iLookAheadTestIntern = lookAheadTestIntern(charSequence, i, i2);
        if (i2 == 3 && iLookAheadTestIntern == 3) {
            int iMin = Math.min(i + 3, charSequence.length());
            while (i < iMin) {
                if (!isNativeX12(charSequence.charAt(i))) {
                    return 0;
                }
                i++;
            }
        } else if (i2 == 4 && iLookAheadTestIntern == 4) {
            int iMin2 = Math.min(i + 4, charSequence.length());
            while (i < iMin2) {
                if (!isNativeEDIFACT(charSequence.charAt(i))) {
                    return 0;
                }
                i++;
            }
        }
        return iLookAheadTestIntern;
    }

    public static int lookAheadTestIntern(CharSequence charSequence, int i, int i2) {
        float[] fArr;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i >= charSequence.length()) {
            return i2;
        }
        float f = 2.0f;
        int i7 = 5;
        int i8 = 2;
        int i9 = 4;
        int i10 = 3;
        if (i2 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i2] = 0.0f;
        }
        byte[] bArr = new byte[6];
        int[] iArr = new int[6];
        int i11 = 0;
        while (true) {
            int i12 = i + i11;
            if (i12 == charSequence.length()) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                int iFindMinimums = findMinimums(fArr, iArr, Integer.MAX_VALUE, bArr);
                int minimumCount = getMinimumCount(bArr);
                if (iArr[0] == iFindMinimums) {
                    return 0;
                }
                if (minimumCount == 1) {
                    if (bArr[i7] > 0) {
                        return i7;
                    }
                    if (bArr[i9] > 0) {
                        return i9;
                    }
                    if (bArr[i8] > 0) {
                        return i8;
                    }
                    if (bArr[i10] > 0) {
                        return i10;
                    }
                }
                return 1;
            }
            char cCharAt = charSequence.charAt(i12);
            i11++;
            if (isDigit(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (isExtendedASCII(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + 1.0f;
            }
            if (isNativeC40(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (isExtendedASCII(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (isNativeText(cCharAt)) {
                fArr[i8] = fArr[i8] + 0.6666667f;
            } else if (isExtendedASCII(cCharAt)) {
                fArr[i8] = fArr[i8] + 2.6666667f;
            } else {
                fArr[i8] = fArr[i8] + 1.3333334f;
            }
            if (isNativeX12(cCharAt)) {
                fArr[i10] = fArr[i10] + 0.6666667f;
            } else if (isExtendedASCII(cCharAt)) {
                fArr[i10] = fArr[i10] + 4.3333335f;
            } else {
                fArr[i10] = fArr[i10] + 3.3333333f;
            }
            if (isNativeEDIFACT(cCharAt)) {
                fArr[i9] = fArr[i9] + 0.75f;
            } else if (isExtendedASCII(cCharAt)) {
                fArr[i9] = fArr[i9] + 4.25f;
            } else {
                fArr[i9] = fArr[i9] + 3.25f;
            }
            if (isSpecialB256(cCharAt)) {
                i3 = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                i3 = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i11 >= i9) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                findMinimums(fArr, iArr, Integer.MAX_VALUE, bArr);
                if (iArr[0] < min(iArr[i3], iArr[1], iArr[i8], iArr[i10], iArr[i9])) {
                    return 0;
                }
                int i13 = iArr[i3];
                if (i13 < iArr[0] || i13 + 1 < min(iArr[1], iArr[2], iArr[3], iArr[i9])) {
                    return 5;
                }
                if (iArr[i9] + 1 < min(iArr[5], iArr[1], iArr[2], iArr[3], iArr[0])) {
                    return i9;
                }
                if (iArr[2] + 1 < min(iArr[5], iArr[1], iArr[i9], iArr[3], iArr[0])) {
                    return 2;
                }
                if (iArr[3] + 1 < min(iArr[5], iArr[1], iArr[4], iArr[2], iArr[0])) {
                    return 3;
                }
                i4 = 4;
                i6 = 2;
                if (iArr[1] + 1 < min(iArr[0], iArr[5], iArr[4], iArr[2])) {
                    int i14 = iArr[1];
                    int i15 = iArr[3];
                    if (i14 < i15) {
                        return 1;
                    }
                    if (i14 == i15) {
                        for (int i16 = i + i11 + 1; i16 < charSequence.length(); i16++) {
                            char cCharAt2 = charSequence.charAt(i16);
                            if (isX12TermSep(cCharAt2)) {
                                return 3;
                            }
                            if (!isNativeX12(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                    i5 = 3;
                } else {
                    i5 = 3;
                }
                i7 = 5;
            } else {
                i7 = i3;
                i4 = i9;
                i5 = i10;
                i6 = i8;
            }
            i9 = i4;
            i8 = i6;
            i10 = i5;
            f = 2.0f;
        }
    }

    private static int min(int i, int i2, int i3, int i4, int i5) {
        return Math.min(min(i, i2, i3, i4), i5);
    }

    private static char randomize253State(int i) {
        int i2 = (i * 149) % GattError.GATT_CCC_CFG_ERR;
        int i3 = i2 + GattError.GATT_WRONG_STATE;
        if (i3 > 254) {
            i3 = i2 - 124;
        }
        return (char) i3;
    }

    public static String encodeHighLevel(String str, SymbolShapeHint symbolShapeHint, Dimension dimension, Dimension dimension2) {
        return encodeHighLevel(str, symbolShapeHint, dimension, dimension2, false);
    }

    private static int min(int i, int i2, int i3, int i4) {
        return Math.min(i, Math.min(i2, Math.min(i3, i4)));
    }

    public static String encodeHighLevel(String str, SymbolShapeHint symbolShapeHint, Dimension dimension, Dimension dimension2, boolean z) {
        C40Encoder c40Encoder = new C40Encoder();
        int newEncoding = 0;
        Encoder[] encoderArr = {new ASCIIEncoder(), c40Encoder, new TextEncoder(), new X12Encoder(), new EdifactEncoder(), new Base256Encoder()};
        EncoderContext encoderContext = new EncoderContext(str);
        encoderContext.setSymbolShape(symbolShapeHint);
        encoderContext.setSizeConstraints(dimension, dimension2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            encoderContext.writeCodeword((char) 236);
            encoderContext.setSkipAtEnd(2);
            encoderContext.f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            encoderContext.writeCodeword((char) 237);
            encoderContext.setSkipAtEnd(2);
            encoderContext.f += 7;
        }
        if (z) {
            c40Encoder.encodeMaximal(encoderContext);
            newEncoding = encoderContext.getNewEncoding();
            encoderContext.resetEncoderSignal();
        }
        while (encoderContext.hasMoreCharacters()) {
            encoderArr[newEncoding].encode(encoderContext);
            if (encoderContext.getNewEncoding() >= 0) {
                newEncoding = encoderContext.getNewEncoding();
                encoderContext.resetEncoderSignal();
            }
        }
        int codewordCount = encoderContext.getCodewordCount();
        encoderContext.updateSymbolInfo();
        int dataCapacity = encoderContext.getSymbolInfo().getDataCapacity();
        if (codewordCount < dataCapacity && newEncoding != 0 && newEncoding != 5 && newEncoding != 4) {
            encoderContext.writeCodeword((char) 254);
        }
        StringBuilder codewords = encoderContext.getCodewords();
        if (codewords.length() < dataCapacity) {
            codewords.append((char) 129);
        }
        while (codewords.length() < dataCapacity) {
            codewords.append(randomize253State(codewords.length() + 1));
        }
        return encoderContext.getCodewords().toString();
    }
}
