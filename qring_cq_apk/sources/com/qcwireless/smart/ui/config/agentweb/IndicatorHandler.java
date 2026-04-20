package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class IndicatorHandler implements IndicatorController {
    public BaseIndicatorSpec a;

    public static IndicatorHandler getInstance() {
        return new IndicatorHandler();
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IndicatorController
    public void finish() {
        BaseIndicatorSpec baseIndicatorSpec = this.a;
        if (baseIndicatorSpec != null) {
            baseIndicatorSpec.hide();
        }
    }

    public IndicatorHandler inJectIndicator(BaseIndicatorSpec baseIndicatorSpec) {
        this.a = baseIndicatorSpec;
        return this;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IndicatorController
    public BaseIndicatorSpec offerIndicator() {
        return this.a;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IndicatorController
    public void progress(WebView webView, int i) {
        if (i == 0) {
            reset();
            return;
        }
        if (i > 0 && i <= 10) {
            showIndicator();
        } else if (i > 10 && i < 95) {
            setProgress(i);
        } else {
            setProgress(i);
            finish();
        }
    }

    public void reset() {
        BaseIndicatorSpec baseIndicatorSpec = this.a;
        if (baseIndicatorSpec != null) {
            baseIndicatorSpec.reset();
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IndicatorController
    public void setProgress(int i) {
        BaseIndicatorSpec baseIndicatorSpec = this.a;
        if (baseIndicatorSpec != null) {
            baseIndicatorSpec.setProgress(i);
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IndicatorController
    public void showIndicator() {
        BaseIndicatorSpec baseIndicatorSpec = this.a;
        if (baseIndicatorSpec != null) {
            baseIndicatorSpec.show();
        }
    }
}
