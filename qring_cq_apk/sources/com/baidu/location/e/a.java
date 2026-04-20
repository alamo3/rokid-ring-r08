package com.baidu.location.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.AsyncTask;
import android.os.Handler;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.b.aa;
import com.baidu.location.h.s;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static a b;
    private static final String l = com.baidu.location.h.r.a;
    private static final String m = com.baidu.location.h.r.a + "/ls.db";
    private String c = null;
    private boolean d = false;
    private boolean e = false;
    private double f = 0.0d;
    private double g = 0.0d;
    private double h = 0.0d;
    private double i = 0.0d;
    private double j = 0.0d;
    private volatile boolean k = false;
    private Handler n = null;
    public boolean a = false;

    /* JADX INFO: renamed from: com.baidu.location.e.a$a, reason: collision with other inner class name */
    public class AsyncTaskC0021a extends AsyncTask<Boolean, Void, Boolean> {
        private AsyncTaskC0021a() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Boolean... boolArr) {
            if (boolArr.length != 4) {
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(a.m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                return Boolean.FALSE;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                if (boolArr[0].booleanValue()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("delete from wof where ac < ");
                    sb.append(iCurrentTimeMillis - 35);
                    try {
                        sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb.toString());
                    } catch (Exception unused2) {
                    }
                }
                if (boolArr[1].booleanValue()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("delete from bdcltb09 where ac is NULL or ac < ");
                    sb2.append(iCurrentTimeMillis - 130);
                    try {
                        sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString());
                    } catch (Exception unused3) {
                    }
                }
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Exception unused4) {
            }
            return Boolean.TRUE;
        }

        public /* synthetic */ AsyncTaskC0021a(a aVar, com.baidu.location.e.b bVar) {
            this();
        }
    }

    public class b extends AsyncTask<Object, Void, Boolean> {
        private b() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Object... objArr) {
            if (objArr.length != 4) {
                a.this.k = false;
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(a.m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                a.this.k = false;
                return Boolean.FALSE;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                a.this.a((String) objArr[0], (com.baidu.location.f.a) objArr[1], sQLiteDatabaseOpenOrCreateDatabase);
                a.this.a((com.baidu.location.f.p) objArr[2], (BDLocation) objArr[3], sQLiteDatabaseOpenOrCreateDatabase);
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Exception unused2) {
            }
            a.this.k = false;
            return Boolean.TRUE;
        }

        public /* synthetic */ b(a aVar, com.baidu.location.e.b bVar) {
            this();
        }
    }

    private a() {
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String b(boolean r10) {
        /*
            r9 = this;
            boolean r0 = r9.e
            r1 = 1
            if (r0 == 0) goto L10
            double r2 = r9.i
            double r4 = r9.j
            r6 = 4642873445846928589(0x406ecccccccccccd, double:246.4)
        Le:
            r0 = r1
            goto L21
        L10:
            boolean r0 = r9.d
            if (r0 == 0) goto L1b
            double r2 = r9.g
            double r4 = r9.h
            double r6 = r9.f
            goto Le
        L1b:
            r2 = 0
            r1 = 0
            r0 = r1
            r4 = r2
            r6 = r4
        L21:
            java.lang.String r8 = "{\"result\":{\"time\":\""
            if (r1 == 0) goto L89
            java.lang.String r1 = "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}"
            if (r10 == 0) goto L58
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            java.lang.String r0 = com.baidu.location.h.s.a()
            r10.append(r0)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            java.util.Locale r0 = java.util.Locale.CHINA
            java.lang.Double r1 = java.lang.Double.valueOf(r2)
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
            java.lang.Double r3 = java.lang.Double.valueOf(r6)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4}
            java.lang.String r10 = java.lang.String.format(r0, r10, r1)
            goto Lb6
        L58:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            java.lang.String r8 = com.baidu.location.h.s.a()
            r10.append(r8)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            java.util.Locale r1 = java.util.Locale.CHINA
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            java.lang.Double r3 = java.lang.Double.valueOf(r4)
            java.lang.Double r4 = java.lang.Double.valueOf(r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r3, r4, r0}
            java.lang.String r10 = java.lang.String.format(r1, r10, r0)
            goto Lb6
        L89:
            if (r10 == 0) goto La4
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            java.lang.String r0 = com.baidu.location.h.s.a()
            r10.append(r0)
            java.lang.String r0 = "\",\"error\":\"67\"}}"
        L9c:
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            goto Lb6
        La4:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            java.lang.String r0 = com.baidu.location.h.s.a()
            r10.append(r0)
            java.lang.String r0 = "\",\"error\":\"63\"}}"
            goto L9c
        Lb6:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.a.b(boolean):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        com.baidu.location.e.b bVar = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(m, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null) {
            return;
        }
        try {
            long jQueryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "wof");
            long jQueryNumEntries2 = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "bdcltb09");
            boolean z = jQueryNumEntries > 10000;
            boolean z2 = jQueryNumEntries2 > 10000;
            sQLiteDatabaseOpenOrCreateDatabase.close();
            if (z || z2) {
                new AsyncTaskC0021a(this, bVar).execute(Boolean.valueOf(z), Boolean.valueOf(z2));
            }
        } catch (Exception unused2) {
        }
    }

    public BDLocation a(String str, List<ScanResult> list, boolean z) {
        if (!this.a) {
            return new BDLocation("{\"result\":{\"time\":\"" + s.a() + "\",\"error\":\"67\"}}");
        }
        String str2 = "{\"result\":{\"time\":\"" + s.a() + "\",\"error\":\"67\"}}";
        try {
            a(str, list);
            String strB = b(true);
            if (strB != null) {
                str2 = strB;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new BDLocation(str2);
    }

    public void c() {
        if (this.n == null) {
            this.n = new Handler();
        }
        this.n.postDelayed(new com.baidu.location.e.b(this), 3000L);
    }

    public BDLocation a(boolean z) {
        if (!this.a) {
            return new BDLocation("{\"result\":{\"time\":\"" + s.a() + "\",\"error\":\"67\"}}");
        }
        com.baidu.location.f.a aVarF = com.baidu.location.f.h.a().f();
        String strD = (aVarF == null || !aVarF.e()) ? null : com.baidu.location.f.h.a().d(aVarF);
        com.baidu.location.f.p pVarU = com.baidu.location.f.h.a().u();
        BDLocation bDLocationA = pVarU != null ? a(strD, pVarU.a, true) : null;
        if (bDLocationA != null && bDLocationA.getLocType() == 66) {
            StringBuffer stringBuffer = new StringBuffer(EqConstants.CodeIndex.REALTIME_EQ_2);
            stringBuffer.append(String.format(Locale.CHINA, "&ofl=%f|%f|%f", Double.valueOf(bDLocationA.getLatitude()), Double.valueOf(bDLocationA.getLongitude()), Float.valueOf(bDLocationA.getRadius())));
            if (pVarU != null && pVarU.a() > 0) {
                stringBuffer.append("&wf=");
                stringBuffer.append(com.baidu.location.f.h.a().a(15, pVarU));
            }
            if (aVarF != null) {
                stringBuffer.append(com.baidu.location.f.h.a().b(aVarF));
            }
            stringBuffer.append("&uptype=oldoff");
            stringBuffer.append(s.f(com.baidu.location.f.getServiceContext()));
            stringBuffer.append(com.baidu.location.h.b.a().a(false));
            stringBuffer.append(com.baidu.location.b.c.a().d());
        }
        return bDLocationA;
    }

    public void b() {
        try {
            File file = new File(l);
            File file2 = new File(m);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (!file2.exists()) {
                file2.createNewFile();
            }
            if (file2.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS bdcltb09(id CHAR(40) PRIMARY KEY,time DOUBLE,tag DOUBLE, type DOUBLE , ac INT);");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS wof(id CHAR(15) PRIMARY KEY,mktime DOUBLE,time DOUBLE, ac INT, bc INT, cc INT);");
                sQLiteDatabaseOpenOrCreateDatabase.setVersion(1);
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
            this.a = true;
        } catch (Throwable unused) {
            this.a = false;
        }
    }

    public static synchronized a a() {
        try {
            if (b == null) {
                b = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.baidu.location.f.p pVar, BDLocation bDLocation, SQLiteDatabase sQLiteDatabase) {
        Iterator<ScanResult> it;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        boolean z;
        String str;
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (("wf".equals(bDLocation.getNetworkLocationType()) || bDLocation.getRadius() < 300.0f) && pVar.a != null) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            System.currentTimeMillis();
            Iterator<ScanResult> it2 = pVar.a.iterator();
            int i5 = 0;
            while (it2.hasNext()) {
                ScanResult next = it2.next();
                if (next.level != 0) {
                    int i6 = i5 + 1;
                    if (i6 > 6) {
                        return;
                    }
                    ContentValues contentValues = new ContentValues();
                    String strEncode2 = Jni.encode2(next.BSSID.replace(":", ""));
                    try {
                        Cursor cursorRawQuery = sQLiteDatabase2.rawQuery("select * from wof where id = ?", new String[]{strEncode2});
                        if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                            d = 0.0d;
                            d2 = 0.0d;
                            i3 = 0;
                            i4 = 0;
                            z = false;
                        } else {
                            d = cursorRawQuery.getDouble(1) - 113.2349d;
                            d2 = cursorRawQuery.getDouble(2) - 432.1238d;
                            i3 = cursorRawQuery.getInt(4);
                            i4 = cursorRawQuery.getInt(5);
                            z = true;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        it = it2;
                    } catch (Exception unused) {
                        it = it2;
                    }
                    if (z) {
                        if (i4 != 0) {
                            i = i6;
                            try {
                                float[] fArr = new float[1];
                                Location.distanceBetween(d2, d, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                                if (fArr[0] > 1500.0f) {
                                    int i7 = i4 + 1;
                                    if (i7 <= 10 || i7 <= i3 * 3) {
                                        contentValues.put("cc", Integer.valueOf(i7));
                                    } else {
                                        contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                                        contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + 432.1238d));
                                        contentValues.put("bc", (Integer) 1);
                                        contentValues.put("cc", (Integer) 1);
                                        contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                    }
                                    i2 = iCurrentTimeMillis;
                                    str = strEncode2;
                                } else {
                                    str = strEncode2;
                                    double d3 = i3;
                                    int i8 = i3 + 1;
                                    i2 = iCurrentTimeMillis;
                                    double d4 = i8;
                                    double longitude = ((d * d3) + bDLocation.getLongitude()) / d4;
                                    try {
                                        double latitude = ((d2 * d3) + bDLocation.getLatitude()) / d4;
                                        contentValues.put("mktime", Double.valueOf(longitude + 113.2349d));
                                        contentValues.put("time", Double.valueOf(latitude + 432.1238d));
                                        contentValues.put("bc", Integer.valueOf(i8));
                                        contentValues.put("ac", Integer.valueOf(i2));
                                    } catch (Exception unused2) {
                                        sQLiteDatabase2 = sQLiteDatabase;
                                    }
                                }
                                sQLiteDatabase2 = sQLiteDatabase;
                                try {
                                    sQLiteDatabase2.update("wof", contentValues, "id = \"" + str + "\"", null);
                                } catch (Exception unused3) {
                                }
                            } catch (Exception unused4) {
                                sQLiteDatabase2 = sQLiteDatabase;
                                i2 = iCurrentTimeMillis;
                            }
                        }
                        iCurrentTimeMillis = i2;
                        it2 = it;
                        i5 = i;
                    } else {
                        try {
                            contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                            contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + 432.1238d));
                            contentValues.put("bc", (Integer) 1);
                            contentValues.put("cc", (Integer) 1);
                            contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                            contentValues.put("id", strEncode2);
                            sQLiteDatabase2.insert("wof", null, contentValues);
                        } catch (Exception unused5) {
                        }
                    }
                    i2 = iCurrentTimeMillis;
                    i = i6;
                    iCurrentTimeMillis = i2;
                    it2 = it;
                    i5 = i;
                }
            }
        }
    }

    private void a(String str, SQLiteDatabase sQLiteDatabase) {
        if (str == null || str.equals(this.c)) {
            return;
        }
        this.d = false;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select * from bdcltb09 where id = ?", new String[]{str});
            this.c = str;
            if (cursorRawQuery.moveToFirst()) {
                this.g = cursorRawQuery.getDouble(1) - 1235.4323d;
                this.f = cursorRawQuery.getDouble(2) - 4326.0d;
                this.h = cursorRawQuery.getDouble(3) - 2367.3217d;
                this.d = true;
            }
        } catch (Exception unused) {
            if (cursorRawQuery == null) {
                return;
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
        try {
            cursorRawQuery.close();
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r17, com.baidu.location.f.a r18, android.database.sqlite.SQLiteDatabase r19) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.a.a(java.lang.String, com.baidu.location.f.a, android.database.sqlite.SQLiteDatabase):void");
    }

    public void a(String str, com.baidu.location.f.a aVar, com.baidu.location.f.p pVar, BDLocation bDLocation) {
        if (this.a) {
            boolean z = false;
            boolean z2 = (aVar.b() && aa.c().i()) ? false : true;
            if (bDLocation == null || bDLocation.getLocType() != 161 || (!"wf".equals(bDLocation.getNetworkLocationType()) && bDLocation.getRadius() >= 300.0f)) {
                z = true;
            }
            if (pVar.a == null) {
                z = true;
            }
            if ((z2 && z) || this.k) {
                return;
            }
            this.k = true;
            new b(this, null).execute(str, aVar, pVar, bDLocation);
        }
    }

    private void a(String str, List<ScanResult> list) {
        this.d = false;
        this.e = false;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(m, (SQLiteDatabase.CursorFactory) null);
        } catch (Throwable unused) {
        }
        if (str != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            a(str, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (list != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            a(list, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
            return;
        }
        sQLiteDatabaseOpenOrCreateDatabase.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016e A[Catch: all -> 0x00b6, Exception -> 0x018d, TryCatch #4 {Exception -> 0x018d, all -> 0x00b6, blocks: (B:18:0x0059, B:21:0x0084, B:23:0x008b, B:26:0x00b0, B:29:0x00b9, B:31:0x00bd, B:33:0x00e3, B:34:0x00e7, B:60:0x016e, B:39:0x00f9, B:44:0x011b, B:47:0x012b, B:49:0x0144, B:50:0x014f, B:53:0x0155, B:57:0x0162, B:62:0x0179), top: B:77:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.List<android.net.wifi.ScanResult> r30, android.database.sqlite.SQLiteDatabase r31) {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.a.a(java.util.List, android.database.sqlite.SQLiteDatabase):void");
    }
}
