package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QSleepCirclePieView extends View {
    public int a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public int h;
    public int i;
    public RectF j;
    public RectF k;
    public RectF l;
    public RectF m;
    public List n;
    public float o;
    public int p;
    public int q;
    public Context r;
    public int s;
    public int t;
    public int u;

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

    public QSleepCirclePieView(Context context) {
        super(context);
        this.a = 0;
        this.p = 0;
        this.q = 0;
        this.r = context;
        init(context);
    }

    private void drawSliceLabel(Canvas canvas, float f, int i, String str, int i2) {
        int i3 = (int) (f + (i / 2));
        float fMin = (Math.min(getWidth(), getHeight()) / 2.0f) * 0.5f;
        float width = (i3 < 90 || i3 > 270) ? (getWidth() / 2.0f) + (((float) Math.cos(Math.toRadians(i3))) * fMin) + (r6 / 4) : ((getWidth() / 2.0f) + (((float) Math.cos(Math.toRadians(i3))) * fMin)) - ((int) getTextWidth(this.e, str));
        double d = i3;
        float height = (getHeight() / 2.0f) + (((float) Math.sin(Math.toRadians(d))) * fMin);
        float textHeight = (getTextHeight(this.e, "0") / 2.0f) + (getHeight() / 2.0f) + (((float) Math.sin(Math.toRadians(d))) * fMin);
        if (i2 == 1) {
            canvas.drawLine(this.h, this.i, width, height, this.g);
            canvas.drawText(str, width, textHeight, this.g);
        } else if (i2 == 2) {
            canvas.drawLine(this.h, this.i, (int) ((getWidth() / 2.0f) + (fMin * ((float) Math.cos(Math.toRadians(d))))), height, this.f);
            canvas.drawText(str, width, textHeight, this.f);
        } else if (i2 == 3) {
            canvas.drawLine(this.h, this.i, width, height, this.e);
            canvas.drawText(str, width, textHeight, this.e);
        }
    }

    private void init(Context context) {
        int iDp2px = (int) dp2px(context, 20.0f);
        int iDp2px2 = (int) dp2px(context, 5.0f);
        this.u = (int) dp2px(context, 40.0f);
        int iDp2px3 = (int) dp2px(context, 40.0f);
        this.h = this.s / 2;
        this.i = this.t / 2;
        RectF rectF = new RectF();
        this.j = rectF;
        int i = this.h;
        int i2 = this.u;
        rectF.left = i - i2;
        int i3 = this.i;
        rectF.top = i3 - i2;
        rectF.right = i + i2;
        rectF.bottom = i3 + i2;
        RectF rectF2 = new RectF();
        this.m = rectF2;
        int i4 = this.h;
        int i5 = this.u;
        rectF2.left = (i4 - i5) + iDp2px2;
        int i6 = this.i;
        rectF2.top = (i6 - i5) + iDp2px2;
        rectF2.right = (i4 + i5) - iDp2px2;
        rectF2.bottom = (i6 + i5) - iDp2px2;
        RectF rectF3 = new RectF();
        this.k = rectF3;
        int i7 = this.h;
        rectF3.left = i7 - iDp2px3;
        int i8 = this.i;
        rectF3.top = i8 - iDp2px3;
        rectF3.right = i7 + iDp2px3;
        rectF3.bottom = i8 + iDp2px3;
        RectF rectF4 = new RectF();
        this.l = rectF4;
        RectF rectF5 = this.j;
        float f = iDp2px;
        rectF4.left = rectF5.left + f;
        rectF4.top = rectF5.top + f;
        rectF4.right = rectF5.right - f;
        rectF4.bottom = rectF5.bottom - f;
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
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setAntiAlias(true);
        this.e.setStyle(style);
        this.e.setColor(ContextCompat.getColor(context, R.color.pubu_sleep_1));
        this.e.setStrokeWidth(2.0f);
        this.e.setTextSize(dp2px(context, 6.0f));
        Paint paint6 = new Paint();
        this.f = paint6;
        paint6.setAntiAlias(true);
        this.f.setStyle(style);
        this.f.setColor(ContextCompat.getColor(context, R.color.pubu_sleep_2));
        this.f.setStrokeWidth(2.0f);
        this.f.setTextSize(dp2px(context, 6.0f));
        Paint paint7 = new Paint();
        this.g = paint7;
        paint7.setAntiAlias(true);
        this.g.setStyle(style);
        this.g.setColor(ContextCompat.getColor(context, R.color.pubu_sleep_3));
        this.g.setStrokeWidth(2.0f);
        this.g.setTextSize(dp2px(context, 6.0f));
    }

    public void dataInit(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CakeValue(1, iArr[0], ContextCompat.getColor(this.r, R.color.pubu_sleep_3), ContextCompat.getColor(this.r, R.color.pubu_sleep_3)));
        arrayList.add(new CakeValue(2, iArr[1], ContextCompat.getColor(this.r, R.color.pubu_sleep_2), ContextCompat.getColor(this.r, R.color.pubu_sleep_2)));
        arrayList.add(new CakeValue(3, iArr[2], ContextCompat.getColor(this.r, R.color.pubu_sleep_1), ContextCompat.getColor(this.r, R.color.pubu_sleep_1)));
        arrayList.add(new CakeValue(4, iArr[3], ContextCompat.getColor(this.r, R.color.q_view_circle_pie_8), ContextCompat.getColor(this.r, R.color.q_view_circle_pie_9)));
        arrayList.add(new CakeValue(5, iArr[4], ContextCompat.getColor(this.r, R.color.q_view_circle_pie_10), ContextCompat.getColor(this.r, R.color.q_view_circle_pie_11)));
        setData(arrayList);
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
        List list = this.n;
        if (list == null || list.size() <= 0) {
            List list2 = this.n;
            if (list2 != null) {
                list2.size();
                this.b.setColor(ContextCompat.getColor(this.r, R.color.pubu_sleep_4));
                canvas.drawArc(this.j, 0.0f, 360.0f, true, this.b);
                return;
            }
            return;
        }
        this.p = this.q + this.a;
        for (int i = 0; i < this.n.size(); i++) {
            CakeValue cakeValue = (CakeValue) this.n.get(i);
            this.b.setColor(((CakeValue) this.n.get(i)).getColors());
            this.d.setColor(((CakeValue) this.n.get(i)).getLineColors());
            if (((CakeValue) this.n.get(i)).getItemType() == 1) {
                drawSliceLabel(canvas, this.p, ((CakeValue) this.n.get(i)).getSw(), DateUtil.dayMinToStrShow((int) cakeValue.getItemValue(), getContext().getString(R.string.qc_text_90), getContext().getString(R.string.qc_text_91)), ((CakeValue) this.n.get(i)).getItemType());
                canvas.drawArc(this.j, this.p, ((CakeValue) this.n.get(i)).getSw(), true, this.b);
            } else {
                drawSliceLabel(canvas, this.p, ((CakeValue) this.n.get(i)).getSw(), DateUtil.dayMinToStrShow((int) cakeValue.getItemValue(), getContext().getString(R.string.qc_text_90), getContext().getString(R.string.qc_text_91)), ((CakeValue) this.n.get(i)).getItemType());
                canvas.drawArc(this.m, this.p, ((CakeValue) this.n.get(i)).getSw(), true, this.b);
            }
            this.p = this.p + ((CakeValue) this.n.get(i)).getSw() + this.a;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s = getMySize((int) dp2px(this.r, 150.0f), i);
        if (getLayoutParams().height == -2) {
            this.t = (int) dp2px(this.r, 150.0f);
        } else {
            this.t = getMySize((int) dp2px(this.r, 150.0f), i2);
        }
        setMeasuredDimension(this.s, this.t);
        init(this.r);
    }

    public float px2dp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void setData(List<CakeValue> list) {
        ArrayList arrayList = new ArrayList();
        this.o = 0.0f;
        Iterator<CakeValue> it = list.iterator();
        while (it.hasNext()) {
            this.o = (float) (((double) this.o) + it.next().getItemValue());
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getItemValue() != 0.0d) {
                arrayList.add(list.get(i));
            }
        }
        this.n = arrayList;
        int size = arrayList.size() > 1 ? this.a * this.n.size() : 0;
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            this.b.setColor(((CakeValue) this.n.get(i2)).getColors());
            this.d.setColor(((CakeValue) this.n.get(i2)).getLineColors());
            ((CakeValue) this.n.get(i2)).setSw(Integer.parseInt(new DecimalFormat("0").format((((CakeValue) this.n.get(i2)).getItemValue() / ((double) this.o)) * ((double) (360 - size)))));
        }
        invalidate();
    }

    public QSleepCirclePieView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.p = 0;
        this.q = 0;
        this.r = context;
        init(context);
    }

    public QSleepCirclePieView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.p = 0;
        this.q = 0;
        this.r = context;
        init(context);
    }

    public QSleepCirclePieView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = 0;
        this.p = 0;
        this.q = 0;
        this.r = context;
        init(context);
    }
}
