package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityRingPushBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSwitchCompat b;
    public final ConstraintLayout c;
    public final RecyclerView d;
    public final View e;
    public final QSwitchCompat f;
    public final LayoutTitleBarBinding g;
    public final TextView h;
    public final TextView i;

    private ActivityRingPushBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSwitchCompat qSwitchCompat, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull View view, @NonNull QSwitchCompat qSwitchCompat2, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = qSwitchCompat;
        this.c = constraintLayout2;
        this.d = recyclerView;
        this.e = view;
        this.f = qSwitchCompat2;
        this.g = layoutTitleBarBinding;
        this.h = textView;
        this.i = textView2;
    }

    @NonNull
    public static ActivityRingPushBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.call_switch;
        QSwitchCompat qSwitchCompat = (QSwitchCompat) ViewBindings.findChildViewById(view, i);
        if (qSwitchCompat != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.push_rcv;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.ring_line_2))) != null) {
                i = R.id.sms_switch;
                QSwitchCompat qSwitchCompat2 = (QSwitchCompat) ViewBindings.findChildViewById(view, i);
                if (qSwitchCompat2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                    LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById2);
                    i = R.id.tv_call;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.tv_sms;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new ActivityRingPushBinding(constraintLayout, qSwitchCompat, constraintLayout, recyclerView, viewFindChildViewById, qSwitchCompat2, layoutTitleBarBindingBind, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityRingPushBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityRingPushBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ring_push, viewGroup, false);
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
