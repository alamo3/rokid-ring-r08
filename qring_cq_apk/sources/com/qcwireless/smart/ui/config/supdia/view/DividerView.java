package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes4.dex */
class DividerView extends View {
    public DividerView(Context context) {
        this(context, null);
    }

    private void init() {
        setLayoutParams(new LinearLayout.LayoutParams(1, -1));
        setBackgroundColor(-2631717);
    }

    public void setVertical() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
    }

    public DividerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DividerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
