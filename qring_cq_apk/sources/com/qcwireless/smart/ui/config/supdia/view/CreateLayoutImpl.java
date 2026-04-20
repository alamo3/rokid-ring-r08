package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import android.view.View;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import com.qcwireless.smart.ui.config.supdia.SuperDialog;
import com.qcwireless.smart.ui.config.supdia.auto.AutoUtils;
import com.qcwireless.smart.ui.config.supdia.callback.CreateLayout;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterNegative;
import com.qcwireless.smart.ui.config.supdia.res.drawable.BgBtn;
import com.qcwireless.smart.ui.config.supdia.view.Controller;

/* JADX INFO: loaded from: classes4.dex */
class CreateLayoutImpl implements CreateLayout {
    public Context a;
    public Controller.Params b;
    public LinearLayout c;

    public CreateLayoutImpl(Context context, Controller.Params params) {
        this.a = context;
        this.b = params;
        AutoLinearLayout autoLinearLayout = new AutoLinearLayout(context);
        this.c = autoLinearLayout;
        autoLinearLayout.setOrientation(1);
        this.c.setAlpha(params.mAlpha);
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public void buildHead() {
        this.c.addView(new HeaderView(this.a, this.b));
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public View buildInputBody() {
        BodyInputView bodyInputView = new BodyInputView(this.a, this.b);
        this.c.addView(bodyInputView);
        return bodyInputView;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public void buildInputFooter(View view) {
        DividerView dividerView = new DividerView(this.a);
        dividerView.setVertical();
        this.c.addView(dividerView);
        FooterView footerView = new FooterView(this.a, this.b);
        footerView.setOnClickPositiveInputListener((BodyInputView) view);
        this.c.addView(footerView);
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public void buildMultipleBody() {
        this.c.addView(new BodyMultipleView(this.a, this.b), new AbsListView.LayoutParams(-1, -1));
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public void buildMultipleFooter() {
        final ProviderFooterNegative providerFooterNegative = this.b.mFooterNegative;
        final SuperDialog.OnClickNegativeListener onNegativeListener = providerFooterNegative.getOnNegativeListener();
        SuperTextView superTextView = new SuperTextView(this.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        layoutParams.topMargin = AutoUtils.scaleValue(this.b.mItemsBottomMargin);
        superTextView.setLayoutParams(layoutParams);
        superTextView.setClickable(true);
        superTextView.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.view.CreateLayoutImpl.1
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
        int i = this.b.mRadius;
        superTextView.setBackgroundDrawable(new BgBtn(i, i, i, i, this.b.mBackgroundColor));
        this.c.addView(superTextView);
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public void buildProgressBody() {
        this.c.addView(new BodyProgressView(this.a, this.b));
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public void buildSingleBody() {
        this.c.addView(new BodySingleView(this.a, this.b));
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public void buildSingleFooter() {
        DividerView dividerView = new DividerView(this.a);
        dividerView.setVertical();
        this.c.addView(dividerView);
        this.c.addView(new FooterView(this.a, this.b));
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public View buildView() {
        return this.c;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public View findMultipleBody() {
        int childCount = this.c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.c.getChildAt(i);
            if (childAt instanceof BodyMultipleView) {
                return childAt;
            }
        }
        return null;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public View findProgressBody() {
        int childCount = this.c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.c.getChildAt(i);
            if (childAt instanceof BodyProgressView) {
                return childAt;
            }
        }
        return null;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.callback.CreateLayout
    public View findSingleBody() {
        int childCount = this.c.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.c.getChildAt(i);
            if (childAt instanceof BodySingleView) {
                return childAt;
            }
        }
        return null;
    }
}
