package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClick;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityDisturbBinding implements ViewBinding {
    public final LinearLayout a;
    public final Group b;
    public final View c;
    public final QSettingItem d;
    public final QSettingItem e;
    public final QSettingItemWithClick f;
    public final QSettingItem g;
    public final LayoutTitleBarBinding h;
    public final TextView i;

    private ActivityDisturbBinding(@NonNull LinearLayout linearLayout, @NonNull Group group, @NonNull View view, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItemWithClick qSettingItemWithClick, @NonNull QSettingItem qSettingItem3, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView) {
        this.a = linearLayout;
        this.b = group;
        this.c = view;
        this.d = qSettingItem;
        this.e = qSettingItem2;
        this.f = qSettingItemWithClick;
        this.g = qSettingItem3;
        this.h = layoutTitleBarBinding;
        this.i = textView;
    }

    @NonNull
    public static ActivityDisturbBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.disturb_group;
        Group group = (Group) ViewBindings.findChildViewById(view, i);
        if (group != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null) {
            i = R.id.qc_disturb_end;
            QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
            if (qSettingItem != null) {
                i = R.id.qc_disturb_start;
                QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                if (qSettingItem2 != null) {
                    i = R.id.qc_disturb_switch;
                    QSettingItemWithClick qSettingItemWithClick = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                    if (qSettingItemWithClick != null) {
                        i = R.id.qc_setting_disturb_manual;
                        QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                        if (qSettingItem3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                            LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById2);
                            i = R.id.tv_disturb;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                return new ActivityDisturbBinding((LinearLayout) view, group, viewFindChildViewById, qSettingItem, qSettingItem2, qSettingItemWithClick, qSettingItem3, layoutTitleBarBindingBind, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityDisturbBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityDisturbBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_disturb, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.a;
    }
}
