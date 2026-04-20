package com.qcwireless.smart.ui.config.ninepic.effects;

import android.animation.ObjectAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class SideFall extends BaseEffects {
    @Override // com.qcwireless.smart.ui.config.ninepic.effects.BaseEffects
    public void setupAnimation(View view) {
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "scaleX", 2.0f, 1.5f, 1.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "scaleY", 2.0f, 1.5f, 1.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "rotation", 25.0f, 0.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "translationX", 80.0f, 0.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration((this.a * 3) / 2));
    }
}
