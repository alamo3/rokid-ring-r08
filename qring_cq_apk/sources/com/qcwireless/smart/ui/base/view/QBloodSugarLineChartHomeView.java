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
public class QBloodSugarLineChartHomeView extends View {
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
    public Map u;

    public interface OnSelectedListener {
        void onSelected(DataBean dataBean);
    }

    public QBloodSugarLineChartHomeView(Context context) {
        super(context);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 25;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 50;
        this.s = 185;
        this.u = new ArrayMap();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.t = context;
        for (int i = 0; i < 24; i++) {
            this.i[i] = i * 3600;
        }
        this.m = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_sugar_7), ContextCompat.getColor(context, R.color.q_view_blood_sugar_7), ContextCompat.getColor(context, R.color.q_view_blood_sugar_7)};
        this.n = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_sugar_7), ContextCompat.getColor(context, R.color.q_view_blood_sugar_7), ContextCompat.getColor(context, R.color.q_view_blood_sugar_7)};
        this.o = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_sugar_7), ContextCompat.getColor(context, R.color.q_view_blood_sugar_7), ContextCompat.getColor(context, R.color.q_view_blood_sugar_7)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        this.a.setStrokeJoin(Paint.Join.ROUND);
        this.a.setPathEffect(new CornerPathEffect(30.0f));
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_blood_sugar_7));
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
        this.c.setColor(ContextCompat.getColor(context, R.color.q_view_blood_sugar_8));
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
        this.f.setColor(SkinCompatResources.getColor(context, R.color.q_view_blood_sugar_8));
        this.f.setStrokeWidth(2.0f);
        this.f.setTextSize(dp2px(context, 10.0f));
        this.h = new Path();
        this.g = new Path();
        Paint paint7 = new Paint();
        this.e = paint7;
        paint7.setAntiAlias(true);
        this.e.setStyle(style2);
        this.e.setStyle(style);
        this.e.setStrokeWidth(2.0f);
        this.s = (int) DpUtils.dp2px(context, 185.0f);
        this.r = (int) DpUtils.dp2px(context, 10.0f);
        this.e.setStrokeCap(cap);
        int i2 = this.p;
        this.e.setShader(new LinearGradient(i2, this.s - this.r, i2, 90.0f, this.o, (float[]) null, Shader.TileMode.CLAMP));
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
        canvas.drawPath(this.g, this.c);
        this.f.setTextSize(dp2px(this.t, 10.0f));
        canvas.drawText("0", this.p - getTextWidth(this.f, "00"), (this.s - this.r) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        float textWidth = this.p - getTextWidth(this.f, "00");
        int i = this.s;
        int i2 = this.r;
        canvas.drawText("5", textWidth, ((i - i2) - (((this.q - i2) * 5) / this.l)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        float textWidth2 = this.p - getTextWidth(this.f, "000");
        int i3 = this.s;
        int i4 = this.r;
        canvas.drawText("10", textWidth2, ((i3 - i4) - (((this.q - i4) * 10) / this.l)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        float textWidth3 = this.p - getTextWidth(this.f, "000");
        int i5 = this.s;
        int i6 = this.r;
        canvas.drawText("15", textWidth3, ((i5 - i6) - (((this.q - i6) * 15) / this.l)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        float textWidth4 = this.p - getTextWidth(this.f, "000");
        int i7 = this.s;
        int i8 = this.r;
        canvas.drawText("20", textWidth4, ((i7 - i8) - (((this.q - i8) * 20) / this.l)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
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
        setMeasuredDimension(this.p, this.q);
        postInvalidate();
    }

    public void setData(List<DataBean> list) {
        this.j = list;
        this.u.clear();
        this.h.reset();
        if (this.p > 0) {
            for (DataBean dataBean : list) {
                this.u.put(dataBean.a + "", dataBean);
                if (dataBean.getMinValue() > 0.0f && dataBean.getMaxValue() > 0.0f) {
                    Path path = this.h;
                    int seconds = dataBean.getSeconds();
                    int i = this.p;
                    int i2 = this.k;
                    path.moveTo(((seconds * (i - (i2 * 2))) / 86400) + i2, (this.s - this.r) - ((dataBean.getMinValue() * (this.q - this.r)) / 25.0f));
                    Path path2 = this.h;
                    int seconds2 = dataBean.getSeconds();
                    int i3 = this.p;
                    int i4 = this.k;
                    path2.lineTo(((seconds2 * (i3 - (i4 * 2))) / 86400) + i4, (this.s - this.r) - ((dataBean.getMaxValue() * (this.q - this.r)) / 25.0f));
                }
            }
        } else {
            XLog.i("width=0");
        }
        this.g.moveTo(this.k, this.s - this.r);
        this.g.lineTo((this.p - this.k) - getTextWidth(this.f, "00"), this.s - this.r);
        Path path3 = this.g;
        float f = this.k;
        int i5 = this.s;
        int i6 = this.r;
        path3.moveTo(f, (i5 - i6) - (((this.q - i6) * 5) / this.l));
        Path path4 = this.g;
        float textWidth = (this.p - this.k) - getTextWidth(this.f, "00");
        int i7 = this.s;
        int i8 = this.r;
        path4.lineTo(textWidth, (i7 - i8) - (((this.q - i8) * 5) / this.l));
        Path path5 = this.g;
        float f2 = this.k;
        int i9 = this.s;
        int i10 = this.r;
        path5.moveTo(f2, (i9 - i10) - (((this.q - i10) * 10) / this.l));
        Path path6 = this.g;
        float textWidth2 = (this.p - this.k) - getTextWidth(this.f, "00");
        int i11 = this.s;
        int i12 = this.r;
        path6.lineTo(textWidth2, (i11 - i12) - (((this.q - i12) * 10) / this.l));
        Path path7 = this.g;
        float f3 = this.k;
        int i13 = this.s;
        int i14 = this.r;
        path7.moveTo(f3, (i13 - i14) - (((this.q - i14) * 15) / this.l));
        Path path8 = this.g;
        float textWidth3 = (this.p - this.k) - getTextWidth(this.f, "00");
        int i15 = this.s;
        int i16 = this.r;
        path8.lineTo(textWidth3, (i15 - i16) - (((this.q - i16) * 15) / this.l));
        Path path9 = this.g;
        float f4 = this.k;
        int i17 = this.s;
        int i18 = this.r;
        path9.moveTo(f4, (i17 - i18) - (((this.q - i18) * 20) / this.l));
        Path path10 = this.g;
        float textWidth4 = (this.p - this.k) - getTextWidth(this.f, "00");
        int i19 = this.s;
        int i20 = this.r;
        path10.lineTo(textWidth4, (i19 - i20) - (((this.q - i20) * 20) / this.l));
        postInvalidate();
    }

    public static class DataBean {
        public int a;
        public float b;
        public float c;
        public int d;

        public DataBean(int i, float f, float f2) {
            this.a = i;
            this.b = f;
            this.c = f2;
        }

        public float getMaxValue() {
            return this.c;
        }

        public float getMinValue() {
            return this.b;
        }

        public int getSeconds() {
            return this.a;
        }

        public int getUnixTime() {
            return this.d;
        }

        public void setMaxValue(float f) {
            this.c = f;
        }

        public void setMinValue(float f) {
            this.b = f;
        }

        public void setSeconds(int i) {
            this.a = i;
        }

        public void setUnixTime(int i) {
            this.d = i;
        }

        public DataBean(int i, float f, float f2, int i2) {
            this.a = i;
            this.b = f;
            this.c = f2;
            this.d = i2;
        }
    }

    public QBloodSugarLineChartHomeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 25;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 50;
        this.s = 185;
        this.u = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodSugarLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 25;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 50;
        this.s = 185;
        this.u = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodSugarLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 30;
        this.l = 25;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 50;
        this.s = 185;
        this.u = new ArrayMap();
        init(context, attributeSet);
    }
}
