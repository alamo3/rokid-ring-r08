package com.qcwireless.smart.ui.newy.router.matcher;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.qcwireless.smart.ui.newy.router.RouteRequest;

/* JADX INFO: loaded from: classes4.dex */
interface Matcher extends Comparable<Matcher> {
    Object generate(Context context, Uri uri, @Nullable Class<?> cls);

    boolean match(Context context, Uri uri, @Nullable String str, RouteRequest routeRequest);
}
