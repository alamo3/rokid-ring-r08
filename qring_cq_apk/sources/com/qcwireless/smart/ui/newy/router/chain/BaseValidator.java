package com.qcwireless.smart.ui.newy.router.chain;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import com.qcwireless.smart.ui.newy.router.RouteResponse;
import com.qcwireless.smart.ui.newy.router.RouteStatus;

/* JADX INFO: loaded from: classes4.dex */
public class BaseValidator implements RouteInterceptor {
    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor
    @NonNull
    public RouteResponse intercept(RouteInterceptor.Chain chain) {
        if (chain.getRequest().getUri() == null) {
            return RouteResponse.assemble(RouteStatus.FAILED, "uri == null.");
        }
        return (chain.getSource() instanceof Context ? (Context) chain.getSource() : chain.getSource() instanceof Fragment ? ((Fragment) chain.getSource()).getContext() : null) == null ? RouteResponse.assemble(RouteStatus.FAILED, "Can't retrieve context from source.") : chain.process();
    }
}
