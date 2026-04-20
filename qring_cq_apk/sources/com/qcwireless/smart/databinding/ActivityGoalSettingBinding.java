package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityGoalSettingBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final Button b;
    public final QSettingItem c;
    public final QSettingItem d;
    public final QSettingItem e;
    public final QSettingItem f;
    public final QSettingItem g;
    public final LayoutTitleBarBinding h;

    private ActivityGoalSettingBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItem qSettingItem3, @NonNull QSettingItem qSettingItem4, @NonNull QSettingItem qSettingItem5, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = button;
        this.c = qSettingItem;
        this.d = qSettingItem2;
        this.e = qSettingItem3;
        this.f = qSettingItem4;
        this.g = qSettingItem5;
        this.h = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivityGoalSettingBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.btn_down;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.goal_setting_calorie;
            QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
            if (qSettingItem != null) {
                i = R.id.goal_setting_distance;
                QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                if (qSettingItem2 != null) {
                    i = R.id.goal_setting_sleep_time;
                    QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                    if (qSettingItem3 != null) {
                        i = R.id.goal_setting_sport_time;
                        QSettingItem qSettingItem4 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                        if (qSettingItem4 != null) {
                            i = R.id.goal_setting_step;
                            QSettingItem qSettingItem5 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                            if (qSettingItem5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                return new ActivityGoalSettingBinding((ConstraintLayout) view, button, qSettingItem, qSettingItem2, qSettingItem3, qSettingItem4, qSettingItem5, LayoutTitleBarBinding.bind(viewFindChildViewById));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityGoalSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityGoalSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_goal_setting, viewGroup, false);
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
