package com.qcwireless.smart.ui.newy.router;

import android.net.Uri;
import com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher;
import com.qcwireless.smart.ui.newy.router.template.RouteTable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Router {
    public static final List a = new ArrayList();

    public static void addGlobalInterceptor(RouteInterceptor routeInterceptor) {
        a.add(routeInterceptor);
    }

    public static IRouter build(String str) {
        return build(str == null ? null : Uri.parse(str));
    }

    public static void clearMatcher() {
        MatcherRegistry.clear();
    }

    public static List<RouteInterceptor> getGlobalInterceptors() {
        return a;
    }

    public static void handleRouteTable(RouteTable routeTable) {
        if (routeTable != null) {
            routeTable.handle(AptHub.b);
        }
    }

    public static void injectParams(Object obj) {
        AptHub.injectParams(obj);
    }

    public static void registerMatcher(AbsMatcher absMatcher) {
        MatcherRegistry.register(absMatcher);
    }

    public static IRouter build(Uri uri) {
        return RealRouter.getInstance().build(uri);
    }

    public static IRouter build(RouteRequest routeRequest) {
        return RealRouter.getInstance().build(routeRequest);
    }
}
