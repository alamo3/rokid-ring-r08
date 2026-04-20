package com.qcwireless.smart.ui.newy.kpswitch.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout;
import com.qcwireless.smart.ui.newy.kpswitch.IPanelHeightTarget;
import com.qcwireless.smart.ui.newy.kpswitch.handler.KPSwitchPanelLayoutHandler;

/* JADX INFO: loaded from: classes4.dex */
public class KPSwitchPanelRelativeLayout extends RelativeLayout implements IPanelHeightTarget, IPanelConflictLayout {
    public KPSwitchPanelLayoutHandler a;

    public KPSwitchPanelRelativeLayout(Context context) {
        super(context);
        init(null);
    }

    private void init(AttributeSet attributeSet) {
        this.a = new KPSwitchPanelLayoutHandler(this, attributeSet);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void handleHide() {
        this.a.handleHide();
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void handleShow() {
        super.setVisibility(0);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public boolean isKeyboardShowing() {
        return this.a.isKeyboardShowing();
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public boolean isVisible() {
        return this.a.isVisible();
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelHeightTarget
    public void onKeyboardShowing(boolean z) {
        this.a.setIsKeyboardShowing(z);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int[] iArrProcessOnMeasure = this.a.processOnMeasure(i, i2);
        super.onMeasure(iArrProcessOnMeasure[0], iArrProcessOnMeasure[1]);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelHeightTarget
    public void refreshHeight(int i) {
        this.a.resetToRecommendPanelHeight(i);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void setIgnoreRecommendHeight(boolean z) {
        this.a.setIgnoreRecommendHeight(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.a.filterSetVisibility(i)) {
            return;
        }
        super.setVisibility(i);
    }

    public KPSwitchPanelRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public KPSwitchPanelRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    @TargetApi(21)
    public KPSwitchPanelRelativeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(attributeSet);
    }
}
