package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.ConstraintRadioGroup;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityRemindMuslimBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final View b;
    public final View c;
    public final RelativeLayout d;
    public final Group e;
    public final ConstraintRadioGroup f;
    public final QSettingItem g;
    public final QSettingItem h;
    public final QSettingItemWithClickSystem i;
    public final RadioButton j;
    public final RadioButton k;
    public final RadioButton l;
    public final TextView m;
    public final TextView n;
    public final TextView o;
    public final LayoutTitleBarBinding p;
    public final RecyclerView q;

    private ActivityRemindMuslimBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull View view2, @NonNull RelativeLayout relativeLayout, @NonNull Group group, @NonNull ConstraintRadioGroup constraintRadioGroup, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull RadioButton radioButton, @NonNull RadioButton radioButton2, @NonNull RadioButton radioButton3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = view2;
        this.d = relativeLayout;
        this.e = group;
        this.f = constraintRadioGroup;
        this.g = qSettingItem;
        this.h = qSettingItem2;
        this.i = qSettingItemWithClickSystem;
        this.j = radioButton;
        this.k = radioButton2;
        this.l = radioButton3;
        this.m = textView;
        this.n = textView2;
        this.o = textView3;
        this.p = layoutTitleBarBinding;
        this.q = recyclerView;
    }

    @NonNull
    public static ActivityRemindMuslimBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.line_1;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_2))) != null) {
            i = R.id.linear_rcv;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.long_sit_group;
                Group group = (Group) ViewBindings.findChildViewById(view, i);
                if (group != null) {
                    i = R.id.long_sit_radio_group;
                    ConstraintRadioGroup constraintRadioGroup = (ConstraintRadioGroup) ViewBindings.findChildViewById(view, i);
                    if (constraintRadioGroup != null) {
                        i = R.id.qc_long_sit_end;
                        QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
                        if (qSettingItem != null) {
                            i = R.id.qc_long_sit_start;
                            QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                            if (qSettingItem2 != null) {
                                i = R.id.qc_long_switch;
                                QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                if (qSettingItemWithClickSystem != null) {
                                    i = R.id.rb_text1;
                                    RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                                    if (radioButton != null) {
                                        i = R.id.rb_text2;
                                        RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                        if (radioButton2 != null) {
                                            i = R.id.rb_text3;
                                            RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                            if (radioButton3 != null) {
                                                i = R.id.sub_title_1;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.sub_title_2;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.sub_title_3;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                                            LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById2);
                                                            i = R.id.week_day_recycler;
                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                            if (recyclerView != null) {
                                                                return new ActivityRemindMuslimBinding((ConstraintLayout) view, viewFindChildViewById3, viewFindChildViewById, relativeLayout, group, constraintRadioGroup, qSettingItem, qSettingItem2, qSettingItemWithClickSystem, radioButton, radioButton2, radioButton3, textView, textView2, textView3, layoutTitleBarBindingBind, recyclerView);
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
    public static ActivityRemindMuslimBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityRemindMuslimBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_remind_muslim, viewGroup, false);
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
