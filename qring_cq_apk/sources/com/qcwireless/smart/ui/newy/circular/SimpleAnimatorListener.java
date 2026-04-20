package com.qcwireless.smart.ui.newy.circular;

import android.animation.Animator;
import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes4.dex */
abstract class SimpleAnimatorListener implements Animator.AnimatorListener {
    public boolean a = false;
    public boolean b = false;

    public boolean isStartedAndNotCancelled() {
        return this.a && !this.b;
    }

    @Override // android.animation.Animator.AnimatorListener
    @CallSuper
    public void onAnimationCancel(Animator animator) {
        this.b = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onPreAnimationEnd(animator);
        this.a = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    @CallSuper
    public void onAnimationStart(Animator animator) {
        this.b = false;
        this.a = true;
    }

    public void onPreAnimationEnd(Animator animator) {
    }
}
