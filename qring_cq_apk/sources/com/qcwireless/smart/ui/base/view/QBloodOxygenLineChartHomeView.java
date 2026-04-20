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
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QBloodOxygenLineChartHomeView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Path g;
    public Path h;
    public int[] i;
    public List j;
    public int k;
    public int[] l;
    public int[] m;
    public int[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Context t;
    public boolean u;
    public int v;
    public Map w;

    public interface OnSelectedListener {
        void onSelected(DataBean dataBean);
    }

    public QBloodOxygenLineChartHomeView(Context context) {
        super(context);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = new int[0];
        this.m = new int[0];
        this.n = new int[0];
        this.q = 40;
        this.r = 20;
        this.s = 185;
        this.u = false;
        this.v = 40;
        this.w = new ArrayMap();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.t = context;
        for (int i = 0; i < 24; i++) {
            this.i[i] = i * 3600;
        }
        this.l = new int[]{ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2)};
        this.n = new int[]{ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2)};
        this.m = new int[]{ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        this.a.setStrokeJoin(Paint.Join.ROUND);
        this.a.setPathEffect(new CornerPathEffect(30.0f));
        this.a.setColor(ContextCompat.getColor(context, R.color.blood_oxygen_text_2));
        this.a.setStrokeWidth(DpUtils.dp2px(context, 0.5f));
        Paint paint2 = new Paint();
        this.b = paint2;
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        this.b.setAntiAlias(true);
        this.b.setPathEffect(new CornerPathEffect(30.0f));
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setAntiAlias(true);
        this.c.setColor(ContextCompat.getColor(context, R.color.q_view_blood_oxygen_10));
        this.c.setStrokeWidth(DpUtils.dp2px(context, 0.05f));
        this.c.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.c.setStyle(style);
        Paint paint4 = new Paint();
        this.d = paint4;
        paint4.setAntiAlias(true);
        this.d.setStyle(style2);
        Paint paint5 = this.d;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint5.setStrokeCap(cap);
        this.h = new Path();
        this.g = new Path();
        Paint paint6 = new Paint();
        this.e = paint6;
        paint6.setAntiAlias(true);
        this.e.setStyle(style2);
        this.e.setStyle(style);
        this.e.setStrokeWidth(2.0f);
        Paint paint7 = new Paint();
        this.f = paint7;
        paint7.setAntiAlias(true);
        this.f.setStyle(style2);
        this.f.setColor(ContextCompat.getColor(context, R.color.q_view_blood_oxygen_10));
        this.f.setStrokeWidth(2.0f);
        this.f.setTextSize(dp2px(context, 10.0f));
        this.s = (int) DpUtils.dp2px(context, 200.0f);
        this.q = (int) DpUtils.dp2px(context, 40.0f);
        this.r = (int) DpUtils.dp2px(context, 20.0f);
        this.e.setStrokeCap(cap);
        int i2 = this.o;
        this.e.setShader(new LinearGradient(i2, this.s - this.q, i2, 90.0f, this.n, (float[]) null, Shader.TileMode.CLAMP));
        this.e.setStrokeWidth(DpUtils.dp2px(context, 3.0f));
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
        if (this.j.size() > 0) {
            canvas.drawPath(this.h, this.e);
        }
        float f = (this.s - this.q) - this.r;
        canvas.drawText("80", this.o - getTextWidth(this.f, "00"), (this.s - this.q) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawText("85", this.o - getTextWidth(this.f, "00"), ((this.s - this.q) - (0.25f * f)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawText("90", this.o - getTextWidth(this.f, "00"), ((this.s - this.q) - (0.5f * f)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawText("95", this.o - getTextWidth(this.f, "00"), ((this.s - this.q) - (0.75f * f)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawText("100", this.o - getTextWidth(this.f, "000"), ((this.s - this.q) - f) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawPath(this.g, this.c);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.o = getMySize(200, i);
        if (getLayoutParams().height == -2) {
            this.p = (int) DpUtils.dp2px(this.t, 60.0f);
        } else {
            this.p = getMySize(200, i2);
        }
        if (this.j.size() > 0) {
            setData(this.j);
        }
        setMeasuredDimension(this.o, this.p);
        postInvalidate();
    }

    public void setData(List<DataBean> list) {
        this.j = list;
        this.w.clear();
        this.h.reset();
        if (this.o > 0) {
            for (DataBean dataBean : list) {
                this.w.put(dataBean.a + "", dataBean);
                if (dataBean.getMinValue() > 0 && dataBean.getMaxValue() > 0 && dataBean.getMinValue() >= 51 && dataBean.getMaxValue() >= 51) {
                    float minValue = dataBean.getMinValue();
                    float maxValue = dataBean.getMaxValue();
                    float f = (this.s - this.q) - this.r;
                    float f2 = minValue <= 80.0f ? r3 - r4 : minValue <= 100.0f ? (r3 - r4) - (((minValue - 80.0f) / 20.0f) * f) : (r3 - r4) - f;
                    float f3 = maxValue <= 80.0f ? r3 - r4 : maxValue <= 100.0f ? (r3 - r4) - (((maxValue - 80.0f) / 20.0f) * f) : (r3 - r4) - f;
                    int seconds = dataBean.getSeconds();
                    int i = this.o;
                    int i2 = this.v;
                    float f4 = ((seconds * (i - (i2 * 2))) / 86400) + i2;
                    if (this.u) {
                        this.h.moveTo(f4, f2);
                    } else {
                        this.h.moveTo(f4, this.s - this.q);
                    }
                    this.h.lineTo(f4, f3);
                }
            }
        } else {
            XLog.i("width=0");
        }
        float f5 = (this.s - this.q) - this.r;
        this.g.moveTo(this.k, r11 - r0);
        this.g.lineTo((this.o - this.k) - getTextWidth(this.f, "00"), this.s - this.q);
        float f6 = 0.25f * f5;
        this.g.moveTo(this.k, (this.s - this.q) - f6);
        this.g.lineTo((this.o - this.k) - getTextWidth(this.f, "00"), (this.s - this.q) - f6);
        float f7 = 0.5f * f5;
        this.g.moveTo(this.k, (this.s - this.q) - f7);
        this.g.lineTo((this.o - this.k) - getTextWidth(this.f, "00"), (this.s - this.q) - f7);
        float f8 = 0.75f * f5;
        this.g.moveTo(this.k, (this.s - this.q) - f8);
        this.g.lineTo((this.o - this.k) - getTextWidth(this.f, "00"), (this.s - this.q) - f8);
        this.g.moveTo(this.k, (this.s - this.q) - f5);
        this.g.lineTo((this.o - this.k) - getTextWidth(this.f, "00"), (this.s - this.q) - f5);
        postInvalidate();
    }

    public static class DataBean {
        public int a;
        public int b;
        public int c;
        public int d;

        public DataBean(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public int getMaxValue() {
            return this.c;
        }

        public int getMinValue() {
            return this.b;
        }

        public int getSeconds() {
            return this.a;
        }

        public int getUnixTime() {
            return this.d;
        }

        public void setMaxValue(int i) {
            this.c = i;
        }

        public void setMinValue(int i) {
            this.b = i;
        }

        public void setSeconds(int i) {
            this.a = i;
        }

        public void setUnixTime(int i) {
            this.d = i;
        }

        public DataBean(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    public QBloodOxygenLineChartHomeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = new int[0];
        this.m = new int[0];
        this.n = new int[0];
        this.q = 40;
        this.r = 20;
        this.s = 185;
        this.u = false;
        this.v = 40;
        this.w = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodOxygenLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = new int[0];
        this.m = new int[0];
        this.n = new int[0];
        this.q = 40;
        this.r = 20;
        this.s = 185;
        this.u = false;
        this.v = 40;
        this.w = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodOxygenLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = new int[0];
        this.m = new int[0];
        this.n = new int[0];
        this.q = 40;
        this.r = 20;
        this.s = 185;
        this.u = false;
        this.v = 40;
        this.w = new ArrayMap();
        init(context, attributeSet);
    }
}
