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
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QSleepBloodOxygenLineChartHomeView extends View {
    public Map A;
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
    public int t;
    public Context u;
    public long v;
    public long w;
    public float x;
    public boolean y;
    public List z;

    public static class DataBean {
        public int a;
        public int b;
        public int c;
        public long d;

        public DataBean(int i, int i2, int i3, long j) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = j;
        }

        public int getMaxValue() {
            return this.c;
        }

        public int getMinValue() {
            return this.b;
        }

        public long getSeconds() {
            return this.a;
        }

        public long getUnixTime() {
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

        public void setUnixTime(long j) {
            this.d = j;
        }
    }

    public interface OnSelectedListener {
        void onSelected(DataBean dataBean);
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

    public QSleepBloodOxygenLineChartHomeView(Context context) {
        super(context);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = 30;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 20;
        this.s = 40;
        this.t = 185;
        this.x = 12.0f;
        this.y = false;
        this.z = new ArrayList();
        this.A = new ArrayMap();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.u = context;
        for (int i = 0; i < 24; i++) {
            this.i[i] = i * 3600;
        }
        this.m = new int[]{ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2)};
        this.o = new int[]{ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2)};
        this.n = new int[]{ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2), ContextCompat.getColor(context, R.color.blood_oxygen_text_2)};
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
        this.e.setStrokeWidth(10.0f);
        Paint paint7 = new Paint();
        this.f = paint7;
        paint7.setAntiAlias(true);
        this.f.setStyle(style2);
        this.f.setColor(ContextCompat.getColor(context, R.color.q_view_blood_oxygen_10));
        this.f.setStrokeWidth(2.0f);
        this.f.setTextSize(dp2px(context, 10.0f));
        this.t = (int) DpUtils.dp2px(context, 200.0f);
        this.s = (int) DpUtils.dp2px(context, 40.0f);
        this.l = (int) DpUtils.dp2px(context, 30.0f);
        this.k = (int) DpUtils.dp2px(context, 20.0f);
        this.r = (int) DpUtils.dp2px(context, 20.0f);
        this.e.setStrokeCap(cap);
        int i2 = this.p;
        this.e.setShader(new LinearGradient(i2, this.t - this.s, i2, 90.0f, this.o, (float[]) null, Shader.TileMode.CLAMP));
        this.e.setStrokeWidth(DpUtils.dp2px(context, 6.0f));
    }

    private void initXLabels() {
        if (this.v <= 0 || this.w <= 0) {
            this.z.clear();
            return;
        }
        this.z.clear();
        int i = (this.p - (this.k * 2)) / 8;
        XTextChange xTextChange = new XTextChange();
        xTextChange.setLabel(new DateUtil(this.v, true).getHHmmDate());
        xTextChange.setX(this.k);
        xTextChange.setY((this.t - this.s) + getTextHeight(this.f, "00") + dp2px(this.u, 20.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.k + i);
        this.z.add(xTextChange);
        XTextChange xTextChange2 = new XTextChange();
        xTextChange2.setLabel(new DateUtil(this.w, true).getHHmmDate());
        xTextChange2.setX((this.p - this.k) - getTextWidth(this.f, "00:00"));
        xTextChange2.setY((this.t - this.s) + getTextHeight(this.f, "00") + dp2px(this.u, 20.0f));
        xTextChange2.setMin(this.k + i);
        xTextChange2.setMax(this.k + (i * 3));
        this.z.add(xTextChange2);
    }

    private void refreshData() {
        int i = this.t;
        int i2 = this.s;
        int i3 = this.l;
        float f = (i - i2) - i3;
        float f2 = i3;
        float f3 = i - i2;
        this.g.moveTo(this.k, f3);
        this.g.lineTo((this.p - this.k) - getTextWidth(this.f, "00"), f3);
        float f4 = f3 - (0.25f * f);
        this.g.moveTo(this.k, f4);
        this.g.lineTo((this.p - this.k) - getTextWidth(this.f, "00"), f4);
        float f5 = f3 - (0.5f * f);
        this.g.moveTo(this.k, f5);
        this.g.lineTo((this.p - this.k) - getTextWidth(this.f, "00"), f5);
        float f6 = f3 - (f * 0.75f);
        this.g.moveTo(this.k, f6);
        this.g.lineTo((this.p - this.k) - getTextWidth(this.f, "00"), f6);
        this.g.moveTo(this.k, f2);
        this.g.lineTo((this.p - this.k) - getTextWidth(this.f, "00"), f2);
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    public float getPositionForUnixTimeSeconds(long j, int i) {
        if (this.p <= 0) {
            return -1.0f;
        }
        if (this.v >= this.w) {
            return -1.0f;
        }
        return this.r + ((Math.abs(j - this.v) * ((long) i)) / Math.abs(r2 - r0));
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
        canvas.drawPath(this.h, this.e);
        canvas.drawPath(this.g, this.c);
        int i = this.t;
        int i2 = this.s;
        int i3 = this.l;
        float f = (i - i2) - i3;
        float f2 = i - i2;
        canvas.drawText("80", (this.p - getTextWidth(this.f, "00")) - dp2px(this.u, 5.0f), (getTextHeight(this.f, "00") / 2.0f) + f2 + dp2px(this.u, 5.0f), this.f);
        canvas.drawText("85", (this.p - getTextWidth(this.f, "00")) - dp2px(this.u, 5.0f), (f2 - (0.25f * f)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawText("90", (this.p - getTextWidth(this.f, "00")) - dp2px(this.u, 5.0f), (f2 - (0.5f * f)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawText("95", (this.p - getTextWidth(this.f, "00")) - dp2px(this.u, 5.0f), (f2 - (f * 0.75f)) + (getTextHeight(this.f, "00") / 2.0f), this.f);
        canvas.drawText("100", (this.p - getTextWidth(this.f, "000")) - dp2px(this.u, 5.0f), i3 + (getTextHeight(this.f, "00") / 2.0f), this.f);
        for (XTextChange xTextChange : this.z) {
            canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.f);
        }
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
            this.q = (int) DpUtils.dp2px(this.u, 60.0f);
        } else {
            this.q = getMySize(200, i2);
        }
        setMeasuredDimension(this.p, this.q);
        refreshData();
        initXLabels();
        postInvalidate();
    }

    public void setData(long j, long j2, List<DataBean> list) {
        this.j = list;
        this.v = j;
        this.w = j2;
        this.A.clear();
        this.h.reset();
        initXLabels();
        if (this.p > 0) {
            int textWidth = (this.p - (this.r * 2)) - ((int) getTextWidth(this.f, "100"));
            for (int i = 0; i < list.size(); i++) {
                DataBean dataBean = list.get(i);
                this.A.put(dataBean.a + "", dataBean);
                if (dataBean.getMinValue() > 0 && dataBean.getMaxValue() > 0) {
                    float minValue = dataBean.getMinValue();
                    float maxValue = dataBean.getMaxValue();
                    float f = (this.t - this.s) - this.l;
                    float f2 = minValue <= 80.0f ? r1 - r2 : minValue <= 100.0f ? (r1 - r2) - (((minValue - 80.0f) / 20.0f) * f) : (r1 - r2) - f;
                    float f3 = maxValue <= 80.0f ? r1 - r2 : maxValue <= 100.0f ? (r1 - r2) - (((maxValue - 80.0f) / 20.0f) * f) : (r1 - r2) - f;
                    XLog.tag("SleepTTest").d("getUnixTime:" + dataBean.getUnixTime() + ",startTime:" + this.v + ",endTime:" + this.w);
                    float positionForUnixTimeSeconds = getPositionForUnixTimeSeconds(dataBean.getUnixTime(), textWidth);
                    if (this.y) {
                        this.h.moveTo(positionForUnixTimeSeconds, f2);
                    } else {
                        this.h.moveTo(positionForUnixTimeSeconds, this.t - this.s);
                    }
                    this.h.lineTo(positionForUnixTimeSeconds, f3);
                }
            }
        } else {
            XLog.i("width=0");
        }
        postInvalidate();
    }

    public QSleepBloodOxygenLineChartHomeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = 30;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 20;
        this.s = 40;
        this.t = 185;
        this.x = 12.0f;
        this.y = false;
        this.z = new ArrayList();
        this.A = new ArrayMap();
        init(context, attributeSet);
    }

    public QSleepBloodOxygenLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = 30;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 20;
        this.s = 40;
        this.t = 185;
        this.x = 12.0f;
        this.y = false;
        this.z = new ArrayList();
        this.A = new ArrayMap();
        init(context, attributeSet);
    }

    public QSleepBloodOxygenLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = new int[24];
        this.j = new ArrayList();
        this.k = 20;
        this.l = 30;
        this.m = new int[0];
        this.n = new int[0];
        this.o = new int[0];
        this.r = 20;
        this.s = 40;
        this.t = 185;
        this.x = 12.0f;
        this.y = false;
        this.z = new ArrayList();
        this.A = new ArrayMap();
        init(context, attributeSet);
    }
}
