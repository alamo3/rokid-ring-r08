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
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QMuslimMonthHistoryBarChart extends BaseChartView {
    public List b0;
    public Map c0;
    public List d0;
    public int e0;
    public int[] f0;
    public OnSelectedListener g0;
    public int h0;
    public MuslimDataBean i0;
    public DecimalFormat j0;
    public int[] k0;
    public Path l0;
    public Paint m0;

    public static class MuslimDataBean {
        public long a;
        public int b;
        public int c;
        public int d;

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

        public int getX() {
            return this.c;
        }

        public int getY() {
            return this.d;
        }

        public void setNumber(int i) {
            this.b = i;
        }

        public void setTimeStamp(long j) {
            this.a = j;
        }

        public void setX(int i) {
            this.c = i;
        }

        public void setY(int i) {
            this.d = i;
        }
    }

    public interface OnSelectedListener {
        void onSelected(MuslimDataBean muslimDataBean);
    }

    public QMuslimMonthHistoryBarChart(Context context) {
        super(context);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, null);
    }

    private void filterData(List<MuslimDataBean> list) {
        int daysOfMonth;
        for (MuslimDataBean muslimDataBean : list) {
            if (muslimDataBean.b > this.e0) {
                this.e0 = ((muslimDataBean.b / 100) + 2) * 100;
            }
        }
        if (list.size() > 0) {
            daysOfMonth = DateUtil.getDaysOfMonth(new DateUtil(list.get(0).getTimeStamp(), true).toDate());
            this.c0.clear();
            this.f0 = new int[daysOfMonth];
        } else {
            daysOfMonth = 31;
        }
        int textWidth = ((this.g - (this.h0 * 2)) - ((int) getTextWidth(this.H, "0"))) / (daysOfMonth - 1);
        for (int i = 0; i < list.size(); i++) {
            MuslimDataBean muslimDataBean2 = list.get(i);
            int i2 = i * textWidth;
            muslimDataBean2.setX(this.h0 + i2);
            this.f0[i] = this.h0 + i2;
            muslimDataBean2.setY((this.O - this.Q) - ((muslimDataBean2.getNumber() * (this.O - this.Q)) / this.e0));
            this.c0.put((this.h0 + i2) + "", muslimDataBean2);
        }
        initXLabel(list, daysOfMonth);
        float dayOfMonth = this.h0 + (DateUtil.getDayOfMonth() * textWidth);
        this.q = dayOfMonth;
        this.o = dayOfMonth;
        int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) dayOfMonth)).intValue();
        if (this.c0.get(iIntValue + "") != null) {
            Map map = this.c0;
            this.o = ((MuslimDataBean) map.get(iIntValue + "")).c;
            this.i0 = (MuslimDataBean) this.c0.get(iIntValue + "");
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
        this.k0 = new int[]{ContextCompat.getColor(context, R.color.ring_muslim_3), ContextCompat.getColor(context, R.color.ring_muslim_3), ContextCompat.getColor(context, R.color.ring_muslim_3)};
        initAttr(context, attributeSet);
        this.H.setStrokeWidth(dp2px(context, 0.05f));
        this.H.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        Paint paint = this.H;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.l0 = new Path();
        Paint paint2 = new Paint();
        this.m0 = paint2;
        paint2.setAntiAlias(true);
        this.m0.setColor(SkinCompatResources.getColor(context, R.color.q_view_muslim_2));
        this.m0.setStrokeWidth(DpUtils.dp2px(context, 0.05f));
        this.m0.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.m0.setStyle(style);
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

    public List<MuslimDataBean> getData() {
        return this.b0;
    }

    public OnSelectedListener getListener() {
        return this.g0;
    }

    public void initXLabel(List<MuslimDataBean> list, int i) {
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
        this.p = this.g - r9;
        this.l0.reset();
        int i4 = this.g;
        int i5 = this.h0;
        int i6 = (i4 - (i5 * 2)) / 29;
        this.l0.moveTo(i5, 0.0f);
        this.l0.lineTo(this.h0, this.O - this.Q);
        int i7 = i6 * 7;
        this.l0.moveTo(this.h0 + i7, 0.0f);
        this.l0.lineTo(this.h0 + i7, this.O - this.Q);
        int i8 = i6 * 14;
        this.l0.moveTo(this.h0 + i8, 0.0f);
        this.l0.lineTo(this.h0 + i8, this.O - this.Q);
        int i9 = i6 * 21;
        this.l0.moveTo(this.h0 + i9, 0.0f);
        this.l0.lineTo(this.h0 + i9, this.O - this.Q);
        int i10 = i6 * 28;
        this.l0.moveTo((this.h0 + i10) - (getTextWidth(this.E, "0000") / 2.0f), 0.0f);
        this.l0.lineTo((this.h0 + i10) - (getTextWidth(this.E, "0000") / 2.0f), this.O - this.Q);
    }

    @Override // com.qcwireless.smart.ui.base.view.BaseChartView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.l;
        this.j = (f * 2.0f) + 5.0f;
        float f2 = this.k;
        this.m = (f - f2) + f2;
        this.n = f2 * 2.0f;
        this.E.setTextSize(dp2px(this.a, 10.0f));
        for (BaseChartView.XTextChange xTextChange : this.d0) {
            if (this.o <= xTextChange.getMin() || this.o > xTextChange.getMax()) {
                canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.E);
            } else {
                canvas.drawText(xTextChange.c, xTextChange.d, this.O - this.n, this.E);
            }
        }
        canvas.drawPath(this.l0, this.m0);
        Paint paint = this.F;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.F.setStrokeWidth(dp2px(this.a, 2.0f));
        this.G.setStrokeCap(cap);
        this.G.setStrokeWidth(dp2px(this.a, 2.0f));
        for (MuslimDataBean muslimDataBean : this.b0) {
            if (muslimDataBean.getX() == this.o) {
                if (muslimDataBean.getNumber() > 0) {
                    canvas.drawLine(muslimDataBean.getX(), muslimDataBean.getY(), muslimDataBean.getX(), this.O - this.Q, this.G);
                }
            } else if (muslimDataBean.getNumber() > 0) {
                canvas.drawLine(muslimDataBean.getX(), muslimDataBean.getY(), muslimDataBean.getX(), this.O - this.Q, this.F);
            }
        }
        int i = this.e0 / 4;
        this.E.setTextSize(dp2px(this.a, 6.0f));
        canvas.drawText("0", this.g - this.h0, (this.O - this.Q) + (getTextHeight(this.E, "00") / 2.0f), this.E);
        float textWidth = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i2 = this.O;
        int i3 = this.Q;
        canvas.drawText(i + "", textWidth, ((i2 - i3) - (((i2 - i3) * i) / this.e0)) + getTextHeight(this.E, "0"), this.E);
        StringBuilder sb = new StringBuilder();
        sb.append(i * 2);
        sb.append("");
        String string = sb.toString();
        float textWidth2 = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i4 = this.O;
        int i5 = this.Q;
        canvas.drawText(string, textWidth2, ((i4 - i5) - ((r4 * (i4 - i5)) / this.e0)) + getTextHeight(this.E, "0"), this.E);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i * 3);
        sb2.append("");
        String string2 = sb2.toString();
        float textWidth3 = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i6 = this.O;
        int i7 = this.Q;
        canvas.drawText(string2, textWidth3, ((i6 - i7) - ((r4 * (i6 - i7)) / this.e0)) + getTextHeight(this.E, "0"), this.E);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i * 4);
        sb3.append("");
        String string3 = sb3.toString();
        float textWidth4 = (this.g - this.h0) - getTextWidth(this.E, "00");
        int i8 = this.O;
        int i9 = this.Q;
        canvas.drawText(string3, textWidth4, ((i8 - i9) - ((r0 * (i8 - i9)) / this.e0)) + getTextHeight(this.E, "0"), this.E);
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
            this.o = ((MuslimDataBean) map.get(iIntValue + "")).c;
            this.i0 = (MuslimDataBean) this.c0.get(iIntValue + "");
        }
        if (this.b0.size() > 0) {
            initXLabel(this.b0, DateUtil.getDaysOfMonth(new DateUtil(((MuslimDataBean) this.b0.get(0)).getTimeStamp(), true).toDate()));
            setData(this.b0);
        } else {
            initXLabel(this.b0, 31);
        }
        this.p = this.g - this.k;
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.o = motionEvent.getX();
            getParent().requestDisallowInterceptTouchEvent(true);
            float f = this.o;
            float f2 = this.r;
            if (f < f2) {
                this.o = f2;
            }
            float f3 = this.o;
            float f4 = this.p;
            if (f3 > f4) {
                this.o = f4;
            }
            this.M.start();
            int iIntValue = getNumberThree(this.f0, Integer.valueOf((int) this.o)).intValue();
            if (this.c0.get(iIntValue + "") != null) {
                this.i0 = (MuslimDataBean) this.c0.get(iIntValue + "");
                Map map = this.c0;
                this.o = ((MuslimDataBean) map.get(iIntValue + "")).c;
            }
            postInvalidate();
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.N.start();
        } else if (action == 2) {
            float x = motionEvent.getX();
            this.o = x;
            float f5 = this.r;
            if (x < f5) {
                this.o = f5;
            }
            float f6 = this.o;
            float f7 = this.p;
            if (f6 > f7) {
                this.o = f7;
            }
            int iIntValue2 = getNumberThree(this.f0, Integer.valueOf((int) this.o)).intValue();
            if (this.c0.get(iIntValue2 + "") != null) {
                this.i0 = (MuslimDataBean) this.c0.get(iIntValue2 + "");
                Map map2 = this.c0;
                this.o = ((MuslimDataBean) map2.get(iIntValue2 + "")).c;
            }
            postInvalidate();
        }
        OnSelectedListener onSelectedListener = this.g0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.i0);
        }
        return true;
    }

    public void setData(final List<MuslimDataBean> list) {
        this.e0 = 500;
        this.b0.clear();
        this.b0 = list;
        if (this.g > 0) {
            filterData(list);
        } else {
            postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.base.view.QMuslimMonthHistoryBarChart.1
                @Override // java.lang.Runnable
                public void run() {
                    QMuslimMonthHistoryBarChart.this.setData(list);
                }
            }, 300L);
        }
    }

    public void setListener(OnSelectedListener onSelectedListener) {
        this.g0 = onSelectedListener;
    }

    public QMuslimMonthHistoryBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, attributeSet);
    }

    public QMuslimMonthHistoryBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, attributeSet);
    }

    public QMuslimMonthHistoryBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.e0 = 500;
        this.f0 = new int[31];
        this.h0 = 100;
        init(context, attributeSet);
    }
}
