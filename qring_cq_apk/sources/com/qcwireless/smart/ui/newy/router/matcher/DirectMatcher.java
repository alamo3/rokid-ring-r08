package com.qcwireless.smart.ui.newy.router.matcher;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.qcwireless.smart.ui.newy.router.RouteRequest;

/* JADX INFO: loaded from: classes4.dex */
public class DirectMatcher extends AbsExplicitMatcher {
    public DirectMatcher(int i) {
        super(i);
    }

    @Override // com.qcwireless.smart.ui.newy.router.matcher.AbsExplicitMatcher, com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher, com.qcwireless.smart.ui.newy.router.matcher.Matcher
    public boolean match(Context context, Uri uri, @Nullable String str, RouteRequest routeRequest) {
        return !isEmpty(str) && uri.toString().equals(str);
    }
}
