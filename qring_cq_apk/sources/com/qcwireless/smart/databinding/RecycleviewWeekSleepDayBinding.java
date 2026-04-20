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
import com.qcwireless.smart.ui.base.view.YDailySleepProgressCircle;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleviewWeekSleepDayBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final YDailySleepProgressCircle b;
    public final TextView c;
    public final TextView d;

    private RecycleviewWeekSleepDayBinding(@NonNull ConstraintLayout constraintLayout, @NonNull YDailySleepProgressCircle yDailySleepProgressCircle, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = yDailySleepProgressCircle;
        this.c = textView;
        this.d = textView2;
    }

    @NonNull
    public static RecycleviewWeekSleepDayBinding bind(@NonNull View view) {
        int i = R.id.daily_info;
        YDailySleepProgressCircle yDailySleepProgressCircle = (YDailySleepProgressCircle) ViewBindings.findChildViewById(view, i);
        if (yDailySleepProgressCircle != null) {
            i = R.id.tv_day_number;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.tv_day_str;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new RecycleviewWeekSleepDayBinding((ConstraintLayout) view, yDailySleepProgressCircle, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewWeekSleepDayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewWeekSleepDayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_week_sleep_day, viewGroup, false);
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
