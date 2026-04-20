package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityMessagePushBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final View b;
    public final Group c;
    public final RecyclerView d;
    public final QSettingItemWithClickSystem e;
    public final LayoutTitleBarBinding f;
    public final TextView g;

    private ActivityMessagePushBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull Group group, @NonNull RecyclerView recyclerView, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = group;
        this.d = recyclerView;
        this.e = qSettingItemWithClickSystem;
        this.f = layoutTitleBarBinding;
        this.g = textView;
    }

    @NonNull
    public static ActivityMessagePushBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.line_2;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.message_push_group;
            Group group = (Group) ViewBindings.findChildViewById(view, i);
            if (group != null) {
                i = R.id.push_rcv;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.qc_message_switch;
                    QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                    if (qSettingItemWithClickSystem != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                        LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById);
                        i = R.id.tv_info_1;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new ActivityMessagePushBinding((ConstraintLayout) view, viewFindChildViewById2, group, recyclerView, qSettingItemWithClickSystem, layoutTitleBarBindingBind, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityMessagePushBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityMessagePushBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_message_push, viewGroup, false);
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
