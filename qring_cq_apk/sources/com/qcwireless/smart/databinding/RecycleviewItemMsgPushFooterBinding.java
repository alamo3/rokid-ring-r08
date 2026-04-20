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
public final class RecycleviewItemMsgPushFooterBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSettingItemWithClickSystem b;

    private RecycleviewItemMsgPushFooterBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem) {
        this.a = constraintLayout;
        this.b = qSettingItemWithClickSystem;
    }

    @NonNull
    public static RecycleviewItemMsgPushFooterBinding bind(@NonNull View view) {
        int i = R.id.qc_other_switch;
        QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
        if (qSettingItemWithClickSystem != null) {
            return new RecycleviewItemMsgPushFooterBinding((ConstraintLayout) view, qSettingItemWithClickSystem);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewItemMsgPushFooterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewItemMsgPushFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_item_msg_push_footer, viewGroup, false);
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
