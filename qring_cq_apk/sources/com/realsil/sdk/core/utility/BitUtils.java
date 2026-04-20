package com.realsil.sdk.core.utility;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes4.dex */
public final class BitUtils {
    public static int bEIntToBytes(byte[] bArr) {
        return uint8(bArr[3]) + (uint8(bArr[0]) << 24) + (uint8(bArr[1]) << 16) + (uint8(bArr[2]) << 8);
    }

    public static long bitAt(int i) {
        return 1 << i;
    }

    public static int bytesToBEInt(byte[] bArr) {
        return uint8(bArr[3]) + (uint8(bArr[0]) << 24) + (uint8(bArr[1]) << 16) + (uint8(bArr[2]) << 8);
    }

    public static int bytesToLEInt(byte[] bArr) {
        return Integer.reverseBytes(bytesToBEInt(bArr));
    }

    public static void checkArgument(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static String flagsToString(int i, IntFunction<String> intFunction) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i != 0) {
            int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(i);
            i &= ~iNumberOfTrailingZeros;
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(intFunction.apply(iNumberOfTrailingZeros));
            i2++;
        }
        wrap(sb, "[", "]");
        return sb.toString();
    }

    public static int getUint16(ByteBuffer byteBuffer, int i) {
        return uint16(byteBuffer.getShort(i));
    }

    public static long getUint32(ByteBuffer byteBuffer, int i) {
        return uint32(byteBuffer.getInt(i));
    }

    public static int getUint8(ByteBuffer byteBuffer, int i) {
        return uint8(byteBuffer.get(i));
    }

    public static boolean isBitSet(long j, int i) {
        return (j & bitAt(i)) != 0;
    }

    public static boolean maskedEquals(byte b, byte b2, byte b3) {
        return (b & b3) == (b2 & b3);
    }

    public static long packBits(int[] iArr) {
        long j = 0;
        for (int i : iArr) {
            j |= (long) (1 << i);
        }
        return j;
    }

    public static void put(ByteBuffer byteBuffer, int i, byte[] bArr) {
        int iPosition = byteBuffer.position();
        byteBuffer.position(i);
        byteBuffer.put(bArr);
        byteBuffer.position(iPosition);
    }

    public static int uint16(byte b, byte b2) {
        return ((b & 255) << 8) | (b2 & 255);
    }

    public static long uint32(int i) {
        return ((long) i) & 4294967295L;
    }

    public static int uint8(byte b) {
        return b & 255;
    }

    public static int[] unpackBits(long j) {
        int[] iArr = new int[Long.bitCount(j)];
        int i = 0;
        int i2 = 0;
        while (j > 0) {
            if ((j & 1) == 1) {
                iArr[i] = i2;
                i++;
            }
            j >>= 1;
            i2++;
        }
        return iArr;
    }

    public static void wrap(StringBuilder sb, String str, String str2) {
        sb.insert(0, str);
        sb.append(str2);
    }

    public static void checkArgument(boolean z, @NonNull Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static boolean maskedEquals(long j, long j2, long j3) {
        return (j & j3) == (j2 & j3);
    }

    public static int uint16(short s) {
        return s & 65535;
    }

    public static boolean maskedEquals(byte[] bArr, byte[] bArr2, @Nullable byte[] bArr3) {
        if (bArr == null || bArr2 == null) {
            return bArr == bArr2;
        }
        checkArgument(bArr.length == bArr2.length, "Inputs must be of same size");
        if (bArr3 == null) {
            return Arrays.equals(bArr, bArr2);
        }
        checkArgument(bArr.length == bArr3.length, "Mask must be of same size as inputs");
        for (int i = 0; i < bArr3.length; i++) {
            if (!maskedEquals(bArr[i], bArr2[i], bArr3[i])) {
                return false;
            }
        }
        return true;
    }

    public static boolean maskedEquals(UUID uuid, UUID uuid2, @Nullable UUID uuid3) {
        if (uuid3 == null) {
            return Objects.equals(uuid, uuid2);
        }
        return maskedEquals(uuid.getLeastSignificantBits(), uuid2.getLeastSignificantBits(), uuid3.getLeastSignificantBits()) && maskedEquals(uuid.getMostSignificantBits(), uuid2.getMostSignificantBits(), uuid3.getMostSignificantBits());
    }
}
