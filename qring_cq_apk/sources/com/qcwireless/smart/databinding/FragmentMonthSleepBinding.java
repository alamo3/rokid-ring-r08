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
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.base.view.QProgressSleepCircle;
import com.qcwireless.smart.ui.base.view.QSleepAnalysisView;
import com.qcwireless.smart.ui.base.view.QSleepCirclePieDataView;
import com.qcwireless.smart.ui.base.view.QSleepMonthBarView;
import me.zhouzhuo.zzhorizontalprogressbar.ZzHorizontalProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentMonthSleepBinding implements ViewBinding {
    public final Group A;
    public final Group B;
    public final TextView B0;
    public final ConstraintLayout C;
    public final TextView C0;
    public final ConstraintLayout D;
    public final TextView D0;
    public final TextView E;
    public final TextView E0;
    public final TextView F;
    public final TextView F0;
    public final TextView G;
    public final TextView G0;
    public final TextView H;
    public final TextView H0;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final TextView T;
    public final TextView U;
    public final TextView V;
    public final TextView W;
    public final TextView X;
    public final TextView Y;
    public final TextView Z;
    public final NestedScrollView a;
    public final TextView a0;
    public final ConstraintLayout b;
    public final TextView b0;
    public final ConstraintLayout c;
    public final TextView c0;
    public final ConstraintLayout d;
    public final TextView d0;
    public final ConstraintLayout e;
    public final TextView e0;
    public final Group f;
    public final TextView f0;
    public final QSleepCirclePieDataView g;
    public final TextView g0;
    public final ImageView h;
    public final TextView h0;
    public final ImageView i;
    public final TextView i0;
    public final View j;
    public final TextView j0;
    public final QSleepMonthBarView k;
    public final TextView k0;
    public final ZzHorizontalProgressBar l;
    public final TextView l0;
    public final ZzHorizontalProgressBar m;
    public final TextView m0;
    public final ZzHorizontalProgressBar n;
    public final TextView n0;
    public final ZzHorizontalProgressBar o;
    public final TextView o0;
    public final ZzHorizontalProgressBar p;
    public final TextView p0;
    public final ZzHorizontalProgressBar q;
    public final TextView q0;
    public final ZzHorizontalProgressBar r;
    public final TextView r0;
    public final ZzHorizontalProgressBar s;
    public final TextView s0;
    public final ZzHorizontalProgressBar t;
    public final TextView t0;
    public final QProgressSleepCircle u;
    public final TextView u0;
    public final QDateMonthSwitchView v;
    public final TextView v0;
    public final QSleepAnalysisView w;
    public final QSleepAnalysisView x;
    public final QSleepAnalysisView y;
    public final QSleepAnalysisView z;

    private FragmentMonthSleepBinding(@NonNull NestedScrollView nestedScrollView, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull Group group, @NonNull QSleepCirclePieDataView qSleepCirclePieDataView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull View view, @NonNull QSleepMonthBarView qSleepMonthBarView, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar2, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar3, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar4, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar5, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar6, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar7, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar8, @NonNull ZzHorizontalProgressBar zzHorizontalProgressBar9, @NonNull QProgressSleepCircle qProgressSleepCircle, @NonNull QDateMonthSwitchView qDateMonthSwitchView, @NonNull QSleepAnalysisView qSleepAnalysisView, @NonNull QSleepAnalysisView qSleepAnalysisView2, @NonNull QSleepAnalysisView qSleepAnalysisView3, @NonNull QSleepAnalysisView qSleepAnalysisView4, @NonNull Group group2, @NonNull Group group3, @NonNull ConstraintLayout constraintLayout5, @NonNull ConstraintLayout constraintLayout6, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull TextView textView18, @NonNull TextView textView19, @NonNull TextView textView20, @NonNull TextView textView21, @NonNull TextView textView22, @NonNull TextView textView23, @NonNull TextView textView24, @NonNull TextView textView25, @NonNull TextView textView26, @NonNull TextView textView27, @NonNull TextView textView28, @NonNull TextView textView29, @NonNull TextView textView30, @NonNull TextView textView31, @NonNull TextView textView32, @NonNull TextView textView33, @NonNull TextView textView34, @NonNull TextView textView35, @NonNull TextView textView36, @NonNull TextView textView37, @NonNull TextView textView38, @NonNull TextView textView39, @NonNull TextView textView40, @NonNull TextView textView41, @NonNull TextView textView42, @NonNull TextView textView43, @NonNull TextView textView44, @NonNull TextView textView45, @NonNull TextView textView46, @NonNull TextView textView47, @NonNull TextView textView48, @NonNull TextView textView49, @NonNull TextView textView50, @NonNull TextView textView51) {
        this.a = nestedScrollView;
        this.b = constraintLayout;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = constraintLayout4;
        this.f = group;
        this.g = qSleepCirclePieDataView;
        this.h = imageView;
        this.i = imageView2;
        this.j = view;
        this.k = qSleepMonthBarView;
        this.l = zzHorizontalProgressBar;
        this.m = zzHorizontalProgressBar2;
        this.n = zzHorizontalProgressBar3;
        this.o = zzHorizontalProgressBar4;
        this.p = zzHorizontalProgressBar5;
        this.q = zzHorizontalProgressBar6;
        this.r = zzHorizontalProgressBar7;
        this.s = zzHorizontalProgressBar8;
        this.t = zzHorizontalProgressBar9;
        this.u = qProgressSleepCircle;
        this.v = qDateMonthSwitchView;
        this.w = qSleepAnalysisView;
        this.x = qSleepAnalysisView2;
        this.y = qSleepAnalysisView3;
        this.z = qSleepAnalysisView4;
        this.A = group2;
        this.B = group3;
        this.C = constraintLayout5;
        this.D = constraintLayout6;
        this.E = textView;
        this.F = textView2;
        this.G = textView3;
        this.H = textView4;
        this.I = textView5;
        this.J = textView6;
        this.K = textView7;
        this.L = textView8;
        this.M = textView9;
        this.N = textView10;
        this.O = textView11;
        this.P = textView12;
        this.Q = textView13;
        this.R = textView14;
        this.S = textView15;
        this.T = textView16;
        this.U = textView17;
        this.V = textView18;
        this.W = textView19;
        this.X = textView20;
        this.Y = textView21;
        this.Z = textView22;
        this.a0 = textView23;
        this.b0 = textView24;
        this.c0 = textView25;
        this.d0 = textView26;
        this.e0 = textView27;
        this.f0 = textView28;
        this.g0 = textView29;
        this.h0 = textView30;
        this.i0 = textView31;
        this.j0 = textView32;
        this.k0 = textView33;
        this.l0 = textView34;
        this.m0 = textView35;
        this.n0 = textView36;
        this.o0 = textView37;
        this.p0 = textView38;
        this.q0 = textView39;
        this.r0 = textView40;
        this.s0 = textView41;
        this.t0 = textView42;
        this.u0 = textView43;
        this.v0 = textView44;
        this.B0 = textView45;
        this.C0 = textView46;
        this.D0 = textView47;
        this.E0 = textView48;
        this.F0 = textView49;
        this.G0 = textView50;
        this.H0 = textView51;
    }

    @NonNull
    public static FragmentMonthSleepBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.cs_1;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.cs_2;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout2 != null) {
                i = R.id.csl_info_view;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout3 != null) {
                    i = R.id.csl_pie_view;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout4 != null) {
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
                                    if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null) {
                                        i = R.id.month_sleep_bar_view;
                                        QSleepMonthBarView qSleepMonthBarView = (QSleepMonthBarView) ViewBindings.findChildViewById(view, i);
                                        if (qSleepMonthBarView != null) {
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
                                                                                QProgressSleepCircle qProgressSleepCircle = (QProgressSleepCircle) ViewBindings.findChildViewById(view, i);
                                                                                if (qProgressSleepCircle != null) {
                                                                                    i = R.id.qc_date_change;
                                                                                    QDateMonthSwitchView qDateMonthSwitchView = (QDateMonthSwitchView) ViewBindings.findChildViewById(view, i);
                                                                                    if (qDateMonthSwitchView != null) {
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
                                                                                                        i = R.id.show_bo;
                                                                                                        Group group2 = (Group) ViewBindings.findChildViewById(view, i);
                                                                                                        if (group2 != null) {
                                                                                                            i = R.id.show_hrv;
                                                                                                            Group group3 = (Group) ViewBindings.findChildViewById(view, i);
                                                                                                            if (group3 != null) {
                                                                                                                i = R.id.sleep_ctl;
                                                                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (constraintLayout5 != null) {
                                                                                                                    i = R.id.sleep_no_data;
                                                                                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (constraintLayout6 != null) {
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
                                                                                                                                        i = R.id.tv_progress_value;
                                                                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView5 != null) {
                                                                                                                                            i = R.id.tv_progress_value_unit;
                                                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (textView6 != null) {
                                                                                                                                                i = R.id.tv_sleep_1;
                                                                                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (textView7 != null) {
                                                                                                                                                    i = R.id.tv_sleep_2;
                                                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (textView8 != null) {
                                                                                                                                                        i = R.id.tv_sleep_2_1;
                                                                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (textView9 != null) {
                                                                                                                                                            i = R.id.tv_sleep_3;
                                                                                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (textView10 != null) {
                                                                                                                                                                i = R.id.tv_sleep_3_1;
                                                                                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                    i = R.id.tv_sleep_4;
                                                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                                        i = R.id.tv_sleep_4_1;
                                                                                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (textView13 != null) {
                                                                                                                                                                            i = R.id.tv_sleep_5;
                                                                                                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (textView14 != null) {
                                                                                                                                                                                i = R.id.tv_sleep_5_1;
                                                                                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (textView15 != null) {
                                                                                                                                                                                    i = R.id.tv_sleep_6;
                                                                                                                                                                                    TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                                                        i = R.id.tv_sleep_6_1;
                                                                                                                                                                                        TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (textView17 != null) {
                                                                                                                                                                                            i = R.id.tv_sleep_awake;
                                                                                                                                                                                            TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                i = R.id.tv_sleep_awake_1;
                                                                                                                                                                                                TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                                                    i = R.id.tv_sleep_awake_1_progress;
                                                                                                                                                                                                    TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                                                                        i = R.id.tv_sleep_awake_1_time;
                                                                                                                                                                                                        TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (textView21 != null) {
                                                                                                                                                                                                            i = R.id.tv_sleep_awake_2;
                                                                                                                                                                                                            TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (textView22 != null) {
                                                                                                                                                                                                                i = R.id.tv_sleep_deep;
                                                                                                                                                                                                                TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (textView23 != null) {
                                                                                                                                                                                                                    i = R.id.tv_sleep_deep_1;
                                                                                                                                                                                                                    TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (textView24 != null) {
                                                                                                                                                                                                                        i = R.id.tv_sleep_deep_1_progress;
                                                                                                                                                                                                                        TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView25 != null) {
                                                                                                                                                                                                                            i = R.id.tv_sleep_deep_1_time;
                                                                                                                                                                                                                            TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (textView26 != null) {
                                                                                                                                                                                                                                i = R.id.tv_sleep_deep_2;
                                                                                                                                                                                                                                TextView textView27 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (textView27 != null) {
                                                                                                                                                                                                                                    i = R.id.tv_sleep_h;
                                                                                                                                                                                                                                    TextView textView28 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (textView28 != null) {
                                                                                                                                                                                                                                        i = R.id.tv_sleep_h_unit;
                                                                                                                                                                                                                                        TextView textView29 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (textView29 != null) {
                                                                                                                                                                                                                                            i = R.id.tv_sleep_light;
                                                                                                                                                                                                                                            TextView textView30 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (textView30 != null) {
                                                                                                                                                                                                                                                i = R.id.tv_sleep_light_1;
                                                                                                                                                                                                                                                TextView textView31 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (textView31 != null) {
                                                                                                                                                                                                                                                    i = R.id.tv_sleep_light_1_progress;
                                                                                                                                                                                                                                                    TextView textView32 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (textView32 != null) {
                                                                                                                                                                                                                                                        i = R.id.tv_sleep_light_1_time;
                                                                                                                                                                                                                                                        TextView textView33 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (textView33 != null) {
                                                                                                                                                                                                                                                            i = R.id.tv_sleep_light_2;
                                                                                                                                                                                                                                                            TextView textView34 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (textView34 != null) {
                                                                                                                                                                                                                                                                i = R.id.tv_sleep_m;
                                                                                                                                                                                                                                                                TextView textView35 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                if (textView35 != null) {
                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_m_unit;
                                                                                                                                                                                                                                                                    TextView textView36 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                    if (textView36 != null) {
                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_min;
                                                                                                                                                                                                                                                                        TextView textView37 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                        if (textView37 != null) {
                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_month_h;
                                                                                                                                                                                                                                                                            TextView textView38 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                            if (textView38 != null) {
                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_range;
                                                                                                                                                                                                                                                                                TextView textView39 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                if (textView39 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_rapid;
                                                                                                                                                                                                                                                                                    TextView textView40 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                    if (textView40 != null) {
                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_rapid_1;
                                                                                                                                                                                                                                                                                        TextView textView41 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                        if (textView41 != null) {
                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_rapid_1_progress;
                                                                                                                                                                                                                                                                                            TextView textView42 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                            if (textView42 != null) {
                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_rapid_1_time;
                                                                                                                                                                                                                                                                                                TextView textView43 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                if (textView43 != null) {
                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_score_1;
                                                                                                                                                                                                                                                                                                    TextView textView44 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                    if (textView44 != null) {
                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_score_1_title;
                                                                                                                                                                                                                                                                                                        TextView textView45 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                        if (textView45 != null) {
                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_score_2;
                                                                                                                                                                                                                                                                                                            TextView textView46 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                            if (textView46 != null) {
                                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_score_2_title;
                                                                                                                                                                                                                                                                                                                TextView textView47 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                if (textView47 != null) {
                                                                                                                                                                                                                                                                                                                    i = R.id.tv_sleep_time_rang;
                                                                                                                                                                                                                                                                                                                    TextView textView48 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                    if (textView48 != null) {
                                                                                                                                                                                                                                                                                                                        i = R.id.tv_sleep_title;
                                                                                                                                                                                                                                                                                                                        TextView textView49 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                        if (textView49 != null) {
                                                                                                                                                                                                                                                                                                                            i = R.id.tv_sleep_type;
                                                                                                                                                                                                                                                                                                                            TextView textView50 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                            if (textView50 != null) {
                                                                                                                                                                                                                                                                                                                                i = R.id.tv_sleep_unit;
                                                                                                                                                                                                                                                                                                                                TextView textView51 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                if (textView51 != null) {
                                                                                                                                                                                                                                                                                                                                    return new FragmentMonthSleepBinding((NestedScrollView) view, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, group, qSleepCirclePieDataView, imageView, imageView2, viewFindChildViewById, qSleepMonthBarView, zzHorizontalProgressBar, zzHorizontalProgressBar2, zzHorizontalProgressBar3, zzHorizontalProgressBar4, zzHorizontalProgressBar5, zzHorizontalProgressBar6, zzHorizontalProgressBar7, zzHorizontalProgressBar8, zzHorizontalProgressBar9, qProgressSleepCircle, qDateMonthSwitchView, qSleepAnalysisView, qSleepAnalysisView2, qSleepAnalysisView3, qSleepAnalysisView4, group2, group3, constraintLayout5, constraintLayout6, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, textView35, textView36, textView37, textView38, textView39, textView40, textView41, textView42, textView43, textView44, textView45, textView46, textView47, textView48, textView49, textView50, textView51);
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
    public static FragmentMonthSleepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentMonthSleepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_month_sleep, viewGroup, false);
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
