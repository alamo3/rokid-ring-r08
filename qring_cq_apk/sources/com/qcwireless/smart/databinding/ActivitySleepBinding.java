package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivitySleepBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final QSwitchButtonView c;
    public final LayoutTitleBarBinding d;

    private ActivitySleepBinding(@NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull QSwitchButtonView qSwitchButtonView, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = qSwitchButtonView;
        this.d = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivitySleepBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.sleepContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.sleep_qsv_view;
            QSwitchButtonView qSwitchButtonView = (QSwitchButtonView) ViewBindings.findChildViewById(view, i);
            if (qSwitchButtonView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                return new ActivitySleepBinding((ConstraintLayout) view, frameLayout, qSwitchButtonView, LayoutTitleBarBinding.bind(viewFindChildViewById));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySleepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivitySleepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_sleep, viewGroup, false);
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
