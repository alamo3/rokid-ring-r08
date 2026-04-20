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
public final class FragmentStepBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final View b;
    public final FrameLayout c;
    public final QSwitchButtonView d;
    public final LayoutTitleBarBinding e;

    private FragmentStepBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull FrameLayout frameLayout, @NonNull QSwitchButtonView qSwitchButtonView, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = view;
        this.c = frameLayout;
        this.d = qSwitchButtonView;
        this.e = layoutTitleBarBinding;
    }

    @NonNull
    public static FragmentStepBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.status_bar_view;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.stepContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.step_qsv_view;
                QSwitchButtonView qSwitchButtonView = (QSwitchButtonView) ViewBindings.findChildViewById(view, i);
                if (qSwitchButtonView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                    return new FragmentStepBinding((ConstraintLayout) view, viewFindChildViewById2, frameLayout, qSwitchButtonView, LayoutTitleBarBinding.bind(viewFindChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentStepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentStepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_step, viewGroup, false);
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
