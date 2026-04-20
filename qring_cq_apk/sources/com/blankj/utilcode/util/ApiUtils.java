package com.blankj.utilcode.util;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ApiUtils {
    public Map a;
    public Map b;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    public @interface Api {
        boolean isMock() default false;
    }

    public static class BaseApi {
    }

    public static class LazyHolder {
        public static final ApiUtils a = new ApiUtils();

        private LazyHolder() {
        }
    }

    @Nullable
    public static <T extends BaseApi> T getApi(@NonNull Class<T> cls) {
        if (cls != null) {
            return (T) getInstance().getApiInner(cls);
        }
        throw new NullPointerException("Argument 'apiClass' of type Class<T> (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private <Result> Result getApiInner(Class cls) {
        Result result = (Result) ((BaseApi) this.a.get(cls));
        if (result != null) {
            return result;
        }
        synchronized (cls) {
            try {
                Result result2 = (Result) ((BaseApi) this.a.get(cls));
                if (result2 != null) {
                    return result2;
                }
                Class cls2 = (Class) this.b.get(cls);
                if (cls2 == null) {
                    Log.e("ApiUtils", "The <" + cls + "> doesn't implement.");
                    return null;
                }
                try {
                    Result result3 = (Result) ((BaseApi) cls2.newInstance());
                    this.a.put(cls, result3);
                    return result3;
                } catch (Exception unused) {
                    Log.e("ApiUtils", "The <" + cls2 + "> has no parameterless constructor.");
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static ApiUtils getInstance() {
        return LazyHolder.a;
    }

    private void init() {
    }

    public static void register(@Nullable Class<? extends BaseApi> cls) {
        if (cls == null) {
            return;
        }
        getInstance().registerImpl(cls);
    }

    private void registerImpl(Class cls) {
        this.b.put(cls.getSuperclass(), cls);
    }

    @NonNull
    public static String toString_() {
        String string = getInstance().toString();
        if (string != null) {
            return string;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ApiUtils.toString_() marked by @androidx.annotation.NonNull");
    }

    public String toString() {
        return "ApiUtils: " + this.b;
    }

    private ApiUtils() {
        this.a = new ConcurrentHashMap();
        this.b = new HashMap();
        init();
    }
}
