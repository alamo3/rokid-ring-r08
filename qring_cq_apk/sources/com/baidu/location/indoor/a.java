package com.baidu.location.indoor;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Base64;
import com.baidu.location.b.al;
import com.bumptech.glide.load.Key;
import io.reactivex.annotations.SchedulerSupport;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.baidu.location.h.h {
    private static HashMap<String, Long> a = new HashMap<>();
    private static Object k = new Object();
    private static a l = null;
    private Context c;
    private String e;
    private InterfaceC0029a g;
    private Handler i;
    private Runnable j;
    private final SimpleDateFormat b = new SimpleDateFormat("yyyyMM");
    private String h = null;
    private HashSet<String> f = new HashSet<>();
    private boolean d = false;

    /* JADX INFO: renamed from: com.baidu.location.indoor.a$a, reason: collision with other inner class name */
    public interface InterfaceC0029a {
        void a(boolean z);
    }

    public a(Context context) {
        this.c = context;
        this.el = new HashMap();
        this.i = new Handler();
        this.j = new b(this);
    }

    private Date d() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        return calendar.getTime();
    }

    private void e() {
        try {
            File file = new File(this.c.getCacheDir(), com.baidu.location.h.s.a((this.e + this.b.format(d())).getBytes(), false));
            if (file.isFile()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    private void f(String str) {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.c.getCacheDir(), "buildings"), true);
            fileWriter.write(str + "\n");
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.baidu.location.h.h
    public void b() {
        this.eh = com.baidu.location.h.e.s;
        this.el.clear();
        this.el.put("bid", SchedulerSupport.NONE);
        this.el.put("bldg", this.e);
        this.el.put("mb", Build.MODEL);
        this.el.put("msdk", "2.0");
        this.el.put("cuid", com.baidu.location.h.b.a().c);
        this.el.put("anchors", "v1");
        this.el.put("cnloc", Integer.valueOf(com.baidu.location.b.t.a().b()));
    }

    public void c() {
        this.e = null;
        this.f.clear();
    }

    private void c(String str) {
        for (String str2 : str.split(",")) {
            this.f.add(str2.toLowerCase());
        }
    }

    private void d(String str) {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.c.getCacheDir(), com.baidu.location.h.s.a((this.e + this.b.format(new Date())).getBytes(), false)));
            fileWriter.write(new String(Base64.encode(str.getBytes(), 0), Key.STRING_CHARSET_NAME));
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException unused) {
        }
    }

    public boolean b(String str) {
        HashSet<String> hashSet;
        return (this.e == null || (hashSet = this.f) == null || hashSet.isEmpty() || !this.f.contains(str)) ? false : true;
    }

    private String a(Date date) {
        BufferedReader bufferedReader;
        String str;
        File file = new File(this.c.getCacheDir(), com.baidu.location.h.s.a((this.e + this.b.format(date)).getBytes(), false));
        if (!file.isFile()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            str = "";
        } catch (Exception unused) {
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            str = str + line + "\n";
            return null;
        }
        bufferedReader.close();
        if (!str.equals("")) {
            return new String(Base64.decode(str.getBytes(), 0));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // com.baidu.location.h.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r6) {
        /*
            r5 = this;
            java.lang.String r0 = "anchorinfo"
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L40
            java.lang.String r6 = r5.ej
            if (r6 == 0) goto L40
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L40
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Exception -> L40
            byte[] r6 = android.util.Base64.decode(r6, r2)     // Catch: java.lang.Exception -> L40
            r3.<init>(r6)     // Catch: java.lang.Exception -> L40
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L40
            r6.<init>(r3)     // Catch: java.lang.Exception -> L40
            boolean r3 = r6.has(r0)     // Catch: java.lang.Exception -> L40
            if (r3 == 0) goto L40
            java.lang.String r6 = r6.optString(r0)     // Catch: java.lang.Exception -> L40
            if (r6 == 0) goto L40
            java.lang.String r0 = ""
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L40
            if (r0 != 0) goto L40
            java.util.HashSet<java.lang.String> r0 = r5.f     // Catch: java.lang.Exception -> L40
            r0.clear()     // Catch: java.lang.Exception -> L40
            r5.c(r6)     // Catch: java.lang.Exception -> L40
            r5.d(r6)     // Catch: java.lang.Exception -> L40
            r5.e()     // Catch: java.lang.Exception -> L3e
        L3e:
            r6 = r1
            goto L41
        L40:
            r6 = r2
        L41:
            if (r6 != 0) goto L56
            java.lang.String r0 = r5.h
            if (r0 != 0) goto L56
            java.lang.String r0 = r5.e
            r5.h = r0
            android.os.Handler r0 = r5.i
            java.lang.Runnable r1 = r5.j
            r3 = 60000(0xea60, double:2.9644E-319)
            r0.postDelayed(r1, r3)
            goto L77
        L56:
            r0 = 0
            if (r6 == 0) goto L5c
            r5.h = r0
            goto L77
        L5c:
            java.lang.String r3 = r5.h
            r5.f(r3)
            r5.h = r0
            java.util.Date r0 = r5.d()
            java.lang.String r0 = r5.a(r0)
            if (r0 == 0) goto L77
            r5.c(r0)
            com.baidu.location.indoor.a$a r0 = r5.g
            if (r0 == 0) goto L77
            r0.a(r1)
        L77:
            r5.d = r2
            com.baidu.location.indoor.a$a r0 = r5.g
            if (r0 == 0) goto L80
            r0.a(r6)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.indoor.a.a(boolean):void");
    }

    public boolean a() {
        HashSet<String> hashSet = this.f;
        return (hashSet == null || hashSet.isEmpty()) ? false : true;
    }

    public boolean a(String str) {
        String str2 = this.e;
        return (str2 == null || !str2.equalsIgnoreCase(str) || this.f.isEmpty()) ? false : true;
    }

    public boolean a(String str, InterfaceC0029a interfaceC0029a) {
        if (!this.d) {
            this.g = interfaceC0029a;
            this.d = true;
            this.e = str;
            try {
                String strA = a(new Date());
                if (strA == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (a.get(str) == null || jCurrentTimeMillis - a.get(str).longValue() > 86400000) {
                        a.put(str, Long.valueOf(jCurrentTimeMillis));
                        ExecutorService executorServiceC = al.a().c();
                        if (executorServiceC != null) {
                            a(executorServiceC, com.baidu.location.h.e.s);
                        } else {
                            e(com.baidu.location.h.e.s);
                        }
                    }
                } else {
                    c(strA);
                    InterfaceC0029a interfaceC0029a2 = this.g;
                    if (interfaceC0029a2 != null) {
                        interfaceC0029a2.a(true);
                    }
                    this.d = false;
                }
            } catch (Exception unused) {
                this.d = false;
            }
        }
        return false;
    }
}
