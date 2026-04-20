package com.baidu.location.f.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.DhcpInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.location.f.g;
import com.baidu.location.f.k;
import com.baidu.location.f.p;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class d implements com.baidu.location.f.b.a {
    private Context h;
    private boolean b = false;
    private WifiManager e = null;
    private b f = null;
    private p g = null;
    private AtomicInteger i = new AtomicInteger(0);
    public long a = 0;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private long m = 0;
    private WifiInfo n = null;
    private String o = null;
    private final Object p = new Object();
    private final Object q = new Object();
    private Handler r = null;
    private String s = null;

    public static class a {
        private static d a = new d();
    }

    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null) {
                return;
            }
            if ((!com.baidu.location.f.b.a.d || k.i().a(intent)) && intent.getAction().equals("android.net.wifi.SCAN_RESULTS")) {
                d.this.a = System.currentTimeMillis() / 1000;
                d.this.r.post(new f(this));
            }
        }
    }

    public static d a() {
        return a.a;
    }

    private synchronized WifiInfo g() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.l > DeviceOrientationRequest.OUTPUT_PERIOD_FAST) {
                WifiManager wifiManager = this.e;
                if (wifiManager != null) {
                    this.n = wifiManager.getConnectionInfo();
                }
                this.l = jCurrentTimeMillis;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.n;
    }

    private void h() {
        int i;
        try {
            if (this.e.isWifiEnabled() || this.e.isScanAlwaysAvailable()) {
                this.e.startScan();
                if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                    k.i().a("wifimanager start scan ...");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.j = System.currentTimeMillis();
        synchronized (this.p) {
            try {
                i = this.i.get();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (i != 0) {
                this.p.wait(i);
            }
        }
    }

    private String i() {
        DhcpInfo dhcpInfo;
        WifiManager wifiManager = this.e;
        if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
            return null;
        }
        return b(dhcpInfo.gateway);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        WifiManager wifiManager = this.e;
        if (wifiManager == null) {
            return;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (scanResults != null && scanResults.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    long j = 0;
                    for (int i = 0; i < scanResults.size(); i++) {
                        if (i == 0) {
                            try {
                                j = (jCurrentTimeMillis - scanResults.get(0).timestamp) / 1000000;
                            } catch (Exception e) {
                                e.printStackTrace();
                                j = 0;
                            }
                            sb.append(scanResults.get(0).BSSID + ";" + Math.abs(scanResults.get(0).level) + ";" + scanResults.get(0).SSID.trim() + ";" + scanResults.get(0).frequency + ";" + j + "|");
                        }
                        sb.append(scanResults.get(i).BSSID + ";" + Math.abs(scanResults.get(i).level) + ";" + scanResults.get(i).SSID.trim() + ";" + scanResults.get(i).frequency + ";" + (((jCurrentTimeMillis - scanResults.get(i).timestamp) / 1000000) - j) + "|");
                    }
                    sb.append("\t");
                    sb.append(simpleDateFormat.format(new Date(jCurrentTimeMillis)));
                    sb.append("\t");
                    sb.append(jCurrentTimeMillis);
                    sb.append("\tnull\n");
                    k.i().a(sb.toString());
                }
            }
            if (scanResults != null) {
                p pVar = new p(scanResults, System.currentTimeMillis());
                synchronized (this.q) {
                    try {
                        p pVar2 = this.g;
                        if (pVar2 == null || !a(pVar, pVar2)) {
                            this.g = pVar;
                        }
                    } finally {
                    }
                }
            }
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.c) {
                e2.printStackTrace();
            }
        }
    }

    public long c() {
        return this.j;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0031 -> B:25:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0033 -> B:25:0x0036). Please report as a decompilation issue!!! */
    public p d() {
        p pVarA;
        synchronized (this.q) {
            pVarA = a(this.g);
        }
        if (pVarA == null || !pVarA.b()) {
            try {
                WifiManager wifiManager = this.e;
                pVarA = wifiManager != null ? new p(wifiManager.getScanResults(), this.j) : new p(null, 0L);
            } catch (Exception e) {
                if (com.baidu.location.f.b.a.c) {
                    e.printStackTrace();
                }
            }
        }
        return pVarA;
    }

    public String e() {
        StringBuffer stringBuffer = new StringBuffer();
        WifiInfo wifiInfoF = a().f();
        String strA = a(wifiInfoF, (String) null);
        if (wifiInfoF == null || strA == null) {
            return null;
        }
        String strReplace = strA.replace(":", "");
        int rssi = wifiInfoF.getRssi();
        String strI = a().i();
        if (rssi < 0) {
            rssi = -rssi;
        }
        if (strReplace == null || rssi >= 100 || "020000000000".equals(strReplace)) {
            return null;
        }
        stringBuffer.append("&wf=");
        stringBuffer.append(strReplace);
        stringBuffer.append(";");
        stringBuffer.append("" + rssi + ";");
        String ssid = wifiInfoF.getSSID();
        if (ssid != null && (ssid.contains("&") || ssid.contains(";"))) {
            ssid = ssid.replace("&", "_");
        }
        stringBuffer.append(ssid);
        stringBuffer.append("&wf_n=1");
        if (strI != null) {
            stringBuffer.append("&wf_gw=");
            stringBuffer.append(strI);
        }
        return stringBuffer.toString();
    }

    public WifiInfo f() {
        try {
            WifiInfo wifiInfoG = g();
            String strA = a(wifiInfoG, (String) null);
            if (wifiInfoG != null && strA != null && wifiInfoG.getRssi() > -100) {
                String strReplace = strA.replace(":", "");
                if (!"000000000000".equals(strReplace) && !"".equals(strReplace)) {
                    if (!"020000000000".equals(strReplace)) {
                        return wifiInfoG;
                    }
                }
            }
        } catch (Error | Exception unused) {
        }
        return null;
    }

    private String b(long j) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (j & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 8) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 16) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 24) & 255)));
        return stringBuffer.toString();
    }

    public p a(long j) {
        g gVarI;
        String str;
        if (this.e != null && j < 2147483647L) {
            boolean z = com.baidu.location.f.b.a.c;
            if (z && com.baidu.location.f.b.a.d) {
                k.i().a("Wi-Fi diffTime = " + j + "mLastDiffTime = " + this.k);
            }
            if (j == this.k) {
                if (z && com.baidu.location.f.b.a.d) {
                    k.i().a("System.currentTimeMillis() = " + System.currentTimeMillis() + "wifi diffTime = " + j + ", mScanTime = " + this.j);
                }
                if (System.currentTimeMillis() - this.j > j) {
                    if (z && com.baidu.location.f.b.a.d) {
                        gVarI = k.i();
                        str = "time is over";
                        gVarI.a(str);
                    }
                    h();
                }
            } else {
                if (z && com.baidu.location.f.b.a.d) {
                    gVarI = k.i();
                    str = "diffTime is changed";
                    gVarI.a(str);
                }
                h();
            }
        }
        this.k = j;
        return this.g;
    }

    private p a(p pVar) {
        if (pVar != null) {
            return new p(pVar.a, pVar.b);
        }
        return null;
    }

    private String b(String str) {
        return str != null ? (str.contains("&") || str.contains(";")) ? str.replace("&", "_").replace(";", "_") : str : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d6 A[Catch: Exception -> 0x0218, Error -> 0x021b, TryCatch #5 {Exception -> 0x0218, blocks: (B:111:0x020e, B:158:0x0333, B:148:0x02d2, B:150:0x02d6, B:151:0x02da, B:153:0x02e2, B:155:0x02e6, B:156:0x0308, B:159:0x033f, B:161:0x034c, B:163:0x0350, B:166:0x036f, B:168:0x0377, B:170:0x0382, B:174:0x0394, B:176:0x039e, B:178:0x03aa, B:181:0x03be, B:185:0x03d5, B:175:0x039b, B:187:0x03dd, B:189:0x03f5, B:193:0x0408, B:196:0x0422, B:198:0x0428, B:200:0x0437, B:201:0x044f, B:203:0x0455, B:205:0x045d, B:209:0x047a, B:206:0x0466, B:208:0x0474, B:210:0x047e, B:212:0x0482, B:214:0x0486, B:215:0x04a2, B:216:0x04a9, B:218:0x04c9, B:220:0x04d8, B:221:0x04e2), top: B:236:0x020e }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02da A[Catch: Exception -> 0x0218, Error -> 0x021b, TryCatch #5 {Exception -> 0x0218, blocks: (B:111:0x020e, B:158:0x0333, B:148:0x02d2, B:150:0x02d6, B:151:0x02da, B:153:0x02e2, B:155:0x02e6, B:156:0x0308, B:159:0x033f, B:161:0x034c, B:163:0x0350, B:166:0x036f, B:168:0x0377, B:170:0x0382, B:174:0x0394, B:176:0x039e, B:178:0x03aa, B:181:0x03be, B:185:0x03d5, B:175:0x039b, B:187:0x03dd, B:189:0x03f5, B:193:0x0408, B:196:0x0422, B:198:0x0428, B:200:0x0437, B:201:0x044f, B:203:0x0455, B:205:0x045d, B:209:0x047a, B:206:0x0466, B:208:0x0474, B:210:0x047e, B:212:0x0482, B:214:0x0486, B:215:0x04a2, B:216:0x04a9, B:218:0x04c9, B:220:0x04d8, B:221:0x04e2), top: B:236:0x020e }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03dd A[Catch: Exception -> 0x0218, Error -> 0x021b, TryCatch #5 {Exception -> 0x0218, blocks: (B:111:0x020e, B:158:0x0333, B:148:0x02d2, B:150:0x02d6, B:151:0x02da, B:153:0x02e2, B:155:0x02e6, B:156:0x0308, B:159:0x033f, B:161:0x034c, B:163:0x0350, B:166:0x036f, B:168:0x0377, B:170:0x0382, B:174:0x0394, B:176:0x039e, B:178:0x03aa, B:181:0x03be, B:185:0x03d5, B:175:0x039b, B:187:0x03dd, B:189:0x03f5, B:193:0x0408, B:196:0x0422, B:198:0x0428, B:200:0x0437, B:201:0x044f, B:203:0x0455, B:205:0x045d, B:209:0x047a, B:206:0x0466, B:208:0x0474, B:210:0x047e, B:212:0x0482, B:214:0x0486, B:215:0x04a2, B:216:0x04a9, B:218:0x04c9, B:220:0x04d8, B:221:0x04e2), top: B:236:0x020e }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x033f A[EDGE_INSN: B:250:0x033f->B:159:0x033f BREAK  A[LOOP:0: B:47:0x00d4->B:158:0x0333], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(int r36, boolean r37, com.baidu.location.f.p r38, int r39) {
        /*
            Method dump skipped, instruction units count: 1266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.d.a(int, boolean, com.baidu.location.f.p, int):java.lang.String");
    }

    public void b() {
        if (this.b) {
            try {
                this.h.unregisterReceiver(this.f);
                this.a = 0L;
            } catch (Exception e) {
                if (com.baidu.location.f.b.a.c) {
                    e.printStackTrace();
                }
            }
            this.f = null;
            this.e = null;
            this.b = false;
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("wifimanager stop ...");
            }
        }
    }

    public synchronized String a(WifiInfo wifiInfo, String str) {
        if (wifiInfo == null && str == null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.m > 1000) {
                if (wifiInfo != null) {
                    this.o = wifiInfo.getBSSID();
                } else {
                    this.o = str;
                }
                this.m = jCurrentTimeMillis;
            }
            return this.o;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String a(p pVar, int i, String str, boolean z, int i2) {
        long jElapsedRealtimeNanos;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        String str4;
        boolean z2;
        long j;
        boolean z3;
        long j2;
        boolean z4;
        String str5 = str;
        if (pVar.a() < 1) {
            return null;
        }
        ArrayList<Long> arrayList = new ArrayList();
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z5 = jElapsedRealtimeNanos > 0;
        StringBuffer stringBuffer = new StringBuffer(512);
        int size = pVar.a.size();
        long j3 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z6 = true;
        while (true) {
            if (i7 >= size) {
                str2 = "|";
                str3 = ";%d;";
                i3 = size;
                i4 = i8;
                i5 = i9;
                break;
            }
            i3 = size;
            if (pVar.a.get(i7) == null || pVar.a.get(i7).level == 0) {
                j = jElapsedRealtimeNanos;
                z3 = z5;
            } else {
                int i10 = i6 + 1;
                if (z6) {
                    stringBuffer.append("&wf=");
                    z6 = false;
                } else {
                    stringBuffer.append("|");
                }
                String strReplace = pVar.a.get(i7).BSSID.replace(":", "");
                stringBuffer.append(strReplace);
                if (str5 != null && strReplace.equals(str5)) {
                    i9 = i10;
                }
                int i11 = pVar.a.get(i7).level;
                if (i11 < 0) {
                    i11 = -i11;
                }
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i11)));
                i4 = i8 + 1;
                if (z5) {
                    try {
                        str3 = ";%d;";
                        z3 = z5;
                    } catch (Throwable th) {
                        th = th;
                        str3 = ";%d;";
                        z3 = z5;
                    }
                    try {
                        j2 = (jElapsedRealtimeNanos - pVar.a.get(i7).timestamp) / 1000000;
                    } catch (Throwable th2) {
                        th = th2;
                        if (com.baidu.location.f.b.a.c) {
                            th.printStackTrace();
                        }
                        j2 = 0;
                    }
                    boolean z7 = com.baidu.location.f.b.a.c;
                    if (z7 && com.baidu.location.f.b.a.d) {
                        str2 = "|";
                        g gVarI = k.i();
                        z4 = z6;
                        StringBuilder sb = new StringBuilder();
                        j = jElapsedRealtimeNanos;
                        sb.append("wifi noUpdateTime = ");
                        sb.append(j2);
                        gVarI.a(sb.toString());
                    } else {
                        str2 = "|";
                        z4 = z6;
                        j = jElapsedRealtimeNanos;
                    }
                    arrayList.add(Long.valueOf(j2));
                    if (j2 > j3) {
                        if (z7 && com.baidu.location.f.b.a.d) {
                            k.i().a("wifi maxScanTime = " + j2);
                        }
                        j3 = j2;
                    }
                } else {
                    str2 = "|";
                    z4 = z6;
                    j = jElapsedRealtimeNanos;
                    str3 = ";%d;";
                    z3 = z5;
                }
                if (i4 > i) {
                    i5 = i9;
                    z6 = z4;
                    break;
                }
                i8 = i4;
                i6 = i10;
                z6 = z4;
            }
            i7++;
            str5 = str;
            size = i3;
            z5 = z3;
            jElapsedRealtimeNanos = j;
        }
        if (z) {
            return stringBuffer.toString();
        }
        if (i5 > 0) {
            stringBuffer.append("&wf_n=");
            stringBuffer.append(i5);
        }
        if (i4 > i) {
            z2 = true;
            str4 = str2;
            if (i2 > i + 1) {
                int i12 = i4;
                int i13 = i3;
                while (i12 < i13) {
                    if (i12 == i4) {
                        stringBuffer.append("&wf2=");
                    } else {
                        stringBuffer.append(str4);
                    }
                    stringBuffer.append(pVar.a.get(i12).BSSID.replace(":", ""));
                    int i14 = pVar.a.get(i12).level;
                    if (i14 < 0) {
                        i14 = -i14;
                    }
                    String str6 = str3;
                    stringBuffer.append(String.format(Locale.CHINA, str6, Integer.valueOf(i14)));
                    if (i12 >= i2) {
                        break;
                    }
                    i12++;
                    str3 = str6;
                }
            }
        } else {
            str4 = str2;
            z2 = true;
        }
        if (z6) {
            return null;
        }
        if (j3 > 10 && arrayList.size() > 0 && ((Long) arrayList.get(0)).longValue() > 0) {
            StringBuffer stringBuffer2 = new StringBuffer(128);
            stringBuffer2.append("&wf_ut=");
            Long l = (Long) arrayList.get(0);
            for (Long l2 : arrayList) {
                if (z2) {
                    stringBuffer2.append(l2.longValue());
                    z2 = false;
                } else {
                    long jLongValue = l2.longValue() - l.longValue();
                    if (jLongValue != 0) {
                        stringBuffer2.append("" + jLongValue);
                    }
                }
                stringBuffer2.append(str4);
            }
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("wifi scantime list str = " + stringBuffer2.toString());
            }
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }

    public void a(int i) {
        this.i.set(i);
    }

    public void a(Context context, List<String> list) {
        if (this.b) {
            return;
        }
        this.h = context;
        this.e = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f = new b();
        if (this.r == null) {
            this.r = new Handler(Looper.getMainLooper());
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!list.contains("android.net.wifi.SCAN_RESULTS")) {
            list.add("android.net.wifi.SCAN_RESULTS");
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.h.registerReceiver(this.f, new IntentFilter(it.next()));
            }
        } catch (Exception e) {
            if (com.baidu.location.f.b.a.c) {
                e.printStackTrace();
            }
        }
        this.b = true;
        if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
            k.i().a("wifimanager start ...");
        }
    }

    public boolean a(p pVar, p pVar2) {
        List<ScanResult> list = pVar.a;
        if (list == null || pVar2 == null || pVar2.a == null) {
            return false;
        }
        int iMin = Math.min(list.size(), pVar2.a.size());
        for (int i = 0; i < iMin; i++) {
            try {
                if (pVar.a.get(i) != null) {
                    String str = pVar.a.get(i).BSSID;
                    String str2 = pVar2.a.get(i).BSSID;
                    if (!TextUtils.isEmpty(str) && !str.equals(str2)) {
                        return false;
                    }
                }
            } catch (Exception e) {
                if (com.baidu.location.f.b.a.c) {
                    e.printStackTrace();
                }
                return false;
            }
        }
        return true;
    }

    public static boolean a(p pVar, p pVar2, float f) {
        if (pVar != null && pVar2 != null) {
            List<ScanResult> list = pVar.a;
            List<ScanResult> list2 = pVar2.a;
            if (list == list2) {
                return true;
            }
            if (list != null && list2 != null) {
                int size = list.size();
                int size2 = list2.size();
                if (size == 0 && size2 == 0) {
                    return true;
                }
                if (size != 0 && size2 != 0) {
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        String str = list.get(i2) != null ? list.get(i2).BSSID : null;
                        if (str != null) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                }
                                String str2 = list2.get(i3) != null ? list2.get(i3).BSSID : null;
                                if (str2 != null && str.equals(str2)) {
                                    i++;
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                        k.i().a("wifi same!" + (i / size));
                    }
                    if (i >= size * f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("wpa|wep", 2).matcher(str).find();
    }
}
