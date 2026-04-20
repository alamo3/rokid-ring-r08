package com.baidu.location.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static Object a = new Object();
    private static j b;
    private int c = -1;

    public static j a() {
        j jVar;
        synchronized (a) {
            try {
                if (b == null) {
                    b = new j();
                }
                jVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    public void b() {
        this.c = -1;
    }

    public void a(int i, int i2, String str) {
        if (i2 != this.c) {
            this.c = i2;
            Bundle bundle = new Bundle();
            bundle.putInt("loctype", i);
            bundle.putInt("diagtype", i2);
            bundle.putByteArray("diagmessage", str.getBytes());
            c.a().a(bundle, 303);
        }
    }
}
