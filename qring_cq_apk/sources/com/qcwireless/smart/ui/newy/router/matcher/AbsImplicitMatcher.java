package com.qcwireless.smart.ui.newy.router.matcher;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.qcwireless.smart.ui.newy.router.RouteRequest;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbsImplicitMatcher extends AbsMatcher {
    public AbsImplicitMatcher(int i) {
        super(i);
    }

    @Override // com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher, com.qcwireless.smart.ui.newy.router.matcher.Matcher
    public Object generate(Context context, Uri uri, @Nullable Class<?> cls) {
        return new Intent("android.intent.action.VIEW", uri);
    }

    @Override // com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher, com.qcwireless.smart.ui.newy.router.matcher.Matcher
    public abstract /* synthetic */ boolean match(Context context, Uri uri, @Nullable String str, RouteRequest routeRequest);
}
