package com.qcwireless.smart.ui.newy.router.template;

import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface InterceptorTable {
    void handle(Map<String, Class<? extends RouteInterceptor>> map);
}
