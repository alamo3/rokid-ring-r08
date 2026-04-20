package com.blankj.utilcode.util;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public final class BusUtils {
    public static final Object e = "nULl";
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    public @interface Bus {
        int priority() default 0;

        boolean sticky() default false;

        String tag();

        ThreadMode threadMode() default ThreadMode.POSTING;
    }

    public static final class BusInfo {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public boolean f;
        public String g;
        public int h;
        public Method i;
        public List j = new CopyOnWriteArrayList();

        public BusInfo(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = z;
            this.g = str6;
            this.h = i;
        }

        private String getDesc() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append("#");
            sb.append(this.c);
            if ("".equals(this.d)) {
                str = "()";
            } else {
                str = "(" + this.d + " " + this.e + ")";
            }
            sb.append(str);
            return sb.toString();
        }

        public String toString() {
            return "BusInfo { tag : " + this.a + ", desc: " + getDesc() + ", sticky: " + this.f + ", threadMode: " + this.g + ", method: " + this.i + ", priority: " + this.h + " }";
        }
    }

    public static class LazyHolder {
        public static final BusUtils a = new BusUtils();

        private LazyHolder() {
        }
    }

    public enum ThreadMode {
        MAIN,
        IO,
        CPU,
        CACHED,
        SINGLE,
        POSTING
    }

    private void consumeSticky(Object obj, String str, Object obj2) {
        List<BusInfo> list = (List) this.a.get(str);
        if (list == null) {
            Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (BusInfo busInfo : list) {
            if (busInfo.j.contains(obj.getClass().getName()) && busInfo.f) {
                synchronized (this.d) {
                    try {
                        Map map = (Map) this.d.get(busInfo.b);
                        if (map != null && map.containsKey(str)) {
                            invokeBus(obj, obj2, busInfo, true);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    private void consumeStickyIfExist(Object obj) {
        Map map = (Map) this.d.get(obj.getClass().getName());
        if (map == null) {
            return;
        }
        synchronized (this.d) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    consumeSticky(obj, (String) entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Class getClassName(String str) throws ClassNotFoundException {
        str.hashCode();
        switch (str) {
            case "double":
                return Double.TYPE;
            case "int":
                return Integer.TYPE;
            case "byte":
                return Byte.TYPE;
            case "char":
                return Character.TYPE;
            case "long":
                return Long.TYPE;
            case "boolean":
                return Boolean.TYPE;
            case "float":
                return Float.TYPE;
            case "short":
                return Short.TYPE;
            default:
                return Class.forName(str);
        }
    }

    private static BusUtils getInstance() {
        return LazyHolder.a;
    }

    private Method getMethodByBusInfo(BusInfo busInfo) {
        try {
            return "".equals(busInfo.d) ? Class.forName(busInfo.b).getDeclaredMethod(busInfo.c, null) : Class.forName(busInfo.b).getDeclaredMethod(busInfo.c, getClassName(busInfo.d));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    private void init() {
    }

    private void invokeBus(Object obj, BusInfo busInfo, boolean z) {
        invokeBus(null, obj, busInfo, z);
    }

    private void invokeBuses(Object obj, BusInfo busInfo, Set<Object> set) {
        try {
            if (obj == e) {
                Iterator<Object> it = set.iterator();
                while (it.hasNext()) {
                    busInfo.i.invoke(it.next(), null);
                }
                return;
            }
            Iterator<Object> it2 = set.iterator();
            while (it2.hasNext()) {
                busInfo.i.invoke(it2.next(), obj);
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    private void invokeMethod(Object obj, BusInfo busInfo, boolean z) {
        invokeMethod(null, obj, busInfo, z);
    }

    public static void post(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'tag' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        post(str, e);
    }

    private void postInner(String str, Object obj) {
        postInner(str, obj, false);
    }

    public static void postSticky(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'tag' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        postSticky(str, e);
    }

    private void postStickyInner(String str, Object obj) {
        List<BusInfo> list = (List) this.a.get(str);
        if (list == null) {
            Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (BusInfo busInfo : list) {
            if (busInfo.f) {
                synchronized (this.d) {
                    try {
                        Map concurrentHashMap = (Map) this.d.get(busInfo.b);
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                            this.d.put(busInfo.b, concurrentHashMap);
                        }
                        concurrentHashMap.put(str, obj);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                invokeBus(obj, busInfo, true);
            } else {
                invokeBus(obj, busInfo, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realInvokeMethod(Object obj, Object obj2, BusInfo busInfo, boolean z) {
        Set<Object> hashSet = new HashSet<>();
        if (obj == null) {
            Iterator it = busInfo.j.iterator();
            while (it.hasNext()) {
                Set set = (Set) this.b.get((String) it.next());
                if (set != null && !set.isEmpty()) {
                    hashSet.addAll(set);
                }
            }
            if (hashSet.size() == 0) {
                if (z) {
                    return;
                }
                Log.e("BusUtils", "The " + busInfo + " was not registered before.");
                return;
            }
        } else {
            hashSet.add(obj);
        }
        invokeBuses(obj2, busInfo, hashSet);
    }

    private void recordTags(Class<?> cls, String str) {
        if (((List) this.c.get(str)) == null) {
            synchronized (this.c) {
                if (((List) this.c.get(str)) == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (Map.Entry entry : this.a.entrySet()) {
                        for (BusInfo busInfo : (List) entry.getValue()) {
                            try {
                                if (Class.forName(busInfo.b).isAssignableFrom(cls)) {
                                    copyOnWriteArrayList.add(entry.getKey());
                                    busInfo.j.add(str);
                                }
                            } catch (ClassNotFoundException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    this.c.put(str, copyOnWriteArrayList);
                }
            }
        }
    }

    public static void register(@Nullable Object obj) {
        getInstance().registerInner(obj);
    }

    private void registerBus(String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
        registerBus(str, str2, str3, str4, str5, z, str6, 0);
    }

    public static void registerBus4Test(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        getInstance().registerBus(str, str2, str3, str4, str5, z, str6, i);
    }

    private void registerInner(@Nullable Object obj) {
        boolean z;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        String name = cls.getName();
        synchronized (this.b) {
            try {
                Set copyOnWriteArraySet = (Set) this.b.get(name);
                if (copyOnWriteArraySet == null) {
                    copyOnWriteArraySet = new CopyOnWriteArraySet();
                    this.b.put(name, copyOnWriteArraySet);
                    z = true;
                } else {
                    z = false;
                }
                if (!copyOnWriteArraySet.contains(obj)) {
                    copyOnWriteArraySet.add(obj);
                    if (z) {
                        recordTags(cls, name);
                    }
                    consumeStickyIfExist(obj);
                    return;
                }
                Log.w("BusUtils", "The bus of <" + obj + "> already registered.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void removeSticky(String str) {
        getInstance().removeStickyInner(str);
    }

    private void removeStickyInner(String str) {
        List<BusInfo> list = (List) this.a.get(str);
        if (list == null) {
            Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (BusInfo busInfo : list) {
            if (busInfo.f) {
                synchronized (this.d) {
                    try {
                        Map map = (Map) this.d.get(busInfo.b);
                        if (map != null && map.containsKey(str)) {
                            map.remove(str);
                        }
                        return;
                    } finally {
                    }
                }
            }
        }
    }

    public static String toString_() {
        return getInstance().toString();
    }

    public static void unregister(@Nullable Object obj) {
        getInstance().unregisterInner(obj);
    }

    private void unregisterInner(Object obj) {
        if (obj == null) {
            return;
        }
        String name = obj.getClass().getName();
        synchronized (this.b) {
            try {
                Set set = (Set) this.b.get(name);
                if (set != null && set.contains(obj)) {
                    set.remove(obj);
                    return;
                }
                Log.e("BusUtils", "The bus of <" + obj + "> was not registered before.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "BusUtils: " + this.a;
    }

    private BusUtils() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        init();
    }

    private void invokeBus(Object obj, Object obj2, BusInfo busInfo, boolean z) {
        if (busInfo.i == null) {
            Method methodByBusInfo = getMethodByBusInfo(busInfo);
            if (methodByBusInfo == null) {
                return;
            } else {
                busInfo.i = methodByBusInfo;
            }
        }
        invokeMethod(obj, obj2, busInfo, z);
    }

    private void invokeMethod(final Object obj, final Object obj2, final BusInfo busInfo, final boolean z) {
        Runnable runnable;
        runnable = new Runnable() { // from class: com.blankj.utilcode.util.BusUtils.1
            @Override // java.lang.Runnable
            public void run() {
                BusUtils.this.realInvokeMethod(obj, obj2, busInfo, z);
            }
        };
        String str = busInfo.g;
        str.hashCode();
        switch (str) {
            case "SINGLE":
                ThreadUtils.getSinglePool().execute(runnable);
                break;
            case "IO":
                ThreadUtils.getIoPool().execute(runnable);
                break;
            case "CPU":
                ThreadUtils.getCpuPool().execute(runnable);
                break;
            case "MAIN":
                ThreadUtils.runOnUiThread(runnable);
                break;
            case "CACHED":
                ThreadUtils.getCachedPool().execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }

    private void postInner(String str, Object obj, boolean z) {
        List list = (List) this.a.get(str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                invokeBus(obj, (BusInfo) it.next(), z);
            }
            return;
        }
        Log.e("BusUtils", "The bus of tag <" + str + "> is not exists.");
        if (this.a.isEmpty()) {
            Log.e("BusUtils", "Please check whether the bus plugin is applied.");
        }
    }

    private void registerBus(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        List copyOnWriteArrayList = (List) this.a.get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.a.put(str, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(new BusInfo(str, str2, str3, str4, str5, z, str6, i));
    }

    public static void post(@NonNull String str, @NonNull Object obj) {
        if (str == null) {
            throw new NullPointerException("Argument 'tag' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (obj != null) {
            getInstance().postInner(str, obj);
            return;
        }
        throw new NullPointerException("Argument 'arg' of type Object (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void postSticky(@NonNull String str, Object obj) {
        if (str != null) {
            getInstance().postStickyInner(str, obj);
            return;
        }
        throw new NullPointerException("Argument 'tag' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
