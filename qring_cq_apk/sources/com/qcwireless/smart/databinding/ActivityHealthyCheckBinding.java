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
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityHealthyCheckBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSettingItemWithClickSystem b;
    public final QSettingItem c;
    public final QSettingItemWithClickSystem d;
    public final QSettingItemWithClickSystem e;
    public final QSettingItemWithClickSystem f;
    public final QSettingItemWithClickSystem g;
    public final QSettingItemWithClickSystem h;
    public final QSettingItemWithClickSystem i;
    public final QSettingItemWithClickSystem j;
    public final QSettingItemWithClickSystem k;
    public final QSettingItemWithClickSystem l;
    public final QSettingItemWithClickSystem m;
    public final LayoutTitleBarBinding n;

    private ActivityHealthyCheckBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull QSettingItem qSettingItem, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem2, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem3, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem4, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem5, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem6, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem7, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem8, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem9, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem10, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem11, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = qSettingItemWithClickSystem;
        this.c = qSettingItem;
        this.d = qSettingItemWithClickSystem2;
        this.e = qSettingItemWithClickSystem3;
        this.f = qSettingItemWithClickSystem4;
        this.g = qSettingItemWithClickSystem5;
        this.h = qSettingItemWithClickSystem6;
        this.i = qSettingItemWithClickSystem7;
        this.j = qSettingItemWithClickSystem8;
        this.k = qSettingItemWithClickSystem9;
        this.l = qSettingItemWithClickSystem10;
        this.m = qSettingItemWithClickSystem11;
        this.n = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivityHealthyCheckBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.qc_more_heart_warming;
        QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
        if (qSettingItemWithClickSystem != null) {
            i = R.id.qc_more_heart_warming_up;
            QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
            if (qSettingItem != null) {
                i = R.id.qc_setting_blood_oxygen;
                QSettingItemWithClickSystem qSettingItemWithClickSystem2 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                if (qSettingItemWithClickSystem2 != null) {
                    i = R.id.qc_setting_blood_pressure;
                    QSettingItemWithClickSystem qSettingItemWithClickSystem3 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                    if (qSettingItemWithClickSystem3 != null) {
                        i = R.id.qc_setting_heart;
                        QSettingItemWithClickSystem qSettingItemWithClickSystem4 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                        if (qSettingItemWithClickSystem4 != null) {
                            i = R.id.qc_setting_heart_not;
                            QSettingItemWithClickSystem qSettingItemWithClickSystem5 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                            if (qSettingItemWithClickSystem5 != null) {
                                i = R.id.qc_setting_hrv;
                                QSettingItemWithClickSystem qSettingItemWithClickSystem6 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                if (qSettingItemWithClickSystem6 != null) {
                                    i = R.id.qc_setting_pressure;
                                    QSettingItemWithClickSystem qSettingItemWithClickSystem7 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                    if (qSettingItemWithClickSystem7 != null) {
                                        i = R.id.qc_setting_real_time_heart;
                                        QSettingItemWithClickSystem qSettingItemWithClickSystem8 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                        if (qSettingItemWithClickSystem8 != null) {
                                            i = R.id.qc_setting_temp;
                                            QSettingItemWithClickSystem qSettingItemWithClickSystem9 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                            if (qSettingItemWithClickSystem9 != null) {
                                                i = R.id.qc_setting_too_high_heart;
                                                QSettingItemWithClickSystem qSettingItemWithClickSystem10 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                                if (qSettingItemWithClickSystem10 != null) {
                                                    i = R.id.qc_setting_too_low_heart;
                                                    QSettingItemWithClickSystem qSettingItemWithClickSystem11 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                                                    if (qSettingItemWithClickSystem11 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                                                        return new ActivityHealthyCheckBinding((ConstraintLayout) view, qSettingItemWithClickSystem, qSettingItem, qSettingItemWithClickSystem2, qSettingItemWithClickSystem3, qSettingItemWithClickSystem4, qSettingItemWithClickSystem5, qSettingItemWithClickSystem6, qSettingItemWithClickSystem7, qSettingItemWithClickSystem8, qSettingItemWithClickSystem9, qSettingItemWithClickSystem10, qSettingItemWithClickSystem11, LayoutTitleBarBinding.bind(viewFindChildViewById));
                                                    }
                                                }
                                            }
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
    public static ActivityHealthyCheckBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityHealthyCheckBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_healthy_check, viewGroup, false);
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
