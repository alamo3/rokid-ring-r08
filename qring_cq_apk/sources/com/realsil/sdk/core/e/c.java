package com.realsil.sdk.core.e;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final a a;

    public c(Context context, int i) {
        this.a = i >= 21 ? new g(context) : i >= 18 ? new e(context) : null;
    }
}
