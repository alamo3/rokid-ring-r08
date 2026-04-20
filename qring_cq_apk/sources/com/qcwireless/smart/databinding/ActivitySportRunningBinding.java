package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSportItemView;
import com.qcwireless.smart.ui.base.view.gps.GpsEndView;
import com.qcwireless.smart.ui.base.view.gps.GpsStartView;
import com.qcwireless.smart.ui.base.view.gps.LockView;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivitySportRunningBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSportItemView b;
    public final QSportItemView c;
    public final QSportItemView d;
    public final QSportItemView e;
    public final QSportItemView f;
    public final QSportItemView g;
    public final ImageView h;
    public final GpsStartView i;
    public final GpsEndView j;
    public final ImageView k;
    public final LockView l;
    public final TextView m;
    public final LayoutTitleBarBinding n;
    public final TextView o;
    public final TextView p;
    public final TextView q;

    private ActivitySportRunningBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSportItemView qSportItemView, @NonNull QSportItemView qSportItemView2, @NonNull QSportItemView qSportItemView3, @NonNull QSportItemView qSportItemView4, @NonNull QSportItemView qSportItemView5, @NonNull QSportItemView qSportItemView6, @NonNull ImageView imageView, @NonNull GpsStartView gpsStartView, @NonNull GpsEndView gpsEndView, @NonNull ImageView imageView2, @NonNull LockView lockView, @NonNull TextView textView, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = constraintLayout;
        this.b = qSportItemView;
        this.c = qSportItemView2;
        this.d = qSportItemView3;
        this.e = qSportItemView4;
        this.f = qSportItemView5;
        this.g = qSportItemView6;
        this.h = imageView;
        this.i = gpsStartView;
        this.j = gpsEndView;
        this.k = imageView2;
        this.l = lockView;
        this.m = textView;
        this.n = layoutTitleBarBinding;
        this.o = textView2;
        this.p = textView3;
        this.q = textView4;
    }

    @NonNull
    public static ActivitySportRunningBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.gps_calorie;
        QSportItemView qSportItemView = (QSportItemView) ViewBindings.findChildViewById(view, i);
        if (qSportItemView != null) {
            i = R.id.gps_distance;
            QSportItemView qSportItemView2 = (QSportItemView) ViewBindings.findChildViewById(view, i);
            if (qSportItemView2 != null) {
                i = R.id.gps_heart;
                QSportItemView qSportItemView3 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                if (qSportItemView3 != null) {
                    i = R.id.gps_pace;
                    QSportItemView qSportItemView4 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                    if (qSportItemView4 != null) {
                        i = R.id.gps_step;
                        QSportItemView qSportItemView5 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                        if (qSportItemView5 != null) {
                            i = R.id.gps_times;
                            QSportItemView qSportItemView6 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                            if (qSportItemView6 != null) {
                                i = R.id.image_ble_status;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.image_continue;
                                    GpsStartView gpsStartView = (GpsStartView) ViewBindings.findChildViewById(view, i);
                                    if (gpsStartView != null) {
                                        i = R.id.image_end;
                                        GpsEndView gpsEndView = (GpsEndView) ViewBindings.findChildViewById(view, i);
                                        if (gpsEndView != null) {
                                            i = R.id.image_screen_lock;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.image_stop;
                                                LockView lockView = (LockView) ViewBindings.findChildViewById(view, i);
                                                if (lockView != null) {
                                                    i = R.id.time_duration;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                                        LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById);
                                                        i = R.id.tv_label_end;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView2 != null) {
                                                            i = R.id.tv_label_unlock;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView3 != null) {
                                                                i = R.id.view_top_of_layout;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView4 != null) {
                                                                    return new ActivitySportRunningBinding((ConstraintLayout) view, qSportItemView, qSportItemView2, qSportItemView3, qSportItemView4, qSportItemView5, qSportItemView6, imageView, gpsStartView, gpsEndView, imageView2, lockView, textView, layoutTitleBarBindingBind, textView2, textView3, textView4);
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
    public static ActivitySportRunningBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivitySportRunningBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_sport_running, viewGroup, false);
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
