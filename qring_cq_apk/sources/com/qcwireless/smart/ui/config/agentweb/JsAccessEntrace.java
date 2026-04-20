package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.ValueCallback;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
public interface JsAccessEntrace extends QuickCallJs {
    void callJs(String str);

    void callJs(String str, ValueCallback<String> valueCallback);

    @Override // com.qcwireless.smart.ui.config.agentweb.QuickCallJs
    /* synthetic */ void quickCallJs(String str);

    @Override // com.qcwireless.smart.ui.config.agentweb.QuickCallJs
    @RequiresApi(19)
    /* synthetic */ void quickCallJs(String str, ValueCallback valueCallback, String... strArr);

    @Override // com.qcwireless.smart.ui.config.agentweb.QuickCallJs
    /* synthetic */ void quickCallJs(String str, String... strArr);
}
