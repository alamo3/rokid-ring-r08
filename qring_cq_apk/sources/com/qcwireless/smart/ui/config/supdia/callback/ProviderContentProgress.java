package com.qcwireless.smart.ui.config.supdia.callback;

import android.graphics.drawable.Drawable;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContent;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProviderContentProgress extends ProviderContent {
    public abstract int getHeight();

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public final String getItems() {
        return null;
    }

    public abstract int[] getMargins();

    @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
    public final ProviderContent.Mode getMode() {
        return ProviderContent.Mode.PROGRESSBAR;
    }

    public abstract Drawable getProgressDrawable();
}
