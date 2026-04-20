package com.nineoldandroids.animation;

/* JADX INFO: loaded from: classes4.dex */
public class TimeAnimator extends ValueAnimator {
    public TimeListener E;
    public long F = -1;

    public interface TimeListener {
        void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2);
    }

    @Override // com.nineoldandroids.animation.ValueAnimator
    public void animateValue(float f) {
    }

    @Override // com.nineoldandroids.animation.ValueAnimator
    public boolean animationFrame(long j) {
        if (this.i == 0) {
            this.i = 1;
            long j2 = this.c;
            if (j2 < 0) {
                this.b = j;
            } else {
                this.b = j - j2;
                this.c = -1L;
            }
        }
        TimeListener timeListener = this.E;
        if (timeListener == null) {
            return false;
        }
        long j3 = j - this.b;
        long j4 = this.F;
        long j5 = j4 >= 0 ? j - j4 : 0L;
        this.F = j;
        timeListener.onTimeUpdate(this, j3, j5);
        return false;
    }

    @Override // com.nineoldandroids.animation.ValueAnimator
    public void initAnimation() {
    }

    public void setTimeListener(TimeListener timeListener) {
        this.E = timeListener;
    }
}
