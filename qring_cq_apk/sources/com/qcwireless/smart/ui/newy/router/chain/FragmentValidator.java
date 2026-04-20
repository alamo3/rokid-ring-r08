package com.qcwireless.smart.ui.newy.router.chain;

import androidx.annotation.NonNull;
import com.qcwireless.smart.ui.newy.router.AptHub;
import com.qcwireless.smart.ui.newy.router.MatcherRegistry;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import com.qcwireless.smart.ui.newy.router.RouteResponse;
import com.qcwireless.smart.ui.newy.router.RouteStatus;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentValidator implements RouteInterceptor {
    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor
    @NonNull
    public RouteResponse intercept(RouteInterceptor.Chain chain) {
        return MatcherRegistry.getExplicitMatcher().isEmpty() ? RouteResponse.assemble(RouteStatus.FAILED, "The MatcherRegistry contains no explicit matcher.") : AptHub.b.isEmpty() ? RouteResponse.assemble(RouteStatus.FAILED, "The RouteTable is empty.") : chain.process();
    }
}
