package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityEcgGuildMeasureBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final NestedScrollView b;
    public final LayoutTitleBarBinding c;

    private ActivityEcgGuildMeasureBinding(@NonNull ConstraintLayout constraintLayout, @NonNull NestedScrollView nestedScrollView, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = nestedScrollView;
        this.c = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivityEcgGuildMeasureBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.csl_info_view;
        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
        if (nestedScrollView == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivityEcgGuildMeasureBinding((ConstraintLayout) view, nestedScrollView, LayoutTitleBarBinding.bind(viewFindChildViewById));
    }

    @NonNull
    public static ActivityEcgGuildMeasureBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityEcgGuildMeasureBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ecg_guild_measure, viewGroup, false);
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
