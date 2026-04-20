package com.qcwireless.smart.ui.base.view.healthy;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class PubuProgressCircle extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public int g;
    public int h;
    public int i;
    public int j;
    public Context k;
    public boolean l;
    public int m;
    public int n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public boolean x;
    public int y;
    public boolean z;

    public PubuProgressCircle(Context context) {
        super(context);
        this.l = false;
        this.n = 0;
        this.z = false;
        this.k = context;
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setStrokeWidth(dip2px(getContext(), 10.0f));
        this.a.setAntiAlias(true);
        this.a.setColor(ContextCompat.getColor(this.k, R.color.healthy_circle_bar_step));
        Paint paint2 = this.a;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = this.a;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.b = paint4;
        paint4.setStrokeWidth(dip2px(getContext(), 10.0f));
        this.b.setAntiAlias(true);
        this.b.setColor(ContextCompat.getColor(this.k, R.color.healthy_circle_bar_step_1));
        this.b.setStyle(style);
        this.b.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.c = paint5;
        paint5.setStrokeWidth(dip2px(getContext(), 14.0f));
        this.c.setAntiAlias(true);
        this.c.setColor(ContextCompat.getColor(this.k, R.color.healthy_circle_bar_distance));
        this.c.setStyle(style);
        this.c.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.d = paint6;
        paint6.setStrokeWidth(dip2px(getContext(), 14.0f));
        this.d.setAntiAlias(true);
        this.d.setColor(ContextCompat.getColor(this.k, R.color.healthy_circle_bar_distance_1));
        this.d.setStyle(style);
        this.d.setStrokeCap(cap);
        Paint paint7 = new Paint();
        this.e = paint7;
        paint7.setStrokeWidth(dip2px(getContext(), 14.0f));
        this.e.setAntiAlias(true);
        this.e.setColor(ContextCompat.getColor(this.k, R.color.healthy_circle_bar_calorie));
        this.e.setStyle(style);
        this.e.setStrokeCap(cap);
        Paint paint8 = new Paint();
        this.f = paint8;
        paint8.setStrokeWidth(dip2px(getContext(), 14.0f));
        this.f.setAntiAlias(true);
        this.f.setColor(ContextCompat.getColor(this.k, R.color.healthy_circle_bar_calorie_1));
        this.f.setStyle(style);
        this.f.setStrokeCap(cap);
    }

    private void refreshDraw() {
        this.x = true;
        new Thread(new Runnable() { // from class: com.qcwireless.smart.ui.base.view.healthy.PubuProgressCircle.1
            @Override // java.lang.Runnable
            public void run() {
                float fMin = 1.0f;
                while (PubuProgressCircle.this.n <= PubuProgressCircle.this.y) {
                    try {
                        PubuProgressCircle.this.z = true;
                        Thread.sleep((long) (2000.0f / fMin));
                        PubuProgressCircle.this.n++;
                        PubuProgressCircle.this.u += PubuProgressCircle.this.o * fMin;
                        PubuProgressCircle.this.v += PubuProgressCircle.this.p * fMin;
                        PubuProgressCircle.this.w += PubuProgressCircle.this.q * fMin;
                        if (PubuProgressCircle.this.u >= 180.0f) {
                            PubuProgressCircle.this.u = 180.0f;
                        }
                        if (PubuProgressCircle.this.v >= 180.0f) {
                            PubuProgressCircle.this.v = 180.0f;
                        }
                        if (PubuProgressCircle.this.w >= 180.0f) {
                            PubuProgressCircle.this.w = 180.0f;
                        }
                        fMin = Math.min(2.0f, fMin * 1.1f);
                        PubuProgressCircle.this.postInvalidate();
                        PubuProgressCircle.this.x = false;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                PubuProgressCircle.this.z = false;
                PubuProgressCircle pubuProgressCircle = PubuProgressCircle.this;
                pubuProgressCircle.u = pubuProgressCircle.r;
                PubuProgressCircle pubuProgressCircle2 = PubuProgressCircle.this;
                pubuProgressCircle2.v = pubuProgressCircle2.s;
                PubuProgressCircle pubuProgressCircle3 = PubuProgressCircle.this;
                pubuProgressCircle3.w = pubuProgressCircle3.t;
                if (PubuProgressCircle.this.u >= 180.0f) {
                    PubuProgressCircle.this.u = 180.0f;
                }
                if (PubuProgressCircle.this.v >= 180.0f) {
                    PubuProgressCircle.this.v = 180.0f;
                }
                if (PubuProgressCircle.this.w >= 180.0f) {
                    PubuProgressCircle.this.w = 180.0f;
                }
                PubuProgressCircle.this.postInvalidate();
            }
        }).start();
    }

    public float dip2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public boolean isRefresh() {
        return this.l;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iDip2px = (int) dip2px(this.k, 360.0f);
        dip2px(getContext(), 20.0f);
        int iDip2px2 = (int) dip2px(getContext(), 10.0f);
        RectF rectF = new RectF();
        rectF.left = iDip2px / 6;
        rectF.top = iDip2px2;
        rectF.right = (iDip2px * 5) / 6;
        rectF.bottom = ((iDip2px * 4) / 6) + iDip2px2;
        canvas.drawArc(rectF, 180.0f, 180.0f, false, this.a);
        canvas.drawArc(rectF, 180.0f, this.v, false, this.b);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void refreshView(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        if (i > 0 && i3 > 0 && i3 == this.g && i == this.h && !this.l && i6 == this.j) {
            XLog.i("返回");
            return;
        }
        if (i3 > 0 && (i7 = this.g) > 0 && i3 - i7 < 50 && i6 == this.j) {
            XLog.i("返回1");
            return;
        }
        if (this.z || this.v > 0.0f) {
            XLog.i("正在刷新返回了");
            return;
        }
        this.l = false;
        this.j = i6;
        this.g = i3;
        this.h = i;
        this.i = i2;
        this.m = 80;
        int i8 = i3 / 80;
        this.y = i8;
        if (i8 <= 1) {
            this.y = 1;
        }
        this.n = 0;
        float f = (i3 * 180) / i6;
        this.r = f;
        this.s = (i * 180) / i4;
        float f2 = (i2 * 180) / i5;
        this.t = f2;
        int i9 = this.y;
        this.o = f / i9;
        this.p = f / i9;
        this.q = f2 / i9;
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = 0.0f;
        refreshDraw();
    }

    public void refreshViewGoal(int i, int i2) {
        refreshView(i, 0, 0, i2, 1, 1);
    }

    public void setRefresh(boolean z) {
        this.l = z;
    }

    public PubuProgressCircle(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = false;
        this.n = 0;
        this.z = false;
        this.k = context;
        initView();
    }
}
