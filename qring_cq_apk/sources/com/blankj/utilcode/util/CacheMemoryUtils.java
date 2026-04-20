package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import androidx.collection.LruCache;
import com.blankj.utilcode.constant.CacheConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class CacheMemoryUtils implements CacheConstants {
    public static final Map c = new HashMap();
    public final String a;
    public final LruCache b;

    public static final class CacheValue {
        public long a;
        public Object b;

        public CacheValue(long j, Object obj) {
            this.a = j;
            this.b = obj;
        }
    }

    private CacheMemoryUtils(String str, LruCache<String, CacheValue> lruCache) {
        this.a = str;
        this.b = lruCache;
    }

    public static CacheMemoryUtils getInstance() {
        return getInstance(256);
    }

    public void clear() {
        this.b.evictAll();
    }

    public <T> T get(@NonNull String str) {
        if (str != null) {
            return (T) get(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public int getCacheCount() {
        return this.b.size();
    }

    public void put(@NonNull String str, Object obj) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        put(str, obj, -1);
    }

    public Object remove(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        CacheValue cacheValue = (CacheValue) this.b.remove(str);
        if (cacheValue == null) {
            return null;
        }
        return cacheValue.b;
    }

    public String toString() {
        return this.a + "@" + Integer.toHexString(hashCode());
    }

    public static CacheMemoryUtils getInstance(int i) {
        return getInstance(String.valueOf(i), i);
    }

    public static CacheMemoryUtils getInstance(String str, int i) {
        Map map = c;
        CacheMemoryUtils cacheMemoryUtils = (CacheMemoryUtils) map.get(str);
        if (cacheMemoryUtils == null) {
            synchronized (CacheMemoryUtils.class) {
                try {
                    cacheMemoryUtils = (CacheMemoryUtils) map.get(str);
                    if (cacheMemoryUtils == null) {
                        cacheMemoryUtils = new CacheMemoryUtils(str, new LruCache(i));
                        map.put(str, cacheMemoryUtils);
                    }
                } finally {
                }
            }
        }
        return cacheMemoryUtils;
    }

    public <T> T get(@NonNull String str, T t) {
        if (str != null) {
            CacheValue cacheValue = (CacheValue) this.b.get(str);
            if (cacheValue == null) {
                return t;
            }
            long j = cacheValue.a;
            if (j != -1 && j < System.currentTimeMillis()) {
                this.b.remove(str);
                return t;
            }
            return (T) cacheValue.b;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void put(@NonNull String str, Object obj, int i) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (obj == null) {
            return;
        }
        this.b.put(str, new CacheValue(i < 0 ? -1L : System.currentTimeMillis() + ((long) (i * 1000)), obj));
    }
}
