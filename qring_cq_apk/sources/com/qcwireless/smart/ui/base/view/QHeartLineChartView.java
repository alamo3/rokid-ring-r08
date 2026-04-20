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
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.BaseChartView;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QHeartLineChartView extends BaseChartView {
    public HeartDataBean B0;
    public int C0;
    public Paint b0;
    public Paint c0;
    public Paint d0;
    public Paint e0;
    public Path f0;
    public Path g0;
    public Path h0;
    public int i0;
    public int j0;
    public HeartDataBean k0;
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
    public Map v0;

    public static class HeartDataBean {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public long f;
        public int g;

        public HeartDataBean(int i, int i2, boolean z, int i3) {
            this.a = i;
            this.b = i2;
            this.e = z;
            this.g = i3;
        }

        public int getMin() {
            return this.a;
        }

        public int getRange() {
            return this.g;
        }

        public long getUnixTime() {
            return this.f;
        }

        public int getValue() {
            return this.b;
        }

        public int getX() {
            return this.c;
        }

        public int getY() {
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

        public void setRange(int i) {
            this.g = i;
        }

        public void setUnixTime(long j) {
            this.f = j;
        }

        public void setValue(int i) {
            this.b = i;
        }

        public void setX(int i) {
            this.c = i;
        }

        public void setY(int i) {
            this.d = i;
        }
    }

    public interface OnSelectedListener {
        void onSelected(HeartDataBean heartDataBean);
    }

    public QHeartLineChartView(Context context) {
        super(context);
        this.i0 = 1440;
        this.j0 = 240;
        this.l0 = new int[288];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 100;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.v0 = new ArrayMap();
        this.C0 = 5;
        init(context, null);
    }

    private void filterData(List<HeartDataBean> list, boolean z) {
        for (int i = 0; i < 288; i++) {
            this.m0.add(Integer.valueOf(i * 5));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            HeartDataBean heartDataBean = list.get(i2);
            this.m0.add(Integer.valueOf(heartDataBean.getMin()));
            int min = heartDataBean.getMin();
            int i3 = this.g;
            int i4 = this.q0;
            heartDataBean.c = ((min * (i3 - (i4 * 2))) / this.i0) + i4;
            heartDataBean.d = (this.O - this.Q) - ((heartDataBean.getValue() * (this.h - this.Q)) / this.j0);
            if (i2 <= 0) {
                heartDataBean.setBegin(true);
            }
            this.v0.put(heartDataBean.getMin() + "", heartDataBean);
        }
        this.l0 = new int[this.m0.size()];
        for (int i5 = 0; i5 < this.m0.size(); i5++) {
            this.l0[i5] = ((Integer) this.m0.get(i5)).intValue();
        }
        for (int i6 = 0; i6 < this.o0.size(); i6++) {
            HeartDataBean heartDataBean2 = (HeartDataBean) this.o0.get(i6);
            if (heartDataBean2.b > 35 && heartDataBean2.b < 220) {
                this.v0.put(heartDataBean2.getMin() + "", heartDataBean2);
                if (heartDataBean2.isBegin()) {
                    this.k0 = heartDataBean2;
                    this.f0.moveTo(heartDataBean2.c, heartDataBean2.d);
                    this.g0.moveTo(heartDataBean2.c, heartDataBean2.d);
                    this.f0.lineTo(heartDataBean2.c, heartDataBean2.d);
                    this.g0.lineTo(heartDataBean2.c, heartDataBean2.d);
                } else {
                    this.f0.lineTo(heartDataBean2.c, heartDataBean2.d);
                    this.g0.lineTo(heartDataBean2.c, heartDataBean2.d);
                    if ((i6 < this.o0.size() - 1 && ((HeartDataBean) this.o0.get(i6 + 1)).isBegin()) || i6 == this.o0.size() - 1) {
                        this.g0.lineTo(heartDataBean2.c, this.h - this.Q);
                        this.g0.lineTo(this.k0.c, this.h - this.Q);
                        this.g0.lineTo(this.k0.c, heartDataBean2.d);
                        this.g0.close();
                    }
                }
            }
        }
        Path path = this.h0;
        float f = this.q0;
        int i7 = this.O;
        int i8 = this.Q;
        path.moveTo(f, (i7 - i8) - (((this.h - i8) * 40) / this.j0));
        Path path2 = this.h0;
        float f2 = this.g - this.q0;
        int i9 = this.O;
        int i10 = this.Q;
        path2.lineTo(f2, (i9 - i10) - (((this.h - i10) * 40) / this.j0));
        Path path3 = this.h0;
        float f3 = this.q0;
        int i11 = this.O;
        int i12 = this.Q;
        path3.moveTo(f3, (i11 - i12) - (((this.h - i12) * 85) / this.j0));
        Path path4 = this.h0;
        float f4 = this.g - this.q0;
        int i13 = this.O;
        int i14 = this.Q;
        path4.lineTo(f4, (i13 - i14) - (((this.h - i14) * 85) / this.j0));
        Path path5 = this.h0;
        float f5 = this.q0;
        int i15 = this.O;
        int i16 = this.Q;
        path5.moveTo(f5, (i15 - i16) - (((this.h - i16) * GattError.GATT_WRONG_STATE) / this.j0));
        Path path6 = this.h0;
        float f6 = this.g - this.q0;
        int i17 = this.O;
        int i18 = this.Q;
        path6.lineTo(f6, (i17 - i18) - (((this.h - i18) * GattError.GATT_WRONG_STATE) / this.j0));
        Path path7 = this.h0;
        float f7 = this.q0;
        int i19 = this.O;
        int i20 = this.Q;
        path7.moveTo(f7, (i19 - i20) - (((this.h - i20) * 175) / this.j0));
        Path path8 = this.h0;
        float f8 = this.g - this.q0;
        int i21 = this.O;
        int i22 = this.Q;
        path8.lineTo(f8, (i21 - i22) - (((this.h - i22) * 175) / this.j0));
        if (this.o0.size() > 0) {
            if (z) {
                try {
                    if (this.o0.size() == 1) {
                        int min2 = ((HeartDataBean) this.o0.get(0)).getMin();
                        int i23 = this.g;
                        int i24 = this.q0;
                        this.o = ((min2 * (i23 - (i24 * 2))) / 1440) + i24;
                        HeartDataBean heartDataBean3 = (HeartDataBean) this.o0.get(0);
                        this.B0 = heartDataBean3;
                        OnSelectedListener onSelectedListener = this.p0;
                        if (onSelectedListener != null) {
                            onSelectedListener.onSelected(heartDataBean3);
                        }
                    } else {
                        List list2 = this.o0;
                        this.q = ((HeartDataBean) list2.get(list2.size() - 1)).c;
                        int[] iArr = this.l0;
                        List list3 = this.o0;
                        int iIntValue = getNumberThree(iArr, Integer.valueOf(((HeartDataBean) list3.get(list3.size() - 1)).a)).intValue();
                        int i25 = this.g;
                        int i26 = this.q0;
                        this.o = (((i25 - (i26 * 2)) * iIntValue) / 1440) + i26;
                        if (this.p0 != null) {
                            HeartDataBean heartDataBean4 = (HeartDataBean) this.v0.get(iIntValue + "");
                            this.B0 = heartDataBean4;
                            this.p0.onSelected(heartDataBean4);
                        }
                    }
                } catch (Exception e) {
                    XLog.i(e.getMessage());
                }
            } else {
                this.q = 720.0f;
                int iIntValue2 = getNumberThree(this.l0, Integer.valueOf((int) 720.0f)).intValue();
                int i27 = this.g;
                int i28 = this.q0;
                this.o = (((i27 - (i28 * 2)) * iIntValue2) / 1440) + i28;
                if (this.p0 != null) {
                    HeartDataBean heartDataBean5 = (HeartDataBean) this.v0.get(iIntValue2 + "");
                    this.B0 = heartDataBean5;
                    this.p0.onSelected(heartDataBean5);
                }
            }
        } else if (z) {
            if (this.p0 != null) {
                int todayMinNoPlus = new DateUtil().getTodayMinNoPlus();
                HeartDataBean heartDataBean6 = new HeartDataBean(todayMinNoPlus, 0, false, 5);
                this.B0 = heartDataBean6;
                int i29 = this.g;
                int i30 = this.q0;
                int i31 = (((i29 - (i30 * 2)) * todayMinNoPlus) / this.i0) + i30;
                heartDataBean6.c = i31;
                int i32 = this.O;
                int i33 = this.Q;
                heartDataBean6.d = (i32 - i33) - ((todayMinNoPlus * (this.h - i33)) / this.j0);
                this.o = i31;
                this.p0.onSelected(heartDataBean6);
            }
        } else if (this.p0 != null) {
            HeartDataBean heartDataBean7 = new HeartDataBean(720, 0, false, 5);
            this.B0 = heartDataBean7;
            int i34 = this.g;
            int i35 = this.q0;
            int i36 = (((i34 - (i35 * 2)) * 720) / this.i0) + i35;
            heartDataBean7.c = i36;
            int i37 = this.O;
            int i38 = this.Q;
            heartDataBean7.d = (i37 - i38) - (((this.h - i38) * 720) / this.j0);
            this.o = i36;
            this.p0.onSelected(heartDataBean7);
        }
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.s0 = new int[]{ContextCompat.getColor(context, R.color.q_view_heart_4), ContextCompat.getColor(context, R.color.q_view_heart_5), ContextCompat.getColor(context, R.color.q_view_heart_6)};
        this.t0 = new int[]{ContextCompat.getColor(context, R.color.q_view_heart_6), ContextCompat.getColor(context, R.color.q_view_heart_4), ContextCompat.getColor(context, R.color.q_view_heart_6)};
        Paint paint = new Paint();
        this.b0 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.b0.setAntiAlias(true);
        this.b0.setStrokeJoin(Paint.Join.ROUND);
        this.b0.setPathEffect(new CornerPathEffect(10.0f));
        this.b0.setColor(ContextCompat.getColor(context, R.color.q_view_heart_7));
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
        this.d0.setColor(ContextCompat.getColor(context, R.color.q_view_heart_8));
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
        initTimeStamp();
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

    private void initTimeStamp() {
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
        xTextChange5.setLabel("23:59");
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
            if (((HeartDataBean) this.o0.get(i2)).isBegin()) {
                canvas.drawCircle(r2.c, r2.d, dp2px(this.a, 0.1f), this.b0);
            }
        }
        float f3 = this.o;
        this.G.setShader(new LinearGradient(f3, this.O - this.Q, f3, 60.0f, this.t0, (float[]) null, Shader.TileMode.CLAMP));
        this.G.setStrokeWidth(3.0f);
        canvas.drawPath(this.h0, this.d0);
        this.E.setTextSize(dp2px(this.a, 10.0f));
        float textWidth = this.q0 - getTextWidth(this.E, "000");
        int i3 = this.O;
        int i4 = this.Q;
        canvas.drawText("40", textWidth, ((i3 - i4) - (((this.h - i4) * 40) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth2 = this.q0 - getTextWidth(this.E, "000");
        int i5 = this.O;
        int i6 = this.Q;
        canvas.drawText("85", textWidth2, ((i5 - i6) - (((this.h - i6) * 85) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth3 = this.q0 - getTextWidth(this.E, "0000");
        int i7 = this.O;
        int i8 = this.Q;
        canvas.drawText("130", textWidth3, ((i7 - i8) - (((this.h - i8) * GattError.GATT_WRONG_STATE) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth4 = this.q0 - getTextWidth(this.E, "0000");
        int i9 = this.O;
        int i10 = this.Q;
        canvas.drawText("175", textWidth4, ((i9 - i10) - (((this.h - i10) * 175) / this.j0)) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float f4 = this.o;
        canvas.drawLine(f4, this.O - this.Q, f4, 60.0f, this.G);
        if (this.B0 != null) {
            this.e0.setColor(SkinCompatResources.getColor(this.a, R.color.q_view_common_7));
            HeartDataBean heartDataBean = this.B0;
            canvas.drawCircle(heartDataBean.c, heartDataBean.d + dp2px(this.a, 2.0f), dp2px(this.a, 4.0f), this.e0);
            this.e0.setColor(SkinCompatResources.getColor(this.a, R.color.q_view_heart_2));
            HeartDataBean heartDataBean2 = this.B0;
            canvas.drawCircle(heartDataBean2.c, heartDataBean2.d + dp2px(this.a, 2.0f), dp2px(this.a, 3.0f), this.e0);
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
        setData(this.o0, this.u0);
        initXLabels();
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
            HeartDataBean heartDataBean = (HeartDataBean) this.v0.get(iIntValue + "");
            this.B0 = heartDataBean;
            OnSelectedListener onSelectedListener = this.p0;
            if (onSelectedListener != null) {
                if (heartDataBean == null) {
                    onSelectedListener.onSelected(new HeartDataBean(iIntValue, 0, false, 5));
                } else {
                    onSelectedListener.onSelected(heartDataBean);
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
            HeartDataBean heartDataBean2 = (HeartDataBean) this.v0.get(iIntValue2 + "");
            this.B0 = heartDataBean2;
            OnSelectedListener onSelectedListener2 = this.p0;
            if (onSelectedListener2 != null) {
                if (heartDataBean2 == null) {
                    onSelectedListener2.onSelected(new HeartDataBean(iIntValue2, 0, false, 5));
                } else {
                    onSelectedListener2.onSelected(heartDataBean2);
                }
            }
            postInvalidate();
        }
        return true;
    }

    public void setData(List<HeartDataBean> list, boolean z) {
        this.u0 = z;
        initTimeStamp();
        this.o0 = list;
        this.B0 = null;
        this.m0.clear();
        this.f0.reset();
        this.g0.reset();
        this.v0.clear();
        if (this.g > 0) {
            filterData(list, z);
        }
        postInvalidate();
    }

    public void setInterval(int i) {
        this.C0 = i;
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        this.p0 = onSelectedListener;
    }

    public QHeartLineChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i0 = 1440;
        this.j0 = 240;
        this.l0 = new int[288];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 100;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.v0 = new ArrayMap();
        this.C0 = 5;
        init(context, attributeSet);
    }

    public QHeartLineChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i0 = 1440;
        this.j0 = 240;
        this.l0 = new int[288];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 100;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.v0 = new ArrayMap();
        this.C0 = 5;
        init(context, attributeSet);
    }

    public QHeartLineChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i0 = 1440;
        this.j0 = 240;
        this.l0 = new int[288];
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.q0 = 100;
        this.r0 = new float[]{0.1f, 0.1f, 2.0f};
        this.s0 = new int[0];
        this.t0 = new int[0];
        this.v0 = new ArrayMap();
        this.C0 = 5;
        init(context, attributeSet);
    }
}
