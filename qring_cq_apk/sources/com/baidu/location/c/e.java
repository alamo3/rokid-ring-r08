package com.baidu.location.c;

import android.content.SharedPreferences;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.location.Jni;
import com.baidu.location.b.al;
import com.baidu.location.b.t;
import com.baidu.location.h.r;
import com.baidu.location.h.s;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static e i;
    private static final String l = r.a + "/conlts.dat";
    private static int m = -1;
    private static int n = -1;
    private static int o = 0;
    private a j = null;
    private long k = 604800;
    public boolean a = true;
    public boolean b = true;
    public boolean c = false;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public boolean h = false;

    public class a extends com.baidu.location.h.h {
        String a = null;
        boolean b = false;
        boolean c = false;

        public a() {
            this.el = new HashMap();
        }

        public void a(String str, boolean z) {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a = str;
            this.b = z;
            ExecutorService executorServiceC = al.a().c();
            if (z) {
                a(executorServiceC, true, "loc.map.baidu.com");
            } else if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.h.e.f);
            } else {
                e(com.baidu.location.h.e.f);
            }
        }

        @Override // com.baidu.location.h.h
        public void b() {
            Map<String, Object> map;
            String str;
            this.ei = 2;
            String strEncode = Jni.encode(this.a);
            this.a = null;
            if (this.b) {
                map = this.el;
                str = "grid";
            } else {
                map = this.el;
                str = "conf";
            }
            map.put("qt", str);
            this.el.put("req", strEncode);
        }

        @Override // com.baidu.location.h.h
        public void a(boolean z) {
            String str;
            if (!z || (str = this.ej) == null) {
                e.this.b((String) null);
            } else if (this.b) {
                e.this.a(this.en);
            } else {
                e.this.b(str);
            }
            Map<String, Object> map = this.el;
            if (map != null) {
                map.clear();
            }
            this.c = false;
        }
    }

    private e() {
    }

    public static e a() {
        if (i == null) {
            i = new e();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        String str = "&ver=" + s.x + "&usr=" + com.baidu.location.h.b.a().c() + "&app=" + com.baidu.location.h.b.e + "&prod=" + com.baidu.location.h.b.f + "&cnloc=" + t.a().b();
        if (this.j == null) {
            this.j = new a();
        }
        if (s.b()) {
            return;
        }
        this.j.a(str, false);
    }

    private void f() {
        String str = r.a + "/config.dat";
        byte[] bytes = String.format(Locale.CHINA, "{\"ver\":\"%d\",\"gps\":\"%.1f|%.1f|%.1f|%.1f|%d|%d|%d|%d|%d|%d|%d\",\"up\":\"%.1f|%.1f|%.1f|%.1f\",\"wf\":\"%d|%.1f|%d|%.1f\",\"ab\":\"%.2f|%.2f|%d|%d\",\"gpc\":\"%d|%d|%d|%d|%d|%d\",\"zxd\":\"%.1f|%.1f|%d|%d|%d\",\"shak\":\"%d|%d|%.1f\",\"dmx\":%d}", Integer.valueOf(s.x), Float.valueOf(s.y), Float.valueOf(s.z), Float.valueOf(s.A), Float.valueOf(s.B), Integer.valueOf(s.C), Integer.valueOf(s.D), Integer.valueOf(s.E), Integer.valueOf(s.F), Integer.valueOf(s.G), Integer.valueOf(s.H), Integer.valueOf(s.I), Float.valueOf(s.J), Float.valueOf(s.K), Float.valueOf(s.L), Float.valueOf(s.M), Integer.valueOf(s.N), Float.valueOf(s.P), Integer.valueOf(s.Q), Float.valueOf(s.R), Float.valueOf(s.S), Float.valueOf(s.T), Integer.valueOf(s.U), Integer.valueOf(s.V), Integer.valueOf(s.aa ? 1 : 0), Integer.valueOf(s.ab ? 1 : 0), Integer.valueOf(s.ac), Integer.valueOf(s.ae), Long.valueOf(s.ak), Integer.valueOf(s.an), Float.valueOf(s.ar), Float.valueOf(s.as), Integer.valueOf(s.at), Integer.valueOf(s.au), Integer.valueOf(s.av), Integer.valueOf(s.ao), Integer.valueOf(s.ap), Float.valueOf(s.aq), Integer.valueOf(s.am)).getBytes();
        try {
            File file = new File(str);
            if (!file.exists()) {
                File file2 = new File(r.a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(0L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(2L);
            randomAccessFile2.writeInt(bytes.length);
            randomAccessFile2.write(bytes);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void g() {
        byte[] bArr;
        try {
            File file = new File(r.a + "/config.dat");
            if (!file.exists()) {
                File file2 = new File(r.a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(1L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
            randomAccessFile2.writeDouble(s.s);
            randomAccessFile2.writeDouble(s.t);
            randomAccessFile2.writeBoolean(s.w);
            if (s.w && (bArr = s.v) != null) {
                randomAccessFile2.write(bArr);
            }
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void h() {
        try {
            File file = new File(r.a + "/config.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(2L);
                    int i2 = randomAccessFile.readInt();
                    byte[] bArr = new byte[i2];
                    randomAccessFile.read(bArr, 0, i2);
                    a(new String(bArr));
                }
                randomAccessFile.seek(1L);
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
                    s.s = randomAccessFile.readDouble();
                    s.t = randomAccessFile.readDouble();
                    boolean z = randomAccessFile.readBoolean();
                    s.w = z;
                    if (z) {
                        byte[] bArr2 = new byte[625];
                        s.v = bArr2;
                        randomAccessFile.read(bArr2, 0, 625);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
        if (s.o) {
            String str = com.baidu.location.f.replaceFileName;
        }
    }

    private void i() {
        try {
            File file = new File(l);
            if (file.exists()) {
                return;
            }
            File file2 = new File(r.a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.createNewFile()) {
                file = null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(128);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private void j() {
        try {
            File file = new File(l);
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                int i2 = randomAccessFile.readInt();
                if (i2 > 3000) {
                    randomAccessFile.close();
                    o = 0;
                    i();
                    return;
                }
                int i3 = randomAccessFile.readInt();
                randomAccessFile.seek(128L);
                byte[] bArr = new byte[i2];
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        break;
                    }
                    randomAccessFile.seek((i2 * i4) + 128);
                    int i5 = randomAccessFile.readInt();
                    if (i5 > 0 && i5 < i2) {
                        randomAccessFile.read(bArr, 0, i5);
                        int i6 = i5 - 1;
                        if (bArr[i6] == 0) {
                            String str = new String(bArr, 0, i6);
                            com.baidu.location.h.b.a();
                            if (str.equals(com.baidu.location.h.b.e)) {
                                m = randomAccessFile.readInt();
                                o = i4;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i4++;
                }
                if (i4 == i3) {
                    o = i3;
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    public void b() {
        h();
    }

    public void c() {
    }

    public void d() {
        if (System.currentTimeMillis() - com.baidu.location.h.f.a().c() > this.k * 1000) {
            com.baidu.location.h.f.a().b(System.currentTimeMillis());
            com.baidu.location.g.a.a().postDelayed(new f(this), 1000L);
        }
    }

    private void a(int i2) {
        this.a = (i2 & 1) == 1;
        this.b = (i2 & 2) == 2;
        this.c = (i2 & 4) == 4;
        this.d = (i2 & 8) == 8;
        this.f = (i2 & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) == 65536;
        this.g = (i2 & 131072) == 131072;
        if ((i2 & 16) == 16) {
            this.e = false;
        }
    }

    private void b(int i2) {
        File file = new File(l);
        if (!file.exists()) {
            i();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            int i3 = randomAccessFile.readInt();
            int i4 = randomAccessFile.readInt();
            randomAccessFile.seek((i3 * o) + 128);
            byte[] bytes = (com.baidu.location.h.b.e + (char) 0).getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.writeInt(i2);
            if (i4 == o) {
                randomAccessFile.seek(8L);
                randomAccessFile.writeInt(i4 + 1);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        n = -1;
        if (str != null) {
            try {
                if (a(str)) {
                    f();
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ctr")) {
                    n = Integer.parseInt(jSONObject.getString("ctr"));
                }
            } catch (Exception unused2) {
            }
            try {
                j();
                int i2 = n;
                if (i2 != -1) {
                    b(i2);
                } else {
                    i2 = m;
                    if (i2 == -1) {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    a(i2);
                }
            } catch (Exception unused3) {
            }
        }
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z = (jSONObject.has("ipen") && jSONObject.getInt("ipen") == 0) ? false : true;
            int i2 = jSONObject.has("ipvt") ? jSONObject.getInt("ipvt") : 14400000;
            int i3 = jSONObject.has("ipvn") ? jSONObject.getInt("ipvn") : 10;
            SharedPreferences.Editor editorEdit = com.baidu.location.f.getServiceContext().getSharedPreferences("MapCoreServicePre", 0).edit();
            editorEdit.putBoolean("ipLocInfoUpload", z);
            editorEdit.putInt("ipValidTime", i2);
            editorEdit.putInt("ipLocInfoUploadTimesPerDay", i3);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            if (bArr.length < 640) {
                s.w = false;
                s.t = s.r + 0.025d;
                s.s = s.q - 0.025d;
            } else {
                s.w = true;
                s.s = Double.longBitsToDouble(((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (((long) bArr[0]) & 255));
                s.t = Double.longBitsToDouble((((long) bArr[8]) & 255) | ((((long) bArr[15]) & 255) << 56) | ((((long) bArr[14]) & 255) << 48) | ((((long) bArr[13]) & 255) << 40) | ((((long) bArr[12]) & 255) << 32) | ((((long) bArr[11]) & 255) << 24) | ((((long) bArr[10]) & 255) << 16) | ((((long) bArr[9]) & 255) << 8));
                s.v = new byte[625];
                for (int i2 = 0; i2 < 625; i2++) {
                    s.v[i2] = bArr[i2 + 16];
                }
            }
            g();
        } catch (Exception unused) {
        }
    }

    private boolean a(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ipconf")) {
                    try {
                        try {
                            a(jSONObject.getJSONObject("ipconf"));
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                }
                try {
                    if (jSONObject.has("is_check_Per")) {
                        try {
                            if (jSONObject.getInt("is_check_Per") > 0) {
                                s.ax = true;
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    int i2 = Integer.parseInt(jSONObject.getString("ver"));
                    if (i2 <= s.x) {
                        return false;
                    }
                    s.x = i2;
                    if (jSONObject.has("gps")) {
                        String[] strArrSplit = jSONObject.getString("gps").split("\\|");
                        if (strArrSplit.length > 10) {
                            String str2 = strArrSplit[0];
                            if (str2 != null && !str2.equals("")) {
                                s.y = Float.parseFloat(strArrSplit[0]);
                            }
                            String str3 = strArrSplit[1];
                            if (str3 != null && !str3.equals("")) {
                                s.z = Float.parseFloat(strArrSplit[1]);
                            }
                            String str4 = strArrSplit[2];
                            if (str4 != null && !str4.equals("")) {
                                s.A = Float.parseFloat(strArrSplit[2]);
                            }
                            String str5 = strArrSplit[3];
                            if (str5 != null && !str5.equals("")) {
                                s.B = Float.parseFloat(strArrSplit[3]);
                            }
                            String str6 = strArrSplit[4];
                            if (str6 != null && !str6.equals("")) {
                                s.C = Integer.parseInt(strArrSplit[4]);
                            }
                            String str7 = strArrSplit[5];
                            if (str7 != null && !str7.equals("")) {
                                s.D = Integer.parseInt(strArrSplit[5]);
                            }
                            String str8 = strArrSplit[6];
                            if (str8 != null && !str8.equals("")) {
                                s.E = Integer.parseInt(strArrSplit[6]);
                            }
                            String str9 = strArrSplit[7];
                            if (str9 != null && !str9.equals("")) {
                                s.F = Integer.parseInt(strArrSplit[7]);
                            }
                            String str10 = strArrSplit[8];
                            if (str10 != null && !str10.equals("")) {
                                s.G = Integer.parseInt(strArrSplit[8]);
                            }
                            String str11 = strArrSplit[9];
                            if (str11 != null && !str11.equals("")) {
                                s.H = Integer.parseInt(strArrSplit[9]);
                            }
                            String str12 = strArrSplit[10];
                            if (str12 != null && !str12.equals("")) {
                                s.I = Integer.parseInt(strArrSplit[10]);
                            }
                        }
                    }
                    if (jSONObject.has("up")) {
                        String[] strArrSplit2 = jSONObject.getString("up").split("\\|");
                        if (strArrSplit2.length > 3) {
                            String str13 = strArrSplit2[0];
                            if (str13 != null && !str13.equals("")) {
                                s.J = Float.parseFloat(strArrSplit2[0]);
                            }
                            String str14 = strArrSplit2[1];
                            if (str14 != null && !str14.equals("")) {
                                s.K = Float.parseFloat(strArrSplit2[1]);
                            }
                            String str15 = strArrSplit2[2];
                            if (str15 != null && !str15.equals("")) {
                                s.L = Float.parseFloat(strArrSplit2[2]);
                            }
                            String str16 = strArrSplit2[3];
                            if (str16 != null && !str16.equals("")) {
                                s.M = Float.parseFloat(strArrSplit2[3]);
                            }
                        }
                    }
                    if (jSONObject.has("wf")) {
                        String[] strArrSplit3 = jSONObject.getString("wf").split("\\|");
                        if (strArrSplit3.length > 3) {
                            String str17 = strArrSplit3[0];
                            if (str17 != null && !str17.equals("")) {
                                s.N = Integer.parseInt(strArrSplit3[0]);
                            }
                            String str18 = strArrSplit3[1];
                            if (str18 != null && !str18.equals("")) {
                                s.P = Float.parseFloat(strArrSplit3[1]);
                            }
                            String str19 = strArrSplit3[2];
                            if (str19 != null && !str19.equals("")) {
                                s.Q = Integer.parseInt(strArrSplit3[2]);
                            }
                            String str20 = strArrSplit3[3];
                            if (str20 != null && !str20.equals("")) {
                                s.R = Float.parseFloat(strArrSplit3[3]);
                            }
                        }
                    }
                    if (jSONObject.has("ab")) {
                        String[] strArrSplit4 = jSONObject.getString("ab").split("\\|");
                        if (strArrSplit4.length > 3) {
                            String str21 = strArrSplit4[0];
                            if (str21 != null && !str21.equals("")) {
                                s.S = Float.parseFloat(strArrSplit4[0]);
                            }
                            String str22 = strArrSplit4[1];
                            if (str22 != null && !str22.equals("")) {
                                s.T = Float.parseFloat(strArrSplit4[1]);
                            }
                            String str23 = strArrSplit4[2];
                            if (str23 != null && !str23.equals("")) {
                                s.U = Integer.parseInt(strArrSplit4[2]);
                            }
                            String str24 = strArrSplit4[3];
                            if (str24 != null && !str24.equals("")) {
                                s.V = Integer.parseInt(strArrSplit4[3]);
                            }
                        }
                    }
                    if (jSONObject.has("zxd")) {
                        String[] strArrSplit5 = jSONObject.getString("zxd").split("\\|");
                        if (strArrSplit5.length > 4) {
                            String str25 = strArrSplit5[0];
                            if (str25 != null && !str25.equals("")) {
                                s.ar = Float.parseFloat(strArrSplit5[0]);
                            }
                            String str26 = strArrSplit5[1];
                            if (str26 != null && !str26.equals("")) {
                                s.as = Float.parseFloat(strArrSplit5[1]);
                            }
                            String str27 = strArrSplit5[2];
                            if (str27 != null && !str27.equals("")) {
                                s.at = Integer.parseInt(strArrSplit5[2]);
                            }
                            String str28 = strArrSplit5[3];
                            if (str28 != null && !str28.equals("")) {
                                s.au = Integer.parseInt(strArrSplit5[3]);
                            }
                            String str29 = strArrSplit5[4];
                            if (str29 != null && !str29.equals("")) {
                                s.av = Integer.parseInt(strArrSplit5[4]);
                            }
                        }
                    }
                    if (jSONObject.has("gpc")) {
                        String[] strArrSplit6 = jSONObject.getString("gpc").split("\\|");
                        if (strArrSplit6.length > 5) {
                            String str30 = strArrSplit6[0];
                            if (str30 != null && !str30.equals("")) {
                                if (Integer.parseInt(strArrSplit6[0]) > 0) {
                                    s.aa = true;
                                } else {
                                    s.aa = false;
                                }
                            }
                            String str31 = strArrSplit6[1];
                            if (str31 != null && !str31.equals("")) {
                                if (Integer.parseInt(strArrSplit6[1]) > 0) {
                                    s.ab = true;
                                } else {
                                    s.ab = false;
                                }
                            }
                            String str32 = strArrSplit6[2];
                            if (str32 != null && !str32.equals("")) {
                                s.ac = Integer.parseInt(strArrSplit6[2]);
                            }
                            String str33 = strArrSplit6[3];
                            if (str33 != null && !str33.equals("")) {
                                s.ae = Integer.parseInt(strArrSplit6[3]);
                            }
                            String str34 = strArrSplit6[4];
                            if (str34 != null && !str34.equals("")) {
                                int i3 = Integer.parseInt(strArrSplit6[4]);
                                if (i3 > 0) {
                                    long j = i3;
                                    s.ak = j;
                                    long j2 = j * 60000;
                                    s.ag = j2;
                                    s.al = j2 >> 2;
                                } else {
                                    s.o = false;
                                }
                            }
                            String str35 = strArrSplit6[5];
                            if (str35 != null && !str35.equals("")) {
                                s.an = Integer.parseInt(strArrSplit6[5]);
                            }
                        }
                    }
                    if (jSONObject.has("shak")) {
                        String[] strArrSplit7 = jSONObject.getString("shak").split("\\|");
                        if (strArrSplit7.length > 2) {
                            String str36 = strArrSplit7[0];
                            if (str36 != null && !str36.equals("")) {
                                s.ao = Integer.parseInt(strArrSplit7[0]);
                            }
                            String str37 = strArrSplit7[1];
                            if (str37 != null && !str37.equals("")) {
                                s.ap = Integer.parseInt(strArrSplit7[1]);
                            }
                            String str38 = strArrSplit7[2];
                            if (str38 != null && !str38.equals("")) {
                                s.aq = Float.parseFloat(strArrSplit7[2]);
                            }
                        }
                    }
                    if (jSONObject.has("dmx")) {
                        s.am = jSONObject.getInt("dmx");
                    }
                    return true;
                } catch (Exception unused4) {
                    return false;
                }
            } catch (Exception unused5) {
            }
        }
        return false;
    }
}
