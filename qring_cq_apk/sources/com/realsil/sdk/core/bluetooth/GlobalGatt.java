package com.realsil.sdk.core.bluetooth;

import android.annotation.TargetApi;
import android.content.Context;
import com.realsil.sdk.core.b.c;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public final class GlobalGatt extends c {
    public static GlobalGatt p;

    public GlobalGatt(Context context) {
        super(context);
    }

    public static GlobalGatt getInstance() {
        return p;
    }

    public static synchronized void initial(Context context) {
        if (p == null) {
            synchronized (GlobalGatt.class) {
                try {
                    if (p == null) {
                        p = new GlobalGatt(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
