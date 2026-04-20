package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.qcwireless.smart.ui.config.agentweb.DefaultWebClient;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class AgentWeb {
    public static final String E = "AgentWeb";
    public MiddlewareWebClientBase A;
    public MiddlewareWebChromeBase B;
    public EventInterceptor C;
    public JsInterfaceHolder D;
    public Activity a;
    public ViewGroup b;
    public WebCreator c;
    public IAgentWebSettings d;
    public AgentWeb e;
    public IndicatorController f;
    public WebChromeClient g;
    public WebViewClient h;
    public boolean i;
    public IEventHandler j;
    public ArrayMap k;
    public int l;
    public WebListenerManager m;
    public WebSecurityController n;
    public WebSecurityCheckLogic o;
    public android.webkit.WebChromeClient p;
    public SecurityType q;
    public AgentWebJsInterfaceCompat r;
    public JsAccessEntrace s;
    public IUrlLoader t;
    public WebLifeCycle u;
    public IVideo v;
    public boolean w;
    public PermissionInterceptor x;
    public boolean y;
    public int z;

    public static class CommonBuilder {
        public AgentBuilder a;

        public CommonBuilder(AgentBuilder agentBuilder) {
            this.a = agentBuilder;
        }

        public CommonBuilder addJavascriptInterface(@NonNull String str, @NonNull Object obj) {
            this.a.addJavaObject(str, obj);
            return this;
        }

        public CommonBuilder additionalHttpHeader(String str, String str2, String str3) {
            this.a.addHeader(str, str2, str3);
            return this;
        }

        public CommonBuilder closeWebViewClientHelper() {
            this.a.u = false;
            return this;
        }

        public PreAgentWeb createAgentWeb() {
            return this.a.buildAgentWeb();
        }

        public CommonBuilder interceptUnkownUrl() {
            this.a.z = true;
            return this;
        }

        public CommonBuilder isInterceptUnkownUrl(boolean z) {
            this.a.z = z;
            return this;
        }

        public CommonBuilder setAgentWebUIController(@Nullable AgentWebUIControllerImplBase agentWebUIControllerImplBase) {
            this.a.x = agentWebUIControllerImplBase;
            return this;
        }

        public CommonBuilder setAgentWebWebSettings(@Nullable IAgentWebSettings iAgentWebSettings) {
            this.a.m = iAgentWebSettings;
            return this;
        }

        public CommonBuilder setEventHanadler(@Nullable IEventHandler iEventHandler) {
            this.a.p = iEventHandler;
            return this;
        }

        public CommonBuilder setMainFrameErrorView(@NonNull View view) {
            this.a.E = view;
            return this;
        }

        public CommonBuilder setOpenOtherPageWays(@Nullable DefaultWebClient.OpenOtherPageWays openOtherPageWays) {
            this.a.y = openOtherPageWays;
            return this;
        }

        public CommonBuilder setPermissionInterceptor(@Nullable PermissionInterceptor permissionInterceptor) {
            this.a.w = permissionInterceptor;
            return this;
        }

        public CommonBuilder setSecurityType(@NonNull SecurityType securityType) {
            this.a.s = securityType;
            return this;
        }

        public CommonBuilder setWebChromeClient(@Nullable WebChromeClient webChromeClient) {
            this.a.k = webChromeClient;
            return this;
        }

        public CommonBuilder setWebLayout(@Nullable IWebLayout iWebLayout) {
            this.a.v = iWebLayout;
            return this;
        }

        public CommonBuilder setWebView(@Nullable WebView webView) {
            this.a.t = webView;
            return this;
        }

        public CommonBuilder setWebViewClient(@Nullable WebViewClient webViewClient) {
            this.a.j = webViewClient;
            return this;
        }

        public CommonBuilder useMiddlewareWebChrome(@NonNull MiddlewareWebChromeBase middlewareWebChromeBase) {
            if (middlewareWebChromeBase == null) {
                return this;
            }
            if (this.a.C == null) {
                AgentBuilder agentBuilder = this.a;
                agentBuilder.D = middlewareWebChromeBase;
                agentBuilder.C = middlewareWebChromeBase;
            } else {
                this.a.D.enq(middlewareWebChromeBase);
                this.a.D = middlewareWebChromeBase;
            }
            return this;
        }

        public CommonBuilder useMiddlewareWebClient(@NonNull MiddlewareWebClientBase middlewareWebClientBase) {
            if (middlewareWebClientBase == null) {
                return this;
            }
            if (this.a.A == null) {
                AgentBuilder agentBuilder = this.a;
                agentBuilder.B = middlewareWebClientBase;
                agentBuilder.A = middlewareWebClientBase;
            } else {
                this.a.B.enq(middlewareWebClientBase);
                this.a.B = middlewareWebClientBase;
            }
            return this;
        }

        public CommonBuilder additionalHttpHeader(String str, Map<String, String> map) {
            this.a.addHeader(str, map);
            return this;
        }

        public CommonBuilder setMainFrameErrorView(@LayoutRes int i, @IdRes int i2) {
            this.a.F = i;
            this.a.G = i2;
            return this;
        }
    }

    public static final class PermissionInterceptorWrapper implements PermissionInterceptor {
        public WeakReference a;

        @Override // com.qcwireless.smart.ui.config.agentweb.PermissionInterceptor
        public boolean intercept(String str, String[] strArr, String str2) {
            if (this.a.get() == null) {
                return false;
            }
            return ((PermissionInterceptor) this.a.get()).intercept(str, strArr, str2);
        }

        private PermissionInterceptorWrapper(PermissionInterceptor permissionInterceptor) {
            this.a = new WeakReference(permissionInterceptor);
        }
    }

    public static class PreAgentWeb {
        public AgentWeb a;
        public boolean b = false;

        public PreAgentWeb(AgentWeb agentWeb) {
            this.a = agentWeb;
        }

        public AgentWeb get() {
            ready();
            return this.a;
        }

        public AgentWeb go(@Nullable String str) {
            if (!this.b) {
                ready();
            }
            return this.a.go(str);
        }

        public PreAgentWeb ready() {
            if (!this.b) {
                this.a.ready();
                this.b = true;
            }
            return this;
        }
    }

    public enum SecurityType {
        DEFAULT_CHECK,
        STRICT_CHECK
    }

    private WebCreator configWebCreator(BaseIndicatorView baseIndicatorView, int i, ViewGroup.LayoutParams layoutParams, int i2, int i3, WebView webView, IWebLayout iWebLayout) {
        return (baseIndicatorView == null || !this.i) ? this.i ? new DefaultWebCreator(this.a, this.b, layoutParams, i, i2, i3, webView, iWebLayout) : new DefaultWebCreator(this.a, this.b, layoutParams, i, webView, iWebLayout) : new DefaultWebCreator(this.a, this.b, layoutParams, i, baseIndicatorView, webView, iWebLayout);
    }

    private void doCompat() {
        ArrayMap arrayMap = this.k;
        AgentWebJsInterfaceCompat agentWebJsInterfaceCompat = new AgentWebJsInterfaceCompat(this, this.a);
        this.r = agentWebJsInterfaceCompat;
        arrayMap.put("agentWeb", agentWebJsInterfaceCompat);
    }

    private void doSafeCheck() {
        WebSecurityCheckLogic webSecurityLogicImpl = this.o;
        if (webSecurityLogicImpl == null) {
            webSecurityLogicImpl = WebSecurityLogicImpl.getInstance(this.c.getWebViewType());
            this.o = webSecurityLogicImpl;
        }
        this.n.check(webSecurityLogicImpl);
    }

    private android.webkit.WebChromeClient getChromeClient() {
        IndicatorController indicatorControllerInJectIndicator = this.f;
        if (indicatorControllerInJectIndicator == null) {
            indicatorControllerInJectIndicator = IndicatorHandler.getInstance().inJectIndicator(this.c.offer());
        }
        IndicatorController indicatorController = indicatorControllerInJectIndicator;
        Activity activity = this.a;
        this.f = indicatorController;
        IVideo iVideo = getIVideo();
        this.v = iVideo;
        DefaultChromeClient defaultChromeClient = new DefaultChromeClient(activity, indicatorController, null, iVideo, this.x, this.c.getWebView());
        LogUtils.i(E, "WebChromeClient:" + this.g);
        MiddlewareWebChromeBase middlewareWebChromeBase = this.B;
        WebChromeClient webChromeClient = this.g;
        if (webChromeClient != null) {
            webChromeClient.enq(middlewareWebChromeBase);
            middlewareWebChromeBase = this.g;
        }
        if (middlewareWebChromeBase == null) {
            this.p = defaultChromeClient;
            return defaultChromeClient;
        }
        int i = 1;
        MiddlewareWebChromeBase next = middlewareWebChromeBase;
        while (next.next() != null) {
            next = next.next();
            i++;
        }
        LogUtils.i(E, "MiddlewareWebClientBase middleware count:" + i);
        next.setDelegate(defaultChromeClient);
        this.p = middlewareWebChromeBase;
        return middlewareWebChromeBase;
    }

    private IVideo getIVideo() {
        IVideo iVideo = this.v;
        return iVideo == null ? new VideoImpl(this.a, this.c.getWebView()) : iVideo;
    }

    private EventInterceptor getInterceptor() {
        EventInterceptor eventInterceptor = this.C;
        if (eventInterceptor != null) {
            return eventInterceptor;
        }
        IVideo iVideo = this.v;
        if (!(iVideo instanceof VideoImpl)) {
            return null;
        }
        EventInterceptor eventInterceptor2 = (EventInterceptor) iVideo;
        this.C = eventInterceptor2;
        return eventInterceptor2;
    }

    private android.webkit.WebViewClient getWebViewClient() {
        LogUtils.i(E, "getDelegate:" + this.A);
        DefaultWebClient defaultWebClientBuild = DefaultWebClient.createBuilder().setActivity(this.a).setWebClientHelper(this.w).setPermissionInterceptor(this.x).setWebView(this.c.getWebView()).setInterceptUnkownUrl(this.y).setUrlHandleWays(this.z).build();
        MiddlewareWebClientBase middlewareWebClientBase = this.A;
        WebViewClient webViewClient = this.h;
        if (webViewClient != null) {
            webViewClient.enq(middlewareWebClientBase);
            middlewareWebClientBase = this.h;
        }
        if (middlewareWebClientBase == null) {
            return defaultWebClientBuild;
        }
        int i = 1;
        MiddlewareWebClientBase next = middlewareWebClientBase;
        while (next.next() != null) {
            next = next.next();
            i++;
        }
        LogUtils.i(E, "MiddlewareWebClientBase middleware count:" + i);
        next.setDelegate(defaultWebClientBuild);
        return middlewareWebClientBase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AgentWeb go(String str) {
        IndicatorController indicatorController;
        getUrlLoader().loadUrl(str);
        if (!TextUtils.isEmpty(str) && (indicatorController = getIndicatorController()) != null && indicatorController.offerIndicator() != null) {
            getIndicatorController().offerIndicator().show();
        }
        return this;
    }

    private void init() {
        doCompat();
        doSafeCheck();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AgentWeb ready() {
        AgentWebConfig.initCookiesManager(this.a.getApplicationContext());
        IAgentWebSettings absAgentWebSettings = this.d;
        if (absAgentWebSettings == null) {
            absAgentWebSettings = AbsAgentWebSettings.getInstance();
            this.d = absAgentWebSettings;
        }
        boolean z = absAgentWebSettings instanceof AbsAgentWebSettings;
        if (z) {
            ((AbsAgentWebSettings) absAgentWebSettings).bindAgentWeb(this);
        }
        if (this.m == null && z) {
            this.m = (WebListenerManager) absAgentWebSettings;
        }
        absAgentWebSettings.toSetting(this.c.getWebView());
        if (this.D == null) {
            this.D = JsInterfaceHolderImpl.getJsInterfaceHolder(this.c, this.q);
        }
        LogUtils.i(E, "mJavaObjects:" + this.k.size());
        ArrayMap arrayMap = this.k;
        if (arrayMap != null && !arrayMap.isEmpty()) {
            this.D.addJavaObjects(this.k);
        }
        WebListenerManager webListenerManager = this.m;
        if (webListenerManager != null) {
            webListenerManager.setDownloader(this.c.getWebView(), null);
            this.m.setWebChromeClient(this.c.getWebView(), getChromeClient());
            this.m.setWebViewClient(this.c.getWebView(), getWebViewClient());
        }
        return this;
    }

    public static AgentBuilder with(@NonNull Activity activity) {
        if (activity != null) {
            return new AgentBuilder(activity);
        }
        throw new NullPointerException("activity can not be null .");
    }

    public boolean back() {
        if (this.j == null) {
            this.j = EventHandlerImpl.getInstantce(this.c.getWebView(), getInterceptor());
        }
        return this.j.back();
    }

    public AgentWeb clearWebCache() {
        if (getWebCreator().getWebView() != null) {
            AgentWebUtils.clearWebViewAllCache(this.a, getWebCreator().getWebView());
        } else {
            AgentWebUtils.clearWebViewAllCache(this.a);
        }
        return this;
    }

    public void destroy() {
        this.u.onDestroy();
    }

    public Activity getActivity() {
        return this.a;
    }

    public IAgentWebSettings getAgentWebSettings() {
        return this.d;
    }

    public IEventHandler getIEventHandler() {
        IEventHandler iEventHandler = this.j;
        if (iEventHandler != null) {
            return iEventHandler;
        }
        EventHandlerImpl instantce = EventHandlerImpl.getInstantce(this.c.getWebView(), getInterceptor());
        this.j = instantce;
        return instantce;
    }

    public IndicatorController getIndicatorController() {
        return this.f;
    }

    public JsAccessEntrace getJsAccessEntrace() {
        JsAccessEntrace jsAccessEntrace = this.s;
        if (jsAccessEntrace != null) {
            return jsAccessEntrace;
        }
        JsAccessEntraceImpl jsAccessEntraceImpl = JsAccessEntraceImpl.getInstance(this.c.getWebView());
        this.s = jsAccessEntraceImpl;
        return jsAccessEntraceImpl;
    }

    public JsInterfaceHolder getJsInterfaceHolder() {
        return this.D;
    }

    public PermissionInterceptor getPermissionInterceptor() {
        return this.x;
    }

    public IUrlLoader getUrlLoader() {
        return this.t;
    }

    public WebCreator getWebCreator() {
        return this.c;
    }

    public WebLifeCycle getWebLifeCycle() {
        return this.u;
    }

    public boolean handleKeyEvent(int i, KeyEvent keyEvent) {
        if (this.j == null) {
            this.j = EventHandlerImpl.getInstantce(this.c.getWebView(), getInterceptor());
        }
        return this.j.onKeyDown(i, keyEvent);
    }

    private AgentWeb(AgentBuilder agentBuilder) {
        byte b = 0;
        this.e = null;
        this.k = new ArrayMap();
        this.l = 0;
        this.n = null;
        this.o = null;
        this.q = SecurityType.DEFAULT_CHECK;
        this.r = null;
        this.s = null;
        this.t = null;
        this.v = null;
        this.w = true;
        this.y = true;
        this.z = -1;
        this.D = null;
        this.l = agentBuilder.H;
        this.a = agentBuilder.a;
        this.b = agentBuilder.c;
        this.j = agentBuilder.p;
        this.i = agentBuilder.h;
        this.c = agentBuilder.n == null ? configWebCreator(agentBuilder.f, agentBuilder.e, agentBuilder.i, agentBuilder.l, agentBuilder.q, agentBuilder.t, agentBuilder.v) : agentBuilder.n;
        this.f = agentBuilder.g;
        this.g = agentBuilder.k;
        this.h = agentBuilder.j;
        this.e = this;
        this.d = agentBuilder.m;
        if (agentBuilder.r != null && !agentBuilder.r.isEmpty()) {
            this.k.putAll((Map) agentBuilder.r);
            LogUtils.i(E, "mJavaObject size:" + this.k.size());
        }
        this.x = agentBuilder.w != null ? new PermissionInterceptorWrapper(agentBuilder.w) : null;
        this.q = agentBuilder.s;
        this.t = new UrlLoaderImpl(this.c.create().getWebView(), agentBuilder.o);
        if (this.c.getWebParentLayout() instanceof WebParentLayout) {
            WebParentLayout webParentLayout = (WebParentLayout) this.c.getWebParentLayout();
            webParentLayout.bindController(agentBuilder.x == null ? AgentWebUIControllerImplBase.build() : agentBuilder.x);
            webParentLayout.setErrorLayoutRes(agentBuilder.F, agentBuilder.G);
            webParentLayout.setErrorView(agentBuilder.E);
        }
        this.u = new DefaultWebLifeCycleImpl(this.c.getWebView());
        this.n = new WebSecurityControllerImpl(this.c.getWebView(), this.e.k, this.q);
        this.w = agentBuilder.u;
        this.y = agentBuilder.z;
        if (agentBuilder.y != null) {
            this.z = agentBuilder.y.code;
        }
        this.A = agentBuilder.A;
        this.B = agentBuilder.C;
        init();
    }

    public static final class AgentBuilder {
        public MiddlewareWebClientBase A;
        public MiddlewareWebClientBase B;
        public View E;
        public int F;
        public int G;
        public Activity a;
        public Fragment b;
        public ViewGroup c;
        public boolean d;
        public BaseIndicatorView f;
        public WebViewClient j;
        public WebChromeClient k;
        public IAgentWebSettings m;
        public WebCreator n;
        public IEventHandler p;
        public ArrayMap r;
        public WebView t;
        public AbsAgentWebUIController x;
        public int e = -1;
        public IndicatorController g = null;
        public boolean h = true;
        public ViewGroup.LayoutParams i = null;
        public int l = -1;
        public HttpHeaders o = null;
        public int q = -1;
        public SecurityType s = SecurityType.DEFAULT_CHECK;
        public boolean u = true;
        public IWebLayout v = null;
        public PermissionInterceptor w = null;
        public DefaultWebClient.OpenOtherPageWays y = null;
        public boolean z = true;
        public MiddlewareWebChromeBase C = null;
        public MiddlewareWebChromeBase D = null;
        public int H = 0;

        public AgentBuilder(@NonNull Activity activity, @NonNull Fragment fragment) {
            this.a = activity;
            this.b = fragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addHeader(String str, String str2, String str3) {
            if (this.o == null) {
                this.o = HttpHeaders.create();
            }
            this.o.additionalHttpHeader(str, str2, str3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addJavaObject(String str, Object obj) {
            if (this.r == null) {
                this.r = new ArrayMap();
            }
            this.r.put(str, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public PreAgentWeb buildAgentWeb() {
            if (this.H == 1 && this.c == null) {
                throw new NullPointerException("ViewGroup is null,Please check your parameters .");
            }
            return new PreAgentWeb(HookManager.hookAgentWeb(new AgentWeb(this), this));
        }

        public IndicatorBuilder setAgentWebParent(@NonNull ViewGroup viewGroup, @NonNull ViewGroup.LayoutParams layoutParams) {
            this.c = viewGroup;
            this.i = layoutParams;
            return new IndicatorBuilder(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addHeader(String str, Map<String, String> map) {
            if (this.o == null) {
                this.o = HttpHeaders.create();
            }
            this.o.additionalHttpHeaders(str, map);
        }

        public IndicatorBuilder setAgentWebParent(@NonNull ViewGroup viewGroup, int i, @NonNull ViewGroup.LayoutParams layoutParams) {
            this.c = viewGroup;
            this.i = layoutParams;
            this.e = i;
            return new IndicatorBuilder(this);
        }

        public AgentBuilder(@NonNull Activity activity) {
            this.a = activity;
        }
    }

    public static class IndicatorBuilder {
        public AgentBuilder a;

        public IndicatorBuilder(AgentBuilder agentBuilder) {
            this.a = agentBuilder;
        }

        public CommonBuilder closeIndicator() {
            this.a.h = false;
            this.a.l = -1;
            this.a.q = -1;
            return new CommonBuilder(this.a);
        }

        public CommonBuilder setCustomIndicator(@NonNull BaseIndicatorView baseIndicatorView) {
            if (baseIndicatorView != null) {
                this.a.h = true;
                this.a.f = baseIndicatorView;
                this.a.d = false;
            } else {
                this.a.h = true;
                this.a.d = true;
            }
            return new CommonBuilder(this.a);
        }

        public CommonBuilder useDefaultIndicator(int i) {
            this.a.h = true;
            this.a.l = i;
            return new CommonBuilder(this.a);
        }

        public CommonBuilder useDefaultIndicator() {
            this.a.h = true;
            return new CommonBuilder(this.a);
        }

        public CommonBuilder useDefaultIndicator(@ColorInt int i, int i2) {
            this.a.l = i;
            this.a.q = i2;
            return new CommonBuilder(this.a);
        }
    }

    public static AgentBuilder with(@NonNull Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return new AgentBuilder(activity, fragment);
        }
        throw new NullPointerException("activity can not be null .");
    }
}
