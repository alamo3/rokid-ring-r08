package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClick;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDeviceBinding implements ViewBinding {
    public final QSettingItem A;
    public final QSettingItem B;
    public final QSettingItemWithClick C;
    public final QSettingItem D;
    public final QSettingItem E;
    public final QSettingItem F;
    public final QSettingItem G;
    public final QSettingItem H;
    public final QSettingItem I;
    public final QSettingItem J;
    public final QSettingItem K;
    public final SmartRefreshLayout L;
    public final ConstraintLayout M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final TextView T;
    public final TextView U;
    public final TextView V;
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final Button h;
    public final TextView i;
    public final TextView j;
    public final ConstraintLayout k;
    public final Group l;
    public final Group m;
    public final View n;
    public final View o;
    public final View p;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final LinearLayout t;
    public final QSettingItem u;
    public final QSettingItem v;
    public final QSettingItemWithClickSystem w;
    public final QSettingItem x;
    public final QSettingItem y;
    public final QSettingItem z;

    private FragmentDeviceBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull Button button, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull ConstraintLayout constraintLayout2, @NonNull Group group, @NonNull Group group2, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull QSettingItem qSettingItem3, @NonNull QSettingItem qSettingItem4, @NonNull QSettingItem qSettingItem5, @NonNull QSettingItem qSettingItem6, @NonNull QSettingItem qSettingItem7, @NonNull QSettingItemWithClick qSettingItemWithClick, @NonNull QSettingItem qSettingItem8, @NonNull QSettingItem qSettingItem9, @NonNull QSettingItem qSettingItem10, @NonNull QSettingItem qSettingItem11, @NonNull QSettingItem qSettingItem12, @NonNull QSettingItem qSettingItem13, @NonNull QSettingItem qSettingItem14, @NonNull QSettingItem qSettingItem15, @NonNull SmartRefreshLayout smartRefreshLayout, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TextView textView17) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = textView4;
        this.f = textView5;
        this.g = textView6;
        this.h = button;
        this.i = textView7;
        this.j = textView8;
        this.k = constraintLayout2;
        this.l = group;
        this.m = group2;
        this.n = view;
        this.o = view2;
        this.p = view3;
        this.q = imageView;
        this.r = imageView2;
        this.s = imageView3;
        this.t = linearLayout;
        this.u = qSettingItem;
        this.v = qSettingItem2;
        this.w = qSettingItemWithClickSystem;
        this.x = qSettingItem3;
        this.y = qSettingItem4;
        this.z = qSettingItem5;
        this.A = qSettingItem6;
        this.B = qSettingItem7;
        this.C = qSettingItemWithClick;
        this.D = qSettingItem8;
        this.E = qSettingItem9;
        this.F = qSettingItem10;
        this.G = qSettingItem11;
        this.H = qSettingItem12;
        this.I = qSettingItem13;
        this.J = qSettingItem14;
        this.K = qSettingItem15;
        this.L = smartRefreshLayout;
        this.M = constraintLayout3;
        this.N = textView9;
        this.O = textView10;
        this.P = textView11;
        this.Q = textView12;
        this.R = textView13;
        this.S = textView14;
        this.T = textView15;
        this.U = textView16;
        this.V = textView17;
    }

    @NonNull
    public static FragmentDeviceBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.app_status_1;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.app_status_2;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.app_status_3;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.app_status_4;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView4 != null) {
                        i = R.id.app_status_5;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView5 != null) {
                            i = R.id.app_status_6;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView6 != null) {
                                i = R.id.btn_add_device;
                                Button button = (Button) ViewBindings.findChildViewById(view, i);
                                if (button != null) {
                                    i = R.id.btn_device_add;
                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView7 != null) {
                                        i = R.id.btn_firmware_update;
                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView8 != null) {
                                            i = R.id.ctl_no_device;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (constraintLayout != null) {
                                                i = R.id.device_bind;
                                                Group group = (Group) ViewBindings.findChildViewById(view, i);
                                                if (group != null) {
                                                    i = R.id.device_not_bind;
                                                    Group group2 = (Group) ViewBindings.findChildViewById(view, i);
                                                    if (group2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.disconnect_view))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.dot_1))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.dot_2))) != null) {
                                                        i = R.id.image_debug_bg;
                                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView != null) {
                                                            i = R.id.image_warming;
                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView2 != null) {
                                                                i = R.id.image_watch;
                                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                if (imageView3 != null) {
                                                                    i = R.id.ll_setting_layout;
                                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout != null) {
                                                                        i = R.id.qc_setting_ai_push;
                                                                        QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                        if (qSettingItem != null) {
                                                                            i = R.id.qc_setting_album;
                                                                            QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                            if (qSettingItem2 != null) {
                                                                                i = R.id.qc_setting_call;
                                                                                QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                                                                if (qSettingItemWithClickSystem != null) {
                                                                                    i = R.id.qc_setting_camera;
                                                                                    QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                    if (qSettingItem3 != null) {
                                                                                        i = R.id.qc_setting_contact;
                                                                                        QSettingItem qSettingItem4 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                        if (qSettingItem4 != null) {
                                                                                            i = R.id.qc_setting_disturb;
                                                                                            QSettingItem qSettingItem5 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                            if (qSettingItem5 != null) {
                                                                                                i = R.id.qc_setting_ebook;
                                                                                                QSettingItem qSettingItem6 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                if (qSettingItem6 != null) {
                                                                                                    i = R.id.qc_setting_find_watch;
                                                                                                    QSettingItem qSettingItem7 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                    if (qSettingItem7 != null) {
                                                                                                        i = R.id.qc_setting_gesture;
                                                                                                        QSettingItemWithClick qSettingItemWithClick = (QSettingItemWithClick) ViewBindings.findChildViewById(view, i);
                                                                                                        if (qSettingItemWithClick != null) {
                                                                                                            i = R.id.qc_setting_map;
                                                                                                            QSettingItem qSettingItem8 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                            if (qSettingItem8 != null) {
                                                                                                                i = R.id.qc_setting_message;
                                                                                                                QSettingItem qSettingItem9 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                if (qSettingItem9 != null) {
                                                                                                                    i = R.id.qc_setting_more;
                                                                                                                    QSettingItem qSettingItem10 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (qSettingItem10 != null) {
                                                                                                                        i = R.id.qc_setting_music;
                                                                                                                        QSettingItem qSettingItem11 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (qSettingItem11 != null) {
                                                                                                                            i = R.id.qc_setting_record;
                                                                                                                            QSettingItem qSettingItem12 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (qSettingItem12 != null) {
                                                                                                                                i = R.id.qc_setting_time;
                                                                                                                                QSettingItem qSettingItem13 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (qSettingItem13 != null) {
                                                                                                                                    i = R.id.qc_setting_unit;
                                                                                                                                    QSettingItem qSettingItem14 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (qSettingItem14 != null) {
                                                                                                                                        i = R.id.qc_setting_weather;
                                                                                                                                        QSettingItem qSettingItem15 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (qSettingItem15 != null) {
                                                                                                                                            i = R.id.sync_device_refresh;
                                                                                                                                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (smartRefreshLayout != null) {
                                                                                                                                                i = R.id.top_device_layout;
                                                                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (constraintLayout2 != null) {
                                                                                                                                                    i = R.id.tv_dev;
                                                                                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (textView9 != null) {
                                                                                                                                                        i = R.id.tv_device_address;
                                                                                                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (textView10 != null) {
                                                                                                                                                            i = R.id.tv_device_battery;
                                                                                                                                                            TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (textView11 != null) {
                                                                                                                                                                i = R.id.tv_device_name;
                                                                                                                                                                TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (textView12 != null) {
                                                                                                                                                                    i = R.id.tv_device_unbind;
                                                                                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                                        i = R.id.tv_firmware_version;
                                                                                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (textView14 != null) {
                                                                                                                                                                            i = R.id.tv_no_device_title;
                                                                                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (textView15 != null) {
                                                                                                                                                                                i = R.id.tv_text_1;
                                                                                                                                                                                TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (textView16 != null) {
                                                                                                                                                                                    i = R.id.tv_text_2;
                                                                                                                                                                                    TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (textView17 != null) {
                                                                                                                                                                                        return new FragmentDeviceBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5, textView6, button, textView7, textView8, constraintLayout, group, group2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, imageView, imageView2, imageView3, linearLayout, qSettingItem, qSettingItem2, qSettingItemWithClickSystem, qSettingItem3, qSettingItem4, qSettingItem5, qSettingItem6, qSettingItem7, qSettingItemWithClick, qSettingItem8, qSettingItem9, qSettingItem10, qSettingItem11, qSettingItem12, qSettingItem13, qSettingItem14, qSettingItem15, smartRefreshLayout, constraintLayout2, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static FragmentDeviceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDeviceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_device, viewGroup, false);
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
