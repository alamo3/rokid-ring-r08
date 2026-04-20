package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class LBSAuthManager {
    public static Context f = null;
    public static String g = null;
    public static int h = -1;
    public static String i;
    public static String j;
    public static p k;
    public static int l;
    public static LBSAuthManager n;
    public byte[] d;
    public static Hashtable m = new Hashtable();
    public static String o = "";
    public static String p = "";
    public static String q = "";
    public static boolean r = false;
    public static String s = null;
    public e a = null;
    public g b = null;
    public boolean c = false;
    public final Handler e = new l(this, Looper.getMainLooper());

    private LBSAuthManager(Context context) {
        f = context;
        p pVar = k;
        if (pVar != null && !pVar.isAlive()) {
            k = null;
        }
        b.b("BaiduApiAuth SDK Version:1.0.28");
        h();
    }

    private int a(String str) {
        JSONObject jSONObject;
        int i2 = -1;
        try {
            jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            i2 = jSONObject.getInt("status");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (jSONObject.has("current") && i2 == 0) {
            long j2 = jSONObject.getLong("current");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ((jCurrentTimeMillis - j2) / 3600000.0d >= 24.0d) {
                i2 = 601;
            } else if (this.c) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                if (!simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)).equals(simpleDateFormat.format(Long.valueOf(j2)))) {
                    i2 = 601;
                }
            }
            return i2;
        }
        if (jSONObject.has("current") && i2 == 602) {
            if ((System.currentTimeMillis() - jSONObject.getLong("current")) / 1000 > 180.0d) {
                return BDLocation.TYPE_HD_LOCATION;
            }
        }
        return i2;
    }

    public static LBSAuthManager getInstance(Context context) {
        if (n == null) {
            synchronized (LBSAuthManager.class) {
                try {
                    if (n == null) {
                        n = new LBSAuthManager(context);
                    }
                } finally {
                }
            }
        } else if (context != null) {
            f = context;
        } else if (b.a) {
            b.c("input context is null");
            new RuntimeException("here").printStackTrace();
        }
        return n;
    }

    private void h() {
        synchronized (LBSAuthManager.class) {
            if (k == null) {
                p pVar = new p("auth");
                k = pVar;
                pVar.start();
                while (k.a == null) {
                    try {
                        b.a("wait for create auth thread.");
                        Thread.sleep(3L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    private String i() {
        try {
            JSONObject jSONObject = new JSONObject(j());
            return !jSONObject.has("extend") ? "" : jSONObject.getString("extend");
        } catch (JSONException unused) {
            return "";
        }
    }

    private String j() {
        return f.getSharedPreferences("authStatus_" + a(f), 0).getString("status", "{\"status\":601}");
    }

    public int authenticate(boolean z, String str, Hashtable<String, String> hashtable, LBSAuthManagerListener lBSAuthManagerListener) {
        synchronized (LBSAuthManager.class) {
            boolean z2 = false;
            if (hashtable != null) {
                try {
                    String str2 = hashtable.get("zero_auth");
                    if (str2 != null && Integer.valueOf(str2).intValue() == 1) {
                        z2 = true;
                    }
                } finally {
                }
            }
            this.c = z2;
            String str3 = System.currentTimeMillis() + "";
            if (lBSAuthManagerListener != null) {
                m.put(str3, lBSAuthManagerListener);
            }
            String strA = a(f, str3);
            if (strA != null && !strA.equals("")) {
                l++;
                b.a(" mAuthCounter  ++ = " + l);
                String strJ = j();
                b.a("getAuthMessage from cache:" + strJ);
                int iA = a(strJ);
                if (iA == 601) {
                    try {
                        c(new JSONObject().put("status", BDLocation.TYPE_BMS_HD_LOCATION).toString());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                h();
                p pVar = k;
                if (pVar != null && pVar.a != null) {
                    b.a("mThreadLooper.mHandler = " + k.a);
                    k.a.post(new m(this, iA, z, str3, str, hashtable));
                    return iA;
                }
                return -1;
            }
            return LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH;
        }
    }

    public String decodeAESMessage(String str) {
        byte[] bArr;
        if (str != null && str.length() > 0 && (bArr = this.d) != null && bArr.length > 0) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                byte[] bArrA = c.a(str.getBytes(charset));
                byte[] bArr2 = this.d;
                return new String(a.a(bArr2, bArr2, bArrA), charset);
            } catch (Exception e) {
                Log.e("LBSAuthManager", "decodeAESMessage", e);
            }
        }
        return null;
    }

    public String getCUID() {
        if (!TextUtils.isEmpty(s)) {
            return s;
        }
        String string = "";
        if (f == null) {
            return "";
        }
        try {
            b.a("mIsPrivacyMode " + r);
            if (r) {
                string = com.baidu.android.bbalbs.common.util.c.a(f);
                s = string;
                b.a("getCUID: " + string);
            } else {
                SharedPreferences sharedPreferences = f.getSharedPreferences("Map_Privacy", 0);
                if (sharedPreferences.contains("cuid")) {
                    string = sharedPreferences.getString("cuid", "");
                } else {
                    string = q.a(UUID.randomUUID().toString().getBytes(), true) + "|MAPSDK001";
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("cuid", string);
                    editorEdit.apply();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return string;
    }

    public String getKey() {
        Context context = f;
        if (context == null) {
            return "";
        }
        try {
            return getPublicKey(context);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    public String getMCode() {
        Context context = f;
        return context == null ? "" : d.a(context);
    }

    public boolean getPrivacyMode() {
        return r;
    }

    public String getPublicKey(Context context) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(o)) {
            return o;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.baidu.lbsapi.API_KEY");
    }

    public void setAndroidId(String str) {
        if (f == null || TextUtils.isEmpty(str)) {
            return;
        }
        p = str;
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        i = str;
        j = str2;
    }

    public void setKey(String str) {
        if (f == null || TextUtils.isEmpty(str)) {
            return;
        }
        o = str;
    }

    public void setPackageName(String str) {
        q = str;
    }

    public void setPrivacyMode(boolean z) {
        Context context = f;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (z) {
            editorEdit.putBoolean("privacyMode", z);
            editorEdit.apply();
        } else {
            z = sharedPreferences.getBoolean("privacyMode", false);
        }
        r = z;
    }

    public void setProxy(String str, int i2) {
        g = str;
        h = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035 A[PHI: r0 r6
  0x0035: PHI (r0v6 java.lang.String) = (r0v0 java.lang.String), (r0v0 java.lang.String), (r0v12 java.lang.String) binds: [B:36:0x0076, B:42:0x0083, B:7:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r6v10 java.io.FileInputStream) = (r6v8 java.io.FileInputStream), (r6v9 java.io.FileInputStream), (r6v13 java.io.FileInputStream) binds: [B:36:0x0076, B:42:0x0083, B:7:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(int r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            java.lang.String r3 = "/proc/"
            r2.append(r3)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            r2.append(r6)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            java.lang.String r6 = "/cmdline"
            r2.append(r6)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56 java.io.FileNotFoundException -> L59
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L4a java.io.FileNotFoundException -> L4d
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L4a java.io.FileNotFoundException -> L4d
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L41 java.io.FileNotFoundException -> L43
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L41 java.io.FileNotFoundException -> L43
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L6c java.io.FileNotFoundException -> L79
            r2.close()
            r1.close()
        L35:
            r6.close()
            goto L86
        L3a:
            r0 = move-exception
            goto L5c
        L3c:
            r2 = move-exception
            r4 = r2
            r2 = r0
            r0 = r4
            goto L5c
        L41:
            r2 = r0
            goto L6c
        L43:
            r2 = r0
            goto L79
        L45:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
            goto L5c
        L4a:
            r1 = r0
        L4b:
            r2 = r1
            goto L6c
        L4d:
            r1 = r0
        L4e:
            r2 = r1
            goto L79
        L50:
            r6 = move-exception
            r1 = r0
            r2 = r1
            r0 = r6
            r6 = r2
            goto L5c
        L56:
            r6 = r0
            r1 = r6
            goto L4b
        L59:
            r6 = r0
            r1 = r6
            goto L4e
        L5c:
            if (r2 == 0) goto L61
            r2.close()
        L61:
            if (r1 == 0) goto L66
            r1.close()
        L66:
            if (r6 == 0) goto L6b
            r6.close()
        L6b:
            throw r0
        L6c:
            if (r2 == 0) goto L71
            r2.close()
        L71:
            if (r1 == 0) goto L76
            r1.close()
        L76:
            if (r6 == 0) goto L86
            goto L35
        L79:
            if (r2 == 0) goto L7e
            r2.close()
        L7e:
            if (r1 == 0) goto L83
            r1.close()
        L83:
            if (r6 == 0) goto L86
            goto L35
        L86:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.LBSAuthManager.a(int):java.lang.String");
    }

    private void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        if (jSONObject.has("ck")) {
            jSONObject.remove("ck");
        }
        if (jSONObject.has("en")) {
            jSONObject.remove("en");
        }
    }

    private void c(String str) {
        f.getSharedPreferences("authStatus_" + a(f), 0).edit().putString("status", str).apply();
    }

    private String a(Context context) throws Throwable {
        String strA;
        try {
            strA = a(Process.myPid());
        } catch (IOException unused) {
            strA = null;
        }
        return strA != null ? strA : f.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        String string;
        String strA = a(f, str);
        try {
            JSONObject jSONObject = new JSONObject(j());
            if (!jSONObject.has("ak")) {
                return true;
            }
            string = jSONObject.getString("ak");
        } catch (JSONException e) {
            e.printStackTrace();
            string = "";
        }
        return (strA == null || string == null || strA.equals(string)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: NameNotFoundException -> 0x0046, TRY_LEAVE, TryCatch #0 {NameNotFoundException -> 0x0046, blocks: (B:14:0x003f, B:18:0x0048, B:20:0x0052), top: B:27:0x003f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(android.content.Context r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"
            java.lang.String r1 = ""
            java.lang.String r2 = com.baidu.lbsapi.auth.LBSAuthManager.o
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lf
            java.lang.String r6 = com.baidu.lbsapi.auth.LBSAuthManager.o
            return r6
        Lf:
            java.lang.String r2 = r6.getPackageName()
            r3 = 101(0x65, float:1.42E-43)
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            r4 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r6 = r6.getApplicationInfo(r2, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            android.os.Bundle r6 = r6.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            if (r6 != 0) goto L37
            java.util.Hashtable r6 = com.baidu.lbsapi.auth.LBSAuthManager.m     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            java.lang.Object r6 = r6.get(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            com.baidu.lbsapi.auth.LBSAuthManagerListener r6 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r6     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            if (r6 == 0) goto L6c
            java.lang.String r2 = "AndroidManifest.xml的application中没有meta-data标签"
            java.lang.String r2 = com.baidu.lbsapi.auth.ErrorMessage.a(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            r6.onAuthResult(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            goto L6c
        L37:
            java.lang.String r2 = "com.baidu.lbsapi.API_KEY"
            java.lang.String r6 = r6.getString(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            if (r6 == 0) goto L48
            boolean r1 = r6.equals(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L46
            if (r1 == 0) goto L59
            goto L48
        L46:
            r1 = r6
            goto L5b
        L48:
            java.util.Hashtable r1 = com.baidu.lbsapi.auth.LBSAuthManager.m     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L46
            java.lang.Object r1 = r1.get(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L46
            com.baidu.lbsapi.auth.LBSAuthManagerListener r1 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r1     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L46
            if (r1 == 0) goto L59
            java.lang.String r2 = com.baidu.lbsapi.auth.ErrorMessage.a(r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L46
            r1.onAuthResult(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L46
        L59:
            r1 = r6
            goto L6c
        L5b:
            java.util.Hashtable r6 = com.baidu.lbsapi.auth.LBSAuthManager.m
            java.lang.Object r6 = r6.get(r7)
            com.baidu.lbsapi.auth.LBSAuthManagerListener r6 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r6
            if (r6 == 0) goto L6c
            java.lang.String r7 = com.baidu.lbsapi.auth.ErrorMessage.a(r3, r0)
            r6.onAuthResult(r3, r7)
        L6c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.LBSAuthManager.a(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str, String str2) {
        p pVar;
        if (str == null) {
            try {
                str = j();
            } catch (Throwable th) {
                throw th;
            }
        }
        Message messageObtainMessage = this.e.obtainMessage();
        int i2 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            if (!jSONObject.has("current")) {
                jSONObject.put("current", System.currentTimeMillis());
            }
            c(jSONObject.toString());
            if (jSONObject.has("current")) {
                jSONObject.remove("current");
            }
            i2 = jSONObject.getInt("status");
            messageObtainMessage.what = i2;
            messageObtainMessage.obj = jSONObject;
            Bundle bundle = new Bundle();
            bundle.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle);
            this.e.sendMessage(messageObtainMessage);
        } catch (JSONException e) {
            e.printStackTrace();
            messageObtainMessage.what = i2;
            messageObtainMessage.obj = new JSONObject();
            Bundle bundle2 = new Bundle();
            bundle2.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle2);
            this.e.sendMessage(messageObtainMessage);
        }
        p pVar2 = k;
        if (pVar2 != null) {
            pVar2.c();
        }
        l--;
        b.a("httpRequest called mAuthCounter-- = " + l);
        if (l == 0 && (pVar = k) != null) {
            pVar.a();
            k = null;
        }
    }

    private void a(HashMap<String, String> map, String str, String str2) {
        if (map == null || map.size() <= 0 || str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        try {
            String strA = r.a(str2);
            if (strA == null || strA.length() <= 0) {
                map.put(str, str2);
            } else {
                map.put(str, strA);
            }
        } catch (Exception e) {
            map.put(str, str2);
            Log.e("LBSAuthManager", "encodeAuthParam", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("en")) {
            return;
        }
        if (jSONObject.optInt("en", 0) == 0) {
            if (jSONObject.optString("ck").length() > 0) {
                this.d = c.a(jSONObject.optString("ck").getBytes(StandardCharsets.UTF_8));
            }
        } else {
            a(jSONObject, "ak");
            a(jSONObject, "ck");
            a(jSONObject, "sk");
            a(jSONObject, "uid");
            b(jSONObject);
        }
    }

    private void a(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.length() <= 0 || str == null || str.length() <= 0 || !jSONObject.has(str)) {
            return;
        }
        try {
            byte[] bArrB = r.b(jSONObject.optString(str));
            if (bArrB != null && bArrB.length > 0) {
                jSONObject.put(str, new String(bArrB, StandardCharsets.UTF_8));
                if ("ck".equals(str)) {
                    this.d = bArrB;
                    return;
                }
                return;
            }
            jSONObject.put(str, "");
            jSONObject.put("decode_status", -1);
        } catch (Exception e) {
            Log.e("LBSAuthManager", " decodeAuthResult ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str, Hashtable<String, String> hashtable, String str2, String str3, int i2, String str4, String str5) {
        String strA;
        String strA2 = a(f, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        r.a();
        map.put("pk", r.b() != null ? r.b() : "");
        map.put(ImagesContract.URL, "https://api.map.baidu.com/sdkcs/verify");
        b.a("url:https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        a(map, "ak", strA2);
        b.a("ak:" + map.get("ak"));
        a(map, "mcode", d.a(f));
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry<String, String> entry : hashtable.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    map.put(key, value);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(p) ? getCUID() : s;
        b.a("cuid:" + s);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", f.getPackageName());
        map.put("version", "1.0.28");
        map.put("macaddr", "");
        try {
            strA = d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (TextUtils.isEmpty(strA)) {
            map.put("language", "");
        } else {
            map.put("language", strA);
        }
        if (z) {
            map.put("force", z ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strI = i();
        if (!TextUtils.isEmpty(strI)) {
            map.put("extend", strI);
        }
        e eVar = new e(f);
        this.a = eVar;
        eVar.a(map, str3, i2, str4, str5, new n(this, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str, Hashtable<String, String> hashtable, String[] strArr, String str2, String str3, int i2, String str4, String str5) {
        String strA;
        String strA2 = a(f, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        r.a();
        map.put("pk", r.b() != null ? r.b() : "");
        map.put(ImagesContract.URL, "https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        a(map, "ak", strA2);
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry<String, String> entry : hashtable.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    map.put(key, value);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(p) ? getCUID() : s;
        b.a("sendAuthRequests : cuid: " + cuid);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", f.getPackageName());
        map.put("version", "1.0.28");
        map.put("macaddr", "");
        try {
            strA = d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (TextUtils.isEmpty(strA)) {
            map.put("language", "");
        } else {
            map.put("language", strA);
        }
        if (z) {
            map.put("force", z ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strI = i();
        if (!TextUtils.isEmpty(strI)) {
            map.put("extend", strI);
        }
        String[] strArr2 = new String[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String strA3 = r.a(strArr[i3]);
            if (strA3 == null || strA3.length() <= 0) {
                strArr2[i3] = strArr[i3];
            } else {
                strArr2[i3] = strA3;
            }
        }
        g gVar = new g(f);
        this.b = gVar;
        gVar.a(map, strArr2, str3, i2, str4, str5, new o(this, str2));
    }
}
