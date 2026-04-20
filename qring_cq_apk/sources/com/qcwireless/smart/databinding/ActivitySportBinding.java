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
public final class ActivitySportBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSwitchButtonView b;
    public final FrameLayout c;
    public final LayoutTitleBarBinding d;

    private ActivitySportBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSwitchButtonView qSwitchButtonView, @NonNull FrameLayout frameLayout, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = qSwitchButtonView;
        this.c = frameLayout;
        this.d = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivitySportBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.qsv_view;
        QSwitchButtonView qSwitchButtonView = (QSwitchButtonView) ViewBindings.findChildViewById(view, i);
        if (qSwitchButtonView != null) {
            i = R.id.sportContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                return new ActivitySportBinding((ConstraintLayout) view, qSwitchButtonView, frameLayout, LayoutTitleBarBinding.bind(viewFindChildViewById));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySportBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivitySportBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_sport, viewGroup, false);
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
