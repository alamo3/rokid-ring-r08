package com.qcwireless.smart.ui.newy.kpswitch.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.qcwireless.smart.ui.newy.kpswitch.handler.KPSwitchRootLayoutHandler;

/* JADX INFO: loaded from: classes4.dex */
public class KPSwitchRootRelativeLayout extends RelativeLayout {
    public KPSwitchRootLayoutHandler a;

    public KPSwitchRootRelativeLayout(Context context) {
        super(context);
        init();
    }

    private void init() {
        this.a = new KPSwitchRootLayoutHandler(this);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        this.a.handleBeforeMeasure(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    public KPSwitchRootRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public KPSwitchRootRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @TargetApi(21)
    public KPSwitchRootRelativeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }
}
