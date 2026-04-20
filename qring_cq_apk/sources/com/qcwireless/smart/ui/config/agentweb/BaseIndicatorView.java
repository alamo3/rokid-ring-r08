package com.qcwireless.smart.ui.config.agentweb;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseIndicatorView extends FrameLayout implements BaseIndicatorSpec, LayoutParamsOffer {
    public BaseIndicatorView(Context context) {
        super(context);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.BaseIndicatorSpec
    public void hide() {
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.LayoutParamsOffer
    public abstract /* synthetic */ FrameLayout.LayoutParams offerLayoutParams();

    @Override // com.qcwireless.smart.ui.config.agentweb.BaseIndicatorSpec
    public void reset() {
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.BaseIndicatorSpec
    public void setProgress(int i) {
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.BaseIndicatorSpec
    public void show() {
    }

    public BaseIndicatorView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseIndicatorView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
