package com.qcwireless.smart.ui.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSleepBarChart;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QSleepHomeBarChart extends View {
    public List a;
    public int b;
    public Paint c;
    public Paint d;
    public Paint e;
    public long f;
    public long g;
    public float h;
    public float i;
    public Context j;
    public int k;
    public List l;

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

    public QSleepHomeBarChart(Context context) {
        super(context);
        this.a = new ArrayList();
        this.b = 10;
        this.k = 50;
        this.l = new ArrayList();
        this.j = context;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.c.setStrokeWidth(1.5f);
        Paint paint3 = new Paint();
        this.d = paint3;
        paint3.setStyle(style);
        this.d.setStrokeJoin(Paint.Join.ROUND);
        this.d.setAntiAlias(true);
        this.d.setStrokeWidth(dp2px(context, 1.0f));
        this.d.setColor(SkinCompatResources.getColor(context, R.color.q_view_sleep_1));
        Paint paint4 = new Paint();
        this.e = paint4;
        paint4.setAntiAlias(true);
        this.e.setStyle(style);
        this.e.setStrokeWidth(2.0f);
        this.e.setTextSize(dp2px(context, 8.0f));
        this.e.setColor(SkinCompatResources.getColor(context, R.color.q_view_sleep_1));
    }

    private void initXLabels(String str, String str2) {
        this.l.clear();
        XTextChange xTextChange = new XTextChange();
        xTextChange.setLabel(str);
        xTextChange.setX(this.b);
        xTextChange.setY(dp2px(this.j, 82.0f));
        this.l.add(xTextChange);
        XTextChange xTextChange2 = new XTextChange();
        xTextChange2.setLabel(str2);
        xTextChange2.setX((this.h - getTextWidth(this.e, "00:00")) - this.b);
        xTextChange2.setY(dp2px(this.j, 82.0f));
        this.l.add(xTextChange2);
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public List<QSleepBarChart.SleepDataBean> getData() {
        return this.a;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    public long getNumberRecent(long[] jArr, long j) {
        long jAbs = Math.abs(j - jArr[0]);
        long j2 = jArr[0];
        for (long j3 : jArr) {
            long jAbs2 = Math.abs(j - j3);
            if (jAbs2 <= jAbs) {
                j2 = j3;
                jAbs = jAbs2;
            }
        }
        return j2;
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
        for (XTextChange xTextChange : this.l) {
            canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.e);
        }
        int i = (int) ((this.i - this.k) / 5.0f);
        for (QSleepBarChart.SleepDataBean sleepDataBean : this.a) {
            if (sleepDataBean.getType() == 1) {
                this.c.setColor(ContextCompat.getColor(this.j, R.color.q_view_sleep_1));
                float f = this.b;
                float sleepStart = sleepDataBean.getSleepStart() - this.f;
                float f2 = this.h;
                int i2 = this.b;
                long sleepEnd = sleepDataBean.getSleepEnd();
                long j = this.f;
                canvas.drawRect(f + ((sleepStart * (f2 - (i2 * 2))) / (this.g - r8)), i, i2 + (((sleepEnd - j) * (this.h - (this.b * 2))) / (this.g - j)), i * 5, this.c);
            } else if (sleepDataBean.getType() == 2) {
                this.c.setColor(ContextCompat.getColor(this.j, R.color.q_view_sleep_2));
                float f3 = this.b;
                float sleepStart2 = sleepDataBean.getSleepStart() - this.f;
                float f4 = this.h;
                int i3 = this.b;
                long sleepEnd2 = sleepDataBean.getSleepEnd();
                long j2 = this.f;
                canvas.drawRect(f3 + ((sleepStart2 * (f4 - (i3 * 2))) / (this.g - r8)), i * 2, i3 + (((sleepEnd2 - j2) * (this.h - (this.b * 2))) / (this.g - j2)), i * 5, this.c);
            } else if (sleepDataBean.getType() == 3) {
                this.c.setColor(ContextCompat.getColor(this.j, R.color.q_view_sleep_3));
                float f5 = this.b;
                float sleepStart3 = sleepDataBean.getSleepStart() - this.f;
                float f6 = this.h;
                int i4 = this.b;
                long sleepEnd3 = sleepDataBean.getSleepEnd();
                long j3 = this.f;
                canvas.drawRect(f5 + ((sleepStart3 * (f6 - (i4 * 2))) / (this.g - r8)), i * 3, i4 + (((sleepEnd3 - j3) * (this.h - (this.b * 2))) / (this.g - j3)), i * 5, this.c);
            }
        }
        int i5 = this.b;
        float f7 = this.i;
        int i6 = this.k;
        canvas.drawLine(i5, f7 - i6, this.h - i5, f7 - i6, this.d);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.h = getMySize(200, i);
        if (getLayoutParams().height == -2) {
            this.i = 100.0f;
        } else {
            this.i = getMySize(100, i2);
        }
        List list = this.a;
        if (list == null || list.size() == 0) {
            initXLabels("00:00", "24:00");
        } else {
            initXLabels(new DateUtil(this.f, true).getHHmmDate(), new DateUtil(this.g, true).getHHmmDate());
        }
        postInvalidate();
    }

    public void setData(long j, long j2, List<QSleepBarChart.SleepDataBean> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.a = list;
        this.f = j;
        this.g = j2;
        if (list.size() == 0) {
            initXLabels("00:00", "24:00");
        } else {
            initXLabels(new DateUtil(j, true).getHHmmDate(), new DateUtil(j2, true).getHHmmDate());
        }
        postInvalidate();
    }

    public QSleepHomeBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.b = 10;
        this.k = 50;
        this.l = new ArrayList();
        this.j = context;
        init(context, attributeSet);
    }

    public QSleepHomeBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        this.b = 10;
        this.k = 50;
        this.l = new ArrayList();
        this.j = context;
        init(context, attributeSet);
    }

    public QSleepHomeBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new ArrayList();
        this.b = 10;
        this.k = 50;
        this.l = new ArrayList();
        this.j = context;
        init(context, attributeSet);
    }
}
