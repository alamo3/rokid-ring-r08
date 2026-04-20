package org.jvcompress.lzo;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class Min1Comp {
    private static String R(long j, long j2, long j3) {
        long j4 = j + 1;
        return ", millis:" + j4 + ", MB/sec:" + (((1000 * j2) / j4) / 1000000) + ", ratio:" + (((j3 + 1) * 100) / j2);
    }

    private static void clearDict(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    private static void fillPartillyRandom(int i, byte[] bArr, Random random, boolean z) {
        int i2 = 0;
        do {
            int iNextInt = z ? random.nextInt(10) : 1;
            byte bNextInt = (byte) random.nextInt(i);
            int i3 = 0;
            while (i3 < iNextInt && i2 < bArr.length) {
                bArr[i2] = bNextInt;
                i3++;
                i2++;
            }
        } while (i2 < bArr.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0332, code lost:
    
        throw new java.lang.AssertionError(r9 + r4 + r0 + r8 + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x035b, code lost:
    
        if (r1 == 0) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 894
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jvcompress.lzo.Min1Comp.main(java.lang.String[]):void");
    }
}
