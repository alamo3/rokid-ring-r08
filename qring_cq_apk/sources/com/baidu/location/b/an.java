package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.text.TextUtils;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class an {
    private b a;
    private long b = 0;
    private long c = 0;

    public static class a {
        private static an a = new an();
    }

    public class b extends com.baidu.location.h.h {
        private boolean d = false;
        private String e = null;
        public boolean a = false;
        public long b = 0;

        public b() {
            this.el = new HashMap();
        }

        public void a(String str, long j) {
            if (this.d) {
                return;
            }
            this.d = true;
            this.e = str;
            this.b = j;
            ExecutorService executorServiceC = al.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.h.e.n);
            } else {
                e(com.baidu.location.h.e.n);
            }
        }

        @Override // com.baidu.location.h.h
        public void b() {
            String strD = com.baidu.location.h.b.a().d();
            if (strD != null) {
                strD = strD + "&gnsst=" + this.b;
            }
            String strA = w.a().a(strD);
            String strReplaceAll = !TextUtils.isEmpty(strA) ? strA.trim().replaceAll("\r|\n", "") : "null";
            String strA2 = w.a().a(this.e);
            String strReplaceAll2 = TextUtils.isEmpty(strA2) ? "null" : strA2.trim().replaceAll("\r|\n", "");
            try {
                this.el.put("info", URLEncoder.encode(strReplaceAll, "utf-8"));
                this.el.put("enl", URLEncoder.encode(strReplaceAll2, "utf-8"));
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.location.h.h
        public void a(boolean z) {
            if (z && this.ej != null) {
                try {
                    new JSONObject(this.ej);
                    this.a = true;
                } catch (Throwable unused) {
                }
            }
            Map<String, Object> map = this.el;
            if (map != null) {
                map.clear();
            }
            this.d = false;
        }

        public boolean a() {
            return this.d;
        }
    }

    public static an a() {
        return a.a;
    }

    public void b() {
        ArrayList<String> arrayListB;
        if (this.b == 0 || Math.abs(System.currentTimeMillis() - this.b) >= DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT) {
            return;
        }
        if (this.a == null) {
            this.a = new b();
        }
        b bVar = this.a;
        if (bVar == null || bVar.a() || (arrayListB = ag.a().b()) == null || arrayListB.size() <= 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayListB.iterator();
        int i = 0;
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            i++;
            if (i != arrayListB.size()) {
                stringBuffer.append(";");
            }
        }
        this.a.a(stringBuffer.toString(), this.c);
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j) {
        ag.a().a(gnssNavigationMessage, j);
        this.b = System.currentTimeMillis();
        this.c = j;
    }
}
