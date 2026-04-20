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
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class RingSleepHrvChartHomeView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Path e;
    public Path f;
    public Path g;
    public int h;
    public int i;
    public int[] j;
    public List k;
    public OnSelectedListener l;
    public int m;
    public int[] n;
    public Map o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Context t;
    public long u;
    public long v;
    public List w;

    public interface OnSelectedListener {
        void onSelected(BpDataBean bpDataBean);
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

    public RingSleepHrvChartHomeView(Context context) {
        super(context);
        this.h = 1440;
        this.i = 250;
        this.j = new int[1440];
        this.k = new ArrayList();
        this.m = 60;
        this.n = new int[0];
        this.o = new ArrayMap();
        this.r = 60;
        this.s = 190;
        this.w = new ArrayList();
        init(context, null);
    }

    private void filterData(List<BpDataBean> list) {
        int size = list.size();
        if (size == 0) {
            size = 1;
        }
        float fDp2px = ((this.p - (this.m * 2)) - dp2px(this.t, 12.0f)) / size;
        int min = 1025;
        int i = 0;
        int min2 = 0;
        while (i < list.size()) {
            BpDataBean bpDataBean = list.get(i);
            if (bpDataBean.getMin() < min) {
                min = bpDataBean.getMin();
            }
            if (bpDataBean.getMin() > min2) {
                min2 = bpDataBean.getMin();
            }
            i++;
            bpDataBean.c = (int) (((int) (this.m + (i * fDp2px))) - dp2px(this.t, 6.0f));
            bpDataBean.d = (this.s - this.r) - ((bpDataBean.getHrv() * (this.q - this.r)) / this.i);
        }
        Path path = this.g;
        float f = this.m;
        int i2 = this.s;
        int i3 = this.r;
        path.moveTo(f, (i2 - i3) - (((this.q - i3) * 5) / this.i));
        Path path2 = this.g;
        float textWidth = (this.p - this.m) - getTextWidth(this.d, "00");
        int i4 = this.s;
        int i5 = this.r;
        path2.lineTo(textWidth, (i4 - i5) - (((this.q - i5) * 5) / this.i));
        Path path3 = this.g;
        float f2 = this.m;
        int i6 = this.s;
        int i7 = this.r;
        path3.moveTo(f2, (i6 - i7) - (((this.q - i7) * 59) / this.i));
        Path path4 = this.g;
        float textWidth2 = (this.p - this.m) - getTextWidth(this.d, "00");
        int i8 = this.s;
        int i9 = this.r;
        path4.lineTo(textWidth2, (i8 - i9) - (((this.q - i9) * 59) / this.i));
        Path path5 = this.g;
        float f3 = this.m;
        int i10 = this.s;
        int i11 = this.r;
        path5.moveTo(f3, (i10 - i11) - (((this.q - i11) * 119) / this.i));
        Path path6 = this.g;
        float textWidth3 = (this.p - this.m) - getTextWidth(this.d, "00");
        int i12 = this.s;
        int i13 = this.r;
        path6.lineTo(textWidth3, (i12 - i13) - (((this.q - i13) * 119) / this.i));
        Path path7 = this.g;
        float f4 = this.m;
        int i14 = this.s;
        int i15 = this.r;
        path7.moveTo(f4, (i14 - i15) - (((this.q - i15) * 178) / this.i));
        Path path8 = this.g;
        float textWidth4 = (this.p - this.m) - getTextWidth(this.d, "00");
        int i16 = this.s;
        int i17 = this.r;
        path8.lineTo(textWidth4, (i16 - i17) - (((this.q - i17) * 178) / this.i));
        this.k = list;
        this.e.reset();
        this.f.reset();
        this.o.clear();
        for (int i18 = 0; i18 < this.k.size(); i18++) {
            BpDataBean bpDataBean2 = (BpDataBean) this.k.get(i18);
            this.j[i18] = bpDataBean2.getMin();
            this.o.put(bpDataBean2.getMin() + "", bpDataBean2);
            if (i18 == 0) {
                this.e.moveTo(bpDataBean2.c, bpDataBean2.d);
                this.e.lineTo(bpDataBean2.c, bpDataBean2.d);
            } else {
                this.e.lineTo(bpDataBean2.c, bpDataBean2.d);
            }
            this.f.lineTo(bpDataBean2.c, bpDataBean2.d);
        }
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.t = context;
        this.n = new int[]{ContextCompat.getColor(context, R.color.q_view_hrv_1), ContextCompat.getColor(context, R.color.q_view_hrv_1), ContextCompat.getColor(context, R.color.q_view_hrv_1)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_hrv_3));
        this.a.setStrokeWidth(dp2px(context, 1.0f));
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        this.b.setColor(ContextCompat.getColor(context, R.color.blood_pressure_common_4));
        this.b.setStrokeWidth(dp2px(context, 0.05f));
        this.b.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.b.setStyle(style);
        this.s = (int) dp2px(context, 188.0f);
        this.r = (int) dp2px(context, 8.0f);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = this.c;
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        Paint paint5 = new Paint();
        this.d = paint5;
        paint5.setAntiAlias(true);
        this.d.setStyle(style2);
        this.d.setColor(SkinCompatResources.getColor(context, R.color.blood_pressure_common_4));
        this.d.setStrokeWidth(2.0f);
        this.d.setTextSize(dp2px(context, 10.0f));
        this.e = new Path();
        this.f = new Path();
        this.g = new Path();
    }

    private void initXLabels() {
        if (this.u <= 0 || this.v <= 0) {
            this.w.clear();
            return;
        }
        int i = (this.s - this.r) / 12;
        this.w.clear();
        int i2 = (this.p - (this.m * 2)) / 8;
        XTextChange xTextChange = new XTextChange();
        xTextChange.setLabel(new DateUtil(this.u, true).getHHmmDate());
        xTextChange.setX(this.m);
        xTextChange.setY(((this.s - this.r) - i) + dp2px(this.t, 25.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.m + i2);
        this.w.add(xTextChange);
        XTextChange xTextChange2 = new XTextChange();
        xTextChange2.setLabel(new DateUtil(this.v, true).getHHmmDate());
        xTextChange2.setX((this.p - this.m) - getTextWidth(this.d, "00000"));
        xTextChange2.setY(((this.s - this.r) - i) + dp2px(this.t, 25.0f));
        xTextChange2.setMin(this.m + i2);
        xTextChange2.setMax(this.m + (i2 * 3));
        this.w.add(xTextChange2);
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
        if (this.k.size() > 1) {
            canvas.drawPath(this.e, this.a);
        }
        canvas.drawPath(this.g, this.b);
        this.d.setTextSize(dp2px(this.t, 10.0f));
        float textWidth = this.p - getTextWidth(this.d, "00");
        int i = this.s;
        int i2 = this.r;
        canvas.drawText("0", textWidth, ((i - i2) - (((this.q - i2) * 5) / this.i)) + (getTextHeight(this.d, "00") / 2.0f), this.d);
        float textWidth2 = this.p - getTextWidth(this.d, "00");
        int i3 = this.s;
        int i4 = this.r;
        canvas.drawText("59", textWidth2, ((i3 - i4) - (((this.q - i4) * 59) / this.i)) + (getTextHeight(this.d, "00") / 2.0f), this.d);
        float textWidth3 = this.p - getTextWidth(this.d, "000");
        int i5 = this.s;
        int i6 = this.r;
        canvas.drawText("119", textWidth3, ((i5 - i6) - (((this.q - i6) * 119) / this.i)) + (getTextHeight(this.d, "00") / 2.0f), this.d);
        float textWidth4 = this.p - getTextWidth(this.d, "000");
        int i7 = this.s;
        int i8 = this.r;
        canvas.drawText("178", textWidth4, ((i7 - i8) - (((this.q - i8) * 178) / this.i)) + (getTextHeight(this.d, "00") / 2.0f), this.d);
        for (BpDataBean bpDataBean : this.k) {
            this.c.setColor(ContextCompat.getColor(this.t, R.color.q_view_hrv_3));
            canvas.drawCircle(bpDataBean.c, bpDataBean.d, dp2px(this.t, 2.0f), this.c);
            this.c.setColor(ContextCompat.getColor(this.t, R.color.q_view_hrv_4));
            canvas.drawCircle(bpDataBean.c, bpDataBean.d, dp2px(this.t, 1.0f), this.c);
        }
        for (XTextChange xTextChange : this.w) {
            canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.d);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.p = getMySize(GattError.GATT_SERVICE_STARTED, i);
        if (getLayoutParams().height == -2) {
            this.q = (int) dp2px(this.t, 190.0f);
        } else {
            this.q = getMySize(190, i2);
        }
        setMeasuredDimension(this.p, this.q);
        setData(this.u, this.v, this.k);
        initXLabels();
        postInvalidate();
    }

    public void setData(long j, long j2, List<BpDataBean> list) {
        this.u = j;
        this.v = j2;
        this.k = list;
        this.e.reset();
        initXLabels();
        this.o.clear();
        if (this.p > 0) {
            filterData(list);
        } else {
            XLog.i("width=0");
        }
        postInvalidate();
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        this.l = onSelectedListener;
    }

    public static class BpDataBean {
        public int a;
        public int b;
        public int c;
        public int d;
        public long e;

        public BpDataBean(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int getHrv() {
            return this.b;
        }

        public int getHrvX() {
            return this.c;
        }

        public int getHrvY() {
            return this.d;
        }

        public int getMin() {
            return this.a;
        }

        public long getUnixTime() {
            return this.e;
        }

        public void setHrv(int i) {
            this.b = i;
        }

        public void setHrvX(int i) {
            this.c = i;
        }

        public void setHrvY(int i) {
            this.d = i;
        }

        public void setMin(int i) {
            this.a = i;
        }

        public void setUnixTime(long j) {
            this.e = j;
        }

        public BpDataBean(int i, int i2, long j) {
            this.a = i;
            this.b = i2;
            this.e = j;
        }
    }

    public RingSleepHrvChartHomeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = 1440;
        this.i = 250;
        this.j = new int[1440];
        this.k = new ArrayList();
        this.m = 60;
        this.n = new int[0];
        this.o = new ArrayMap();
        this.r = 60;
        this.s = 190;
        this.w = new ArrayList();
        init(context, attributeSet);
    }

    public RingSleepHrvChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = 1440;
        this.i = 250;
        this.j = new int[1440];
        this.k = new ArrayList();
        this.m = 60;
        this.n = new int[0];
        this.o = new ArrayMap();
        this.r = 60;
        this.s = 190;
        this.w = new ArrayList();
        init(context, attributeSet);
    }

    public RingSleepHrvChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.h = 1440;
        this.i = 250;
        this.j = new int[1440];
        this.k = new ArrayList();
        this.m = 60;
        this.n = new int[0];
        this.o = new ArrayMap();
        this.r = 60;
        this.s = 190;
        this.w = new ArrayList();
        init(context, attributeSet);
    }
}
