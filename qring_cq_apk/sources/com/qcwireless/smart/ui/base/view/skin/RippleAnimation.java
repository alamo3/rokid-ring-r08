package com.qcwireless.smart.ui.base.view.skin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class RippleAnimation extends View {
    public Bitmap a;
    public Paint b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public long g;
    public float h;
    public float i;
    public ViewGroup j;
    public OnAnimationEndListener k;
    public Animator.AnimatorListener l;
    public ValueAnimator.AnimatorUpdateListener m;

    public interface OnAnimationEndListener {
        void onAnimationEnd();
    }

    private RippleAnimation(Context context, float f, float f2, int i) {
        super(context);
        this.j = (ViewGroup) getActivityFromContext(context).getWindow().getDecorView();
        this.h = f;
        this.i = f2;
        this.d = i;
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        updateMaxRadius();
        initListener();
    }

    private void attachToRootView() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.j.addView(this);
    }

    public static RippleAnimation create(View view) {
        Context context = view.getContext();
        int width = view.getWidth() / 2;
        int height = view.getHeight() / 2;
        view.getLocationOnScreen(new int[2]);
        return new RippleAnimation(context, getAbsoluteX(view) + width, r2[1] + height, Math.max(width, height));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void detachFromRootView() {
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            viewGroup.removeView(this);
            this.j = null;
        }
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                this.a.recycle();
            }
            this.a = null;
        }
        if (this.b != null) {
            this.b = null;
        }
    }

    private static float getAbsoluteX(View view) {
        float x = view.getX();
        Object parent = view.getParent();
        return (parent == null || !(parent instanceof View)) ? x : x + getAbsoluteX((View) parent);
    }

    private static float getAbsoluteY(View view) {
        float y = view.getY();
        Object parent = view.getParent();
        return (parent == null || !(parent instanceof View)) ? y : y + getAbsoluteY((View) parent);
    }

    private Activity getActivityFromContext(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        throw new RuntimeException("Activity not found!");
    }

    private ValueAnimator getAnimator() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, this.c).setDuration(this.g);
        duration.addUpdateListener(this.m);
        duration.addListener(this.l);
        return duration;
    }

    private void initListener() {
        this.l = new AnimatorListenerAdapter() { // from class: com.qcwireless.smart.ui.base.view.skin.RippleAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (RippleAnimation.this.k != null) {
                    RippleAnimation.this.k.onAnimationEnd();
                }
                RippleAnimation.this.f = false;
                RippleAnimation.this.detachFromRootView();
            }
        };
        this.m = new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.base.view.skin.RippleAnimation.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleAnimation.this.e = ((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()) + RippleAnimation.this.d;
                RippleAnimation.this.postInvalidate();
            }
        };
    }

    private void updateBackground() {
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.a.recycle();
        }
        this.j.setDrawingCacheEnabled(true);
        Bitmap drawingCache = this.j.getDrawingCache();
        this.a = drawingCache;
        this.a = Bitmap.createBitmap(drawingCache);
        this.j.setDrawingCacheEnabled(false);
    }

    private void updateMaxRadius() {
        float f = this.h;
        int i = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, f + i, this.i + i);
        RectF rectF2 = new RectF(rectF.right, 0.0f, this.j.getRight(), rectF.bottom);
        RectF rectF3 = new RectF(0.0f, rectF.bottom, rectF.right, this.j.getBottom());
        RectF rectF4 = new RectF(rectF3.right, rectF.bottom, this.j.getRight(), rectF3.bottom);
        this.c = (int) Math.max(Math.max(Math.sqrt(Math.pow(rectF.width(), 2.0d) + Math.pow(rectF.height(), 2.0d)), Math.sqrt(Math.pow(rectF2.width(), 2.0d) + Math.pow(rectF2.height(), 2.0d))), Math.max(Math.sqrt(Math.pow(rectF3.width(), 2.0d) + Math.pow(rectF3.height(), 2.0d)), Math.sqrt(Math.pow(rectF4.width(), 2.0d) + Math.pow(rectF4.height(), 2.0d))));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        canvas.drawBitmap(this.a, 0.0f, 0.0f, (Paint) null);
        canvas.drawCircle(this.h, this.i, this.e, this.b);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public RippleAnimation setDuration(long j) {
        this.g = j;
        return this;
    }

    public RippleAnimation setOnAnimationEndListener(OnAnimationEndListener onAnimationEndListener) {
        this.k = onAnimationEndListener;
        return this;
    }

    public void start(int i) {
        if (this.f) {
            return;
        }
        this.f = true;
        updateBackground();
        attachToRootView();
        ValueAnimator animator = getAnimator();
        animator.setStartDelay(i);
        animator.start();
    }
}
