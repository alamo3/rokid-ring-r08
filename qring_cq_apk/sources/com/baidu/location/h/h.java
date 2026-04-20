package com.baidu.location.h;

import android.os.Looper;
import com.baidu.location.b.ae;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static int eg = com.baidu.location.h.a.f;
    protected static int et = 0;
    public String eh = null;
    public int ei = 1;
    public String ej = null;
    public byte[] ek = null;
    public Map<String, Object> el = null;
    public String em = null;
    public byte[] en = null;
    public byte[] eo = null;
    public String ep = null;
    public boolean eq = false;
    public String er = null;
    public long es = 0;

    public static class a implements HostnameVerifier {
        private HttpsURLConnection a;

        public a(HttpsURLConnection httpsURLConnection) {
            this.a = httpsURLConnection;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            String requestProperty = this.a.getRequestProperty("Host");
            if (requestProperty == null) {
                requestProperty = this.a.getURL().getHost();
            }
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(requestProperty, sSLSession);
        }
    }

    public abstract void a(boolean z);

    public abstract void b();

    public void c(boolean z) {
        try {
            new i(this, z).start();
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void e(String str) {
        if (com.baidu.location.b.e.a().ds == 1) {
            (Looper.getMainLooper().getThread() == Thread.currentThread() ? new Thread(new n(this, str)) : new Thread(new o(this, str))).start();
            return;
        }
        try {
            new p(this, str).start();
        } catch (Throwable unused) {
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        ae aeVarA;
        String str2;
        b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.er != null) {
            aeVarA = ae.a();
            str2 = this.er;
        } else {
            aeVarA = ae.a();
            str2 = null;
        }
        aeVarA.a(str2);
        ae.a().a(this.el, str, new j(this, jCurrentTimeMillis));
    }

    public void a(ExecutorService executorService) {
        try {
            executorService.execute(new k(this));
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(ExecutorService executorService, String str) {
        try {
            executorService.execute(new q(this, str));
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(ExecutorService executorService, boolean z, String str) {
        try {
            executorService.execute(new l(this, str, z));
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(boolean z, String str) {
        try {
            new m(this, str, z).start();
        } catch (Throwable unused) {
            a(false);
        }
    }
}
