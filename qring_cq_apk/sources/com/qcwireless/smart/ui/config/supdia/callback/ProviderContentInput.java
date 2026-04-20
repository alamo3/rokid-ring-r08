package com.qcwireless.smart.ui.config.supdia.callback;

import com.qcwireless.smart.ui.config.supdia.callback.ProviderContent;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProviderContentInput extends ProviderContent {
    public abstract int getHintTextColor();

    public abstract int getInputHeight();

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public String getItems() {
        return null;
    }

    public abstract int[] getMargins();

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public ProviderContent.Mode getMode() {
        return ProviderContent.Mode.INPUT;
    }
}
