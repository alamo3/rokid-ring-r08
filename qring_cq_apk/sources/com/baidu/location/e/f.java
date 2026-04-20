package com.baidu.location.e;

import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.baidu.location.Jni;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class f {
    private final i a;
    private final SQLiteDatabase b;
    private boolean u = true;
    private long v = 8000;
    private long w = DeviceOrientationRequest.OUTPUT_PERIOD_FAST;
    private long x = DeviceOrientationRequest.OUTPUT_PERIOD_FAST;
    private long y = DeviceOrientationRequest.OUTPUT_PERIOD_FAST;
    private long z = DeviceOrientationRequest.OUTPUT_PERIOD_FAST;
    private boolean d = false;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private boolean j = false;
    private boolean k = false;
    private int l = 6;
    private int m = 30;
    private int n = 30;
    private double o = 0.0d;
    private double p = 0.0d;
    private double q = 0.0d;
    private double r = 0.0d;
    private double s = 0.0d;
    private int t = 8;
    private String[] i = new String[0];
    private final a c = new a();

    public final class a extends com.baidu.location.h.h {
        private int b;
        private long c;
        private long d;
        private boolean e;
        private final String f;

        private a() {
            this.b = 0;
            this.e = false;
            this.c = -1L;
            this.d = -1L;
            this.el = new HashMap();
            this.f = Jni.encodeOfflineLocationUpdateRequest(String.format(Locale.US, "&ver=%s&cuid=%s&prod=%s:%s&sdk=%.2f&mb=%s&os=A%s", "1", com.baidu.location.h.b.a().c, com.baidu.location.h.b.f, com.baidu.location.h.b.e, Float.valueOf(9.651f), Build.MODEL, Build.VERSION.SDK));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01cd  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a() {
            /*
                Method dump skipped, instruction units count: 518
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.f.a.a():void");
        }

        private boolean c() {
            if (this.b < 2) {
                return true;
            }
            if (this.c + 86400000 >= System.currentTimeMillis()) {
                return false;
            }
            this.b = 0;
            this.c = -1L;
            return true;
        }

        @Override // com.baidu.location.h.h
        public void b() {
            this.el.clear();
            this.el.put("qt", "conf");
            this.el.put("req", this.f);
            this.eh = i.a;
        }

        @Override // com.baidu.location.h.h
        public void a(boolean z) {
            int i;
            int i2;
            String str;
            String str2;
            String str3;
            String str4;
            if (!z || (str = this.ej) == null) {
                i = 1;
                i2 = this.b;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    long j = jSONObject.has("ofl") ? jSONObject.getLong("ofl") : 0L;
                    String string = jSONObject.has("ver") ? jSONObject.getString("ver") : "1";
                    if ((j & 1) == 1) {
                        f.this.d = true;
                    }
                    if ((j & 2) == 2) {
                        f.this.e = true;
                    }
                    if ((j & 4) == 4) {
                        f.this.f = true;
                    }
                    if ((j & 8) == 8) {
                        f.this.g = true;
                    }
                    if ((j & 16) == 16) {
                        f.this.h = true;
                    }
                    if ((j & 32) == 32) {
                        f.this.j = true;
                    }
                    if ((j & 64) == 64) {
                        f.this.k = true;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObject.has("cplist")) {
                        f.this.i = jSONObject.getString("cplist").split(";");
                        jSONObject2.put("cplist", jSONObject.getString("cplist"));
                    }
                    if (jSONObject.has("bklist")) {
                        f.this.a(jSONObject.getString("bklist").split(";"));
                    }
                    String str5 = string;
                    if (jSONObject.has("para")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("para");
                        if (jSONObject3.has("rgcgp")) {
                            str2 = "ver";
                            f.this.l = jSONObject3.getInt("rgcgp");
                        } else {
                            str2 = "ver";
                        }
                        if (jSONObject3.has("addrup")) {
                            f.this.n = jSONObject3.getInt("addrup");
                        }
                        if (jSONObject3.has("poiup")) {
                            f.this.m = jSONObject3.getInt("poiup");
                        }
                        if (jSONObject3.has("oflp")) {
                            JSONObject jSONObject4 = jSONObject3.getJSONObject("oflp");
                            if (jSONObject4.has("0")) {
                                str3 = "poiup";
                                str4 = "addrup";
                                f.this.o = jSONObject4.getDouble("0");
                            } else {
                                str3 = "poiup";
                                str4 = "addrup";
                            }
                            if (jSONObject4.has("1")) {
                                f.this.p = jSONObject4.getDouble("1");
                            }
                            if (jSONObject4.has("2")) {
                                f.this.q = jSONObject4.getDouble("2");
                            }
                            if (jSONObject4.has("3")) {
                                f.this.r = jSONObject4.getDouble("3");
                            }
                            if (jSONObject4.has("4")) {
                                f.this.s = jSONObject4.getDouble("4");
                            }
                        } else {
                            str3 = "poiup";
                            str4 = "addrup";
                        }
                        if (jSONObject3.has("onlt")) {
                            JSONObject jSONObject5 = jSONObject3.getJSONObject("onlt");
                            if (jSONObject5.has("0")) {
                                f.this.z = jSONObject5.getLong("0");
                            }
                            if (jSONObject5.has("1")) {
                                f.this.y = jSONObject5.getLong("1");
                            }
                            if (jSONObject5.has("2")) {
                                f.this.v = jSONObject5.getLong("2");
                            }
                            if (jSONObject5.has("3")) {
                                f.this.w = jSONObject5.getLong("3");
                            }
                            if (jSONObject5.has("4")) {
                                f.this.x = jSONObject5.getLong("4");
                            }
                        }
                        if (jSONObject3.has("minapn")) {
                            f.this.t = jSONObject3.getInt("minapn");
                        }
                    } else {
                        str2 = "ver";
                        str3 = "poiup";
                        str4 = "addrup";
                    }
                    jSONObject2.put("ol", f.this.d);
                    jSONObject2.put("olv2", f.this.k);
                    jSONObject2.put("fl", f.this.e);
                    jSONObject2.put("on", f.this.f);
                    jSONObject2.put("wn", f.this.g);
                    jSONObject2.put("oc", f.this.h);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.d = jCurrentTimeMillis;
                    jSONObject2.put("t", jCurrentTimeMillis);
                    jSONObject2.put(str2, str5);
                    jSONObject2.put("rgcon", f.this.j);
                    jSONObject2.put("rgcgp", f.this.l);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("0", f.this.o);
                    jSONObject6.put("1", f.this.p);
                    jSONObject6.put("2", f.this.q);
                    jSONObject6.put("3", f.this.r);
                    jSONObject6.put("4", f.this.s);
                    jSONObject2.put("oflp", jSONObject6);
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("0", f.this.z);
                    jSONObject7.put("1", f.this.y);
                    jSONObject7.put("2", f.this.v);
                    jSONObject7.put("3", f.this.w);
                    jSONObject7.put("4", f.this.x);
                    jSONObject2.put("onlt", jSONObject7);
                    jSONObject2.put(str4, f.this.n);
                    jSONObject2.put(str3, f.this.m);
                    jSONObject2.put("minapn", f.this.t);
                    File file = new File(f.this.a.c(), "ofl.config");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write(jSONObject2.toString());
                    fileWriter.close();
                } catch (Exception unused) {
                    i2 = this.b;
                    i = 1;
                    this.b = i2 + i;
                    this.c = System.currentTimeMillis();
                }
                this.e = false;
            }
            this.b = i2 + i;
            this.c = System.currentTimeMillis();
            this.e = false;
        }
    }

    public f(i iVar, SQLiteDatabase sQLiteDatabase) {
        this.a = iVar;
        this.b = sQLiteDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS BLACK (name VARCHAR(100) PRIMARY KEY);");
            } catch (Exception unused) {
            }
        }
        g();
    }

    public double b() {
        return this.o;
    }

    public double c() {
        return this.p;
    }

    public double d() {
        return this.q;
    }

    public double e() {
        return this.r;
    }

    public double f() {
        return this.s;
    }

    public void g() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a();
        }
    }

    public int n() {
        return this.l;
    }

    public int p() {
        return this.n;
    }

    public int q() {
        return this.m;
    }

    public int a() {
        return this.t;
    }

    public boolean h() {
        return this.d;
    }

    public boolean i() {
        return this.f;
    }

    public boolean j() {
        return this.g;
    }

    public boolean k() {
        return this.e;
    }

    public boolean l() {
        return this.j;
    }

    public boolean m() {
        return this.u;
    }

    public String[] o() {
        return this.i;
    }

    public long a(String str) {
        return str.equals("2G") ? this.v : str.equals("3G") ? this.w : str.equals("4G") ? this.x : str.equals("WIFI") ? this.y : str.equals("unknown") ? this.z : DeviceOrientationRequest.OUTPUT_PERIOD_FAST;
    }

    public void a(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append("(\"");
            stringBuffer.append(strArr[i]);
            stringBuffer.append("\")");
        }
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || stringBuffer.length() <= 0) {
            return;
        }
        try {
            this.b.execSQL(String.format(Locale.US, "INSERT OR IGNORE INTO BLACK VALUES %s;", stringBuffer.toString()));
        } catch (Exception unused) {
        }
    }
}
