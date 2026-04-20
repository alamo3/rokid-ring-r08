package com.baidu.location.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import com.baidu.location.Jni;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class s {
    private static s d;
    private static Object c = new Object();
    private static final String e = com.baidu.location.h.s.g() + "/hst.db";
    private SQLiteDatabase f = null;
    private boolean g = false;
    a a = null;
    a b = null;
    private String h = null;
    private int i = -2;

    public class a extends com.baidu.location.h.h {
        private String b = null;
        private String c = null;
        private boolean d = true;
        private boolean e = false;

        public a() {
            this.el = new HashMap();
        }

        public void a(String str, String str2) {
            if (s.this.g) {
                return;
            }
            s.this.g = true;
            this.b = str;
            if (w.a().b()) {
                this.c = str2 + "&enc=2";
            } else {
                this.c = str2;
            }
            ExecutorService executorServiceC = al.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.h.e.e);
            } else {
                e(com.baidu.location.h.e.e);
            }
        }

        @Override // com.baidu.location.h.h
        public void b() {
            this.ei = 1;
            String strT = com.baidu.location.f.h.a().t();
            if (strT != null) {
                this.er = Jni.encodeTp4(strT);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.c);
            this.c = null;
            this.el.put("bloc", strEncodeTp4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            r11 = r10.ej;
         */
        @Override // com.baidu.location.h.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(boolean r11) {
            /*
                Method dump skipped, instruction units count: 269
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.s.a.a(boolean):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Bundle bundle = new Bundle();
        bundle.putInt("hotspot", -1);
        a(bundle);
    }

    public void b() {
        try {
            File file = new File(e);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f = sQLiteDatabaseOpenOrCreateDatabase;
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                this.f.setVersion(1);
            }
        } catch (Exception unused) {
            this.f = null;
        }
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f = null;
                throw th;
            }
            this.f = null;
        }
    }

    public synchronized int d() {
        int i;
        int i2 = -3;
        if (this.g) {
            return -3;
        }
        try {
            if (com.baidu.location.f.h.a().m() && this.f != null) {
                WifiInfo wifiInfoR = com.baidu.location.f.h.a().r();
                Cursor cursorRawQuery = null;
                String strA = com.baidu.location.f.h.a().a(wifiInfoR, (String) null);
                if (wifiInfoR != null && strA != null) {
                    String strReplace = strA.replace(":", "");
                    Long lEncode3 = Jni.encode3(strReplace);
                    String str = this.h;
                    if (str == null || !strReplace.equals(str) || (i = this.i) <= -2) {
                        try {
                            cursorRawQuery = this.f.rawQuery("select * from hstdata where id = ?", new String[]{String.valueOf(lEncode3)});
                            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                                i2 = -2;
                            } else {
                                i2 = cursorRawQuery.getInt(1);
                                this.h = strReplace;
                                this.i = i2;
                            }
                        } catch (Exception unused) {
                            if (cursorRawQuery != null) {
                            }
                        } catch (Throwable th) {
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else {
                        i2 = i;
                    }
                }
            }
        } catch (Exception unused3) {
        }
        this.i = i2;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0084 A[EXC_TOP_SPLITTER, PHI: r3 r4
  0x0084: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v4 android.database.Cursor) binds: [B:34:0x0090, B:27:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x0084: PHI (r4v1 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:34:0x0090, B:27:0x0082] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() {
        /*
            r10 = this;
            boolean r0 = r10.g
            if (r0 == 0) goto L5
            return
        L5:
            com.baidu.location.f.h r0 = com.baidu.location.f.h.a()     // Catch: java.lang.Exception -> Lad
            boolean r0 = r0.m()     // Catch: java.lang.Exception -> Lad
            if (r0 == 0) goto Laa
            android.database.sqlite.SQLiteDatabase r0 = r10.f     // Catch: java.lang.Exception -> Lad
            if (r0 == 0) goto Laa
            com.baidu.location.f.h r0 = com.baidu.location.f.h.a()     // Catch: java.lang.Exception -> Lad
            android.net.wifi.WifiInfo r0 = r0.r()     // Catch: java.lang.Exception -> Lad
            if (r0 == 0) goto Laa
            java.lang.String r1 = r0.getBSSID()     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto Laa
            java.lang.String r0 = r0.getBSSID()     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = ":"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.replace(r1, r2)     // Catch: java.lang.Exception -> Lad
            java.lang.Long r1 = com.baidu.location.Jni.encode3(r0)     // Catch: java.lang.Exception -> Lad
            r2 = 1
            r3 = 0
            r4 = 0
            android.database.sqlite.SQLiteDatabase r5 = r10.f     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            java.lang.String r6 = "select * from hstdata where id = ?"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            android.database.Cursor r3 = r5.rawQuery(r6, r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            if (r3 == 0) goto L81
            boolean r1 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            if (r1 == 0) goto L81
            int r1 = r3.getInt(r2)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            r5 = 2
            int r5 = r3.getInt(r5)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            long r8 = (long) r5     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            long r6 = r6 - r8
            r8 = 259200(0x3f480, double:1.28062E-318)
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 <= 0) goto L68
            goto L81
        L68:
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            r5.<init>()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            java.lang.String r6 = "mac"
            byte[] r7 = r0.getBytes()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            r5.putByteArray(r6, r7)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            java.lang.String r6 = "hotspot"
            r5.putInt(r6, r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            r10.a(r5)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L8e
            goto L82
        L7f:
            r0 = move-exception
            goto L88
        L81:
            r4 = r2
        L82:
            if (r3 == 0) goto L91
        L84:
            r3.close()     // Catch: java.lang.Exception -> L91
            goto L91
        L88:
            if (r3 == 0) goto L8d
            r3.close()     // Catch: java.lang.Exception -> L8d
        L8d:
            throw r0     // Catch: java.lang.Exception -> Lad
        L8e:
            if (r3 == 0) goto L91
            goto L84
        L91:
            if (r4 == 0) goto Lad
            com.baidu.location.b.s$a r1 = r10.a     // Catch: java.lang.Exception -> Lad
            if (r1 != 0) goto L9e
            com.baidu.location.b.s$a r1 = new com.baidu.location.b.s$a     // Catch: java.lang.Exception -> Lad
            r1.<init>()     // Catch: java.lang.Exception -> Lad
            r10.a = r1     // Catch: java.lang.Exception -> Lad
        L9e:
            com.baidu.location.b.s$a r1 = r10.a     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto Lad
            java.lang.String r2 = r10.a(r2)     // Catch: java.lang.Exception -> Lad
            r1.a(r0, r2)     // Catch: java.lang.Exception -> Lad
            goto Lad
        Laa:
            r10.f()     // Catch: java.lang.Exception -> Lad
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.s.e():void");
    }

    public static s a() {
        s sVar;
        synchronized (c) {
            try {
                if (d == null) {
                    d = new s();
                }
                sVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(boolean r8) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.s.a(boolean):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        c.a().a(bundle, 406);
    }

    public void a(String str) {
        if (this.g) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
            if (jSONObject2 == null || !jSONObject2.has("imo")) {
                return;
            }
            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
            int i = jSONObject2.getJSONObject("imo").getInt("mv");
            ContentValues contentValues = new ContentValues();
            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            contentValues.put("hst", Integer.valueOf(i));
            if (this.f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                contentValues.put("id", lValueOf);
                this.f.insert("hstdata", null, contentValues);
            }
        } catch (Exception unused) {
        }
    }
}
