package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* JADX INFO: loaded from: classes2.dex */
class AnimatorTracker {
    public Animator a;

    public void cancelCurrent() {
        Animator animator = this.a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void clear() {
        this.a = null;
    }

    public void onNextAnimationStart(Animator animator) {
        cancelCurrent();
        this.a = animator;
    }
}
