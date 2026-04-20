package com.luck.picture.lib.style;

import androidx.annotation.AnimRes;
import com.luck.picture.lib.R;

/* JADX INFO: loaded from: classes4.dex */
public class PictureWindowAnimationStyle {
    public int a;
    public int b;
    public int c;
    public int d;

    public PictureWindowAnimationStyle() {
    }

    public static PictureWindowAnimationStyle ofDefaultWindowAnimationStyle() {
        return new PictureWindowAnimationStyle(R.anim.ps_anim_enter, R.anim.ps_anim_exit);
    }

    public int getActivityEnterAnimation() {
        return this.a;
    }

    public int getActivityExitAnimation() {
        return this.b;
    }

    public int getActivityPreviewEnterAnimation() {
        return this.c;
    }

    public int getActivityPreviewExitAnimation() {
        return this.d;
    }

    public void setActivityEnterAnimation(int i) {
        this.a = i;
    }

    public void setActivityExitAnimation(int i) {
        this.b = i;
    }

    public void setActivityPreviewEnterAnimation(int i) {
        this.c = i;
    }

    public void setActivityPreviewExitAnimation(int i) {
        this.d = i;
    }

    public PictureWindowAnimationStyle(@AnimRes int i, @AnimRes int i2) {
        this.a = i;
        this.b = i2;
        this.c = i;
        this.d = i2;
    }
}
