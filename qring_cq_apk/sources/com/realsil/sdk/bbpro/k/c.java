package com.realsil.sdk.bbpro.k;

import android.content.Context;
import com.realsil.sdk.bbpro.MultiPeripheralConnectionManager;
import com.realsil.sdk.bbpro.vendor.VendorModelClient;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final Object c = new Object();
    public static c d;
    public Context a;
    public final ConcurrentHashMap b;

    public c(Context context) {
        ZLogger.v("initialize VendorModelProxy");
        this.a = context;
        this.b = new ConcurrentHashMap();
        VendorModelClient.initialize(context);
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

    public VendorModelClient b(String str) {
        return this.b.containsKey(str) ? (VendorModelClient) this.b.get(str) : a(str);
    }

    public static c a() {
        synchronized (c) {
            try {
                if (d == null) {
                    ZLogger.w("please call VendorModelProxy.initialize(Context) first");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public VendorModelClient a(String str) {
        VendorModelClient vendorModelClient = new VendorModelClient(this.a, str);
        vendorModelClient.setup(MultiPeripheralConnectionManager.getInstance(this.a).getPeripheralConnectionManager(str));
        this.b.put(str, vendorModelClient);
        return vendorModelClient;
    }
}
