package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QCirclePieView;
import com.qcwireless.smart.ui.base.view.QHeartSportDetailLineChartView;
import com.qcwireless.smart.ui.base.view.sport.QSportDetailItem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivitySportDetailDistanceBinding implements ViewBinding {
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final Guideline c;
    public final QCirclePieView d;
    public final View e;
    public final QHeartSportDetailLineChartView f;
    public final QSportDetailItem g;
    public final QSportDetailItem h;
    public final QSportDetailItem i;
    public final QSportDetailItem j;
    public final QSportDetailItem k;
    public final QSportDetailItem l;
    public final QSportDetailItem m;
    public final QSportDetailItem n;
    public final LayoutTitleBarBinding o;
    public final TextView p;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    private ActivitySportDetailDistanceBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull Guideline guideline, @NonNull QCirclePieView qCirclePieView, @NonNull View view, @NonNull QHeartSportDetailLineChartView qHeartSportDetailLineChartView, @NonNull QSportDetailItem qSportDetailItem, @NonNull QSportDetailItem qSportDetailItem2, @NonNull QSportDetailItem qSportDetailItem3, @NonNull QSportDetailItem qSportDetailItem4, @NonNull QSportDetailItem qSportDetailItem5, @NonNull QSportDetailItem qSportDetailItem6, @NonNull QSportDetailItem qSportDetailItem7, @NonNull QSportDetailItem qSportDetailItem8, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull TextView textView18, @NonNull TextView textView19, @NonNull TextView textView20) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = guideline;
        this.d = qCirclePieView;
        this.e = view;
        this.f = qHeartSportDetailLineChartView;
        this.g = qSportDetailItem;
        this.h = qSportDetailItem2;
        this.i = qSportDetailItem3;
        this.j = qSportDetailItem4;
        this.k = qSportDetailItem5;
        this.l = qSportDetailItem6;
        this.m = qSportDetailItem7;
        this.n = qSportDetailItem8;
        this.o = layoutTitleBarBinding;
        this.p = textView;
        this.q = textView2;
        this.r = textView3;
        this.s = textView4;
        this.t = textView5;
        this.u = textView6;
        this.v = textView7;
        this.w = textView8;
        this.x = textView9;
        this.y = textView10;
        this.z = textView11;
        this.A = textView12;
        this.B = textView13;
        this.C = textView14;
        this.D = textView15;
        this.E = textView16;
        this.F = textView17;
        this.G = textView18;
        this.H = textView19;
        this.I = textView20;
    }

    @NonNull
    public static ActivitySportDetailDistanceBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.detail_ctl_1;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.guide_line;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.heart_circle_view;
                QCirclePieView qCirclePieView = (QCirclePieView) ViewBindings.findChildViewById(view, i);
                if (qCirclePieView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null) {
                    i = R.id.sport_detail_heart_line;
                    QHeartSportDetailLineChartView qHeartSportDetailLineChartView = (QHeartSportDetailLineChartView) ViewBindings.findChildViewById(view, i);
                    if (qHeartSportDetailLineChartView != null) {
                        i = R.id.sport_duration_time;
                        QSportDetailItem qSportDetailItem = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                        if (qSportDetailItem != null) {
                            i = R.id.sport_heart;
                            QSportDetailItem qSportDetailItem2 = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                            if (qSportDetailItem2 != null) {
                                i = R.id.sport_hour_bufu;
                                QSportDetailItem qSportDetailItem3 = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                                if (qSportDetailItem3 != null) {
                                    i = R.id.sport_hour_speed;
                                    QSportDetailItem qSportDetailItem4 = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                                    if (qSportDetailItem4 != null) {
                                        i = R.id.sport_kcal;
                                        QSportDetailItem qSportDetailItem5 = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                                        if (qSportDetailItem5 != null) {
                                            i = R.id.sport_speed;
                                            QSportDetailItem qSportDetailItem6 = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                                            if (qSportDetailItem6 != null) {
                                                i = R.id.sport_step_buping;
                                                QSportDetailItem qSportDetailItem7 = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                                                if (qSportDetailItem7 != null) {
                                                    i = R.id.sport_step_count;
                                                    QSportDetailItem qSportDetailItem8 = (QSportDetailItem) ViewBindings.findChildViewById(view, i);
                                                    if (qSportDetailItem8 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                                        LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById2);
                                                        i = R.id.tv_1;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView != null) {
                                                            i = R.id.tv_2;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView2 != null) {
                                                                i = R.id.tv_3;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.tv_4;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.tv_5;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.tv_desc;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView6 != null) {
                                                                                i = R.id.tv_heart_max_info;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView7 != null) {
                                                                                    i = R.id.tv_heart_max_value;
                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView8 != null) {
                                                                                        i = R.id.tv_heart_min_info;
                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView9 != null) {
                                                                                            i = R.id.tv_heart_min_value;
                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView10 != null) {
                                                                                                i = R.id.tv_heart_title;
                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView11 != null) {
                                                                                                    i = R.id.tv_kcal;
                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView12 != null) {
                                                                                                        i = R.id.tv_kcal_unit;
                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView13 != null) {
                                                                                                            i = R.id.tv_sport_name;
                                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView14 != null) {
                                                                                                                i = R.id.tv_sport_start_time;
                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView15 != null) {
                                                                                                                    i = R.id.tv_value_1;
                                                                                                                    TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView16 != null) {
                                                                                                                        i = R.id.tv_value_2;
                                                                                                                        TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView17 != null) {
                                                                                                                            i = R.id.tv_value_3;
                                                                                                                            TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView18 != null) {
                                                                                                                                i = R.id.tv_value_4;
                                                                                                                                TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView19 != null) {
                                                                                                                                    i = R.id.tv_value_5;
                                                                                                                                    TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView20 != null) {
                                                                                                                                        return new ActivitySportDetailDistanceBinding((ConstraintLayout) view, constraintLayout, guideline, qCirclePieView, viewFindChildViewById, qHeartSportDetailLineChartView, qSportDetailItem, qSportDetailItem2, qSportDetailItem3, qSportDetailItem4, qSportDetailItem5, qSportDetailItem6, qSportDetailItem7, qSportDetailItem8, layoutTitleBarBindingBind, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySportDetailDistanceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivitySportDetailDistanceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_sport_detail_distance, viewGroup, false);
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
