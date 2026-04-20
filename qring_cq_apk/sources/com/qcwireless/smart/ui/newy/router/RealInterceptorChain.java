package com.qcwireless.smart.ui.newy.router;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.qcwireless.smart.ui.newy.router.RouteInterceptor;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class RealInterceptorChain implements RouteInterceptor.Chain {
    public final Object a;
    public final RouteRequest b;
    public final List c;
    public Class d;
    public Object e;

    public RealInterceptorChain(@NonNull Object obj, @NonNull RouteRequest routeRequest, @NonNull List<RouteInterceptor> list) {
        this.a = obj;
        this.b = routeRequest;
        this.c = list;
    }

    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor.Chain
    @NonNull
    public Context getContext() {
        Object obj = this.a;
        if (obj instanceof Context) {
            return (Context) obj;
        }
        if (obj instanceof Fragment) {
            return ((Fragment) obj).requireContext();
        }
        return null;
    }

    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor.Chain
    @Nullable
    public Fragment getFragment() {
        Object obj = this.a;
        if (obj instanceof Fragment) {
            return (Fragment) obj;
        }
        return null;
    }

    @NonNull
    public List<RouteInterceptor> getInterceptors() {
        return this.c;
    }

    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor.Chain
    @NonNull
    public RouteRequest getRequest() {
        return this.b;
    }

    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor.Chain
    @NonNull
    public Object getSource() {
        return this.a;
    }

    @Nullable
    public Class<?> getTargetClass() {
        return this.d;
    }

    @Nullable
    public Object getTargetInstance() {
        return this.e;
    }

    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor.Chain
    @NonNull
    public RouteResponse intercept() {
        return RouteResponse.assemble(RouteStatus.INTERCEPTED, null);
    }

    @Override // com.qcwireless.smart.ui.newy.router.RouteInterceptor.Chain
    @NonNull
    public RouteResponse process() {
        if (!this.c.isEmpty()) {
            return ((RouteInterceptor) this.c.remove(0)).intercept(this);
        }
        RouteResponse routeResponseAssemble = RouteResponse.assemble(RouteStatus.SUCCEED, null);
        Object obj = this.e;
        if (obj != null) {
            routeResponseAssemble.setResult(obj);
        } else {
            routeResponseAssemble.setStatus(RouteStatus.FAILED);
        }
        return routeResponseAssemble;
    }

    public void setTargetClass(@Nullable Class<?> cls) {
        this.d = cls;
    }

    public void setTargetInstance(@Nullable Object obj) {
        this.e = obj;
    }
}
