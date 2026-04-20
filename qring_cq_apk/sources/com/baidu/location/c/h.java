package com.baidu.location.c;

import android.net.wifi.WifiConfiguration;
import android.os.Handler;
import android.util.Base64;
import com.baidu.location.Jni;
import com.baidu.location.b.al;
import com.baidu.location.h.s;
import com.bumptech.glide.load.Key;
import com.google.firebase.messaging.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static Object a = new Object();
    private static h b;
    private Handler c = null;
    private String d = null;
    private int e = 24;
    private a f = null;
    private long g = 0;

    public class a extends com.baidu.location.h.h {
        private boolean b = false;
        private int c = 0;
        private JSONArray d = null;
        private JSONArray e = null;

        public a() {
            this.el = new HashMap();
        }

        @Override // com.baidu.location.h.h
        public void a(boolean z) {
            JSONObject jSONObject;
            boolean z2;
            if (z && this.ej != null) {
                try {
                    jSONObject = new JSONObject(this.ej);
                    z2 = true;
                } catch (Exception unused) {
                    jSONObject = null;
                    z2 = false;
                }
                if (z2 && jSONObject != null) {
                    try {
                        jSONObject.put("tt", System.currentTimeMillis());
                        jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, this.e);
                        try {
                            File file = new File(h.this.d, "wcnf.dat");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                            bufferedWriter.write(new String(Base64.encode(jSONObject.toString().getBytes(), 0), Key.STRING_CHARSET_NAME));
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            this.b = false;
        }

        @Override // com.baidu.location.h.h
        public void b() {
            this.eh = s.d();
            this.el.clear();
            this.el.put("qt", "cltrw");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, this.d);
                jSONObject.put("frt", this.c);
            } catch (Exception e) {
                e.printStackTrace();
            }
            String strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            this.el.put("cltr[0]", "" + strEncodeOfflineLocationUpdateRequest);
            this.el.put("cfg", 1);
            this.el.put("info", Jni.encode(com.baidu.location.h.b.a().d()));
            this.el.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }

        public void a(boolean z, JSONArray jSONArray, JSONArray jSONArray2) {
            if (this.b) {
                return;
            }
            this.b = true;
            if (z) {
                this.c = 1;
            } else {
                this.c = 0;
            }
            this.d = jSONArray;
            this.e = jSONArray2;
            ExecutorService executorServiceC = al.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, s.d());
            } else {
                e(s.d());
            }
        }
    }

    public class b {
        public String a;
        public int b;

        public b(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }

    public static h a() {
        h hVar;
        synchronized (a) {
            try {
                if (b == null) {
                    b = new h();
                }
                hVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5 A[Catch: Exception -> 0x00dd, TryCatch #0 {Exception -> 0x00dd, blocks: (B:4:0x0010, B:52:0x00e5, B:53:0x00eb, B:55:0x00fb, B:58:0x010d, B:60:0x0113, B:61:0x0121, B:63:0x0127, B:88:0x01c0, B:66:0x0149, B:68:0x014f, B:70:0x0156, B:72:0x015c, B:73:0x0162, B:75:0x0168, B:77:0x0188, B:80:0x0198, B:81:0x019d, B:46:0x00d9), top: B:92:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb A[Catch: Exception -> 0x00dd, TryCatch #0 {Exception -> 0x00dd, blocks: (B:4:0x0010, B:52:0x00e5, B:53:0x00eb, B:55:0x00fb, B:58:0x010d, B:60:0x0113, B:61:0x0121, B:63:0x0127, B:88:0x01c0, B:66:0x0149, B:68:0x014f, B:70:0x0156, B:72:0x015c, B:73:0x0162, B:75:0x0168, B:77:0x0188, B:80:0x0198, B:81:0x019d, B:46:0x00d9), top: B:92:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01be A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.c.h.d():void");
    }

    public void c() {
        Handler handler;
        if (System.currentTimeMillis() - this.g <= 3600000 || (handler = this.c) == null) {
            return;
        }
        handler.sendEmptyMessage(1);
        this.g = System.currentTimeMillis();
    }

    private List<b> a(List<WifiConfiguration> list) {
        int iIntValue;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (WifiConfiguration wifiConfiguration : list) {
            String str = wifiConfiguration.SSID;
            try {
                iIntValue = ((Integer) s.b(wifiConfiguration, "numAssociation")).intValue();
            } catch (Throwable unused) {
                iIntValue = 0;
            }
            if (iIntValue > 0 && str != null) {
                arrayList.add(new b(str, iIntValue));
            }
        }
        return arrayList;
    }

    public void b() {
        if (this.c == null) {
            this.c = new i(this);
        }
        this.d = s.f();
    }

    private void a(boolean z, JSONArray jSONArray, JSONArray jSONArray2) {
        if (this.f == null) {
            this.f = new a();
        }
        if (s.b()) {
            return;
        }
        this.f.a(z, jSONArray, jSONArray2);
    }
}
