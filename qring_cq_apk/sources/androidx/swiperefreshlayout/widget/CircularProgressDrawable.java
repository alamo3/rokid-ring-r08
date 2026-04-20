package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {
    public static final Interpolator g = new LinearInterpolator();
    public static final Interpolator h = new FastOutSlowInInterpolator();
    public static final int[] i = {-16777216};
    public final Ring a;
    public float b;
    public Resources c;
    public Animator d;
    public float e;
    public boolean f;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface ProgressDrawableSize {
    }

    public static class Ring {
        public final RectF a = new RectF();
        public final Paint b;
        public final Paint c;
        public final Paint d;
        public float e;
        public float f;
        public float g;
        public float h;
        public int[] i;
        public int j;
        public float k;
        public float l;
        public float m;
        public boolean n;
        public Path o;
        public float p;
        public float q;
        public int r;
        public int s;
        public int t;
        public int u;

        public Ring() {
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.c = paint2;
            Paint paint3 = new Paint();
            this.d = paint3;
            this.e = 0.0f;
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 5.0f;
            this.p = 1.0f;
            this.t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public void draw(Canvas canvas, Rect rect) {
            RectF rectF = this.a;
            float f = this.q;
            float fMin = (this.h / 2.0f) + f;
            if (f <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.r * this.p) / 2.0f, this.h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f2 = this.e;
            float f3 = this.g;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f + f3) * 360.0f) - f4;
            this.b.setColor(this.u);
            this.b.setAlpha(this.t);
            float f6 = this.h / 2.0f;
            rectF.inset(f6, f6);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.d);
            float f7 = -f6;
            rectF.inset(f7, f7);
            canvas.drawArc(rectF, f4, f5, false, this.b);
            drawTriangle(canvas, f4, f5, rectF);
        }

        public void drawTriangle(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.n) {
                Path path = this.o;
                if (path == null) {
                    Path path2 = new Path();
                    this.o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f3 = (this.r * this.p) / 2.0f;
                this.o.moveTo(0.0f, 0.0f);
                this.o.lineTo(this.r * this.p, 0.0f);
                Path path3 = this.o;
                float f4 = this.r;
                float f5 = this.p;
                path3.lineTo((f4 * f5) / 2.0f, this.s * f5);
                this.o.offset((fMin + rectF.centerX()) - f3, rectF.centerY() + (this.h / 2.0f));
                this.o.close();
                this.c.setColor(this.u);
                this.c.setAlpha(this.t);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.o, this.c);
                canvas.restore();
            }
        }

        public int getAlpha() {
            return this.t;
        }

        public float getArrowHeight() {
            return this.s;
        }

        public float getArrowScale() {
            return this.p;
        }

        public float getArrowWidth() {
            return this.r;
        }

        public int getBackgroundColor() {
            return this.d.getColor();
        }

        public float getCenterRadius() {
            return this.q;
        }

        public int[] getColors() {
            return this.i;
        }

        public float getEndTrim() {
            return this.f;
        }

        public int getNextColor() {
            return this.i[getNextColorIndex()];
        }

        public int getNextColorIndex() {
            return (this.j + 1) % this.i.length;
        }

        public float getRotation() {
            return this.g;
        }

        public boolean getShowArrow() {
            return this.n;
        }

        public float getStartTrim() {
            return this.e;
        }

        public int getStartingColor() {
            return this.i[this.j];
        }

        public float getStartingEndTrim() {
            return this.l;
        }

        public float getStartingRotation() {
            return this.m;
        }

        public float getStartingStartTrim() {
            return this.k;
        }

        public Paint.Cap getStrokeCap() {
            return this.b.getStrokeCap();
        }

        public float getStrokeWidth() {
            return this.h;
        }

        public void goToNextColor() {
            setColorIndex(getNextColorIndex());
        }

        public void resetOriginals() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            setStartTrim(0.0f);
            setEndTrim(0.0f);
            setRotation(0.0f);
        }

        public void setAlpha(int i) {
            this.t = i;
        }

        public void setArrowDimensions(float f, float f2) {
            this.r = (int) f;
            this.s = (int) f2;
        }

        public void setArrowScale(float f) {
            if (f != this.p) {
                this.p = f;
            }
        }

        public void setBackgroundColor(int i) {
            this.d.setColor(i);
        }

        public void setCenterRadius(float f) {
            this.q = f;
        }

        public void setColor(int i) {
            this.u = i;
        }

        public void setColorFilter(ColorFilter colorFilter) {
            this.b.setColorFilter(colorFilter);
        }

        public void setColorIndex(int i) {
            this.j = i;
            this.u = this.i[i];
        }

        public void setColors(@NonNull int[] iArr) {
            this.i = iArr;
            setColorIndex(0);
        }

        public void setEndTrim(float f) {
            this.f = f;
        }

        public void setRotation(float f) {
            this.g = f;
        }

        public void setShowArrow(boolean z) {
            if (this.n != z) {
                this.n = z;
            }
        }

        public void setStartTrim(float f) {
            this.e = f;
        }

        public void setStrokeCap(Paint.Cap cap) {
            this.b.setStrokeCap(cap);
        }

        public void setStrokeWidth(float f) {
            this.h = f;
            this.b.setStrokeWidth(f);
        }

        public void storeOriginals() {
            this.k = this.e;
            this.l = this.f;
            this.m = this.g;
        }
    }

    public CircularProgressDrawable(@NonNull Context context) {
        this.c = ((Context) Preconditions.checkNotNull(context)).getResources();
        Ring ring = new Ring();
        this.a = ring;
        ring.setColors(i);
        setStrokeWidth(2.5f);
        setupAnimators();
    }

    private void applyFinishTranslation(float f, Ring ring) {
        updateRingColor(f, ring);
        float fFloor = (float) (Math.floor(ring.getStartingRotation() / 0.8f) + 1.0d);
        ring.setStartTrim(ring.getStartingStartTrim() + (((ring.getStartingEndTrim() - 0.01f) - ring.getStartingStartTrim()) * f));
        ring.setEndTrim(ring.getStartingEndTrim());
        ring.setRotation(ring.getStartingRotation() + ((fFloor - ring.getStartingRotation()) * f));
    }

    private int evaluateColorChange(float f, int i2, int i3) {
        return ((((i2 >> 24) & 255) + ((int) ((((i3 >> 24) & 255) - r0) * f))) << 24) | ((((i2 >> 16) & 255) + ((int) ((((i3 >> 16) & 255) - r1) * f))) << 16) | ((((i2 >> 8) & 255) + ((int) ((((i3 >> 8) & 255) - r2) * f))) << 8) | ((i2 & 255) + ((int) (f * ((i3 & 255) - r8))));
    }

    private float getRotation() {
        return this.b;
    }

    private void setRotation(float f) {
        this.b = f;
    }

    private void setSizeParameters(float f, float f2, float f3, float f4) {
        Ring ring = this.a;
        float f5 = this.c.getDisplayMetrics().density;
        ring.setStrokeWidth(f2 * f5);
        ring.setCenterRadius(f * f5);
        ring.setColorIndex(0);
        ring.setArrowDimensions(f3 * f5, f4 * f5);
    }

    private void setupAnimators() {
        final Ring ring = this.a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CircularProgressDrawable.this.updateRingColor(fFloatValue, ring);
                CircularProgressDrawable.this.applyTransformation(fFloatValue, ring, false);
                CircularProgressDrawable.this.invalidateSelf();
            }
        });
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(g);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                CircularProgressDrawable.this.applyTransformation(1.0f, ring, true);
                ring.storeOriginals();
                ring.goToNextColor();
                CircularProgressDrawable circularProgressDrawable = CircularProgressDrawable.this;
                if (!circularProgressDrawable.f) {
                    circularProgressDrawable.e += 1.0f;
                    return;
                }
                circularProgressDrawable.f = false;
                animator.cancel();
                animator.setDuration(1332L);
                animator.start();
                ring.setShowArrow(false);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CircularProgressDrawable.this.e = 0.0f;
            }
        });
        this.d = valueAnimatorOfFloat;
    }

    public void applyTransformation(float f, Ring ring, boolean z) {
        float interpolation;
        float interpolation2;
        if (this.f) {
            applyFinishTranslation(f, ring);
            return;
        }
        if (f != 1.0f || z) {
            float startingRotation = ring.getStartingRotation();
            if (f < 0.5f) {
                interpolation = ring.getStartingStartTrim();
                interpolation2 = (h.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float startingStartTrim = ring.getStartingStartTrim() + 0.79f;
                interpolation = startingStartTrim - (((1.0f - h.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = startingStartTrim;
            }
            float f2 = startingRotation + (0.20999998f * f);
            float f3 = (f + this.e) * 216.0f;
            ring.setStartTrim(interpolation);
            ring.setEndTrim(interpolation2);
            ring.setRotation(f2);
            setRotation(f3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        this.a.draw(canvas, bounds);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.getAlpha();
    }

    public boolean getArrowEnabled() {
        return this.a.getShowArrow();
    }

    public float getArrowHeight() {
        return this.a.getArrowHeight();
    }

    public float getArrowScale() {
        return this.a.getArrowScale();
    }

    public float getArrowWidth() {
        return this.a.getArrowWidth();
    }

    public int getBackgroundColor() {
        return this.a.getBackgroundColor();
    }

    public float getCenterRadius() {
        return this.a.getCenterRadius();
    }

    @NonNull
    public int[] getColorSchemeColors() {
        return this.a.getColors();
    }

    public float getEndTrim() {
        return this.a.getEndTrim();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getProgressRotation() {
        return this.a.getRotation();
    }

    public float getStartTrim() {
        return this.a.getStartTrim();
    }

    @NonNull
    public Paint.Cap getStrokeCap() {
        return this.a.getStrokeCap();
    }

    public float getStrokeWidth() {
        return this.a.getStrokeWidth();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.a.setAlpha(i2);
        invalidateSelf();
    }

    public void setArrowDimensions(float f, float f2) {
        this.a.setArrowDimensions(f, f2);
        invalidateSelf();
    }

    public void setArrowEnabled(boolean z) {
        this.a.setShowArrow(z);
        invalidateSelf();
    }

    public void setArrowScale(float f) {
        this.a.setArrowScale(f);
        invalidateSelf();
    }

    public void setBackgroundColor(int i2) {
        this.a.setBackgroundColor(i2);
        invalidateSelf();
    }

    public void setCenterRadius(float f) {
        this.a.setCenterRadius(f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(@NonNull int... iArr) {
        this.a.setColors(iArr);
        this.a.setColorIndex(0);
        invalidateSelf();
    }

    public void setProgressRotation(float f) {
        this.a.setRotation(f);
        invalidateSelf();
    }

    public void setStartEndTrim(float f, float f2) {
        this.a.setStartTrim(f);
        this.a.setEndTrim(f2);
        invalidateSelf();
    }

    public void setStrokeCap(@NonNull Paint.Cap cap) {
        this.a.setStrokeCap(cap);
        invalidateSelf();
    }

    public void setStrokeWidth(float f) {
        this.a.setStrokeWidth(f);
        invalidateSelf();
    }

    public void setStyle(int i2) {
        if (i2 == 0) {
            setSizeParameters(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            setSizeParameters(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.d.cancel();
        this.a.storeOriginals();
        if (this.a.getEndTrim() != this.a.getStartTrim()) {
            this.f = true;
            this.d.setDuration(666L);
            this.d.start();
        } else {
            this.a.setColorIndex(0);
            this.a.resetOriginals();
            this.d.setDuration(1332L);
            this.d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.d.cancel();
        setRotation(0.0f);
        this.a.setShowArrow(false);
        this.a.setColorIndex(0);
        this.a.resetOriginals();
        invalidateSelf();
    }

    public void updateRingColor(float f, Ring ring) {
        if (f > 0.75f) {
            ring.setColor(evaluateColorChange((f - 0.75f) / 0.25f, ring.getStartingColor(), ring.getNextColor()));
        } else {
            ring.setColor(ring.getStartingColor());
        }
    }
}
