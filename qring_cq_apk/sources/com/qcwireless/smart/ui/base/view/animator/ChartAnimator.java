package com.qcwireless.smart.ui.base.view.animator;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public class ChartAnimator {
    public float a = 1.0f;
    public float b = 1.0f;
    public ValueAnimator.AnimatorUpdateListener c;

    public ChartAnimator(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.c = animatorUpdateListener;
    }

    public void animateX(int i) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseX", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(i);
        objectAnimatorOfFloat.addUpdateListener(this.c);
        objectAnimatorOfFloat.start();
    }

    public void animateY(int i) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(i);
        objectAnimatorOfFloat.addUpdateListener(this.c);
        objectAnimatorOfFloat.start();
    }

    public float getPhaseX() {
        return this.b;
    }

    public float getPhaseY() {
        return this.a;
    }

    public void setPhaseX(float f) {
        this.b = f;
    }

    public void setPhaseY(float f) {
        this.a = f;
    }
}
