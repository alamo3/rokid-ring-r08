package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.CircularProgressBar;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QHeartSleepDetailLineChartView;
import com.qcwireless.smart.ui.base.view.QSleepAnalysisView;
import com.qcwireless.smart.ui.base.view.QSleepBarChart;
import com.qcwireless.smart.ui.base.view.QSleepBloodOxygenLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QSleepCirclePieDataView;
import com.qcwireless.smart.ui.base.view.RingSleepHrvChartHomeView;
import com.qcwireless.smart.ui.base.view.RingSleepTemperatureLineChartView;
import me.zhouzhuo.zzhorizontalprogressbar.ZzHorizontalProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDaySleepBinding implements ViewBinding {
    public final ZzHorizontalProgressBar A;
    public final ZzHorizontalProgressBar B;
    public final TextView B0;
    public final ZzHorizontalProgressBar C;
    public final TextView C0;
    public final CircularProgressBar D;
    public final TextView D0;
    public final QDateSwitchView E;
    public final TextView E0;
    public final QSleepAnalysisView F;
    public final TextView F0;
    public final QSleepAnalysisView G;
    public final TextView G0;
    public final QSleepAnalysisView H;
    public final TextView H0;
    public final QSleepAnalysisView I;
    public final TextView I0;
    public final RecyclerView J;
    public final TextView J0;
    public final NestedScrollView K;
    public final TextView K0;
    public final QSleepBloodOxygenLineChartHomeView L;
    public final TextView L0;
    public final ConstraintLayout M;
    public final TextView M0;
    public final QHeartSleepDetailLineChartView N;
    public final TextView N0;
    public final RingSleepHrvChartHomeView O;
    public final TextView O0;
    public final ConstraintLayout P;
    public final TextView P0;
    public final ConstraintLayout Q;
    public final TextView Q0;
    public final RecyclerView R;
    public final TextView R0;
    public final RingSleepTemperatureLineChartView S;
    public final TextView S0;
    public final TextView T;
    public final TextView T0;
    public final TextView U;
    public final TextView U0;
    public final TextView V;
    public final TextView V0;
    public final TextView W;
    public final TextView W0;
    public final TextView X;
    public final TextView X0;
    public final TextView Y;
    public final TextView Y0;
    public final TextView Z;
    public final TextView Z0;
    public final NestedScrollView a;
    public final TextView a0;
    public final TextView a1;
    public final ConstraintLayout b;
    public final TextView b0;
    public final TextView b1;
    public final ConstraintLayout c;
    public final TextView c0;
    public final TextView c1;
    public final ConstraintLayout d;
    public final TextView d0;
    public final TextView d1;
    public final ConstraintLayout e;
    public final TextView e0;
    public final TextView e1;
    public final ConstraintLayout f;
    public final TextView f0;
    public final RecyclerView f1;
    public final ConstraintLayout g;
    public final TextView g0;
    public final ConstraintLayout h;
    public final TextView h0;
    public final ConstraintLayout i;
    public final TextView i0;
    public final ConstraintLayout j;
    public final TextView j0;
    public final ConstraintLayout k;
    public final TextView k0;
    public final QSleepBarChart l;
    public final TextView l0;
    public final Group m;
    public final TextView m0;
    public final QSleepCirclePieDataView n;
    public final TextView n0;
    public final ImageView o;
    public final TextView o0;
    public final ImageView p;
    public final TextView p0;
    public final ImageView q;
    public final TextView q0;
    public final ImageView r;
    public final TextView r0;
    public final View s;
    public final TextView s0;
    public final View t;
    public final TextView t0;
    public final ZzHorizontalProgressBar u;
    public final TextView u0;
    public final ZzHorizontalProgressBar v;
    public final TextView v0;
    public final ZzHorizontalProgressBar w;
    public final ZzHorizontalProgressBar x;
    public final ZzHorizontalProgressBar y;
    public final ZzHorizontalProgressBar z;

    private FragmentDaySleepBinding(@NonNull NestedScrollView nestedScrollView, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull ConstraintLayout constraintLayout5, @NonNull ConstraintLayout constraintLayout6, @NonNull ConstraintLayout constraintLayout7, @NonNull ConstraintLayout constraintLayout8, @NonNull ConstraintLayout constraintLayout9, @NonNull ConstraintLayout constraintLayout10, @NonNull QSleepBarChart qSleepBarChart, @NonNull Group group, @NonNull QSleepCirclePieDataView qSleepCirclePieDataView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull View view, @NonNull View view2, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar2, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar3, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar4, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar5, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar6, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar7, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar8, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar9, @NonNull CircularProgressBar circularProgressBar, @NonNull QDateSwitchView qDateSwitchView, @NonNull QSleepAnalysisView qSleepAnalysisView, @NonNull QSleepAnalysisView qSleepAnalysisView2, @NonNull QSleepAnalysisView qSleepAnalysisView3, @NonNull QSleepAnalysisView qSleepAnalysisView4, @NonNull RecyclerView recyclerView, @NonNull NestedScrollView nestedScrollView2, @NonNull QSleepBloodOxygenLineChartHomeView qSleepBloodOxygenLineChartHomeView, @NonNull ConstraintLayout constraintLayout11, @NonNull QHeartSleepDetailLineChartView qHeartSleepDetailLineChartView, @NonNull RingSleepHrvChartHomeView ringSleepHrvChartHomeView, @NonNull ConstraintLayout constraintLayout12, @NonNull ConstraintLayout constraintLayout13, @NonNull RecyclerView recyclerView2, @NonNull RingSleepTemperatureLineChartView ringSleepTemperatureLineChartView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull TextView textView18, @NonNull TextView textView19, @NonNull TextView textView20, @NonNull TextView textView21, @NonNull TextView textView22, @NonNull TextView textView23, @NonNull TextView textView24, @NonNull TextView textView25, @NonNull TextView textView26, @NonNull TextView textView27, @NonNull TextView textView28, @NonNull TextView textView29, @NonNull TextView textView30, @NonNull TextView textView31, @NonNull TextView textView32, @NonNull TextView textView33, @NonNull TextView textView34, @NonNull TextView textView35, @NonNull TextView textView36, @NonNull TextView textView37, @NonNull TextView textView38, @NonNull TextView textView39, @NonNull TextView textView40, @NonNull TextView textView41, @NonNull TextView textView42, @NonNull TextView textView43, @NonNull TextView textView44, @NonNull TextView textView45, @NonNull TextView textView46, @NonNull TextView textView47, @NonNull TextView textView48, @NonNull TextView textView49, @NonNull TextView textView50, @NonNull TextView textView51, @NonNull TextView textView52, @NonNull TextView textView53, @NonNull TextView textView54, @NonNull TextView textView55, @NonNull TextView textView56, @NonNull TextView textView57, @NonNull TextView textView58, @NonNull TextView textView59, @NonNull RecyclerView recyclerView3) {
        this.a = nestedScrollView;
        this.b = constraintLayout;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = constraintLayout4;
        this.f = constraintLayout5;
        this.g = constraintLayout6;
        this.h = constraintLayout7;
        this.i = constraintLayout8;
        this.j = constraintLayout9;
        this.k = constraintLayout10;
        this.l = qSleepBarChart;
        this.m = group;
        this.n = qSleepCirclePieDataView;
        this.o = imageView;
        this.p = imageView2;
        this.q = imageView3;
        this.r = imageView4;
        this.s = view;
        this.t = view2;
        this.u = zzHorizontalProgressBar;
        this.v = zzHorizontalProgressBar2;
        this.w = zzHorizontalProgressBar3;
        this.x = zzHorizontalProgressBar4;
        this.y = zzHorizontalProgressBar5;
        this.z = zzHorizontalProgressBar6;
        this.A = zzHorizontalProgressBar7;
        this.B = zzHorizontalProgressBar8;
        this.C = zzHorizontalProgressBar9;
        this.D = circularProgressBar;
        this.E = qDateSwitchView;
        this.F = qSleepAnalysisView;
        this.G = qSleepAnalysisView2;
        this.H = qSleepAnalysisView3;
        this.I = qSleepAnalysisView4;
        this.J = recyclerView;
        this.K = nestedScrollView2;
        this.L = qSleepBloodOxygenLineChartHomeView;
        this.M = constraintLayout11;
        this.N = qHeartSleepDetailLineChartView;
        this.O = ringSleepHrvChartHomeView;
        this.P = constraintLayout12;
        this.Q = constraintLayout13;
        this.R = recyclerView2;
        this.S = ringSleepTemperatureLineChartView;
        this.T = textView;
        this.U = textView2;
        this.V = textView3;
        this.W = textView4;
        this.X = textView5;
        this.Y = textView6;
        this.Z = textView7;
        this.a0 = textView8;
        this.b0 = textView9;
        this.c0 = textView10;
        this.d0 = textView11;
        this.e0 = textView12;
        this.f0 = textView13;
        this.g0 = textView14;
        this.h0 = textView15;
        this.i0 = textView16;
        this.j0 = textView17;
        this.k0 = textView18;
        this.l0 = textView19;
        this.m0 = textView20;
        this.n0 = textView21;
        this.o0 = textView22;
        this.p0 = textView23;
        this.q0 = textView24;
        this.r0 = textView25;
        this.s0 = textView26;
        this.t0 = textView27;
        this.u0 = textView28;
        this.v0 = textView29;
        this.B0 = textView30;
        this.C0 = textView31;
        this.D0 = textView32;
        this.E0 = textView33;
        this.F0 = textView34;
        this.G0 = textView35;
        this.H0 = textView36;
        this.I0 = textView37;
        this.J0 = textView38;
        this.K0 = textView39;
        this.L0 = textView40;
        this.M0 = textView41;
        this.N0 = textView42;
        this.O0 = textView43;
        this.P0 = textView44;
        this.Q0 = textView45;
        this.R0 = textView46;
        this.S0 = textView47;
        this.T0 = textView48;
        this.U0 = textView49;
        this.V0 = textView50;
        this.W0 = textView51;
        this.X0 = textView52;
        this.Y0 = textView53;
        this.Z0 = textView54;
        this.a1 = textView55;
        this.b1 = textView56;
        this.c1 = textView57;
        this.d1 = textView58;
        this.e1 = textView59;
        this.f1 = recyclerView3;
    }

    @NonNull
    public static FragmentDaySleepBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.cls_lunch_sleep;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.cs_1;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout2 != null) {
                i = R.id.cs_2;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout3 != null) {
                    i = R.id.csl_info_view;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout4 != null) {
                        i = R.id.csl_info_view_1;
                        ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout5 != null) {
                            i = R.id.csl_info_view_2;
                            ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout6 != null) {
                                i = R.id.csl_info_view_bp;
                                ConstraintLayout constraintLayout7 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout7 != null) {
                                    i = R.id.csl_info_view_heart;
                                    ConstraintLayout constraintLayout8 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (constraintLayout8 != null) {
                                        i = R.id.csl_info_view_hrv;
                                        ConstraintLayout constraintLayout9 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout9 != null) {
                                            i = R.id.csl_pie_view;
                                            ConstraintLayout constraintLayout10 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (constraintLayout10 != null) {
                                                i = R.id.day_sleep_bar_view;
                                                QSleepBarChart qSleepBarChart = (QSleepBarChart) ViewBindings.findChildViewById(view, i);
                                                if (qSleepBarChart != null) {
                                                    i = R.id.group_1;
                                                    Group group = (Group) ViewBindings.findChildViewById(view, i);
                                                    if (group != null) {
                                                        i = R.id.home_sleep_view;
                                                        QSleepCirclePieDataView qSleepCirclePieDataView = (QSleepCirclePieDataView) ViewBindings.findChildViewById(view, i);
                                                        if (qSleepCirclePieDataView != null) {
                                                            i = R.id.image_1;
                                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView != null) {
                                                                i = R.id.image_2;
                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                if (imageView2 != null) {
                                                                    i = R.id.image_end_1;
                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                    if (imageView3 != null) {
                                                                        i = R.id.image_start_1;
                                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                        if (imageView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.line_2))) != null) {
                                                                            i = R.id.pb_awake_1;
                                                                            ZzHorizontalProgressBar zzHorizontalProgressBar = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                            if (zzHorizontalProgressBar != null) {
                                                                                i = R.id.pb_deep_1;
                                                                                ZzHorizontalProgressBar zzHorizontalProgressBar2 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                if (zzHorizontalProgressBar2 != null) {
                                                                                    i = R.id.pb_light_1;
                                                                                    ZzHorizontalProgressBar zzHorizontalProgressBar3 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                    if (zzHorizontalProgressBar3 != null) {
                                                                                        i = R.id.pb_rapid_1;
                                                                                        ZzHorizontalProgressBar zzHorizontalProgressBar4 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                        if (zzHorizontalProgressBar4 != null) {
                                                                                            i = R.id.pb_sleep_1;
                                                                                            ZzHorizontalProgressBar zzHorizontalProgressBar5 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                            if (zzHorizontalProgressBar5 != null) {
                                                                                                i = R.id.pb_sleep_2;
                                                                                                ZzHorizontalProgressBar zzHorizontalProgressBar6 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                if (zzHorizontalProgressBar6 != null) {
                                                                                                    i = R.id.pb_sleep_3;
                                                                                                    ZzHorizontalProgressBar zzHorizontalProgressBar7 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                    if (zzHorizontalProgressBar7 != null) {
                                                                                                        i = R.id.pb_sleep_4;
                                                                                                        ZzHorizontalProgressBar zzHorizontalProgressBar8 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                        if (zzHorizontalProgressBar8 != null) {
                                                                                                            i = R.id.pb_sleep_5;
                                                                                                            ZzHorizontalProgressBar zzHorizontalProgressBar9 = (ZzHorizontalProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                            if (zzHorizontalProgressBar9 != null) {
                                                                                                                i = R.id.progress_value;
                                                                                                                CircularProgressBar circularProgressBar = (CircularProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                                if (circularProgressBar != null) {
                                                                                                                    i = R.id.qc_date_change;
                                                                                                                    QDateSwitchView qDateSwitchView = (QDateSwitchView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (qDateSwitchView != null) {
                                                                                                                        i = R.id.qc_sleep_1;
                                                                                                                        QSleepAnalysisView qSleepAnalysisView = (QSleepAnalysisView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (qSleepAnalysisView != null) {
                                                                                                                            i = R.id.qc_sleep_2;
                                                                                                                            QSleepAnalysisView qSleepAnalysisView2 = (QSleepAnalysisView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (qSleepAnalysisView2 != null) {
                                                                                                                                i = R.id.qc_sleep3;
                                                                                                                                QSleepAnalysisView qSleepAnalysisView3 = (QSleepAnalysisView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (qSleepAnalysisView3 != null) {
                                                                                                                                    i = R.id.qc_sleep_4;
                                                                                                                                    QSleepAnalysisView qSleepAnalysisView4 = (QSleepAnalysisView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (qSleepAnalysisView4 != null) {
                                                                                                                                        i = R.id.rcyLunch;
                                                                                                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (recyclerView != null) {
                                                                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) view;
                                                                                                                                            i = R.id.sleep_bo_view;
                                                                                                                                            QSleepBloodOxygenLineChartHomeView qSleepBloodOxygenLineChartHomeView = (QSleepBloodOxygenLineChartHomeView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (qSleepBloodOxygenLineChartHomeView != null) {
                                                                                                                                                i = R.id.sleep_ctl;
                                                                                                                                                ConstraintLayout constraintLayout11 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (constraintLayout11 != null) {
                                                                                                                                                    i = R.id.sleep_detail_heart_line;
                                                                                                                                                    QHeartSleepDetailLineChartView qHeartSleepDetailLineChartView = (QHeartSleepDetailLineChartView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (qHeartSleepDetailLineChartView != null) {
                                                                                                                                                        i = R.id.sleep_hrv_view;
                                                                                                                                                        RingSleepHrvChartHomeView ringSleepHrvChartHomeView = (RingSleepHrvChartHomeView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (ringSleepHrvChartHomeView != null) {
                                                                                                                                                            i = R.id.sleep_no_data;
                                                                                                                                                            ConstraintLayout constraintLayout12 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (constraintLayout12 != null) {
                                                                                                                                                                i = R.id.sleep_target_1;
                                                                                                                                                                ConstraintLayout constraintLayout13 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (constraintLayout13 != null) {
                                                                                                                                                                    i = R.id.sleep_target_rcv;
                                                                                                                                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (recyclerView2 != null) {
                                                                                                                                                                        i = R.id.temp_chat_view;
                                                                                                                                                                        RingSleepTemperatureLineChartView ringSleepTemperatureLineChartView = (RingSleepTemperatureLineChartView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (ringSleepTemperatureLineChartView != null) {
                                                                                                                                                                            i = R.id.top_bg_1;
                                                                                                                                                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (textView != null) {
                                                                                                                                                                                i = R.id.tv_1;
                                                                                                                                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (textView2 != null) {
                                                                                                                                                                                    i = R.id.tv_2;
                                                                                                                                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (textView3 != null) {
                                                                                                                                                                                        i = R.id.tv_info_1;
                                                                                                                                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (textView4 != null) {
                                                                                                                                                                                            i = R.id.tv_ing_1;
                                                                                                                                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (textView5 != null) {
                                                                                                                                                                                                i = R.id.tv_ing_2;
                                                                                                                                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (textView6 != null) {
                                                                                                                                                                                                    i = R.id.tv_lunch_title;
                                                                                                                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (textView7 != null) {
                                                                                                                                                                                                        i = R.id.tv_progress_value;
                                                                                                                                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (textView8 != null) {
                                                                                                                                                                                                            i = R.id.tv_progress_value_unit;
                                                                                                                                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (textView9 != null) {
                                                                                                                                                                                                                i = R.id.tv_sleep_1;
                                                                                                                                                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (textView10 != null) {
                                                                                                                                                                                                                    i = R.id.tv_sleep_2;
                                                                                                                                                                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (textView11 != null) {
                                                                                                                                                                                                                        i = R.id.tv_sleep_2_1;
                                                                                                                                                                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView12 != null) {
                                                                                                                                                                                                                            i = R.id.tv_sleep_3;
                                                                                                                                                                                                                            TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (textView13 != null) {
                                                                                                                                                                                                                                i = R.id.tv_sleep_3_1;
                                                                                                                                                                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (textView14 != null) {
                                                                                                                                                                                                                                    i = R.id.tv_sleep_4;
                                                                                                                                                                                                                                    TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                                                                                        i = R.id.tv_sleep_4_1;
                                                                                                                                                                                                                                        TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                                                                                            i = R.id.tv_sleep_5;
                                                                                                                                                                                                                                            TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                                                                                                i = R.id.tv_sleep_5_1;
                                                                                                                                                                                                                                                TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (textView18 != null) {
                                                                                                                                                                                                                                                    i = R.id.tv_sleep_6;
                                                                                                                                                                                                                                                    TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (textView19 != null) {
                                                                                                                                                                                                                                                        i = R.id.tv_sleep_6_1;
                                                                                                                                                                                                                                                        TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (textView20 != null) {
                                                                                                                                                                                                                                                            i = R.id.tv_sleep_awake;
                                                                                                                                                                                                                                                            TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (textView21 != null) {
                                                                                                                                                                                                                                                                i = R.id.tv_sleep_awake_1;
                                                                                                                                                                                                                                                                TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                if (textView22 != null) {
                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_awake_1_progress;
                                                                                                                                                                                                                                                                    TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                    if (textView23 != null) {
                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_awake_1_time;
                                                                                                                                                                                                                                                                        TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                        if (textView24 != null) {
                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_awake_2;
                                                                                                                                                                                                                                                                            TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                            if (textView25 != null) {
                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_deep;
                                                                                                                                                                                                                                                                                TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                if (textView26 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_deep_1;
                                                                                                                                                                                                                                                                                    TextView textView27 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                    if (textView27 != null) {
                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_deep_1_progress;
                                                                                                                                                                                                                                                                                        TextView textView28 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                        if (textView28 != null) {
                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_deep_1_time;
                                                                                                                                                                                                                                                                                            TextView textView29 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                            if (textView29 != null) {
                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_deep_2;
                                                                                                                                                                                                                                                                                                TextView textView30 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                if (textView30 != null) {
                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_h;
                                                                                                                                                                                                                                                                                                    TextView textView31 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                    if (textView31 != null) {
                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_h_unit;
                                                                                                                                                                                                                                                                                                        TextView textView32 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                        if (textView32 != null) {
                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_light;
                                                                                                                                                                                                                                                                                                            TextView textView33 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                            if (textView33 != null) {
                                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_light_1;
                                                                                                                                                                                                                                                                                                                TextView textView34 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                if (textView34 != null) {
                                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_light_1_progress;
                                                                                                                                                                                                                                                                                                                    TextView textView35 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                    if (textView35 != null) {
                                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_light_1_time;
                                                                                                                                                                                                                                                                                                                        TextView textView36 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                        if (textView36 != null) {
                                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_light_2;
                                                                                                                                                                                                                                                                                                                            TextView textView37 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                            if (textView37 != null) {
                                                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_m;
                                                                                                                                                                                                                                                                                                                                TextView textView38 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                if (textView38 != null) {
                                                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_m_unit;
                                                                                                                                                                                                                                                                                                                                    TextView textView39 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                    if (textView39 != null) {
                                                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_min;
                                                                                                                                                                                                                                                                                                                                        TextView textView40 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                        if (textView40 != null) {
                                                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_range;
                                                                                                                                                                                                                                                                                                                                            TextView textView41 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                            if (textView41 != null) {
                                                                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_rapid;
                                                                                                                                                                                                                                                                                                                                                TextView textView42 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                if (textView42 != null) {
                                                                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_rapid_1;
                                                                                                                                                                                                                                                                                                                                                    TextView textView43 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                    if (textView43 != null) {
                                                                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_rapid_1_progress;
                                                                                                                                                                                                                                                                                                                                                        TextView textView44 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                        if (textView44 != null) {
                                                                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_rapid_1_time;
                                                                                                                                                                                                                                                                                                                                                            TextView textView45 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                            if (textView45 != null) {
                                                                                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_score_1;
                                                                                                                                                                                                                                                                                                                                                                TextView textView46 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                if (textView46 != null) {
                                                                                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_score_1_title;
                                                                                                                                                                                                                                                                                                                                                                    TextView textView47 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                    if (textView47 != null) {
                                                                                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_score_2;
                                                                                                                                                                                                                                                                                                                                                                        TextView textView48 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                        if (textView48 != null) {
                                                                                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_score_2_title;
                                                                                                                                                                                                                                                                                                                                                                            TextView textView49 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                            if (textView49 != null) {
                                                                                                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_time_rang;
                                                                                                                                                                                                                                                                                                                                                                                TextView textView50 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                if (textView50 != null) {
                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_title;
                                                                                                                                                                                                                                                                                                                                                                                    TextView textView51 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                    if (textView51 != null) {
                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_type;
                                                                                                                                                                                                                                                                                                                                                                                        TextView textView52 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                        if (textView52 != null) {
                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_unit;
                                                                                                                                                                                                                                                                                                                                                                                            TextView textView53 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                            if (textView53 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.tv_temp;
                                                                                                                                                                                                                                                                                                                                                                                                TextView textView54 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                if (textView54 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.tv_temp_1;
                                                                                                                                                                                                                                                                                                                                                                                                    TextView textView55 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                    if (textView55 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.tv_temp_2;
                                                                                                                                                                                                                                                                                                                                                                                                        TextView textView56 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                        if (textView56 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.tv_temp_high_value;
                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView57 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                            if (textView57 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.tv_temp_low_value;
                                                                                                                                                                                                                                                                                                                                                                                                                TextView textView58 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                if (textView58 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.tv_total_sleep_time;
                                                                                                                                                                                                                                                                                                                                                                                                                    TextView textView59 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                    if (textView59 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.week_day_rcv;
                                                                                                                                                                                                                                                                                                                                                                                                                        RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                        if (recyclerView3 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                            return new FragmentDaySleepBinding(nestedScrollView, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, constraintLayout8, constraintLayout9, constraintLayout10, qSleepBarChart, group, qSleepCirclePieDataView, imageView, imageView2, imageView3, imageView4, viewFindChildViewById, viewFindChildViewById2, zzHorizontalProgressBar, zzHorizontalProgressBar2, zzHorizontalProgressBar3, zzHorizontalProgressBar4, zzHorizontalProgressBar5, zzHorizontalProgressBar6, zzHorizontalProgressBar7, zzHorizontalProgressBar8, zzHorizontalProgressBar9, circularProgressBar, qDateSwitchView, qSleepAnalysisView, qSleepAnalysisView2, qSleepAnalysisView3, qSleepAnalysisView4, recyclerView, nestedScrollView, qSleepBloodOxygenLineChartHomeView, constraintLayout11, qHeartSleepDetailLineChartView, ringSleepHrvChartHomeView, constraintLayout12, constraintLayout13, recyclerView2, ringSleepTemperatureLineChartView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, textView35, textView36, textView37, textView38, textView39, textView40, textView41, textView42, textView43, textView44, textView45, textView46, textView47, textView48, textView49, textView50, textView51, textView52, textView53, textView54, textView55, textView56, textView57, textView58, textView59, recyclerView3);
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
    public static FragmentDaySleepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDaySleepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_day_sleep, viewGroup, false);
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
