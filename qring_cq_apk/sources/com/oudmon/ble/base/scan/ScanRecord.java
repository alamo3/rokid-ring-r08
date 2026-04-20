package com.oudmon.ble.base.scan;

import android.os.ParcelUuid;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(api = 21)
public class ScanRecord {
    public static final char[] h = "0123456789ABCDEF".toCharArray();
    public static final ParcelUuid i = ParcelUuid.fromString("00000000-0000-1000-8000-00805F9B34FB");
    public final int a;
    public final List b;
    public final SparseArray c;
    public final Map d;
    public final int e;
    public final String f;
    public final byte[] g;

    private ScanRecord(List<ParcelUuid> list, SparseArray<byte[]> sparseArray, Map<ParcelUuid, byte[]> map, int i2, int i3, String str, byte[] bArr) {
        this.b = list;
        this.c = sparseArray;
        this.d = map;
        this.f = str;
        this.a = i2;
        this.e = i3;
        this.g = bArr;
    }

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b = bArr[i2];
            int i3 = i2 * 2;
            char[] cArr2 = h;
            cArr[i3] = cArr2[(b & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    private static byte[] extractBytes(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.oudmon.ble.base.scan.ScanRecord parseFromBytes(byte[] r15) {
        /*
            r0 = 0
            if (r15 != 0) goto L4
            return r0
        L4:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.util.SparseArray r10 = new android.util.SparseArray
            r10.<init>()
            android.util.ArrayMap r5 = new android.util.ArrayMap
            r5.<init>()
            r2 = 0
            r3 = -1
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r0
            r6 = r3
            r7 = r4
        L1a:
            int r3 = r15.length     // Catch: java.lang.Exception -> L9b
            if (r2 >= r3) goto L89
            int r3 = r2 + 1
            r4 = r15[r2]     // Catch: java.lang.Exception -> L9b
            r9 = 255(0xff, float:3.57E-43)
            r4 = r4 & r9
            if (r4 != 0) goto L27
            goto L89
        L27:
            int r11 = r4 + (-1)
            int r12 = r2 + 2
            r3 = r15[r3]     // Catch: java.lang.Exception -> L9b
            r3 = r3 & r9
            r13 = 22
            r14 = 16
            if (r3 == r13) goto L73
            if (r3 == r9) goto L5c
            switch(r3) {
                case 1: goto L57;
                case 2: goto L53;
                case 3: goto L53;
                case 4: goto L4d;
                case 5: goto L4d;
                case 6: goto L47;
                case 7: goto L47;
                case 8: goto L3d;
                case 9: goto L3d;
                case 10: goto L3a;
                default: goto L39;
            }     // Catch: java.lang.Exception -> L9b
        L39:
            goto L86
        L3a:
            r7 = r15[r12]     // Catch: java.lang.Exception -> L9b
            goto L86
        L3d:
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Exception -> L9b
            byte[] r2 = extractBytes(r15, r12, r11)     // Catch: java.lang.Exception -> L9b
            r8.<init>(r2)     // Catch: java.lang.Exception -> L9b
            goto L86
        L47:
            r2 = 128(0x80, float:1.8E-43)
            parseServiceUuid(r15, r12, r11, r2, r1)     // Catch: java.lang.Exception -> L9b
            goto L86
        L4d:
            r2 = 32
            parseServiceUuid(r15, r12, r11, r2, r1)     // Catch: java.lang.Exception -> L9b
            goto L86
        L53:
            parseServiceUuid(r15, r12, r11, r14, r1)     // Catch: java.lang.Exception -> L9b
            goto L86
        L57:
            r2 = r15[r12]     // Catch: java.lang.Exception -> L9b
            r6 = r2 & 255(0xff, float:3.57E-43)
            goto L86
        L5c:
            int r3 = r2 + 3
            r3 = r15[r3]     // Catch: java.lang.Exception -> L9b
            r3 = r3 & r9
            int r3 = r3 << 8
            r13 = r15[r12]     // Catch: java.lang.Exception -> L9b
            r9 = r9 & r13
            int r3 = r3 + r9
            int r2 = r2 + 4
            int r4 = r4 + (-3)
            byte[] r2 = extractBytes(r15, r2, r4)     // Catch: java.lang.Exception -> L9b
            r10.put(r3, r2)     // Catch: java.lang.Exception -> L9b
            goto L86
        L73:
            byte[] r3 = extractBytes(r15, r12, r14)     // Catch: java.lang.Exception -> L9b
            android.os.ParcelUuid r3 = parseUuidFrom(r3)     // Catch: java.lang.Exception -> L9b
            int r2 = r2 + 18
            int r4 = r4 + (-17)
            byte[] r2 = extractBytes(r15, r2, r4)     // Catch: java.lang.Exception -> L9b
            r5.put(r3, r2)     // Catch: java.lang.Exception -> L9b
        L86:
            int r2 = r12 + r11
            goto L1a
        L89:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Exception -> L9b
            if (r2 == 0) goto L91
            r3 = r0
            goto L92
        L91:
            r3 = r1
        L92:
            com.oudmon.ble.base.scan.ScanRecord r0 = new com.oudmon.ble.base.scan.ScanRecord     // Catch: java.lang.Exception -> L9b
            r2 = r0
            r4 = r10
            r9 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L9b
            return r0
        L9b:
            com.oudmon.ble.base.scan.ScanRecord r0 = new com.oudmon.ble.base.scan.ScanRecord
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = 0
            r3 = 0
            r5 = 0
            r6 = -1
            r2 = r0
            r4 = r10
            r9 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oudmon.ble.base.scan.ScanRecord.parseFromBytes(byte[]):com.oudmon.ble.base.scan.ScanRecord");
    }

    private static int parseServiceUuid(byte[] bArr, int i2, int i3, int i4, List<ParcelUuid> list) {
        while (i3 > 0) {
            list.add(parseUuidFrom(extractBytes(bArr, i2, i4)));
            i3 -= i4;
            i2 += i4;
        }
        return i2;
    }

    public static ParcelUuid parseUuidFrom(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("uuidBytes cannot be null");
        }
        int length = bArr.length;
        if (length != 16 && length != 32 && length != 128) {
            throw new IllegalArgumentException("uuidBytes length invalid - " + length);
        }
        if (length == 128) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            return new ParcelUuid(new UUID(byteBufferOrder.getLong(8), byteBufferOrder.getLong(0)));
        }
        long j = length == 16 ? ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8)) : ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8)) + ((long) ((bArr[2] & 255) << 16)) + ((long) ((bArr[3] & 255) << 24));
        ParcelUuid parcelUuid = i;
        return new ParcelUuid(new UUID(parcelUuid.getUuid().getMostSignificantBits() + (j << 32), parcelUuid.getUuid().getLeastSignificantBits()));
    }

    public static String toString(SparseArray<byte[]> sparseArray) {
        if (sparseArray == null) {
            return "null";
        }
        if (sparseArray.size() == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            sb.append(sparseArray.keyAt(i2));
            sb.append("=");
            sb.append(Arrays.toString(sparseArray.valueAt(i2)));
        }
        sb.append('}');
        return sb.toString();
    }

    public int getAdvertiseFlags() {
        return this.a;
    }

    public byte[] getBytes() {
        return this.g;
    }

    @Nullable
    public String getDeviceName() {
        return this.f;
    }

    public SparseArray<byte[]> getManufacturerSpecificData() {
        return this.c;
    }

    public Map<ParcelUuid, byte[]> getServiceData() {
        return this.d;
    }

    public List<ParcelUuid> getServiceUuids() {
        return this.b;
    }

    public int getTxPowerLevel() {
        return this.e;
    }

    @Nullable
    public byte[] getManufacturerSpecificData(int i2) {
        return (byte[]) this.c.get(i2);
    }

    @Nullable
    public byte[] getServiceData(ParcelUuid parcelUuid) {
        if (parcelUuid == null) {
            return null;
        }
        return (byte[]) this.d.get(parcelUuid);
    }

    public static <T> String toString(Map<T, byte[]> map) {
        if (map == null) {
            return "null";
        }
        if (map.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        Iterator<Map.Entry<T, byte[]>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            T key = it.next().getKey();
            sb.append(key);
            sb.append("=");
            sb.append(Arrays.toString(map.get(key)));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public String toString() {
        return "ScanRecord [mAdvertiseFlags=" + this.a + ", mServiceUuids=" + this.b + ", mManufacturerSpecificData=" + toString((SparseArray<byte[]>) this.c) + ", mServiceData=" + toString(this.d) + ", mTxPowerLevel=" + this.e + ", mDeviceName=" + this.f + "]";
    }
}
