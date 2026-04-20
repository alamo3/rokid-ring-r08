package com.baidu.location.e;

import android.database.sqlite.SQLiteDatabase;
import com.baidu.location.e.c;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class e extends Thread {
    final /* synthetic */ c.C0022c a;

    public e(c.C0022c c0022c) {
        this.a = c0022c;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        SQLiteDatabase sQLiteDatabase;
        String str;
        String str2;
        JSONObject jSONObject4;
        boolean z;
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        char c2;
        String str3;
        super.run();
        if (c.this.h == null || c.this.i == null || !c.this.h.isOpen() || !c.this.i.isOpen()) {
            this.a.f = false;
            return;
        }
        try {
            str3 = this.a.ej;
        } catch (Exception e) {
            e = e;
            jSONObject = null;
            jSONObject2 = null;
        }
        if (str3 != null) {
            jSONObject2 = new JSONObject(str3);
            try {
                jSONObject = jSONObject2.has("model") ? jSONObject2.getJSONObject("model") : null;
                try {
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Exception e3) {
                e = e3;
                jSONObject = null;
            }
            jSONObject3 = jSONObject2.has("rgc") ? jSONObject2.getJSONObject("rgc") : null;
        } else {
            jSONObject3 = null;
            jSONObject = null;
            jSONObject2 = null;
        }
        try {
            c.this.h.beginTransaction();
            c.this.i.beginTransaction();
        } catch (Exception unused) {
        }
        try {
            if (jSONObject3 != null) {
                try {
                    try {
                        c.this.a.k().a(jSONObject3);
                    } catch (Exception unused2) {
                        this.a.c();
                        if (c.this.h != null && c.this.h.isOpen()) {
                            c.this.h.endTransaction();
                        }
                        if (c.this.i != null && c.this.i.isOpen()) {
                            sQLiteDatabase = c.this.i;
                        }
                        c.C0022c c0022c = this.a;
                        c0022c.ej = null;
                        c0022c.f = false;
                    }
                } catch (Throwable th) {
                    try {
                        if (c.this.h != null && c.this.h.isOpen()) {
                            c.this.h.endTransaction();
                        }
                        if (c.this.i != null && c.this.i.isOpen()) {
                            c.this.i.endTransaction();
                        }
                    } catch (Exception unused3) {
                    }
                    c.C0022c c0022c2 = this.a;
                    c0022c2.ej = null;
                    c0022c2.f = false;
                    throw th;
                }
            }
            if (jSONObject2 != null && jSONObject2.has("type") && jSONObject2.getString("type").equals("0")) {
                this.a.i = System.currentTimeMillis();
            }
            if (jSONObject2 != null && jSONObject2.has("bdlist")) {
                this.a.e.a(jSONObject2.getString("bdlist").split(";"));
            }
            if (jSONObject2 != null && jSONObject2.has("loadurl")) {
                this.a.e.a(jSONObject2.getJSONObject("loadurl").getString("host"), jSONObject2.getJSONObject("loadurl").getString("module"), jSONObject2.getJSONObject("loadurl").getString("req"));
            }
            char c3 = 3;
            String str4 = "cell";
            char c4 = ',';
            if (jSONObject != null && jSONObject.has("cell")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("cell");
                Iterator<String> itKeys = jSONObject5.keys();
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                boolean z2 = true;
                boolean z3 = true;
                boolean z4 = true;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject5.getString(next);
                    Double dValueOf = Double.valueOf(string.split(",")[c3]);
                    if (z2) {
                        z2 = false;
                    } else {
                        stringBuffer2.append(c4);
                    }
                    stringBuffer2.append(next);
                    int i9 = i6 + 1;
                    if (dValueOf.doubleValue() > 0.0d) {
                        if (z4) {
                            c2 = '(';
                            z4 = false;
                        } else {
                            stringBuffer3.append(c4);
                            c2 = '(';
                        }
                        stringBuffer3.append(c2);
                        stringBuffer3.append(next);
                        stringBuffer3.append(',');
                        stringBuffer3.append(string);
                        stringBuffer3.append("," + (System.currentTimeMillis() / 1000));
                        stringBuffer3.append(')');
                        i7++;
                    } else {
                        if (z3) {
                            z3 = false;
                        } else {
                            stringBuffer.append(',');
                        }
                        stringBuffer.append(next);
                        i8++;
                    }
                    int i10 = i7;
                    int i11 = i8;
                    int i12 = 100;
                    if (i9 >= 100) {
                        c.this.i.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer2.toString()));
                        stringBuffer2.setLength(0);
                        i3 = i6 - 99;
                        z2 = true;
                        i12 = 100;
                    } else {
                        i3 = i9;
                    }
                    if (i10 >= i12) {
                        i4 = i3;
                        c.this.h.execSQL(String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString()));
                        stringBuffer3.setLength(0);
                        i7 = i10 - 100;
                        z4 = true;
                        i5 = 100;
                    } else {
                        i4 = i3;
                        i7 = i10;
                        i5 = i12;
                    }
                    if (i11 >= i5) {
                        c.this.h.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString()));
                        stringBuffer.setLength(0);
                        i11 -= 100;
                        z3 = true;
                    }
                    i6 = i4;
                    c4 = ',';
                    c3 = 3;
                    i8 = i11;
                }
                if (i6 > 0) {
                    c.this.i.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer2.toString()));
                }
                if (i7 > 0) {
                    c.this.h.execSQL(String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString()));
                }
                if (i8 > 0) {
                    c.this.h.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString()));
                }
            }
            String str5 = "ap";
            if (jSONObject == null || !jSONObject.has("ap")) {
                str = "ap";
                str2 = "cell";
            } else {
                JSONObject jSONObject6 = jSONObject.getJSONObject("ap");
                Iterator<String> itKeys2 = jSONObject6.keys();
                StringBuffer stringBuffer4 = new StringBuffer();
                StringBuffer stringBuffer5 = new StringBuffer();
                StringBuffer stringBuffer6 = new StringBuffer();
                boolean z5 = true;
                boolean z6 = true;
                boolean z7 = true;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    str2 = str4;
                    if (!itKeys2.hasNext()) {
                        break;
                    }
                    Iterator<String> it = itKeys2;
                    String next2 = itKeys2.next();
                    String str6 = str5;
                    String string2 = jSONObject6.getString(next2);
                    Double dValueOf2 = Double.valueOf(string2.split(",")[3]);
                    if (z5) {
                        jSONObject4 = jSONObject6;
                        z5 = false;
                    } else {
                        jSONObject4 = jSONObject6;
                        stringBuffer5.append(',');
                    }
                    stringBuffer5.append(next2);
                    int i16 = i13 + 1;
                    if (dValueOf2.doubleValue() > 0.0d) {
                        if (z7) {
                            z = z5;
                            c = '(';
                            z7 = false;
                        } else {
                            z = z5;
                            stringBuffer6.append(',');
                            c = '(';
                        }
                        stringBuffer6.append(c);
                        stringBuffer6.append(next2);
                        stringBuffer6.append(',');
                        stringBuffer6.append(string2);
                        stringBuffer6.append("," + (System.currentTimeMillis() / 1000));
                        stringBuffer6.append(')');
                        i14++;
                        i = 100;
                    } else {
                        z = z5;
                        int i17 = i14;
                        if (z6) {
                            z6 = false;
                        } else {
                            stringBuffer4.append(',');
                        }
                        stringBuffer4.append(next2);
                        i15++;
                        i14 = i17;
                        i = 100;
                    }
                    if (i16 >= i) {
                        c.this.i.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString()));
                        stringBuffer5.setLength(0);
                        i13 -= 99;
                        z = true;
                        i2 = 100;
                    } else {
                        i13 = i16;
                        i2 = i;
                    }
                    if (i14 >= i2) {
                        c.this.h.execSQL(String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString()));
                        stringBuffer6.setLength(0);
                        i14 -= 100;
                        z7 = true;
                    }
                    if (i15 > 0) {
                        c.this.h.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString()));
                    }
                    str5 = str6;
                    str4 = str2;
                    itKeys2 = it;
                    z5 = z;
                    jSONObject6 = jSONObject4;
                }
                str = str5;
                int i18 = i14;
                if (i13 > 0) {
                    c.this.i.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString()));
                }
                if (i18 > 0) {
                    c.this.h.execSQL(String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString()));
                }
                if (i15 > 0) {
                    c.this.h.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString()));
                }
            }
            c.this.h.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", "AP", "AP", 200000));
            c.this.h.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", "CL", "CL", 200000));
            c.this.i.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", "AP", "AP", 10000));
            c.this.i.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", "CL", "CL", 10000));
            if (jSONObject != null && !jSONObject.has(str) && !jSONObject.has(str2)) {
                this.a.c();
            }
            c.this.h.setTransactionSuccessful();
            c.this.i.setTransactionSuccessful();
            if (c.this.h != null && c.this.h.isOpen()) {
                c.this.h.endTransaction();
            }
            if (c.this.i != null && c.this.i.isOpen()) {
                sQLiteDatabase = c.this.i;
                sQLiteDatabase.endTransaction();
            }
        } catch (Exception unused4) {
        }
        c.C0022c c0022c3 = this.a;
        c0022c3.ej = null;
        c0022c3.f = false;
    }
}
