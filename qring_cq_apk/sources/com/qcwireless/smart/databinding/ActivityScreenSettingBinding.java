package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityScreenSettingBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final QSettingItemWithClickSystem c;
    public final QSettingItemWithClickSystem d;
    public final QSettingItemWithClickSystem e;
    public final QSettingItemWithClickSystem f;
    public final LayoutTitleBarBinding g;

    private ActivityScreenSettingBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem2, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem3, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem4, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = qSettingItemWithClickSystem;
        this.d = qSettingItemWithClickSystem2;
        this.e = qSettingItemWithClickSystem3;
        this.f = qSettingItemWithClickSystem4;
        this.g = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivityScreenSettingBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.qc_screen_setting;
        QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
        if (qSettingItemWithClickSystem != null) {
            i = R.id.qc_setting_light;
            QSettingItemWithClickSystem qSettingItemWithClickSystem2 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
            if (qSettingItemWithClickSystem2 != null) {
                i = R.id.qc_setting_screen_time;
                QSettingItemWithClickSystem qSettingItemWithClickSystem3 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                if (qSettingItemWithClickSystem3 != null) {
                    i = R.id.qc_setting_wear;
                    QSettingItemWithClickSystem qSettingItemWithClickSystem4 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                    if (qSettingItemWithClickSystem4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                        return new ActivityScreenSettingBinding(constraintLayout, constraintLayout, qSettingItemWithClickSystem, qSettingItemWithClickSystem2, qSettingItemWithClickSystem3, qSettingItemWithClickSystem4, LayoutTitleBarBinding.bind(viewFindChildViewById));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityScreenSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityScreenSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_screen_setting, viewGroup, false);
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
