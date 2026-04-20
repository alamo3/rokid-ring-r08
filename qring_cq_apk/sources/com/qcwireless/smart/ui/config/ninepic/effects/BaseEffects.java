package com.qcwireless.smart.ui.config.ninepic.effects;

import android.animation.AnimatorSet;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseEffects {
    public long a = 700;
    public AnimatorSet b = new AnimatorSet();

    private void reset(View view) {
        view.setPivotX(view.getMeasuredWidth() / 2.0f);
        view.setPivotY(view.getMeasuredHeight() / 2.0f);
    }

    public AnimatorSet getAnimatorSet() {
        return this.b;
    }

    public void setDuration(long j) {
        this.a = j;
    }

    public abstract void setupAnimation(View view);

    public void start(View view) {
        reset(view);
        setupAnimation(view);
        this.b.start();
    }
}
