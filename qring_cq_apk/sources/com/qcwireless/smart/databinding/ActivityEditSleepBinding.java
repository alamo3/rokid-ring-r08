package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.RingEditSleepBarChart;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityEditSleepBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final RingEditSleepBarChart b;
    public final LayoutTitleBarBinding c;
    public final TextView d;
    public final TextView e;

    private ActivityEditSleepBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RingEditSleepBarChart ringEditSleepBarChart, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = ringEditSleepBarChart;
        this.c = layoutTitleBarBinding;
        this.d = textView;
        this.e = textView2;
    }

    @NonNull
    public static ActivityEditSleepBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.day_sleep_bar_view;
        RingEditSleepBarChart ringEditSleepBarChart = (RingEditSleepBarChart) ViewBindings.findChildViewById(view, i);
        if (ringEditSleepBarChart != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
            LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById);
            i = R.id.tv_edit_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.tv_sleep_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new ActivityEditSleepBinding((ConstraintLayout) view, ringEditSleepBarChart, layoutTitleBarBindingBind, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityEditSleepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityEditSleepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_edit_sleep, viewGroup, false);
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
