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
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityUserProfileBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final TextView b;
    public final Button c;
    public final Button d;
    public final ConstraintLayout e;
    public final ImageView f;
    public final ImageFilterView g;
    public final ImageView h;
    public final LinearLayout i;
    public final TextView j;
    public final LayoutTitleBarBinding k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final ConstraintLayout o;
    public final QSettingItem p;
    public final QSettingItem q;
    public final QSettingItem r;
    public final QSettingItem s;
    public final QSettingItem t;
    public final QSettingItem u;

    private ActivityUserProfileBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull Button button2, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull ImageFilterView imageFilterView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ConstraintLayout constraintLayout3, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItem qSettingItem3, @NonNull QSettingItem qSettingItem4, @NonNull QSettingItem qSettingItem5, @NonNull QSettingItem qSettingItem6) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = button;
        this.d = button2;
        this.e = constraintLayout2;
        this.f = imageView;
        this.g = imageFilterView;
        this.h = imageView2;
        this.i = linearLayout;
        this.j = textView2;
        this.k = layoutTitleBarBinding;
        this.l = textView3;
        this.m = textView4;
        this.n = textView5;
        this.o = constraintLayout3;
        this.p = qSettingItem;
        this.q = qSettingItem2;
        this.r = qSettingItem3;
        this.s = qSettingItem4;
        this.t = qSettingItem5;
        this.u = qSettingItem6;
    }

    @NonNull
    public static ActivityUserProfileBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.btn_exit;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btn_login;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.btn_register;
                Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                if (button2 != null) {
                    i = R.id.cls_avatar;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.iv_arrow;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.iv_avatar;
                            ImageFilterView imageFilterView = (ImageFilterView) ViewBindings.findChildViewById(view, i);
                            if (imageFilterView != null) {
                                i = R.id.iv_righticon;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    i = R.id.layout_profile;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.line_2;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                            LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById);
                                            i = R.id.tv_avatar;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.tv_lefttext;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.tv_user_account;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView5 != null) {
                                                        i = R.id.user_account_id;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                        if (constraintLayout2 != null) {
                                                            i = R.id.user_center_birthday;
                                                            QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                            if (qSettingItem != null) {
                                                                i = R.id.user_center_gender;
                                                                QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                if (qSettingItem2 != null) {
                                                                    i = R.id.user_center_height;
                                                                    QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                    if (qSettingItem3 != null) {
                                                                        i = R.id.user_center_name;
                                                                        QSettingItem qSettingItem4 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                        if (qSettingItem4 != null) {
                                                                            i = R.id.user_center_weight;
                                                                            QSettingItem qSettingItem5 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                            if (qSettingItem5 != null) {
                                                                                i = R.id.user_log_off;
                                                                                QSettingItem qSettingItem6 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                                                                if (qSettingItem6 != null) {
                                                                                    return new ActivityUserProfileBinding((ConstraintLayout) view, textView, button, button2, constraintLayout, imageView, imageFilterView, imageView2, linearLayout, textView2, layoutTitleBarBindingBind, textView3, textView4, textView5, constraintLayout2, qSettingItem, qSettingItem2, qSettingItem3, qSettingItem4, qSettingItem5, qSettingItem6);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static ActivityUserProfileBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityUserProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_user_profile, viewGroup, false);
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
