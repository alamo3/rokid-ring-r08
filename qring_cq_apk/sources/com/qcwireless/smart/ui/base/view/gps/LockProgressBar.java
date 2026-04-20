package com.qcwireless.smart.ui.base.view.gps;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class LockProgressBar extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public RectF e;
    public float f;
    public boolean g;
    public Thread h;
    public boolean i;
    public onAnimEnd j;

    public interface onAnimEnd {
        void animEndListener(boolean z);
    }

    public LockProgressBar(Context context) {
        super(context);
        this.i = false;
        initPaint();
    }

    private void initPaint() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.a.setColor(this.c);
        this.a.setStrokeWidth(10.0f);
        Paint paint3 = this.a;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.b = paint4;
        paint4.setAntiAlias(true);
        this.b.setStyle(style);
        this.b.setColor(this.d);
        this.b.setStrokeWidth(7.0f);
        this.b.setStrokeCap(cap);
        this.e = new RectF();
        this.f = 0.0f;
        this.g = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.e;
        if (rectF == null || rectF.right <= 0.0f) {
            return;
        }
        canvas.drawArc(rectF, 360.0f, 360.0f, false, this.b);
        canvas.drawArc(this.e, -90.0f, this.f, false, this.a);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = this.e;
        if (rectF != null) {
            rectF.left = 10.0f;
            rectF.top = 10.0f;
            rectF.right = getMeasuredWidth() - 10;
            this.e.bottom = getMeasuredHeight() - 10;
        }
    }

    public void setAnimListener(onAnimEnd onanimend) {
        this.j = onanimend;
    }

    public void setCut(boolean z) {
        this.g = z;
    }

    public void setPaintColor(int i, int i2) {
        this.c = i;
        this.d = i2;
        Paint paint = this.a;
        if (paint != null) {
            paint.setColor(i);
            this.b.setColor(this.d);
        }
    }

    public void startAnim() {
        setVisibility(0);
        this.i = true;
        this.g = false;
        this.f = 0.0f;
        Thread thread = this.h;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = new Thread(new Runnable() { // from class: com.qcwireless.smart.ui.base.view.gps.LockProgressBar.1
                @Override // java.lang.Runnable
                public void run() {
                    while (LockProgressBar.this.i) {
                        try {
                            if (LockProgressBar.this.g) {
                                LockProgressBar.this.f -= 10.8f;
                            } else {
                                LockProgressBar.this.f += 10.8f;
                            }
                            if (LockProgressBar.this.f <= 0.0f) {
                                LockProgressBar.this.g = false;
                                LockProgressBar.this.f = 0.0f;
                                LockProgressBar.this.i = false;
                                LockProgressBar.this.j.animEndListener(false);
                            }
                            if (LockProgressBar.this.f >= 360.0f) {
                                LockProgressBar.this.g = true;
                                LockProgressBar.this.f = 360.0f;
                                LockProgressBar.this.i = false;
                                LockProgressBar.this.j.animEndListener(true);
                            }
                            LockProgressBar.this.postInvalidate();
                            Thread.sleep(30L);
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                }
            });
            this.h = thread2;
            thread2.start();
        }
    }

    public LockProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = false;
        initPaint();
    }

    public LockProgressBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = false;
        initPaint();
    }

    public LockProgressBar(Context context, int i, int i2) {
        super(context);
        this.i = false;
        this.c = i;
        this.d = i2;
        initPaint();
    }
}
