package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class WebParentLayout extends FrameLayout implements Provider<AbsAgentWebUIController> {
    public static final String g = "WebParentLayout";
    public AbsAgentWebUIController a;
    public int b;
    public int c;
    public View d;
    public WebView e;
    public FrameLayout f;

    public WebParentLayout(@NonNull Context context) {
        this(context, null);
        LogUtils.i(g, "WebParentLayout");
    }

    private void createErrorLayout() {
        final FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackgroundColor(-1);
        frameLayout.setId(R.id.tv_sleep_rapid);
        View view = this.d;
        if (view == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            LogUtils.i(g, "mErrorLayoutRes:" + this.b);
            layoutInflaterFrom.inflate(this.b, (ViewGroup) frameLayout, true);
        } else {
            frameLayout.addView(view);
        }
        View view2 = (ViewStub) findViewById(R.id.daily_info);
        int iIndexOfChild = indexOfChild(view2);
        removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            this.f = frameLayout;
            addView(frameLayout, iIndexOfChild, layoutParams);
        } else {
            this.f = frameLayout;
            addView(frameLayout, iIndexOfChild);
        }
        frameLayout.setVisibility(0);
        int i = this.c;
        if (i != -1) {
            final View viewFindViewById = frameLayout.findViewById(i);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.agentweb.WebParentLayout.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        if (WebParentLayout.this.getWebView() != null) {
                            viewFindViewById.setClickable(false);
                            WebParentLayout.this.getWebView().reload();
                        }
                    }
                });
                return;
            } else if (LogUtils.isDebug()) {
                LogUtils.e(g, "ClickView is null , cannot bind accurate view to refresh or reload .");
            }
        }
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.agentweb.WebParentLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (WebParentLayout.this.getWebView() != null) {
                    frameLayout.setClickable(false);
                    WebParentLayout.this.getWebView().reload();
                }
            }
        });
    }

    public void bindController(AbsAgentWebUIController absAgentWebUIController) {
        this.a = absAgentWebUIController;
        absAgentWebUIController.bindWebParent(this, (Activity) getContext());
    }

    public void bindWebView(WebView webView) {
        if (this.e == null) {
            this.e = webView;
        }
    }

    public WebView getWebView() {
        return this.e;
    }

    public void hideErrorLayout() {
        View viewFindViewById = findViewById(R.id.icon_1);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public void setErrorLayoutRes(@LayoutRes int i, @IdRes int i2) {
        this.c = i2;
        if (i2 <= 0) {
            this.c = -1;
        }
        this.b = i;
        if (i <= 0) {
            this.b = R.layout.activity_about;
        }
    }

    public void setErrorView(@NonNull View view) {
        this.d = view;
    }

    public void showPageMainFrameError() {
        View viewFindViewById;
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        } else {
            createErrorLayout();
            frameLayout = this.f;
        }
        int i = this.c;
        if (i == -1 || (viewFindViewById = frameLayout.findViewById(i)) == null) {
            frameLayout.setClickable(true);
        } else {
            viewFindViewById.setClickable(true);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.qcwireless.smart.ui.config.agentweb.Provider
    public AbsAgentWebUIController provide() {
        return this.a;
    }

    public WebParentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public WebParentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = null;
        this.c = -1;
        this.f = null;
        if (context instanceof Activity) {
            this.b = R.layout.activity_about;
            return;
        }
        throw new IllegalArgumentException("WebParentLayout context must be activity or activity sub class .");
    }
}
