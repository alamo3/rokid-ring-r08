package com.nineoldandroids.view.animation;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class AnimatorProxy extends Animation {
    public static final boolean q;
    public static final WeakHashMap r;
    public final WeakReference a;
    public boolean c;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float l;
    public float m;
    public final Camera b = new Camera();
    public float d = 1.0f;
    public float j = 1.0f;
    public float k = 1.0f;
    public final RectF n = new RectF();
    public final RectF o = new RectF();
    public final Matrix p = new Matrix();

    static {
        q = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        r = new WeakHashMap();
    }

    private AnimatorProxy(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.a = new WeakReference(view);
    }

    private void computeRect(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.p;
        matrix.reset();
        transformMatrix(matrix, view);
        this.p.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f = rectF.right;
        float f2 = rectF.left;
        if (f < f2) {
            rectF.right = f2;
            rectF.left = f;
        }
        float f3 = rectF.bottom;
        float f4 = rectF.top;
        if (f3 < f4) {
            rectF.top = f3;
            rectF.bottom = f4;
        }
    }

    private void invalidateAfterUpdate() {
        View view = (View) this.a.get();
        if (view == null || view.getParent() == null) {
            return;
        }
        RectF rectF = this.o;
        computeRect(rectF, view);
        rectF.union(this.n);
        ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void prepareForUpdate() {
        View view = (View) this.a.get();
        if (view != null) {
            computeRect(this.n, view);
        }
    }

    private void transformMatrix(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z = this.c;
        float f = z ? this.e : width / 2.0f;
        float f2 = z ? this.f : height / 2.0f;
        float f3 = this.g;
        float f4 = this.h;
        float f5 = this.i;
        if (f3 != 0.0f || f4 != 0.0f || f5 != 0.0f) {
            Camera camera = this.b;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f, -f2);
            matrix.postTranslate(f, f2);
        }
        float f6 = this.j;
        float f7 = this.k;
        if (f6 != 1.0f || f7 != 1.0f) {
            matrix.postScale(f6, f7);
            matrix.postTranslate((-(f / width)) * ((f6 * width) - width), (-(f2 / height)) * ((f7 * height) - height));
        }
        matrix.postTranslate(this.l, this.m);
    }

    public static AnimatorProxy wrap(View view) {
        WeakHashMap weakHashMap = r;
        AnimatorProxy animatorProxy = (AnimatorProxy) weakHashMap.get(view);
        if (animatorProxy != null && animatorProxy == view.getAnimation()) {
            return animatorProxy;
        }
        AnimatorProxy animatorProxy2 = new AnimatorProxy(view);
        weakHashMap.put(view, animatorProxy2);
        return animatorProxy2;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        View view = (View) this.a.get();
        if (view != null) {
            transformation.setAlpha(this.d);
            transformMatrix(transformation.getMatrix(), view);
        }
    }

    public float getAlpha() {
        return this.d;
    }

    public float getPivotX() {
        return this.e;
    }

    public float getPivotY() {
        return this.f;
    }

    public float getRotation() {
        return this.i;
    }

    public float getRotationX() {
        return this.g;
    }

    public float getRotationY() {
        return this.h;
    }

    public float getScaleX() {
        return this.j;
    }

    public float getScaleY() {
        return this.k;
    }

    public int getScrollX() {
        View view = (View) this.a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    public int getScrollY() {
        View view = (View) this.a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    public float getTranslationX() {
        return this.l;
    }

    public float getTranslationY() {
        return this.m;
    }

    public float getX() {
        if (((View) this.a.get()) == null) {
            return 0.0f;
        }
        return r0.getLeft() + this.l;
    }

    public float getY() {
        if (((View) this.a.get()) == null) {
            return 0.0f;
        }
        return r0.getTop() + this.m;
    }

    public void setAlpha(float f) {
        if (this.d != f) {
            this.d = f;
            View view = (View) this.a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void setPivotX(float f) {
        if (this.c && this.e == f) {
            return;
        }
        prepareForUpdate();
        this.c = true;
        this.e = f;
        invalidateAfterUpdate();
    }

    public void setPivotY(float f) {
        if (this.c && this.f == f) {
            return;
        }
        prepareForUpdate();
        this.c = true;
        this.f = f;
        invalidateAfterUpdate();
    }

    public void setRotation(float f) {
        if (this.i != f) {
            prepareForUpdate();
            this.i = f;
            invalidateAfterUpdate();
        }
    }

    public void setRotationX(float f) {
        if (this.g != f) {
            prepareForUpdate();
            this.g = f;
            invalidateAfterUpdate();
        }
    }

    public void setRotationY(float f) {
        if (this.h != f) {
            prepareForUpdate();
            this.h = f;
            invalidateAfterUpdate();
        }
    }

    public void setScaleX(float f) {
        if (this.j != f) {
            prepareForUpdate();
            this.j = f;
            invalidateAfterUpdate();
        }
    }

    public void setScaleY(float f) {
        if (this.k != f) {
            prepareForUpdate();
            this.k = f;
            invalidateAfterUpdate();
        }
    }

    public void setScrollX(int i) {
        View view = (View) this.a.get();
        if (view != null) {
            view.scrollTo(i, view.getScrollY());
        }
    }

    public void setScrollY(int i) {
        View view = (View) this.a.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i);
        }
    }

    public void setTranslationX(float f) {
        if (this.l != f) {
            prepareForUpdate();
            this.l = f;
            invalidateAfterUpdate();
        }
    }

    public void setTranslationY(float f) {
        if (this.m != f) {
            prepareForUpdate();
            this.m = f;
            invalidateAfterUpdate();
        }
    }

    public void setX(float f) {
        if (((View) this.a.get()) != null) {
            setTranslationX(f - r0.getLeft());
        }
    }

    public void setY(float f) {
        if (((View) this.a.get()) != null) {
            setTranslationY(f - r0.getTop());
        }
    }
}
