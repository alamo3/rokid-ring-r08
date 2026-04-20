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
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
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

/* JADX INFO: loaded from: classes4.dex */
public class RingDistanceBarChart extends BaseChartView {
    public List b0;
    public Map c0;
    public List d0;
    public int e0;
    public int[] f0;
    public OnSelectedListener g0;
    public int h0;
    public DecimalFormat i0;
    public StepDataBean j0;
    public ChartAnimator k0;
    public boolean l0;
    public float m0;
    public float n0;
    public boolean o0;

    public interface OnSelectedListener {
        void onSelected(StepDataBean stepDataBean);
    }

    public RingDistanceBarChart(Context context) {
        super(context);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[24];
        this.h0 = 100;
        this.m0 = 0.0f;
        this.n0 = 0.0f;
        this.o0 = false;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        DecimalFormat decimalFormat = new DecimalFormat("0.0", new DecimalFormatSymbols(Locale.US));
        this.i0 = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        for (int i = 0; i < 24; i++) {
            this.f0[i] = i * 3600;
        }
        initAttr(context, attributeSet);
        this.k0 = new ChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.base.view.RingDistanceBarChart.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingDistanceBarChart.this.postInvalidate();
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
            this.Q = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_bottom_offset, 30));
            typedArrayObtainStyledAttributes.recycle();
            initPublic(context, attributeSet);
        }
    }

    private void initXLabels() {
        this.d0.clear();
        int i = (this.g - (this.h0 * 2)) / 8;
        BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
        xTextChange.setLabel("00:00");
        xTextChange.setX(this.h0 - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange.setY(this.O - (this.t / 2.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.h0 + i);
        this.d0.add(xTextChange);
        BaseChartView.XTextChange xTextChange2 = new BaseChartView.XTextChange();
        xTextChange2.setLabel("06:00");
        xTextChange2.setX((this.h0 + (i * 2)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange2.setY(this.O - (this.t / 2.0f));
        xTextChange2.setMin(this.h0 + i);
        int i2 = i * 3;
        xTextChange2.setMax(this.h0 + i2);
        this.d0.add(xTextChange2);
        BaseChartView.XTextChange xTextChange3 = new BaseChartView.XTextChange();
        xTextChange3.setLabel("12:00");
        xTextChange3.setX((this.h0 + (i * 4)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange3.setY(this.O - (this.t / 2.0f));
        xTextChange3.setMin(this.h0 + i2);
        int i3 = i * 5;
        xTextChange3.setMax(this.h0 + i3);
        this.d0.add(xTextChange3);
        BaseChartView.XTextChange xTextChange4 = new BaseChartView.XTextChange();
        xTextChange4.setLabel("18:00");
        xTextChange4.setX((this.h0 + (i * 6)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange4.setY(this.O - (this.t / 2.0f));
        xTextChange4.setMin(this.h0 + i3);
        int i4 = i * 7;
        xTextChange4.setMax(this.h0 + i4);
        this.d0.add(xTextChange4);
        BaseChartView.XTextChange xTextChange5 = new BaseChartView.XTextChange();
        xTextChange5.setLabel("23:59");
        xTextChange5.setX((this.h0 + r0) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange5.setY(this.O - (this.t / 2.0f));
        xTextChange5.setMin(this.h0 + i4);
        xTextChange5.setMax(this.h0 + (i * 8));
        this.d0.add(xTextChange5);
    }

    public List<StepDataBean> getData() {
        return this.b0;
    }

    public OnSelectedListener getListener() {
        return this.g0;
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
        String str = this.L + "";
        float textWidth = this.o - (getTextWidth(this.D, str) / 2.0f);
        float textWidth2 = this.o + (getTextWidth(this.D, str) / 2.0f);
        if (textWidth <= 0.0f) {
            textWidth2 = getTextWidth(this.D, str);
        }
        if (textWidth2 >= this.g) {
            getTextWidth(this.D, str);
        }
        int i = this.h0;
        int i2 = this.O;
        int i3 = this.Q;
        canvas.drawLine(i, (i2 - i3) + 2, this.g - i, (i2 - i3) + 2, this.H);
        canvas.drawText("0", this.g - getTextWidth(this.H, "000"), (this.O - this.Q) + 8, this.E);
        int i4 = this.h0;
        int i5 = this.O;
        int i6 = this.Q;
        int i7 = this.e0;
        canvas.drawLine(i4, (i5 - i6) - (((i7 / 3) * (i5 - i6)) / i7), this.g - i4, (i5 - i6) - (((i7 / 3) * (i5 - i6)) / i7), this.H);
        int i8 = this.h0;
        int i9 = this.O;
        int i10 = this.Q;
        int i11 = this.e0;
        canvas.drawLine(i8, (i9 - i10) - ((((i11 / 3) * 2) * (i9 - i10)) / i11), this.g - i8, (i9 - i10) - ((((i11 / 3) * 2) * (i9 - i10)) / i11), this.H);
        if (this.l0) {
            String str2 = this.i0.format((((this.e0 / 3) * 1.0f) / 1000.0f) * 0.6213712f) + "mi";
            float textWidth3 = this.g - getTextWidth(this.H, "0000");
            int i12 = this.O;
            int i13 = this.Q;
            int i14 = this.e0;
            canvas.drawText(str2, textWidth3, (i12 - i13) - (((i14 / 3) * (i12 - i13)) / i14), this.E);
            String str3 = this.i0.format(((((this.e0 / 3) * 2) * 1.0f) / 1000.0f) * 0.6213712f) + "mi";
            float textWidth4 = this.g - getTextWidth(this.H, "0000");
            int i15 = this.O;
            int i16 = this.Q;
            int i17 = this.e0;
            canvas.drawText(str3, textWidth4, (i15 - i16) - ((((i17 / 3) * 2) * (i15 - i16)) / i17), this.E);
        } else {
            String str4 = this.i0.format(((this.e0 / 3) * 1.0f) / 1000.0f) + "km";
            float textWidth5 = this.g - getTextWidth(this.H, "0000");
            int i18 = this.O;
            int i19 = this.Q;
            int i20 = this.e0;
            canvas.drawText(str4, textWidth5, (i18 - i19) - (((i20 / 3) * (i18 - i19)) / i20), this.E);
            String str5 = this.i0.format((((this.e0 / 3) * 2) * 1.0f) / 1000.0f) + "km";
            float textWidth6 = this.g - getTextWidth(this.H, "0000");
            int i21 = this.O;
            int i22 = this.Q;
            int i23 = this.e0;
            canvas.drawText(str5, textWidth6, (i21 - i22) - ((((i23 / 3) * 2) * (i21 - i22)) / i23), this.E);
        }
        for (StepDataBean stepDataBean : this.b0) {
            if (stepDataBean.getSteps() != 0) {
                this.F.setStrokeCap(Paint.Cap.ROUND);
                int distance = (stepDataBean.getDistance() * (this.O - this.Q)) / this.e0;
                if (distance < 1) {
                    distance = 1;
                }
                int phaseY = (int) (distance * this.k0.getPhaseY());
                long timeStamp = stepDataBean.getTimeStamp();
                int i24 = this.g;
                int i25 = this.h0;
                float f3 = ((timeStamp * ((long) (i24 - (i25 * 2)))) / 86400) + ((long) i25);
                float f4 = this.O - this.Q;
                long timeStamp2 = stepDataBean.getTimeStamp();
                int i26 = this.g;
                int i27 = this.h0;
                canvas.drawLine(f3, f4, ((timeStamp2 * ((long) (i26 - (i27 * 2)))) / 86400) + ((long) i27), (this.O - this.Q) - phaseY, this.F);
            }
        }
        int[] iArr = {ContextCompat.getColor(this.a, R.color.q_view_step_line_2), ContextCompat.getColor(this.a, R.color.q_view_step_line_1), ContextCompat.getColor(this.a, R.color.q_view_step_line_2)};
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
        int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) hour)).intValue();
        int i3 = this.g;
        int i4 = this.h0;
        this.o = (((i3 - (i4 * 2)) * iIntValue) / 86400) + i4;
        if (this.c0.get(iIntValue + "") != null) {
            StepDataBean stepDataBean = (StepDataBean) this.c0.get(iIntValue + "");
            this.j0 = stepDataBean;
            this.L = stepDataBean.getSteps();
        } else {
            this.j0 = new StepDataBean(r7.getHour() * 3600, 0, 0, 0);
            this.L = 0;
        }
        initXLabels();
        this.p = (this.g - this.k) - getTextWidth(this.H, "000");
        if (this.b0.size() > 0) {
            setData(this.b0);
        }
        postInvalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.view.RingDistanceBarChart.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setData(List<StepDataBean> list) {
        this.b0 = list;
        this.e0 = 5000;
        for (int i = 0; i < list.size(); i++) {
            int distance = list.get(i).getDistance();
            if (distance > this.e0) {
                this.e0 = ((distance / 100) + 2) * 100;
            }
            this.c0.put(list.get(i).getTimeStamp() + "", list.get(i));
        }
        float hour = new DateUtil().getHour() * 3600;
        this.q = hour;
        int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) hour)).intValue();
        int i2 = this.g;
        int i3 = this.h0;
        this.o = (((i2 - (i3 * 2)) * iIntValue) / 86400) + i3;
        if (this.c0.get(iIntValue + "") != null) {
            StepDataBean stepDataBean = (StepDataBean) this.c0.get(iIntValue + "");
            this.j0 = stepDataBean;
            this.L = stepDataBean.getSteps();
        } else {
            this.j0 = new StepDataBean(43200L, 0, 0, 0);
            this.L = 0;
        }
        OnSelectedListener onSelectedListener = this.g0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.j0);
        }
        postInvalidate();
        this.k0.animateY(1000);
    }

    public void setInches(boolean z) {
        this.l0 = z;
    }

    public void setListener(OnSelectedListener onSelectedListener) {
        this.g0 = onSelectedListener;
    }

    public RingDistanceBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[24];
        this.h0 = 100;
        this.m0 = 0.0f;
        this.n0 = 0.0f;
        this.o0 = false;
        init(context, attributeSet);
    }

    public RingDistanceBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[24];
        this.h0 = 100;
        this.m0 = 0.0f;
        this.n0 = 0.0f;
        this.o0 = false;
        init(context, attributeSet);
    }

    public RingDistanceBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[24];
        this.h0 = 100;
        this.m0 = 0.0f;
        this.n0 = 0.0f;
        this.o0 = false;
        init(context, attributeSet);
    }
}
