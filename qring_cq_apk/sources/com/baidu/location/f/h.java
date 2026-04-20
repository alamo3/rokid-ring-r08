package com.baidu.location.f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.f.k;
import com.baidu.location.h.s;
import com.baidu.location.pb.CellCommonValue;
import com.baidu.location.pb.CellValue;
import com.baidu.location.pb.CellValueList;
import com.baidu.location.pb.LteCellValue;
import com.baidu.location.pb.NrCellValue;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.protobuf.micro.ByteStringMicro;
import com.realsil.sdk.bbpro.s2.d0;
import com.realsil.sdk.bbpro.s2.g0;
import com.realsil.sdk.bbpro.s2.h0;
import com.realsil.sdk.bbpro.s2.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private k e;
    private b f;
    private TelephonyManager g;
    private final String a = "NetLocDataManager";
    private final int b = 2000;
    private final int c = 100;
    private final int d = 30000;
    private ConnectivityManager h = null;
    private WifiManager i = null;
    private Handler j = null;
    private String k = null;
    private boolean l = false;
    private long m = 0;
    private long n = 0;
    private long o = 0;
    private long p = 0;
    private boolean q = false;
    private boolean r = false;
    private long s = 0;

    public static class a {
        private static final h a = new h();
    }

    public class b extends g {
        private long b = 0;
        private boolean c = false;

        public b() {
        }

        @Override // com.baidu.location.f.g
        public void a(String str) {
        }

        @Override // com.baidu.location.f.g
        public boolean a(Intent intent) {
            String action = intent.getAction();
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                boolean booleanExtra = intent.getBooleanExtra("resultsUpdated", true);
                h.this.n = System.currentTimeMillis() / 1000;
                if (h.this.j == null) {
                    return true;
                }
                h.this.j.post(new j(this, booleanExtra));
            } else if (action.equals("android.net.wifi.STATE_CHANGE")) {
                if (!((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState().equals(NetworkInfo.State.CONNECTED) || System.currentTimeMillis() - this.b < DeviceOrientationRequest.OUTPUT_PERIOD_FAST) {
                    return false;
                }
                this.b = System.currentTimeMillis();
                if (!this.c) {
                    this.c = true;
                    return false;
                }
                if (h.this.j == null) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.baidu.location.f.g
        public boolean a(List<CellInfo> list) {
            com.baidu.location.c.b.a().e();
            return true;
        }
    }

    public static class c implements Comparator<ScanResult> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    public static class d implements Comparator<m> {
        private d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(m mVar, m mVar2) {
            return mVar.g - mVar2.g;
        }
    }

    private synchronized String v() {
        String str;
        str = this.k;
        return (str == null || str.length() == 0) ? null : this.k.replace("\n", "");
    }

    private int w() {
        try {
            TelephonyManager telephonyManager = this.g;
            if (telephonyManager != null) {
                return s.a(telephonyManager.getSignalStrength(), "getLteRssnr");
            }
            return Integer.MAX_VALUE;
        } catch (Exception unused) {
            return Integer.MAX_VALUE;
        }
    }

    public int a(CellIdentityNr cellIdentityNr) {
        try {
            return s.a(cellIdentityNr, "getHwTac");
        } catch (Throwable unused) {
            return -1;
        }
    }

    @SuppressLint({"NewApi"})
    public long b(p pVar) {
        long jElapsedRealtimeNanos;
        long j;
        List<ScanResult> list = pVar.a;
        if (list == null || list.size() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z = jElapsedRealtimeNanos > 0;
        if (!z) {
            return 0L;
        }
        int size = pVar.a.size();
        if (size > 16) {
            size = 16;
        }
        long j2 = 2147483647L;
        for (int i = 0; i < size; i++) {
            if (pVar.a.get(i) != null && pVar.a.get(i).level != 0 && z) {
                try {
                    j = (jElapsedRealtimeNanos - pVar.a.get(i).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j = 0;
                }
                if (j < j2) {
                    j2 = j;
                }
            }
        }
        if (!z) {
            j2 = 0;
        }
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    @SuppressLint({"NewApi"})
    public long c(p pVar) {
        long jElapsedRealtimeNanos;
        long j;
        List<ScanResult> list = pVar.a;
        if (list == null || list.size() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z = jElapsedRealtimeNanos > 0;
        if (!z) {
            return 0L;
        }
        int size = pVar.a.size();
        if (size > 16) {
            size = 16;
        }
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            if (pVar.a.get(i) != null && pVar.a.get(i).level != 0 && z) {
                try {
                    j = (jElapsedRealtimeNanos - pVar.a.get(i).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j = 0;
                }
                if (j > j2) {
                    j2 = j;
                }
            }
        }
        return j2;
    }

    public long d(p pVar) {
        long jElapsedRealtimeNanos;
        long j;
        if (pVar.a() == 0) {
            return 0L;
        }
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z = jElapsedRealtimeNanos > 0;
        if (!z) {
            return 0L;
        }
        int size = pVar.a.size();
        if (size > 16) {
            size = 16;
        }
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        for (int i = 0; i < size; i++) {
            if (pVar.a.get(i) != null && pVar.a.get(i).level != 0 && z) {
                try {
                    j = (jElapsedRealtimeNanos - pVar.a.get(i).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j = 0;
                }
                j4 += j;
                j2++;
                if (j > j3) {
                    j3 = j;
                }
            }
        }
        return j2 > 1 ? (j4 - j3) / (j2 - 1) : j3;
    }

    public boolean e() {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.e();
        }
        return false;
    }

    public synchronized com.baidu.location.f.a f() {
        k kVar = this.e;
        if (kVar == null) {
            return null;
        }
        kVar.b(1000);
        a(this.g, s.aJ, s.aK, s.aL, s.aM);
        com.baidu.location.f.a aVarE = this.e.e(30000);
        this.q = a(aVarE, 30000, com.baidu.location.b.e.a().dI);
        return aVarE;
    }

    public int g() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = this.h;
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return 0;
            }
            return activeNetworkInfo.getSubtype();
        } catch (Exception unused) {
            return 0;
        }
    }

    public String h() {
        int simState = -1;
        try {
            TelephonyManager telephonyManager = this.g;
            if (telephonyManager != null) {
                simState = telephonyManager.getSimState();
            }
        } catch (Exception unused) {
        }
        return "&sim=" + simState;
    }

    public void i() {
        this.s = 0L;
    }

    public boolean j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.m;
        if (jCurrentTimeMillis - j > 0 && jCurrentTimeMillis - j <= DeviceOrientationRequest.OUTPUT_PERIOD_FAST) {
            return false;
        }
        this.m = jCurrentTimeMillis;
        i();
        return k();
    }

    public boolean k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.e;
        long jC = kVar != null ? kVar.c() : 0L;
        long j = jCurrentTimeMillis - jC;
        if (j > 0) {
            long j2 = this.s;
            if (j <= j2 + DeviceOrientationRequest.OUTPUT_PERIOD_FAST || jCurrentTimeMillis - (this.n * 1000) <= j2 + DeviceOrientationRequest.OUTPUT_PERIOD_FAST) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 28 && j < 25000) {
                return false;
            }
            if (m() && !n() && j <= this.s + 10000) {
                return false;
            }
        }
        return a(jC);
    }

    public long l() {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.c();
        }
        return 0L;
    }

    public boolean m() {
        try {
            ConnectivityManager connectivityManager = this.h;
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(1).isConnected();
            }
            return false;
        } catch (Error | Exception unused) {
            return false;
        }
    }

    public boolean n() {
        return false;
    }

    public List<WifiConfiguration> o() {
        try {
            WifiManager wifiManager = this.i;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    public String p() {
        WifiManager wifiManager = this.i;
        if (wifiManager == null) {
            return "";
        }
        try {
            if (!wifiManager.isWifiEnabled()) {
                if (!this.i.isScanAlwaysAvailable()) {
                    return "";
                }
            }
            return "&wifio=1";
        } catch (Exception | NoSuchMethodError unused) {
            return "";
        }
    }

    public String q() {
        k kVar = this.e;
        if (kVar == null || s.f == 4) {
            return null;
        }
        return kVar.f();
    }

    public WifiInfo r() {
        k kVar;
        if (s.f == 4 || (kVar = this.e) == null) {
            return null;
        }
        return kVar.g();
    }

    @SuppressLint({"NewApi"})
    public boolean s() {
        try {
            if (!this.i.isWifiEnabled()) {
                if (!this.i.isScanAlwaysAvailable()) {
                    return false;
                }
            }
            return true;
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    public String t() {
        p pVarU;
        if (com.baidu.location.b.e.a().dl == 0 || (pVarU = u()) == null || pVarU.a() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ScanResult scanResult : pVarU.a) {
            if (scanResult != null && scanResult.level != 0 && scanResult.BSSID != null) {
                arrayList.add(scanResult);
            }
        }
        Collections.sort(arrayList, new c());
        int iMin = Math.min(com.baidu.location.b.e.a().dn, arrayList.size());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iMin; i++) {
            String strReplace = ((ScanResult) arrayList.get(i)).BSSID.replace(":", "");
            String strB = b(((ScanResult) arrayList.get(i)).SSID);
            int i2 = ((ScanResult) arrayList.get(i)).level;
            if (i2 < 0) {
                i2 = -i2;
            }
            sb.append(strReplace + "," + strB + "," + i2);
            sb.append(";");
        }
        return sb.toString();
    }

    public p u() {
        k kVar = this.e;
        return (kVar == null || s.f == 4) ? new p(null, 0L) : kVar.h();
    }

    private String c(String str) {
        return str != null ? (str.contains("&") || str.contains(";")) ? str.replace("&", "_").replace(";", "_") : str : str;
    }

    public int a(p pVar) {
        int i;
        for (int i2 = 0; i2 < pVar.a(); i2++) {
            if (pVar.a.get(i2) != null && (i = -pVar.a.get(i2).level) > 0) {
                return i;
            }
        }
        return 0;
    }

    public String b(int i, p pVar) {
        if (i == 0) {
            return null;
        }
        int i2 = 1;
        if (pVar.a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        int size = pVar.a.size();
        int i3 = s.N;
        if (size > i3) {
            size = i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            if (pVar.a.get(i5) != null) {
                if ((i2 & i) != 0 && pVar.a.get(i5).BSSID != null) {
                    stringBuffer.append(i4 == 0 ? "&ssid=" : "|");
                    stringBuffer.append(pVar.a.get(i5).BSSID.replace(":", ""));
                    stringBuffer.append(";");
                    stringBuffer.append(c(pVar.a.get(i5).SSID));
                    i4++;
                }
                i2 <<= 1;
            }
        }
        return stringBuffer.toString();
    }

    public String d(com.baidu.location.f.a aVar) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append(aVar.b + 23);
        stringBuffer.append("H");
        stringBuffer.append(aVar.a + 45);
        stringBuffer.append("K");
        stringBuffer.append(aVar.d + 54);
        stringBuffer.append("Q");
        stringBuffer.append(aVar.c + 203);
        return stringBuffer.toString();
    }

    public int a(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    try {
                        i = Integer.parseInt(matcher.group(1));
                    } catch (Throwable unused) {
                    }
                }
            }
            return i;
        }
    }

    public String b(com.baidu.location.f.a aVar) {
        if (this.e == null) {
            return null;
        }
        return this.e.c(aVar) + "&cl_list=" + v();
    }

    public HashSet<String> c(com.baidu.location.f.a aVar) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.b(aVar);
        }
        return null;
    }

    public synchronized void d() {
        c();
        this.g = null;
        this.i = null;
        this.f = null;
    }

    private String b(String str) {
        if (str != null && str.length() > com.baidu.location.b.e.a().dm) {
            str = str.substring(0, com.baidu.location.b.e.a().dm);
        }
        return str != null ? (str.contains("&") || str.contains(";")) ? str.replace("&", "_").replace(";", "_") : str : str;
    }

    public void c() {
        k kVar = this.e;
        if (kVar != null) {
            kVar.b();
        }
    }

    public synchronized void b() {
        if (this.e == null) {
            this.e = new k();
        }
        try {
            b bVar = new b();
            this.f = bVar;
            k kVar = this.e;
            if (kVar != null) {
                kVar.a(bVar);
            }
        } catch (Exception unused) {
        }
    }

    public com.baidu.location.f.a a(com.baidu.location.f.a aVar, TelephonyManager telephonyManager) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.a(aVar, telephonyManager);
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public boolean b(long j) {
        p pVarU;
        try {
            if ((!this.i.isWifiEnabled() && !this.i.isScanAlwaysAvailable()) || m() || (pVarU = u()) == null) {
                return false;
            }
            return a(pVarU, j);
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    public static h a() {
        return a.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.telephony.TelephonyManager, com.baidu.location.f.m] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.baidu.location.f.m] */
    private m a(CellInfo cellInfo, TelephonyManager telephonyManager) {
        ?? r14;
        long jElapsedRealtime;
        long jCurrentTimeMillis;
        long jElapsedRealtimeNanos;
        long jCurrentTimeMillis2;
        long jElapsedRealtimeNanos2;
        long jCurrentTimeMillis3;
        int i = Build.VERSION.SDK_INT;
        m mVar = null;
        CellIdentityNr cellIdentityNrA = null;
        try {
            if (cellInfo instanceof CellInfoGsm) {
                m mVar2 = new m();
                CellIdentityGsm cellIdentity = ((CellInfoGsm) cellInfo).getCellIdentity();
                mVar2.a = 1;
                if (cellInfo.isRegistered()) {
                    mVar2.d = 1;
                }
                if (i >= 28) {
                    mVar2.b = cellIdentity.getMccString();
                    mVar2.c = cellIdentity.getMncString();
                    mVar2.f = cellInfo.getCellConnectionStatus();
                } else {
                    mVar2.b = cellIdentity.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity.getMcc());
                    mVar2.c = cellIdentity.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity.getMnc()) : null;
                }
                if (i >= 30) {
                    jElapsedRealtimeNanos2 = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                    jCurrentTimeMillis3 = System.currentTimeMillis();
                } else {
                    jElapsedRealtimeNanos2 = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                    jCurrentTimeMillis3 = System.currentTimeMillis();
                }
                mVar2.e = jCurrentTimeMillis3 - jElapsedRealtimeNanos2;
                r14 = mVar2;
            } else {
                if (cellInfo instanceof CellInfoCdma) {
                    m mVar3 = new m();
                    CellIdentityCdma cellIdentity2 = ((CellInfoCdma) cellInfo).getCellIdentity();
                    mVar3.a = 2;
                    mVar3.c = cellIdentity2.getSystemId() != Integer.MAX_VALUE ? String.valueOf(cellIdentity2.getSystemId()) : null;
                    if (cellInfo.isRegistered()) {
                        mVar3.d = 1;
                    }
                    if (i >= 28) {
                        mVar3.f = cellInfo.getCellConnectionStatus();
                    }
                    try {
                        String networkOperator = telephonyManager.getNetworkOperator();
                        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                            mVar3.b = networkOperator.substring(0, 3);
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        if (i >= 30) {
                            mVar3.e = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis());
                        } else {
                            mVar3.e = System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                        }
                    } catch (Error unused2) {
                        mVar3.e = System.currentTimeMillis();
                    }
                    return mVar3;
                }
                if (!(cellInfo instanceof CellInfoWcdma)) {
                    try {
                        if (i >= 29 && u.a(cellInfo)) {
                            m mVar4 = new m();
                            CellIdentityTdscdma cellIdentity3 = d0.a(cellInfo).getCellIdentity();
                            mVar4.a = 5;
                            if (cellInfo.isRegistered()) {
                                mVar4.d = 1;
                            }
                            mVar4.b = cellIdentity3.getMccString();
                            mVar4.c = cellIdentity3.getMncString();
                            mVar4.f = cellInfo.getCellConnectionStatus();
                            if (i >= 30) {
                                jElapsedRealtime = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                                jCurrentTimeMillis = System.currentTimeMillis();
                                mVar = mVar4;
                            } else {
                                jElapsedRealtime = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                                jCurrentTimeMillis = System.currentTimeMillis();
                                mVar = mVar4;
                            }
                        } else if (cellInfo instanceof CellInfoLte) {
                            n nVar = new n();
                            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                            CellIdentityLte cellIdentity4 = cellInfoLte.getCellIdentity();
                            CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                            nVar.a = 3;
                            if (cellInfo.isRegistered()) {
                                nVar.d = 1;
                            }
                            nVar.h = cellIdentity4.getCi();
                            nVar.i = cellIdentity4.getPci();
                            nVar.j = cellIdentity4.getTac();
                            nVar.r = cellSignalStrength.getTimingAdvance();
                            if (i >= 28) {
                                nVar.b = cellIdentity4.getMccString();
                                nVar.c = cellIdentity4.getMncString();
                                nVar.f = cellInfo.getCellConnectionStatus();
                                nVar.l = cellIdentity4.getBandwidth();
                            } else {
                                if (cellIdentity4.getMcc() != Integer.MAX_VALUE) {
                                    nVar.b = String.valueOf(cellIdentity4.getMcc());
                                }
                                if (cellIdentity4.getMnc() != Integer.MAX_VALUE) {
                                    nVar.c = String.valueOf(cellIdentity4.getMnc());
                                }
                            }
                            nVar.k = cellIdentity4.getEarfcn();
                            if (i >= 29) {
                                nVar.m = Math.abs(cellSignalStrength.getRssi());
                            }
                            nVar.n = Math.abs(cellSignalStrength.getRsrp());
                            nVar.g = Math.abs(cellSignalStrength.getRsrp());
                            nVar.o = cellSignalStrength.getRsrq();
                            int rssnr = cellSignalStrength.getRssnr();
                            if (rssnr == Integer.MAX_VALUE && cellInfo.isRegistered()) {
                                rssnr = w();
                            }
                            nVar.p = rssnr;
                            nVar.q = cellSignalStrength.getCqi();
                            jElapsedRealtime = i >= 30 ? SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis() : (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            mVar = nVar;
                        } else {
                            if (i < 29 || !g0.a(cellInfo)) {
                                return null;
                            }
                            o oVar = new o();
                            try {
                                cellIdentityNrA = com.realsil.sdk.bbpro.s2.b.a(h0.a(cellInfo).getCellIdentity());
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                            CellSignalStrengthNr cellSignalStrengthNrA = com.realsil.sdk.bbpro.s2.i.a(h0.a(cellInfo).getCellSignalStrength());
                            if (cellIdentityNrA != null) {
                                oVar.a = 6;
                                oVar.b = cellIdentityNrA.getMccString();
                                oVar.c = cellIdentityNrA.getMncString();
                                oVar.h = cellIdentityNrA.getNci();
                                oVar.i = cellIdentityNrA.getPci();
                                int tac = cellIdentityNrA.getTac();
                                oVar.j = tac;
                                if (tac == Integer.MAX_VALUE) {
                                    try {
                                        oVar.j = a(cellIdentityNrA);
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (oVar.j == Integer.MAX_VALUE) {
                                    try {
                                        oVar.j = a(cellIdentityNrA.toString());
                                    } catch (Throwable unused4) {
                                    }
                                }
                                oVar.k = cellIdentityNrA.getNrarfcn();
                            }
                            if (cellInfo.isRegistered()) {
                                oVar.d = 1;
                            }
                            oVar.f = cellInfo.getCellConnectionStatus();
                            oVar.l = Math.abs(cellSignalStrengthNrA.getSsRsrp());
                            oVar.g = Math.abs(cellSignalStrengthNrA.getSsRsrp());
                            oVar.m = Math.abs(cellSignalStrengthNrA.getSsRsrq());
                            oVar.n = cellSignalStrengthNrA.getSsSinr();
                            oVar.o = Math.abs(cellSignalStrengthNrA.getCsiRsrp());
                            oVar.p = Math.abs(cellSignalStrengthNrA.getCsiRsrq());
                            oVar.q = cellSignalStrengthNrA.getCsiSinr();
                            oVar.e = System.currentTimeMillis() - (i >= 30 ? SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis() : (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000);
                            r14 = oVar;
                        }
                        mVar.e = jCurrentTimeMillis - jElapsedRealtime;
                        return mVar;
                    } catch (Error unused5) {
                        mVar.e = System.currentTimeMillis();
                        return mVar;
                    }
                }
                m mVar5 = new m();
                CellIdentityWcdma cellIdentity5 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                mVar5.a = 4;
                if (cellInfo.isRegistered()) {
                    mVar5.d = 1;
                }
                if (i >= 28) {
                    mVar5.b = cellIdentity5.getMccString();
                    mVar5.c = cellIdentity5.getMncString();
                    mVar5.f = cellInfo.getCellConnectionStatus();
                } else {
                    mVar5.b = cellIdentity5.getMcc() == Integer.MAX_VALUE ? null : String.valueOf(cellIdentity5.getMcc());
                    mVar5.c = cellIdentity5.getMnc() != Integer.MAX_VALUE ? String.valueOf(cellIdentity5.getMnc()) : null;
                }
                if (i >= 30) {
                    jElapsedRealtimeNanos = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                } else {
                    jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                }
                mVar5.e = jCurrentTimeMillis2 - jElapsedRealtimeNanos;
                r14 = mVar5;
            }
        } catch (Error unused6) {
            telephonyManager.e = System.currentTimeMillis();
            r14 = telephonyManager;
        }
        return r14;
    }

    public p a(int i) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.f(i);
        }
        return null;
    }

    public String a(int i, p pVar) {
        boolean z = true;
        if (pVar.a() < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(512);
        int size = pVar.a.size();
        if (size <= i) {
            i = size;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (pVar.a.get(i2) != null && pVar.a.get(i2).level != 0 && pVar.a.get(i2).BSSID != null) {
                if (z) {
                    z = false;
                } else {
                    stringBuffer.append("|");
                }
                stringBuffer.append(pVar.a.get(i2).BSSID.replace(":", ""));
                int i3 = pVar.a.get(i2).level;
                if (i3 < 0) {
                    i3 = -i3;
                }
                stringBuffer.append(String.format(Locale.CHINA, ";%d;", Integer.valueOf(i3)));
            }
        }
        if (z) {
            return null;
        }
        return stringBuffer.toString();
    }

    public String a(int i, boolean z, p pVar, int i2) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.a(i, z, pVar, i2);
        }
        return null;
    }

    public String a(WifiInfo wifiInfo, String str) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.a(wifiInfo, str);
        }
        return null;
    }

    public String a(com.baidu.location.f.a aVar) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.a(aVar);
        }
        return null;
    }

    public String a(p pVar, int i, String str, boolean z, int i2) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.a(pVar, i, str, z, i2);
        }
        return null;
    }

    private String a(List<CellInfo> list, TelephonyManager telephonyManager, int i, int[] iArr, boolean z, int i2) {
        ArrayList arrayList = new ArrayList();
        if (i != 1 && com.baidu.location.b.e.a().cb != 1) {
            return null;
        }
        boolean z2 = com.baidu.location.b.e.a().cb != 1 && z;
        Iterator<CellInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next(), telephonyManager));
        }
        return a(a(arrayList, i2), iArr, z2);
    }

    private String a(List<m> list, int[] iArr, boolean z) {
        if (list == null || list.size() == 0) {
            return null;
        }
        CellValueList cellValueList = new CellValueList();
        for (m mVar : list) {
            CellValue cellValue = new CellValue();
            CellCommonValue cellCommonValue = new CellCommonValue();
            cellCommonValue.setCellType(mVar.a);
            String str = mVar.b;
            if (str != null) {
                cellCommonValue.setMcc(ByteStringMicro.copyFromUtf8(str));
            }
            String str2 = mVar.c;
            if (str2 != null) {
                cellCommonValue.setMnc(ByteStringMicro.copyFromUtf8(str2));
            }
            cellCommonValue.setRegistered(mVar.d);
            cellCommonValue.setTimestamp(mVar.e);
            int i = mVar.f;
            if (i != Integer.MAX_VALUE) {
                cellCommonValue.setCellconnectionstatus(i);
            }
            if (!z) {
                cellValue.setCellCommonValue(cellCommonValue);
            }
            if (mVar instanceof n) {
                LteCellValue lteCellValue = new LteCellValue();
                n nVar = (n) mVar;
                int i2 = nVar.h;
                if (i2 != Integer.MAX_VALUE && (!z || iArr[0] == 1)) {
                    lteCellValue.setCi(i2);
                }
                int i3 = nVar.i;
                if (i3 != Integer.MAX_VALUE && (!z || iArr[1] == 1)) {
                    lteCellValue.setPci(i3);
                }
                int i4 = nVar.j;
                if (i4 != Integer.MAX_VALUE && (!z || iArr[2] == 1)) {
                    lteCellValue.setTac(i4);
                }
                int i5 = nVar.k;
                if (i5 != Integer.MAX_VALUE && (!z || iArr[3] == 1)) {
                    lteCellValue.setEarfcn(i5);
                }
                int i6 = nVar.l;
                if (i6 != Integer.MAX_VALUE && (!z || iArr[4] == 1)) {
                    lteCellValue.setBandwidth(i6);
                }
                int i7 = nVar.m;
                if (i7 != Integer.MAX_VALUE && (!z || iArr[5] == 1)) {
                    lteCellValue.setRssi(i7);
                }
                int i8 = nVar.n;
                if (i8 != Integer.MAX_VALUE && (!z || iArr[6] == 1)) {
                    lteCellValue.setRsrp(i8);
                }
                int i9 = nVar.o;
                if (i9 != Integer.MAX_VALUE && (!z || iArr[7] == 1)) {
                    lteCellValue.setRsrq(i9);
                }
                int i10 = nVar.p;
                if (i10 != Integer.MAX_VALUE && (!z || iArr[8] == 1)) {
                    lteCellValue.setRssnr(i10);
                }
                int i11 = nVar.q;
                if (i11 != Integer.MAX_VALUE && (!z || iArr[9] == 1)) {
                    lteCellValue.setCqi(i11);
                }
                int i12 = nVar.r;
                if (i12 != Integer.MAX_VALUE && (!z || iArr[10] == 1)) {
                    lteCellValue.setTimingadvance(i12);
                }
                cellValue.setLteCellValue(lteCellValue);
            } else if (mVar instanceof o) {
                NrCellValue nrCellValue = new NrCellValue();
                o oVar = (o) mVar;
                long j = oVar.h;
                if (j != Long.MAX_VALUE && (!z || iArr[0] == 1)) {
                    nrCellValue.setCi(j);
                }
                int i13 = oVar.i;
                if (i13 != Integer.MAX_VALUE && (!z || iArr[1] == 1)) {
                    nrCellValue.setPci(i13);
                }
                int i14 = oVar.j;
                if (i14 != Integer.MAX_VALUE && (!z || iArr[2] == 1)) {
                    nrCellValue.setTac(i14);
                }
                int i15 = oVar.k;
                if (i15 != Integer.MAX_VALUE && (!z || iArr[11] == 1)) {
                    nrCellValue.setNrarfcn(i15);
                }
                int i16 = oVar.l;
                if (i16 != Integer.MAX_VALUE && (!z || iArr[12] == 1)) {
                    nrCellValue.setSsrsrp(i16);
                }
                int i17 = oVar.m;
                if (i17 != Integer.MAX_VALUE && (!z || iArr[13] == 1)) {
                    nrCellValue.setSsrsrq(i17);
                }
                int i18 = oVar.n;
                if (i18 != Integer.MAX_VALUE && (!z || iArr[14] == 1)) {
                    nrCellValue.setSssinr(i18);
                }
                int i19 = oVar.o;
                if (i19 != Integer.MAX_VALUE && (!z || iArr[15] == 1)) {
                    nrCellValue.setCsirsrp(i19);
                }
                int i20 = oVar.p;
                if (i20 != Integer.MAX_VALUE && (!z || iArr[16] == 1)) {
                    nrCellValue.setCsirsrq(i20);
                }
                int i21 = oVar.q;
                if (i21 != Integer.MAX_VALUE && (!z || iArr[17] == 1)) {
                    nrCellValue.setCsisinr(i21);
                }
                cellValue.setNrCellValue(nrCellValue);
            }
            cellValueList.addCellValue(cellValue);
        }
        return Base64.encodeToString(cellValueList.toByteArray(), 0);
    }

    private static List<m> a(List<m> list, int i) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list;
        }
        Collections.sort(list.subList(1, list.size()), new d());
        list.size();
        return list.subList(0, Math.min(list.size(), i));
    }

    public synchronized void a(Context context) {
        try {
            if (this.e == null) {
                return;
            }
            try {
                this.g = (TelephonyManager) context.getSystemService("phone");
                this.i = (WifiManager) context.getSystemService("wifi");
                this.h = (ConnectivityManager) context.getSystemService("connectivity");
                if (Looper.myLooper() != null) {
                    this.j = new Handler();
                }
                this.e.a(k.a.GET_ALL_DATA);
                a(true);
                this.e.b(true);
                this.e.d(30);
                this.e.a(false);
                this.e.a(context, new ArrayList());
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(TelephonyManager telephonyManager, int i, int[] iArr, boolean z, int i2) {
        if (telephonyManager != null) {
            try {
                this.k = a(this.e.d(), telephonyManager, i, iArr, z, i2);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(boolean z) {
        int i;
        k kVar;
        k kVar2 = this.e;
        if (kVar2 == null || this.r == z) {
            return;
        }
        if (z) {
            kVar2.a(100);
            kVar = this.e;
            i = 2000;
        } else {
            i = 0;
            kVar2.a(0);
            kVar = this.e;
        }
        kVar.c(i);
        this.r = z;
    }

    public boolean a(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 2000) {
            return false;
        }
        this.o = System.currentTimeMillis();
        if (s.f != 4) {
            a(0);
        }
        k kVar = this.e;
        return kVar != null && kVar.c() - j > 0;
    }

    private boolean a(com.baidu.location.f.a aVar, int i, int i2) {
        return false;
    }

    public boolean a(com.baidu.location.f.a aVar, com.baidu.location.f.a aVar2) {
        k kVar = this.e;
        if (kVar != null) {
            return kVar.a(aVar, aVar2);
        }
        return false;
    }

    private boolean a(p pVar, long j) {
        long jElapsedRealtimeNanos;
        List<ScanResult> list;
        long j2;
        try {
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        } catch (Error | Exception unused) {
            jElapsedRealtimeNanos = 0;
        }
        boolean z = jElapsedRealtimeNanos > 0;
        if (!z || (list = pVar.a) == null || list.size() == 0) {
            return false;
        }
        int size = pVar.a.size();
        if (size > 16) {
            size = 16;
        }
        long j3 = 0;
        long j4 = 0;
        for (int i = 0; i < size; i++) {
            if (pVar.a.get(i) != null && pVar.a.get(i).level != 0 && z) {
                try {
                    j2 = (jElapsedRealtimeNanos - pVar.a.get(i).timestamp) / 1000000;
                } catch (Error | Exception unused2) {
                    j2 = 0;
                }
                j3 += j2;
                if (j2 > j4) {
                    j4 = j2;
                }
            }
        }
        return j4 * 1000 > j || (j3 / ((long) size)) * 1000 > j;
    }

    public boolean a(p pVar, p pVar2, float f) {
        boolean zA = pVar2.a(pVar, f);
        long jCurrentTimeMillis = System.currentTimeMillis() - com.baidu.location.b.c.c;
        if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 30000 || !zA || d(pVar2) - d(pVar) <= 30) {
            return zA;
        }
        return false;
    }
}
