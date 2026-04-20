package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityMoreSettingBinding implements ViewBinding {
    public final LinearLayout a;
    public final View b;
    public final QSettingItem c;
    public final QSettingItem d;
    public final QSettingItem e;
    public final QSettingItem f;
    public final QSettingItem g;
    public final QSettingItem h;
    public final LayoutTitleBarBinding i;

    private ActivityMoreSettingBinding(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull QSettingItem qSettingItem3, @NonNull QSettingItem qSettingItem4, @NonNull QSettingItem qSettingItem5, @NonNull QSettingItem qSettingItem6, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = linearLayout;
        this.b = view;
        this.c = qSettingItem;
        this.d = qSettingItem2;
        this.e = qSettingItem3;
        this.f = qSettingItem4;
        this.g = qSettingItem5;
        this.h = qSettingItem6;
        this.i = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivityMoreSettingBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.line_1;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.qc_more_ecard;
            QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
            if (qSettingItem != null) {
                i = R.id.qc_more_factory;
                QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                if (qSettingItem2 != null) {
                    i = R.id.qc_more_restart;
                    QSettingItem qSettingItem3 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                    if (qSettingItem3 != null) {
                        i = R.id.qc_more_screen;
                        QSettingItem qSettingItem4 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                        if (qSettingItem4 != null) {
                            i = R.id.qc_setting_unit;
                            QSettingItem qSettingItem5 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                            if (qSettingItem5 != null) {
                                i = R.id.qc_setting_weather;
                                QSettingItem qSettingItem6 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                                if (qSettingItem6 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                                    return new ActivityMoreSettingBinding((LinearLayout) view, viewFindChildViewById2, qSettingItem, qSettingItem2, qSettingItem3, qSettingItem4, qSettingItem5, qSettingItem6, LayoutTitleBarBinding.bind(viewFindChildViewById));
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
    public static ActivityMoreSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityMoreSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_more_setting, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.a;
    }
}
