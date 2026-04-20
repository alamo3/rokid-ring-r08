package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import android.widget.LinearLayout;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentInput;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader;
import com.qcwireless.smart.ui.config.supdia.res.drawable.BgBtn;
import com.qcwireless.smart.ui.config.supdia.view.Controller;

/* JADX INFO: loaded from: classes4.dex */
class BodyInputView extends AutoLinearLayout {
    public SuperEditText a;
    public Controller.Params b;

    public BodyInputView(Context context, Controller.Params params) {
        super(context);
        this.b = params;
        initData();
    }

    private void initData() {
        Controller.Params params = this.b;
        ProviderHeader providerHeader = params.mProviderHeader;
        if (providerHeader != null && params.mFooterNegative == null && params.mFooterPositive == null) {
            int i = params.mRadius;
            setBackgroundDrawable(new BgBtn(0, 0, i, i, this.b.mBackgroundColor));
        } else if (providerHeader == null && (params.mFooterNegative != null || params.mFooterPositive != null)) {
            int i2 = params.mRadius;
            setBackgroundDrawable(new BgBtn(i2, i2, 0, 0, this.b.mBackgroundColor));
        } else if (params.mFooterNegative == null && params.mFooterPositive == null && providerHeader == null) {
            int i3 = params.mRadius;
            setBackgroundDrawable(new BgBtn(i3, i3, i3, i3, this.b.mBackgroundColor));
        } else {
            setBackgroundColor(params.mBackgroundColor);
        }
        ProviderContentInput providerContentInput = (ProviderContentInput) this.b.mProviderContent;
        if (providerContentInput == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int[] margins = providerContentInput.getMargins();
        layoutParams.setMargins(margins[0], margins[1], margins[2], margins[3]);
        SuperEditText superEditText = new SuperEditText(getContext());
        this.a = superEditText;
        superEditText.setHint(providerContentInput.getItems());
        this.a.setHintTextColor(providerContentInput.getHintTextColor());
        this.a.setTextSize(providerContentInput.getTextSize());
        this.a.setTextColor(providerContentInput.getTextColor());
        this.a.setHeight(providerContentInput.getInputHeight());
        addView(this.a, layoutParams);
    }

    public String getInputText() {
        return this.a.getText().toString();
    }
}
