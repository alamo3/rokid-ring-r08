package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.base.view.QSportItemView;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentMonthSportBinding implements ViewBinding {
    public final NestedScrollView a;
    public final RecyclerView b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final QDateMonthSwitchView e;
    public final QSportItemView f;
    public final QSportItemView g;
    public final QSportItemView h;
    public final TextView i;

    private FragmentMonthSportBinding(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout, @NonNull QDateMonthSwitchView qDateMonthSwitchView, @NonNull QSportItemView qSportItemView, @NonNull QSportItemView qSportItemView2, @NonNull QSportItemView qSportItemView3, @NonNull TextView textView) {
        this.a = nestedScrollView;
        this.b = recyclerView;
        this.c = imageView;
        this.d = constraintLayout;
        this.e = qDateMonthSwitchView;
        this.f = qSportItemView;
        this.g = qSportItemView2;
        this.h = qSportItemView3;
        this.i = textView;
    }

    @NonNull
    public static FragmentMonthSportBinding bind(@NonNull View view) {
        int i = R.id.exp_list;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.image_sport_no_data;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.no_data_layout;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.qc_date_change;
                    QDateMonthSwitchView qDateMonthSwitchView = (QDateMonthSwitchView) ViewBindings.findChildViewById(view, i);
                    if (qDateMonthSwitchView != null) {
                        i = R.id.total_cal;
                        QSportItemView qSportItemView = (QSportItemView) ViewBindings.findChildViewById(view, i);
                        if (qSportItemView != null) {
                            i = R.id.total_days;
                            QSportItemView qSportItemView2 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                            if (qSportItemView2 != null) {
                                i = R.id.total_times;
                                QSportItemView qSportItemView3 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                                if (qSportItemView3 != null) {
                                    i = R.id.week_total;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        return new FragmentMonthSportBinding((NestedScrollView) view, recyclerView, imageView, constraintLayout, qDateMonthSwitchView, qSportItemView, qSportItemView2, qSportItemView3, textView);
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
    public static FragmentMonthSportBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentMonthSportBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_month_sport, viewGroup, false);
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
