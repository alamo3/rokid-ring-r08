package com.qcwireless.smart.ui.config.supdia.callback;

import com.qcwireless.smart.ui.config.supdia.callback.ProviderContent;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProviderContentSingle extends ProviderContent {
    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public String getItems() {
        return null;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public ProviderContent.Mode getMode() {
        return ProviderContent.Mode.SINGLE;
    }

    public abstract int[] getPadding();
}
