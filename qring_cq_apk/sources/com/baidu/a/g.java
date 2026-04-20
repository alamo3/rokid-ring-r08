package com.baidu.a;

import com.baidu.location.LocationConst;
import com.bumptech.glide.load.Key;
import com.google.firebase.messaging.Constants;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class g {
    public static volatile g q = null;
    public static boolean r = true;
    public static c s;
    public String b;
    public String d;
    public int n;
    public int o;
    public String a = "180.76.76.200";
    public String c = "[240c:4006::6666]";
    public boolean e = true;
    public long f = 0;
    public final Object i = new Object();
    public ArrayList j = new ArrayList();
    public String k = "";
    public String l = "";
    public boolean m = false;
    public int p = 10;
    public final Object h = new Object();
    public final HashSet g = new HashSet();

    public interface a {
        void a(int i, d dVar, Map<String, e> map, String str);
    }

    public class b implements Runnable {
        public String a;
        public d b;
        public a c;
        public boolean d = false;
        public boolean e = false;

        public b(String str, d dVar, a aVar) {
            this.a = str;
            this.b = dVar;
            this.c = aVar;
        }

        private String a(String str, int i) {
            if (str == null || i >= 3) {
                return null;
            }
            this.e = true;
            j.a("Using IDCServerIP(%s)", str);
            return str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            a();
            if (this.d) {
                j.a("Retry for %s(%s).", this.b.toString(), this.a);
                a();
            }
            synchronized (g.this.h) {
                try {
                    if (!this.b.equals(d.TAG_OF_HOSTS)) {
                        for (String str : this.a.split(",")) {
                            g.this.g.remove(str);
                        }
                    }
                } finally {
                }
            }
            synchronized (g.this.i) {
                try {
                    if (this.b.equals(d.DNLIST_HOSTS)) {
                        for (String str2 : this.a.split(",")) {
                            g.this.j.remove(str2);
                        }
                    }
                } finally {
                }
            }
        }

        private String a(String str, d dVar) {
            String strA;
            String str2;
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + 300 + g.this.f;
            String strA2 = g.this.a(str, jCurrentTimeMillis);
            if (strA2 == null) {
                return null;
            }
            if (com.baidu.a.c.b()) {
                strA = a(g.this.b, g.this.n);
                if (strA == null) {
                    strA = g.this.a;
                    this.e = false;
                    j.a("Using BGPServerIp(%s)", g.this.a);
                }
                str2 = com.baidu.a.c.c() ? "dual_stack" : "ipv4";
            } else {
                if (!com.baidu.a.c.c()) {
                    return null;
                }
                strA = a(g.this.d, g.this.o);
                if (strA == null) {
                    strA = g.this.c;
                    this.e = false;
                    j.a("Using BGPServerIp(%s)", g.this.c);
                }
                str2 = "ipv6";
            }
            String str3 = str2;
            String str4 = strA;
            String str5 = dVar.equals(d.TAG_OF_HOSTS) ? String.format("%s/v4/resolve?account_id=%s&tag=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true&type=%s", str4, g.this.k, str, strA2, Long.valueOf(jCurrentTimeMillis), "1.3", "android", str3) : String.format("%s/v4/resolve?account_id=%s&dn=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true&type=%s", str4, g.this.k, str, strA2, Long.valueOf(jCurrentTimeMillis), "1.3", "android", str3);
            return g.this.e ? String.format("https://%s", str5) : String.format("http://%s", str5);
        }

        private void a() {
            String strA = a(this.a, this.b);
            j.a("Request url is :%s", strA);
            if (strA != null) {
                a(strA);
            } else {
                this.c.a(-1, this.b, null, this.a);
                j.a("Httpdns request failed for  %s(%s), get url error", this.b.toString(), this.a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0196 A[PHI: r1 r5
  0x0196: PHI (r1v8 java.net.HttpURLConnection) = (r1v23 java.net.HttpURLConnection), (r1v24 java.net.HttpURLConnection), (r1v25 java.net.HttpURLConnection) binds: [B:61:0x0194, B:67:0x01c9, B:69:0x01f4] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r5v7 java.lang.Boolean) = (r5v4 java.lang.Boolean), (r5v5 java.lang.Boolean), (r5v8 java.lang.Boolean) binds: [B:61:0x0194, B:67:0x01c9, B:69:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v28 */
        /* JADX WARN: Type inference failed for: r1v29 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r5v26, types: [com.baidu.a.g] */
        /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void a(java.lang.String r12) {
            /*
                Method dump skipped, instruction units count: 571
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.a.g.b.a(java.lang.String):void");
        }
    }

    public class c implements HostnameVerifier {
        private c() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify("httpdns.baidubce.com", sSLSession);
        }
    }

    public enum d {
        DNLIST_HOSTS,
        TAG_OF_HOSTS
    }

    public class e {
        public final ArrayList a;
        public final ArrayList b;
        public final long c;

        public e(ArrayList<String> arrayList, ArrayList<String> arrayList2, long j) {
            this.a = arrayList;
            this.b = arrayList2;
            this.c = j;
        }

        public ArrayList<String> a() {
            return this.a;
        }

        public ArrayList<String> b() {
            return this.b;
        }

        public long c() {
            return this.c;
        }
    }

    private g() {
        s = new c();
    }

    public int d() {
        return this.p;
    }

    private long a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        long j;
        if (jSONObject != null) {
            try {
                j = jSONObject.getLong("ttl");
            } catch (JSONException e2) {
                e2.printStackTrace();
                j.a("Httpdns request failed, host(%s), response has no ttl, will use defaults ttl(60s)", str);
                return -1L;
            }
        } else {
            j = -1;
        }
        long j2 = jSONObject2 != null ? jSONObject2.getLong("ttl") : -1L;
        if (j > 0 && j2 > 0) {
            return j < j2 ? j : j2;
        }
        if (j > 0) {
            return j;
        }
        if (j2 > 0) {
            return j2;
        }
        return -1L;
    }

    private String b(String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString("msg");
        } catch (JSONException e2) {
            e2.printStackTrace();
            j.a("Httpdns request failed, host(%s), response has no msg in %s ", str2, str);
            return null;
        }
    }

    public ArrayList c() {
        return this.j;
    }

    public String e() {
        return !r ? this.l : com.baidu.a.d.g(this.l);
    }

    public boolean f() {
        return this.m;
    }

    public static g a() {
        if (q == null) {
            synchronized (g.class) {
                try {
                    if (q == null) {
                        q = new g();
                    }
                } finally {
                }
            }
        }
        return q;
    }

    public void c(String str) {
        this.k = str;
    }

    public void d(String str) {
        String strF = com.baidu.a.d.f(str);
        this.l = strF;
        if (strF == null) {
            this.l = str;
            r = false;
        }
    }

    public void b() {
        this.n = 0;
        this.o = 0;
        this.b = null;
        this.d = null;
    }

    public void b(boolean z) {
        this.m = z;
    }

    public static boolean b(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(InputStream inputStream, HttpURLConnection httpURLConnection) {
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (contentEncoding != null) {
            try {
                if (contentEncoding.contains("gzip")) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int contentLength = httpURLConnection.getContentLength();
                    if (contentLength <= 0) {
                        contentLength = EqConstants.CodeIndex.REALTIME_EQ_2;
                        byte[] bArr = new byte[EqConstants.CodeIndex.REALTIME_EQ_2];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (-1 == i) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } else {
                        byte[] bArr2 = new byte[contentLength];
                        inputStream.read(bArr2);
                        byteArrayOutputStream.write(bArr2, 0, contentLength);
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    return a(byteArrayOutputStream.toByteArray(), contentLength);
                }
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                return null;
            } catch (IOException e3) {
                e3.printStackTrace();
                return null;
            }
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Key.STRING_CHARSET_NAME));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, long j) {
        return com.baidu.a.d.e(String.format("%s-%s-%d", str, e(), Long.valueOf(j)));
    }

    private String a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr), i);
            do {
                int i2 = gZIPInputStream.read(bArr2, 0, i);
                byteArrayOutputStream.write(bArr2, 0, i2);
                if (i2 == -1) {
                    break;
                }
            } while (!b(byteArrayOutputStream.toString()));
            gZIPInputStream.close();
            return byteArrayOutputStream.toString();
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private ArrayList<String> a(String str, String str2, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ip");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            j.a("Httpdns request warning, host(%s), response has no ip field in %s", str2, str);
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (strOptString == null || strOptString.isEmpty()) {
                j.a("Httpdns request warning, host(%s), response of data get ip error in %s", str2, str);
            } else if (com.baidu.a.d.a(strOptString) || com.baidu.a.d.b(strOptString)) {
                arrayList.add(strOptString);
            } else {
                j.a("Httpdns request warning, host(%s), response of data get invalid ip(%s) in %s", str2, strOptString, str);
            }
        }
        return arrayList;
    }

    public Map a(String str, String str2) {
        ArrayList<String> arrayListA;
        ArrayList<String> arrayListA2;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("serverip")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("serverip");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ipv4");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    this.b = jSONArrayOptJSONArray.optString(0);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ipv6");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    this.d = "[" + jSONArrayOptJSONArray2.optString(0) + "]";
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            if (jSONObjectOptJSONObject2 == null) {
                j.a("Httpdns request failed, hostsOrTag(%s), response has empty data", str2);
                return null;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("ipv4");
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("ipv6");
                long jA = a(next, jSONObjectOptJSONObject4, jSONObjectOptJSONObject5);
                if (jA >= 0) {
                    String strB = b("ipv4Obj", next, jSONObjectOptJSONObject4);
                    String strB2 = b("ipv6Obj", next, jSONObjectOptJSONObject5);
                    if (strB == null || strB.isEmpty()) {
                        j.a("Host(%s) ipv4Msg(%s), will deprecated the ipv4List result", next, strB);
                        arrayListA = null;
                    } else {
                        arrayListA = a("ipv4Obj", next, jSONObjectOptJSONObject4);
                    }
                    if (strB2 == null || strB2.isEmpty()) {
                        j.a("Host(%s) ipv6Msg(%s), will deprecated the ipv6List result", next, strB2);
                        arrayListA2 = null;
                    } else {
                        arrayListA2 = a("ipv6Obj", next, jSONObjectOptJSONObject5);
                    }
                    if ((arrayListA == null || arrayListA.isEmpty()) && (arrayListA2 == null || arrayListA2.isEmpty())) {
                        j.a("Httpdns request failed, host(%s), response has no valid ip", next);
                    } else {
                        map.put(next, new e(arrayListA, arrayListA2, jA));
                    }
                }
                map.put(next, null);
            }
            return map;
        } catch (JSONException e2) {
            e2.printStackTrace();
            j.a("Httpdns request failed, hostsOrTag(%s), response parse data json error", str2);
            return null;
        }
    }

    public Map a(String str, String str2, d dVar) {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("isMsgOK", bool);
        map.put("isSignExpired", bool);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("msg");
            if (strOptString == null || strOptString.isEmpty()) {
                j.a("Httpdns request failed for %s(%s), response lack of msg", dVar.toString(), str2);
                return map;
            }
            if (!"SignatureExpired".equals(strOptString)) {
                if ("ok".equals(strOptString)) {
                    map.put("isMsgOK", Boolean.TRUE);
                    return map;
                }
                j.a("Httpdns request failed for %s(%s), response msg(%s) is not ok", dVar.toString(), str2, strOptString);
                return map;
            }
            int iOptInt = jSONObject.optInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP);
            if (iOptInt == 0) {
                j.a("Httpdns request failed for %s(%s), response get invalid timestamp", dVar.toString(), str2);
            } else {
                this.f = ((long) iOptInt) - (System.currentTimeMillis() / 1000);
                map.put("isSignExpired", Boolean.TRUE);
            }
            return map;
        } catch (JSONException e2) {
            e2.printStackTrace();
            j.a("Httpdns request failed for %s(%s), response parse json error", dVar.toString(), str2);
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Boolean bool) {
        try {
            if (bool.booleanValue()) {
                if (com.baidu.a.c.b()) {
                    int i = this.n + 1;
                    this.n = i;
                    j.a("requestV4IDCFailNum: %s", Integer.valueOf(i));
                } else if (com.baidu.a.c.c()) {
                    int i2 = this.o + 1;
                    this.o = i2;
                    j.a("requestV6IDCFailNum: %s", Integer.valueOf(i2));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(String str) {
        synchronized (this.i) {
            try {
                if (!this.j.contains(str)) {
                    this.j.add(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, d dVar, a aVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        synchronized (this.h) {
            try {
                if (dVar.equals(d.DNLIST_HOSTS)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(Arrays.asList(str.split(",")));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (this.g.contains(str2)) {
                            j.a("Httpdns request request for host(%s) is in processing，will exclude it.", str2);
                            it.remove();
                        } else {
                            this.g.add(str2);
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < arrayList.size(); i++) {
                        sb.append((String) arrayList.get(i));
                        sb.append(",");
                    }
                    str = sb.toString().replaceAll("^,*|,*$", "");
                }
                if (str != null && !str.isEmpty()) {
                    try {
                        k.a().b().execute(new b(str, dVar, aVar));
                    } catch (RejectedExecutionException e2) {
                        e2.printStackTrace();
                        j.a("Httpdns request failed, host(%s), async tasks has exceed the maximum thread limit.", str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(ArrayList<String> arrayList, a aVar) {
        ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
        int i = 0;
        int i2 = 0;
        while (i < arrayList2.size()) {
            String str = "";
            int i3 = 0;
            while (true) {
                int i4 = this.p;
                if (i3 >= i4 || (i = i3 + (i4 * i2)) >= arrayList2.size()) {
                    break;
                }
                str = str + ((String) arrayList2.get(i)) + ",";
                i3++;
            }
            i2++;
            if (str != null && !str.isEmpty()) {
                String strSubstring = str.substring(0, str.length() - 1);
                j.a("Hosts for httpdns request is (%s) ", strSubstring);
                a(strSubstring, d.DNLIST_HOSTS, aVar);
            }
        }
    }

    public void a(boolean z) {
        this.e = z;
    }
}
