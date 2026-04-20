package com.qcwireless.smart.ui.newy.router;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.qcwireless.smart.ui.newy.router.chain.AppInterceptorsHandler;
import com.qcwireless.smart.ui.newy.router.chain.AttrsProcessor;
import com.qcwireless.smart.ui.newy.router.chain.BaseValidator;
import com.qcwireless.smart.ui.newy.router.chain.FragmentProcessor;
import com.qcwireless.smart.ui.newy.router.chain.FragmentValidator;
import com.qcwireless.smart.ui.newy.router.chain.IntentProcessor;
import com.qcwireless.smart.ui.newy.router.chain.IntentValidator;
import com.qcwireless.smart.ui.newy.router.util.RLog;
import java.util.Collections;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
final class RealRouter extends AbsRouter {
    public static final ThreadLocal i = new ThreadLocal<RealRouter>() { // from class: com.qcwireless.smart.ui.newy.router.RealRouter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public RealRouter initialValue() {
            return new RealRouter();
        }
    };
    public final RouteInterceptor b;
    public final RouteInterceptor c;
    public final RouteInterceptor d;
    public final RouteInterceptor e;
    public final RouteInterceptor f;
    public final RouteInterceptor g;
    public final RouteInterceptor h;

    private void callback(RouteResponse routeResponse) {
        if (routeResponse.getStatus() != RouteStatus.SUCCEED) {
            RLog.w(routeResponse.getMessage());
        }
        if (this.a.getRouteCallback() != null) {
            this.a.getRouteCallback().callback(routeResponse.getStatus(), this.a.getUri(), routeResponse.getMessage());
        }
    }

    public static RealRouter getInstance() {
        return (RealRouter) i.get();
    }

    @Override // com.qcwireless.smart.ui.newy.router.AbsRouter, com.qcwireless.smart.ui.newy.router.IRouter
    public Fragment getFragment(@NonNull Object obj) {
        LinkedList linkedList = new LinkedList();
        Collections.addAll(linkedList, this.b, this.d, this.f, this.g, this.h);
        RouteResponse routeResponseProcess = new RealInterceptorChain(obj, this.a, linkedList).process();
        callback(routeResponseProcess);
        return (Fragment) routeResponseProcess.getResult();
    }

    @Override // com.qcwireless.smart.ui.newy.router.AbsRouter, com.qcwireless.smart.ui.newy.router.IRouter
    public Intent getIntent(@NonNull Object obj) {
        LinkedList linkedList = new LinkedList();
        Collections.addAll(linkedList, this.b, this.c, this.e, this.g, this.h);
        RouteResponse routeResponseProcess = new RealInterceptorChain(obj, this.a, linkedList).process();
        callback(routeResponseProcess);
        return (Intent) routeResponseProcess.getResult();
    }

    @Override // com.qcwireless.smart.ui.newy.router.AbsRouter, com.qcwireless.smart.ui.newy.router.IRouter
    public void go(Context context) {
        Intent intent = getIntent(context);
        if (intent != null) {
            Bundle activityOptionsBundle = this.a.getActivityOptionsBundle();
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
                context.startActivity(intent, activityOptionsBundle);
                return;
            }
            Activity activity = (Activity) context;
            activity.startActivityForResult(intent, this.a.getRequestCode(), activityOptionsBundle);
            if (this.a.getEnterAnim() < 0 || this.a.getExitAnim() < 0) {
                return;
            }
            activity.overridePendingTransition(this.a.getEnterAnim(), this.a.getExitAnim());
        }
    }

    private RealRouter() {
        this.b = new BaseValidator();
        this.c = new IntentValidator();
        this.d = new FragmentValidator();
        this.e = new IntentProcessor();
        this.f = new FragmentProcessor();
        this.g = new AppInterceptorsHandler();
        this.h = new AttrsProcessor();
    }

    @Override // com.qcwireless.smart.ui.newy.router.AbsRouter, com.qcwireless.smart.ui.newy.router.IRouter
    public void go(Fragment fragment) {
        Intent intent = getIntent(fragment);
        if (intent != null) {
            Bundle activityOptionsBundle = this.a.getActivityOptionsBundle();
            if (this.a.getRequestCode() < 0) {
                fragment.startActivity(intent, activityOptionsBundle);
            } else {
                fragment.startActivityForResult(intent, this.a.getRequestCode(), activityOptionsBundle);
            }
            if (this.a.getEnterAnim() < 0 || this.a.getExitAnim() < 0 || fragment.getActivity() == null) {
                return;
            }
            fragment.getActivity().overridePendingTransition(this.a.getEnterAnim(), this.a.getExitAnim());
        }
    }
}
