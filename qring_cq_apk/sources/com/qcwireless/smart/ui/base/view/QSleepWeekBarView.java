package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QSleepWeekBarView extends BaseChartView {
    public Paint b0;
    public int c0;
    public int d0;
    public List e0;
    public List f0;
    public int[] g0;
    public SleepDataBean h0;
    public Map i0;
    public OnSelectedListener j0;

    public interface OnSelectedListener {
        void onSelected(SleepDataBean sleepDataBean);
    }

    public QSleepWeekBarView(Context context) {
        super(context);
        this.c0 = 100;
        this.d0 = 540;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new int[8];
        this.i0 = new ArrayMap();
        this.a = context;
        initPaint(context, null);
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

    public OnSelectedListener getListener() {
        return this.j0;
    }

    public void initPaint(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.b0 = paint;
        paint.setAntiAlias(true);
        this.b0.setStyle(Paint.Style.STROKE);
        this.b0.setStrokeWidth(22.0f);
        initAttr(context, attributeSet);
    }

    public void initXLabel(List<SleepDataBean> list) {
        int i = (this.g - (this.c0 * 2)) / 6;
        this.f0.clear();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i2 % 2 == 0) {
                BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
                xTextChange.setLabel(new DateUtil(list.get(i2).getUnixTime(), true).getMMddDate());
                xTextChange.setX(((i * i2) + this.c0) - (getTextWidth(this.E, "00:00") / 2.0f));
                xTextChange.setY(this.O - (this.t / 2.0f));
                if (i2 == 0) {
                    xTextChange.setMin(1);
                    xTextChange.setMax(this.c0 + i);
                } else {
                    xTextChange.setMin(this.c0 + ((i2 - 1) * i));
                    xTextChange.setMax(this.c0 + ((i2 + 1) * i));
                }
                this.f0.add(xTextChange);
            }
        }
        this.r = this.c0;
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
        for (BaseChartView.XTextChange xTextChange : this.f0) {
            if (this.o <= xTextChange.getMin() || this.o > xTextChange.getMax()) {
                canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.E);
            } else {
                canvas.drawText(xTextChange.c, xTextChange.d, this.O - this.n, this.E);
            }
        }
        int i = (this.g - (this.c0 * 2)) / 6;
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            SleepDataBean sleepDataBean = (SleepDataBean) this.e0.get(i2);
            float totalTime = (sleepDataBean.getTotalTime() * (this.O - this.Q)) / this.d0;
            int deepScale = (int) (sleepDataBean.getDeepScale() * totalTime);
            int lightScale = (int) (sleepDataBean.getLightScale() * totalTime);
            int awakeScale = (int) (sleepDataBean.getAwakeScale() * totalTime);
            int rapidScale = (int) (sleepDataBean.getRapidScale() * totalTime);
            this.b0.setColor(ContextCompat.getColor(this.a, R.color.q_view_sleep_1));
            int i3 = this.c0;
            int i4 = i2 * i;
            int i5 = this.O;
            int i6 = this.Q;
            canvas.drawLine(i3 + i4, i5 - i6, i3 + i4, (i5 - i6) - deepScale, this.b0);
            this.b0.setColor(ContextCompat.getColor(this.a, R.color.q_view_sleep_2));
            int i7 = this.c0;
            int i8 = this.O;
            int i9 = this.Q;
            canvas.drawLine(i7 + i4, (i8 - i9) - deepScale, i7 + i4, ((i8 - i9) - deepScale) - lightScale, this.b0);
            this.b0.setColor(ContextCompat.getColor(this.a, R.color.q_view_sleep_6));
            int i10 = this.c0;
            int i11 = this.O;
            int i12 = this.Q;
            canvas.drawLine(i10 + i4, ((i11 - i12) - deepScale) - lightScale, i10 + i4, (((i11 - i12) - deepScale) - lightScale) - rapidScale, this.b0);
            this.b0.setColor(ContextCompat.getColor(this.a, R.color.q_view_sleep_3));
            int i13 = this.c0;
            int i14 = this.O;
            int i15 = this.Q;
            canvas.drawLine(i13 + i4, (((i14 - i15) - deepScale) - lightScale) - rapidScale, i13 + i4, ((((i14 - i15) - deepScale) - lightScale) - rapidScale) - awakeScale, this.b0);
        }
        int[] iArr = {ContextCompat.getColor(this.a, R.color.q_view_sleep_5), ContextCompat.getColor(this.a, R.color.q_view_sleep_4), ContextCompat.getColor(this.a, R.color.q_view_sleep_5)};
        float f3 = this.o;
        this.G.setShader(new LinearGradient(f3, this.O - this.Q, f3, 60.0f, iArr, (float[]) null, Shader.TileMode.CLAMP));
        this.G.setStrokeWidth(dp2px(this.a, 1.0f));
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
        initXLabel(this.e0);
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
        setMeasuredDimension(this.g, this.h);
        this.p = this.g - this.k;
        this.o = r2 / 2;
        initXLabel(this.e0);
        if (this.e0.size() > 0) {
            setData(this.e0);
        }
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
            int iIntValue = getNumberThree(this.g0, Integer.valueOf((int) this.o)).intValue();
            if (this.i0.get(iIntValue + "") != null) {
                this.h0 = (SleepDataBean) this.i0.get(iIntValue + "");
                this.o = ((SleepDataBean) this.i0.get(iIntValue + "")).o;
            }
            postInvalidate();
        } else if (action == 1) {
            this.N.start();
        } else if (action == 2) {
            if (Math.abs(motionEvent.getX() - this.o) > 30.0f) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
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
            int iIntValue2 = getNumberThree(this.g0, Integer.valueOf((int) this.o)).intValue();
            if (this.i0.get(iIntValue2 + "") != null) {
                this.h0 = (SleepDataBean) this.i0.get(iIntValue2 + "");
                this.o = ((SleepDataBean) this.i0.get(iIntValue2 + "")).o;
            }
            postInvalidate();
        }
        OnSelectedListener onSelectedListener = this.j0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.h0);
        }
        return true;
    }

    public void setData(List<SleepDataBean> list) {
        this.e0.clear();
        this.e0.addAll(list);
        for (SleepDataBean sleepDataBean : list) {
            if (sleepDataBean.getTotalTime() >= this.d0) {
                this.d0 = sleepDataBean.getTotalTime();
            }
        }
        this.d0 += 60;
        int i = (this.g - (this.c0 * 2)) / 6;
        for (int i2 = 0; i2 < list.size(); i2++) {
            SleepDataBean sleepDataBean2 = list.get(i2);
            int i3 = i2 * i;
            sleepDataBean2.setX(this.c0 + i3);
            this.g0[i2] = this.c0 + i3;
            this.i0.put((this.c0 + i3) + "", sleepDataBean2);
        }
        initXLabel(list);
        Calendar.getInstance().setTime(new Date());
        float f = this.c0 + ((r9.get(7) - 1) * i);
        this.q = f;
        this.o = f;
        int iIntValue = getNumberThree(this.g0, Integer.valueOf((int) f)).intValue();
        if (this.i0.get(iIntValue + "") != null) {
            this.o = ((SleepDataBean) this.i0.get(iIntValue + "")).o;
            this.h0 = (SleepDataBean) this.i0.get(iIntValue + "");
        }
        OnSelectedListener onSelectedListener = this.j0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.h0);
        }
        postInvalidate();
    }

    public void setListener(OnSelectedListener onSelectedListener) {
        this.j0 = onSelectedListener;
    }

    public static class SleepDataBean {
        public long a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public float g;
        public float h;
        public float i;
        public float j;
        public int k;
        public int l;
        public int m;
        public int n;
        public float o;
        public float p;

        public SleepDataBean(long j, int i, int i2, int i3, int i4, float f, float f2, float f3) {
            this.a = j;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.g = f;
            this.h = f2;
            this.i = f3;
        }

        public int getAwake() {
            return this.e;
        }

        public float getAwakeScale() {
            return this.i;
        }

        public int getBedtime() {
            return this.k;
        }

        public float getDeepScale() {
            return this.g;
        }

        public int getDeepTime() {
            return this.c;
        }

        public int getHeart() {
            return this.l;
        }

        public int getHrv() {
            return this.n;
        }

        public float getLightScale() {
            return this.h;
        }

        public int getLightTime() {
            return this.d;
        }

        public int getRapid() {
            return this.f;
        }

        public float getRapidScale() {
            return this.j;
        }

        public int getSpo2() {
            return this.m;
        }

        public int getTotalTime() {
            return this.b;
        }

        public long getUnixTime() {
            return this.a;
        }

        public float getX() {
            return this.o;
        }

        public float getY() {
            return this.p;
        }

        public void setAwake(int i) {
            this.e = i;
        }

        public void setAwakeScale(float f) {
            this.i = f;
        }

        public void setBedtime(int i) {
            this.k = i;
        }

        public void setDeepScale(float f) {
            this.g = f;
        }

        public void setDeepTime(int i) {
            this.c = i;
        }

        public void setHeart(int i) {
            this.l = i;
        }

        public void setHrv(int i) {
            this.n = i;
        }

        public void setLightScale(float f) {
            this.h = f;
        }

        public void setLightTime(int i) {
            this.d = i;
        }

        public void setRapid(int i) {
            this.f = i;
        }

        public void setRapidScale(float f) {
            this.j = f;
        }

        public void setSpo2(int i) {
            this.m = i;
        }

        public void setTotalTime(int i) {
            this.b = i;
        }

        public void setUnixTime(long j) {
            this.a = j;
        }

        public void setX(float f) {
            this.o = f;
        }

        public void setY(float f) {
            this.p = f;
        }

        public SleepDataBean(long j, int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, float f4) {
            this.a = j;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = f;
            this.h = f2;
            this.i = f3;
            this.j = f4;
        }

        public SleepDataBean(long j, int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, float f4, int i6, int i7, int i8, int i9) {
            this.a = j;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = f;
            this.h = f2;
            this.i = f3;
            this.j = f4;
            this.k = i6;
            this.l = i7;
            this.m = i8;
            this.n = i9;
        }
    }

    public QSleepWeekBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c0 = 100;
        this.d0 = 540;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new int[8];
        this.i0 = new ArrayMap();
        this.a = context;
        initPaint(context, attributeSet);
    }

    public QSleepWeekBarView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c0 = 100;
        this.d0 = 540;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new int[8];
        this.i0 = new ArrayMap();
        this.a = context;
        initPaint(context, attributeSet);
    }

    public QSleepWeekBarView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.c0 = 100;
        this.d0 = 540;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new int[8];
        this.i0 = new ArrayMap();
        this.a = context;
        initPaint(context, attributeSet);
    }
}
