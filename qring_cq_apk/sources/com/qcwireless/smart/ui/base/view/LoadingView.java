package com.qcwireless.smart.ui.base.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.nineoldandroids.view.ViewHelper;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.ShapeLoadingView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class LoadingView extends LinearLayout {
    public static float i = 200.0f;
    public ShapeLoadingView a;
    public ImageView b;
    public TextView c;
    public AnimatorSet d;
    public AnimatorSet e;
    public boolean f;
    public int g;
    public Runnable h;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.view.LoadingView$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ShapeLoadingView.Shape.values().length];
            a = iArr;
            try {
                iArr[ShapeLoadingView.Shape.SHAPE_RECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ShapeLoadingView.Shape.SHAPE_CIRCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ShapeLoadingView.Shape.SHAPE_TRIANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LoadingView(Context context) {
        super(context);
        this.f = false;
        this.h = new Runnable() { // from class: com.qcwireless.smart.ui.base.view.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                ViewHelper.setRotation(LoadingView.this.a, 180.0f);
                ViewHelper.setTranslationY(LoadingView.this.a, 0.0f);
                ViewHelper.setScaleX(LoadingView.this.b, 0.2f);
                LoadingView.this.f = false;
                LoadingView.this.freeFall();
            }
        };
        init(context, null);
    }

    private int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void init(Context context, AttributeSet attributeSet) {
        setOrientation(1);
        i = dip2px(context, 54.0f);
        LayoutInflater.from(context).inflate(R.layout.load_view, (ViewGroup) this, true);
        this.a = (ShapeLoadingView) findViewById(R.id.shapeLoadingView);
        this.b = (ImageView) findViewById(R.id.indication);
        this.c = (TextView) findViewById(R.id.promptTV);
        ViewHelper.setScaleX(this.b, 0.2f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LoadingView);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.LoadingView_loadingText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LoadingView_loadingText, -1);
        this.g = typedArrayObtainStyledAttributes.getInteger(R.styleable.LoadingView_delay, 80);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != -1) {
            this.c.setTextAppearance(resourceId);
        }
        setLoadingText(string);
    }

    private void startLoading(long j) {
        AnimatorSet animatorSet = this.e;
        if (animatorSet == null || !animatorSet.isRunning()) {
            removeCallbacks(this.h);
            if (j > 0) {
                postDelayed(this.h, j);
            } else {
                post(this.h);
            }
        }
    }

    private void stopLoading() {
        this.f = true;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            if (animatorSet.isRunning()) {
                this.d.cancel();
            }
            this.d.removeAllListeners();
            Iterator<Animator> it = this.d.getChildAnimations().iterator();
            while (it.hasNext()) {
                it.next().removeAllListeners();
            }
            this.d = null;
        }
        AnimatorSet animatorSet2 = this.e;
        if (animatorSet2 != null) {
            if (animatorSet2.isRunning()) {
                this.e.cancel();
            }
            this.e.removeAllListeners();
            Iterator<Animator> it2 = this.e.getChildAnimations().iterator();
            while (it2.hasNext()) {
                it2.next().removeAllListeners();
            }
            this.e = null;
        }
        removeCallbacks(this.h);
    }

    public void freeFall() {
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "translationY", 0.0f, i);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, "scaleX", 0.2f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            this.e = animatorSet;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            this.e.setDuration(500L);
            this.e.setInterpolator(new AccelerateInterpolator(1.2f));
            this.e.addListener(new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.base.view.LoadingView.3
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (LoadingView.this.f) {
                        return;
                    }
                    LoadingView.this.a.changeShape();
                    LoadingView.this.upThrow();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        this.e.start();
    }

    public int getDelay() {
        return this.g;
    }

    public CharSequence getLoadingText() {
        return this.c.getText();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopLoading();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getVisibility() == 0) {
            startLoading(this.g);
        }
    }

    public void setDelay(int i2) {
        this.g = i2;
    }

    public void setLoadingText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
        }
        this.c.setText(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        setVisibility(i2, this.g);
    }

    public void upThrow() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "translationY", i, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 0.2f);
            int i2 = AnonymousClass4.a[this.a.getShape().ordinal()];
            ObjectAnimator objectAnimatorOfFloat3 = (i2 == 1 || i2 == 2 || i2 == 3) ? ObjectAnimator.ofFloat(this.a, "rotation", 0.0f, 180.0f) : null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.d = animatorSet;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2);
            this.d.setDuration(500L);
            this.d.setInterpolator(new DecelerateInterpolator(1.2f));
            this.d.addListener(new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.base.view.LoadingView.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (LoadingView.this.f) {
                        return;
                    }
                    LoadingView.this.freeFall();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        this.d.start();
    }

    public void setVisibility(int i2, int i3) {
        super.setVisibility(i2);
        if (i2 == 0) {
            startLoading(i3);
        } else {
            stopLoading();
        }
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = false;
        this.h = new Runnable() { // from class: com.qcwireless.smart.ui.base.view.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                ViewHelper.setRotation(LoadingView.this.a, 180.0f);
                ViewHelper.setTranslationY(LoadingView.this.a, 0.0f);
                ViewHelper.setScaleX(LoadingView.this.b, 0.2f);
                LoadingView.this.f = false;
                LoadingView.this.freeFall();
            }
        };
        init(context, attributeSet);
    }

    @TargetApi(11)
    public LoadingView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f = false;
        this.h = new Runnable() { // from class: com.qcwireless.smart.ui.base.view.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                ViewHelper.setRotation(LoadingView.this.a, 180.0f);
                ViewHelper.setTranslationY(LoadingView.this.a, 0.0f);
                ViewHelper.setScaleX(LoadingView.this.b, 0.2f);
                LoadingView.this.f = false;
                LoadingView.this.freeFall();
            }
        };
        init(context, attributeSet);
    }

    @TargetApi(21)
    public LoadingView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f = false;
        this.h = new Runnable() { // from class: com.qcwireless.smart.ui.base.view.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                ViewHelper.setRotation(LoadingView.this.a, 180.0f);
                ViewHelper.setTranslationY(LoadingView.this.a, 0.0f);
                ViewHelper.setScaleX(LoadingView.this.b, 0.2f);
                LoadingView.this.f = false;
                LoadingView.this.freeFall();
            }
        };
        init(context, attributeSet);
    }
}
