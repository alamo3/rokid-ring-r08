package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader;
import com.qcwireless.smart.ui.config.supdia.res.drawable.BgHeader;
import com.qcwireless.smart.ui.config.supdia.view.Controller;

/* JADX INFO: loaded from: classes4.dex */
class HeaderView extends SuperTextView {
    public HeaderView(Context context, Controller.Params params) {
        super(context);
        initData(params);
    }

    private void initData(Controller.Params params) {
        ProviderHeader providerHeader = params.mProviderHeader;
        setText(providerHeader.getTitle());
        setTextSize(providerHeader.getTextSize());
        setHeight(providerHeader.getHeight());
        setTextColor(providerHeader.getTextColor());
        setBackgroundDrawable(new BgHeader(params));
    }
}
