package com.qcwireless.smart.ui.config.supdia.callback;

import com.qcwireless.smart.ui.config.supdia.SuperDialog;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContent;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProviderContentMultiple extends ProviderContent {
    public abstract void dismiss();

    public abstract SuperDialog.OnItemClickListener getItemClickListener();

    public abstract int getItemHeight();

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public Object getItems() {
        return null;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public ProviderContent.Mode getMode() {
        return ProviderContent.Mode.MULTIPLE;
    }
}
