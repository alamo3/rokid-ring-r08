package com.realsil.sdk.bbpro.i;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {
    public static volatile b d;

    public b(Context context) {
        super(context, "rtk_audio_connect_sdk_preference");
    }

    public static void a(Context context) {
        if (d == null) {
            synchronized (b.class) {
                try {
                    if (d == null) {
                        d = new b(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static b c() {
        return d;
    }
}
