package com.qcwireless.smart.ui.base.view;

import android.animation.ValueAnimator;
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
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QMuslimBarChart extends BaseChartView {
    public List b0;
    public Map c0;
    public List d0;
    public int e0;
    public int[] f0;
    public OnSelectedListener g0;
    public int h0;
    public DecimalFormat i0;
    public MuslimDataBean j0;
    public ChartAnimator k0;
    public Path l0;
    public Paint m0;

    public static class MuslimDataBean {
        public long a;
        public int b;

        public MuslimDataBean(long j, int i) {
            this.a = j;
            this.b = i;
        }

        public int getNumber() {
            return this.b;
        }

        public long getTimeStamp() {
            return this.a;
        }

        public void setNumber(int i) {
            this.b = i;
        }

        public void setTimeStamp(long j) {
            this.a = j;
        }
    }

    public interface OnSelectedListener {
        void onSelected(MuslimDataBean muslimDataBean);
    }

    public QMuslimBarChart(Context context) {
        super(context);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[24];
        this.h0 = 100;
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
        this.k0 = new ChartAnimator(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.base.view.QMuslimBarChart.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                QMuslimBarChart.this.postInvalidate();
            }
        });
        this.H.setStrokeWidth(dp2px(context, 0.05f));
        this.H.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        Paint paint = this.H;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.m0 = paint2;
        paint2.setAntiAlias(true);
        this.m0.setColor(SkinCompatResources.getColor(context, R.color.q_view_muslim_2));
        this.m0.setStrokeWidth(DpUtils.dp2px(context, 0.05f));
        this.m0.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.m0.setStyle(style);
        this.l0 = new Path();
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
        int i2 = i * 2;
        xTextChange2.setX((this.h0 + i2) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange2.setY(this.O - (this.t / 2.0f));
        xTextChange2.setMin(this.h0 + i);
        int i3 = i * 3;
        xTextChange2.setMax(this.h0 + i3);
        this.d0.add(xTextChange2);
        BaseChartView.XTextChange xTextChange3 = new BaseChartView.XTextChange();
        xTextChange3.setLabel("12:00");
        int i4 = i * 4;
        xTextChange3.setX((this.h0 + i4) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange3.setY(this.O - (this.t / 2.0f));
        xTextChange3.setMin(this.h0 + i3);
        int i5 = i * 5;
        xTextChange3.setMax(this.h0 + i5);
        this.d0.add(xTextChange3);
        BaseChartView.XTextChange xTextChange4 = new BaseChartView.XTextChange();
        xTextChange4.setLabel("18:00");
        int i6 = i * 6;
        xTextChange4.setX((this.h0 + i6) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange4.setY(this.O - (this.t / 2.0f));
        xTextChange4.setMin(this.h0 + i5);
        int i7 = i * 7;
        xTextChange4.setMax(this.h0 + i7);
        this.d0.add(xTextChange4);
        BaseChartView.XTextChange xTextChange5 = new BaseChartView.XTextChange();
        xTextChange5.setLabel("23:59");
        xTextChange5.setX((this.h0 + r0) - getTextWidth(this.E, "00:00"));
        xTextChange5.setY(this.O - (this.t / 2.0f));
        xTextChange5.setMin(this.h0 + i7);
        xTextChange5.setMax(this.h0 + (i * 8));
        this.d0.add(xTextChange5);
        this.l0.reset();
        this.l0.moveTo(this.h0, 0.0f);
        this.l0.lineTo(this.h0, this.O - this.Q);
        this.l0.moveTo(this.h0 + i2, 0.0f);
        this.l0.lineTo(this.h0 + i2, this.O - this.Q);
        this.l0.moveTo(this.h0 + i4, 0.0f);
        this.l0.lineTo(this.h0 + i4, this.O - this.Q);
        this.l0.moveTo(this.h0 + i6, 0.0f);
        this.l0.lineTo(this.h0 + i6, this.O - this.Q);
        this.l0.moveTo((this.h0 + r0) - (getTextWidth(this.E, "0000") / 2.0f), 0.0f);
        this.l0.lineTo((this.h0 + r0) - (getTextWidth(this.E, "0000") / 2.0f), this.O - this.Q);
    }

    public List<MuslimDataBean> getData() {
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
        canvas.drawPath(this.l0, this.m0);
        this.E.setTextSize(dp2px(this.a, 10.0f));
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
        int i = this.e0 / 4;
        this.E.setTextSize(dp2px(this.a, 6.0f));
        canvas.drawText("0", this.g - this.h0, (this.O - this.Q) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth3 = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i2 = this.O;
        int i3 = this.Q;
        canvas.drawText(i + "", textWidth3, ((i2 - i3) - (((i2 - i3) * i) / this.e0)) + getTextHeight(this.E, "0"), this.E);
        StringBuilder sb = new StringBuilder();
        sb.append(i * 2);
        sb.append("");
        String string = sb.toString();
        float textWidth4 = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i4 = this.O;
        int i5 = this.Q;
        canvas.drawText(string, textWidth4, ((i4 - i5) - ((r4 * (i4 - i5)) / this.e0)) + getTextHeight(this.E, "0"), this.E);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i * 3);
        sb2.append("");
        String string2 = sb2.toString();
        float textWidth5 = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i6 = this.O;
        int i7 = this.Q;
        canvas.drawText(string2, textWidth5, ((i6 - i7) - ((r4 * (i6 - i7)) / this.e0)) + getTextHeight(this.E, "0"), this.E);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i * 4);
        sb3.append("");
        String string3 = sb3.toString();
        float textWidth6 = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i8 = this.O;
        int i9 = this.Q;
        canvas.drawText(string3, textWidth6, ((i8 - i9) - ((r1 * (i8 - i9)) / this.e0)) + getTextHeight(this.E, "0"), this.E);
        for (MuslimDataBean muslimDataBean : this.b0) {
            if (muslimDataBean.getNumber() != 0) {
                this.F.setStrokeCap(Paint.Cap.ROUND);
                int number = (muslimDataBean.getNumber() * (this.O - this.Q)) / this.e0;
                muslimDataBean.getNumber();
                if (this.e0 - muslimDataBean.getNumber() <= 30) {
                    number = (int) (((muslimDataBean.getNumber() - 30) * (this.O - this.Q)) / this.e0);
                }
                if (number < 1) {
                    number = 1;
                }
                int phaseY = (int) (number * this.k0.getPhaseY());
                long timeStamp = muslimDataBean.getTimeStamp();
                int i10 = this.g;
                int i11 = this.h0;
                float f3 = ((timeStamp * ((long) (i10 - (i11 * 2)))) / 86400) + ((long) i11);
                float f4 = this.O - this.Q;
                long timeStamp2 = muslimDataBean.getTimeStamp();
                int i12 = this.g;
                int i13 = this.h0;
                canvas.drawLine(f3, f4, ((timeStamp2 * ((long) (i12 - (i13 * 2)))) / 86400) + ((long) i13), (this.O - this.Q) - phaseY, this.F);
            }
        }
        int[] iArr = {ContextCompat.getColor(this.a, R.color.ring_muslim_3), ContextCompat.getColor(this.a, R.color.ring_muslim_3), ContextCompat.getColor(this.a, R.color.ring_muslim_3)};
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
            MuslimDataBean muslimDataBean = (MuslimDataBean) this.c0.get(iIntValue + "");
            this.j0 = muslimDataBean;
            this.L = muslimDataBean.getNumber();
        } else {
            this.j0 = new MuslimDataBean(r4.getHour() * 3600, 0);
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
            this.o = motionEvent.getX();
            getParent().requestDisallowInterceptTouchEvent(true);
            float f = this.o;
            int i = this.h0;
            if (f < i) {
                this.o = i;
            }
            float f2 = this.o;
            float f3 = this.p;
            if (f2 > f3) {
                this.o = f3;
            }
            this.M.start();
            int i2 = (int) (((this.o - this.h0) * 86400.0f) / (this.g - (r0 * 2)));
            this.L = i2;
            int iIntValue = getNumberThree(this.f0, Integer.valueOf(i2)).intValue();
            int i3 = this.g;
            int i4 = this.h0;
            this.o = (((i3 - (i4 * 2)) * iIntValue) / 86400) + i4;
            if (this.c0.get(iIntValue + "") != null) {
                MuslimDataBean muslimDataBean = (MuslimDataBean) this.c0.get(iIntValue + "");
                this.j0 = muslimDataBean;
                this.L = muslimDataBean.getNumber();
            } else {
                this.L = 0;
            }
            postInvalidate();
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.N.start();
        } else if (action == 2) {
            float x = motionEvent.getX();
            this.o = x;
            float f4 = this.r;
            if (x < f4) {
                this.o = f4;
            }
            float f5 = this.o;
            float f6 = this.p;
            if (f5 > f6) {
                this.o = f6;
            }
            int i5 = (int) (((this.o - this.h0) * 86400.0f) / (this.g - (r0 * 2)));
            this.L = i5;
            int iIntValue2 = getNumberThree(this.f0, Integer.valueOf(i5)).intValue();
            int i6 = this.g;
            int i7 = this.h0;
            this.o = (((i6 - (i7 * 2)) * iIntValue2) / 86400) + i7;
            if (this.c0.get(iIntValue2 + "") != null) {
                MuslimDataBean muslimDataBean2 = (MuslimDataBean) this.c0.get(iIntValue2 + "");
                this.j0 = muslimDataBean2;
                this.L = muslimDataBean2.getNumber();
            } else {
                this.L = 0;
            }
            postInvalidate();
        }
        OnSelectedListener onSelectedListener = this.g0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.j0);
        }
        return true;
    }

    public void setData(List<MuslimDataBean> list) {
        this.b0 = list;
        this.e0 = 500;
        for (int i = 0; i < 24; i++) {
            Map map = this.c0;
            StringBuilder sb = new StringBuilder();
            int i2 = i * 3600;
            sb.append(i2);
            sb.append("");
            map.put(sb.toString(), new MuslimDataBean(i2, 0));
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            int number = list.get(i3).getNumber();
            if (number > this.e0) {
                this.e0 = ((number / 100) + 3) * 100;
            }
            this.c0.put(list.get(i3).getTimeStamp() + "", list.get(i3));
        }
        float hour = new DateUtil().getHour() * 3600;
        this.q = hour;
        int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) hour)).intValue();
        int i4 = this.g;
        int i5 = this.h0;
        this.o = (((i4 - (i5 * 2)) * iIntValue) / 86400) + i5;
        if (this.c0.get(iIntValue + "") != null) {
            MuslimDataBean muslimDataBean = (MuslimDataBean) this.c0.get(iIntValue + "");
            this.j0 = muslimDataBean;
            this.L = muslimDataBean.getNumber();
        } else {
            this.j0 = new MuslimDataBean(43200L, 0);
            this.L = 0;
        }
        OnSelectedListener onSelectedListener = this.g0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.j0);
        }
        postInvalidate();
        this.k0.animateY(1000);
    }

    public void setListener(OnSelectedListener onSelectedListener) {
        this.g0 = onSelectedListener;
    }

    public QMuslimBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[24];
        this.h0 = 100;
        init(context, attributeSet);
    }

    public QMuslimBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[24];
        this.h0 = 100;
        init(context, attributeSet);
    }

    public QMuslimBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[24];
        this.h0 = 100;
        init(context, attributeSet);
    }
}
