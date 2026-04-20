package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.qcwireless.smart.ui.config.supdia.SuperDialog;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterNegative;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositive;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositiveInput;
import com.qcwireless.smart.ui.config.supdia.res.drawable.BgBtn;
import com.qcwireless.smart.ui.config.supdia.view.Controller;

/* JADX INFO: loaded from: classes4.dex */
class FooterView extends LinearLayout {
    public ProviderFooterPositive a;
    public SuperTextView b;

    public FooterView(Context context, Controller.Params params) {
        super(context);
        init(params);
    }

    private void init(Controller.Params params) {
        final ProviderFooterNegative providerFooterNegative = params.mFooterNegative;
        this.a = params.mFooterPositive;
        setOrientation(0);
        int i = params.mRadius;
        if (providerFooterNegative != null) {
            final SuperDialog.OnClickNegativeListener onNegativeListener = providerFooterNegative.getOnNegativeListener();
            SuperTextView superTextView = new SuperTextView(getContext());
            superTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
            superTextView.setClickable(true);
            superTextView.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.view.FooterView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    providerFooterNegative.dismiss();
                    SuperDialog.OnClickNegativeListener onClickNegativeListener = onNegativeListener;
                    if (onClickNegativeListener != null) {
                        onClickNegativeListener.onClick(view);
                    }
                }
            });
            superTextView.setText(providerFooterNegative.getTitle());
            superTextView.setTextSize(providerFooterNegative.getTextSize());
            superTextView.setTextColor(providerFooterNegative.getTextColor());
            superTextView.setHeight(providerFooterNegative.getHeight());
            if (this.a != null) {
                superTextView.setBackgroundDrawable(new BgBtn(0, 0, 0, i, params.mBackgroundColor));
            } else {
                superTextView.setBackgroundDrawable(new BgBtn(0, 0, i, i, params.mBackgroundColor));
            }
            addView(superTextView);
        }
        if (providerFooterNegative != null && this.a != null) {
            addView(new DividerView(getContext()));
        }
        ProviderFooterPositive providerFooterPositive = this.a;
        if (providerFooterPositive != null) {
            final SuperDialog.OnClickPositiveListener onPositiveListener = providerFooterPositive.getOnPositiveListener();
            SuperTextView superTextView2 = new SuperTextView(getContext());
            this.b = superTextView2;
            superTextView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
            this.b.setClickable(true);
            if (onPositiveListener != null) {
                this.b.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.view.FooterView.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        FooterView.this.a.dismiss();
                        SuperDialog.OnClickPositiveListener onClickPositiveListener = onPositiveListener;
                        if (onClickPositiveListener != null) {
                            onClickPositiveListener.onClick(view);
                        }
                    }
                });
            }
            this.b.setText(this.a.getTitle());
            this.b.setTextSize(this.a.getTextSize());
            this.b.setTextColor(this.a.getTextColor());
            this.b.setHeight(this.a.getHeight());
            if (providerFooterNegative != null) {
                this.b.setBackgroundDrawable(new BgBtn(0, 0, i, 0, params.mBackgroundColor));
            } else {
                this.b.setBackgroundDrawable(new BgBtn(0, 0, i, i, params.mBackgroundColor));
            }
            addView(this.b);
        }
    }

    public void setOnClickPositiveInputListener(final BodyInputView bodyInputView) {
        ProviderFooterPositive providerFooterPositive = this.a;
        if (providerFooterPositive == null || !(providerFooterPositive instanceof ProviderFooterPositiveInput)) {
            return;
        }
        final SuperDialog.OnClickPositiveInputListener onPositiveInputListener = ((ProviderFooterPositiveInput) providerFooterPositive).getOnPositiveInputListener();
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.view.FooterView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String inputText = bodyInputView.getInputText();
                if (!TextUtils.isEmpty(inputText)) {
                    FooterView.this.a.dismiss();
                }
                SuperDialog.OnClickPositiveInputListener onClickPositiveInputListener = onPositiveInputListener;
                if (onClickPositiveInputListener != null) {
                    onClickPositiveInputListener.onClick(inputText, view);
                }
            }
        });
    }
}
