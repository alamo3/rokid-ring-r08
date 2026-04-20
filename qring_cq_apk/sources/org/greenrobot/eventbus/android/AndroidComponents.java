package org.greenrobot.eventbus.android;

import org.greenrobot.eventbus.Logger;
import org.greenrobot.eventbus.MainThreadSupport;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AndroidComponents {
    public static final AndroidComponents c;
    public final Logger a;
    public final MainThreadSupport b;

    static {
        c = AndroidDependenciesDetector.isAndroidSDKAvailable() ? AndroidDependenciesDetector.instantiateAndroidComponents() : null;
    }

    public AndroidComponents(Logger logger, MainThreadSupport mainThreadSupport) {
        this.a = logger;
        this.b = mainThreadSupport;
    }

    public static boolean areAvailable() {
        return c != null;
    }

    public static AndroidComponents get() {
        return c;
    }
}
