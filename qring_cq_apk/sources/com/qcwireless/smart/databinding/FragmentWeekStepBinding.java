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
import com.qcwireless.smart.ui.base.view.QDateWeekSwitchView;
import com.qcwireless.smart.ui.base.view.QStepComponentView;
import com.qcwireless.smart.ui.base.view.QStepWeekHistoryBarChart;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentWeekStepBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QDateWeekSwitchView b;
    public final QStepComponentView c;
    public final QStepComponentView d;
    public final QStepComponentView e;
    public final QStepComponentView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final QStepWeekHistoryBarChart k;

    private FragmentWeekStepBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QDateWeekSwitchView qDateWeekSwitchView, @NonNull QStepComponentView qStepComponentView, @NonNull QStepComponentView qStepComponentView2, @NonNull QStepComponentView qStepComponentView3, @NonNull QStepComponentView qStepComponentView4, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull QStepWeekHistoryBarChart qStepWeekHistoryBarChart) {
        this.a = constraintLayout;
        this.b = qDateWeekSwitchView;
        this.c = qStepComponentView;
        this.d = qStepComponentView2;
        this.e = qStepComponentView3;
        this.f = qStepComponentView4;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
        this.k = qStepWeekHistoryBarChart;
    }

    @NonNull
    public static FragmentWeekStepBinding bind(@NonNull View view) {
        int i = R.id.qc_date_change;
        QDateWeekSwitchView qDateWeekSwitchView = (QDateWeekSwitchView) ViewBindings.findChildViewById(view, i);
        if (qDateWeekSwitchView != null) {
            i = R.id.step_avg;
            QStepComponentView qStepComponentView = (QStepComponentView) ViewBindings.findChildViewById(view, i);
            if (qStepComponentView != null) {
                i = R.id.step_calorie;
                QStepComponentView qStepComponentView2 = (QStepComponentView) ViewBindings.findChildViewById(view, i);
                if (qStepComponentView2 != null) {
                    i = R.id.step_distance;
                    QStepComponentView qStepComponentView3 = (QStepComponentView) ViewBindings.findChildViewById(view, i);
                    if (qStepComponentView3 != null) {
                        i = R.id.step_total;
                        QStepComponentView qStepComponentView4 = (QStepComponentView) ViewBindings.findChildViewById(view, i);
                        if (qStepComponentView4 != null) {
                            i = R.id.top_bg_1;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.tv_day_step;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.tv_day_step_unit;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_step_range;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.week_step_bar_view;
                                            QStepWeekHistoryBarChart qStepWeekHistoryBarChart = (QStepWeekHistoryBarChart) ViewBindings.findChildViewById(view, i);
                                            if (qStepWeekHistoryBarChart != null) {
                                                return new FragmentWeekStepBinding((ConstraintLayout) view, qDateWeekSwitchView, qStepComponentView, qStepComponentView2, qStepComponentView3, qStepComponentView4, textView, textView2, textView3, textView4, qStepWeekHistoryBarChart);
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
    public static FragmentWeekStepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentWeekStepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_week_step, viewGroup, false);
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
