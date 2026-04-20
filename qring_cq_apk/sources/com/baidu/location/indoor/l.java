package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private Context c;
    private BluetoothAdapter f;
    private boolean g;
    private c h;
    com.baidu.location.indoor.c a = com.baidu.location.indoor.d.a().b();
    private boolean d = false;
    private boolean e = false;
    private boolean i = false;
    private String j = null;
    private String k = null;
    private int l = -1;
    private int m = -1;
    private long n = -1;
    private ConcurrentMap<String, ScanResult> o = new ConcurrentHashMap();
    private Object p = null;
    private long q = 0;
    private boolean r = false;
    private long s = -1;

    public class a {
        public String a;
        public int b;
        public long c;

        public a(String str, int i, long j) {
            this.a = str;
            this.b = i;
            this.c = j / 1000000;
        }

        public String toString() {
            return this.a.toUpperCase() + ";" + this.b + ";" + this.c;
        }
    }

    public class b {
        public String a;
        public String b;
        public int c;
        public String d;
        public String e;

        public b(String str, int i, int i2, int i3, String str2) {
            this.a = Integer.toHexString(i);
            this.b = Integer.toHexString(i2);
            this.c = i3;
            this.d = str;
            this.e = str2;
        }

        public String toString() {
            return this.d + "," + this.a + "," + this.b + "," + this.c;
        }
    }

    public interface c {
        void a(boolean z, String str, String str2, String str3);
    }

    public class d implements Comparator<b> {
        public d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.c - bVar2.c;
        }
    }

    public class e implements Comparator<a> {
        public e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar2.b - aVar.b;
        }
    }

    @TargetApi(21)
    public l(Context context) {
        this.g = false;
        this.c = context;
        if (this.f == null) {
            try {
                this.f = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
                this.g = this.c.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private b a(String str, int i, int i2, int i3, String str2, com.baidu.location.indoor.c cVar) {
        int i4;
        int i5;
        String str3;
        String[] strArrB;
        if (cVar == null) {
            return null;
        }
        if (com.baidu.location.b.e.a().dr != 1 || (strArrB = cVar.b()) == null || strArrB.length <= 0) {
            i4 = i;
            i5 = i2;
            str3 = str2;
        } else {
            int i6 = i;
            int i7 = i2;
            String upperCase = str2;
            for (String str4 : strArrB) {
                if (str.equalsIgnoreCase(str4)) {
                    String[] strArrA = m.a(i6, i7, upperCase);
                    try {
                        if (strArrA.length >= 3) {
                            i6 = Integer.parseInt(strArrA[0]);
                            i7 = Integer.parseInt(strArrA[1]);
                            upperCase = strArrA[2].toUpperCase();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            i4 = i6;
            i5 = i7;
            str3 = upperCase;
        }
        return new b(str, i4, i5, i3, str3);
    }

    private String b(List<b> list, int i) {
        if (list == null || list.size() <= 0) {
            this.m = 0;
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Collections.sort(list, new d());
        sb.append(list.get(0).toString());
        for (int i2 = 1; i2 < list.size() && i2 < i; i2++) {
            sb.append("|");
            sb.append(list.get(i2).toString());
        }
        this.m = list.size();
        return sb.toString();
    }

    private void g() {
        a();
    }

    private boolean h() {
        return System.currentTimeMillis() - this.n > DeviceOrientationRequest.OUTPUT_PERIOD_FAST;
    }

    private boolean i() {
        return System.currentTimeMillis() - this.s > DeviceOrientationRequest.OUTPUT_PERIOD_FAST;
    }

    private void j() {
        this.j = "";
        this.k = "";
        this.m = -1;
        this.l = -1;
        this.n = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean k() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.io.File r1 = new java.io.File
            android.content.Context r2 = r7.c
            java.io.File r2 = r2.getCacheDir()
            java.lang.String r3 = "ibct"
            r1.<init>(r2, r3)
            boolean r2 = r1.exists()
            r3 = 0
            if (r2 != 0) goto L17
            return r3
        L17:
            r2 = 0
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L40
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Exception -> L40
            r5.<init>(r1)     // Catch: java.lang.Exception -> L40
            r4.<init>(r5)     // Catch: java.lang.Exception -> L40
            r1 = r2
            r2 = r0
        L24:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L3c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3a
            r5.<init>()     // Catch: java.lang.Exception -> L3a
            r5.append(r2)     // Catch: java.lang.Exception -> L3a
            r5.append(r1)     // Catch: java.lang.Exception -> L3a
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Exception -> L3a
            goto L24
        L3a:
            r2 = move-exception
            goto L44
        L3c:
            r4.close()     // Catch: java.lang.Exception -> L40
            goto L48
        L40:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
        L44:
            r2.printStackTrace()
            r2 = r1
        L48:
            if (r2 == 0) goto L6b
            java.lang.String r1 = r2.trim()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L55
            goto L6b
        L55:
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L6b
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L6b
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6b
            long r4 = r4 - r0
            r0 = 259200(0x3f480, double:1.28062E-318)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L6b
            r0 = 1
            return r0
        L6b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.indoor.l.k():boolean");
    }

    private void l() {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.c.getCacheDir(), "ibct"));
            fileWriter.write(System.currentTimeMillis() + "");
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    @TargetApi(21)
    public void c() {
        if (this.i) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this.f.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan((ScanCallback) this.p);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.i = false;
            this.r = false;
            this.s = -1L;
            j();
        }
    }

    public String d() {
        a(this.o);
        return this.j;
    }

    public long e() {
        return this.n;
    }

    public boolean f() {
        return System.currentTimeMillis() - this.n <= DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT;
    }

    public b a(byte[] bArr, int i, String str) {
        com.baidu.location.indoor.c cVarB;
        int i2 = -i;
        if (str == null || i2 < 0 || (cVarB = com.baidu.location.indoor.d.a().b()) == null) {
            return null;
        }
        for (int i3 = 2; i3 <= 5; i3++) {
            byte b2 = bArr[i3 + 2];
            if ((b2 & 255) == 2 && (bArr[i3 + 3] & 255) == 21) {
                String strA = a(Arrays.copyOfRange(bArr, 9, 25));
                String[] strArrC = cVarB.c();
                if (strArrC != null && strArrC.length > 0) {
                    for (String str2 : strArrC) {
                        if (strA.equalsIgnoreCase(str2)) {
                            return a(strA, ((bArr[i3 + 20] & 255) * 256) + (bArr[i3 + 21] & 255), ((bArr[i3 + 22] & 255) * 256) + (bArr[i3 + 23] & 255), i2, str, cVarB);
                        }
                    }
                }
                return null;
            }
            byte b3 = bArr[i3];
            if (((b3 & 255) != 45 || (bArr[i3 + 1] & 255) != 36 || (b2 & 255) != 191 || (bArr[i3 + 3] & 255) != 22) && (b3 & 255) == 173 && (bArr[i3 + 1] & 255) == 119 && (b2 & 255) == 0) {
                byte b4 = bArr[i3 + 3];
            }
        }
        return null;
    }

    public void b() {
        this.e = false;
        this.d = false;
        this.r = false;
        this.s = -1L;
    }

    private String a(List<a> list, int i) {
        StringBuilder sb = new StringBuilder();
        Collections.sort(list, new e());
        sb.append(list.get(0).toString());
        for (int i2 = 1; i2 < list.size() && i2 < i; i2++) {
            sb.append("|");
            sb.append(list.get(i2).toString());
        }
        this.l = list.size();
        return sb.toString();
    }

    public static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = b;
            cArr[i2] = cArr2[(b2 & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b2 & 15];
        }
        String str = new String(cArr);
        try {
            return str.toUpperCase();
        } catch (Exception unused) {
            return str;
        }
    }

    @TargetApi(21)
    private void a(ConcurrentMap<String, ScanResult> concurrentMap) {
        byte[] bArr;
        ArrayList<ScanResult> arrayList = new ArrayList(concurrentMap.values());
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ScanResult scanResult : arrayList) {
            byte[] bytes = scanResult.getScanRecord().getBytes();
            if (bytes.length >= 26) {
                b bVarA = a(bytes, scanResult.getRssi(), scanResult.getDevice().getAddress().replaceAll(":", ""));
                if (bVarA != null) {
                    arrayList4.add(bVarA);
                    bArr = bytes;
                    arrayList3.add(new a(bVarA.e, scanResult.getRssi(), scanResult.getTimestampNanos()));
                } else {
                    bArr = bytes;
                }
                String strA = a(Arrays.copyOfRange(bArr, 9, 25));
                arrayList2.add(strA);
                map.put(strA, scanResult.getDevice().getName());
                map2.put(strA, a(Arrays.copyOfRange(bArr, 0, 9)));
                if (map3.get(strA) == null) {
                    map3.put(strA, 0);
                }
                map3.put(strA, Integer.valueOf(((Integer) map3.get(strA)).intValue() + 1));
            }
        }
        String str = null;
        int iIntValue = 0;
        for (String str2 : map3.keySet()) {
            if (((Integer) map3.get(str2)).intValue() > iIntValue) {
                iIntValue = ((Integer) map3.get(str2)).intValue();
                str = str2;
            }
        }
        boolean z = iIntValue > 3;
        c cVar = this.h;
        if (cVar != null && this.d) {
            cVar.a(z, str, (String) map.get(str), (String) map2.get(str));
            this.d = false;
        }
        if (arrayList3.size() > 2) {
            this.j = a(arrayList3, 32);
            this.k = b(arrayList4, 32);
        } else {
            this.j = "";
            this.k = "";
        }
        if (this.i && com.baidu.location.indoor.d.a().b() != null && h() && !this.r && i()) {
            g();
        }
    }

    public boolean a() {
        BluetoothAdapter bluetoothAdapter = this.f;
        if (bluetoothAdapter != null && this.g) {
            try {
                return bluetoothAdapter.isEnabled();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public boolean a(c cVar) {
        if (this.d || this.e) {
            return false;
        }
        this.e = true;
        if (!a() || k()) {
            return false;
        }
        l();
        this.h = cVar;
        return true;
    }
}
