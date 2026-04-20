package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QSportItemView;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDayGpsBinding implements ViewBinding {
    public final NestedScrollView a;
    public final RecyclerView b;
    public final QDateSwitchView c;
    public final TextView d;
    public final QSportItemView e;
    public final QSportItemView f;
    public final QSportItemView g;
    public final TextView h;

    private FragmentDayGpsBinding(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull QDateSwitchView qDateSwitchView, @NonNull TextView textView, @NonNull QSportItemView qSportItemView, @NonNull QSportItemView qSportItemView2, @NonNull QSportItemView qSportItemView3, @NonNull TextView textView2) {
        this.a = nestedScrollView;
        this.b = recyclerView;
        this.c = qDateSwitchView;
        this.d = textView;
        this.e = qSportItemView;
        this.f = qSportItemView2;
        this.g = qSportItemView3;
        this.h = textView2;
    }

    @NonNull
    public static FragmentDayGpsBinding bind(@NonNull View view) {
        int i = R.id.gps_detail_rcv;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.qc_date_change;
            QDateSwitchView qDateSwitchView = (QDateSwitchView) ViewBindings.findChildViewById(view, i);
            if (qDateSwitchView != null) {
                i = R.id.today_total_during;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.total_cal;
                    QSportItemView qSportItemView = (QSportItemView) ViewBindings.findChildViewById(view, i);
                    if (qSportItemView != null) {
                        i = R.id.total_distance;
                        QSportItemView qSportItemView2 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                        if (qSportItemView2 != null) {
                            i = R.id.total_times;
                            QSportItemView qSportItemView3 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                            if (qSportItemView3 != null) {
                                i = R.id.tv_recent;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new FragmentDayGpsBinding((NestedScrollView) view, recyclerView, qDateSwitchView, textView, qSportItemView, qSportItemView2, qSportItemView3, textView2);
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
    public static FragmentDayGpsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDayGpsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_day_gps, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public NestedScrollView getRoot() {
        return this.a;
    }
}
