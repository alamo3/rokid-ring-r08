package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class AppInitializer {
    public static volatile AppInitializer d;
    public static final Object e = new Object();
    public final Context c;
    public final Set b = new HashSet();
    public final Map a = new HashMap();

    public AppInitializer(@NonNull Context context) {
        this.c = context.getApplicationContext();
    }

    @NonNull
    public static AppInitializer getInstance(@NonNull Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        d = new AppInitializer(context);
                    }
                } finally {
                }
            }
        }
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void discoverAndInitialize() {
        try {
            try {
                Trace.beginSection("Startup");
                Bundle bundle = this.c.getPackageManager().getProviderInfo(new ComponentName(this.c.getPackageName(), InitializationProvider.class.getName()), 128).metaData;
                String string = this.c.getString(R.string.androidx_startup);
                if (bundle != null) {
                    HashSet hashSet = new HashSet();
                    for (String str : bundle.keySet()) {
                        if (string.equals(bundle.getString(str, null))) {
                            Class<?> cls = Class.forName(str);
                            if (Initializer.class.isAssignableFrom(cls)) {
                                this.b.add(cls);
                                doInitialize(cls, hashSet);
                            }
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException | ClassNotFoundException e2) {
                throw new StartupException(e2);
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:6:0x0009, B:9:0x0014, B:11:0x001a, B:13:0x0022, B:27:0x0067, B:28:0x006c, B:29:0x006d, B:35:0x007a, B:36:0x008d, B:15:0x0026, B:17:0x003a, B:18:0x003e, B:20:0x0044, B:22:0x0052, B:25:0x0058), top: B:41:0x0009, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a A[Catch: all -> 0x0011, TRY_ENTER, TryCatch #0 {all -> 0x0011, blocks: (B:6:0x0009, B:9:0x0014, B:11:0x001a, B:13:0x0022, B:27:0x0067, B:28:0x006c, B:29:0x006d, B:35:0x007a, B:36:0x008d, B:15:0x0026, B:17:0x003a, B:18:0x003e, B:20:0x0044, B:22:0x0052, B:25:0x0058), top: B:41:0x0009, outer: #2, inners: #1 }] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T doInitialize(@androidx.annotation.NonNull java.lang.Class<? extends androidx.startup.Initializer<?>> r6, @androidx.annotation.NonNull java.util.Set<java.lang.Class<?>> r7) {
        /*
            r5 = this;
            java.lang.Object r0 = androidx.startup.AppInitializer.e
            monitor-enter(r0)
            boolean r1 = androidx.tracing.Trace.isEnabled()     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L14
            java.lang.String r1 = r6.getSimpleName()     // Catch: java.lang.Throwable -> L11
            androidx.tracing.Trace.beginSection(r1)     // Catch: java.lang.Throwable -> L11
            goto L14
        L11:
            r6 = move-exception
            goto L8e
        L14:
            boolean r1 = r7.contains(r6)     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L7a
            java.util.Map r1 = r5.a     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.containsKey(r6)     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L6d
            r7.add(r6)     // Catch: java.lang.Throwable -> L11
            r1 = 0
            java.lang.reflect.Constructor r2 = r6.getDeclaredConstructor(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.Object r1 = r2.newInstance(r1)     // Catch: java.lang.Throwable -> L56
            androidx.startup.Initializer r1 = (androidx.startup.Initializer) r1     // Catch: java.lang.Throwable -> L56
            java.util.List r2 = r1.dependencies()     // Catch: java.lang.Throwable -> L56
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Throwable -> L56
            if (r3 != 0) goto L58
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L56
        L3e:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L58
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L56
            java.lang.Class r3 = (java.lang.Class) r3     // Catch: java.lang.Throwable -> L56
            java.util.Map r4 = r5.a     // Catch: java.lang.Throwable -> L56
            boolean r4 = r4.containsKey(r3)     // Catch: java.lang.Throwable -> L56
            if (r4 != 0) goto L3e
            r5.doInitialize(r3, r7)     // Catch: java.lang.Throwable -> L56
            goto L3e
        L56:
            r6 = move-exception
            goto L67
        L58:
            android.content.Context r2 = r5.c     // Catch: java.lang.Throwable -> L56
            java.lang.Object r1 = r1.create(r2)     // Catch: java.lang.Throwable -> L56
            r7.remove(r6)     // Catch: java.lang.Throwable -> L56
            java.util.Map r7 = r5.a     // Catch: java.lang.Throwable -> L56
            r7.put(r6, r1)     // Catch: java.lang.Throwable -> L56
            goto L73
        L67:
            androidx.startup.StartupException r7 = new androidx.startup.StartupException     // Catch: java.lang.Throwable -> L11
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L11
            throw r7     // Catch: java.lang.Throwable -> L11
        L6d:
            java.util.Map r7 = r5.a     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = r7.get(r6)     // Catch: java.lang.Throwable -> L11
        L73:
            androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L78
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L78
            return r1
        L78:
            r6 = move-exception
            goto L92
        L7a:
            java.lang.String r7 = "Cannot initialize %s. Cycle detected."
            java.lang.String r6 = r6.getName()     // Catch: java.lang.Throwable -> L11
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> L11
            java.lang.String r6 = java.lang.String.format(r7, r6)     // Catch: java.lang.Throwable -> L11
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L11
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L11
            throw r7     // Catch: java.lang.Throwable -> L11
        L8e:
            androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L78
            throw r6     // Catch: java.lang.Throwable -> L78
        L92:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L78
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.startup.AppInitializer.doInitialize(java.lang.Class, java.util.Set):java.lang.Object");
    }

    @NonNull
    public <T> T initializeComponent(@NonNull Class<? extends Initializer<T>> cls) {
        return (T) doInitialize(cls, new HashSet());
    }

    public boolean isEagerlyInitialized(@NonNull Class<? extends Initializer<?>> cls) {
        return this.b.contains(cls);
    }
}
