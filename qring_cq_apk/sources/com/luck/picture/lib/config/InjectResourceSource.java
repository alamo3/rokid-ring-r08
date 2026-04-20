package com.luck.picture.lib.config;

import android.content.Context;
import com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener;

/* JADX INFO: loaded from: classes4.dex */
public final class InjectResourceSource {
    public static int getLayoutResource(Context context, int i, SelectorConfig selectorConfig) {
        OnInjectLayoutResourceListener onInjectLayoutResourceListener;
        if (selectorConfig == null || (onInjectLayoutResourceListener = selectorConfig.e1) == null) {
            return 0;
        }
        return onInjectLayoutResourceListener.getLayoutResourceId(context, i);
    }
}
