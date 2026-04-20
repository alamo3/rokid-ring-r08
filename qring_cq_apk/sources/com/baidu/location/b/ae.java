package com.baidu.location.b;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static final Lock c = new ReentrantLock();
    private OkHttpClient a;
    private String b = null;

    public interface a {
        void a(int i, String str);

        void a(int i, String str, byte[] bArr);
    }

    public static class b {
        private static final ae a = new ae();
    }

    public ae() {
        b();
    }

    public static ae a() {
        return b.a;
    }

    private synchronized void b() {
        if (this.a == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            try {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                this.a = builder.connectTimeout(12000L, timeUnit).readTimeout(12000L, timeUnit).writeTimeout(12000L, timeUnit).dns(t.a().c()).build();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private Request.Builder c() {
        Request.Builder builder = new Request.Builder();
        builder.addHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        String str = com.baidu.location.h.s.aw;
        if (str != null) {
            builder.addHeader("bd-loc-android", str);
        }
        return builder;
    }

    private RequestBody a(Map<String, Object> map) {
        c.lock();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
            sb.append("&");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        MediaType mediaType = MediaType.parse("application/json;charset=UTF-8");
        String string = sb.toString();
        c.unlock();
        return RequestBody.create(mediaType, string);
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(Map<String, Object> map, String str, a aVar) {
        StringBuilder sb;
        try {
            RequestBody requestBodyA = a(map);
            Request.Builder builderC = c();
            String str2 = this.b;
            if (str2 != null) {
                builderC.addHeader("alwd", str2);
            }
            Response responseExecute = this.a.newCall(builderC.url(str).post(requestBodyA).build()).execute();
            if (!responseExecute.isSuccessful()) {
                aVar.a(responseExecute.code(), responseExecute.message());
            } else if (responseExecute.body() != null) {
                aVar.a(200, responseExecute.body().string(), new byte[1]);
            } else {
                aVar.a(400, responseExecute.message());
            }
        } catch (IOException e) {
            e = e;
            e.printStackTrace();
            if (aVar != null) {
                sb = new StringBuilder();
                sb.append("e=");
                sb.append(e.getMessage());
                aVar.a(-100, sb.toString());
            }
        } catch (Exception e2) {
            e = e2;
            if (aVar != null) {
                sb = new StringBuilder();
                sb.append("e=");
                sb.append(e.getMessage());
                aVar.a(-100, sb.toString());
            }
        }
    }
}
