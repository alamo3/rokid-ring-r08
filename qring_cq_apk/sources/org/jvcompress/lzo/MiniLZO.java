package org.jvcompress.lzo;

import java.io.File;
import java.io.FileInputStream;
import java.io.PrintStream;
import org.jvcompress.util.MInt;

/* JADX INFO: loaded from: classes5.dex */
public final class MiniLZO implements LZOConstants {
    private static final int U(byte b) {
        return b & 255;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0016. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:116:0x003c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int _lzo1x_1_do_compress(byte[] r19, int r20, byte[] r21, org.jvcompress.util.MInt r22, int[] r23) {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jvcompress.lzo.MiniLZO._lzo1x_1_do_compress(byte[], int, byte[], org.jvcompress.util.MInt, int[]):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e A[LOOP:0: B:24:0x0050->B:27:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[EDGE_INSN: B:30:0x0060->B:28:0x0060 BREAK  A[LOOP:0: B:24:0x0050->B:27:0x005e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int lzo1x_1_compress(byte[] r6, int r7, byte[] r8, org.jvcompress.util.MInt r9, int[] r10) {
        /*
            r0 = 13
            r1 = 0
            if (r7 > r0) goto L8
            r10 = r7
            r0 = r1
            goto Le
        L8:
            int r10 = _lzo1x_1_do_compress(r6, r7, r8, r9, r10)
            int r0 = r9.a
        Le:
            r2 = 3
            if (r10 <= 0) goto L60
            int r7 = r7 - r10
            if (r0 != 0) goto L21
            r3 = 238(0xee, float:3.34E-43)
            if (r10 > r3) goto L21
            int r3 = r0 + 1
            int r4 = r10 + 17
            byte r4 = (byte) r4
            r8[r0] = r4
        L1f:
            r0 = r3
            goto L50
        L21:
            if (r10 > r2) goto L2d
            int r3 = r0 + (-2)
            r4 = r8[r3]
            byte r5 = (byte) r10
            r4 = r4 | r5
            byte r4 = (byte) r4
            r8[r3] = r4
            goto L50
        L2d:
            r3 = 18
            if (r10 > r3) goto L39
            int r3 = r0 + 1
            int r4 = r10 + (-3)
            byte r4 = (byte) r4
            r8[r0] = r4
            goto L1f
        L39:
            int r3 = r10 + (-18)
            int r4 = r0 + 1
            r8[r0] = r1
        L3f:
            r0 = 255(0xff, float:3.57E-43)
            if (r3 <= r0) goto L4b
            int r3 = r3 + (-255)
            int r0 = r4 + 1
            r8[r4] = r1
            r4 = r0
            goto L3f
        L4b:
            int r0 = r4 + 1
            byte r3 = (byte) r3
            r8[r4] = r3
        L50:
            int r3 = r0 + 1
            int r4 = r7 + 1
            r7 = r6[r7]
            r8[r0] = r7
            int r10 = r10 + (-1)
            r0 = r3
            if (r10 > 0) goto L5e
            goto L60
        L5e:
            r7 = r4
            goto L50
        L60:
            int r6 = r0 + 1
            r7 = 17
            r8[r0] = r7
            int r7 = r0 + 2
            r8[r6] = r1
            int r0 = r0 + r2
            r8[r7] = r1
            r9.a = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jvcompress.lzo.MiniLZO.lzo1x_1_compress(byte[], int, byte[], org.jvcompress.util.MInt, int[]):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0041. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int lzo1x_decompress(byte[] r19, int r20, byte[] r21, org.jvcompress.util.MInt r22) {
        /*
            Method dump skipped, instruction units count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jvcompress.lzo.MiniLZO.lzo1x_decompress(byte[], int, byte[], org.jvcompress.util.MInt):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01af A[FALL_THROUGH, PHI: r4 r13 r14 r16
  0x01af: PHI (r4v30 int) = (r4v3 int), (r4v34 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r13v15 int) = (r13v2 int), (r13v21 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r14v20 int) = (r14v2 int), (r14v23 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r16v8 int) = (r16v1 int), (r16v10 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01af A[PHI: r4 r13 r14 r16
  0x01af: PHI (r4v30 int) = (r4v3 int), (r4v34 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r13v15 int) = (r13v2 int), (r13v21 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r14v20 int) = (r14v2 int), (r14v23 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r16v8 int) = (r16v1 int), (r16v10 int) binds: [B:24:0x0058, B:96:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int lzo1x_decompress_safe(byte[] r21, int r22, byte[] r23, org.jvcompress.util.MInt r24) {
        /*
            Method dump skipped, instruction units count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jvcompress.lzo.MiniLZO.lzo1x_decompress_safe(byte[], int, byte[], org.jvcompress.util.MInt):int");
    }

    public static void main(String[] strArr) {
        int i = 0;
        int iIntValue = Integer.getInteger("ZERO_FILL", 0).intValue();
        String property = System.getProperty("IFILE", "IFILE");
        try {
            File file = new File(System.getProperty("OFILE", "IFILE"));
            long length = file.length();
            int i2 = (int) length;
            byte[] bArr = new byte[i2];
            File file2 = new File(property);
            byte[] bArr2 = new byte[(int) file2.length()];
            byte[] bArr3 = new byte[(int) file2.length()];
            FileInputStream fileInputStream = new FileInputStream(file);
            FileInputStream fileInputStream2 = new FileInputStream(property);
            if (fileInputStream.read(bArr) > 0) {
                MInt mInt = new MInt();
                PrintStream printStream = System.out;
                printStream.println("Decompressing byte.length=" + length);
                lzo1x_decompress(bArr, i2, bArr2, mInt);
                printStream.println("Got decompressed length:" + mInt.a);
                if (iIntValue > 0) {
                    printStream.println("Doing zero fill check");
                    while (i < mInt.a) {
                        if (bArr2[i] != 0) {
                            throw new AssertionError("Decompreesed values not matching to Zero @:" + i);
                        }
                        i++;
                    }
                    return;
                }
                fileInputStream2.read(bArr3);
                while (i < mInt.a) {
                    if (bArr2[i] != bArr3[i]) {
                        throw new AssertionError("Decompreesed values not matching to Zero @:" + i);
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
