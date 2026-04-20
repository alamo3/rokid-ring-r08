package com.qcwireless.smart.ui.config.supdia.callback;

import com.qcwireless.smart.ui.config.supdia.SuperDialog;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProviderFooterPositiveInput extends ProviderFooterPositive {
    public abstract SuperDialog.OnClickPositiveInputListener getOnPositiveInputListener();

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositive
    public final SuperDialog.OnClickPositiveListener getOnPositiveListener() {
        return null;
    }
}
