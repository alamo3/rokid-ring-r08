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

/* JADX INFO: loaded from: classes4.dex */
public final class ActivitySystemSettingBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSettingItem b;
    public final QSettingItem c;
    public final QSettingItem d;
    public final LayoutTitleBarBinding e;

    private ActivitySystemSettingBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItem qSettingItem3, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = qSettingItem;
        this.c = qSettingItem2;
        this.d = qSettingItem3;
        this.e = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivitySystemSettingBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.qc_more_factory;
        QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
        if (qSettingItem != null) {
            i = R.id.qc_more_restart;
            QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
            if (qSettingItem2 != null) {
                i = R.id.qc_more_restart_2;
                QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                if (qSettingItem3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                    return new ActivitySystemSettingBinding((ConstraintLayout) view, qSettingItem, qSettingItem2, qSettingItem3, LayoutTitleBarBinding.bind(viewFindChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySystemSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivitySystemSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_system_setting, viewGroup, false);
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
