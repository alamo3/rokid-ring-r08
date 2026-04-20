package com.qcwireless.smart.ui.config.supdia.callback;

import com.qcwireless.smart.ui.config.supdia.SuperDialog;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProviderFooterPositive extends ProviderFooter {
    public abstract SuperDialog.OnClickPositiveListener getOnPositiveListener();

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
    public int getTextColor() {
        return -50384;
    }
}
