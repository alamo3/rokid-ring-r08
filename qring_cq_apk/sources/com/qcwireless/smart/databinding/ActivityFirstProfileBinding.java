package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.ucenter.NoScrollViewPager;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityFirstProfileBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final ProgressBar b;
    public final LayoutTitleBarBinding c;
    public final NoScrollViewPager d;

    private ActivityFirstProfileBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ProgressBar progressBar, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull NoScrollViewPager noScrollViewPager) {
        this.a = constraintLayout;
        this.b = progressBar;
        this.c = layoutTitleBarBinding;
        this.d = noScrollViewPager;
    }

    @NonNull
    public static ActivityFirstProfileBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.progress_bar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
        if (progressBar != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
            LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById);
            int i2 = R.id.vp2;
            NoScrollViewPager noScrollViewPager = (NoScrollViewPager) ViewBindings.findChildViewById(view, i2);
            if (noScrollViewPager != null) {
                return new ActivityFirstProfileBinding((ConstraintLayout) view, progressBar, layoutTitleBarBindingBind, noScrollViewPager);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityFirstProfileBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityFirstProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_first_profile, viewGroup, false);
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
