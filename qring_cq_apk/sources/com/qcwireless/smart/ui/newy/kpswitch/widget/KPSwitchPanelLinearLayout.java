package com.qcwireless.smart.ui.newy.kpswitch.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout;

/* JADX INFO: loaded from: classes4.dex */
public class KPSwitchPanelLinearLayout extends LinearLayout implements IPanelConflictLayout {
    public KPSwitchPanelLinearLayout(Context context) {
        super(context);
        init(null);
    }

    private void init(AttributeSet attributeSet) {
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void handleHide() {
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void handleShow() {
        super.setVisibility(0);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public boolean isKeyboardShowing() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public boolean isVisible() {
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(0, 1);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void setIgnoreRecommendHeight(boolean z) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public KPSwitchPanelLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    @TargetApi(11)
    public KPSwitchPanelLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }
}
