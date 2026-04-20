package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.baidu.location.BDLocation;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class YProgressCircle extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public int g;
    public int h;
    public int i;
    public Context j;
    public int k;
    public int l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public int w;

    public YProgressCircle(Context context) {
        super(context);
        this.l = 0;
        this.j = context;
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setStrokeWidth(dip2px(getContext(), 20.0f));
        this.a.setAntiAlias(true);
        this.a.setColor(SkinCompatResources.getColor(this.j, R.color.ring_calorie_1_bg));
        Paint paint2 = this.a;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = this.a;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.b = paint4;
        paint4.setStrokeWidth(dip2px(getContext(), 20.0f));
        this.b.setAntiAlias(true);
        this.b.setColor(SkinCompatResources.getColor(this.j, R.color.ring_calorie_1));
        this.b.setStyle(style);
        this.b.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.c = paint5;
        paint5.setStrokeWidth(dip2px(getContext(), 20.0f));
        this.c.setAntiAlias(true);
        this.c.setColor(SkinCompatResources.getColor(this.j, R.color.ring_distance_1_bg));
        this.c.setStyle(style);
        this.c.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.d = paint6;
        paint6.setStrokeWidth(dip2px(getContext(), 20.0f));
        this.d.setAntiAlias(true);
        this.d.setColor(SkinCompatResources.getColor(this.j, R.color.ring_distance_1));
        this.d.setStyle(style);
        this.d.setStrokeCap(cap);
        Paint paint7 = new Paint();
        this.e = paint7;
        paint7.setStrokeWidth(dip2px(getContext(), 20.0f));
        this.e.setAntiAlias(true);
        this.e.setColor(SkinCompatResources.getColor(this.j, R.color.ring_step_1_bg));
        this.e.setStyle(style);
        this.e.setStrokeCap(cap);
        Paint paint8 = new Paint();
        this.f = paint8;
        paint8.setStrokeWidth(dip2px(getContext(), 20.0f));
        this.f.setAntiAlias(true);
        this.f.setColor(SkinCompatResources.getColor(this.j, R.color.ring_step_1));
        this.f.setStyle(style);
        this.f.setStrokeCap(cap);
    }

    private void refreshDraw() {
        this.v = true;
        new Thread(new Runnable() { // from class: com.qcwireless.smart.ui.base.view.YProgressCircle.1
            @Override // java.lang.Runnable
            public void run() {
                while (YProgressCircle.this.l <= YProgressCircle.this.w) {
                    try {
                        if (YProgressCircle.this.v) {
                            Thread.sleep(600L);
                        } else {
                            Thread.sleep(600L);
                        }
                        YProgressCircle.this.l++;
                        YProgressCircle.this.s += YProgressCircle.this.m;
                        YProgressCircle.this.t += YProgressCircle.this.n;
                        YProgressCircle.this.u += YProgressCircle.this.o;
                        if (YProgressCircle.this.s >= 180.0f) {
                            YProgressCircle.this.s = 180.0f;
                        }
                        if (YProgressCircle.this.t >= 180.0f) {
                            YProgressCircle.this.t = 180.0f;
                        }
                        if (YProgressCircle.this.u >= 180.0f) {
                            YProgressCircle.this.u = 180.0f;
                        }
                        YProgressCircle.this.postInvalidate();
                        YProgressCircle.this.v = false;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                YProgressCircle yProgressCircle = YProgressCircle.this;
                yProgressCircle.s = yProgressCircle.p;
                YProgressCircle yProgressCircle2 = YProgressCircle.this;
                yProgressCircle2.t = yProgressCircle2.q;
                YProgressCircle yProgressCircle3 = YProgressCircle.this;
                yProgressCircle3.u = yProgressCircle3.r;
                if (YProgressCircle.this.s >= 180.0f) {
                    YProgressCircle.this.s = 180.0f;
                }
                if (YProgressCircle.this.t >= 180.0f) {
                    YProgressCircle.this.t = 180.0f;
                }
                if (YProgressCircle.this.u >= 180.0f) {
                    YProgressCircle.this.u = 180.0f;
                }
                YProgressCircle.this.postInvalidate();
            }
        }).start();
    }

    public float dip2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        int iDip2px = (int) dip2px(getContext(), 24.0f);
        int iDip2px2 = (int) dip2px(getContext(), 26.0f);
        RectF rectF = new RectF();
        rectF.left = measuredWidth / 6;
        rectF.top = iDip2px2;
        rectF.right = (measuredWidth * 5) / 6;
        rectF.bottom = ((measuredWidth * 4) / 6) + iDip2px2;
        canvas.drawArc(rectF, 180.0f, 180.0f, false, this.a);
        canvas.drawArc(rectF, 180.0f, this.s, false, this.b);
        RectF rectF2 = new RectF();
        rectF2.left = r11 + iDip2px;
        rectF2.top = iDip2px2 + iDip2px;
        rectF2.right = r12 - iDip2px;
        rectF2.bottom = r1 - iDip2px;
        canvas.drawArc(rectF2, 180.0f, 180.0f, false, this.c);
        canvas.drawArc(rectF2, 180.0f, this.t, false, this.d);
        RectF rectF3 = new RectF();
        int i = iDip2px * 2;
        rectF3.left = r11 + i;
        rectF3.top = iDip2px2 + i;
        rectF3.right = r12 - i;
        rectF3.bottom = r1 - i;
        canvas.drawArc(rectF3, 180.0f, 180.0f, false, this.e);
        canvas.drawArc(rectF3, 180.0f, this.u, false, this.f);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void refreshView(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i <= 0 || i2 <= 0 || i != this.g || i2 != this.h) {
            this.g = i;
            this.h = i2;
            this.i = i3;
            this.k = BDLocation.TypeCoarseLocation;
            int i7 = i / BDLocation.TypeCoarseLocation;
            this.w = i7;
            if (i7 <= 1) {
                this.w = 1;
            }
            this.l = 0;
            float f = (i * 180) / i4;
            this.p = f;
            float f2 = (i2 * 180) / i5;
            this.q = f2;
            float f3 = (i3 * 180) / i6;
            this.r = f3;
            int i8 = this.w;
            this.m = f / i8;
            this.n = f2 / i8;
            this.o = f3 / i8;
            this.s = 0.0f;
            this.t = 0.0f;
            this.u = 0.0f;
            refreshDraw();
        }
    }

    public YProgressCircle(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = 0;
        this.j = context;
        initView();
    }
}
