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
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QTemperatureLineChartView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class RingSleepTemperatureLineChartView extends BaseView {
    public List A;
    public int B;
    public float[] C;
    public int[] D;
    public int[] E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public Context K;
    public Paint L;
    public float M;
    public float N;
    public long O;
    public long P;
    public boolean Q;
    public boolean R;
    public Map S;
    public QTemperatureLineChartView.TemperatureDataBean T;
    public Paint o;
    public Paint p;
    public Paint q;
    public Paint r;
    public Path s;
    public Path t;
    public int u;
    public int v;
    public TemperatureDataBean w;
    public int[] x;
    public List y;
    public List z;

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

    public RingSleepTemperatureLineChartView(Context context) {
        super(context);
        this.u = 1440;
        this.v = 42;
        this.x = new int[48];
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = 80;
        this.C = new float[]{0.1f, 0.1f, 2.0f};
        this.D = new int[0];
        this.E = new int[0];
        this.H = 50;
        this.I = 185;
        this.J = 30;
        this.M = 0.0f;
        this.N = 46.0f;
        this.S = new ArrayMap();
        this.K = context;
        init(context, null);
    }

    private void filterData(List<TemperatureDataBean> list) {
        for (int i = 0; i < 48; i++) {
            this.y.add(Integer.valueOf(i * 30));
        }
        int size = list.size();
        if (list.size() == 0) {
            size = 1;
        }
        int i2 = (this.F - (this.B * 2)) / size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            TemperatureDataBean temperatureDataBean = list.get(i3);
            if (temperatureDataBean.b >= this.M) {
                this.M = temperatureDataBean.b;
            }
            if (temperatureDataBean.b <= this.N) {
                this.N = temperatureDataBean.b;
            }
            this.y.add(Integer.valueOf(temperatureDataBean.getMin()));
            temperatureDataBean.c = (i2 * i3) + this.B;
            temperatureDataBean.d = (this.I - this.H) - (((temperatureDataBean.getValue() - 15.0f) * (this.I - this.H)) / 30.0f);
            if (i3 <= 0) {
                temperatureDataBean.setBegin(true);
            } else if (list.get(i3).getMin() - list.get(i3 - 1).getMin() > 30) {
                temperatureDataBean.setBegin(true);
            }
            this.S.put(temperatureDataBean.getMin() + "", temperatureDataBean);
        }
        this.x = new int[this.y.size()];
        for (int i4 = 0; i4 < this.y.size(); i4++) {
            this.x[i4] = ((Integer) this.y.get(i4)).intValue();
        }
        for (int i5 = 0; i5 < this.A.size(); i5++) {
            TemperatureDataBean temperatureDataBean2 = (TemperatureDataBean) this.A.get(i5);
            if (temperatureDataBean2.b >= 20.0f && temperatureDataBean2.b <= 45.0f) {
                if (temperatureDataBean2.e) {
                    this.w = temperatureDataBean2;
                    this.s.moveTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.s.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                } else {
                    this.s.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                }
            }
        }
        float f = ((this.I - this.H) * 15) / 30;
        this.t.moveTo(this.B, f);
        this.t.lineTo(this.F - this.B, f);
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.D = new int[]{ContextCompat.getColor(context, R.color.q_view_temperature_1), ContextCompat.getColor(context, R.color.q_view_temperature_1), ContextCompat.getColor(context, R.color.q_view_temperature_3)};
        this.E = new int[]{ContextCompat.getColor(context, R.color.q_view_temperature_3), ContextCompat.getColor(context, R.color.q_view_temperature_2), ContextCompat.getColor(context, R.color.q_view_temperature_3)};
        Paint paint = new Paint();
        this.o = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.o.setAntiAlias(true);
        this.o.setStrokeJoin(Paint.Join.ROUND);
        this.o.setPathEffect(new CornerPathEffect(10.0f));
        this.o.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_4));
        this.o.setStrokeWidth(dp2px(context, 0.5f));
        Paint paint2 = new Paint();
        this.p = paint2;
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        this.p.setAntiAlias(true);
        this.p.setPathEffect(new CornerPathEffect(10.0f));
        Paint paint3 = new Paint();
        this.q = paint3;
        paint3.setAntiAlias(true);
        this.q.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_4));
        this.q.setStrokeWidth(dp2px(context, 0.05f));
        this.q.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.q.setStyle(style);
        Paint paint4 = new Paint();
        this.L = paint4;
        paint4.setAntiAlias(true);
        this.L.setStyle(style2);
        this.L.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_6));
        this.L.setStrokeWidth(2.0f);
        this.L.setTextSize(dp2px(context, 10.0f));
        Paint paint5 = new Paint();
        this.r = paint5;
        paint5.setAntiAlias(true);
        this.r.setStyle(style2);
        this.r.setStrokeCap(Paint.Cap.ROUND);
        this.s = new Path();
        this.t = new Path();
        this.I = (int) dp2px(context, 185.0f);
    }

    private void initXLabels() {
        if (this.O <= 0 || this.P <= 0) {
            this.z.clear();
            return;
        }
        this.z.clear();
        int i = (this.F - (this.B * 2)) / 8;
        XTextChange xTextChange = new XTextChange();
        xTextChange.setLabel(new DateUtil(this.O, true).getHHmmDate());
        xTextChange.setX(this.B);
        xTextChange.setY((this.I - this.H) - dp2px(this.K, 10.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.B + i);
        this.z.add(xTextChange);
        XTextChange xTextChange2 = new XTextChange();
        xTextChange2.setLabel(new DateUtil(this.P, true).getHHmmDate());
        xTextChange2.setX((this.F - this.B) - getTextWidth(this.L, "00000"));
        xTextChange2.setY((this.I - this.H) - dp2px(this.K, 10.0f));
        xTextChange2.setMin(this.B + i);
        xTextChange2.setMax(this.B + (i * 3));
        this.z.add(xTextChange2);
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseView
    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseView
    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseView
    public float getTextHeight(Paint paint, String str) {
        paint.getTextBounds(str, 0, str.length(), new Rect());
        return r0.height();
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseView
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
        int i = this.F;
        this.p.setShader(new LinearGradient(i, 0.0f, i, this.G, this.D, this.C, Shader.TileMode.CLAMP));
        this.o.setStrokeWidth(dp2px(this.K, 0.5f));
        this.o.setColor(ContextCompat.getColor(this.K, R.color.q_view_temperature_4));
        if (this.A.size() > 1) {
            canvas.drawPath(this.s, this.o);
        }
        this.R = false;
        this.Q = false;
        for (int i2 = 0; i2 < this.A.size(); i2++) {
            TemperatureDataBean temperatureDataBean = (TemperatureDataBean) this.A.get(i2);
            if (temperatureDataBean.b == this.N && !this.R) {
                this.R = true;
                this.o.setStrokeWidth(dp2px(this.K, 4.0f));
                this.o.setColor(SkinCompatResources.getColor(this.K, R.color.ring_sleep_temp_1));
                canvas.drawCircle(temperatureDataBean.c, temperatureDataBean.d, dp2px(this.K, 2.0f), this.o);
            }
            if (temperatureDataBean.b == this.M && !this.Q) {
                this.Q = true;
                this.o.setStrokeWidth(dp2px(this.K, 4.0f));
                this.o.setColor(SkinCompatResources.getColor(this.K, R.color.ring_sleep_temp_2));
                canvas.drawCircle(temperatureDataBean.c, temperatureDataBean.d, dp2px(this.K, 2.0f), this.o);
            }
        }
        canvas.drawPath(this.t, this.q);
        this.L.setTextSize(dp2px(this.K, 10.0f));
        for (XTextChange xTextChange : this.z) {
            canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.L);
        }
        this.L.setStrokeWidth(dp2px(this.K, 2.0f));
        canvas.drawLine(this.B, (this.I - this.H) - dp2px(this.K, 25.0f), this.F - this.B, (this.I - this.H) - dp2px(this.K, 25.0f), this.L);
        int i3 = this.F;
        int i4 = this.B;
        int i5 = (i3 - i4) / 4;
        canvas.drawLine(i4, (this.I - this.H) - dp2px(this.K, 25.0f), this.B, (this.I - this.H) - dp2px(this.K, 20.0f), this.L);
        canvas.drawLine(this.B + i5, (this.I - this.H) - dp2px(this.K, 25.0f), this.B + i5, (this.I - this.H) - dp2px(this.K, 20.0f), this.L);
        int i6 = i5 * 2;
        canvas.drawLine(this.B + i6, (this.I - this.H) - dp2px(this.K, 25.0f), this.B + i6, (this.I - this.H) - dp2px(this.K, 20.0f), this.L);
        int i7 = i5 * 3;
        canvas.drawLine(this.B + i7, (this.I - this.H) - dp2px(this.K, 25.0f), this.B + i7, (this.I - this.H) - dp2px(this.K, 20.0f), this.L);
        canvas.drawLine(this.F - this.B, (this.I - this.H) - dp2px(this.K, 25.0f), this.F - this.B, (this.I - this.H) - dp2px(this.K, 20.0f), this.L);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.F = getMySize(this.J, i);
        if (getLayoutParams().height == -2) {
            this.G = this.J;
        } else {
            this.G = getMySize(this.J, i2);
        }
        setMeasuredDimension(this.F, this.G);
        this.J = (int) dp2px(this.K, 200.0f);
        filterData(this.A);
        initXLabels();
        postInvalidate();
    }

    public float px2dp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void setData(List<TemperatureDataBean> list, long j, long j2) {
        this.O = j;
        this.P = j2;
        this.A = list;
        this.M = 0.0f;
        this.N = 46.0f;
        this.R = false;
        this.Q = false;
        this.T = null;
        this.s.reset();
        initXLabels();
        this.y.clear();
        this.S.clear();
        if (this.F > 0) {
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

    public RingSleepTemperatureLineChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = 1440;
        this.v = 42;
        this.x = new int[48];
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = 80;
        this.C = new float[]{0.1f, 0.1f, 2.0f};
        this.D = new int[0];
        this.E = new int[0];
        this.H = 50;
        this.I = 185;
        this.J = 30;
        this.M = 0.0f;
        this.N = 46.0f;
        this.S = new ArrayMap();
        this.K = context;
        init(context, attributeSet);
    }

    public RingSleepTemperatureLineChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = 1440;
        this.v = 42;
        this.x = new int[48];
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = 80;
        this.C = new float[]{0.1f, 0.1f, 2.0f};
        this.D = new int[0];
        this.E = new int[0];
        this.H = 50;
        this.I = 185;
        this.J = 30;
        this.M = 0.0f;
        this.N = 46.0f;
        this.S = new ArrayMap();
        this.K = context;
        init(context, attributeSet);
    }

    public RingSleepTemperatureLineChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.u = 1440;
        this.v = 42;
        this.x = new int[48];
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = 80;
        this.C = new float[]{0.1f, 0.1f, 2.0f};
        this.D = new int[0];
        this.E = new int[0];
        this.H = 50;
        this.I = 185;
        this.J = 30;
        this.M = 0.0f;
        this.N = 46.0f;
        this.S = new ArrayMap();
        this.K = context;
        init(context, attributeSet);
    }
}
