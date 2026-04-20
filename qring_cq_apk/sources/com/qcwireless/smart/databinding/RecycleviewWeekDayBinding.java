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
import com.qcwireless.smart.ui.base.view.YDailySportProgressCircle;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleviewWeekDayBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final YDailySportProgressCircle b;
    public final ConstraintLayout c;
    public final TextView d;
    public final TextView e;

    private RecycleviewWeekDayBinding(@NonNull ConstraintLayout constraintLayout, @NonNull YDailySportProgressCircle yDailySportProgressCircle, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = yDailySportProgressCircle;
        this.c = constraintLayout2;
        this.d = textView;
        this.e = textView2;
    }

    @NonNull
    public static RecycleviewWeekDayBinding bind(@NonNull View view) {
        int i = R.id.daily_info;
        YDailySportProgressCircle yDailySportProgressCircle = (YDailySportProgressCircle) ViewBindings.findChildViewById(view, i);
        if (yDailySportProgressCircle != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.tv_day_number;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.tv_day_str;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new RecycleviewWeekDayBinding(constraintLayout, yDailySportProgressCircle, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewWeekDayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewWeekDayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_week_day, viewGroup, false);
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
