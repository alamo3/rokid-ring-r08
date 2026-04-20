package com.qcwireless.smart.ui.newy.router.matcher;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.qcwireless.smart.ui.newy.router.RouteRequest;

/* JADX INFO: loaded from: classes4.dex */
public class BrowserMatcher extends AbsImplicitMatcher {
    public BrowserMatcher(int i) {
        super(i);
    }

    @Override // com.qcwireless.smart.ui.newy.router.matcher.AbsImplicitMatcher, com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher, com.qcwireless.smart.ui.newy.router.matcher.Matcher
    public boolean match(Context context, Uri uri, @Nullable String str, RouteRequest routeRequest) {
        return uri.toString().toLowerCase().startsWith("http://") || uri.toString().toLowerCase().startsWith("https://");
    }
}
