package com.qcwireless.smart.ui.newy.router.matcher;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.qcwireless.smart.ui.newy.router.RouteRequest;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbsExplicitMatcher extends AbsMatcher {
    public AbsExplicitMatcher(int i) {
        super(i);
    }

    @Override // com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher, com.qcwireless.smart.ui.newy.router.matcher.Matcher
    public Object generate(Context context, Uri uri, @Nullable Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (Activity.class.isAssignableFrom(cls)) {
            return new Intent(context, cls);
        }
        if (!Fragment.class.isAssignableFrom(cls)) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher, com.qcwireless.smart.ui.newy.router.matcher.Matcher
    public abstract /* synthetic */ boolean match(Context context, Uri uri, @Nullable String str, RouteRequest routeRequest);
}
