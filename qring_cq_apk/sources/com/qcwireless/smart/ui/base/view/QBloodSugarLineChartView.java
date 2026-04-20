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
public class QBloodSugarLineChartView extends BaseChartView {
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
    public int[] n0;
    public int[] o0;
    public int[] p0;
    public float[] q0;
    public Map r0;
    public DataBean s0;

    public static class DataBean {
        public int a;
        public float b;
        public float c;

        public DataBean(int i, float f, float f2) {
            this.a = i;
            this.b = f;
            this.c = f2;
        }

        public float getMaxValue() {
            return this.c;
        }

        public float getMinValue() {
            return this.b;
        }

        public int getSeconds() {
            return this.a;
        }

        public void setMaxValue(float f) {
            this.c = f;
        }

        public void setMinValue(float f) {
            this.b = f;
        }

        public void setSeconds(int i) {
            this.a = i;
        }
    }

    public interface OnSelectedListener {
        void onSelected(DataBean dataBean);
    }

    public QBloodSugarLineChartView(Context context) {
        super(context);
        this.h0 = 25;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 80;
        this.n0 = new int[0];
        this.o0 = new int[0];
        this.p0 = new int[0];
        this.q0 = new float[]{0.2f, 0.5f, 2.0f};
        this.r0 = new ArrayMap();
        init(context, null);
    }

    private void doCalc() {
        int i = (int) ((this.o * 86400.0f) / this.g);
        this.L = i;
        int iIntValue = getNumberThree(this.i0, Integer.valueOf(i)).intValue();
        int i2 = this.g;
        int i3 = this.m0;
        this.o = (((i2 - (i3 * 2)) * iIntValue) / 86400) + i3;
        DataBean dataBean = (DataBean) this.r0.get(iIntValue + "");
        this.s0 = dataBean;
        OnSelectedListener onSelectedListener = this.l0;
        if (onSelectedListener != null) {
            if (dataBean == null) {
                onSelectedListener.onSelected(new DataBean(iIntValue, 0.0f, 0.0f));
            } else {
                onSelectedListener.onSelected(dataBean);
            }
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        for (int i = 0; i < 24; i++) {
            this.i0[i] = i * 3600;
        }
        this.n0 = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_sugar_1), ContextCompat.getColor(context, R.color.q_view_blood_sugar_2), ContextCompat.getColor(context, R.color.q_view_blood_sugar_4)};
        this.o0 = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_sugar_4), ContextCompat.getColor(context, R.color.q_view_blood_sugar_1), ContextCompat.getColor(context, R.color.q_view_blood_sugar_4)};
        this.p0 = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_sugar_1), ContextCompat.getColor(context, R.color.q_view_blood_sugar_1), ContextCompat.getColor(context, R.color.q_view_blood_sugar_1)};
        Paint paint = new Paint();
        this.b0 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.b0.setAntiAlias(true);
        this.b0.setStrokeJoin(Paint.Join.ROUND);
        this.b0.setPathEffect(new CornerPathEffect(30.0f));
        this.b0.setColor(ContextCompat.getColor(context, R.color.q_view_blood_sugar_2));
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
        this.d0.setColor(ContextCompat.getColor(context, R.color.q_view_blood_sugar_5));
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
        int[] iArr = this.p0;
        float[] fArr = this.q0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.G.setShader(new LinearGradient(f3, f4, f3, 90.0f, iArr, fArr, tileMode));
        this.G.setStrokeWidth(dp2px(this.a, 5.0f));
        this.G.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawPath(this.g0, this.G);
        this.E.setTextSize(dp2px(this.a, 10.0f));
        canvas.drawText("0", this.m0 - getTextWidth(this.E, "00"), (this.O - this.Q) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth = this.m0 - getTextWidth(this.E, "00");
        int i = this.O;
        int i2 = this.Q;
        canvas.drawText("5", textWidth, ((i - i2) - (((this.h - i2) * 5) / this.h0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth2 = this.m0 - getTextWidth(this.E, "000");
        int i3 = this.O;
        int i4 = this.Q;
        canvas.drawText("10", textWidth2, ((i3 - i4) - (((this.h - i4) * 10) / this.h0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth3 = this.m0 - getTextWidth(this.E, "000");
        int i5 = this.O;
        int i6 = this.Q;
        canvas.drawText("15", textWidth3, ((i5 - i6) - (((this.h - i6) * 15) / this.h0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth4 = this.m0 - getTextWidth(this.E, "000");
        int i7 = this.O;
        int i8 = this.Q;
        canvas.drawText("20", textWidth4, ((i7 - i8) - (((this.h - i8) * 20) / this.h0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float f5 = this.o;
        this.G.setShader(new LinearGradient(f5, this.O - this.Q, f5, 60.0f, this.o0, (float[]) null, tileMode));
        this.G.setStrokeWidth(3.0f);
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
        this.q = 720.0f;
        this.o = ((getNumberThree(this.i0, Integer.valueOf((int) 720.0f)).intValue() * this.g) / 24) * 3600;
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
        this.r0.clear();
        for (DataBean dataBean : list) {
            this.r0.put(dataBean.a + "", dataBean);
            if (dataBean.getMinValue() != 0.0f && dataBean.getMaxValue() != 0.0f) {
                Path path = this.g0;
                int seconds = dataBean.getSeconds();
                int i = this.g;
                int i2 = this.m0;
                path.moveTo(((seconds * (i - (i2 * 2))) / 86400) + i2, (this.O - this.Q) - ((dataBean.getMinValue() * (this.h - this.Q)) / this.h0));
                Path path2 = this.g0;
                int seconds2 = dataBean.getSeconds();
                int i3 = this.g;
                int i4 = this.m0;
                path2.lineTo(((seconds2 * (i3 - (i4 * 2))) / 86400) + i4, (this.O - this.Q) - ((dataBean.getMaxValue() * (this.h - this.Q)) / this.h0));
            }
        }
        if (z) {
            this.q = new DateUtil().getHour() * 3600;
        } else {
            this.q = 43200.0f;
        }
        int iIntValue = getNumberThree(this.i0, Integer.valueOf((int) this.q)).intValue();
        int i5 = this.g;
        int i6 = this.m0;
        this.o = (((i5 - (i6 * 2)) * iIntValue) / 86400) + i6;
        if (this.r0.get(iIntValue + "") != null) {
            this.s0 = (DataBean) this.r0.get(iIntValue + "");
        } else {
            if (z) {
                this.s0 = new DataBean(new DateUtil().getHour() * 3600, 0.0f, 0.0f);
            } else {
                this.s0 = new DataBean(43200, 0.0f, 0.0f);
            }
            this.L = 0;
        }
        OnSelectedListener onSelectedListener = this.l0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.s0);
        }
        this.f0.moveTo(this.m0, this.O - this.Q);
        this.f0.lineTo(this.g - this.m0, this.O - this.Q);
        Path path3 = this.f0;
        float f = this.m0;
        int i7 = this.O;
        int i8 = this.Q;
        path3.moveTo(f, (i7 - i8) - (((this.h - i8) * 5) / this.h0));
        Path path4 = this.f0;
        float f2 = this.g - this.m0;
        int i9 = this.O;
        int i10 = this.Q;
        path4.lineTo(f2, (i9 - i10) - (((this.h - i10) * 5) / this.h0));
        Path path5 = this.f0;
        float f3 = this.m0;
        int i11 = this.O;
        int i12 = this.Q;
        path5.moveTo(f3, (i11 - i12) - (((this.h - i12) * 10) / this.h0));
        Path path6 = this.f0;
        float f4 = this.g - this.m0;
        int i13 = this.O;
        int i14 = this.Q;
        path6.lineTo(f4, (i13 - i14) - (((this.h - i14) * 10) / this.h0));
        Path path7 = this.f0;
        float f5 = this.m0;
        int i15 = this.O;
        int i16 = this.Q;
        path7.moveTo(f5, (i15 - i16) - (((this.h - i16) * 15) / this.h0));
        Path path8 = this.f0;
        float f6 = this.g - this.m0;
        int i17 = this.O;
        int i18 = this.Q;
        path8.lineTo(f6, (i17 - i18) - (((this.h - i18) * 15) / this.h0));
        Path path9 = this.f0;
        float f7 = this.m0;
        int i19 = this.O;
        int i20 = this.Q;
        path9.moveTo(f7, (i19 - i20) - (((this.h - i20) * 20) / this.h0));
        Path path10 = this.f0;
        float f8 = this.g - this.m0;
        int i21 = this.O;
        int i22 = this.Q;
        path10.lineTo(f8, (i21 - i22) - (((this.h - i22) * 20) / this.h0));
        postInvalidate();
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        this.l0 = onSelectedListener;
    }

    public QBloodSugarLineChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h0 = 25;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 80;
        this.n0 = new int[0];
        this.o0 = new int[0];
        this.p0 = new int[0];
        this.q0 = new float[]{0.2f, 0.5f, 2.0f};
        this.r0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodSugarLineChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h0 = 25;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 80;
        this.n0 = new int[0];
        this.o0 = new int[0];
        this.p0 = new int[0];
        this.q0 = new float[]{0.2f, 0.5f, 2.0f};
        this.r0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodSugarLineChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.h0 = 25;
        this.i0 = new int[24];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.m0 = 80;
        this.n0 = new int[0];
        this.o0 = new int[0];
        this.p0 = new int[0];
        this.q0 = new float[]{0.2f, 0.5f, 2.0f};
        this.r0 = new ArrayMap();
        init(context, attributeSet);
    }
}
