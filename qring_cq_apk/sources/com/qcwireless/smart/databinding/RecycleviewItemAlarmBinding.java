package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import com.qcwireless.smart.ui.base.view.recycleview.SwipeItemLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleviewItemAlarmBinding implements ViewBinding {
    public final SwipeItemLayout a;
    public final QSettingItemWithClickSystem b;
    public final Button c;
    public final RelativeLayout d;

    private RecycleviewItemAlarmBinding(@NonNull SwipeItemLayout swipeItemLayout, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull Button button, @NonNull RelativeLayout relativeLayout) {
        this.a = swipeItemLayout;
        this.b = qSettingItemWithClickSystem;
        this.c = button;
        this.d = relativeLayout;
    }

    @NonNull
    public static RecycleviewItemAlarmBinding bind(@NonNull View view) {
        int i = R.id.alarm_detail;
        QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
        if (qSettingItemWithClickSystem != null) {
            i = R.id.btn_delete;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.main;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout != null) {
                    return new RecycleviewItemAlarmBinding((SwipeItemLayout) view, qSettingItemWithClickSystem, button, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewItemAlarmBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewItemAlarmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_item_alarm, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SwipeItemLayout getRoot() {
        return this.a;
    }
}
