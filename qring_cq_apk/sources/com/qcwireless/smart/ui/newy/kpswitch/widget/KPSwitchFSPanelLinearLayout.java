package com.qcwireless.smart.ui.newy.kpswitch.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Window;
import android.widget.LinearLayout;
import com.qcwireless.smart.ui.newy.kpswitch.IFSPanelConflictLayout;
import com.qcwireless.smart.ui.newy.kpswitch.IPanelHeightTarget;
import com.qcwireless.smart.ui.newy.kpswitch.handler.KPSwitchFSPanelLayoutHandler;
import com.qcwireless.smart.ui.newy.kpswitch.util.ViewUtil;

/* JADX INFO: loaded from: classes4.dex */
public class KPSwitchFSPanelLinearLayout extends LinearLayout implements IPanelHeightTarget, IFSPanelConflictLayout {
    public KPSwitchFSPanelLayoutHandler a;

    public KPSwitchFSPanelLinearLayout(Context context) {
        super(context);
        init();
    }

    private void init() {
        this.a = new KPSwitchFSPanelLayoutHandler(this);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelHeightTarget
    public void onKeyboardShowing(boolean z) {
        this.a.onKeyboardShowing(z);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IFSPanelConflictLayout
    public void recordKeyboardStatus(Window window) {
        this.a.recordKeyboardStatus(window);
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IPanelHeightTarget
    public void refreshHeight(int i) {
        ViewUtil.refreshHeight(this, i);
    }

    public KPSwitchFSPanelLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    @TargetApi(11)
    public KPSwitchFSPanelLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @TargetApi(21)
    public KPSwitchFSPanelLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }
}
