package com.qcwireless.smart.ui.config.ninepic.effects;

import android.animation.ObjectAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class NewsPaper extends BaseEffects {
    @Override // com.qcwireless.smart.ui.config.ninepic.effects.BaseEffects
    public void setupAnimation(View view) {
        getAnimatorSet().playTogether(ObjectAnimator.ofFloat(view, "rotation", 1080.0f, 720.0f, 360.0f, 0.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration((this.a * 3) / 2), ObjectAnimator.ofFloat(view, "scaleX", 0.1f, 0.5f, 1.0f).setDuration(this.a), ObjectAnimator.ofFloat(view, "scaleY", 0.1f, 0.5f, 1.0f).setDuration(this.a));
    }
}
