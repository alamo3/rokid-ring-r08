package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QCirclePieView extends View {
    public int a;
    public Paint b;
    public Paint c;
    public Paint d;
    public int e;
    public int f;
    public RectF g;
    public RectF h;
    public RectF i;
    public List j;
    public float k;
    public int l;
    public int m;
    public Context n;
    public int o;
    public int p;

    public class CakeValue {
        public int a;
        public double b;
        public int c;
        public int d;
        public int e;

        public CakeValue(int i, double d, int i2, int i3) {
            this.a = i;
            this.b = d;
            this.c = i2;
            this.d = i3;
        }

        public int getColors() {
            return this.c;
        }

        public int getItemType() {
            return this.a;
        }

        public double getItemValue() {
            return this.b;
        }

        public int getLineColors() {
            return this.d;
        }

        public int getSw() {
            return this.e;
        }

        public void setColors(int i) {
            this.c = i;
        }

        public void setItemType(int i) {
            this.a = i;
        }

        public void setItemValue(double d) {
            this.b = d;
        }

        public void setLineColors(int i) {
            this.d = i;
        }

        public void setSw(int i) {
            this.e = i;
        }
    }

    public QCirclePieView(Context context) {
        super(context);
        this.a = 3;
        this.l = 0;
        this.m = 0;
        this.n = context;
        init(context);
    }

    private void init(Context context) {
        int iDp2px = (int) dp2px(context, 18.0f);
        int iDp2px2 = (int) dp2px(context, 50.0f);
        int iDp2px3 = (int) dp2px(context, 50.5f);
        this.e = this.o / 2;
        this.f = this.p / 2;
        RectF rectF = new RectF();
        this.g = rectF;
        int i = this.e;
        rectF.left = i - iDp2px2;
        int i2 = this.f;
        rectF.top = i2 - iDp2px2;
        rectF.right = i + iDp2px2;
        rectF.bottom = i2 + iDp2px2;
        RectF rectF2 = new RectF();
        this.h = rectF2;
        int i3 = this.e;
        rectF2.left = i3 - iDp2px3;
        int i4 = this.f;
        rectF2.top = i4 - iDp2px3;
        rectF2.right = i3 + iDp2px3;
        rectF2.bottom = i4 + iDp2px3;
        RectF rectF3 = new RectF();
        this.i = rectF3;
        RectF rectF4 = this.g;
        float f = iDp2px;
        rectF3.left = rectF4.left + f;
        rectF3.top = rectF4.top + f;
        rectF3.right = rectF4.right - f;
        rectF3.bottom = rectF4.bottom - f;
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.b;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setAntiAlias(true);
        this.c.setStyle(style);
        Paint paint4 = new Paint();
        this.d = paint4;
        paint4.setAntiAlias(true);
        this.d.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(3.0f);
    }

    public void dataHrvInit(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CakeValue(1, iArr[0], ContextCompat.getColor(this.n, R.color.q_view_hrv_5), ContextCompat.getColor(this.n, R.color.q_view_hrv_5)));
        arrayList.add(new CakeValue(2, iArr[1], ContextCompat.getColor(this.n, R.color.q_view_hrv_6), ContextCompat.getColor(this.n, R.color.q_view_hrv_6)));
        arrayList.add(new CakeValue(3, iArr[2], ContextCompat.getColor(this.n, R.color.q_view_hrv_7), ContextCompat.getColor(this.n, R.color.q_view_hrv_7)));
        arrayList.add(new CakeValue(4, iArr[3], ContextCompat.getColor(this.n, R.color.q_view_hrv_8), ContextCompat.getColor(this.n, R.color.q_view_hrv_8)));
        arrayList.add(new CakeValue(5, iArr[4], ContextCompat.getColor(this.n, R.color.q_view_circle_pie_10), ContextCompat.getColor(this.n, R.color.q_view_circle_pie_11)));
        setData(arrayList);
    }

    public void dataInit(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CakeValue(1, iArr[0], ContextCompat.getColor(this.n, R.color.q_view_circle_pie_2), ContextCompat.getColor(this.n, R.color.q_view_circle_pie_3)));
        arrayList.add(new CakeValue(2, iArr[1], ContextCompat.getColor(this.n, R.color.q_view_circle_pie_4), ContextCompat.getColor(this.n, R.color.q_view_circle_pie_5)));
        arrayList.add(new CakeValue(3, iArr[2], ContextCompat.getColor(this.n, R.color.q_view_circle_pie_6), ContextCompat.getColor(this.n, R.color.q_view_circle_pie_7)));
        arrayList.add(new CakeValue(4, iArr[3], ContextCompat.getColor(this.n, R.color.q_view_circle_pie_8), ContextCompat.getColor(this.n, R.color.q_view_circle_pie_9)));
        arrayList.add(new CakeValue(5, iArr[4], ContextCompat.getColor(this.n, R.color.q_view_circle_pie_10), ContextCompat.getColor(this.n, R.color.q_view_circle_pie_11)));
        setData(arrayList);
    }

    public void dataPressureInit(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CakeValue(1, iArr[0], ContextCompat.getColor(this.n, R.color.pressure_common_8), ContextCompat.getColor(this.n, R.color.pressure_common_7)));
        arrayList.add(new CakeValue(2, iArr[1], ContextCompat.getColor(this.n, R.color.pressure_common_10), ContextCompat.getColor(this.n, R.color.pressure_common_9)));
        arrayList.add(new CakeValue(3, iArr[2], ContextCompat.getColor(this.n, R.color.pressure_common_12), ContextCompat.getColor(this.n, R.color.pressure_common_11)));
        arrayList.add(new CakeValue(4, iArr[3], ContextCompat.getColor(this.n, R.color.pressure_common_14), ContextCompat.getColor(this.n, R.color.pressure_common_13)));
        arrayList.add(new CakeValue(5, iArr[4], ContextCompat.getColor(this.n, R.color.q_view_circle_pie_10), ContextCompat.getColor(this.n, R.color.q_view_circle_pie_11)));
        setData(arrayList);
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        List list = this.j;
        if (list == null || list.size() <= 0) {
            List list2 = this.j;
            if (list2 != null && list2.size() == 0) {
                this.b.setColor(ContextCompat.getColor(this.n, R.color.q_view_circle_pie_1));
                canvas.drawArc(this.g, 0.0f, 360.0f, true, this.b);
            }
        } else {
            this.l = this.m + this.a;
            for (int i = 0; i < this.j.size(); i++) {
                this.b.setColor(((CakeValue) this.j.get(i)).getColors());
                this.d.setColor(((CakeValue) this.j.get(i)).getLineColors());
                canvas.drawArc(this.h, this.l, ((CakeValue) this.j.get(i)).getSw(), true, this.d);
                canvas.drawArc(this.g, this.l, ((CakeValue) this.j.get(i)).getSw(), true, this.b);
                canvas.drawArc(this.i, this.l, ((CakeValue) this.j.get(i)).getSw(), true, this.d);
                this.l = this.l + ((CakeValue) this.j.get(i)).getSw() + this.a;
            }
        }
        this.c.setColor(SkinCompatResources.getColor(this.n, R.color.q_view_circle_pie_12));
        canvas.drawArc(this.i, 0.0f, 360.0f, true, this.c);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.o = getMySize((int) dp2px(this.n, 150.0f), i);
        if (getLayoutParams().height == -2) {
            this.p = (int) dp2px(this.n, 150.0f);
        } else {
            this.p = getMySize((int) dp2px(this.n, 150.0f), i2);
        }
        setMeasuredDimension(this.o, this.p);
        init(this.n);
    }

    public float px2dp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void setData(List<CakeValue> list) {
        ArrayList arrayList = new ArrayList();
        this.k = 0.0f;
        Iterator<CakeValue> it = list.iterator();
        while (it.hasNext()) {
            this.k = (float) (((double) this.k) + it.next().getItemValue());
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getItemValue() != 0.0d) {
                arrayList.add(list.get(i));
            }
        }
        this.j = arrayList;
        int size = arrayList.size() > 1 ? this.a * this.j.size() : 0;
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            this.b.setColor(((CakeValue) this.j.get(i2)).getColors());
            this.d.setColor(((CakeValue) this.j.get(i2)).getLineColors());
            ((CakeValue) this.j.get(i2)).setSw(Integer.parseInt(new DecimalFormat("0").format((((CakeValue) this.j.get(i2)).getItemValue() / ((double) this.k)) * ((double) (360 - size)))));
        }
        invalidate();
    }

    public QCirclePieView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 3;
        this.l = 0;
        this.m = 0;
        this.n = context;
        init(context);
    }

    public QCirclePieView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 3;
        this.l = 0;
        this.m = 0;
        this.n = context;
        init(context);
    }

    public QCirclePieView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = 3;
        this.l = 0;
        this.m = 0;
        this.n = context;
        init(context);
    }
}
