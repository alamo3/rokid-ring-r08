package com.qcwireless.smart.ui.base.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.BaseChartView;
import com.qcwireless.smart.ui.base.view.animator.ChartAnimator;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QPressureBarChart extends BaseChartView {
    public List b0;
    public Map c0;
    public List d0;
    public int e0;
    public int f0;
    public int[] g0;
    public OnSelectedListener h0;
    public int i0;
    public DecimalFormat j0;
    public PressureDataBean k0;
    public ChartAnimator l0;

    public interface OnSelectedListener {
        void onSelected(PressureDataBean pressureDataBean);
    }

    public static class PressureDataBean {
        public long a;
        public int b;

        public PressureDataBean(long j, int i) {
            this.a = j;
            this.b = i;
        }

        public int getSteps() {
            return this.b;
        }

        public long getTimeStamp() {
            return this.a;
        }

        public void setSteps(int i) {
            this.b = i;
        }

        public void setTimeStamp(long j) {
            this.a = j;
        }
    }

    public QPressureBarChart(Context context) {
        super(context);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 110;
        this.f0 = 100;
        this.g0 = new int[48];
        this.i0 = 100;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        DecimalFormat decimalFormat = new DecimalFormat("0.0", new DecimalFormatSymbols(Locale.US));
        this.j0 = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        for (int i = 0; i < 48; i++) {
            int i2 = i * 1800;
            this.g0[i] = i2;
            this.c0.put(i2 + "", new PressureDataBean(i2, 0));
        }
        initAttr(context, attributeSet);
        this.l0 = new ChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.base.view.QPressureBarChart.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                QPressureBarChart.this.postInvalidate();
            }
        });
        this.H.setStrokeWidth(dp2px(context, 0.05f));
        this.H.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.H.setStyle(Paint.Style.STROKE);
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
            this.Q = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_bottom_offset, 20));
            typedArrayObtainStyledAttributes.recycle();
            initPublic(context, attributeSet);
        }
    }

    private void initXLabels() {
        this.d0.clear();
        int i = (this.g - (this.i0 * 2)) / 8;
        BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
        xTextChange.setLabel("00:00");
        xTextChange.setX(this.i0 - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange.setY(this.O - (this.t / 2.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.i0 + i);
        this.d0.add(xTextChange);
        BaseChartView.XTextChange xTextChange2 = new BaseChartView.XTextChange();
        xTextChange2.setLabel("06:00");
        xTextChange2.setX((this.i0 + (i * 2)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange2.setY(this.O - (this.t / 2.0f));
        xTextChange2.setMin(this.i0 + i);
        int i2 = i * 3;
        xTextChange2.setMax(this.i0 + i2);
        this.d0.add(xTextChange2);
        BaseChartView.XTextChange xTextChange3 = new BaseChartView.XTextChange();
        xTextChange3.setLabel("12:00");
        xTextChange3.setX((this.i0 + (i * 4)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange3.setY(this.O - (this.t / 2.0f));
        xTextChange3.setMin(this.i0 + i2);
        int i3 = i * 5;
        xTextChange3.setMax(this.i0 + i3);
        this.d0.add(xTextChange3);
        BaseChartView.XTextChange xTextChange4 = new BaseChartView.XTextChange();
        xTextChange4.setLabel("18:00");
        xTextChange4.setX((this.i0 + (i * 6)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange4.setY(this.O - (this.t / 2.0f));
        xTextChange4.setMin(this.i0 + i3);
        int i4 = i * 7;
        xTextChange4.setMax(this.i0 + i4);
        this.d0.add(xTextChange4);
        BaseChartView.XTextChange xTextChange5 = new BaseChartView.XTextChange();
        xTextChange5.setLabel("23:59");
        xTextChange5.setX((this.i0 + r0) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange5.setY(this.O - (this.t / 2.0f));
        xTextChange5.setMin(this.i0 + i4);
        xTextChange5.setMax(this.i0 + (i * 8));
        this.d0.add(xTextChange5);
    }

    public List<PressureDataBean> getData() {
        return this.b0;
    }

    public OnSelectedListener getListener() {
        return this.h0;
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseChartView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.l;
        this.j = (f * 2.0f) + 5.0f;
        float f2 = this.k;
        this.m = (f - f2) + f2;
        this.n = f2 * 2.0f;
        for (BaseChartView.XTextChange xTextChange : this.d0) {
            if (this.o <= xTextChange.getMin() || this.o > xTextChange.getMax()) {
                canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.E);
            } else {
                canvas.drawText(xTextChange.c, xTextChange.d, this.O - this.n, this.E);
            }
        }
        String str = this.L != 0 ? this.L + "" : "";
        float textWidth = this.o - (getTextWidth(this.D, str) / 2.0f);
        float textWidth2 = this.o + (getTextWidth(this.D, str) / 2.0f);
        if (textWidth <= 0.0f) {
            textWidth2 = getTextWidth(this.D, str);
        }
        if (textWidth2 >= this.g) {
            getTextWidth(this.D, str);
        }
        int i = this.i0;
        int i2 = this.O;
        int i3 = this.Q;
        canvas.drawLine(i, (i2 - i3) + 2, this.g - i, (i2 - i3) + 2, this.H);
        canvas.drawText("0", this.g - getTextWidth(this.H, "000"), (this.O - this.Q) + 8, this.E);
        int i4 = this.i0;
        int i5 = this.O;
        int i6 = this.Q;
        int i7 = this.f0;
        int i8 = this.e0;
        canvas.drawLine(i4, (i5 - i6) - (((i7 / 5) * (i5 - i6)) / i8), this.g - i4, (i5 - i6) - (((i7 / 5) * (i5 - i6)) / i8), this.H);
        int i9 = this.i0;
        int i10 = this.O;
        int i11 = this.Q;
        int i12 = this.f0;
        int i13 = this.e0;
        canvas.drawLine(i9, (i10 - i11) - ((((i12 / 5) * 2) * (i10 - i11)) / i13), this.g - i9, (i10 - i11) - ((((i12 / 5) * 2) * (i10 - i11)) / i13), this.H);
        int i14 = this.i0;
        int i15 = this.O;
        int i16 = this.Q;
        int i17 = this.f0;
        int i18 = this.e0;
        canvas.drawLine(i14, (i15 - i16) - ((((i17 / 5) * 3) * (i15 - i16)) / i18), this.g - i14, (i15 - i16) - ((((i17 / 5) * 3) * (i15 - i16)) / i18), this.H);
        int i19 = this.i0;
        int i20 = this.O;
        int i21 = this.Q;
        int i22 = this.f0;
        int i23 = this.e0;
        canvas.drawLine(i19, (i20 - i21) - ((((i22 / 5) * 4) * (i20 - i21)) / i23), this.g - i19, (i20 - i21) - ((((i22 / 5) * 4) * (i20 - i21)) / i23), this.H);
        int i24 = this.i0;
        int i25 = this.O;
        int i26 = this.Q;
        int i27 = this.f0;
        int i28 = this.e0;
        canvas.drawLine(i24, (i25 - i26) - ((((i27 / 5) * 5) * (i25 - i26)) / i28), this.g - i24, (i25 - i26) - ((((i27 / 5) * 5) * (i25 - i26)) / i28), this.H);
        float textWidth3 = this.g - getTextWidth(this.H, "0000");
        int i29 = this.O;
        int i30 = this.Q;
        canvas.drawText("20", textWidth3, (i29 - i30) - (((this.f0 / 5) * (i29 - i30)) / this.e0), this.E);
        float textWidth4 = this.g - getTextWidth(this.H, "0000");
        int i31 = this.O;
        int i32 = this.Q;
        canvas.drawText("40", textWidth4, (i31 - i32) - ((((this.f0 / 5) * 2) * (i31 - i32)) / this.e0), this.E);
        float textWidth5 = this.g - getTextWidth(this.H, "0000");
        int i33 = this.O;
        int i34 = this.Q;
        canvas.drawText("60", textWidth5, (i33 - i34) - ((((this.f0 / 5) * 3) * (i33 - i34)) / this.e0), this.E);
        float textWidth6 = this.g - getTextWidth(this.H, "0000");
        int i35 = this.O;
        int i36 = this.Q;
        canvas.drawText("80", textWidth6, (i35 - i36) - ((((this.f0 / 5) * 4) * (i35 - i36)) / this.e0), this.E);
        float textWidth7 = this.g - getTextWidth(this.H, "0000");
        int i37 = this.O;
        int i38 = this.Q;
        canvas.drawText("100", textWidth7, (i37 - i38) - ((((this.f0 / 5) * 5) * (i37 - i38)) / this.e0), this.E);
        for (PressureDataBean pressureDataBean : this.b0) {
            if (pressureDataBean.getSteps() != 0) {
                this.F.setStrokeCap(Paint.Cap.ROUND);
                int steps = (pressureDataBean.getSteps() * (this.O - this.Q)) / this.e0;
                if (steps < 1) {
                    steps = 1;
                }
                int phaseY = (int) (steps * this.l0.getPhaseY());
                long timeStamp = pressureDataBean.getTimeStamp();
                int i39 = this.g;
                int i40 = this.i0;
                float f3 = ((timeStamp * ((long) (i39 - (i40 * 2)))) / 86400) + ((long) i40);
                float f4 = this.O - this.Q;
                long timeStamp2 = pressureDataBean.getTimeStamp();
                int i41 = this.g;
                int i42 = this.i0;
                canvas.drawLine(f3, f4, ((timeStamp2 * ((long) (i41 - (i42 * 2)))) / 86400) + ((long) i42), (this.O - this.Q) - phaseY, this.F);
            }
        }
        int[] iArr = {SkinCompatResources.getColor(this.a, R.color.pressure_common_16), SkinCompatResources.getColor(this.a, R.color.pressure_common_15), SkinCompatResources.getColor(this.a, R.color.pressure_common_16)};
        float f5 = this.o;
        this.G.setShader(new LinearGradient(f5, this.O - this.Q, f5, 60.0f, iArr, (float[]) null, Shader.TileMode.CLAMP));
        this.G.setStrokeWidth(2.0f);
        float f6 = this.o;
        canvas.drawLine(f6, this.O - this.Q, f6, 60.0f, this.G);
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
        float hour = new DateUtil().getHour() * 3600;
        this.q = hour;
        int iIntValue = getNumberThree(this.g0, Integer.valueOf((int) hour)).intValue();
        int i3 = this.g;
        int i4 = this.i0;
        this.o = (((i3 - (i4 * 2)) * iIntValue) / 86400) + i4;
        if (this.c0.get(iIntValue + "") != null) {
            PressureDataBean pressureDataBean = (PressureDataBean) this.c0.get(iIntValue + "");
            this.k0 = pressureDataBean;
            this.L = pressureDataBean.getSteps();
        } else {
            this.k0 = new PressureDataBean(r4.getHour() * 3600, 0);
            this.L = 0;
        }
        initXLabels();
        this.p = (this.g - this.k) - getTextWidth(this.H, "000");
        if (this.b0.size() > 0) {
            setData(this.b0);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            float x = motionEvent.getX();
            this.o = x;
            int i = this.i0;
            if (x < i) {
                this.o = i;
            }
            float f = this.o;
            float f2 = this.p;
            if (f > f2) {
                this.o = f2;
            }
            this.M.start();
            int i2 = (int) (((this.o - this.i0) * 86400.0f) / (this.g - (r0 * 2)));
            this.L = i2;
            int iIntValue = getNumberThree(this.g0, Integer.valueOf(i2)).intValue();
            int i3 = this.g;
            int i4 = this.i0;
            this.o = (((i3 - (i4 * 2)) * iIntValue) / 86400) + i4;
            if (this.c0.get(iIntValue + "") != null) {
                PressureDataBean pressureDataBean = (PressureDataBean) this.c0.get(iIntValue + "");
                this.k0 = pressureDataBean;
                this.L = pressureDataBean.getSteps();
            } else {
                this.L = 0;
            }
            postInvalidate();
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.N.start();
        } else if (action == 2) {
            float x2 = motionEvent.getX();
            this.o = x2;
            float f3 = this.r;
            if (x2 < f3) {
                this.o = f3;
            }
            float f4 = this.o;
            float f5 = this.p;
            if (f4 > f5) {
                this.o = f5;
            }
            int i5 = (int) (((this.o - this.i0) * 86400.0f) / (this.g - (r0 * 2)));
            this.L = i5;
            int iIntValue2 = getNumberThree(this.g0, Integer.valueOf(i5)).intValue();
            int i6 = this.g;
            int i7 = this.i0;
            this.o = (((i6 - (i7 * 2)) * iIntValue2) / 86400) + i7;
            if (this.c0.get(iIntValue2 + "") != null) {
                PressureDataBean pressureDataBean2 = (PressureDataBean) this.c0.get(iIntValue2 + "");
                this.k0 = pressureDataBean2;
                this.L = pressureDataBean2.getSteps();
            } else {
                this.L = 0;
            }
            postInvalidate();
        }
        OnSelectedListener onSelectedListener = this.h0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.k0);
        }
        return true;
    }

    public void setData(List<PressureDataBean> list) {
        this.b0 = list;
        this.f0 = 100;
        for (int i = 0; i < list.size(); i++) {
            this.c0.put(list.get(i).getTimeStamp() + "", list.get(i));
        }
        float todayMin = new DateUtil().getTodayMin() * 60;
        this.q = todayMin;
        int iIntValue = getNumberThree(this.g0, Integer.valueOf((int) todayMin)).intValue();
        int i2 = this.g;
        int i3 = this.i0;
        this.o = (((i2 - (i3 * 2)) * iIntValue) / 86400) + i3;
        if (this.c0.get(iIntValue + "") != null) {
            PressureDataBean pressureDataBean = (PressureDataBean) this.c0.get(iIntValue + "");
            this.k0 = pressureDataBean;
            this.L = pressureDataBean.getSteps();
        } else {
            this.k0 = new PressureDataBean(43200L, 0);
            this.L = 0;
        }
        OnSelectedListener onSelectedListener = this.h0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.k0);
        }
        postInvalidate();
        this.l0.animateY(1000);
    }

    public void setListener(OnSelectedListener onSelectedListener) {
        this.h0 = onSelectedListener;
    }

    public QPressureBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 110;
        this.f0 = 100;
        this.g0 = new int[48];
        this.i0 = 100;
        init(context, attributeSet);
    }

    public QPressureBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 110;
        this.f0 = 100;
        this.g0 = new int[48];
        this.i0 = 100;
        init(context, attributeSet);
    }

    public QPressureBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 110;
        this.f0 = 100;
        this.g0 = new int[48];
        this.i0 = 100;
        init(context, attributeSet);
    }
}
