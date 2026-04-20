package com.qcwireless.smart.ui.config.supdia.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.Toolbar;
import androidx.cardview.widget.CardView;
import com.qcwireless.smart.ui.config.supdia.AnimationCard;
import com.qcwireless.smart.ui.config.supdia.auto.AutoLayoutConfig;

/* JADX INFO: loaded from: classes4.dex */
class AutoLinearLayout extends LinearLayout implements AnimationCard {
    public AutoLinearLayout(Context context) {
        this(context, null);
    }

    @Override // com.qcwireless.smart.ui.config.supdia.AnimationCard
    public void animationCardDown(CardView cardView, Toolbar toolbar, long j) {
    }

    @Override // com.qcwireless.smart.ui.config.supdia.AnimationCard
    public void animationCardStart(CardView cardView, Toolbar toolbar) {
    }

    @Override // com.qcwireless.smart.ui.config.supdia.AnimationCard
    public void animationCardUp(CardView cardView, Toolbar toolbar, long j) {
    }

    public AutoLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AutoLayoutConfig.init(context);
    }

    @TargetApi(21)
    public AutoLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        AutoLayoutConfig.init(context);
    }
}
