package com.luck.picture.lib.magical;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.ChangeTransform;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import com.luck.picture.lib.basic.InterpolatorFactory;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.config.SelectorProviders;
import com.luck.picture.lib.utils.DensityUtil;

/* JADX INFO: loaded from: classes4.dex */
public class MagicalView extends FrameLayout {
    public float a;
    public final long b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public final FrameLayout q;
    public final View r;
    public final MagicalViewWrapper s;
    public final boolean t;
    public final SelectorConfig u;
    public int v;
    public int w;
    public OnMagicalViewCallback x;

    public MagicalView(Context context) {
        this(context, null);
    }

    @RequiresApi(api = 21)
    private void backToMinWithTransition() {
        this.q.post(new Runnable() { // from class: com.luck.picture.lib.magical.MagicalView.3
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.beginDelayedTransition((ViewGroup) MagicalView.this.q.getParent(), new TransitionSet().setDuration(250L).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()));
                MagicalView.this.beginBackToMin(true);
                MagicalView.this.q.setTranslationX(0.0f);
                MagicalView.this.q.setTranslationY(0.0f);
                MagicalView.this.s.setWidth(MagicalView.this.f);
                MagicalView.this.s.setHeight(MagicalView.this.e);
                MagicalView.this.s.setMarginTop(MagicalView.this.d);
                MagicalView.this.s.setMarginLeft(MagicalView.this.c);
                MagicalView.this.changeBackgroundViewAlpha(true);
            }
        });
    }

    private void backToMinWithoutView() {
        this.q.animate().alpha(0.0f).setDuration(250L).setListener(new AnimatorListenerAdapter() { // from class: com.luck.picture.lib.magical.MagicalView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (MagicalView.this.x != null) {
                    MagicalView.this.x.onMagicalViewFinish();
                }
            }
        }).start();
        this.r.animate().alpha(0.0f).setDuration(250L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginBackToMin(boolean z) {
        if (z) {
            this.x.onBeginBackMinMagicalFinish(true);
        }
    }

    private void beginShow(boolean z) {
        Interpolator interpolatorNewInterpolator;
        if (z) {
            this.a = 1.0f;
            this.r.setAlpha(1.0f);
            showNormalMin(this.j, this.m, this.k, this.l);
            setShowEndParams();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.luck.picture.lib.magical.MagicalView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                MagicalView.this.showNormalMin(fFloatValue, r0.d, MagicalView.this.j, MagicalView.this.c, MagicalView.this.m, MagicalView.this.f, MagicalView.this.k, MagicalView.this.e, MagicalView.this.l);
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.luck.picture.lib.magical.MagicalView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MagicalView.this.setShowEndParams();
            }
        });
        InterpolatorFactory interpolatorFactory = this.u.W0;
        if (interpolatorFactory != null && (interpolatorNewInterpolator = interpolatorFactory.newInterpolator()) != null) {
            valueAnimatorOfFloat.setInterpolator(interpolatorNewInterpolator);
        }
        valueAnimatorOfFloat.setDuration(250L).start();
        changeBackgroundViewAlpha(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeBackgroundViewAlpha(final boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.a, z ? 0.0f : 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.luck.picture.lib.magical.MagicalView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                MagicalView.this.p = true;
                MagicalView.this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                MagicalView.this.r.setAlpha(MagicalView.this.a);
                if (MagicalView.this.x != null) {
                    MagicalView.this.x.onBackgroundAlpha(MagicalView.this.a);
                }
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.luck.picture.lib.magical.MagicalView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MagicalView.this.p = false;
                if (!z || MagicalView.this.x == null) {
                    return;
                }
                MagicalView.this.x.onMagicalViewFinish();
            }
        });
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.start();
    }

    private void changeContentViewToFullscreen() {
        int i = this.h;
        this.l = i;
        this.k = this.g;
        this.j = 0;
        this.s.setHeight(i);
        this.s.setWidth(this.g);
        this.s.setMarginTop(0);
        this.s.setMarginLeft(0);
    }

    private void getScreenSize() {
        this.g = DensityUtil.getRealScreenWidth(getContext());
        if (this.t) {
            this.h = DensityUtil.getRealScreenHeight(getContext());
        } else {
            this.h = DensityUtil.getScreenHeight(getContext());
        }
    }

    private void setOriginParams() {
        this.q.getLocationOnScreen(new int[2]);
        this.m = 0;
        int i = this.g;
        int i2 = this.h;
        float f = i / i2;
        int i3 = this.n;
        int i4 = this.o;
        if (f < i3 / i4) {
            this.k = i;
            int i5 = (int) (i * (i4 / i3));
            this.l = i5;
            this.j = (i2 - i5) / 2;
        } else {
            this.l = i2;
            int i6 = (int) (i2 * (i3 / i4));
            this.k = i6;
            this.j = 0;
            this.m = (i - i6) / 2;
        }
        this.s.setWidth(this.f);
        this.s.setHeight(this.e);
        this.s.setMarginLeft(this.c);
        this.s.setMarginTop(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShowEndParams() {
        this.p = false;
        changeContentViewToFullscreen();
        OnMagicalViewCallback onMagicalViewCallback = this.x;
        if (onMagicalViewCallback != null) {
            onMagicalViewCallback.onBeginMagicalAnimComplete(this, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNormalMin(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        showNormalMin(false, f, f2, f3, f4, f5, f6, f7, f8, f9);
    }

    public void backToMin() {
        if (this.p) {
            return;
        }
        if (this.f == 0 || this.e == 0) {
            backToMinWithoutView();
            return;
        }
        OnMagicalViewCallback onMagicalViewCallback = this.x;
        if (onMagicalViewCallback != null) {
            onMagicalViewCallback.onBeginBackMinAnim();
        }
        beginBackToMin(false);
        backToMinWithTransition();
    }

    public void changeRealScreenHeight(int i, int i2, boolean z) {
        int i3;
        int i4;
        if (this.t || (i3 = this.g) > (i4 = this.h)) {
            return;
        }
        if (((int) (i3 / (i / i2))) > i4) {
            this.h = this.i;
            if (z) {
                this.s.setWidth(i3);
                this.s.setHeight(this.h);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.widget.FrameLayout r0 = r5.q
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2
            if (r1 == 0) goto Le
            androidx.viewpager2.widget.ViewPager2 r0 = (androidx.viewpager2.widget.ViewPager2) r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            int r1 = r6.getAction()
            r2 = 1
            if (r1 == 0) goto L53
            if (r1 == r2) goto L4d
            r3 = 2
            if (r1 == r3) goto L1f
            r3 = 3
            if (r1 == r3) goto L4d
            goto L66
        L1f:
            float r1 = r6.getX()
            int r1 = (int) r1
            float r3 = r6.getY()
            int r3 = (int) r3
            int r4 = r5.v
            int r1 = r1 - r4
            int r1 = java.lang.Math.abs(r1)
            int r4 = r5.w
            int r4 = r3 - r4
            int r4 = java.lang.Math.abs(r4)
            if (r1 <= r4) goto L40
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
            goto L66
        L40:
            if (r0 == 0) goto L66
            int r1 = r5.w
            int r1 = r1 - r3
            boolean r1 = r5.canScrollVertically(r1)
            r0.setUserInputEnabled(r1)
            goto L66
        L4d:
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
            goto L66
        L53:
            float r1 = r6.getX()
            int r1 = (int) r1
            r5.v = r1
            float r1 = r6.getY()
            int r1 = (int) r1
            r5.w = r1
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
        L66:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.magical.MagicalView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void resetStart() {
        getScreenSize();
        start(true);
    }

    public void resetStartNormal(int i, int i2, boolean z) {
        getScreenSize();
        startNormal(i, i2, z);
    }

    public void setBackgroundAlpha(float f) {
        this.a = f;
        this.r.setAlpha(f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.r.setBackgroundColor(i);
    }

    public void setMagicalContent(View view) {
        this.q.addView(view);
    }

    public void setOnMojitoViewCallback(OnMagicalViewCallback onMagicalViewCallback) {
        this.x = onMagicalViewCallback;
    }

    public void setViewParams(int i, int i2, int i3, int i4, int i5, int i6) {
        this.n = i5;
        this.o = i6;
        this.c = i;
        this.d = i2;
        this.f = i3;
        this.e = i4;
    }

    public void start(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
            this.a = 1.0f;
        } else {
            f = 0.0f;
        }
        this.a = f;
        this.r.setAlpha(f);
        setVisibility(0);
        setOriginParams();
        beginShow(z);
    }

    public void startNormal(int i, int i2, boolean z) {
        this.n = i;
        this.o = i2;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.e = 0;
        setVisibility(0);
        setOriginParams();
        showNormalMin(this.j, this.m, this.k, this.l);
        if (z) {
            this.a = 1.0f;
            this.r.setAlpha(1.0f);
        } else {
            this.a = 0.0f;
            this.r.setAlpha(0.0f);
            this.q.setAlpha(0.0f);
            this.q.animate().alpha(1.0f).setDuration(250L).start();
            this.r.animate().alpha(1.0f).setDuration(250L).start();
        }
        setShowEndParams();
    }

    public MagicalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void showNormalMin(float f, float f2, float f3, float f4) {
        showNormalMin(true, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, f3, 0.0f, f4);
    }

    public MagicalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0.0f;
        this.b = 250L;
        this.p = false;
        SelectorConfig selectorConfig = SelectorProviders.getInstance().getSelectorConfig();
        this.u = selectorConfig;
        this.t = selectorConfig.K;
        this.i = DensityUtil.getRealScreenHeight(getContext());
        getScreenSize();
        View view = new View(context);
        this.r = view;
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setAlpha(this.a);
        addView(view);
        FrameLayout frameLayout = new FrameLayout(context);
        this.q = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.s = new MagicalViewWrapper(frameLayout);
    }

    private void showNormalMin(boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        if (z) {
            this.s.setWidth(f7);
            this.s.setHeight(f9);
            this.s.setMarginLeft((int) f5);
            this.s.setMarginTop((int) f3);
            return;
        }
        float f10 = (f5 - f4) * f;
        float f11 = (f7 - f6) * f;
        float f12 = (f9 - f8) * f;
        this.s.setWidth(f6 + f11);
        this.s.setHeight(f8 + f12);
        this.s.setMarginLeft((int) (f4 + f10));
        this.s.setMarginTop((int) (f2 + (f * (f3 - f2))));
    }
}
