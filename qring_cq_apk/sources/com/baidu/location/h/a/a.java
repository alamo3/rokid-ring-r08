package com.baidu.location.h.a;

import android.os.Handler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final Map<Integer, Object> a = new ConcurrentHashMap();
    private Handler b;

    /* JADX INFO: renamed from: com.baidu.location.h.a.a$a, reason: collision with other inner class name */
    public static class C0026a {
        private static a a = new a();
    }

    public static a a() {
        return C0026a.a;
    }

    public void b() {
        this.b = new Handler();
    }
}
