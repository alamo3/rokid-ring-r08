package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityMenstruationSettingBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final Group b;
    public final View c;
    public final View d;
    public final ConstraintLayout e;
    public final QSettingItem f;
    public final QSettingItem g;
    public final QSettingItem h;
    public final QSettingItemWithClickSystem i;
    public final QSettingItem j;
    public final QSettingItem k;
    public final QSettingItem l;
    public final QSettingItemWithClickSystem m;
    public final LayoutTitleBarBinding n;
    public final TextView o;
    public final TextView p;
    public final TextView q;

    private ActivityMenstruationSettingBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull View view, @NonNull View view2, @NonNull ConstraintLayout constraintLayout2, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItem qSettingItem3, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull QSettingItem qSettingItem4, @NonNull QSettingItem qSettingItem5, @NonNull QSettingItem qSettingItem6, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem2, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = constraintLayout;
        this.b = group;
        this.c = view;
        this.d = view2;
        this.e = constraintLayout2;
        this.f = qSettingItem;
        this.g = qSettingItem2;
        this.h = qSettingItem3;
        this.i = qSettingItemWithClickSystem;
        this.j = qSettingItem4;
        this.k = qSettingItem5;
        this.l = qSettingItem6;
        this.m = qSettingItemWithClickSystem2;
        this.n = layoutTitleBarBinding;
        this.o = textView;
        this.p = textView2;
        this.q = textView3;
    }

    @NonNull
    public static ActivityMenstruationSettingBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.alarm_group;
        Group group = (Group) ViewBindings.findChildViewById(view, i);
        if (group != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.line_2))) != null) {
            i = R.id.menstruation_group;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.qc_ms_alarm_1;
                QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
                if (qSettingItem != null) {
                    i = R.id.qc_ms_alarm_2;
                    QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                    if (qSettingItem2 != null) {
                        i = R.id.qc_ms_alarm_3;
                        QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                        if (qSettingItem3 != null) {
                            i = R.id.qc_ms_alarm_switch;
                            QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                            if (qSettingItemWithClickSystem != null) {
                                i = R.id.qc_ms_cycle;
                                QSettingItem qSettingItem4 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                if (qSettingItem4 != null) {
                                    i = R.id.qc_ms_during;
                                    QSettingItem qSettingItem5 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                    if (qSettingItem5 != null) {
                                        i = R.id.qc_ms_last;
                                        QSettingItem qSettingItem6 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                        if (qSettingItem6 != null) {
                                            i = R.id.qc_ms_switch;
                                            QSettingItemWithClickSystem qSettingItemWithClickSystem2 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                            if (qSettingItemWithClickSystem2 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                                LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById3);
                                                i = R.id.tv_title_1;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.tv_title_2;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.tv_title_3;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            return new ActivityMenstruationSettingBinding((ConstraintLayout) view, group, viewFindChildViewById, viewFindChildViewById2, constraintLayout, qSettingItem, qSettingItem2, qSettingItem3, qSettingItemWithClickSystem, qSettingItem4, qSettingItem5, qSettingItem6, qSettingItemWithClickSystem2, layoutTitleBarBindingBind, textView, textView2, textView3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityMenstruationSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityMenstruationSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_menstruation_setting, viewGroup, false);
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
