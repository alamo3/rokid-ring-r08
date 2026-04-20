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
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QMuslimHomeBarChart extends View {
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
    public int l;
    public int[] m;
    public int[] n;
    public int[] o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Context t;
    public List u;
    public int v;
    public Map w;

    public static class DataBean {
        public int a;
        public int b;
        public int c;

        public DataBean(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public int getSeconds() {
            return this.a;
        }

        public int getUnixTime() {
            return this.c;
        }

        public int getValue() {
            return this.b;
        }

        public void setSeconds(int i) {
            this.a = i;
        }

        public void setUnixTime(int i) {
            this.c = i;
        }

        public void setValue(int i) {
            this.b = i;
        }
    }

    public class XTextChange {
        public int a;
        public int b;
        public String c;
        public float d;
        public float e;

        public XTextChange() {
        }

        public String getLabel() {
            return this.c;
        }

        public int getMax() {
            return this.b;
        }

        public int getMin() {
            return this.a;
        }

        public float getX() {
            return this.d;
        }

        public float getY() {
            return this.e;
        }

        public void setLabel(String str) {
            this.c = str;
        }

        public void setMax(int i) {
            this.b = i;
        }

        public void setMin(int i) {
            this.a = i;
        }

        public void setX(float f) {
            this.d = f;
        }

        public void setY(float f) {
            this.e = f;
        }
    }

    public QMuslimHomeBarChart(Context context) {
        super(context);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 500;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 30;
        this.s = 185;
        this.u = new ArrayList();
        this.v = 12;
        this.w = new ArrayMap();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.t = context;
        for (int i = 0; i < 24; i++) {
            this.i[i] = i * 3600;
        }
        this.v = (int) dp2px(context, 12.0f);
        this.m = new int[]{ContextCompat.getColor(context, R.color.q_view_muslim_1), ContextCompat.getColor(context, R.color.q_view_muslim_1), ContextCompat.getColor(context, R.color.q_view_muslim_1)};
        this.n = new int[]{ContextCompat.getColor(context, R.color.q_view_muslim_1), ContextCompat.getColor(context, R.color.q_view_muslim_1), ContextCompat.getColor(context, R.color.q_view_muslim_1)};
        this.o = new int[]{ContextCompat.getColor(context, R.color.q_view_muslim_1), ContextCompat.getColor(context, R.color.q_view_muslim_1), ContextCompat.getColor(context, R.color.q_view_muslim_1)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        this.a.setStrokeJoin(Paint.Join.ROUND);
        this.a.setPathEffect(new CornerPathEffect(30.0f));
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_muslim_1));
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
        this.c.setColor(ContextCompat.getColor(context, R.color.q_view_muslim_1));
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
        Paint paint6 = new Paint();
        this.f = paint6;
        paint6.setAntiAlias(true);
        this.f.setStyle(style2);
        this.f.setColor(SkinCompatResources.getColor(context, R.color.q_view_muslim_1));
        this.f.setStrokeWidth(2.0f);
        this.f.setTextSize(dp2px(context, 10.0f));
        this.h = new Path();
        this.g = new Path();
        Paint paint7 = new Paint();
        this.e = paint7;
        paint7.setAntiAlias(true);
        this.e.setStyle(style2);
        this.e.setStyle(style);
        this.s = (int) DpUtils.dp2px(context, 185.0f);
        this.r = (int) DpUtils.dp2px(context, 20.0f);
        this.e.setStrokeCap(cap);
        int i2 = this.p;
        this.e.setShader(new LinearGradient(i2, this.s - this.r, i2, 90.0f, this.o, (float[]) null, Shader.TileMode.CLAMP));
        this.e.setStrokeWidth(DpUtils.dp2px(context, 4.0f));
    }

    private void initXLabels() {
        this.u.clear();
        int i = (this.p - (this.k * 2)) / 8;
        XTextChange xTextChange = new XTextChange();
        xTextChange.setLabel("0");
        xTextChange.setX(this.k);
        xTextChange.setY(this.s - (this.v / 2));
        xTextChange.setMin(1);
        xTextChange.setMax(this.k + i);
        this.u.add(xTextChange);
        XTextChange xTextChange2 = new XTextChange();
        xTextChange2.setLabel("6");
        int i2 = i * 2;
        xTextChange2.setX((this.k + i2) - (getTextWidth(this.f, "00:00") / 2.0f));
        xTextChange2.setY(this.s - (this.v / 2));
        xTextChange2.setMin(this.k + i);
        int i3 = i * 3;
        xTextChange2.setMax(this.k + i3);
        this.u.add(xTextChange2);
        XTextChange xTextChange3 = new XTextChange();
        xTextChange3.setLabel("12");
        int i4 = i * 4;
        xTextChange3.setX((this.k + i4) - (getTextWidth(this.f, "00:00") / 2.0f));
        xTextChange3.setY(this.s - (this.v / 2));
        xTextChange3.setMin(this.k + i3);
        int i5 = i * 5;
        xTextChange3.setMax(this.k + i5);
        this.u.add(xTextChange3);
        XTextChange xTextChange4 = new XTextChange();
        xTextChange4.setLabel("18");
        int i6 = i * 6;
        xTextChange4.setX((this.k + i6) - (getTextWidth(this.f, "00:00") / 2.0f));
        xTextChange4.setY(this.s - (this.v / 2));
        xTextChange4.setMin(this.k + i5);
        int i7 = i * 7;
        xTextChange4.setMax(this.k + i7);
        this.u.add(xTextChange4);
        XTextChange xTextChange5 = new XTextChange();
        xTextChange5.setLabel("0");
        int i8 = i * 8;
        xTextChange5.setX((this.k + i8) - (getTextWidth(this.f, "00:00") / 2.0f));
        xTextChange5.setY(this.s - (this.v / 2));
        xTextChange5.setMin(this.k + i7);
        xTextChange5.setMax(this.k + (i * 9));
        this.u.add(xTextChange5);
        this.g.reset();
        this.g.moveTo(this.k, 0.0f);
        this.g.lineTo(this.k, this.s - this.r);
        this.g.moveTo((this.k + i2) - (getTextWidth(this.f, "0") / 2.0f), 0.0f);
        this.g.lineTo((this.k + i2) - (getTextWidth(this.f, "0") / 2.0f), this.s - this.r);
        this.g.moveTo((this.k + i4) - (getTextWidth(this.f, "0") / 2.0f), 0.0f);
        this.g.lineTo((this.k + i4) - (getTextWidth(this.f, "0") / 2.0f), this.s - this.r);
        this.g.moveTo((this.k + i6) - (getTextWidth(this.f, "0") / 2.0f), 0.0f);
        this.g.lineTo((this.k + i6) - (getTextWidth(this.f, "0") / 2.0f), this.s - this.r);
        this.g.moveTo((this.k + i8) - (getTextWidth(this.f, "0000") / 2.0f), 0.0f);
        this.g.lineTo((this.k + i8) - (getTextWidth(this.f, "0000") / 2.0f), this.s - this.r);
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
        this.f.setTextSize(dp2px(this.t, 10.0f));
        for (XTextChange xTextChange : this.u) {
            canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.f);
        }
        if (this.j.size() > 0) {
            canvas.drawPath(this.h, this.e);
        }
        canvas.drawPath(this.g, this.c);
        this.f.setTextSize(dp2px(this.t, 6.0f));
        int i = this.l / 4;
        canvas.drawText("0", this.p - this.k, (this.s - this.r) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        float textWidth = (this.p - this.k) - getTextWidth(this.f, "00");
        int i2 = this.s;
        int i3 = this.r;
        canvas.drawText(i + "", textWidth, ((i2 - i3) - (((i2 - i3) * i) / this.l)) + getTextHeight(this.f, "0"), this.f);
        StringBuilder sb = new StringBuilder();
        sb.append(i * 2);
        sb.append("");
        String string = sb.toString();
        float textWidth2 = (this.p - this.k) - getTextWidth(this.f, "00");
        int i4 = this.s;
        int i5 = this.r;
        canvas.drawText(string, textWidth2, ((i4 - i5) - ((r3 * (i4 - i5)) / this.l)) + getTextHeight(this.f, "0"), this.f);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i * 3);
        sb2.append("");
        String string2 = sb2.toString();
        float textWidth3 = (this.p - this.k) - getTextWidth(this.f, "00");
        int i6 = this.s;
        int i7 = this.r;
        canvas.drawText(string2, textWidth3, ((i6 - i7) - ((r3 * (i6 - i7)) / this.l)) + getTextHeight(this.f, "0"), this.f);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i * 4);
        sb3.append("");
        String string3 = sb3.toString();
        float textWidth4 = (this.p - this.k) - getTextWidth(this.f, "00");
        int i8 = this.s;
        int i9 = this.r;
        canvas.drawText(string3, textWidth4, ((i8 - i9) - ((r0 * (i8 - i9)) / this.l)) + getTextHeight(this.f, "0"), this.f);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.p = getMySize(200, i);
        if (getLayoutParams().height == -2) {
            this.q = (int) DpUtils.dp2px(this.t, 200.0f);
        } else {
            this.q = getMySize(200, i2);
        }
        if (this.j.size() > 0) {
            setData(this.j);
        }
        initXLabels();
        setMeasuredDimension(this.p, this.q);
        postInvalidate();
    }

    public void setData(List<DataBean> list) {
        this.j = list;
        this.w.clear();
        this.h.reset();
        if (this.p > 0) {
            for (DataBean dataBean : list) {
                this.w.put(dataBean.a + "", dataBean);
                if (dataBean.getValue() > 0) {
                    if (dataBean.getValue() > this.l) {
                        this.l = ((dataBean.getValue() / 100) + 2) * 100;
                    }
                    float value = dataBean.getValue();
                    if (this.l - dataBean.getValue() <= 50) {
                        value = dataBean.getValue() - 50;
                    }
                    Path path = this.h;
                    int seconds = dataBean.getSeconds();
                    int i = this.p;
                    int i2 = this.k;
                    path.moveTo(((seconds * (i - (i2 * 2))) / 86400) + i2, (this.s - this.r) - (0 / this.l));
                    Path path2 = this.h;
                    int seconds2 = dataBean.getSeconds();
                    int i3 = this.p;
                    int i4 = this.k;
                    float f = ((seconds2 * (i3 - (i4 * 2))) / 86400) + i4;
                    int i5 = this.s;
                    int i6 = this.r;
                    path2.lineTo(f, (i5 - i6) - ((value * (this.q - i6)) / this.l));
                }
            }
        } else {
            XLog.i("width=0");
        }
        postInvalidate();
    }

    public QMuslimHomeBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 500;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 30;
        this.s = 185;
        this.u = new ArrayList();
        this.v = 12;
        this.w = new ArrayMap();
        init(context, attributeSet);
    }

    public QMuslimHomeBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 500;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 30;
        this.s = 185;
        this.u = new ArrayList();
        this.v = 12;
        this.w = new ArrayMap();
        init(context, attributeSet);
    }

    public QMuslimHomeBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 500;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 30;
        this.s = 185;
        this.u = new ArrayList();
        this.v = 12;
        this.w = new ArrayMap();
        init(context, attributeSet);
    }
}
