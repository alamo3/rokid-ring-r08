package com.qcwireless.smart.ui.newy.router.chain;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.qcwireless.smart.ui.newy.router.AptHub;
import com.qcwireless.smart.ui.newy.router.MatcherRegistry;
import com.qcwireless.smart.ui.newy.router.RealInterceptorChain;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import com.qcwireless.smart.ui.newy.router.RouteResponse;
import com.qcwireless.smart.ui.newy.router.RouteStatus;
import com.qcwireless.smart.ui.newy.router.matcher.AbsExplicitMatcher;
import com.qcwireless.smart.ui.newy.router.util.RLog;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentProcessor implements RouteInterceptor {
    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor
    @NonNull
    public RouteResponse intercept(RouteInterceptor.Chain chain) {
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Set<Map.Entry> setEntrySet = AptHub.b.entrySet();
        for (AbsExplicitMatcher absExplicitMatcher : MatcherRegistry.getExplicitMatcher()) {
            for (Map.Entry entry : setEntrySet) {
                if (absExplicitMatcher.match(chain.getContext(), chain.getRequest().getUri(), (String) entry.getKey(), chain.getRequest())) {
                    RLog.i(String.format("{uri=%s, matcher=%s}", chain.getRequest().getUri(), absExplicitMatcher.getClass().getCanonicalName()));
                    realInterceptorChain.setTargetClass((Class) entry.getValue());
                    Object objGenerate = absExplicitMatcher.generate(chain.getContext(), chain.getRequest().getUri(), (Class) entry.getValue());
                    if (!(objGenerate instanceof Fragment)) {
                        return RouteResponse.assemble(RouteStatus.FAILED, String.format("The matcher can't generate a fragment instance for uri: %s", chain.getRequest().getUri().toString()));
                    }
                    realInterceptorChain.setTargetInstance(objGenerate);
                    return chain.process();
                }
            }
        }
        return RouteResponse.assemble(RouteStatus.NOT_FOUND, String.format("Can't find a fragment that matches the given uri: %s", chain.getRequest().getUri().toString()));
    }
}
