package com.baidu.location.f.a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.util.Log;
import com.baidu.location.f.g;
import com.baidu.location.f.k;
import com.realsil.sdk.core.bluetooth.compat.BluetoothClassCompat;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.baidu.location.f.b.a {
    public static int b;
    private static Class<?> w;
    private C0023a t;
    private b u;
    private c v;
    private Context x;
    private int e = 30;
    private int f = -1;
    private AtomicInteger g = new AtomicInteger(0);
    private float h = 0.2f;
    private boolean i = true;
    private boolean j = false;
    private TelephonyManager k = null;
    private TelephonyManager l = null;
    private TelephonyManager m = null;
    private SubscriptionManager n = null;
    private com.baidu.location.f.a o = new com.baidu.location.f.a();
    private com.baidu.location.f.a p = null;
    private List<com.baidu.location.f.a> q = null;
    private Executor r = null;
    private d s = null;
    private boolean y = false;
    public int a = 0;
    private boolean z = false;
    private long A = 0;
    private long B = 0;
    private boolean C = false;
    private boolean D = true;
    private boolean E = false;
    private Handler F = null;
    private int G = -1;
    private int H = -1;
    private final Object I = new Object();
    private long J = 0;
    private List<com.baidu.location.f.a> K = null;
    private List<CellInfo> L = null;
    private AtomicInteger M = new AtomicInteger(1000);

    /* JADX INFO: renamed from: com.baidu.location.f.a.a$a, reason: collision with other inner class name */
    public class C0023a extends TelephonyManager$CellInfoCallback {
        private C0023a() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (!com.baidu.location.f.b.a.d || k.i().a(list)) {
                a.this.j();
            }
        }

        public void onError(int i, Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("cell onError = " + i);
            }
        }

        public /* synthetic */ C0023a(a aVar, com.baidu.location.f.a.b bVar) {
            this();
        }
    }

    public class b extends TelephonyManager$CellInfoCallback {
        private b() {
        }

        public void onCellInfo(List<CellInfo> list) {
            boolean z = com.baidu.location.f.b.a.c;
            if (z && com.baidu.location.f.b.a.d) {
                k.i().a("onCellInfo");
            }
            if (list == null) {
                return;
            }
            boolean z2 = com.baidu.location.f.b.a.d;
            if (!z2 || k.i().a(list)) {
                if (z && z2) {
                    k.i().a("request sim1 cellInfo");
                }
                if (a.this.C) {
                    a.this.D = !r4.D;
                }
                if (!a.this.C || a.this.D) {
                    a.this.j();
                }
            }
        }

        public /* synthetic */ b(a aVar, com.baidu.location.f.a.b bVar) {
            this();
        }
    }

    public class c extends TelephonyManager$CellInfoCallback {
        private c() {
        }

        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            boolean z = com.baidu.location.f.b.a.d;
            if (!z || k.i().a(list)) {
                if (com.baidu.location.f.b.a.c && z) {
                    k.i().a("request sim2 cellInfo");
                }
                if (a.this.C) {
                    a.this.D = !r3.D;
                }
                if (!a.this.C || a.this.D) {
                    a.this.j();
                }
            }
        }

        public /* synthetic */ c(a aVar, com.baidu.location.f.a.b bVar) {
            this();
        }
    }

    public class d extends PhoneStateListener {
        public d() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellInfoChanged(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            a.this.F.post(new com.baidu.location.f.a.c(this));
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            com.baidu.location.f.a aVar;
            int cdmaDbm;
            if (a.this.o != null) {
                if (a.this.o.i != 'g') {
                    if (a.this.o.i == 'c') {
                        aVar = a.this.o;
                        cdmaDbm = signalStrength.getCdmaDbm();
                    }
                    if (com.baidu.location.f.b.a.c || !com.baidu.location.f.b.a.d) {
                    }
                    k.i().a("cell strength===== cell singal strength changed : " + a.this.o.h);
                    return;
                }
                aVar = a.this.o;
                cdmaDbm = signalStrength.getGsmSignalStrength();
                aVar.h = cdmaDbm;
                if (com.baidu.location.f.b.a.c) {
                }
            }
        }
    }

    public static class e {
        private static a a = new a();
    }

    private static int a(CellIdentityNr cellIdentityNr) {
        try {
            int iA = com.baidu.location.f.b.b.a(cellIdentityNr, "getHwTac");
            if (!com.baidu.location.f.b.a.c || !com.baidu.location.f.b.a.d) {
                return iA;
            }
            k.i().a(" get hw tac = " + iA);
            return iA;
        } catch (Throwable th) {
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a(" get hw tac exception !" + th);
            }
            return -1;
        }
    }

    private static int b(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    String strGroup = matcher.group(1);
                    if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                        k.i().a(" pasrse mnrtac = " + strGroup);
                    }
                    try {
                        i = Integer.parseInt(strGroup);
                    } catch (Throwable th) {
                        if (com.baidu.location.f.b.a.c) {
                            th.printStackTrace();
                        }
                    }
                }
            }
            return i;
        }
    }

    private static int e(int i) {
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i;
    }

    private void h() {
        g gVarI;
        String str;
        String strA = com.baidu.location.f.b.b.a(this.x);
        if (strA == null) {
            return;
        }
        File file = new File(strA + File.separator + "lcvif2.dat");
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                long j = randomAccessFile.readLong();
                if (System.currentTimeMillis() - j > 60000) {
                    if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                        k.i().a("cellbuffer System.currentTimeMillis() - time > 1 *60 *1000" + j);
                    }
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
                randomAccessFile.readInt();
                for (int i = 0; i < 3; i++) {
                    long j2 = randomAccessFile.readLong();
                    int i2 = randomAccessFile.readInt();
                    int i3 = randomAccessFile.readInt();
                    int i4 = randomAccessFile.readInt();
                    long j3 = randomAccessFile.readLong();
                    int i5 = randomAccessFile.readInt();
                    boolean z = com.baidu.location.f.b.a.c;
                    if (z && com.baidu.location.f.b.a.d) {
                        k.i().a("cellbuffer cell info = " + j2 + " " + i2 + " " + i3 + " " + i4 + " " + j3 + " " + i5);
                    }
                    char c2 = i5 == 1 ? 'g' : (char) 0;
                    if (i5 == 2) {
                        c2 = 'c';
                    }
                    char c3 = c2;
                    if (j2 != 0) {
                        com.baidu.location.f.a aVar = new com.baidu.location.f.a(i4, j3, i2, i3, 0, c3, -1);
                        aVar.g = j2;
                        if (aVar.b()) {
                            this.E = true;
                            this.q.add(aVar);
                        }
                        if (z && com.baidu.location.f.b.a.d) {
                            gVarI = k.i();
                            str = "loc cell " + b(aVar);
                            gVarI.a(str);
                        }
                    } else if (z && com.baidu.location.f.b.a.d) {
                        gVarI = k.i();
                        str = "loc cell time1 == 0";
                        gVarI.a(str);
                    }
                }
                randomAccessFile.close();
            } catch (Exception e2) {
                if (com.baidu.location.f.b.a.c) {
                    e2.printStackTrace();
                }
                file.delete();
            }
        }
    }

    private void i() {
        List<com.baidu.location.f.a> list = this.q;
        if (list == null && this.p == null) {
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("cellbuffer mTrackList == null");
                return;
            }
            return;
        }
        if (list == null && this.p != null) {
            LinkedList linkedList = new LinkedList();
            this.q = linkedList;
            linkedList.add(this.p);
        }
        String strA = com.baidu.location.f.b.b.a(this.x);
        if (strA == null || this.q == null) {
            return;
        }
        File file = new File(strA + File.separator + "lcvif2.dat");
        int size = this.q.size();
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeLong(this.q.get(size - 1).g);
            randomAccessFile.writeInt(size);
            for (int i = 0; i < 3 - size; i++) {
                randomAccessFile.writeLong(0L);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeLong(-1L);
                randomAccessFile.writeInt(2);
            }
            for (int i2 = 0; i2 < size; i2++) {
                randomAccessFile.writeLong(this.q.get(i2).g);
                randomAccessFile.writeInt(this.q.get(i2).c);
                randomAccessFile.writeInt(this.q.get(i2).d);
                randomAccessFile.writeInt(this.q.get(i2).a);
                randomAccessFile.writeLong(this.q.get(i2).b);
                if (this.q.get(i2).i == 'g') {
                    randomAccessFile.writeInt(1);
                } else if (this.q.get(i2).i == 'c') {
                    randomAccessFile.writeInt(2);
                } else {
                    randomAccessFile.writeInt(3);
                }
            }
            randomAccessFile.close();
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.c) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.F.post(new com.baidu.location.f.a.b(this));
    }

    public HashSet<String> c(com.baidu.location.f.a aVar) {
        StringBuilder sb;
        HashSet<String> hashSet = new HashSet<>();
        try {
            List<com.baidu.location.f.a> listA = a(this.k, this.o);
            if (listA != null && !listA.isEmpty()) {
                for (com.baidu.location.f.a aVar2 : listA) {
                    if (!aVar2.k) {
                        int i = aVar2.a;
                        String string = "";
                        if (i != -1 && aVar2.b != -1) {
                            if (aVar.a != i) {
                                sb = new StringBuilder();
                                sb.append(aVar2.a);
                                sb.append("|");
                                sb.append(aVar2.b);
                            } else {
                                sb = new StringBuilder();
                                sb.append(aVar2.b);
                                sb.append("");
                            }
                            string = sb.toString();
                        }
                        hashSet.add(string);
                    }
                }
            } else if (com.baidu.location.f.b.a.c) {
                Log.d("getAllCellInfo", "=null");
            }
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
        } catch (NoSuchMethodError e3) {
            e = e3;
            e.printStackTrace();
        }
        return hashSet;
    }

    public com.baidu.location.f.a d(int i) {
        com.baidu.location.f.a aVar;
        if (this.k != null) {
            try {
                g();
                boolean z = com.baidu.location.f.b.a.c;
                if (z && com.baidu.location.f.b.a.d) {
                    k.i().a(" lastDiffTime = " + this.B + ", diffTime = " + i);
                }
                if (Build.VERSION.SDK_INT >= 29 && this.z) {
                    if (i < Integer.MAX_VALUE) {
                        long j = i;
                        if (j == this.B) {
                            if (System.currentTimeMillis() - this.A > j) {
                                if (z && com.baidu.location.f.b.a.d) {
                                    k.i().a(" over diff time");
                                }
                            }
                        } else if (z && com.baidu.location.f.b.a.d) {
                            k.i().a("diff time is changed");
                        }
                        e();
                    }
                    this.B = i;
                }
            } catch (Exception e2) {
                if (com.baidu.location.f.b.a.c) {
                    e2.printStackTrace();
                }
            }
        }
        com.baidu.location.f.a aVar2 = this.o;
        if (aVar2 != null && aVar2.e()) {
            this.p = null;
            this.p = new com.baidu.location.f.a(this.o);
        }
        com.baidu.location.f.a aVar3 = this.o;
        if (aVar3 != null && aVar3.d() && (aVar = this.p) != null) {
            com.baidu.location.f.a aVar4 = this.o;
            if (aVar4.i == 'g') {
                aVar4.d = aVar.d;
                aVar4.c = aVar.c;
            }
        }
        return this.o;
    }

    private int a(String str) {
        if (str == null || !str.contains("cl_s2")) {
            return -1;
        }
        try {
            Matcher matcher = Pattern.compile("cl_s2=[0-9]{1,}").matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String strGroup = matcher.group();
            return Integer.parseInt(strGroup.substring(strGroup.indexOf("cl_s2=") + 6, strGroup.length()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String d(com.baidu.location.f.a r13) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.d(com.baidu.location.f.a):java.lang.String");
    }

    private String f(com.baidu.location.f.a aVar) {
        return String.format(Locale.CHINA, "%d|%d|%d|%d", Integer.valueOf(aVar.c), Integer.valueOf(aVar.d), Integer.valueOf(aVar.a), Long.valueOf(aVar.b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g() {
        CellLocation cellLocation;
        try {
            com.baidu.location.f.a aVarA = a(this.o, this.k);
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d && aVarA != null) {
                k.i().a("new cell api = " + f(aVarA));
            }
            if (aVarA != null) {
                g(aVarA);
            }
            int i = this.f;
            if (i < 0 || Build.VERSION.SDK_INT <= i) {
                if (aVarA == null || !aVarA.b()) {
                    try {
                        cellLocation = this.k.getCellLocation();
                    } catch (Throwable unused) {
                        cellLocation = null;
                    }
                    com.baidu.location.f.a aVarA2 = cellLocation != null ? a(cellLocation) : null;
                    if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d && aVarA2 != null) {
                        k.i().a(" old cell api = " + f(aVarA2));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public com.baidu.location.f.a b(com.baidu.location.f.a aVar, TelephonyManager telephonyManager) {
        CellLocation cellLocation;
        com.baidu.location.f.a aVarA = a(aVar, telephonyManager);
        if (Build.VERSION.SDK_INT <= 28 && (aVarA == null || !aVarA.b())) {
            try {
                cellLocation = telephonyManager.getCellLocation();
            } catch (Throwable unused) {
                cellLocation = null;
            }
            if (cellLocation != null) {
                aVarA = a(cellLocation);
            }
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d && aVarA != null) {
                k.i().a("main process: old cell api = " + f(aVarA));
            }
        }
        return aVarA;
    }

    public void c(int i) {
        this.M.set(i);
    }

    public static a a() {
        return e.a;
    }

    private String e(com.baidu.location.f.a aVar) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw2=");
        stringBuffer.append(aVar.i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl2=%d|%d|%d|%d&cl_s2=%d&clp2=%d&cl_t2=%d", Integer.valueOf(aVar.c), Integer.valueOf(aVar.d), Integer.valueOf(aVar.a), Long.valueOf(aVar.b), Integer.valueOf(aVar.h), Integer.valueOf(aVar.l), Long.valueOf(aVar.g)));
        if (aVar.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs2=");
            stringBuffer.append(aVar.j);
        }
        if (aVar.p != null) {
            stringBuffer.append("&clnrs2=");
            stringBuffer.append(aVar.p);
        }
        return stringBuffer.toString();
    }

    private void f() {
        if (this.t == null) {
            this.t = new C0023a(this, null);
        }
        Executor executor = this.r;
        if (executor != null) {
            this.k.requestCellInfoUpdate(executor, this.t);
        }
    }

    private void g(com.baidu.location.f.a aVar) {
        com.baidu.location.f.a aVar2;
        com.baidu.location.f.a aVar3 = this.o;
        if (aVar.b() && ((aVar2 = this.o) == null || !aVar2.a(aVar) || a(this.o, aVar))) {
            this.o = aVar;
        }
        if (aVar.b()) {
            if (aVar3 == null || !aVar3.a(aVar)) {
                if (!aVar.b()) {
                    List<com.baidu.location.f.a> list = this.q;
                    if (list != null) {
                        list.clear();
                        return;
                    }
                    return;
                }
                int size = this.q.size();
                com.baidu.location.f.a aVar4 = size == 0 ? null : this.q.get(size - 1);
                if (aVar4 != null) {
                    long j = aVar4.b;
                    com.baidu.location.f.a aVar5 = this.o;
                    if (j == aVar5.b && aVar4.a == aVar5.a) {
                        return;
                    }
                }
                this.q.add(this.o);
                if (this.q.size() > 3) {
                    this.q.remove(0);
                }
                if (this.j) {
                    i();
                }
                this.E = false;
            }
        }
    }

    public String b(com.baidu.location.f.a aVar) {
        int i;
        if (aVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw=");
        stringBuffer.append(aVar.i);
        Locale locale = Locale.CHINA;
        stringBuffer.append(String.format(locale, "&cl=%d|%d|%d|%d&cl_s=%d", Integer.valueOf(aVar.c), Integer.valueOf(aVar.d), Integer.valueOf(aVar.a), Long.valueOf(aVar.b), Integer.valueOf(aVar.h)));
        if (aVar.e < Integer.MAX_VALUE && (i = aVar.f) < Integer.MAX_VALUE) {
            stringBuffer.append(String.format(locale, "&cdmall=%.6f|%.6f", Double.valueOf(((double) i) / 14400.0d), Double.valueOf(((double) aVar.e) / 14400.0d)));
        }
        stringBuffer.append("&cl_t=");
        stringBuffer.append(aVar.g);
        stringBuffer.append("&cl_api=");
        stringBuffer.append(aVar.m);
        stringBuffer.append("&clp=");
        stringBuffer.append(aVar.l);
        if (aVar.p != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(aVar.p);
        }
        if (Build.VERSION.SDK_INT >= 28 && aVar.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(aVar.j);
        }
        try {
            List<com.baidu.location.f.a> list = this.q;
            if (list != null && list.size() > 0) {
                int size = this.q.size();
                stringBuffer.append("&clt=");
                for (int i2 = 0; i2 < size; i2++) {
                    com.baidu.location.f.a aVar2 = this.q.get(i2);
                    if (aVar2 != null) {
                        int i3 = aVar2.c;
                        if (i3 != aVar.c) {
                            stringBuffer.append(i3);
                        }
                        stringBuffer.append("|");
                        int i4 = aVar2.d;
                        if (i4 != aVar.d) {
                            stringBuffer.append(i4);
                        }
                        stringBuffer.append("|");
                        int i5 = aVar2.a;
                        if (i5 != aVar.a) {
                            stringBuffer.append(i5);
                        }
                        stringBuffer.append("|");
                        long j = aVar2.b;
                        if (j != aVar.b) {
                            stringBuffer.append(j);
                        }
                        stringBuffer.append("|");
                        stringBuffer.append((System.currentTimeMillis() - aVar2.g) / 1000);
                        stringBuffer.append(";");
                    }
                }
            }
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.c) {
                e2.printStackTrace();
            }
        }
        if (this.a > 100) {
            this.a = 0;
        }
        int i6 = this.a + (b << 8);
        boolean z = com.baidu.location.f.b.a.c;
        if (z && com.baidu.location.f.b.a.d) {
            k.i().a("sim state:" + this.a + "," + i6);
        }
        stringBuffer.append("&cs=" + i6);
        String str = aVar.n;
        if (str != null) {
            stringBuffer.append(str);
        }
        if (z && com.baidu.location.f.b.a.d) {
            k.i().a("cell sb.toString() = " + stringBuffer.toString());
        }
        return stringBuffer.toString();
    }

    public boolean c() {
        return this.E;
    }

    public synchronized List<CellInfo> d() {
        return this.L;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.baidu.location.f.a a(android.telephony.CellInfo r17, com.baidu.location.f.a r18, android.telephony.TelephonyManager r19) {
        /*
            Method dump skipped, instruction units count: 1575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.a(android.telephony.CellInfo, com.baidu.location.f.a, android.telephony.TelephonyManager):com.baidu.location.f.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4 A[Catch: Exception -> 0x0021, TryCatch #2 {Exception -> 0x0021, blocks: (B:6:0x0010, B:8:0x0014, B:11:0x0024, B:13:0x0034, B:15:0x0037, B:18:0x003d, B:20:0x0040, B:21:0x0042, B:23:0x0048, B:25:0x004e, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:32:0x008f, B:34:0x0096, B:36:0x009a, B:37:0x00a0, B:41:0x00b0, B:43:0x00b4, B:44:0x00bb, B:46:0x00bf, B:48:0x00c3, B:50:0x00cc, B:52:0x00d2, B:54:0x00d6, B:55:0x00dc, B:59:0x00ec, B:61:0x00f0, B:62:0x00f7, B:64:0x00fb, B:66:0x00ff, B:68:0x0108, B:56:0x00df, B:58:0x00e3, B:67:0x0106, B:38:0x00a3, B:40:0x00a7, B:49:0x00ca, B:26:0x0051), top: B:100:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0 A[Catch: Exception -> 0x0021, TryCatch #2 {Exception -> 0x0021, blocks: (B:6:0x0010, B:8:0x0014, B:11:0x0024, B:13:0x0034, B:15:0x0037, B:18:0x003d, B:20:0x0040, B:21:0x0042, B:23:0x0048, B:25:0x004e, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:32:0x008f, B:34:0x0096, B:36:0x009a, B:37:0x00a0, B:41:0x00b0, B:43:0x00b4, B:44:0x00bb, B:46:0x00bf, B:48:0x00c3, B:50:0x00cc, B:52:0x00d2, B:54:0x00d6, B:55:0x00dc, B:59:0x00ec, B:61:0x00f0, B:62:0x00f7, B:64:0x00fb, B:66:0x00ff, B:68:0x0108, B:56:0x00df, B:58:0x00e3, B:67:0x0106, B:38:0x00a3, B:40:0x00a7, B:49:0x00ca, B:26:0x0051), top: B:100:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e() {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.e():void");
    }

    public void b() {
        TelephonyManager telephonyManager;
        if (this.y) {
            try {
                d dVar = this.s;
                if (dVar != null && (telephonyManager = this.k) != null) {
                    telephonyManager.listen(dVar, 0);
                }
                this.s = null;
                this.k = null;
                this.l = null;
                this.m = null;
                List<com.baidu.location.f.a> list = this.q;
                if (list != null) {
                    list.clear();
                    this.q = null;
                }
                if (this.j) {
                    i();
                }
            } catch (Exception e2) {
                if (com.baidu.location.f.b.a.c) {
                    e2.printStackTrace();
                }
            }
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("cell manager stop ...");
            }
            this.y = false;
        }
    }

    private com.baidu.location.f.a a(CellLocation cellLocation) {
        return a(cellLocation, false);
    }

    public void b(int i) {
        this.e = i;
    }

    private com.baidu.location.f.a a(CellLocation cellLocation, boolean z) {
        int iIntValue;
        if (cellLocation == null || this.k == null) {
            return null;
        }
        if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
            k.i().a("set cell info..");
        }
        com.baidu.location.f.a aVar = new com.baidu.location.f.a();
        aVar.m = 1;
        if (z) {
            aVar.q = true;
        }
        aVar.g = System.currentTimeMillis();
        try {
            String networkOperator = this.k.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() > 0) {
                if (networkOperator.length() >= 3) {
                    iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    aVar.c = iIntValue < 0 ? this.o.c : iIntValue;
                } else {
                    iIntValue = -1;
                }
                String strSubstring = networkOperator.substring(3);
                if (strSubstring != null) {
                    char[] charArray = strSubstring.toCharArray();
                    int i = 0;
                    while (i < charArray.length && Character.isDigit(charArray[i])) {
                        i++;
                    }
                    iIntValue = Integer.valueOf(strSubstring.substring(0, i)).intValue();
                }
                if (iIntValue < 0) {
                    iIntValue = this.o.d;
                }
                aVar.d = iIntValue;
            }
            this.a = this.k.getSimState();
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("sim state:" + this.a);
            }
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.c) {
                e2.printStackTrace();
            }
            b = 1;
        }
        if (cellLocation instanceof GsmCellLocation) {
            aVar.a = ((GsmCellLocation) cellLocation).getLac();
            aVar.b = r10.getCid();
            aVar.i = 'g';
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("bslocation mNetworkType = 'g'");
            }
        } else if (cellLocation instanceof CdmaCellLocation) {
            aVar.i = 'c';
            boolean z2 = com.baidu.location.f.b.a.c;
            if (z2 && com.baidu.location.f.b.a.d) {
                k.i().a("bslocation mNetworkType = 'c'");
            }
            if (w == null) {
                try {
                    w = Class.forName("android.telephony.cdma.CdmaCellLocation");
                } catch (Exception unused) {
                    w = null;
                    return aVar;
                }
            }
            Class<?> cls = w;
            if (cls != null && cls.isInstance(cellLocation)) {
                try {
                    int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                    if (systemId < 0) {
                        systemId = this.o.d;
                    }
                    aVar.d = systemId;
                    aVar.b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                    aVar.a = ((CdmaCellLocation) cellLocation).getNetworkId();
                    int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                    if (z2 && com.baidu.location.f.b.a.d) {
                        k.i().a("bslocation lat " + (((double) baseStationLatitude) / 14400.0d));
                    }
                    if (baseStationLatitude < Integer.MAX_VALUE) {
                        aVar.e = baseStationLatitude;
                    }
                    int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                    if (z2 && com.baidu.location.f.b.a.d) {
                        k.i().a("bslocation lon" + (((double) baseStationLongitude) / 14400.0d));
                    }
                    if (baseStationLongitude < Integer.MAX_VALUE) {
                        aVar.f = baseStationLongitude;
                    }
                } catch (Exception e3) {
                    if (com.baidu.location.f.b.a.c) {
                        e3.printStackTrace();
                    }
                    b = 3;
                    return aVar;
                }
            }
        }
        g(aVar);
        return aVar;
    }

    public void b(boolean z) {
        this.j = z;
    }

    public com.baidu.location.f.a a(com.baidu.location.f.a aVar, TelephonyManager telephonyManager) {
        try {
            List<com.baidu.location.f.a> listA = a(telephonyManager, aVar);
            if (listA == null || listA.isEmpty()) {
                if (!com.baidu.location.f.b.a.c || !com.baidu.location.f.b.a.d) {
                    return null;
                }
                k.i().a("getAllCellInfo=null");
                return null;
            }
            com.baidu.location.f.a aVar2 = null;
            for (com.baidu.location.f.a aVar3 : listA) {
                if (aVar3.k) {
                    boolean z = aVar2 != null;
                    if (aVar3.b()) {
                        if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                            k.i().a(" cell res.isValid() = " + f(aVar3));
                        }
                        if (z && aVar2 != null) {
                            aVar2.n = e(aVar3);
                            aVar2.o = f(aVar3);
                        }
                    } else {
                        if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                            k.i().a("res.isValid()");
                        }
                        aVar3 = null;
                    }
                    if (aVar2 == null) {
                        aVar2 = aVar3;
                    }
                }
            }
            return aVar2;
        } catch (Throwable th) {
            if (com.baidu.location.f.b.a.c) {
                th.printStackTrace();
                return null;
            }
            return null;
        }
    }

    public String a(com.baidu.location.f.a aVar) {
        try {
            String strD = d(aVar);
            if (strD == null || "".equals(strD)) {
                return strD;
            }
            "&nc=".equals(strD);
            return strD;
        } catch (Throwable th) {
            th.printStackTrace();
            if ("&nc=".equals("")) {
                return null;
            }
            return "";
        }
    }

    private synchronized List<com.baidu.location.f.a> a(TelephonyManager telephonyManager, com.baidu.location.f.a aVar) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.J > this.M.get()) {
                ArrayList arrayList = new ArrayList();
                try {
                    this.a = telephonyManager.getSimState();
                    List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                    if (allCellInfo != null && !allCellInfo.isEmpty()) {
                        Iterator<CellInfo> it = allCellInfo.iterator();
                        while (it.hasNext()) {
                            com.baidu.location.f.a aVarA = a(it.next(), aVar, telephonyManager);
                            if (aVarA != null) {
                                arrayList.add(aVarA);
                            }
                        }
                    }
                    this.L = allCellInfo;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.J = jCurrentTimeMillis;
                this.K = arrayList;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.K;
    }

    public void a(int i) {
        this.g.set(i);
    }

    public void a(Context context) {
        d dVar;
        if (this.y) {
            return;
        }
        this.x = context;
        this.k = (TelephonyManager) context.getSystemService("phone");
        this.q = new LinkedList();
        if (Looper.myLooper() != null) {
            this.s = new d();
        }
        if (this.F == null) {
            this.F = new Handler(Looper.getMainLooper());
        }
        if (this.j) {
            h();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= this.e) {
            if (this.r == null) {
                this.r = this.x.getMainExecutor();
            }
            this.z = com.baidu.location.f.b.b.a("android.telephony.TelephonyManager$CellInfoCallback");
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("isCellinfoCallbackExist = " + this.z);
            }
        }
        TelephonyManager telephonyManager = this.k;
        if (telephonyManager == null || (dVar = this.s) == null) {
            return;
        }
        if (i < this.e || !this.z) {
            try {
                telephonyManager.listen(dVar, BluetoothClassCompat.Device.PERIPHERAL_NON_KEYBOARD_NON_POINTING);
            } catch (Exception unused) {
            }
        }
        if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
            k.i().a("cell manager start...");
        }
        this.y = true;
    }

    public void a(boolean z) {
        this.i = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.baidu.location.f.a r9, com.baidu.location.f.a r10) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L6
            if (r10 != 0) goto L6
            return r0
        L6:
            r1 = 1
            if (r9 == 0) goto Lb6
            if (r10 != 0) goto Ld
            goto Lb6
        Ld:
            int r2 = r9.h
            int r3 = r10.h
            int r2 = r2 - r3
            int r2 = java.lang.Math.abs(r2)
            float r2 = (float) r2
            int r3 = r9.h
            r4 = -1
            if (r3 == 0) goto L1d
            goto L1e
        L1d:
            r3 = r4
        L1e:
            float r3 = (float) r3
            float r2 = r2 / r3
            boolean r3 = com.baidu.location.f.b.a.c
            if (r3 == 0) goto L64
            boolean r5 = com.baidu.location.f.b.a.d
            if (r5 == 0) goto L64
            com.baidu.location.f.g r5 = com.baidu.location.f.k.i()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "cl-cache, str, old:"
            r6.append(r7)
            int r7 = r9.h
            r6.append(r7)
            java.lang.String r7 = " new:"
            r6.append(r7)
            int r7 = r10.h
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.a(r6)
            com.baidu.location.f.g r5 = com.baidu.location.f.k.i()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "cl-cache, str, diffRate:"
            r6.append(r7)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            r5.a(r6)
        L64:
            java.lang.String r9 = r9.n
            if (r9 == 0) goto L8d
            java.lang.String r5 = r10.n
            if (r5 == 0) goto L8d
            int r9 = r8.a(r9)
            java.lang.String r10 = r10.n
            int r10 = r8.a(r10)
            int r10 = r9 - r10
            int r10 = java.lang.Math.abs(r10)
            if (r9 == 0) goto L7f
            r4 = r9
        L7f:
            int r10 = r10 / r4
            int r9 = java.lang.Math.abs(r10)
            float r9 = (float) r9
            float r10 = r8.h
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L8d
            r9 = r1
            goto L8e
        L8d:
            r9 = r0
        L8e:
            if (r3 == 0) goto Lac
            boolean r10 = com.baidu.location.f.b.a.d
            if (r10 == 0) goto Lac
            com.baidu.location.f.g r10 = com.baidu.location.f.k.i()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "cl-cache, isStrengthChange2:"
            r3.append(r4)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r10.a(r3)
        Lac:
            float r10 = r8.h
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 > 0) goto Lb4
            if (r9 == 0) goto Lb5
        Lb4:
            r0 = r1
        Lb5:
            return r0
        Lb6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.a(com.baidu.location.f.a, com.baidu.location.f.a):boolean");
    }
}
