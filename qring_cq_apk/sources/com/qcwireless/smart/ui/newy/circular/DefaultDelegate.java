package com.qcwireless.smart.ui.newy.circular;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.qcwireless.smart.ui.newy.circular.CircularProgressDrawable;

/* JADX INFO: loaded from: classes4.dex */
class DefaultDelegate implements PBDelegate {
    public static final ArgbEvaluator v = new ArgbEvaluator();
    public static final Interpolator w = new LinearInterpolator();
    public ValueAnimator a;
    public ValueAnimator b;
    public ValueAnimator c;
    public ValueAnimator d;
    public boolean e;
    public int f;
    public float h;
    public boolean l;
    public final Interpolator m;
    public final Interpolator n;
    public final int[] o;
    public final float p;
    public final float q;
    public final int r;
    public final int s;
    public final CircularProgressDrawable t;
    public CircularProgressDrawable.OnEndListener u;
    public float i = 0.0f;
    public float j = 0.0f;
    public float k = 1.0f;
    public int g = 0;

    public DefaultDelegate(@NonNull CircularProgressDrawable circularProgressDrawable, @NonNull Options options) {
        this.t = circularProgressDrawable;
        this.n = options.b;
        this.m = options.a;
        int[] iArr = options.d;
        this.o = iArr;
        this.f = iArr[0];
        this.p = options.e;
        this.q = options.f;
        this.r = options.g;
        this.s = options.h;
        setupAnimations();
    }

    private void reinitValues() {
        this.l = true;
        this.k = 1.0f;
        this.t.getCurrentPaint().setColor(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppearing() {
        this.e = true;
        this.i += this.r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentRotationAngle(float f) {
        this.j = f;
        this.t.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentSweepAngle(float f) {
        this.h = f;
        this.t.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisappearing() {
        this.e = false;
        this.i += 360 - this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndRatio(float f) {
        this.k = f;
        this.t.invalidate();
    }

    private void setupAnimations() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.m);
        this.c.setDuration((long) (2000.0f / this.q));
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.circular.DefaultDelegate.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DefaultDelegate.this.setCurrentRotationAngle(Utils.getAnimatedFraction(valueAnimator) * 360.0f);
            }
        });
        this.c.setRepeatCount(-1);
        this.c.setRepeatMode(1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.r, this.s);
        this.a = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setInterpolator(this.n);
        this.a.setDuration((long) (600.0f / this.p));
        this.a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.circular.DefaultDelegate.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f;
                float animatedFraction = Utils.getAnimatedFraction(valueAnimator);
                if (DefaultDelegate.this.l) {
                    f = animatedFraction * DefaultDelegate.this.s;
                } else {
                    f = (animatedFraction * (DefaultDelegate.this.s - DefaultDelegate.this.r)) + DefaultDelegate.this.r;
                }
                DefaultDelegate.this.setCurrentSweepAngle(f);
            }
        });
        this.a.addListener(new SimpleAnimatorListener() { // from class: com.qcwireless.smart.ui.newy.circular.DefaultDelegate.3
            @Override // com.qcwireless.smart.ui.newy.circular.SimpleAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                DefaultDelegate.this.e = true;
            }

            @Override // com.qcwireless.smart.ui.newy.circular.SimpleAnimatorListener
            public void onPreAnimationEnd(Animator animator) {
                if (isStartedAndNotCancelled()) {
                    DefaultDelegate.this.l = false;
                    DefaultDelegate.this.setDisappearing();
                    DefaultDelegate.this.b.start();
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(this.s, this.r);
        this.b = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setInterpolator(this.n);
        this.b.setDuration((long) (600.0f / this.p));
        this.b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.circular.DefaultDelegate.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = Utils.getAnimatedFraction(valueAnimator);
                DefaultDelegate.this.setCurrentSweepAngle(r1.s - (animatedFraction * (DefaultDelegate.this.s - DefaultDelegate.this.r)));
                float currentPlayTime = valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration();
                if (DefaultDelegate.this.o.length <= 1 || currentPlayTime <= 0.7f) {
                    return;
                }
                DefaultDelegate.this.t.getCurrentPaint().setColor(((Integer) DefaultDelegate.v.evaluate((currentPlayTime - 0.7f) / 0.3f, Integer.valueOf(DefaultDelegate.this.f), Integer.valueOf(DefaultDelegate.this.o[(DefaultDelegate.this.g + 1) % DefaultDelegate.this.o.length]))).intValue());
            }
        });
        this.b.addListener(new SimpleAnimatorListener() { // from class: com.qcwireless.smart.ui.newy.circular.DefaultDelegate.5
            @Override // com.qcwireless.smart.ui.newy.circular.SimpleAnimatorListener
            public void onPreAnimationEnd(Animator animator) {
                if (isStartedAndNotCancelled()) {
                    DefaultDelegate.this.setAppearing();
                    DefaultDelegate defaultDelegate = DefaultDelegate.this;
                    defaultDelegate.g = (defaultDelegate.g + 1) % DefaultDelegate.this.o.length;
                    DefaultDelegate defaultDelegate2 = DefaultDelegate.this;
                    defaultDelegate2.f = defaultDelegate2.o[DefaultDelegate.this.g];
                    DefaultDelegate.this.t.getCurrentPaint().setColor(DefaultDelegate.this.f);
                    DefaultDelegate.this.a.start();
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.d = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setInterpolator(w);
        this.d.setDuration(200L);
        this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.circular.DefaultDelegate.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DefaultDelegate.this.setEndRatio(1.0f - Utils.getAnimatedFraction(valueAnimator));
            }
        });
    }

    private void stopAnimators() {
        this.c.cancel();
        this.a.cancel();
        this.b.cancel();
        this.d.cancel();
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void draw(Canvas canvas, Paint paint) {
        float f;
        float f2;
        float f3 = this.j - this.i;
        float f4 = this.h;
        if (!this.e) {
            f3 += 360.0f - f4;
        }
        float f5 = f3 % 360.0f;
        float f6 = this.k;
        if (f6 < 1.0f) {
            float f7 = f6 * f4;
            f = (f5 + (f4 - f7)) % 360.0f;
            f2 = f7;
        } else {
            f = f5;
            f2 = f4;
        }
        canvas.drawArc(this.t.getDrawableBounds(), f, f2, false, paint);
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void progressiveStop(CircularProgressDrawable.OnEndListener onEndListener) {
        if (!this.t.isRunning() || this.d.isRunning()) {
            return;
        }
        this.u = onEndListener;
        this.d.addListener(new SimpleAnimatorListener() { // from class: com.qcwireless.smart.ui.newy.circular.DefaultDelegate.7
            @Override // com.qcwireless.smart.ui.newy.circular.SimpleAnimatorListener
            public void onPreAnimationEnd(Animator animator) {
                DefaultDelegate.this.d.removeListener(this);
                CircularProgressDrawable.OnEndListener onEndListener2 = DefaultDelegate.this.u;
                DefaultDelegate.this.u = null;
                if (isStartedAndNotCancelled()) {
                    DefaultDelegate.this.setEndRatio(0.0f);
                    DefaultDelegate.this.t.stop();
                    if (onEndListener2 != null) {
                        onEndListener2.onEnd(DefaultDelegate.this.t);
                    }
                }
            }
        });
        this.d.start();
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void start() {
        this.d.cancel();
        reinitValues();
        this.c.start();
        this.a.start();
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void stop() {
        stopAnimators();
    }
}
