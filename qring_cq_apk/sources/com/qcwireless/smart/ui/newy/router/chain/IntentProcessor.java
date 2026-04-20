package com.qcwireless.smart.ui.newy.router.chain;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.qcwireless.smart.ui.newy.router.AptHub;
import com.qcwireless.smart.ui.newy.router.MatcherRegistry;
import com.qcwireless.smart.ui.newy.router.RealInterceptorChain;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import com.qcwireless.smart.ui.newy.router.RouteRequest;
import com.qcwireless.smart.ui.newy.router.RouteResponse;
import com.qcwireless.smart.ui.newy.router.RouteStatus;
import com.qcwireless.smart.ui.newy.router.matcher.AbsExplicitMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.AbsImplicitMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher;
import com.qcwireless.smart.ui.newy.router.util.RLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class IntentProcessor implements RouteInterceptor {
    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor
    @NonNull
    public RouteResponse intercept(RouteInterceptor.Chain chain) {
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        RouteRequest request = chain.getRequest();
        Map map = AptHub.b;
        Intent intent = null;
        if (!map.isEmpty()) {
            List<AbsMatcher> matcher = MatcherRegistry.getMatcher();
            List<AbsExplicitMatcher> explicitMatcher = MatcherRegistry.getExplicitMatcher();
            Set<Map.Entry> setEntrySet = map.entrySet();
            if (request.isSkipImplicitMatcher()) {
                matcher = explicitMatcher;
            }
            Iterator<AbsMatcher> it = matcher.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbsMatcher next = it.next();
                if (!(next instanceof AbsImplicitMatcher)) {
                    for (Map.Entry entry : setEntrySet) {
                        if (next.match(chain.getContext(), request.getUri(), (String) entry.getKey(), request)) {
                            RLog.i(String.format("{uri=%s, matcher=%s}", chain.getRequest().getUri(), next.getClass().getCanonicalName()));
                            realInterceptorChain.setTargetClass((Class) entry.getValue());
                            Object objGenerate = next.generate(chain.getContext(), request.getUri(), (Class) entry.getValue());
                            if (!(objGenerate instanceof Intent)) {
                                return RouteResponse.assemble(RouteStatus.FAILED, String.format("The matcher can't generate an intent for uri: %s", request.getUri().toString()));
                            }
                            intent = (Intent) objGenerate;
                            realInterceptorChain.setTargetInstance(intent);
                        }
                    }
                } else if (next.match(chain.getContext(), request.getUri(), null, request)) {
                    RLog.i(String.format("{uri=%s, matcher=%s}", chain.getRequest().getUri(), next.getClass().getCanonicalName()));
                    realInterceptorChain.setTargetClass(null);
                    Object objGenerate2 = next.generate(chain.getContext(), request.getUri(), null);
                    if (!(objGenerate2 instanceof Intent)) {
                        return RouteResponse.assemble(RouteStatus.FAILED, String.format("The matcher can't generate an intent for uri: %s", request.getUri().toString()));
                    }
                    intent = (Intent) objGenerate2;
                    realInterceptorChain.setTargetInstance(intent);
                }
            }
        } else {
            Iterator<AbsImplicitMatcher> it2 = MatcherRegistry.getImplicitMatcher().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbsImplicitMatcher next2 = it2.next();
                if (next2.match(chain.getContext(), request.getUri(), null, request)) {
                    RLog.i(String.format("{uri=%s, matcher=%s}", chain.getRequest().getUri(), next2.getClass().getCanonicalName()));
                    realInterceptorChain.setTargetClass(null);
                    Object objGenerate3 = next2.generate(chain.getContext(), request.getUri(), null);
                    if (!(objGenerate3 instanceof Intent)) {
                        return RouteResponse.assemble(RouteStatus.FAILED, String.format("The matcher can't generate an intent for uri: %s", request.getUri().toString()));
                    }
                    intent = (Intent) objGenerate3;
                    realInterceptorChain.setTargetInstance(intent);
                }
            }
        }
        return intent == null ? RouteResponse.assemble(RouteStatus.NOT_FOUND, String.format("Can't find an activity that matches the given uri: %s", request.getUri().toString())) : chain.process();
    }
}
