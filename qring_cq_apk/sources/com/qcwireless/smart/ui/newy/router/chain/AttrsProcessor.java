package com.qcwireless.smart.ui.newy.router.chain;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.qcwireless.smart.ui.newy.router.RealInterceptorChain;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import com.qcwireless.smart.ui.newy.router.RouteRequest;
import com.qcwireless.smart.ui.newy.router.RouteResponse;
import com.qcwireless.smart.ui.newy.router.RouteStatus;

/* JADX INFO: loaded from: classes4.dex */
public class AttrsProcessor implements RouteInterceptor {
    @SuppressLint({"WrongConstant"})
    private void assembleIntent(Intent intent, RouteRequest routeRequest) {
        if (routeRequest.getExtras() != null && !routeRequest.getExtras().isEmpty()) {
            intent.putExtras(routeRequest.getExtras());
        }
        if (routeRequest.getFlags() != 0) {
            intent.addFlags(routeRequest.getFlags());
        }
        if (routeRequest.getData() != null) {
            intent.setData(routeRequest.getData());
        }
        if (routeRequest.getType() != null) {
            intent.setType(routeRequest.getType());
        }
        if (routeRequest.getAction() != null) {
            intent.setAction(routeRequest.getAction());
        }
    }

    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor
    @NonNull
    public RouteResponse intercept(RouteInterceptor.Chain chain) {
        Bundle extras;
        Object targetInstance = ((RealInterceptorChain) chain).getTargetInstance();
        if (targetInstance instanceof Intent) {
            assembleIntent((Intent) targetInstance, chain.getRequest());
        } else if ((targetInstance instanceof Fragment) && (extras = chain.getRequest().getExtras()) != null && !extras.isEmpty()) {
            ((Fragment) targetInstance).setArguments(extras);
        }
        RouteResponse routeResponseAssemble = RouteResponse.assemble(RouteStatus.SUCCEED, null);
        if (targetInstance != null) {
            routeResponseAssemble.setResult(targetInstance);
        } else {
            routeResponseAssemble.setStatus(RouteStatus.FAILED);
        }
        return routeResponseAssemble;
    }
}
