package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.jsbridge.CustomWebView;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityWebGameBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final Button b;
    public final ConstraintLayout c;
    public final LayoutTitleBarBinding d;
    public final CustomWebView e;

    private ActivityWebGameBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull CustomWebView customWebView) {
        this.a = constraintLayout;
        this.b = button;
        this.c = constraintLayout2;
        this.d = layoutTitleBarBinding;
        this.e = customWebView;
    }

    @NonNull
    public static ActivityWebGameBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.btn_send;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.ctl;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById);
                i = R.id.webView;
                CustomWebView customWebView = (CustomWebView) ViewBindings.findChildViewById(view, i);
                if (customWebView != null) {
                    return new ActivityWebGameBinding((ConstraintLayout) view, button, constraintLayout, layoutTitleBarBindingBind, customWebView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityWebGameBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityWebGameBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_web_game, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
