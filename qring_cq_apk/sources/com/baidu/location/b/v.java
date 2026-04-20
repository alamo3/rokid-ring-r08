package com.baidu.location.b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.Jni;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v {
    public static String d;
    public a e;
    public com.baidu.location.f.p a = null;
    public com.baidu.location.f.a b = null;
    public HashSet<String> c = null;
    private boolean g = true;
    private boolean h = true;
    private boolean i = false;
    private long j = 0;
    final Handler f = new b();
    private String k = null;
    private String l = null;
    private boolean m = false;
    private long n = 0;
    private int o = 0;

    public static class a extends com.baidu.location.h.h {
        private long a;
        private int b;

        public a() {
            this.el = new HashMap();
        }

        @Override // com.baidu.location.h.h
        public void a(boolean z) {
            Map<String, Object> map = this.el;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.h.h
        public void b() {
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append("os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            stringBuffer.append("&prod=");
            stringBuffer.append(com.baidu.location.h.b.e);
            stringBuffer.append("&resid=");
            stringBuffer.append("12");
            String str = com.baidu.location.h.b.i;
            if (str == null) {
                str = "";
            }
            stringBuffer.append("&mapver=");
            stringBuffer.append(str);
            stringBuffer.append(com.baidu.location.h.s.f(com.baidu.location.f.getServiceContext()));
            stringBuffer.append("&cu=");
            stringBuffer.append(com.baidu.location.h.b.a().b());
            stringBuffer.append("&error=");
            stringBuffer.append(this.b);
            if (this.a > 0) {
                stringBuffer.append("&tm=");
                stringBuffer.append(this.a);
            }
            this.el.put("info", Jni.encodeTp4(stringBuffer.toString()));
            this.el.put("qt", "monitor");
        }
    }

    public class b extends Handler {
        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (com.baidu.location.f.isServing) {
                int i = message.what;
                if (i == 21) {
                    v.this.a(message);
                } else if (i == 62 || i == 63) {
                    v.this.a();
                }
            }
        }
    }

    public class c extends com.baidu.location.h.h {
        String a = null;
        String b = null;
        long c = 0;
        long d = 0;
        long e = 0;

        public c() {
            this.el = new HashMap();
        }

        public void a(String str, long j) {
            this.b = str;
            this.d = System.currentTimeMillis();
            this.c = j;
            ExecutorService executorServiceB = al.a().b();
            if (com.baidu.location.h.s.b()) {
                a(executorServiceB, false, null);
            } else if (executorServiceB != null) {
                a(executorServiceB, com.baidu.location.h.e.e);
            } else {
                e(com.baidu.location.h.e.e);
            }
        }

        @Override // com.baidu.location.h.h
        public void b() {
            if ((com.baidu.location.h.s.g || com.baidu.location.h.s.i) && v.this.k != null && v.this.l != null) {
                this.b += String.format(Locale.CHINA, "&ki=%s&sn=%s", v.this.k, v.this.l);
            }
            if (w.a().b()) {
                this.b += "&enc=2";
            }
            String strT = com.baidu.location.f.h.a().t();
            if (strT != null) {
                this.er = Jni.encodeTp4(strT);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.b);
            this.b = null;
            if (this.a == null) {
                this.a = ao.b();
            }
            this.el.put("bloc", strEncodeTp4);
            String str = this.a;
            if (str != null) {
                this.el.put("up", str);
            }
            this.el.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
            this.es = 0L;
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            r12 = r11.ej;
         */
        @Override // com.baidu.location.h.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(boolean r12) {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.v.c.a(boolean):void");
        }
    }

    public abstract void a();

    public abstract void a(Message message);

    public String b() {
        String strD = com.baidu.location.b.c.a().d();
        String str = com.baidu.location.f.h.a().m() ? "&cn=32" : String.format(Locale.CHINA, "&cn=%d", Integer.valueOf(com.baidu.location.f.h.a().g()));
        if (System.currentTimeMillis() - this.n > 60000) {
            this.n = System.currentTimeMillis();
            String strC = com.baidu.location.h.s.c();
            if (!TextUtils.isEmpty(strC)) {
                str = str + "&qcip6c=" + strC;
            }
        }
        if (this.g) {
            this.g = false;
        } else if (!this.i) {
            String strE = ao.e();
            if (strE != null) {
                str = str + strE;
            }
            this.i = true;
        }
        return str + strD;
    }

    public String a(String str) {
        com.baidu.location.f.p pVar;
        String strQ;
        if (this.k == null) {
            this.k = com.baidu.location.a.a.b(com.baidu.location.f.getServiceContext());
        }
        if (this.l == null) {
            this.l = com.baidu.location.a.a.c(com.baidu.location.f.getServiceContext());
        }
        com.baidu.location.f.a aVar = this.b;
        if (aVar == null || !aVar.a()) {
            this.b = com.baidu.location.f.h.a().f();
        }
        com.baidu.location.f.p pVar2 = this.a;
        if (pVar2 == null || !pVar2.b()) {
            this.a = com.baidu.location.f.h.a().u();
        }
        Location locationH = com.baidu.location.f.e.a().k() ? com.baidu.location.f.e.a().h() : null;
        com.baidu.location.f.a aVar2 = this.b;
        if ((aVar2 == null || aVar2.d() || this.b.c()) && (((pVar = this.a) == null || pVar.a() == 0) && locationH == null)) {
            return null;
        }
        String strB = b();
        if (s.a().d() == -2) {
            strB = strB + "&imo=1";
        }
        int iC = com.baidu.location.h.s.c(com.baidu.location.f.getServiceContext());
        if (iC >= 0) {
            strB = strB + "&lmd=" + iC;
            if (Build.VERSION.SDK_INT >= 28 && !this.m) {
                this.m = true;
                try {
                    if (com.baidu.location.f.getServiceContext().getPackageManager().hasSystemFeature("android.hardware.wifi.rtt")) {
                        strB = strB + "&rtt=1";
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        com.baidu.location.f.p pVar3 = this.a;
        if ((pVar3 == null || pVar3.a() == 0) && (strQ = com.baidu.location.f.h.a().q()) != null) {
            strB = strQ + strB;
        }
        if (com.baidu.location.f.h.a().n()) {
            strB = strB + "&wf_freq=1";
        }
        String str2 = strB;
        if (!this.h) {
            return com.baidu.location.h.s.a(this.b, this.a, locationH, str2, 0);
        }
        this.h = false;
        return com.baidu.location.h.s.a(this.b, this.a, locationH, str2, 0, true);
    }
}
