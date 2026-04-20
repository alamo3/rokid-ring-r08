package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.BatteryImage;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentMineBinding implements ViewBinding {
    public final QSettingItem A;
    public final QSettingItem B;
    public final QSettingItem C;
    public final QSettingItem D;
    public final QSettingItem E;
    public final QSettingItemWithClickSystem F;
    public final QSettingItemWithClickSystem G;
    public final QSettingItem H;
    public final QSettingItem I;
    public final QSettingItem J;
    public final QSettingItem K;
    public final QSettingItem L;
    public final QSettingItem M;
    public final QSettingItem N;
    public final QSettingItem O;
    public final QSettingItem P;
    public final QSettingItem Q;
    public final QSettingItem R;
    public final QSettingItem S;
    public final QSettingItem T;
    public final QSettingItem U;
    public final QSettingItem V;
    public final QSettingItemTitleSubTitleSystem W;
    public final QSettingItemTitleSubTitleSystem X;
    public final ConstraintLayout Y;
    public final ConstraintLayout Z;
    public final ConstraintLayout a;
    public final TextView a0;
    public final Button b;
    public final TextView b0;
    public final TextView c;
    public final TextView c0;
    public final TextView d;
    public final TextView d0;
    public final ConstraintLayout e;
    public final TextView e0;
    public final ConstraintLayout f;
    public final TextView f0;
    public final Group g;
    public final TextView g0;
    public final View h;
    public final TextView h0;
    public final View i;
    public final TextView i0;
    public final ImageView j;
    public final TextView j0;
    public final ImageView k;
    public final TextView k0;
    public final BatteryImage l;
    public final TextView l0;
    public final ImageView m;
    public final TextView m0;
    public final ImageView n;
    public final FrameLayout n0;
    public final ImageView o;
    public final TextView o0;
    public final ImageView p;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final ImageView t;
    public final ConstraintLayout u;
    public final TextView v;
    public final QSettingItem w;
    public final QSettingItem x;
    public final QSettingItem y;
    public final QSettingItem z;

    private FragmentMineBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull Group group, @NonNull View view, @NonNull View view2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull BatteryImage batteryImage, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull ImageView imageView6, @NonNull ConstraintLayout constraintLayout4, @NonNull ConstraintLayout constraintLayout5, @NonNull ImageView imageView7, @NonNull ImageView imageView8, @NonNull ConstraintLayout constraintLayout6, @NonNull TextView textView3, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItem qSettingItem3, @NonNull QSettingItem qSettingItem4, @NonNull QSettingItem qSettingItem5, @NonNull QSettingItem qSettingItem6, @NonNull QSettingItem qSettingItem7, @NonNull QSettingItem qSettingItem8, @NonNull QSettingItem qSettingItem9, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem2, @NonNull QSettingItem qSettingItem10, @NonNull QSettingItem qSettingItem11, @NonNull QSettingItem qSettingItem12, @NonNull QSettingItem qSettingItem13, @NonNull QSettingItem qSettingItem14, @NonNull QSettingItem qSettingItem15, @NonNull QSettingItem qSettingItem16, @NonNull QSettingItem qSettingItem17, @NonNull QSettingItem qSettingItem18, @NonNull QSettingItem qSettingItem19, @NonNull QSettingItem qSettingItem20, @NonNull QSettingItem qSettingItem21, @NonNull QSettingItem qSettingItem22, @NonNull QSettingItem qSettingItem23, @NonNull QSettingItem qSettingItem24, @NonNull QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem, @NonNull QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem2, @NonNull ConstraintLayout constraintLayout7, @NonNull ConstraintLayout constraintLayout8, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull FrameLayout frameLayout, @NonNull TextView textView17) {
        this.a = constraintLayout;
        this.b = button;
        this.c = textView;
        this.d = textView2;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = group;
        this.h = view;
        this.i = view2;
        this.j = imageView;
        this.k = imageView2;
        this.l = batteryImage;
        this.m = imageView3;
        this.n = imageView4;
        this.o = imageView5;
        this.p = imageView6;
        this.q = constraintLayout4;
        this.r = constraintLayout5;
        this.s = imageView7;
        this.t = imageView8;
        this.u = constraintLayout6;
        this.v = textView3;
        this.w = qSettingItem;
        this.x = qSettingItem2;
        this.y = qSettingItem3;
        this.z = qSettingItem4;
        this.A = qSettingItem5;
        this.B = qSettingItem6;
        this.C = qSettingItem7;
        this.D = qSettingItem8;
        this.E = qSettingItem9;
        this.F = qSettingItemWithClickSystem;
        this.G = qSettingItemWithClickSystem2;
        this.H = qSettingItem10;
        this.I = qSettingItem11;
        this.J = qSettingItem12;
        this.K = qSettingItem13;
        this.L = qSettingItem14;
        this.M = qSettingItem15;
        this.N = qSettingItem16;
        this.O = qSettingItem17;
        this.P = qSettingItem18;
        this.Q = qSettingItem19;
        this.R = qSettingItem20;
        this.S = qSettingItem21;
        this.T = qSettingItem22;
        this.U = qSettingItem23;
        this.V = qSettingItem24;
        this.W = qSettingItemTitleSubTitleSystem;
        this.X = qSettingItemTitleSubTitleSystem2;
        this.Y = constraintLayout7;
        this.Z = constraintLayout8;
        this.a0 = textView4;
        this.b0 = textView5;
        this.c0 = textView6;
        this.d0 = textView7;
        this.e0 = textView8;
        this.f0 = textView9;
        this.g0 = textView10;
        this.h0 = textView11;
        this.i0 = textView12;
        this.j0 = textView13;
        this.k0 = textView14;
        this.l0 = textView15;
        this.m0 = textView16;
        this.n0 = frameLayout;
        this.o0 = textView17;
    }

    @NonNull
    public static FragmentMineBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.btn_add_device;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.btn_device_add;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.btn_firmware_update;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.cls_title;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.data_no_binding;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout2 != null) {
                            i = R.id.device_not_bind;
                            Group group = (Group) ViewBindings.findChildViewById(view, i);
                            if (group != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dot_1))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.dot_2))) != null) {
                                i = R.id.gesture_icon;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.gesture_touch;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.image_battery;
                                        BatteryImage batteryImage = (BatteryImage) ViewBindings.findChildViewById(view, i);
                                        if (batteryImage != null) {
                                            i = R.id.image_debug_bg;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView3 != null) {
                                                i = R.id.image_warming;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView4 != null) {
                                                    i = R.id.image_watch;
                                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView5 != null) {
                                                        i = R.id.iv_add_more_device;
                                                        ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView6 != null) {
                                                            i = R.id.layout_gesture;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                            if (constraintLayout3 != null) {
                                                                i = R.id.layout_touch;
                                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                if (constraintLayout4 != null) {
                                                                    i = R.id.light_icon;
                                                                    ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                    if (imageView7 != null) {
                                                                        i = R.id.light_icon_1;
                                                                        ImageView imageView8 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                        if (imageView8 != null) {
                                                                            i = R.id.light_setting;
                                                                            ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (constraintLayout5 != null) {
                                                                                i = R.id.mine_text_title;
                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView3 != null) {
                                                                                    i = R.id.qc_about_us;
                                                                                    QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                    if (qSettingItem != null) {
                                                                                        i = R.id.qc_bg_running;
                                                                                        QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                        if (qSettingItem2 != null) {
                                                                                            i = R.id.qc_cs;
                                                                                            QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                            if (qSettingItem3 != null) {
                                                                                                i = R.id.qc_feedback;
                                                                                                QSettingItem qSettingItem4 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                if (qSettingItem4 != null) {
                                                                                                    i = R.id.qc_game;
                                                                                                    QSettingItem qSettingItem5 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                    if (qSettingItem5 != null) {
                                                                                                        i = R.id.qc_goal_setting;
                                                                                                        QSettingItem qSettingItem6 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                        if (qSettingItem6 != null) {
                                                                                                            i = R.id.qc_help;
                                                                                                            QSettingItem qSettingItem7 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                            if (qSettingItem7 != null) {
                                                                                                                i = R.id.qc_other_setting;
                                                                                                                QSettingItem qSettingItem8 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                if (qSettingItem8 != null) {
                                                                                                                    i = R.id.qc_setting_ai_push;
                                                                                                                    QSettingItem qSettingItem9 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (qSettingItem9 != null) {
                                                                                                                        i = R.id.qc_setting_battery_warming;
                                                                                                                        QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (qSettingItemWithClickSystem != null) {
                                                                                                                            i = R.id.qc_setting_call_reminder;
                                                                                                                            QSettingItemWithClickSystem qSettingItemWithClickSystem2 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (qSettingItemWithClickSystem2 != null) {
                                                                                                                                i = R.id.qc_setting_camera;
                                                                                                                                QSettingItem qSettingItem10 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (qSettingItem10 != null) {
                                                                                                                                    i = R.id.qc_setting_dfu;
                                                                                                                                    QSettingItem qSettingItem11 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (qSettingItem11 != null) {
                                                                                                                                        i = R.id.qc_setting_disturb;
                                                                                                                                        QSettingItem qSettingItem12 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (qSettingItem12 != null) {
                                                                                                                                            i = R.id.qc_setting_find_watch;
                                                                                                                                            QSettingItem qSettingItem13 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (qSettingItem13 != null) {
                                                                                                                                                i = R.id.qc_setting_health_analysis;
                                                                                                                                                QSettingItem qSettingItem14 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (qSettingItem14 != null) {
                                                                                                                                                    i = R.id.qc_setting_healthy;
                                                                                                                                                    QSettingItem qSettingItem15 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (qSettingItem15 != null) {
                                                                                                                                                        i = R.id.qc_setting_message;
                                                                                                                                                        QSettingItem qSettingItem16 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (qSettingItem16 != null) {
                                                                                                                                                            i = R.id.qc_setting_reminder;
                                                                                                                                                            QSettingItem qSettingItem17 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (qSettingItem17 != null) {
                                                                                                                                                                i = R.id.qc_setting_system;
                                                                                                                                                                QSettingItem qSettingItem18 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (qSettingItem18 != null) {
                                                                                                                                                                    i = R.id.qc_setting_temp;
                                                                                                                                                                    QSettingItem qSettingItem19 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (qSettingItem19 != null) {
                                                                                                                                                                        i = R.id.qc_setting_time;
                                                                                                                                                                        QSettingItem qSettingItem20 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (qSettingItem20 != null) {
                                                                                                                                                                            i = R.id.qc_setting_unit;
                                                                                                                                                                            QSettingItem qSettingItem21 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (qSettingItem21 != null) {
                                                                                                                                                                                i = R.id.qc_skin;
                                                                                                                                                                                QSettingItem qSettingItem22 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (qSettingItem22 != null) {
                                                                                                                                                                                    i = R.id.qc_third;
                                                                                                                                                                                    QSettingItem qSettingItem23 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (qSettingItem23 != null) {
                                                                                                                                                                                        i = R.id.qc_user_profile;
                                                                                                                                                                                        QSettingItem qSettingItem24 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (qSettingItem24 != null) {
                                                                                                                                                                                            i = R.id.ring_setting_gesture;
                                                                                                                                                                                            QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = (QSettingItemTitleSubTitleSystem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (qSettingItemTitleSubTitleSystem != null) {
                                                                                                                                                                                                i = R.id.ring_setting_touch;
                                                                                                                                                                                                QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem2 = (QSettingItemTitleSubTitleSystem) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (qSettingItemTitleSubTitleSystem2 != null) {
                                                                                                                                                                                                    i = R.id.show_or_not;
                                                                                                                                                                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (constraintLayout6 != null) {
                                                                                                                                                                                                        i = R.id.top_device_layout;
                                                                                                                                                                                                        ConstraintLayout constraintLayout7 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (constraintLayout7 != null) {
                                                                                                                                                                                                            i = R.id.tv_bind;
                                                                                                                                                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (textView4 != null) {
                                                                                                                                                                                                                i = R.id.tv_ble_status;
                                                                                                                                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (textView5 != null) {
                                                                                                                                                                                                                    i = R.id.tv_camera;
                                                                                                                                                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (textView6 != null) {
                                                                                                                                                                                                                        i = R.id.tv_camera_1;
                                                                                                                                                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView7 != null) {
                                                                                                                                                                                                                            i = R.id.tv_device_address;
                                                                                                                                                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                                                                                i = R.id.tv_device_battery;
                                                                                                                                                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (textView9 != null) {
                                                                                                                                                                                                                                    i = R.id.tv_device_name;
                                                                                                                                                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (textView10 != null) {
                                                                                                                                                                                                                                        i = R.id.tv_device_unbind;
                                                                                                                                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                                                                                                            i = R.id.tv_firmware_version;
                                                                                                                                                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                                                                                                i = R.id.tv_healthy;
                                                                                                                                                                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (textView13 != null) {
                                                                                                                                                                                                                                                    i = R.id.tv_sleep_status;
                                                                                                                                                                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (textView14 != null) {
                                                                                                                                                                                                                                                        i = R.id.tv_text_1;
                                                                                                                                                                                                                                                        TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (textView15 != null) {
                                                                                                                                                                                                                                                            i = R.id.tv_text_2;
                                                                                                                                                                                                                                                            TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (textView16 != null) {
                                                                                                                                                                                                                                                                i = R.id.tv_top;
                                                                                                                                                                                                                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                if (frameLayout != null) {
                                                                                                                                                                                                                                                                    i = R.id.tv_touch_guide;
                                                                                                                                                                                                                                                                    TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                    if (textView17 != null) {
                                                                                                                                                                                                                                                                        return new FragmentMineBinding((ConstraintLayout) view, button, textView, textView2, constraintLayout, constraintLayout2, group, viewFindChildViewById, viewFindChildViewById2, imageView, imageView2, batteryImage, imageView3, imageView4, imageView5, imageView6, constraintLayout3, constraintLayout4, imageView7, imageView8, constraintLayout5, textView3, qSettingItem, qSettingItem2, qSettingItem3, qSettingItem4, qSettingItem5, qSettingItem6, qSettingItem7, qSettingItem8, qSettingItem9, qSettingItemWithClickSystem, qSettingItemWithClickSystem2, qSettingItem10, qSettingItem11, qSettingItem12, qSettingItem13, qSettingItem14, qSettingItem15, qSettingItem16, qSettingItem17, qSettingItem18, qSettingItem19, qSettingItem20, qSettingItem21, qSettingItem22, qSettingItem23, qSettingItem24, qSettingItemTitleSubTitleSystem, qSettingItemTitleSubTitleSystem2, constraintLayout6, constraintLayout7, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, frameLayout, textView17);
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
    public static FragmentMineBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentMineBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_mine, viewGroup, false);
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
