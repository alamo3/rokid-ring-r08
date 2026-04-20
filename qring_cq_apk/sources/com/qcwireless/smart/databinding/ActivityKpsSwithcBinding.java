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
import com.qcwireless.smart.ui.newy.kpswitch.widget.KPSwitchFSPanelFrameLayout;
import com.qcwireless.smart.ui.newy.kpswitch.widget.KPSwitchPanelFrameLayout;
import com.qcwireless.smart.ui.newy.kpswitch.widget.KPSwitchPanelLinearLayout;
import com.qcwireless.smart.ui.newy.kpswitch.widget.KPSwitchPanelRelativeLayout;
import com.qcwireless.smart.ui.newy.kpswitch.widget.KPSwitchRootFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityKpsSwithcBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final KPSwitchFSPanelFrameLayout b;
    public final KPSwitchPanelLinearLayout c;
    public final KPSwitchPanelRelativeLayout d;
    public final KPSwitchPanelFrameLayout e;
    public final KPSwitchRootFrameLayout f;

    private ActivityKpsSwithcBinding(@NonNull ConstraintLayout constraintLayout, @NonNull KPSwitchFSPanelFrameLayout kPSwitchFSPanelFrameLayout, @NonNull KPSwitchPanelLinearLayout kPSwitchPanelLinearLayout, @NonNull KPSwitchPanelRelativeLayout kPSwitchPanelRelativeLayout, @NonNull KPSwitchPanelFrameLayout kPSwitchPanelFrameLayout, @NonNull KPSwitchRootFrameLayout kPSwitchRootFrameLayout) {
        this.a = constraintLayout;
        this.b = kPSwitchFSPanelFrameLayout;
        this.c = kPSwitchPanelLinearLayout;
        this.d = kPSwitchPanelRelativeLayout;
        this.e = kPSwitchPanelFrameLayout;
        this.f = kPSwitchRootFrameLayout;
    }

    @NonNull
    public static ActivityKpsSwithcBinding bind(@NonNull View view) {
        int i = R.id.kps_1;
        KPSwitchFSPanelFrameLayout kPSwitchFSPanelFrameLayout = (KPSwitchFSPanelFrameLayout) ViewBindings.findChildViewById(view, i);
        if (kPSwitchFSPanelFrameLayout != null) {
            i = R.id.kps_2;
            KPSwitchPanelLinearLayout kPSwitchPanelLinearLayout = (KPSwitchPanelLinearLayout) ViewBindings.findChildViewById(view, i);
            if (kPSwitchPanelLinearLayout != null) {
                i = R.id.kps_3;
                KPSwitchPanelRelativeLayout kPSwitchPanelRelativeLayout = (KPSwitchPanelRelativeLayout) ViewBindings.findChildViewById(view, i);
                if (kPSwitchPanelRelativeLayout != null) {
                    i = R.id.kps_4;
                    KPSwitchPanelFrameLayout kPSwitchPanelFrameLayout = (KPSwitchPanelFrameLayout) ViewBindings.findChildViewById(view, i);
                    if (kPSwitchPanelFrameLayout != null) {
                        i = R.id.kps_5;
                        KPSwitchRootFrameLayout kPSwitchRootFrameLayout = (KPSwitchRootFrameLayout) ViewBindings.findChildViewById(view, i);
                        if (kPSwitchRootFrameLayout != null) {
                            return new ActivityKpsSwithcBinding((ConstraintLayout) view, kPSwitchFSPanelFrameLayout, kPSwitchPanelLinearLayout, kPSwitchPanelRelativeLayout, kPSwitchPanelFrameLayout, kPSwitchRootFrameLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityKpsSwithcBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityKpsSwithcBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_kps_swithc, viewGroup, false);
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
