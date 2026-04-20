package com.qcwireless.smart.ui.newy.router.chain;

import androidx.annotation.NonNull;
import com.qcwireless.smart.ui.newy.router.AptHub;
import com.qcwireless.smart.ui.newy.router.MatcherRegistry;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import com.qcwireless.smart.ui.newy.router.RouteRequest;
import com.qcwireless.smart.ui.newy.router.RouteResponse;
import com.qcwireless.smart.ui.newy.router.RouteStatus;

/* JADX INFO: loaded from: classes4.dex */
public class IntentValidator implements RouteInterceptor {
    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor
    @NonNull
    public RouteResponse intercept(RouteInterceptor.Chain chain) {
        RouteRequest request = chain.getRequest();
        if (MatcherRegistry.getMatcher().isEmpty()) {
            return RouteResponse.assemble(RouteStatus.FAILED, "The MatcherRegistry contains no matcher.");
        }
        if (request.isSkipImplicitMatcher()) {
            if (MatcherRegistry.getExplicitMatcher().isEmpty()) {
                return RouteResponse.assemble(RouteStatus.FAILED, "The MatcherRegistry contains no explicit matcher.");
            }
            if (AptHub.b.isEmpty()) {
                return RouteResponse.assemble(RouteStatus.FAILED, "The route table is empty.");
            }
        }
        return chain.process();
    }
}
