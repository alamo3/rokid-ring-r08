package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.PGHeartSportDetailLineChartView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QStepBarChart;
import com.qcwireless.smart.ui.base.view.QStepComponentView;
import me.zhouzhuo.zzhorizontalprogressbar.ZzHorizontalProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDayStepBinding implements ViewBinding {
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final NestedScrollView a;
    public final Group b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final PGHeartSportDetailLineChartView f;
    public final ZzHorizontalProgressBar g;
    public final ZzHorizontalProgressBar h;
    public final ZzHorizontalProgressBar i;
    public final QDateSwitchView j;
    public final QStepBarChart k;
    public final ConstraintLayout l;
    public final QStepComponentView m;
    public final QStepComponentView n;
    public final QStepComponentView o;
    public final QStepComponentView p;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    private FragmentDayStepBinding(@NonNull NestedScrollView nestedScrollView, @NonNull Group group, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull PGHeartSportDetailLineChartView pGHeartSportDetailLineChartView, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar2, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar3, @NonNull QDateSwitchView qDateSwitchView, @NonNull QStepBarChart qStepBarChart, @NonNull ConstraintLayout constraintLayout, @NonNull QStepComponentView qStepComponentView, @NonNull QStepComponentView qStepComponentView2, @NonNull QStepComponentView qStepComponentView3, @NonNull QStepComponentView qStepComponentView4, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull TextView textView18, @NonNull TextView textView19, @NonNull TextView textView20, @NonNull TextView textView21, @NonNull TextView textView22, @NonNull TextView textView23, @NonNull TextView textView24, @NonNull TextView textView25) {
        this.a = nestedScrollView;
        this.b = group;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
        this.f = pGHeartSportDetailLineChartView;
        this.g = zzHorizontalProgressBar;
        this.h = zzHorizontalProgressBar2;
        this.i = zzHorizontalProgressBar3;
        this.j = qDateSwitchView;
        this.k = qStepBarChart;
        this.l = constraintLayout;
        this.m = qStepComponentView;
        this.n = qStepComponentView2;
        this.o = qStepComponentView3;
        this.p = qStepComponentView4;
        this.q = constraintLayout2;
        this.r = constraintLayout3;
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
        this.J = textView21;
        this.K = textView22;
        this.L = textView23;
        this.M = textView24;
        this.N = textView25;
    }

    @NonNull
    public static FragmentDayStepBinding bind(@NonNull View view) {
        int i = R.id.group_1;
        Group group = (Group) ViewBindings.findChildViewById(view, i);
        if (group != null) {
            i = R.id.home_sport_date;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.home_sport_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.home_sport_value;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.home_sport_view;
                        PGHeartSportDetailLineChartView pGHeartSportDetailLineChartView = (PGHeartSportDetailLineChartView) ViewBindings.findChildViewById(view, i);
                        if (pGHeartSportDetailLineChartView != null) {
                            i = R.id.pb_calorie;
                            ZzHorizontalProgressBar zzHorizontalProgressBar = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                            if (zzHorizontalProgressBar != null) {
                                i = R.id.pb_distance;
                                ZzHorizontalProgressBar zzHorizontalProgressBar2 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                if (zzHorizontalProgressBar2 != null) {
                                    i = R.id.pb_step;
                                    ZzHorizontalProgressBar zzHorizontalProgressBar3 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                    if (zzHorizontalProgressBar3 != null) {
                                        i = R.id.qc_date_change;
                                        QDateSwitchView qDateSwitchView = (QDateSwitchView) ViewBindings.findChildViewById(view, i);
                                        if (qDateSwitchView != null) {
                                            i = R.id.qc_step_chart;
                                            QStepBarChart qStepBarChart = (QStepBarChart) ViewBindings.findChildViewById(view, i);
                                            if (qStepBarChart != null) {
                                                i = R.id.scl_1;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                if (constraintLayout != null) {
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
                                                                    i = R.id.today_step_activity;
                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (constraintLayout2 != null) {
                                                                        i = R.id.today_step_layout;
                                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (constraintLayout3 != null) {
                                                                            i = R.id.top_bg_1;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.tv_1;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.tv_2;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.tv_3;
                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.tv_4;
                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView8 != null) {
                                                                                                i = R.id.tv_4_unit;
                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView9 != null) {
                                                                                                    i = R.id.tv_5;
                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView10 != null) {
                                                                                                        i = R.id.tv_5_unit;
                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView11 != null) {
                                                                                                            i = R.id.tv_6;
                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView12 != null) {
                                                                                                                i = R.id.tv_6_unit;
                                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView13 != null) {
                                                                                                                    i = R.id.tv_calorie_1;
                                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView14 != null) {
                                                                                                                        i = R.id.tv_calorie_2;
                                                                                                                        TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView15 != null) {
                                                                                                                            i = R.id.tv_day_step;
                                                                                                                            TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView16 != null) {
                                                                                                                                i = R.id.tv_day_step_title;
                                                                                                                                TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView17 != null) {
                                                                                                                                    i = R.id.tv_day_step_unit;
                                                                                                                                    TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView18 != null) {
                                                                                                                                        i = R.id.tv_distance_1;
                                                                                                                                        TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView19 != null) {
                                                                                                                                            i = R.id.tv_distance_2;
                                                                                                                                            TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (textView20 != null) {
                                                                                                                                                i = R.id.tv_more_text;
                                                                                                                                                TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (textView21 != null) {
                                                                                                                                                    i = R.id.tv_sport_name;
                                                                                                                                                    TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (textView22 != null) {
                                                                                                                                                        i = R.id.tv_step_1;
                                                                                                                                                        TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (textView23 != null) {
                                                                                                                                                            i = R.id.tv_step_2;
                                                                                                                                                            TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (textView24 != null) {
                                                                                                                                                                i = R.id.tv_step_range;
                                                                                                                                                                TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (textView25 != null) {
                                                                                                                                                                    return new FragmentDayStepBinding((NestedScrollView) view, group, textView, textView2, textView3, pGHeartSportDetailLineChartView, zzHorizontalProgressBar, zzHorizontalProgressBar2, zzHorizontalProgressBar3, qDateSwitchView, qStepBarChart, constraintLayout, qStepComponentView, qStepComponentView2, qStepComponentView3, qStepComponentView4, constraintLayout2, constraintLayout3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25);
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
    public static FragmentDayStepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDayStepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_day_step, viewGroup, false);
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
