package com.realsil.sdk.bbpro.equalizer;

import androidx.annotation.NonNull;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class SetEqIndexParameterReq {
    public static final byte ACTION_FLAG_APPLY_AND_SAVE = 1;
    public static final byte ACTION_FLAG_APPLY_ONLY = 0;
    public static final byte ACTION_FLAG_SAVE_ONLY = 2;
    public int a;
    public int b;
    public int c;
    public int d;
    public byte e;
    public byte[] f;
    public AudioEq g;
    public EqParameterInfo h;
    public EqParameterInfo i;
    public EqParameterInfo j;
    public boolean k;
    public boolean l;

    public static class FrameHeader {
        public static byte[] assembleContinuePacket(int i, int i2) {
            return new byte[]{2, (byte) (i & 255), (byte) (i2 & 255), (byte) ((i2 >> 8) & 255)};
        }

        public static byte[] assembleEndPacket(int i, int i2) {
            return new byte[]{3, (byte) (i & 255), (byte) (i2 & 255), (byte) ((i2 >> 8) & 255)};
        }

        public static byte[] assembleSinglePacket(int i) {
            return new byte[]{0, 0, (byte) (i & 255), (byte) ((i >> 8) & 255)};
        }

        public static byte[] assembleStartPacket(int i, int i2) {
            return new byte[]{1, 0, (byte) (i & 255), (byte) ((i >> 8) & 255), (byte) (i2 & 255), (byte) ((i2 >> 8) & 255)};
        }
    }

    public static class FrameType {
        public static final int ABORT = 4;
        public static final int CONTINUE = 2;
        public static final int END = 3;
        public static final int SINGLE = 0;
        public static final int START = 1;
    }

    public final byte a(boolean z, boolean z2) {
        if (z) {
            return z2 ? (byte) 1 : (byte) 2;
        }
        return (byte) 0;
    }

    public List<byte[]> encode(int i, int i2) {
        if (i2 == 1) {
            return a(this.c, this.e, this.f);
        }
        if (i2 == 2 || i2 == 3) {
            return a(i, this.c, this.e, this.f);
        }
        if (i2 == 4 || i2 == 5) {
            return a(i, this.b, this.c, this.e, this.f);
        }
        if (i2 == 256 || i2 == 257) {
            return a(i, this.b, this.c, this.e, this.f, getUiParameterData(i2));
        }
        if (i2 == 258) {
            return a(i, this.d, this.a, this.b, this.c, this.e, this.f, getUiParameterData(i2));
        }
        if (i2 == 512) {
            return a(i, this.d, this.a, this.b, this.c, this.e, this.f, getUiParameterData(i2), this.k);
        }
        if (i2 == 513) {
            return a(i, this.d, this.a, this.b, this.c, this.e, this.f, getUiParameterData(i2), this.k, this.l);
        }
        if (i2 == 768) {
            return a(i, this.d, this.a, this.b, this.c, getDspParameterData(i2), this.k, this.l);
        }
        if (i2 >= 769) {
            return a(i, this.d, this.a, this.b, this.c, getDspParameterData(i2), getUiParameterData(i2), getCompensationParameterData(i2), this.k, this.l);
        }
        if (EqUtils.isEditable(getEqIndex())) {
            return a(getSampleRate(), getEqData());
        }
        ZLogger.d(String.format("eqIndex(0x%04X) can not be changed", Integer.valueOf(getEqIndex())));
        return null;
    }

    public byte[] getCompensationParameterData(int i) {
        EqParameterInfo eqParameterInfo = this.j;
        if (eqParameterInfo == null) {
            return null;
        }
        return eqParameterInfo.encode(i);
    }

    public byte[] getDspParameterData(int i) {
        EqParameterInfo eqParameterInfo = this.h;
        if (eqParameterInfo == null) {
            return null;
        }
        return eqParameterInfo.encode(i);
    }

    public byte[] getEqData() {
        return this.f;
    }

    public int getEqIndex() {
        return this.c;
    }

    public int getEqMode() {
        return this.b;
    }

    public int getEqType() {
        return this.a;
    }

    public byte getSampleRate() {
        return this.e;
    }

    public byte[] getUiParameterData(int i) {
        EqParameterInfo eqParameterInfo = this.i;
        if (eqParameterInfo == null) {
            return null;
        }
        return eqParameterInfo.encode(i);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SetEqIndexParameterReq {");
        sb.append(String.format(Locale.US, "\n\tbud=%d,type=%d,mode=%d,index=%d,sampleRate=0x%02X,save=%b, apply=%b", Integer.valueOf(this.d), Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Byte.valueOf(this.e), Boolean.valueOf(this.k), Boolean.valueOf(this.l)));
        sb.append(String.format("\n\teqData=%s", DataConverter.bytes2Hex(this.f)));
        AudioEq audioEq = this.g;
        if (audioEq != null) {
            sb.append(String.format("\n\t%s", audioEq.toString()));
        }
        EqParameterInfo eqParameterInfo = this.h;
        if (eqParameterInfo != null) {
            sb.append(String.format("\n\tdsp: %s", eqParameterInfo.toString()));
        }
        EqParameterInfo eqParameterInfo2 = this.i;
        if (eqParameterInfo2 != null) {
            sb.append(String.format("\n\tui: %s", eqParameterInfo2.toString()));
        }
        EqParameterInfo eqParameterInfo3 = this.j;
        if (eqParameterInfo3 != null) {
            sb.append(String.format("\n\tcom: %s", eqParameterInfo3.toString()));
        }
        sb.append("\n}");
        return sb.toString();
    }

    public SetEqIndexParameterReq(int i, int i2, int i3, int i4, byte b, byte[] bArr, AudioEq audioEq, EqParameterInfo eqParameterInfo, EqParameterInfo eqParameterInfo2, EqParameterInfo eqParameterInfo3, boolean z, boolean z2) {
        this.d = i;
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.e = b;
        this.f = bArr;
        this.g = audioEq;
        this.h = eqParameterInfo;
        this.i = eqParameterInfo2;
        this.j = eqParameterInfo3;
        this.k = z;
        this.l = z2;
    }

    public final List a(byte b, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 4];
        bArr2[0] = 4;
        bArr2[1] = 2;
        bArr2[2] = (byte) length;
        bArr2[3] = b;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 4, length);
        }
        arrayList.add(bArr2);
        return arrayList;
    }

    public static class Builder {
        public int a;
        public int b;
        public int c;
        public int d;
        public byte e;
        public byte[] f;
        public AudioEq g;
        public EqParameterInfo h;
        public EqParameterInfo i;
        public EqParameterInfo j;
        public boolean k;
        public boolean l;

        @Deprecated
        public Builder() {
            this.a = 0;
            this.d = 2;
            this.l = true;
        }

        public Builder applyEq(boolean z) {
            this.l = z;
            return this;
        }

        public Builder audioEq(AudioEq audioEq) {
            this.g = audioEq;
            return this;
        }

        public Builder bud(int i) {
            this.d = i;
            return this;
        }

        public SetEqIndexParameterReq build() {
            return new SetEqIndexParameterReq(this.d, this.a, this.b, this.c, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }

        public Builder compensationParameterInfo(EqParameterInfo eqParameterInfo) {
            this.j = eqParameterInfo;
            return this;
        }

        public Builder dspParameterInfo(EqParameterInfo eqParameterInfo) {
            this.h = eqParameterInfo;
            return this;
        }

        public Builder eqData(byte[] bArr) {
            this.f = bArr;
            return this;
        }

        @Deprecated
        public Builder eqIndex(int i) {
            this.c = i;
            return this;
        }

        public Builder mode(int i) {
            this.b = i;
            return this;
        }

        @Deprecated
        public Builder parameterInfo(EqParameterInfo eqParameterInfo) {
            this.i = eqParameterInfo;
            return this;
        }

        @Deprecated
        public Builder sampleRate(byte b) {
            this.e = b;
            return this;
        }

        public Builder saveEq(boolean z) {
            this.k = z;
            return this;
        }

        public Builder uiParameterInfo(EqParameterInfo eqParameterInfo) {
            this.i = eqParameterInfo;
            return this;
        }

        @Deprecated
        public Builder(int i, int i2, byte b) {
            this.d = 2;
            this.l = true;
            this.a = i;
            this.c = i2;
            this.e = b;
        }

        public Builder(int i, int i2) {
            this.d = 2;
            this.l = true;
            this.a = i;
            this.c = i2;
        }
    }

    public final List a(int i, byte b, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 5];
        bArr2[0] = 3;
        bArr2[1] = 2;
        bArr2[2] = (byte) (i & 255);
        bArr2[3] = (byte) ((length + 1) & 255);
        bArr2[4] = b;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 5, length);
        }
        arrayList.add(bArr2);
        return arrayList;
    }

    public final List a(int i, int i2, byte b, byte[] bArr) {
        byte[] bArr2 = {3, 2, (byte) (i2 & 255)};
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr3 = new byte[length + 1];
        bArr3[0] = b;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 1, length);
        }
        return a(i, bArr2, bArr3);
    }

    public final List a(int i, int i2, int i3, byte b, byte[] bArr) {
        byte[] bArr2 = {3, 2, (byte) (i3 & 255), (byte) (i2 & 255)};
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr3 = new byte[length + 5];
        bArr3[0] = b;
        bArr3[1] = 0;
        bArr3[2] = 0;
        bArr3[3] = 0;
        bArr3[4] = 1;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 5, length);
        }
        return a(i, bArr2, bArr3);
    }

    public final List a(int i, int i2, int i3, byte b, byte[] bArr, byte[] bArr2) {
        int i4 = 5;
        byte[] bArr3 = {3, 2, (byte) (i3 & 255), (byte) (i2 & 255)};
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int i5 = length + 5;
        byte[] bArr4 = new byte[i5 + length2];
        bArr4[0] = b;
        bArr4[1] = 0;
        bArr4[2] = 0;
        bArr4[3] = 0;
        bArr4[4] = 1;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr4, 5, length);
            i4 = i5;
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr4, i4, length2);
        }
        return a(i, bArr3, bArr4);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List a(int r8, int r9, int r10, int r11, int r12, byte r13, byte[] r14, byte[] r15) {
        /*
            r7 = this;
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = (byte) r12
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r9 = (byte) r9
            r0 = r10 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r11 = r11 & 255(0xff, float:3.57E-43)
            byte r11 = (byte) r11
            r1 = 6
            byte[] r1 = new byte[r1]
            r2 = 3
            r3 = 0
            r1[r3] = r2
            r4 = 2
            r5 = 1
            r1[r5] = r4
            r1[r4] = r12
            r1[r2] = r9
            r9 = 4
            r1[r9] = r0
            r12 = 5
            r1[r12] = r11
            if (r14 == 0) goto L25
            int r11 = r14.length
            goto L26
        L25:
            r11 = r3
        L26:
            if (r15 == 0) goto L2a
            int r0 = r15.length
            goto L2b
        L2a:
            r0 = r3
        L2b:
            int r6 = r11 + 5
            int r6 = r6 + r0
            byte[] r6 = new byte[r6]
            r6[r3] = r13
            if (r10 != 0) goto L3e
            r6[r5] = r3
            r6[r4] = r3
            r6[r2] = r3
            r6[r9] = r5
        L3c:
            r5 = r12
            goto L49
        L3e:
            if (r10 != r5) goto L49
            r6[r5] = r3
            r6[r4] = r3
            r6[r2] = r3
            r6[r9] = r4
            goto L3c
        L49:
            if (r11 <= 0) goto L4f
            java.lang.System.arraycopy(r14, r3, r6, r5, r11)
            int r5 = r5 + r11
        L4f:
            if (r0 <= 0) goto L54
            java.lang.System.arraycopy(r15, r3, r6, r5, r0)
        L54:
            java.util.List r8 = r7.a(r8, r1, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.bbpro.equalizer.SetEqIndexParameterReq.a(int, int, int, int, int, byte, byte[], byte[]):java.util.List");
    }

    public final List a(int i, int i2, int i3, int i4, int i5, byte b, byte[] bArr, byte[] bArr2, boolean z) {
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int i6 = length + 5;
        byte[] bArr3 = new byte[i6 + length2];
        bArr3[0] = b;
        if (i3 == 0) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 1;
        } else if (i3 == 1) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 2;
        }
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 5, length);
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr3, i6, length2);
        }
        byte[] bArr4 = new byte[7];
        bArr4[0] = 3;
        bArr4[1] = 2;
        bArr4[2] = (byte) (i5 & 255);
        bArr4[3] = (byte) (i2 & 255);
        bArr4[4] = (byte) (i3 & 255);
        bArr4[5] = (byte) (i4 & 255);
        if (z) {
            bArr4[6] = 1;
        } else {
            bArr4[6] = 0;
        }
        return a(i, bArr4, bArr3);
    }

    public final List a(int i, int i2, int i3, int i4, int i5, byte b, byte[] bArr, byte[] bArr2, boolean z, boolean z2) {
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int i6 = length + 5;
        byte[] bArr3 = new byte[i6 + length2];
        bArr3[0] = b;
        if (i3 == 0) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 1;
        } else if (i3 == 1) {
            bArr3[1] = 0;
            bArr3[2] = 0;
            bArr3[3] = 0;
            bArr3[4] = 2;
        }
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 5, length);
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr3, i6, length2);
        }
        return a(i, new byte[]{3, 2, (byte) (i5 & 255), (byte) (i2 & 255), (byte) (i3 & 255), (byte) (i4 & 255), a(z, z2)}, bArr3);
    }

    public final List a(int i, int i2, int i3, int i4, int i5, byte[] bArr, boolean z, boolean z2) {
        return a(i, new byte[]{3, 2, (byte) (i5 & 255), (byte) (i2 & 255), (byte) (i3 & 255), (byte) (i4 & 255), a(z, z2)}, bArr);
    }

    public final List a(int i, int i2, int i3, int i4, int i5, byte[] bArr, byte[] bArr2, byte[] bArr3, boolean z, boolean z2) {
        int i6;
        byte[] bArr4 = {3, 2, (byte) (i5 & 255), (byte) (i2 & 255), (byte) (i3 & 255), (byte) (i4 & 255), a(z, z2)};
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int length3 = bArr3 != null ? bArr3.length : 0;
        int i7 = length > 0 ? length + 2 : 0;
        if (length2 > 0) {
            i7 = i7 + 2 + length2;
        }
        if (length3 > 0) {
            i7 = i7 + 2 + length3;
        }
        byte[] bArr5 = new byte[i7];
        if (length > 0) {
            bArr5[0] = 0;
            bArr5[1] = (byte) (length & 255);
            System.arraycopy(bArr, 0, bArr5, 2, length);
            i6 = length + 2;
        } else {
            i6 = 0;
        }
        if (length2 > 0) {
            int i8 = i6 + 1;
            bArr5[i6] = 1;
            int i9 = i6 + 2;
            bArr5[i8] = (byte) (length2 & 255);
            System.arraycopy(bArr2, 0, bArr5, i9, length2);
            i6 = i9 + length2;
        }
        if (length3 > 0) {
            bArr5[i6] = 2;
            bArr5[1 + i6] = (byte) (length3 & 255);
            System.arraycopy(bArr3, 0, bArr5, i6 + 2, length3);
        }
        return a(i, bArr4, bArr5);
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2) {
        int length = bArr != null ? bArr.length : 0;
        int length2 = bArr2 != null ? bArr2.length : 0;
        int length3 = bArr3 != null ? bArr3.length : 0;
        Locale locale = Locale.US;
        ZLogger.v(String.format(locale, "assembleEqPacketData:(%d) %s", Integer.valueOf(length), DataConverter.bytes2Hex(bArr)));
        ZLogger.v(String.format(locale, "assembleEqPacketData:(%d) %s", Integer.valueOf(length2), DataConverter.bytes2Hex(bArr2)));
        ZLogger.v(String.format(locale, "assembleEqPacketData:(%d,%d,%d) %s", Integer.valueOf(length3), Integer.valueOf(i), Integer.valueOf(i2), DataConverter.bytes2Hex(bArr3)));
        byte[] bArr4 = new byte[length + length2 + i2];
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr4, 0, length);
        } else {
            length = 0;
        }
        if (length2 > 0) {
            System.arraycopy(bArr2, 0, bArr4, length, length2);
            length += length2;
        }
        if (length3 > 0 && i2 > 0) {
            System.arraycopy(bArr3, i, bArr4, length, i2);
        }
        return bArr4;
    }

    public final List a(int i, byte[] bArr, byte[] bArr2) {
        int i2;
        int i3;
        byte[] bArrA;
        int length = bArr2 != null ? bArr2.length : 0;
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            int i4 = (length - 1) / 224;
            int i5 = i4 + 1;
            ZLogger.v("encodeEqPacketData:num=" + i5);
            if (i5 <= 1) {
                arrayList.add(a(bArr, FrameHeader.assembleSinglePacket(length), bArr2, 0, length));
                return arrayList;
            }
            int i6 = 0;
            int i7 = 0;
            int i8 = length;
            while (i6 < i5) {
                if (i8 >= 224) {
                    i3 = i8 - 224;
                    i2 = 224;
                } else {
                    i2 = i8;
                    i3 = 0;
                }
                if (i6 == 0) {
                    bArrA = a(bArr, FrameHeader.assembleStartPacket(length, i2), bArr2, i7, i2);
                } else if (i6 == i4) {
                    bArrA = a(bArr, FrameHeader.assembleEndPacket(i6, i2), bArr2, i7, i2);
                } else {
                    bArrA = a(bArr, FrameHeader.assembleContinuePacket(i6, i2), bArr2, i7, i2);
                }
                arrayList.add(bArrA);
                i7 += i2;
                i6++;
                i8 = i3;
            }
            return arrayList;
        }
        arrayList.add(a(bArr, FrameHeader.assembleSinglePacket(length), bArr2, 0, length));
        return arrayList;
    }
}
