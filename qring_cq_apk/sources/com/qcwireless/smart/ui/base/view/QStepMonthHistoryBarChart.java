package com.qcwireless.smart.ui.base.view;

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
import androidx.core.content.ContextCompat;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.BaseChartView;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QStepMonthHistoryBarChart extends BaseChartView {
    public List b0;
    public Map c0;
    public List d0;
    public int e0;
    public int[] f0;
    public OnSelectedListener g0;
    public int h0;
    public StepDataBean i0;
    public DecimalFormat j0;
    public int[] k0;

    public interface OnSelectedListener {
        void onSelected(StepDataBean stepDataBean);
    }

    public static class StepDataBean {
        public long a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;

        public StepDataBean(long j, int i) {
            this.a = j;
            this.b = i;
        }

        public int getCalorie() {
            return this.d;
        }

        public int getDistance() {
            return this.c;
        }

        public int getSteps() {
            return this.b;
        }

        public long getTimeStamp() {
            return this.a;
        }

        public int getX() {
            return this.e;
        }

        public int getY() {
            return this.f;
        }

        public void setCalorie(int i) {
            this.d = i;
        }

        public void setDistance(int i) {
            this.c = i;
        }

        public void setSteps(int i) {
            this.b = i;
        }

        public void setTimeStamp(long j) {
            this.a = j;
        }

        public void setX(int i) {
            this.e = i;
        }

        public void setY(int i) {
            this.f = i;
        }
    }

    public QStepMonthHistoryBarChart(Context context) {
        super(context);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, null);
    }

    private void filterData(List<StepDataBean> list) {
        int daysOfMonth;
        for (StepDataBean stepDataBean : list) {
            if (stepDataBean.b > this.e0) {
                this.e0 = stepDataBean.getSteps();
            }
        }
        if (list.size() > 0) {
            daysOfMonth = DateUtil.getDaysOfMonth(new DateUtil(list.get(0).getTimeStamp(), true).toDate());
            this.c0.clear();
            this.f0 = new int[daysOfMonth];
        } else {
            daysOfMonth = 31;
        }
        int i = this.e0;
        if (i > 50000) {
            this.e0 = i + 10000;
        } else {
            this.e0 = i + 2000;
        }
        int textWidth = ((this.g - (this.h0 * 2)) - ((int) getTextWidth(this.H, "0"))) / (daysOfMonth - 1);
        for (int i2 = 0; i2 < list.size(); i2++) {
            StepDataBean stepDataBean2 = list.get(i2);
            int i3 = i2 * textWidth;
            stepDataBean2.setX(this.h0 + i3);
            this.f0[i2] = this.h0 + i3;
            stepDataBean2.setY((this.O - this.Q) - ((stepDataBean2.getSteps() * (this.O - this.Q)) / this.e0));
            this.c0.put((this.h0 + i3) + "", stepDataBean2);
        }
        initXLabel(list, daysOfMonth);
        float dayOfMonth = this.h0 + (DateUtil.getDayOfMonth() * textWidth);
        this.q = dayOfMonth;
        this.o = dayOfMonth;
        int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) dayOfMonth)).intValue();
        if (this.c0.get(iIntValue + "") != null) {
            Map map = this.c0;
            this.o = ((StepDataBean) map.get(iIntValue + "")).e;
            this.i0 = (StepDataBean) this.c0.get(iIntValue + "");
        }
        OnSelectedListener onSelectedListener = this.g0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.i0);
        }
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        DecimalFormat decimalFormat = new DecimalFormat("0.0", new DecimalFormatSymbols(Locale.US));
        this.j0 = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        this.k0 = new int[]{ContextCompat.getColor(context, R.color.q_view_step_3), ContextCompat.getColor(context, R.color.q_view_step_4), ContextCompat.getColor(context, R.color.q_view_step_3)};
        initAttr(context, attributeSet);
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
            this.O = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_line_height, 185));
            this.Q = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_bottom_offset, 30));
            typedArrayObtainStyledAttributes.recycle();
            initPublic(context, attributeSet);
        }
    }

    public List<StepDataBean> getData() {
        return this.b0;
    }

    public OnSelectedListener getListener() {
        return this.g0;
    }

    public void initXLabel(List<StepDataBean> list, int i) {
        if (this.g == 0) {
            this.g = getDisplay().getWidth();
        }
        int i2 = (this.g - (this.h0 * 2)) / (i - 1);
        this.d0.clear();
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i3 % 6 == 0 || i3 == list.size() - 1) {
                BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
                xTextChange.setLabel(new DateUtil(list.get(i3).getTimeStamp(), true).getMMddDate());
                if (new DateUtil(list.get(i3).getTimeStamp(), true).getDay() == 28) {
                    xTextChange.setX((((i2 * i3) + this.h0) - (getTextWidth(this.E, "00:00") / 2.0f)) + dp2px(this.a, 8.0f));
                } else {
                    xTextChange.setX(((i2 * i3) + this.h0) - (getTextWidth(this.E, "00:00") / 2.0f));
                }
                xTextChange.setY(this.O - (this.t / 2.0f));
                if (i3 == 0) {
                    xTextChange.setMin(1);
                    xTextChange.setMax((this.h0 + (i2 * 5)) - 30);
                } else {
                    xTextChange.setMin(this.h0 + ((i3 - 5) * i2) + 30);
                    xTextChange.setMax((this.h0 + ((i3 + 5) * i2)) - 30);
                }
                this.d0.add(xTextChange);
            }
        }
        this.r = this.h0;
        this.p = this.g - r8;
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
        String str = this.j0.format(((this.e0 / 3) * 1.0f) / 1000.0f) + "K";
        float textWidth = this.g - getTextWidth(this.H, "0000");
        int i8 = this.O;
        int i9 = this.Q;
        int i10 = this.e0;
        canvas.drawText(str, textWidth, (i8 - i9) - (((i10 / 3) * (i8 - i9)) / i10), this.E);
        int i11 = this.h0;
        int i12 = this.O;
        int i13 = this.Q;
        int i14 = this.e0;
        canvas.drawLine(i11, (i12 - i13) - ((((i14 / 3) * 2) * (i12 - i13)) / i14), this.g - i11, (i12 - i13) - ((((i14 / 3) * 2) * (i12 - i13)) / i14), this.H);
        String str2 = this.j0.format((((this.e0 / 3) * 2) * 1.0f) / 1000.0f) + "K";
        float textWidth2 = this.g - getTextWidth(this.H, "0000");
        int i15 = this.O;
        int i16 = this.Q;
        int i17 = this.e0;
        canvas.drawText(str2, textWidth2, (i15 - i16) - ((((i17 / 3) * 2) * (i15 - i16)) / i17), this.E);
        Paint paint = this.F;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.F.setStrokeWidth(dp2px(this.a, 2.0f));
        this.G.setStrokeCap(cap);
        this.G.setStrokeWidth(dp2px(this.a, 2.0f));
        for (StepDataBean stepDataBean : this.b0) {
            if (stepDataBean.getX() == this.o) {
                if (stepDataBean.getSteps() > 0) {
                    canvas.drawLine(stepDataBean.getX(), stepDataBean.getY(), stepDataBean.getX(), this.O - this.Q, this.G);
                }
            } else if (stepDataBean.getSteps() > 0) {
                canvas.drawLine(stepDataBean.getX(), stepDataBean.getY(), stepDataBean.getX(), this.O - this.Q, this.F);
            }
        }
        float f3 = this.o;
        this.G.setShader(new LinearGradient(f3, this.O - this.Q, f3, 60.0f, this.k0, (float[]) null, Shader.TileMode.CLAMP));
        this.G.setStrokeWidth(2.0f);
        float f4 = this.o;
        canvas.drawLine(f4, this.O - this.Q, f4, 60.0f, this.G);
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
        float f = this.g / 2;
        this.q = f;
        this.o = f;
        int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) f)).intValue();
        if (this.c0.get(iIntValue + "") != null) {
            Map map = this.c0;
            this.o = ((StepDataBean) map.get(iIntValue + "")).e;
            this.i0 = (StepDataBean) this.c0.get(iIntValue + "");
        }
        if (this.b0.size() > 0) {
            initXLabel(this.b0, DateUtil.getDaysOfMonth(new DateUtil(((StepDataBean) this.b0.get(0)).getTimeStamp(), true).toDate()));
            setData(this.b0);
        }
        this.p = this.g - this.k;
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            this.o = x;
            float f = this.r;
            if (x < f) {
                this.o = f;
            }
            float f2 = this.o;
            float f3 = this.p;
            if (f2 > f3) {
                this.o = f3;
            }
            this.M.start();
            int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) this.o)).intValue();
            if (this.c0.get(iIntValue + "") != null) {
                this.i0 = (StepDataBean) this.c0.get(iIntValue + "");
                Map map = this.c0;
                this.o = ((StepDataBean) map.get(iIntValue + "")).e;
            }
            postInvalidate();
        } else if (action == 1) {
            this.N.start();
        } else if (action == 2) {
            float x2 = motionEvent.getX();
            this.o = x2;
            float f4 = this.r;
            if (x2 < f4) {
                this.o = f4;
            }
            float f5 = this.o;
            float f6 = this.p;
            if (f5 > f6) {
                this.o = f6;
            }
            int iIntValue2 = getNumberThree(this.f0, Integer.valueOf((int) this.o)).intValue();
            if (this.c0.get(iIntValue2 + "") != null) {
                this.i0 = (StepDataBean) this.c0.get(iIntValue2 + "");
                Map map2 = this.c0;
                this.o = ((StepDataBean) map2.get(iIntValue2 + "")).e;
            }
            postInvalidate();
        }
        OnSelectedListener onSelectedListener = this.g0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.i0);
        }
        return true;
    }

    public void setData(List<StepDataBean> list) {
        this.e0 = 5000;
        this.b0.clear();
        this.b0 = list;
        if (this.g > 0) {
            filterData(list);
        }
    }

    public void setListener(OnSelectedListener onSelectedListener) {
        this.g0 = onSelectedListener;
    }

    public QStepMonthHistoryBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, attributeSet);
    }

    public QStepMonthHistoryBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, attributeSet);
    }

    public QStepMonthHistoryBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 5000;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, attributeSet);
    }
}
