package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClick;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityDrinkBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSettingItemWithClick b;
    public final QSettingItemWithClick c;
    public final QSettingItemWithClick d;
    public final QSettingItemWithClick e;
    public final QSettingItemWithClick f;
    public final QSettingItemWithClick g;
    public final QSettingItemWithClick h;
    public final QSettingItemWithClick i;
    public final ConstraintLayout j;
    public final Group k;
    public final NestedScrollView l;
    public final QSettingItemWithClickSystem m;
    public final View n;
    public final TextView o;
    public final TextView p;
    public final LayoutTitleBarBinding q;
    public final RecyclerView r;

    private ActivityDrinkBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSettingItemWithClick qSettingItemWithClick, @NonNull QSettingItemWithClick qSettingItemWithClick2, @NonNull QSettingItemWithClick qSettingItemWithClick3, @NonNull QSettingItemWithClick qSettingItemWithClick4, @NonNull QSettingItemWithClick qSettingItemWithClick5, @NonNull QSettingItemWithClick qSettingItemWithClick6, @NonNull QSettingItemWithClick qSettingItemWithClick7, @NonNull QSettingItemWithClick qSettingItemWithClick8, @NonNull ConstraintLayout constraintLayout2, @NonNull Group group, @NonNull NestedScrollView nestedScrollView, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = qSettingItemWithClick;
        this.c = qSettingItemWithClick2;
        this.d = qSettingItemWithClick3;
        this.e = qSettingItemWithClick4;
        this.f = qSettingItemWithClick5;
        this.g = qSettingItemWithClick6;
        this.h = qSettingItemWithClick7;
        this.i = qSettingItemWithClick8;
        this.j = constraintLayout2;
        this.k = group;
        this.l = nestedScrollView;
        this.m = qSettingItemWithClickSystem;
        this.n = view;
        this.o = textView;
        this.p = textView2;
        this.q = layoutTitleBarBinding;
        this.r = recyclerView;
    }

    @NonNull
    public static ActivityDrinkBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.drink_0;
        QSettingItemWithClick qSettingItemWithClick = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
        if (qSettingItemWithClick != null) {
            i = R.id.drink_1;
            QSettingItemWithClick qSettingItemWithClick2 = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
            if (qSettingItemWithClick2 != null) {
                i = R.id.drink_2;
                QSettingItemWithClick qSettingItemWithClick3 = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                if (qSettingItemWithClick3 != null) {
                    i = R.id.drink_3;
                    QSettingItemWithClick qSettingItemWithClick4 = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                    if (qSettingItemWithClick4 != null) {
                        i = R.id.drink_4;
                        QSettingItemWithClick qSettingItemWithClick5 = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                        if (qSettingItemWithClick5 != null) {
                            i = R.id.drink_5;
                            QSettingItemWithClick qSettingItemWithClick6 = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                            if (qSettingItemWithClick6 != null) {
                                i = R.id.drink_6;
                                QSettingItemWithClick qSettingItemWithClick7 = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                                if (qSettingItemWithClick7 != null) {
                                    i = R.id.drink_7;
                                    QSettingItemWithClick qSettingItemWithClick8 = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                                    if (qSettingItemWithClick8 != null) {
                                        i = R.id.drink_all;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout != null) {
                                            i = R.id.drink_group;
                                            Group group = (Group) ViewBindings.findChildViewById(view, i);
                                            if (group != null) {
                                                i = R.id.drink_scroll;
                                                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                                if (nestedScrollView != null) {
                                                    i = R.id.drink_switch;
                                                    QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                                    if (qSettingItemWithClickSystem != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null) {
                                                        i = R.id.sub_title_1;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView != null) {
                                                            i = R.id.sub_title_2;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                                                LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById2);
                                                                i = R.id.week_day_recycler;
                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                if (recyclerView != null) {
                                                                    return new ActivityDrinkBinding((ConstraintLayout) view, qSettingItemWithClick, qSettingItemWithClick2, qSettingItemWithClick3, qSettingItemWithClick4, qSettingItemWithClick5, qSettingItemWithClick6, qSettingItemWithClick7, qSettingItemWithClick8, constraintLayout, group, nestedScrollView, qSettingItemWithClickSystem, viewFindChildViewById, textView, textView2, layoutTitleBarBindingBind, recyclerView);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityDrinkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityDrinkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_drink, viewGroup, false);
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
