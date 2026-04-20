package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QBloodPressureChartHomeView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Path f;
    public Path g;
    public Path h;
    public int i;
    public int j;
    public int[] k;
    public List l;
    public OnSelectedListener m;
    public int n;
    public int[] o;
    public Map p;
    public int q;
    public int r;
    public int s;
    public int t;
    public Context u;

    public interface OnSelectedListener {
        void onSelected(BpDataBean bpDataBean);
    }

    public QBloodPressureChartHomeView(Context context) {
        super(context);
        this.i = 1440;
        this.j = 200;
        this.k = new int[1440];
        this.l = new ArrayList();
        this.n = 20;
        this.o = new int[0];
        this.p = new ArrayMap();
        this.s = 70;
        this.t = 190;
        init(context, null);
    }

    private void filterData(List<BpDataBean> list) {
        int min = 1025;
        int min2 = 0;
        for (int i = 0; i < list.size(); i++) {
            BpDataBean bpDataBean = list.get(i);
            if (bpDataBean.getMin() < min) {
                min = bpDataBean.getMin();
            }
            if (bpDataBean.getMin() > min2) {
                min2 = bpDataBean.getMin();
            }
            int min3 = bpDataBean.getMin();
            int i2 = this.q;
            int i3 = this.n;
            bpDataBean.f = ((min3 * (i2 - (i3 * 2))) / this.i) + i3;
            bpDataBean.g = (this.t - this.s) - ((bpDataBean.getDbp() * (this.r - this.s)) / this.j);
            int min4 = bpDataBean.getMin();
            int i4 = this.q;
            int i5 = this.n;
            bpDataBean.d = ((min4 * (i4 - (i5 * 2))) / this.i) + i5;
            bpDataBean.e = (this.t - this.s) - ((bpDataBean.getSbp() * (this.r - this.s)) / this.j);
        }
        Path path = this.h;
        float f = this.n;
        int i6 = this.t;
        int i7 = this.s;
        path.moveTo(f, (i6 - i7) - (((this.r - i7) * 30) / this.j));
        Path path2 = this.h;
        float textWidth = (this.q - this.n) - getTextWidth(this.e, "00");
        int i8 = this.t;
        int i9 = this.s;
        path2.lineTo(textWidth, (i8 - i9) - (((this.r - i9) * 30) / this.j));
        Path path3 = this.h;
        float f2 = this.n;
        int i10 = this.t;
        int i11 = this.s;
        path3.moveTo(f2, (i10 - i11) - (((this.r - i11) * 60) / this.j));
        Path path4 = this.h;
        float textWidth2 = (this.q - this.n) - getTextWidth(this.e, "00");
        int i12 = this.t;
        int i13 = this.s;
        path4.lineTo(textWidth2, (i12 - i13) - (((this.r - i13) * 60) / this.j));
        Path path5 = this.h;
        float f3 = this.n;
        int i14 = this.t;
        int i15 = this.s;
        path5.moveTo(f3, (i14 - i15) - (((this.r - i15) * 90) / this.j));
        Path path6 = this.h;
        float textWidth3 = (this.q - this.n) - getTextWidth(this.e, "00");
        int i16 = this.t;
        int i17 = this.s;
        path6.lineTo(textWidth3, (i16 - i17) - (((this.r - i17) * 90) / this.j));
        Path path7 = this.h;
        float f4 = this.n;
        int i18 = this.t;
        int i19 = this.s;
        path7.moveTo(f4, (i18 - i19) - (((this.r - i19) * 120) / this.j));
        Path path8 = this.h;
        float textWidth4 = (this.q - this.n) - getTextWidth(this.e, "00");
        int i20 = this.t;
        int i21 = this.s;
        path8.lineTo(textWidth4, (i20 - i21) - (((this.r - i21) * 120) / this.j));
        Path path9 = this.h;
        float f5 = this.n;
        int i22 = this.t;
        int i23 = this.s;
        path9.moveTo(f5, (i22 - i23) - (((this.r - i23) * 150) / this.j));
        Path path10 = this.h;
        float textWidth5 = (this.q - this.n) - getTextWidth(this.e, "00");
        int i24 = this.t;
        int i25 = this.s;
        path10.lineTo(textWidth5, (i24 - i25) - (((this.r - i25) * 150) / this.j));
        this.l = list;
        this.f.reset();
        this.g.reset();
        this.p.clear();
        for (int i26 = 0; i26 < this.l.size(); i26++) {
            BpDataBean bpDataBean2 = (BpDataBean) this.l.get(i26);
            this.k[i26] = bpDataBean2.getMin();
            this.p.put(bpDataBean2.getMin() + "", bpDataBean2);
            if (i26 == 0) {
                this.f.moveTo(bpDataBean2.d, bpDataBean2.e);
                this.f.lineTo(bpDataBean2.d, bpDataBean2.e);
                this.g.moveTo(bpDataBean2.f, bpDataBean2.g);
            } else {
                this.f.lineTo(bpDataBean2.d, bpDataBean2.e);
            }
            this.g.lineTo(bpDataBean2.f, bpDataBean2.g);
        }
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.u = context;
        this.o = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_pressure_3), ContextCompat.getColor(context, R.color.q_view_blood_pressure_2), ContextCompat.getColor(context, R.color.q_view_blood_pressure_3)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_blood_pressure_2));
        this.a.setStrokeWidth(dp2px(context, 1.0f));
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        this.b.setAntiAlias(true);
        this.b.setStrokeWidth(dp2px(context, 1.0f));
        this.b.setColor(ContextCompat.getColor(context, R.color.q_view_blood_pressure_4));
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setAntiAlias(true);
        this.c.setColor(ContextCompat.getColor(context, R.color.q_view_blood_pressure_5));
        this.c.setStrokeWidth(dp2px(context, 0.05f));
        this.c.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.c.setStyle(style);
        this.t = (int) dp2px(context, 185.0f);
        this.s = (int) dp2px(context, 10.0f);
        Paint paint4 = new Paint();
        this.d = paint4;
        paint4.setAntiAlias(true);
        Paint paint5 = this.d;
        Paint.Style style2 = Paint.Style.FILL;
        paint5.setStyle(style2);
        this.d.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.e = paint6;
        paint6.setAntiAlias(true);
        this.e.setStyle(style2);
        this.e.setColor(SkinCompatResources.getColor(context, R.color.blood_pressure_common_4));
        this.e.setStrokeWidth(2.0f);
        this.e.setTextSize(dp2px(context, 10.0f));
        this.f = new Path();
        this.g = new Path();
        this.h = new Path();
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
        if (this.l.size() > 1) {
            canvas.drawPath(this.g, this.b);
            canvas.drawPath(this.f, this.a);
        }
        for (BpDataBean bpDataBean : this.l) {
            this.d.setColor(ContextCompat.getColor(this.u, R.color.q_view_common_7));
            canvas.drawCircle(bpDataBean.d, bpDataBean.e, dp2px(this.u, 2.0f), this.d);
            this.d.setColor(ContextCompat.getColor(this.u, R.color.q_view_blood_pressure_2));
            canvas.drawCircle(bpDataBean.d, bpDataBean.e, dp2px(this.u, 1.5f), this.d);
            this.d.setColor(ContextCompat.getColor(this.u, R.color.q_view_common_7));
            canvas.drawCircle(bpDataBean.f, bpDataBean.g, dp2px(this.u, 2.0f), this.d);
            this.d.setColor(ContextCompat.getColor(this.u, R.color.q_view_blood_pressure_4));
            canvas.drawCircle(bpDataBean.f, bpDataBean.g, dp2px(this.u, 1.5f), this.d);
        }
        canvas.drawPath(this.h, this.c);
        this.e.setTextSize(dp2px(this.u, 10.0f));
        float textWidth = this.q - getTextWidth(this.e, "00");
        int i = this.t;
        int i2 = this.s;
        canvas.drawText("30", textWidth, ((i - i2) - (((this.r - i2) * 30) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth2 = this.q - getTextWidth(this.e, "00");
        int i3 = this.t;
        int i4 = this.s;
        canvas.drawText("60", textWidth2, ((i3 - i4) - (((this.r - i4) * 60) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth3 = this.q - getTextWidth(this.e, "00");
        int i5 = this.t;
        int i6 = this.s;
        canvas.drawText("90", textWidth3, ((i5 - i6) - (((this.r - i6) * 90) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth4 = this.q - getTextWidth(this.e, "000");
        int i7 = this.t;
        int i8 = this.s;
        canvas.drawText("120", textWidth4, ((i7 - i8) - (((this.r - i8) * 120) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth5 = this.q - getTextWidth(this.e, "000");
        int i9 = this.t;
        int i10 = this.s;
        canvas.drawText("150", textWidth5, ((i9 - i10) - (((this.r - i10) * 150) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.q = getMySize(GattError.GATT_SERVICE_STARTED, i);
        if (getLayoutParams().height == -2) {
            this.r = (int) dp2px(this.u, 200.0f);
        } else {
            this.r = getMySize(200, i2);
        }
        setMeasuredDimension(this.q, this.r);
        setData(this.l);
        postInvalidate();
    }

    public void setData(List<BpDataBean> list) {
        this.l = list;
        this.f.reset();
        this.p.clear();
        if (this.q > 0) {
            filterData(list);
        } else {
            XLog.i("width=0");
        }
        postInvalidate();
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        this.m = onSelectedListener;
    }

    public static class BpDataBean {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public long h;

        public BpDataBean(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public int getDbp() {
            return this.c;
        }

        public int getDbpX() {
            return this.f;
        }

        public int getDbpY() {
            return this.g;
        }

        public int getMin() {
            return this.a;
        }

        public int getSbp() {
            return this.b;
        }

        public int getSbpX() {
            return this.d;
        }

        public int getSbpY() {
            return this.e;
        }

        public long getUnixTime() {
            return this.h;
        }

        public void setDbp(int i) {
            this.c = i;
        }

        public void setDbpX(int i) {
            this.f = i;
        }

        public void setDbpY(int i) {
            this.g = i;
        }

        public void setMin(int i) {
            this.a = i;
        }

        public void setSbp(int i) {
            this.b = i;
        }

        public void setSbpX(int i) {
            this.d = i;
        }

        public void setSbpY(int i) {
            this.e = i;
        }

        public void setUnixTime(long j) {
            this.h = j;
        }

        public BpDataBean(int i, int i2, int i3, long j) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.h = j;
        }
    }

    public QBloodPressureChartHomeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 1440;
        this.j = 200;
        this.k = new int[1440];
        this.l = new ArrayList();
        this.n = 20;
        this.o = new int[0];
        this.p = new ArrayMap();
        this.s = 70;
        this.t = 190;
        init(context, attributeSet);
    }

    public QBloodPressureChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 1440;
        this.j = 200;
        this.k = new int[1440];
        this.l = new ArrayList();
        this.n = 20;
        this.o = new int[0];
        this.p = new ArrayMap();
        this.s = 70;
        this.t = 190;
        init(context, attributeSet);
    }

    public QBloodPressureChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = 1440;
        this.j = 200;
        this.k = new int[1440];
        this.l = new ArrayList();
        this.n = 20;
        this.o = new int[0];
        this.p = new ArrayMap();
        this.s = 70;
        this.t = 190;
        init(context, attributeSet);
    }
}
