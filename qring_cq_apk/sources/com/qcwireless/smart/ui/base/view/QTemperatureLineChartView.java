package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.BaseChartView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QTemperatureLineChartView extends BaseChartView {
    public Map B0;
    public TemperatureDataBean C0;
    public Paint b0;
    public Paint c0;
    public Paint d0;
    public Paint e0;
    public Path f0;
    public Path g0;
    public Path h0;
    public int i0;
    public int j0;
    public TemperatureDataBean k0;
    public int[] l0;
    public List m0;
    public List n0;
    public List o0;
    public OnSelectedListener p0;
    public int q0;
    public float[] r0;
    public int[] s0;
    public int[] t0;
    public boolean u0;
    public boolean v0;

    public interface OnSelectedListener {
        void onSelected(TemperatureDataBean temperatureDataBean);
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
    }

    public QTemperatureLineChartView(Context context) {
        super(context);
        this.i0 = 1440;
        this.j0 = 42;
        this.l0 = new int[48];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 80;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.B0 = new ArrayMap();
        init(context, null);
    }

    private void filterData(List<TemperatureDataBean> list, boolean z) {
        for (int i = 0; i < 48; i++) {
            this.m0.add(Integer.valueOf(i * 30));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            TemperatureDataBean temperatureDataBean = list.get(i2);
            this.m0.add(Integer.valueOf(temperatureDataBean.getMin()));
            int min = temperatureDataBean.getMin();
            int i3 = this.g;
            int i4 = this.q0;
            temperatureDataBean.c = ((min * (i3 - (i4 * 2))) / this.i0) + i4;
            temperatureDataBean.d = (this.O - this.Q) - (((temperatureDataBean.getValue() - 15.0f) * (this.O - this.Q)) / 30.0f);
            if (i2 <= 0) {
                temperatureDataBean.setBegin(true);
            } else if (list.get(i2).getMin() - list.get(i2 - 1).getMin() > 30) {
                temperatureDataBean.setBegin(true);
            }
            this.B0.put(temperatureDataBean.getMin() + "", temperatureDataBean);
        }
        this.l0 = new int[this.m0.size()];
        for (int i5 = 0; i5 < this.m0.size(); i5++) {
            this.l0[i5] = ((Integer) this.m0.get(i5)).intValue();
        }
        for (int i6 = 0; i6 < this.o0.size(); i6++) {
            TemperatureDataBean temperatureDataBean2 = (TemperatureDataBean) this.o0.get(i6);
            if (temperatureDataBean2.b >= 20.0f && temperatureDataBean2.b <= 45.0f) {
                if (temperatureDataBean2.e) {
                    this.k0 = temperatureDataBean2;
                    this.f0.moveTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.g0.moveTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.f0.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.g0.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                } else {
                    this.f0.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    this.g0.lineTo(temperatureDataBean2.c, temperatureDataBean2.d);
                    if ((i6 < this.o0.size() - 1 && ((TemperatureDataBean) this.o0.get(i6 + 1)).isBegin()) || i6 == this.o0.size() - 1) {
                        this.g0.lineTo(temperatureDataBean2.c, this.h - this.Q);
                        this.g0.lineTo(this.k0.c, this.h - this.Q);
                        this.g0.lineTo(this.k0.c, temperatureDataBean2.d);
                        this.g0.close();
                    }
                }
            }
        }
        int i7 = this.O;
        int i8 = this.Q;
        int i9 = (i7 - i8) / 30;
        int i10 = ((i7 - i8) * 5) / 30;
        int i11 = ((i7 - i8) * 10) / 30;
        int i12 = ((i7 - i8) * 15) / 30;
        int i13 = ((i7 - i8) * 20) / 30;
        int i14 = ((i7 - i8) * 25) / 30;
        float f = ((i7 - i8) * 30) / 30;
        this.h0.moveTo(this.q0, f);
        this.h0.lineTo(this.g - this.q0, f);
        float f2 = i14;
        this.h0.moveTo(this.q0, f2);
        this.h0.lineTo(this.g - this.q0, f2);
        float f3 = i13;
        this.h0.moveTo(this.q0, f3);
        this.h0.lineTo(this.g - this.q0, f3);
        float f4 = i12;
        this.h0.moveTo(this.q0, f4);
        this.h0.lineTo(this.g - this.q0, f4);
        float f5 = i11;
        this.h0.moveTo(this.q0, f5);
        this.h0.lineTo(this.g - this.q0, f5);
        float f6 = i10;
        this.h0.moveTo(this.q0, f6);
        this.h0.lineTo(this.g - this.q0, f6);
        float f7 = i9;
        this.h0.moveTo(this.q0, f7);
        this.h0.lineTo(this.g - this.q0, f7);
        if (this.o0.size() > 0) {
            if (z) {
                try {
                    List list2 = this.o0;
                    this.q = ((TemperatureDataBean) list2.get(list2.size() - 1)).c;
                    int[] iArr = this.l0;
                    List list3 = this.o0;
                    int iIntValue = getNumberThree(iArr, Integer.valueOf(((TemperatureDataBean) list3.get(list3.size() - 1)).a)).intValue();
                    float f8 = this.o * 1440.0f;
                    int i15 = this.g;
                    int i16 = this.q0;
                    this.L = (int) (f8 / (i15 - (i16 * 2)));
                    this.o = (((i15 - (i16 * 2)) * iIntValue) / 1440) + i16;
                    if (this.p0 != null) {
                        TemperatureDataBean temperatureDataBean3 = (TemperatureDataBean) this.B0.get(iIntValue + "");
                        this.C0 = temperatureDataBean3;
                        this.p0.onSelected(temperatureDataBean3);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                this.q = 720.0f;
                int iIntValue2 = getNumberThree(this.l0, Integer.valueOf((int) 720.0f)).intValue();
                if (this.p0 != null) {
                    TemperatureDataBean temperatureDataBean4 = (TemperatureDataBean) this.B0.get(iIntValue2 + "");
                    this.C0 = temperatureDataBean4;
                    if (temperatureDataBean4 != null) {
                        this.o = temperatureDataBean4.c;
                        this.p0.onSelected(temperatureDataBean4);
                    } else {
                        TemperatureDataBean temperatureDataBean5 = new TemperatureDataBean(720, 0.0f, false);
                        this.C0 = temperatureDataBean5;
                        int i17 = this.g;
                        int i18 = this.q0;
                        float f9 = (((i17 - (i18 * 2)) * 720) / this.i0) + i18;
                        temperatureDataBean5.c = f9;
                        int i19 = this.O;
                        int i20 = this.Q;
                        temperatureDataBean5.d = (i19 - i20) - (((this.h - i20) * 720) / this.j0);
                        this.o = f9;
                        this.p0.onSelected(temperatureDataBean5);
                    }
                }
            }
        } else if (z) {
            if (this.p0 != null) {
                int todayMinNoPlus = new DateUtil().getTodayMinNoPlus();
                TemperatureDataBean temperatureDataBean6 = new TemperatureDataBean(todayMinNoPlus, 0.0f, false);
                this.C0 = temperatureDataBean6;
                int i21 = this.g;
                int i22 = this.q0;
                float f10 = (((i21 - (i22 * 2)) * todayMinNoPlus) / this.i0) + i22;
                temperatureDataBean6.c = f10;
                int i23 = this.O;
                int i24 = this.Q;
                temperatureDataBean6.d = (i23 - i24) - ((todayMinNoPlus * (this.h - i24)) / this.j0);
                this.o = f10;
                this.p0.onSelected(temperatureDataBean6);
            }
        } else if (this.p0 != null) {
            TemperatureDataBean temperatureDataBean7 = new TemperatureDataBean(720, 0.0f, false);
            this.C0 = temperatureDataBean7;
            int i25 = this.g;
            int i26 = this.q0;
            float f11 = (((i25 - (i26 * 2)) * 720) / this.i0) + i26;
            temperatureDataBean7.c = f11;
            int i27 = this.O;
            int i28 = this.Q;
            temperatureDataBean7.d = (i27 - i28) - (((this.h - i28) * 720) / this.j0);
            this.o = f11;
            this.p0.onSelected(temperatureDataBean7);
        }
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.s0 = new int[]{ContextCompat.getColor(context, R.color.q_view_temperature_1), ContextCompat.getColor(context, R.color.q_view_temperature_1), ContextCompat.getColor(context, R.color.q_view_temperature_3)};
        this.t0 = new int[]{ContextCompat.getColor(context, R.color.q_view_temperature_3), ContextCompat.getColor(context, R.color.q_view_temperature_2), ContextCompat.getColor(context, R.color.q_view_temperature_3)};
        Paint paint = new Paint();
        this.b0 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.b0.setAntiAlias(true);
        this.b0.setStrokeJoin(Paint.Join.ROUND);
        this.b0.setPathEffect(new CornerPathEffect(10.0f));
        this.b0.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_2));
        this.b0.setStrokeWidth(dp2px(context, 0.5f));
        Paint paint2 = new Paint();
        this.c0 = paint2;
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        this.c0.setAntiAlias(true);
        this.c0.setPathEffect(new CornerPathEffect(10.0f));
        Paint paint3 = new Paint();
        this.d0 = paint3;
        paint3.setAntiAlias(true);
        this.d0.setColor(ContextCompat.getColor(context, R.color.q_view_temperature_4));
        this.d0.setStrokeWidth(dp2px(context, 0.05f));
        this.d0.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.d0.setStyle(style);
        Paint paint4 = new Paint();
        this.e0 = paint4;
        paint4.setAntiAlias(true);
        this.e0.setStyle(style2);
        this.e0.setStrokeCap(Paint.Cap.ROUND);
        this.f0 = new Path();
        this.g0 = new Path();
        this.h0 = new Path();
        initAttr(context, attributeSet);
        initPublic(context, attributeSet);
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.qc_chart);
            this.x = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_ball, -16777216);
            this.w = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_line, -16777216);
            this.z = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_text_down_value, -16777216);
            this.u = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_value, -16777216);
            this.v = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_value_selected, -1);
            this.y = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_bg_selected, -16777216);
            this.J = typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_value_min, this.P);
            this.K = typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_value_max, 86400);
            this.L = typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_value_selected, 43200);
            this.O = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_line_height, 185));
            this.Q = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_bottom_offset, 30));
            typedArrayObtainStyledAttributes.recycle();
            initPublic(context, attributeSet);
        }
    }

    private void initXLabels() {
        this.n0.clear();
        int i = (this.g - (this.q0 * 2)) / 8;
        BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
        xTextChange.setLabel("00:00");
        xTextChange.setX(this.q0 - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange.setY(this.O - (this.t / 2.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.q0 + i);
        this.n0.add(xTextChange);
        BaseChartView.XTextChange xTextChange2 = new BaseChartView.XTextChange();
        xTextChange2.setLabel("06:00");
        xTextChange2.setX((this.q0 + (i * 2)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange2.setY(this.O - (this.t / 2.0f));
        xTextChange2.setMin(this.q0 + i);
        int i2 = i * 3;
        xTextChange2.setMax(this.q0 + i2);
        this.n0.add(xTextChange2);
        BaseChartView.XTextChange xTextChange3 = new BaseChartView.XTextChange();
        xTextChange3.setLabel("12:00");
        xTextChange3.setX((this.q0 + (i * 4)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange3.setY(this.O - (this.t / 2.0f));
        xTextChange3.setMin(this.q0 + i2);
        int i3 = i * 5;
        xTextChange3.setMax(this.q0 + i3);
        this.n0.add(xTextChange3);
        BaseChartView.XTextChange xTextChange4 = new BaseChartView.XTextChange();
        xTextChange4.setLabel("18:00");
        xTextChange4.setX((this.q0 + (i * 6)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange4.setY(this.O - (this.t / 2.0f));
        xTextChange4.setMin(this.q0 + i3);
        int i4 = i * 7;
        xTextChange4.setMax(this.q0 + i4);
        this.n0.add(xTextChange4);
        BaseChartView.XTextChange xTextChange5 = new BaseChartView.XTextChange();
        xTextChange5.setLabel("00:00");
        xTextChange5.setX((this.q0 + (i * 8)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange5.setY(this.O - (this.t / 2.0f));
        xTextChange5.setMin(this.q0 + i4);
        xTextChange5.setMax(this.q0 + (i * 9));
        this.n0.add(xTextChange5);
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseChartView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.l;
        this.j = (f * 2.0f) + 5.0f;
        float f2 = this.k;
        this.m = (f - f2) + f2;
        this.n = f2 * 2.0f;
        for (BaseChartView.XTextChange xTextChange : this.n0) {
            if (this.o <= xTextChange.getMin() || this.o > xTextChange.getMax()) {
                canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.E);
            } else {
                canvas.drawText(xTextChange.c, xTextChange.d, this.O - this.n, this.E);
            }
        }
        int i = this.g;
        this.c0.setShader(new LinearGradient(i, 0.0f, i, this.h - (this.Q * 2), this.s0, this.r0, Shader.TileMode.CLAMP));
        if (this.o0.size() > 1) {
            canvas.drawPath(this.g0, this.c0);
            canvas.drawPath(this.f0, this.b0);
        }
        for (int i2 = 0; i2 < this.o0.size(); i2++) {
            TemperatureDataBean temperatureDataBean = (TemperatureDataBean) this.o0.get(i2);
            if (temperatureDataBean.isBegin()) {
                canvas.drawCircle(temperatureDataBean.c, temperatureDataBean.d, dp2px(this.a, 0.5f), this.b0);
            }
        }
        float f3 = this.o;
        this.G.setShader(new LinearGradient(f3, this.O - this.Q, f3, 60.0f, this.t0, (float[]) null, Shader.TileMode.CLAMP));
        this.G.setStrokeWidth(3.0f);
        canvas.drawPath(this.h0, this.d0);
        this.E.setTextSize(dp2px(this.a, 10.0f));
        int i3 = this.O;
        int i4 = this.Q;
        int i5 = (i3 - i4) / 30;
        int i6 = ((i3 - i4) * 5) / 30;
        int i7 = ((i3 - i4) * 10) / 30;
        int i8 = ((i3 - i4) * 15) / 30;
        int i9 = ((i3 - i4) * 20) / 30;
        int i10 = ((i3 - i4) * 25) / 30;
        int i11 = ((i3 - i4) * 30) / 30;
        if (this.u0) {
            canvas.drawText("59", this.g - getTextWidth(this.E, "00000"), i11 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("68", this.g - getTextWidth(this.E, "00000"), i10 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("77", this.g - getTextWidth(this.E, "00000"), i9 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("86", this.g - getTextWidth(this.E, "00000"), i8 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("95", this.g - getTextWidth(this.E, "00000"), i7 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("104", this.g - getTextWidth(this.E, "00000"), i6 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("113", this.g - getTextWidth(this.E, "00000"), i5 + (getTextHeight(this.E, "00") / 2.0f), this.E);
        } else {
            canvas.drawText("15", this.g - getTextWidth(this.E, "0000"), i11 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("20", this.g - getTextWidth(this.E, "0000"), i10 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("25", this.g - getTextWidth(this.E, "0000"), i9 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("30", this.g - getTextWidth(this.E, "0000"), i8 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("35", this.g - getTextWidth(this.E, "0000"), i7 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("40", this.g - getTextWidth(this.E, "0000"), i6 + (getTextHeight(this.E, "00") / 2.0f), this.E);
            canvas.drawText("45", this.g - getTextWidth(this.E, "0000"), i5 + (getTextHeight(this.E, "00") / 2.0f), this.E);
        }
        float f4 = this.o;
        canvas.drawLine(f4, this.O - this.Q, f4, 60.0f, this.G);
        if (this.C0 != null) {
            this.e0.setColor(ContextCompat.getColor(this.a, R.color.color_000000));
            TemperatureDataBean temperatureDataBean2 = this.C0;
            canvas.drawCircle(temperatureDataBean2.c, temperatureDataBean2.d + dp2px(this.a, 1.0f), dp2px(this.a, 4.0f), this.e0);
            this.e0.setColor(ContextCompat.getColor(this.a, R.color.q_view_temperature_2));
            TemperatureDataBean temperatureDataBean3 = this.C0;
            canvas.drawCircle(temperatureDataBean3.c, temperatureDataBean3.d + dp2px(this.a, 1.0f), dp2px(this.a, 3.0f), this.e0);
        }
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseChartView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c = getPaddingStart();
        this.d = getPaddingEnd();
        this.e = getPaddingTop();
        this.f = getPaddingBottom();
        this.j = 0.0f;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.g = getMySize(this.i, i);
        if (getLayoutParams().height == -2) {
            this.h = this.i;
        } else {
            this.h = getMySize(this.i, i2);
        }
        setMeasuredDimension(this.g, this.h);
        this.i = (int) dp2px(this.a, 200.0f);
        this.q = 720.0f;
        initXLabels();
        filterData(this.o0, this.v0);
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.o = motionEvent.getX();
            getParent().requestDisallowInterceptTouchEvent(true);
            this.M.start();
            int i = (int) ((this.o * 1440.0f) / this.g);
            this.L = i;
            int iIntValue = getNumberThree(this.l0, Integer.valueOf(i)).intValue();
            int i2 = this.g;
            int i3 = this.q0;
            this.o = (((i2 - (i3 * 2)) * iIntValue) / 1440) + i3;
            TemperatureDataBean temperatureDataBean = (TemperatureDataBean) this.B0.get(iIntValue + "");
            this.C0 = temperatureDataBean;
            OnSelectedListener onSelectedListener = this.p0;
            if (onSelectedListener != null) {
                if (temperatureDataBean == null) {
                    onSelectedListener.onSelected(new TemperatureDataBean(iIntValue, 0.0f, false));
                } else {
                    onSelectedListener.onSelected(temperatureDataBean);
                }
            }
            postInvalidate();
        } else if (action == 1) {
            this.N.start();
        } else if (action == 2) {
            float x = motionEvent.getX();
            this.o = x;
            int i4 = (int) ((x * 1440.0f) / this.g);
            this.L = i4;
            int iIntValue2 = getNumberThree(this.l0, Integer.valueOf(i4)).intValue();
            int i5 = this.g;
            int i6 = this.q0;
            this.o = (((i5 - (i6 * 2)) * iIntValue2) / 1440) + i6;
            TemperatureDataBean temperatureDataBean2 = (TemperatureDataBean) this.B0.get(iIntValue2 + "");
            this.C0 = temperatureDataBean2;
            OnSelectedListener onSelectedListener2 = this.p0;
            if (onSelectedListener2 != null) {
                if (temperatureDataBean2 == null) {
                    onSelectedListener2.onSelected(new TemperatureDataBean(iIntValue2, 0.0f, false));
                } else {
                    onSelectedListener2.onSelected(temperatureDataBean2);
                }
            }
            postInvalidate();
        }
        return true;
    }

    public void setData(List<TemperatureDataBean> list, boolean z, boolean z2) {
        this.v0 = z;
        this.u0 = z2;
        this.o0 = list;
        this.C0 = null;
        this.f0.reset();
        this.m0.clear();
        this.g0.reset();
        this.B0.clear();
        if (this.g > 0) {
            filterData(list, z);
        }
        postInvalidate();
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        this.p0 = onSelectedListener;
    }

    public QTemperatureLineChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i0 = 1440;
        this.j0 = 42;
        this.l0 = new int[48];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 80;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.B0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QTemperatureLineChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i0 = 1440;
        this.j0 = 42;
        this.l0 = new int[48];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 80;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.B0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QTemperatureLineChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i0 = 1440;
        this.j0 = 42;
        this.l0 = new int[48];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 80;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.B0 = new ArrayMap();
        init(context, attributeSet);
    }
}
