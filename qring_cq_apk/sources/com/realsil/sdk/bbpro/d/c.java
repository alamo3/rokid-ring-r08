package com.realsil.sdk.bbpro.d;

import android.content.Context;
import com.realsil.sdk.bbpro.MultiPeripheralConnectionManager;
import com.realsil.sdk.bbpro.equalizer.EqModelClient;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final Object c = new Object();
    public static c d;
    public Context a;
    public final ConcurrentHashMap b;

    public c(Context context) {
        ZLogger.v("initialize EqModelProxy");
        this.a = context;
        this.b = new ConcurrentHashMap();
        EqModelClient.initialize(context);
    }

    public static void a(Context context) {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public EqModelClient b(String str) {
        return this.b.containsKey(str) ? (EqModelClient) this.b.get(str) : a(str);
    }

    public static c a() {
        synchronized (c) {
            try {
                if (d == null) {
                    ZLogger.w("please call EqModelProxy.initialize(Context) first");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public EqModelClient a(String str) {
        EqModelClient eqModelClient = new EqModelClient(this.a, str);
        eqModelClient.setup(MultiPeripheralConnectionManager.getInstance(this.a).getPeripheralConnectionManager(str));
        this.b.put(str, eqModelClient);
        return eqModelClient;
    }
}
