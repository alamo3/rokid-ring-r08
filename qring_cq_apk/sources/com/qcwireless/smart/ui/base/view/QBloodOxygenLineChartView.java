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
public class QBloodOxygenLineChartView extends BaseChartView {
    public Paint b0;
    public Paint c0;
    public Paint d0;
    public Paint e0;
    public Path f0;
    public Path g0;
    public int h0;
    public int[] i0;
    public List j0;
    public List k0;
    public OnSelectedListener l0;
    public int m0;
    public int n0;
    public float[] o0;
    public int[] p0;
    public int[] q0;
    public int[] r0;
    public boolean s0;
    public int t0;
    public Map u0;
    public DataBean v0;

    public static class DataBean {
        public int a;
        public int b;
        public int c;

        public DataBean(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public int getMaxValue() {
            return this.c;
        }

        public int getMinValue() {
            return this.b;
        }

        public int getSeconds() {
            return this.a;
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
    }

    public interface OnSelectedListener {
        void onSelected(DataBean dataBean);
    }

    public QBloodOxygenLineChartView(Context context) {
        super(context);
        this.h0 = 90;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 100;
        this.n0 = 30;
        this.o0 = new float[]{0.1f, 0.1f, 2.0f};
        this.p0 = new int[0];
        this.q0 = new int[0];
        this.r0 = new int[0];
        this.s0 = true;
        this.t0 = 120;
        this.u0 = new ArrayMap();
        init(context, null);
    }

    private void doCalc() {
        int i = (int) (((this.o - this.t0) / (this.g - (r1 * 2))) * 86400.0f);
        this.L = i;
        int iIntValue = getNumberThree(this.i0, Integer.valueOf(i)).intValue();
        this.o = this.t0 + (((this.g - (r2 * 2)) * iIntValue) / 86400.0f);
        DataBean dataBean = (DataBean) this.u0.get(iIntValue + "");
        this.v0 = dataBean;
        OnSelectedListener onSelectedListener = this.l0;
        if (onSelectedListener != null) {
            if (dataBean == null) {
                onSelectedListener.onSelected(new DataBean(iIntValue, 0, 0));
            } else {
                onSelectedListener.onSelected(dataBean);
            }
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        for (int i = 0; i < 24; i++) {
            this.i0[i] = i * 3600;
        }
        this.p0 = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_oxygen_2), ContextCompat.getColor(context, R.color.q_view_blood_oxygen_2), ContextCompat.getColor(context, R.color.color_FFFFFF)};
        this.r0 = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_oxygen_3), ContextCompat.getColor(context, R.color.q_view_blood_oxygen_4), ContextCompat.getColor(context, R.color.q_view_blood_oxygen_4)};
        this.q0 = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_oxygen_5), ContextCompat.getColor(context, R.color.q_view_blood_oxygen_6), ContextCompat.getColor(context, R.color.q_view_blood_oxygen_5)};
        Paint paint = new Paint();
        this.b0 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.b0.setAntiAlias(true);
        this.b0.setStrokeJoin(Paint.Join.ROUND);
        this.b0.setPathEffect(new CornerPathEffect(30.0f));
        this.b0.setColor(ContextCompat.getColor(context, R.color.q_view_blood_oxygen_7));
        this.b0.setStrokeWidth(dp2px(context, 0.5f));
        Paint paint2 = new Paint();
        this.c0 = paint2;
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        this.c0.setAntiAlias(true);
        this.c0.setPathEffect(new CornerPathEffect(30.0f));
        Paint paint3 = new Paint();
        this.d0 = paint3;
        paint3.setAntiAlias(true);
        this.d0.setColor(ContextCompat.getColor(context, R.color.q_view_blood_oxygen_8));
        this.d0.setStrokeWidth(dp2px(context, 0.05f));
        this.d0.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.d0.setStyle(style);
        Paint paint4 = new Paint();
        this.e0 = paint4;
        paint4.setAntiAlias(true);
        this.e0.setStyle(style2);
        this.e0.setStrokeCap(Paint.Cap.ROUND);
        this.g0 = new Path();
        initAttr(context, attributeSet);
        initPublic(context, attributeSet);
        this.f0 = new Path();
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
            this.n0 = (int) dp2px(context, 10.0f);
            typedArrayObtainStyledAttributes.recycle();
            initPublic(context, attributeSet);
        }
    }

    private void initXLabels() {
        this.j0.clear();
        int i = (this.g - (this.m0 * 2)) / 8;
        BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
        xTextChange.setLabel("00:00");
        xTextChange.setX(this.m0 - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange.setY(this.O - (this.t / 2.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.m0 + i);
        this.j0.add(xTextChange);
        BaseChartView.XTextChange xTextChange2 = new BaseChartView.XTextChange();
        xTextChange2.setLabel("06:00");
        xTextChange2.setX((this.m0 + (i * 2)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange2.setY(this.O - (this.t / 2.0f));
        xTextChange2.setMin(this.m0 + i);
        int i2 = i * 3;
        xTextChange2.setMax(this.m0 + i2);
        this.j0.add(xTextChange2);
        BaseChartView.XTextChange xTextChange3 = new BaseChartView.XTextChange();
        xTextChange3.setLabel("12:00");
        xTextChange3.setX((this.m0 + (i * 4)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange3.setY(this.O - (this.t / 2.0f));
        xTextChange3.setMin(this.m0 + i2);
        int i3 = i * 5;
        xTextChange3.setMax(this.m0 + i3);
        this.j0.add(xTextChange3);
        BaseChartView.XTextChange xTextChange4 = new BaseChartView.XTextChange();
        xTextChange4.setLabel("18:00");
        xTextChange4.setX((this.m0 + (i * 6)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange4.setY(this.O - (this.t / 2.0f));
        xTextChange4.setMin(this.m0 + i3);
        int i4 = i * 7;
        xTextChange4.setMax(this.m0 + i4);
        this.j0.add(xTextChange4);
        BaseChartView.XTextChange xTextChange5 = new BaseChartView.XTextChange();
        xTextChange5.setLabel("23:59");
        xTextChange5.setX((this.m0 + r0) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange5.setY(this.O - (this.t / 2.0f));
        xTextChange5.setMin(this.m0 + i4);
        xTextChange5.setMax(this.m0 + (i * 8));
        this.j0.add(xTextChange5);
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseChartView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.l;
        this.j = (f * 2.0f) + 5.0f;
        float f2 = this.k;
        this.m = (f - f2) + f2;
        this.n = f2 * 2.0f;
        for (BaseChartView.XTextChange xTextChange : this.j0) {
            if (this.o <= xTextChange.getMin() || this.o > xTextChange.getMax()) {
                canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.E);
            } else {
                canvas.drawText(xTextChange.c, xTextChange.d, this.O - this.n, this.E);
            }
        }
        canvas.drawPath(this.f0, this.d0);
        float f3 = this.o;
        float f4 = this.O - this.Q;
        int[] iArr = this.r0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.G.setShader(new LinearGradient(f3, f4, f3, 90.0f, iArr, (float[]) null, tileMode));
        this.G.setStrokeWidth(dp2px(this.a, 6.0f));
        this.G.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawPath(this.g0, this.G);
        this.E.setTextSize(dp2px(this.a, 10.0f));
        float f5 = (this.O - this.Q) - this.n0;
        canvas.drawText("80", (this.g - getTextWidth(this.E, "000")) - dp2px(this.a, 5.0f), (this.O - this.Q) + (getTextHeight(this.E, "00") / 2.0f) + dp2px(this.a, 5.0f), this.E);
        canvas.drawText("85", (this.g - getTextWidth(this.E, "000")) - dp2px(this.a, 5.0f), ((this.O - this.Q) - (0.25f * f5)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        canvas.drawText("90", (this.g - getTextWidth(this.E, "000")) - dp2px(this.a, 5.0f), ((this.O - this.Q) - (0.5f * f5)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        canvas.drawText("95", (this.g - getTextWidth(this.E, "000")) - dp2px(this.a, 5.0f), ((this.O - this.Q) - (0.75f * f5)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        canvas.drawText("100", (this.g - getTextWidth(this.E, "0000")) - dp2px(this.a, 5.0f), ((this.O - this.Q) - f5) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float f6 = this.o;
        this.G.setShader(new LinearGradient(f6, this.O - this.Q, f6, 60.0f, this.q0, (float[]) null, tileMode));
        this.G.setStrokeWidth(3.0f);
        float f7 = this.o;
        canvas.drawLine(f7, this.O - this.Q, f7, 60.0f, this.G);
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
        int iIntValue = getNumberThree(this.i0, Integer.valueOf((int) 720.0f)).intValue();
        this.o = this.t0 + ((iIntValue * (this.g - (r4 * 2))) / 86400.0f);
        initXLabels();
        setData(this.k0, true);
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.M.start();
            this.o = motionEvent.getX();
            doCalc();
            postInvalidate();
        } else if (action == 1) {
            this.N.start();
        } else if (action == 2) {
            this.o = motionEvent.getX();
            doCalc();
            postInvalidate();
        }
        return true;
    }

    public void setData(List<DataBean> list, boolean z) {
        this.g0.reset();
        this.f0.reset();
        this.k0 = list;
        this.u0.clear();
        for (DataBean dataBean : list) {
            this.u0.put(dataBean.a + "", dataBean);
            if (dataBean.getMinValue() != 0 && dataBean.getMaxValue() != 0) {
                float minValue = dataBean.getMinValue();
                float maxValue = dataBean.getMaxValue();
                float f = (this.O - this.Q) - this.n0;
                float f2 = minValue <= 80.0f ? r4 - r5 : minValue <= 100.0f ? (r4 - r5) - (((minValue - 80.0f) / 20.0f) * f) : (r4 - r5) - f;
                float f3 = maxValue <= 80.0f ? r4 - r5 : maxValue <= 100.0f ? (r4 - r5) - (((maxValue - 80.0f) / 20.0f) * f) : (r4 - r5) - f;
                float seconds = this.t0 + ((dataBean.getSeconds() * (this.g - (this.t0 * 2))) / 86400.0f);
                if (this.s0) {
                    this.g0.moveTo(seconds, f2);
                } else {
                    this.g0.moveTo(seconds, this.O - this.Q);
                }
                this.g0.lineTo(seconds, f3);
            }
        }
        if (z) {
            this.q = new DateUtil().getHour() * 3600;
        } else {
            this.q = 43200.0f;
        }
        int i = this.t0;
        float f4 = this.q;
        this.o = i + (((this.g - (i * 2)) * f4) / 86400.0f);
        int iIntValue = getNumberThree(this.i0, Integer.valueOf(((int) (f4 / 3600.0f)) * 3600)).intValue();
        if (this.u0.get(iIntValue + "") != null) {
            this.v0 = (DataBean) this.u0.get(iIntValue + "");
        } else {
            if (z) {
                this.v0 = new DataBean((int) this.q, 0, 0);
            } else {
                this.v0 = new DataBean(43200, 0, 0);
            }
            this.L = 0;
        }
        OnSelectedListener onSelectedListener = this.l0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.v0);
        }
        float f5 = (this.O - this.Q) - this.n0;
        this.f0.moveTo(this.m0, r12 - r13);
        this.f0.lineTo(this.g - this.m0, this.O - this.Q);
        float f6 = 0.25f * f5;
        this.f0.moveTo(this.m0, (this.O - this.Q) - f6);
        this.f0.lineTo(this.g - this.m0, (this.O - this.Q) - f6);
        float f7 = 0.5f * f5;
        this.f0.moveTo(this.m0, (this.O - this.Q) - f7);
        this.f0.lineTo(this.g - this.m0, (this.O - this.Q) - f7);
        float f8 = 0.75f * f5;
        this.f0.moveTo(this.m0, (this.O - this.Q) - f8);
        this.f0.lineTo(this.g - this.m0, (this.O - this.Q) - f8);
        this.f0.moveTo(this.m0, (this.O - this.Q) - f5);
        this.f0.lineTo(this.g - this.m0, (this.O - this.Q) - f5);
        postInvalidate();
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        this.l0 = onSelectedListener;
    }

    public QBloodOxygenLineChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h0 = 90;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 100;
        this.n0 = 30;
        this.o0 = new float[]{0.1f, 0.1f, 2.0f};
        this.p0 = new int[0];
        this.q0 = new int[0];
        this.r0 = new int[0];
        this.s0 = true;
        this.t0 = 120;
        this.u0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodOxygenLineChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h0 = 90;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 100;
        this.n0 = 30;
        this.o0 = new float[]{0.1f, 0.1f, 2.0f};
        this.p0 = new int[0];
        this.q0 = new int[0];
        this.r0 = new int[0];
        this.s0 = true;
        this.t0 = 120;
        this.u0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodOxygenLineChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.h0 = 90;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 100;
        this.n0 = 30;
        this.o0 = new float[]{0.1f, 0.1f, 2.0f};
        this.p0 = new int[0];
        this.q0 = new int[0];
        this.r0 = new int[0];
        this.s0 = true;
        this.t0 = 120;
        this.u0 = new ArrayMap();
        init(context, attributeSet);
    }
}
