package com.qcwireless.smart.ui.newy.kpswitch.handler;

import android.util.AttributeSet;
import android.view.View;
import com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout;
import com.qcwireless.smart.ui.newy.kpswitch.util.ViewUtil;

/* JADX INFO: loaded from: classes4.dex */
public class KPSwitchPanelLayoutHandler implements IPanelConflictLayout {
    public final View a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;

    public KPSwitchPanelLayoutHandler(View view, AttributeSet attributeSet) {
        this.a = view;
    }

    public boolean filterSetVisibility(int i) {
        if (i == 0) {
            this.b = false;
        }
        if (i == this.a.getVisibility()) {
            return true;
        }
        return isKeyboardShowing() && i == 0;
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void handleHide() {
        this.b = true;
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void handleShow() {
        throw new IllegalAccessError("You can't invoke handle show in handler, please instead of handling in the panel layout, maybe just need invoke super.setVisibility(View.VISIBLE)");
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public boolean isKeyboardShowing() {
        return this.d;
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public boolean isVisible() {
        return !this.b;
    }

    public int[] processOnMeasure(int i, int i2) {
        if (this.b) {
            this.a.setVisibility(8);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
            i2 = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
            i = iMakeMeasureSpec;
        }
        return new int[]{i, i2};
    }

    public void resetToRecommendPanelHeight(int i) {
        if (this.c) {
            return;
        }
        ViewUtil.refreshHeight(this.a, i);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout
    public void setIgnoreRecommendHeight(boolean z) {
        this.c = z;
    }

    public void setIsKeyboardShowing(boolean z) {
        this.d = z;
    }
}
