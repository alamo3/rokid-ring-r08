package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.haibin.calendarview.CalendarLayout;
import com.haibin.calendarview.CalendarView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;

/* JADX INFO: loaded from: classes4.dex */
public final class LayoutDialogCalendarSleepTargetBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final CalendarLayout b;
    public final CalendarView c;
    public final QDateMonthSwitchPubuView d;

    private LayoutDialogCalendarSleepTargetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull CalendarLayout calendarLayout, @NonNull CalendarView calendarView, @NonNull QDateMonthSwitchPubuView qDateMonthSwitchPubuView) {
        this.a = constraintLayout;
        this.b = calendarLayout;
        this.c = calendarView;
        this.d = qDateMonthSwitchPubuView;
    }

    @NonNull
    public static LayoutDialogCalendarSleepTargetBinding bind(@NonNull View view) {
        int i = R.id.calendarLayout;
        CalendarLayout calendarLayout = (CalendarLayout) ViewBindings.findChildViewById(view, i);
        if (calendarLayout != null) {
            i = R.id.calendarView;
            CalendarView calendarView = (CalendarView) ViewBindings.findChildViewById(view, i);
            if (calendarView != null) {
                i = R.id.qc_dialog_date_change;
                QDateMonthSwitchPubuView qDateMonthSwitchPubuView = (QDateMonthSwitchPubuView) ViewBindings.findChildViewById(view, i);
                if (qDateMonthSwitchPubuView != null) {
                    return new LayoutDialogCalendarSleepTargetBinding((ConstraintLayout) view, calendarLayout, calendarView, qDateMonthSwitchPubuView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutDialogCalendarSleepTargetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutDialogCalendarSleepTargetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dialog_calendar_sleep_target, viewGroup, false);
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
