package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QTemperatureLineChartView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QTemperatureLineHomeChartView extends View {
    public Paint A;
    public Map B;
    public QTemperatureLineChartView.TemperatureDataBean C;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Path e;
    public Path f;
    public Path g;
    public int h;
    public int i;
    public TemperatureDataBean j;
    public int[] k;
    public List l;
    public List m;
    public List n;
    public int o;
    public float[] p;
    public int[] q;
    public int[] r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public Context z;

    public QTemperatureLineHomeChartView(Context context) {
        super(context);
        this.h = 1440;
        this.i = 42;
        this.k = new int[48];
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = 80;
        this.p = new float[]{0.1f, 0.1f, 2.0f};
        this.q = new int[0];
        this.r = new int[0];
        this.w = 50;
        this.x = 185;
        this.y = 30;
        this.B = new ArrayMap();
        this.z = context;
        init(context, null);
    }

    private void filterData(List<TemperatureDataBean> list) {
        for (int i = 0; i < 48; i++) {
            this.l.add(Integer.valueOf(i * 30));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            TemperatureDataBean temperatureDataBean = list.get(i2);
            this.l.add(Integer.valueOf(temperatureDataBean.getMin()));
            int min = temperatureDataBean.getMin();
            int i3 = this.u;
            int i4 = this.o;
            temperatureDataBean.c = ((min * (i3 - (i4 * 2))) / this.h) + i4;
            temperatureDataBean.d = (this.x - this.w) - (((temperatureDataBean.getValue() - 15.0f) * (this.x - this.w)) / 30.0f);
            if (i2 <= 0) {
                temperatureDataBean.setBegin(true);
            } else if (list.get(i2).getMin() - list.get(i2 - 1).getMin() > 30) {
                temperatureDataBean.setBegin(true);
            }
            this.B.put(temperatureDataBean.getMin() + "", temperatureDataBean);
        }
        this.k = new int[this.l.size()];
        for (int i5 = 0; i5 < this.l.size(); i5++) {
            this.k[i5] = ((Integer) this.l.get(i5)).intValue();
        }
        for (int i6 = 0; i6 < this.n.size(); i6++) {
            TemperatureDataBean temperatureDataBean2 = (TemperatureDataBean) this.n.get(i6);
            if (temperatureDataBean2.b >= 20.0f && temperatureDataBean2.b <= 45.0f) {
                if (temperatureDataBean2.e) {
                    this.j = temperatureDataBean2;
                    this.e.moveTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.f.moveTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.e.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.f.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                } else {
                    this.e.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.f.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    if ((i6 < this.n.size() - 1 && ((TemperatureDataBean) this.n.get(i6 + 1)).isBegin()) || i6 == this.n.size() - 1) {
                        this.f.lineTo(temperatureDataBean2.c, this.v - this.w);
                        this.f.lineTo(this.j.c, this.v - this.w);
                        this.f.lineTo(this.j.c, temperatureDataBean2.d);
                        this.f.close();
                    }
                }
            }
        }
        int i7 = this.x;
        int i8 = this.w;
        int i9 = (i7 - i8) / 30;
        int i10 = ((i7 - i8) * 5) / 30;
        int i11 = ((i7 - i8) * 10) / 30;
        int i12 = ((i7 - i8) * 15) / 30;
        int i13 = ((i7 - i8) * 20) / 30;
        int i14 = ((i7 - i8) * 25) / 30;
        float f = ((i7 - i8) * 30) / 30;
        this.g.moveTo(this.o, f);
        this.g.lineTo(this.u - this.o, f);
        float f2 = i14;
        this.g.moveTo(this.o, f2);
        this.g.lineTo(this.u - this.o, f2);
        float f3 = i13;
        this.g.moveTo(this.o, f3);
        this.g.lineTo(this.u - this.o, f3);
        float f4 = i12;
        this.g.moveTo(this.o, f4);
        this.g.lineTo(this.u - this.o, f4);
        float f5 = i11;
        this.g.moveTo(this.o, f5);
        this.g.lineTo(this.u - this.o, f5);
        float f6 = i10;
        this.g.moveTo(this.o, f6);
        this.g.lineTo(this.u - this.o, f6);
        float f7 = i9;
        this.g.moveTo(this.o, f7);
        this.g.lineTo(this.u - this.o, f7);
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.q = new int[]{ContextCompat.getColor(context, R.color.q_view_temperature_1), ContextCompat.getColor(context, R.color.q_view_temperature_1), ContextCompat.getColor(context, R.color.q_view_temperature_3)};
        this.r = new int[]{ContextCompat.getColor(context, R.color.q_view_temperature_3), ContextCompat.getColor(context, R.color.q_view_temperature_2), ContextCompat.getColor(context, R.color.q_view_temperature_3)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        this.a.setStrokeJoin(Paint.Join.ROUND);
        this.a.setPathEffect(new CornerPathEffect(10.0f));
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_2));
        this.a.setStrokeWidth(dp2px(context, 0.5f));
        Paint paint2 = new Paint();
        this.b = paint2;
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        this.b.setAntiAlias(true);
        this.b.setPathEffect(new CornerPathEffect(10.0f));
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setAntiAlias(true);
        this.c.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_4));
        this.c.setStrokeWidth(dp2px(context, 0.05f));
        this.c.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.c.setStyle(style);
        Paint paint4 = new Paint();
        this.A = paint4;
        paint4.setAntiAlias(true);
        this.A.setStyle(style2);
        this.A.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_6));
        this.A.setStrokeWidth(2.0f);
        this.A.setTextSize(dp2px(context, 10.0f));
        Paint paint5 = new Paint();
        this.d = paint5;
        paint5.setAntiAlias(true);
        this.d.setStyle(style2);
        this.d.setStrokeCap(Paint.Cap.ROUND);
        this.e = new Path();
        this.f = new Path();
        this.g = new Path();
        this.x = (int) dp2px(context, 185.0f);
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    public float getTextHeight(Paint paint, String str) {
        paint.getTextBounds(str, 0, str.length(), new Rect());
        return r0.height();
    }

    public float getTextWidth(Paint paint, String str) {
        float fCeil = 0.0f;
        if (str != null && str.length() > 0) {
            int length = str.length();
            paint.getTextWidths(str, new float[length]);
            for (int i = 0; i < length; i++) {
                fCeil += (float) Math.ceil(r2[i]);
            }
        }
        return fCeil;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.u;
        this.b.setShader(new LinearGradient(i, 0.0f, i, this.v - this.w, this.q, this.p, Shader.TileMode.CLAMP));
        if (this.n.size() > 1) {
            canvas.drawPath(this.f, this.b);
            canvas.drawPath(this.e, this.a);
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            TemperatureDataBean temperatureDataBean = (TemperatureDataBean) this.n.get(i2);
            if (temperatureDataBean.isBegin()) {
                canvas.drawCircle(temperatureDataBean.c, temperatureDataBean.d, dp2px(this.z, 0.5f), this.a);
            }
        }
        canvas.drawPath(this.g, this.c);
        this.A.setTextSize(dp2px(this.z, 10.0f));
        int i3 = this.x;
        int i4 = this.w;
        int i5 = (i3 - i4) / 30;
        int i6 = ((i3 - i4) * 5) / 30;
        int i7 = ((i3 - i4) * 10) / 30;
        int i8 = ((i3 - i4) * 15) / 30;
        int i9 = ((i3 - i4) * 20) / 30;
        int i10 = ((i3 - i4) * 25) / 30;
        int i11 = ((i3 - i4) * 30) / 30;
        if (this.s) {
            canvas.drawText("59", this.u - getTextWidth(this.A, "00000"), i11 + (getTextHeight(this.A, "00") / 2.0f), this.A);
            canvas.drawText("68", this.u - getTextWidth(this.A, "00000"), i10 + (getTextHeight(this.A, "00") / 2.0f), this.A);
            canvas.drawText("77", this.u - getTextWidth(this.A, "00000"), i9 + (getTextHeight(this.A, "00") / 2.0f), this.A);
            canvas.drawText("86", this.u - getTextWidth(this.A, "00000"), i8 + (getTextHeight(this.A, "00") / 2.0f), this.A);
            canvas.drawText("95", this.u - getTextWidth(this.A, "00000"), i7 + (getTextHeight(this.A, "00") / 2.0f), this.A);
            canvas.drawText("104", this.u - getTextWidth(this.A, "00000"), i6 + (getTextHeight(this.A, "00") / 2.0f), this.A);
            canvas.drawText("113", this.u - getTextWidth(this.A, "00000"), i5 + (getTextHeight(this.A, "00") / 2.0f), this.A);
            return;
        }
        canvas.drawText("15", this.u - getTextWidth(this.A, "0000"), i11 + (getTextHeight(this.A, "00") / 2.0f), this.A);
        canvas.drawText("20", this.u - getTextWidth(this.A, "0000"), i10 + (getTextHeight(this.A, "00") / 2.0f), this.A);
        canvas.drawText("25", this.u - getTextWidth(this.A, "0000"), i9 + (getTextHeight(this.A, "00") / 2.0f), this.A);
        canvas.drawText("30", this.u - getTextWidth(this.A, "0000"), i8 + (getTextHeight(this.A, "00") / 2.0f), this.A);
        canvas.drawText("35", this.u - getTextWidth(this.A, "0000"), i7 + (getTextHeight(this.A, "00") / 2.0f), this.A);
        canvas.drawText("40", this.u - getTextWidth(this.A, "0000"), i6 + (getTextHeight(this.A, "00") / 2.0f), this.A);
        canvas.drawText("45", this.u - getTextWidth(this.A, "0000"), i5 + (getTextHeight(this.A, "00") / 2.0f), this.A);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.u = getMySize(this.y, i);
        if (getLayoutParams().height == -2) {
            this.v = this.y;
        } else {
            this.v = getMySize(this.y, i2);
        }
        setMeasuredDimension(this.u, this.v);
        this.y = (int) dp2px(this.z, 200.0f);
        filterData(this.n);
        postInvalidate();
    }

    public float px2dp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void setData(List<TemperatureDataBean> list, boolean z) {
        this.t = this.t;
        this.s = z;
        this.n = list;
        this.C = null;
        this.e.reset();
        this.l.clear();
        this.f.reset();
        this.B.clear();
        if (this.u > 0) {
            filterData(list);
        }
        postInvalidate();
    }

    public static class TemperatureDataBean {
        public int a;
        public float b;
        public float c;
        public float d;
        public boolean e;
        public long f;

        public TemperatureDataBean(int i, float f, boolean z) {
            this.a = i;
            this.b = f;
            this.e = z;
        }

        public int getMin() {
            return this.a;
        }

        public long getUnixTime() {
            return this.f;
        }

        public float getValue() {
            return this.b;
        }

        public float getX() {
            return this.c;
        }

        public float getY() {
            return this.d;
        }

        public boolean isBegin() {
            return this.e;
        }

        public void setBegin(boolean z) {
            this.e = z;
        }

        public void setMin(int i) {
            this.a = i;
        }

        public void setUnixTime(long j) {
            this.f = j;
        }

        public void setValue(float f) {
            this.b = f;
        }

        public void setX(int i) {
            this.c = i;
        }

        public void setY(int i) {
            this.d = i;
        }

        public TemperatureDataBean(int i, float f, boolean z, long j) {
            this.a = i;
            this.b = f;
            this.e = z;
            this.f = j;
        }
    }

    public QTemperatureLineHomeChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = 1440;
        this.i = 42;
        this.k = new int[48];
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = 80;
        this.p = new float[]{0.1f, 0.1f, 2.0f};
        this.q = new int[0];
        this.r = new int[0];
        this.w = 50;
        this.x = 185;
        this.y = 30;
        this.B = new ArrayMap();
        this.z = context;
        init(context, attributeSet);
    }

    public QTemperatureLineHomeChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = 1440;
        this.i = 42;
        this.k = new int[48];
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = 80;
        this.p = new float[]{0.1f, 0.1f, 2.0f};
        this.q = new int[0];
        this.r = new int[0];
        this.w = 50;
        this.x = 185;
        this.y = 30;
        this.B = new ArrayMap();
        this.z = context;
        init(context, attributeSet);
    }

    public QTemperatureLineHomeChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.h = 1440;
        this.i = 42;
        this.k = new int[48];
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = 80;
        this.p = new float[]{0.1f, 0.1f, 2.0f};
        this.q = new int[0];
        this.r = new int[0];
        this.w = 50;
        this.x = 185;
        this.y = 30;
        this.B = new ArrayMap();
        this.z = context;
        init(context, attributeSet);
    }
}
