package com.qcwireless.smart.ui.newy.router.chain;

import androidx.annotation.NonNull;
import com.qcwireless.smart.ui.newy.router.AptHub;
import com.qcwireless.smart.ui.newy.router.RealInterceptorChain;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import com.qcwireless.smart.ui.newy.router.RouteRequest;
import com.qcwireless.smart.ui.newy.router.RouteResponse;
import com.qcwireless.smart.ui.newy.router.Router;
import com.qcwireless.smart.ui.newy.router.util.RLog;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AppInterceptorsHandler implements RouteInterceptor {
    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor
    @NonNull
    public RouteResponse intercept(RouteInterceptor.Chain chain) {
        RouteInterceptor routeInterceptor;
        String[] strArr;
        if (chain.getRequest().isSkipInterceptors()) {
            return chain.process();
        }
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        RouteRequest request = chain.getRequest();
        int size = 0;
        if (!Router.getGlobalInterceptors().isEmpty()) {
            realInterceptorChain.getInterceptors().addAll(0, Router.getGlobalInterceptors());
            size = Router.getGlobalInterceptors().size();
        }
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        if (realInterceptorChain.getTargetClass() != null && (strArr = (String[]) AptHub.e.get(realInterceptorChain.getTargetClass())) != null && strArr.length > 0) {
            Collections.addAll(linkedHashSet, strArr);
        }
        if (request.getTempInterceptors() != null) {
            for (Map.Entry<String, Boolean> entry : request.getTempInterceptors().entrySet()) {
                if (entry.getValue() == Boolean.TRUE) {
                    linkedHashSet.add(entry.getKey());
                } else {
                    linkedHashSet.remove(entry.getKey());
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            for (String str : linkedHashSet) {
                Map map = AptHub.d;
                RouteInterceptor routeInterceptor2 = (RouteInterceptor) map.get(str);
                if (routeInterceptor2 == null) {
                    try {
                        routeInterceptor = (RouteInterceptor) ((Class) AptHub.c.get(str)).newInstance();
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        map.put(str, routeInterceptor);
                        routeInterceptor2 = routeInterceptor;
                    } catch (Exception e2) {
                        e = e2;
                        routeInterceptor2 = routeInterceptor;
                        RLog.e("Can't construct a interceptor instance for: " + str, e);
                    }
                }
                if (routeInterceptor2 != null) {
                    realInterceptorChain.getInterceptors().add(size, routeInterceptor2);
                    size++;
                }
            }
        }
        return chain.process();
    }
}
