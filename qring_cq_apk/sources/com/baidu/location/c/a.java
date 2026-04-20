package com.baidu.location.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.b.al;
import com.baidu.location.b.t;
import com.baidu.location.h.s;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a c;
    private static Object b = new Object();
    private static final String d = s.g() + "/gal.db";
    private static Lock f = new ReentrantLock();
    private SQLiteDatabase e = null;
    private boolean g = false;
    C0019a a = null;
    private Map<String, Integer> h = new HashMap();
    private String i = null;
    private int j = -1;
    private String k = null;
    private double l = Double.MAX_VALUE;
    private double m = Double.MAX_VALUE;

    /* JADX INFO: renamed from: com.baidu.location.c.a$a, reason: collision with other inner class name */
    public class C0019a extends com.baidu.location.h.h {
        int a;
        int b;
        int c;
        int d;
        double e;

        public C0019a() {
            this.el = new HashMap();
        }

        public void a(double d, double d2, double d3) {
            if (a.this.g) {
                return;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(d, d2, "gcj2wgs");
            this.a = (int) Math.floor(dArrCoorEncrypt[0] * 100.0d);
            this.b = (int) Math.floor(dArrCoorEncrypt[1] * 100.0d);
            this.c = (int) Math.floor(d * 100.0d);
            this.d = (int) Math.floor(d2 * 100.0d);
            this.e = d3;
            a.this.g = true;
            if (s.b()) {
                return;
            }
            ExecutorService executorServiceC = al.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.h.e.r);
            } else {
                e(com.baidu.location.h.e.r);
            }
        }

        @Override // com.baidu.location.h.h
        public void b() {
            Map<String, Object> map;
            String str;
            this.eh = com.baidu.location.h.e.r;
            String str2 = String.format(Locale.CHINESE, "&is_vdr=1&x=%d&y=%d%s", Integer.valueOf(this.a), Integer.valueOf(this.b), com.baidu.location.h.b.a().d()) + "&cnloc=" + t.a().b();
            String strEncode = Jni.encode(str2);
            if (strEncode.contains("err!")) {
                try {
                    strEncode = new String(Base64.encode(str2.getBytes(), 0), Key.STRING_CHARSET_NAME);
                } catch (Exception unused) {
                    strEncode = "err2!";
                }
                map = this.el;
                str = "gpszb";
            } else {
                map = this.el;
                str = "gpsz";
            }
            map.put(str, strEncode);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:18|19|(1:21)(2:23|(1:25)(7:26|(1:28)(1:29)|30|81|31|(2:33|85)(1:86)|34))|22|30|81|31|(0)(0)|34) */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0125 A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #3 {Exception -> 0x0131, blocks: (B:31:0x0106, B:33:0x0125), top: B:81:0x0106 }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0131 A[SYNTHETIC] */
        @Override // com.baidu.location.h.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(boolean r27) {
            /*
                Method dump skipped, instruction units count: 580
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.c.a.C0019a.a(boolean):void");
        }
    }

    public int a(BDLocation bDLocation) {
        float radius;
        double altitude;
        if (bDLocation != null) {
            radius = bDLocation.getRadius();
            altitude = bDLocation.getAltitude();
        } else {
            radius = 0.0f;
            altitude = 0.0d;
        }
        if (this.e == null || radius <= 0.0f || altitude <= 0.0d || bDLocation == null) {
            return 0;
        }
        double d2 = a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
        if (d2 == Double.MAX_VALUE) {
            return 0;
        }
        double gpsSwiftRadius = Jni.getGpsSwiftRadius(radius, altitude, d2);
        if (gpsSwiftRadius > 50.0d) {
            return 3;
        }
        return gpsSwiftRadius > 20.0d ? 2 : 1;
    }

    public void b() {
        try {
            File file = new File(d);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.e = sQLiteDatabaseOpenOrCreateDatabase;
                Cursor cursorRawQuery = sQLiteDatabaseOpenOrCreateDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name='galdata'", null);
                if (cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery.getInt(0) == 0) {
                        this.e.execSQL("CREATE TABLE IF NOT EXISTS galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                    } else {
                        this.e.execSQL("DROP TABLE galdata");
                        this.e.execSQL("CREATE TABLE galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                    }
                    this.e.execSQL("CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                }
                this.e.setVersion(1);
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
            this.e = null;
        }
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = this.e;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.e = null;
                throw th;
            }
            this.e = null;
        }
    }

    public static a a() {
        a aVar;
        synchronized (b) {
            try {
                if (c == null) {
                    c = new a();
                }
                aVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private void a(double d2, double d3, double d4) {
        if (this.a == null) {
            this.a = new C0019a();
        }
        this.a.a(d2, d3, d4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0111 A[Catch: Exception -> 0x0114, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0114, blocks: (B:61:0x0101, B:70:0x0111), top: B:92:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0134  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [double] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double[] a(double r22, double r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.c.a.a(double, double):double[]");
    }
}
