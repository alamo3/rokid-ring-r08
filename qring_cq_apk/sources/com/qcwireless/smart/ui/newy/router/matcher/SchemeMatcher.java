package com.qcwireless.smart.ui.newy.router.matcher;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.qcwireless.smart.ui.newy.router.RouteRequest;

/* JADX INFO: loaded from: classes4.dex */
public class SchemeMatcher extends AbsExplicitMatcher {
    public SchemeMatcher(int i) {
        super(i);
    }

    private String cutSlash(String str) {
        return str.startsWith("/") ? cutSlash(str.substring(1)) : str.endsWith("/") ? cutSlash(str.substring(0, str.length() - 1)) : str;
    }

    @Override // com.qcwireless.smart.ui.newy.router.matcher.AbsExplicitMatcher, com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher, com.qcwireless.smart.ui.newy.router.matcher.Matcher
    public boolean match(Context context, Uri uri, @Nullable String str, RouteRequest routeRequest) {
        if (isEmpty(str)) {
            return false;
        }
        Uri uri2 = Uri.parse(str);
        if (!uri.isAbsolute() || !uri2.isAbsolute() || !uri.getScheme().equals(uri2.getScheme())) {
            return false;
        }
        if (isEmpty(uri.getAuthority()) && isEmpty(uri2.getAuthority())) {
            return true;
        }
        if (isEmpty(uri.getAuthority()) || isEmpty(uri2.getAuthority()) || !uri.getAuthority().equals(uri2.getAuthority()) || !cutSlash(uri.getPath()).equals(cutSlash(uri2.getPath()))) {
            return false;
        }
        if (uri.getQuery() != null) {
            parseParams(uri, routeRequest);
        }
        return true;
    }
}
