package com.qcwireless.smart.ui.config.ninepic.effects;

import android.animation.ObjectAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class RotateLeft extends BaseEffects {
    @Override // com.qcwireless.smart.ui.config.ninepic.effects.BaseEffects
    public void setupAnimation(View view) {
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "rotationY", 90.0f, 0.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "translationX", -300.0f, 0.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration((this.a * 3) / 2));
    }
}
