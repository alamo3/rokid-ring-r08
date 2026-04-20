package com.qcwireless.smart.ui.config.supdia.callback;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProviderContent {

    public enum Mode {
        SINGLE,
        MULTIPLE,
        INPUT,
        PROGRESSBAR
    }

    public Object getItems() {
        return null;
    }

    public abstract Mode getMode();

    public int getTextColor() {
        return -7368817;
    }

    public int getTextSize() {
        return 50;
    }
}
