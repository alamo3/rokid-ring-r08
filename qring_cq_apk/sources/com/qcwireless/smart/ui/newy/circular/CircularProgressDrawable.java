package com.qcwireless.smart.ui.newy.circular;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.PowerManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.qcwireless.smart.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {
    public final RectF a;
    public final PowerManager b;
    public final Options c;
    public final Paint d;
    public boolean e;
    public PBDelegate f;

    public static class Builder {
        public static final Interpolator k = new LinearInterpolator();
        public static final Interpolator l = new FastOutSlowInInterpolator();
        public Interpolator a;
        public Interpolator b;
        public float c;
        public int[] d;
        public float e;
        public float f;
        public int g;
        public int h;
        public int i;
        public PowerManager j;

        public Builder(@NonNull Context context) {
            this(context, false);
        }

        private void initValues(@NonNull Context context, boolean z) {
            this.c = context.getResources().getDimension(R.dimen.qc_dp_8);
            this.e = 1.0f;
            this.f = 1.0f;
            if (z) {
                this.d = new int[]{-16776961};
                this.g = 20;
                this.h = 300;
            } else {
                this.d = new int[]{context.getResources().getColor(R.color.q_view_circle_pie_1)};
                this.g = context.getResources().getInteger(com.google.android.gms.common.R.integer.google_play_services_version);
                this.h = context.getResources().getInteger(com.google.android.gms.common.R.integer.google_play_services_version);
            }
            this.i = 1;
            this.j = Utils.powerManager(context);
        }

        public Builder angleInterpolator(Interpolator interpolator) {
            Utils.checkNotNull(interpolator, "Angle interpolator");
            this.b = interpolator;
            return this;
        }

        public CircularProgressDrawable build() {
            return new CircularProgressDrawable(this.j, new Options(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i));
        }

        public Builder color(int i) {
            this.d = new int[]{i};
            return this;
        }

        public Builder colors(int[] iArr) {
            Utils.checkColors(iArr);
            this.d = iArr;
            return this;
        }

        public Builder maxSweepAngle(int i) {
            Utils.checkAngle(i);
            this.h = i;
            return this;
        }

        public Builder minSweepAngle(int i) {
            Utils.checkAngle(i);
            this.g = i;
            return this;
        }

        public Builder rotationSpeed(float f) {
            Utils.checkSpeed(f);
            this.f = f;
            return this;
        }

        public Builder strokeWidth(float f) {
            Utils.checkPositiveOrZero(f, "StrokeWidth");
            this.c = f;
            return this;
        }

        public Builder style(int i) {
            this.i = i;
            return this;
        }

        public Builder sweepInterpolator(Interpolator interpolator) {
            Utils.checkNotNull(interpolator, "Sweep interpolator");
            this.a = interpolator;
            return this;
        }

        public Builder sweepSpeed(float f) {
            Utils.checkSpeed(f);
            this.e = f;
            return this;
        }

        public Builder(@NonNull Context context, boolean z) {
            this.a = l;
            this.b = k;
            initValues(context, z);
        }
    }

    public interface OnEndListener {
        void onEnd(CircularProgressDrawable circularProgressDrawable);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Style {
    }

    private void initDelegate() {
        if (Utils.isPowerSaveModeEnabled(this.b)) {
            PBDelegate pBDelegate = this.f;
            if (pBDelegate == null || !(pBDelegate instanceof PowerSaveModeDelegate)) {
                if (pBDelegate != null) {
                    pBDelegate.stop();
                }
                this.f = new PowerSaveModeDelegate(this);
                return;
            }
            return;
        }
        PBDelegate pBDelegate2 = this.f;
        if (pBDelegate2 == null || (pBDelegate2 instanceof PowerSaveModeDelegate)) {
            if (pBDelegate2 != null) {
                pBDelegate2.stop();
            }
            this.f = new DefaultDelegate(this, this.c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (isRunning()) {
            this.f.draw(canvas, this.d);
        }
    }

    public Paint getCurrentPaint() {
        return this.d;
    }

    public RectF getDrawableBounds() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @UiThread
    public void invalidate() {
        if (getCallback() == null) {
            stop();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float f = this.c.c;
        RectF rectF = this.a;
        float f2 = f / 2.0f;
        rectF.left = rect.left + f2 + 0.5f;
        rectF.right = (rect.right - f2) - 0.5f;
        rectF.top = rect.top + f2 + 0.5f;
        rectF.bottom = (rect.bottom - f2) - 0.5f;
    }

    public void progressiveStop(OnEndListener onEndListener) {
        this.f.progressiveStop(onEndListener);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        initDelegate();
        this.f.start();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.e = false;
        this.f.stop();
        invalidateSelf();
    }

    private CircularProgressDrawable(PowerManager powerManager, Options options) {
        this.a = new RectF();
        this.c = options;
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(options.c);
        paint.setStrokeCap(options.i == 1 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        paint.setColor(options.d[0]);
        this.b = powerManager;
        initDelegate();
    }

    public void progressiveStop() {
        progressiveStop(null);
    }
}
