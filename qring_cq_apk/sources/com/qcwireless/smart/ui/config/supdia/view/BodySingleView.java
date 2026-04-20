package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContent;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentSingle;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader;
import com.qcwireless.smart.ui.config.supdia.res.drawable.BgBtn;
import com.qcwireless.smart.ui.config.supdia.view.Controller;

/* JADX INFO: loaded from: classes4.dex */
class BodySingleView extends SuperTextView {
    public Controller.Params a;

    public BodySingleView(Context context, Controller.Params params) {
        super(context);
        this.a = params;
        initData();
    }

    private void initData() {
        Controller.Params params = this.a;
        ProviderHeader providerHeader = params.mProviderHeader;
        if (providerHeader != null && params.mFooterNegative == null && params.mFooterPositive == null) {
            int i = params.mRadius;
            setBackgroundDrawable(new BgBtn(0, 0, i, i, this.a.mBackgroundColor));
        } else if (providerHeader == null && (params.mFooterNegative != null || params.mFooterPositive != null)) {
            int i2 = params.mRadius;
            setBackgroundDrawable(new BgBtn(i2, i2, 0, 0, this.a.mBackgroundColor));
        } else if (params.mFooterNegative == null && params.mFooterPositive == null && providerHeader == null) {
            int i3 = params.mRadius;
            setBackgroundDrawable(new BgBtn(i3, i3, i3, i3, this.a.mBackgroundColor));
        } else {
            setBackgroundColor(params.mBackgroundColor);
        }
        ProviderContentSingle providerContentSingle = (ProviderContentSingle) this.a.mProviderContent;
        if (providerContentSingle == null) {
            return;
        }
        setText(providerContentSingle.getItems());
        setTextSize(providerContentSingle.getTextSize());
        setTextColor(providerContentSingle.getTextColor());
        int[] padding = providerContentSingle.getPadding();
        setAutoPadding(padding[0], padding[1], padding[2], padding[3]);
    }

    public void refreshText() {
        ProviderContent providerContent = this.a.mProviderContent;
        if (providerContent == null) {
            return;
        }
        setText((String) providerContent.getItems());
    }
}
