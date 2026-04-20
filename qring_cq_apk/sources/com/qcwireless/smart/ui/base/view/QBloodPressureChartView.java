package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.BaseChartView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QBloodPressureChartView extends BaseChartView {
    public Paint b0;
    public Paint c0;
    public Paint d0;
    public Paint e0;
    public Path f0;
    public Path g0;
    public Path h0;
    public int i0;
    public int j0;
    public List k0;
    public List l0;
    public List m0;
    public OnSelectedListener n0;
    public int o0;
    public int[] p0;
    public boolean q0;
    public Map r0;
    public BpDataBean s0;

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
    }

    public interface OnSelectedListener {
        void onSelected(BpDataBean bpDataBean);
    }

    public QBloodPressureChartView(Context context) {
        super(context);
        this.i0 = 1440;
        this.j0 = 240;
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.o0 = 100;
        this.p0 = new int[0];
        this.r0 = new ArrayMap();
        init(context, null);
    }

    private void filterData(List<BpDataBean> list, boolean z) {
        this.s0 = null;
        for (int i = 0; i < list.size(); i++) {
            BpDataBean bpDataBean = list.get(i);
            int min = bpDataBean.getMin();
            int i2 = this.g;
            int i3 = this.o0;
            bpDataBean.f = ((min * (i2 - (i3 * 2))) / this.i0) + i3;
            bpDataBean.g = (this.O - this.Q) - ((bpDataBean.getDbp() * (this.h - this.Q)) / this.j0);
            int min2 = bpDataBean.getMin();
            int i4 = this.g;
            int i5 = this.o0;
            bpDataBean.d = ((min2 * (i4 - (i5 * 2))) / this.i0) + i5;
            bpDataBean.e = (this.O - this.Q) - ((bpDataBean.getSbp() * (this.h - this.Q)) / this.j0);
        }
        this.f0.reset();
        this.g0.reset();
        int min3 = 1025;
        int min4 = 0;
        for (int i6 = 0; i6 < this.m0.size(); i6++) {
            BpDataBean bpDataBean2 = (BpDataBean) this.m0.get(i6);
            if (bpDataBean2.getMin() < min3) {
                min3 = bpDataBean2.getMin();
            }
            if (bpDataBean2.getMin() > min4) {
                min4 = bpDataBean2.getMin();
            }
        }
        for (int i7 = 0; i7 < 24; i7++) {
            this.k0.add(Integer.valueOf(i7 * 60));
        }
        for (int i8 = 0; i8 < this.m0.size(); i8++) {
            BpDataBean bpDataBean3 = (BpDataBean) this.m0.get(i8);
            if (bpDataBean3.c > 40 && bpDataBean3.b < 220) {
                this.r0.put(bpDataBean3.getMin() + "", bpDataBean3);
                this.k0.add(Integer.valueOf(bpDataBean3.getMin()));
                if (i8 == 0) {
                    this.f0.moveTo(bpDataBean3.d, bpDataBean3.e);
                    this.f0.lineTo(bpDataBean3.d, bpDataBean3.e);
                    this.g0.moveTo(bpDataBean3.f, bpDataBean3.g);
                    this.g0.lineTo(bpDataBean3.f, bpDataBean3.g);
                } else {
                    this.f0.lineTo(bpDataBean3.d, bpDataBean3.e);
                }
                this.g0.lineTo(bpDataBean3.f, bpDataBean3.g);
            }
        }
        Path path = this.h0;
        float f = this.o0;
        int i9 = this.O;
        int i10 = this.Q;
        path.moveTo(f, (i9 - i10) - (((this.h - i10) * 60) / this.j0));
        Path path2 = this.h0;
        float f2 = this.g - this.o0;
        int i11 = this.O;
        int i12 = this.Q;
        path2.lineTo(f2, (i11 - i12) - (((this.h - i12) * 60) / this.j0));
        Path path3 = this.h0;
        float f3 = this.o0;
        int i13 = this.O;
        int i14 = this.Q;
        path3.moveTo(f3, (i13 - i14) - (((this.h - i14) * 90) / this.j0));
        Path path4 = this.h0;
        float f4 = this.g - this.o0;
        int i15 = this.O;
        int i16 = this.Q;
        path4.lineTo(f4, (i15 - i16) - (((this.h - i16) * 90) / this.j0));
        Path path5 = this.h0;
        float f5 = this.o0;
        int i17 = this.O;
        int i18 = this.Q;
        path5.moveTo(f5, (i17 - i18) - (((this.h - i18) * 120) / this.j0));
        Path path6 = this.h0;
        float f6 = this.g - this.o0;
        int i19 = this.O;
        int i20 = this.Q;
        path6.lineTo(f6, (i19 - i20) - (((this.h - i20) * 120) / this.j0));
        Path path7 = this.h0;
        float f7 = this.o0;
        int i21 = this.O;
        int i22 = this.Q;
        path7.moveTo(f7, (i21 - i22) - (((this.h - i22) * 150) / this.j0));
        Path path8 = this.h0;
        float f8 = this.g - this.o0;
        int i23 = this.O;
        int i24 = this.Q;
        path8.lineTo(f8, (i23 - i24) - (((this.h - i24) * 150) / this.j0));
        Path path9 = this.h0;
        float f9 = this.o0;
        int i25 = this.O;
        int i26 = this.Q;
        path9.moveTo(f9, (i25 - i26) - (((this.h - i26) * 180) / this.j0));
        Path path10 = this.h0;
        float f10 = this.g - this.o0;
        int i27 = this.O;
        int i28 = this.Q;
        path10.lineTo(f10, (i27 - i28) - (((this.h - i28) * 180) / this.j0));
        if (z) {
            DateUtil dateUtil = new DateUtil();
            if (this.m0.size() > 0) {
                try {
                    BpDataBean bpDataBean4 = list.get(0);
                    this.o = bpDataBean4.d;
                    OnSelectedListener onSelectedListener = this.n0;
                    if (onSelectedListener != null) {
                        this.s0 = bpDataBean4;
                        onSelectedListener.onSelected(bpDataBean4);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                int[] iArr = new int[this.k0.size()];
                for (int i29 = 0; i29 < this.k0.size(); i29++) {
                    iArr[i29] = ((Integer) this.k0.get(i29)).intValue();
                }
                int iIntValue = getNumberThree(iArr, Integer.valueOf((dateUtil.getHour() * 60) + dateUtil.getMinute())).intValue();
                int i30 = this.g;
                int i31 = this.o0;
                this.o = ((iIntValue * (i30 - (i31 * 2))) / 1440) + i31;
                if (this.n0 != null) {
                    BpDataBean bpDataBean5 = new BpDataBean((dateUtil.getHour() * 60) + dateUtil.getMinute(), 0, 0);
                    this.s0 = bpDataBean5;
                    this.n0.onSelected(bpDataBean5);
                }
            }
        } else if (this.m0.size() > 0) {
            this.q = 720.0f;
            int[] iArr2 = new int[this.k0.size()];
            for (int i32 = 0; i32 < this.k0.size(); i32++) {
                iArr2[i32] = ((Integer) this.k0.get(i32)).intValue();
            }
            int iIntValue2 = getNumberThree(iArr2, Integer.valueOf((int) this.q)).intValue();
            int i33 = this.g;
            int i34 = this.o0;
            this.o = (((i33 - (i34 * 2)) * iIntValue2) / 1440) + i34;
            if (this.n0 != null) {
                BpDataBean bpDataBean6 = (BpDataBean) this.r0.get(iIntValue2 + "");
                this.s0 = bpDataBean6;
                XLog.i(bpDataBean6);
                if (this.s0 == null) {
                    this.s0 = new BpDataBean(720, 0, 0);
                }
                this.n0.onSelected(this.s0);
            }
        } else {
            int i35 = this.g;
            this.q = i35 / 2;
            this.o = i35 / 2;
            if (this.n0 != null) {
                BpDataBean bpDataBean7 = new BpDataBean(720, 0, 0);
                this.s0 = bpDataBean7;
                this.n0.onSelected(bpDataBean7);
            }
        }
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.p0 = new int[]{ContextCompat.getColor(context, R.color.q_view_blood_pressure_6), ContextCompat.getColor(context, R.color.q_view_blood_pressure_2), ContextCompat.getColor(context, R.color.q_view_blood_pressure_6)};
        Paint paint = new Paint();
        this.b0 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.b0.setAntiAlias(true);
        this.b0.setColor(ContextCompat.getColor(context, R.color.q_view_blood_pressure_2));
        this.b0.setStrokeWidth(dp2px(context, 0.5f));
        Paint paint2 = new Paint();
        this.c0 = paint2;
        paint2.setStyle(style);
        this.c0.setAntiAlias(true);
        this.c0.setStrokeWidth(dp2px(context, 0.5f));
        this.c0.setColor(ContextCompat.getColor(context, R.color.q_view_blood_pressure_4));
        Paint paint3 = new Paint();
        this.d0 = paint3;
        paint3.setAntiAlias(true);
        this.d0.setColor(ContextCompat.getColor(context, R.color.q_view_blood_pressure_5));
        this.d0.setStrokeWidth(dp2px(context, 0.05f));
        this.d0.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.d0.setStyle(style);
        Paint paint4 = new Paint();
        this.e0 = paint4;
        paint4.setAntiAlias(true);
        this.e0.setStyle(Paint.Style.FILL);
        this.e0.setStrokeCap(Paint.Cap.ROUND);
        this.f0 = new Path();
        this.g0 = new Path();
        this.h0 = new Path();
        initAttr(context, attributeSet);
        initPublic(context, attributeSet);
        initBpDefaultData();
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

    private void initBpDefaultData() {
        for (int i = 0; i < 1440; i++) {
            this.r0.put(i + "", null);
        }
    }

    private void initXLabels() {
        this.l0.clear();
        int i = (this.g - (this.o0 * 2)) / 8;
        BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
        xTextChange.setLabel("00:00");
        xTextChange.setX(this.o0 - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange.setY(this.O - (this.t / 2.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.o0 + i);
        this.l0.add(xTextChange);
        BaseChartView.XTextChange xTextChange2 = new BaseChartView.XTextChange();
        xTextChange2.setLabel("06:00");
        xTextChange2.setX((this.o0 + (i * 2)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange2.setY(this.O - (this.t / 2.0f));
        xTextChange2.setMin(this.o0 + i);
        int i2 = i * 3;
        xTextChange2.setMax(this.o0 + i2);
        this.l0.add(xTextChange2);
        BaseChartView.XTextChange xTextChange3 = new BaseChartView.XTextChange();
        xTextChange3.setLabel("12:00");
        xTextChange3.setX((this.o0 + (i * 4)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange3.setY(this.O - (this.t / 2.0f));
        xTextChange3.setMin(this.o0 + i2);
        int i3 = i * 5;
        xTextChange3.setMax(this.o0 + i3);
        this.l0.add(xTextChange3);
        BaseChartView.XTextChange xTextChange4 = new BaseChartView.XTextChange();
        xTextChange4.setLabel("18:00");
        xTextChange4.setX((this.o0 + (i * 6)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange4.setY(this.O - (this.t / 2.0f));
        xTextChange4.setMin(this.o0 + i3);
        int i4 = i * 7;
        xTextChange4.setMax(this.o0 + i4);
        this.l0.add(xTextChange4);
        BaseChartView.XTextChange xTextChange5 = new BaseChartView.XTextChange();
        xTextChange5.setLabel("23:59");
        xTextChange5.setX((this.o0 + (i * 8)) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange5.setY(this.O - (this.t / 2.0f));
        xTextChange5.setMin(this.o0 + i4);
        xTextChange5.setMax(this.o0 + (i * 9));
        this.l0.add(xTextChange5);
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseChartView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.l;
        this.j = (f * 2.0f) + 5.0f;
        float f2 = this.k;
        this.m = (f - f2) + f2;
        this.n = f2 * 2.0f;
        for (BaseChartView.XTextChange xTextChange : this.l0) {
            if (this.o <= xTextChange.getMin() || this.o > xTextChange.getMax()) {
                canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.E);
            } else {
                canvas.drawText(xTextChange.c, xTextChange.d, this.O - this.n, this.E);
            }
        }
        if (this.m0.size() > 1) {
            canvas.drawPath(this.g0, this.c0);
            canvas.drawPath(this.f0, this.b0);
        }
        float f3 = this.o;
        this.G.setShader(new LinearGradient(f3, this.O - this.Q, f3, 60.0f, this.p0, (float[]) null, Shader.TileMode.CLAMP));
        this.G.setStrokeWidth(3.0f);
        canvas.drawPath(this.h0, this.d0);
        this.E.setTextSize(dp2px(this.a, 10.0f));
        float textWidth = this.o0 - getTextWidth(this.E, "000");
        int i = this.O;
        int i2 = this.Q;
        canvas.drawText("60", textWidth, ((i - i2) - (((this.h - i2) * 60) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth2 = this.o0 - getTextWidth(this.E, "000");
        int i3 = this.O;
        int i4 = this.Q;
        canvas.drawText("90", textWidth2, ((i3 - i4) - (((this.h - i4) * 90) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth3 = this.o0 - getTextWidth(this.E, "0000");
        int i5 = this.O;
        int i6 = this.Q;
        canvas.drawText("120", textWidth3, ((i5 - i6) - (((this.h - i6) * 120) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth4 = this.o0 - getTextWidth(this.E, "0000");
        int i7 = this.O;
        int i8 = this.Q;
        canvas.drawText("150", textWidth4, ((i7 - i8) - (((this.h - i8) * 150) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth5 = this.o0 - getTextWidth(this.E, "0000");
        int i9 = this.O;
        int i10 = this.Q;
        canvas.drawText("180", textWidth5, ((i9 - i10) - (((this.h - i10) * 180) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float f4 = this.o;
        canvas.drawLine(f4, this.O - this.Q, f4, 60.0f, this.G);
        for (BpDataBean bpDataBean : this.m0) {
            this.e0.setColor(ContextCompat.getColor(this.a, R.color.q_view_common_7));
            canvas.drawCircle(bpDataBean.d, bpDataBean.e, dp2px(this.a, 3.0f), this.e0);
            this.e0.setColor(ContextCompat.getColor(this.a, R.color.q_view_blood_pressure_2));
            canvas.drawCircle(bpDataBean.d, bpDataBean.e, dp2px(this.a, 2.0f), this.e0);
            this.e0.setColor(ContextCompat.getColor(this.a, R.color.q_view_common_7));
            canvas.drawCircle(bpDataBean.f, bpDataBean.g, dp2px(this.a, 3.0f), this.e0);
            this.e0.setColor(ContextCompat.getColor(this.a, R.color.q_view_blood_pressure_4));
            canvas.drawCircle(bpDataBean.f, bpDataBean.g, dp2px(this.a, 2.0f), this.e0);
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
    @RequiresApi(api = 24)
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
        filterData(this.m0, this.q0);
        postInvalidate();
    }

    @Override // android.view.View
    @RequiresApi(api = 24)
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.o = motionEvent.getX();
            getParent().requestDisallowInterceptTouchEvent(true);
            this.M.start();
            this.L = (int) ((this.o * 1440.0f) / this.g);
            int[] iArr = new int[this.k0.size()];
            for (int i = 0; i < this.k0.size(); i++) {
                iArr[i] = ((Integer) this.k0.get(i)).intValue();
            }
            int iIntValue = getNumberThree(iArr, Integer.valueOf(this.L)).intValue();
            int i2 = this.g;
            int i3 = this.o0;
            this.o = (((i2 - (i3 * 2)) * iIntValue) / 1440) + i3;
            BpDataBean bpDataBean = (BpDataBean) this.r0.get(iIntValue + "");
            this.s0 = bpDataBean;
            OnSelectedListener onSelectedListener = this.n0;
            if (onSelectedListener != null) {
                if (bpDataBean == null) {
                    onSelectedListener.onSelected(new BpDataBean(iIntValue, 0, 0));
                } else {
                    onSelectedListener.onSelected(bpDataBean);
                }
            }
            postInvalidate();
        } else if (action == 1) {
            this.N.start();
        } else if (action == 2) {
            float x = motionEvent.getX();
            this.o = x;
            this.L = (int) ((x * 1440.0f) / this.g);
            int[] iArr2 = new int[this.k0.size()];
            for (int i4 = 0; i4 < this.k0.size(); i4++) {
                iArr2[i4] = ((Integer) this.k0.get(i4)).intValue();
            }
            Integer numberThree = getNumberThree(iArr2, Integer.valueOf(this.L));
            int iIntValue2 = numberThree.intValue();
            int i5 = this.g;
            int i6 = this.o0;
            this.o = (((i5 - (i6 * 2)) * iIntValue2) / 1440) + i6;
            this.s0 = (BpDataBean) this.r0.get(iIntValue2 + "");
            XLog.i(numberThree);
            OnSelectedListener onSelectedListener2 = this.n0;
            if (onSelectedListener2 != null) {
                BpDataBean bpDataBean2 = this.s0;
                if (bpDataBean2 == null) {
                    onSelectedListener2.onSelected(new BpDataBean(iIntValue2, 0, 0));
                } else {
                    onSelectedListener2.onSelected(bpDataBean2);
                }
            }
            postInvalidate();
        }
        return true;
    }

    public void setData(List<BpDataBean> list, boolean z) {
        this.q0 = z;
        this.m0 = list;
        this.f0.reset();
        this.r0.clear();
        this.k0.clear();
        if (this.g > 0) {
            filterData(list, z);
        } else {
            this.n0.onSelected(null);
        }
        postInvalidate();
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        this.n0 = onSelectedListener;
    }

    public QBloodPressureChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i0 = 1440;
        this.j0 = 240;
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.o0 = 100;
        this.p0 = new int[0];
        this.r0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodPressureChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i0 = 1440;
        this.j0 = 240;
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.o0 = 100;
        this.p0 = new int[0];
        this.r0 = new ArrayMap();
        init(context, attributeSet);
    }

    public QBloodPressureChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i0 = 1440;
        this.j0 = 240;
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.o0 = 100;
        this.p0 = new int[0];
        this.r0 = new ArrayMap();
        init(context, attributeSet);
    }
}
