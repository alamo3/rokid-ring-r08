package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.BaseChartView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RingEditSleepBarChart extends BaseChartView {
    public int B0;
    public int C0;
    public int D0;
    public int E0;
    public List F0;
    public int G0;
    public int H0;
    public int I0;
    public List b0;
    public Map c0;
    public List d0;
    public OnSelectedListener e0;
    public int f0;
    public Paint g0;
    public long[] h0;
    public long i0;
    public long j0;
    public SleepDataBean k0;
    public Paint l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;

    public interface OnSelectedListener {
        void onSelected(SleepDataBean sleepDataBean);
    }

    public class SleepChartData {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean[] e;

        public SleepChartData() {
        }

        public int getBlockType() {
            return this.c;
        }

        public boolean[] getFourAngles() {
            return this.e;
        }

        public int getMinutes() {
            return this.b;
        }

        public int getNextType() {
            return this.d;
        }

        public int getStartMinute() {
            return this.a;
        }

        public void setBlockType(int i) {
            this.c = i;
        }

        public void setFourAngles(boolean[] zArr) {
            this.e = zArr;
        }

        public void setMinutes(int i) {
            this.b = i;
        }

        public void setNextType(int i) {
            this.d = i;
        }

        public void setStartMinute(int i) {
            this.a = i;
        }

        public String toString() {
            return "SleepChartData{startMinute=" + this.a + ", minutes=" + this.b + ", blockType=" + this.c + ", nextType=" + this.d + ", fourAngles=" + Arrays.toString(this.e) + '}';
        }
    }

    public static class SleepDataBean {
        public long a;
        public long b;
        public int c;

        public SleepDataBean() {
        }

        public long getSleepEnd() {
            return this.b;
        }

        public long getSleepStart() {
            return this.a;
        }

        public int getType() {
            return this.c;
        }

        public void setSleepEnd(long j) {
            this.b = j;
        }

        public void setSleepStart(long j) {
            this.a = j;
        }

        public void setType(int i) {
            this.c = i;
        }

        public SleepDataBean(long j, long j2, int i) {
            this.a = j;
            this.b = j2;
            this.c = i;
        }
    }

    public class SleepLineTimeData {
        public int a;
        public String b;
        public boolean c;

        public SleepLineTimeData() {
        }

        public String getTimeS() {
            return this.b;
        }

        public int getTimeX() {
            return this.a;
        }

        public boolean isShowTime() {
            return this.c;
        }

        public void setShowTime(boolean z) {
            this.c = z;
        }

        public void setTimeS(String str) {
            this.b = str;
        }

        public void setTimeX(int i) {
            this.a = i;
        }

        public SleepLineTimeData(int i, String str, boolean z) {
            this.a = i;
            this.b = str;
            this.c = z;
        }
    }

    public RingEditSleepBarChart(Context context) {
        super(context);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.f0 = 100;
        this.m0 = -17846;
        this.n0 = -6907905;
        this.o0 = -13955245;
        this.p0 = -1329156;
        this.q0 = -1996488705;
        this.r0 = 1;
        this.s0 = 1;
        this.t0 = 1;
        this.u0 = 1;
        this.v0 = 120;
        this.B0 = 5;
        this.C0 = 3;
        this.D0 = 4600;
        this.E0 = 24000;
        this.G0 = -1;
        init(context, null);
    }

    private void drawBlock(Canvas canvas, int i, int i2, int i3, int i4, boolean[] zArr) {
        if (zArr == null || zArr.length < 4) {
            return;
        }
        int color = parseColor(i);
        this.l0.setColor(color);
        int i5 = i3 + this.f0;
        int i6 = this.G0;
        int i7 = i6 != -1 ? i6 - this.C0 : i5 - this.C0;
        int blockHeight = parseBlockHeight(i);
        int i8 = i5 + i4;
        this.G0 = i8;
        int i9 = this.v0 + blockHeight;
        int i10 = this.B0;
        if (i4 < 28) {
            i10 = (i4 * i10) / 28;
        }
        Path path = new Path();
        if (zArr[0]) {
            float f = i7;
            path.moveTo(f, blockHeight + i10);
            float f2 = blockHeight;
            path.quadTo(f, f2, i7 + i10, f2);
        } else {
            float f3 = i7;
            path.moveTo(f3, blockHeight - i10);
            float f4 = blockHeight;
            path.quadTo(f3, f4, i7 + i10, f4);
        }
        if (zArr[1]) {
            float f5 = blockHeight;
            path.lineTo(i8 - i10, f5);
            float f6 = i8;
            path.quadTo(f6, f5, f6, blockHeight + i10);
        } else {
            float f7 = blockHeight;
            path.lineTo(i8 - i10, f7);
            float f8 = i8;
            path.quadTo(f8, f7, f8, blockHeight - i10);
        }
        if (zArr[2]) {
            float f9 = i8;
            path.lineTo(f9, i9 - i10);
            float f10 = i9;
            path.quadTo(f9, f10, i8 - i10, f10);
        } else {
            float f11 = i8;
            path.lineTo(f11, i9 + i10);
            float f12 = i9;
            path.quadTo(f11, f12, i8 - i10, f12);
        }
        if (zArr[3]) {
            float f13 = i9;
            path.lineTo(i7 + i10, f13);
            float f14 = i7;
            path.quadTo(f14, f13, f14, i9 - i10);
        } else {
            float f15 = i9;
            path.lineTo(i7 + i10, f15);
            float f16 = i7;
            path.quadTo(f16, f15, f16, i10 + i9);
        }
        path.close();
        canvas.drawPath(path, this.l0);
        if (i2 != 0) {
            int blockHeight2 = parseBlockHeight(i2);
            int[] iArr = {color, parseColor(i2)};
            float[] fArr = {0.0f, 1.0f};
            if (blockHeight > blockHeight2) {
                blockHeight2 += this.v0;
            } else {
                blockHeight = i9;
            }
            float f17 = i8;
            int i11 = this.C0;
            float f18 = blockHeight;
            float f19 = blockHeight2;
            this.l0.setShader(new LinearGradient(f17 - (i11 / 2.0f), f18, f17 - (i11 / 2.0f), f19, iArr, fArr, Shader.TileMode.CLAMP));
            this.l0.setStrokeWidth(this.C0);
            int i12 = this.C0;
            canvas.drawLine(f17 - (i12 / 2.0f), f18, f17 - (i12 / 2.0f), f19, this.l0);
        }
    }

    private void drawDiagonalLines(Canvas canvas, RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        while (true) {
            if (f > rectF.right && f2 > rectF.bottom) {
                return;
            }
            canvas.drawLine(f, rectF.top, rectF.left, f2, this.G);
            f += 20.0f;
            f2 += 20.0f;
        }
    }

    private void drawSleepView(Canvas canvas) {
        if (this.F0 != null) {
            dp2px(getContext(), 7.0f);
            this.v0 = (int) dp2px(getContext(), 28.0f);
            this.C0 = (int) dp2px(getContext(), 1.0f);
            this.r0 = 10;
            int height = (int) (((getHeight() - this.v0) - this.r0) - dp2px(this.a, 50.0f));
            int i = this.r0;
            this.u0 = (height / 3) + i;
            this.s0 = ((height * 2) / 3) + i;
            this.t0 = height;
            int i2 = this.g - (this.f0 * 2);
            this.D0 = i2;
            if (this.E0 == 0) {
                this.E0 = 1;
            }
            this.G0 = -1;
            for (SleepChartData sleepChartData : this.F0) {
                long startMinute = sleepChartData.getStartMinute();
                long j = this.i0;
                long j2 = i2;
                int i3 = (int) (((startMinute - j) * j2) / (this.j0 - j));
                long startMinute2 = sleepChartData.getStartMinute() + sleepChartData.getMinutes();
                long j3 = this.i0;
                drawBlock(canvas, sleepChartData.getBlockType(), sleepChartData.getNextType(), i3, (int) ((((startMinute2 - j3) * j2) / (this.j0 - j3)) - ((long) i3)), sleepChartData.getFourAngles());
            }
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.l0 = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.l0.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.g0 = paint2;
        paint2.setAntiAlias(true);
        this.g0.setStyle(style);
        this.g0.setStrokeWidth(1.5f);
        this.m0 = ContextCompat.getColor(context, R.color.q_view_sleep_3);
        this.n0 = ContextCompat.getColor(context, R.color.q_view_sleep_2);
        this.o0 = ContextCompat.getColor(context, R.color.q_view_sleep_1);
        this.p0 = ContextCompat.getColor(context, R.color.q_view_sleep_6);
        initAttr(context, attributeSet);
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
        int i = (this.g - (this.f0 * 2)) / 8;
        BaseChartView.XTextChange xTextChange = new BaseChartView.XTextChange();
        xTextChange.setLabel(new DateUtil(this.i0, true).getHHmmDate());
        xTextChange.setX(this.f0 - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange.setY(this.O - (this.t / 2.0f));
        xTextChange.setMin(1);
        xTextChange.setMax(this.f0 + i);
        this.d0.add(xTextChange);
        BaseChartView.XTextChange xTextChange2 = new BaseChartView.XTextChange();
        xTextChange2.setLabel(new DateUtil(this.j0, true).getHHmmDate());
        xTextChange2.setX((this.f0 + r3) - (getTextWidth(this.E, "00:00") / 2.0f));
        xTextChange2.setY(this.O - (this.t / 2.0f));
        xTextChange2.setMin(this.f0 + (i * 7));
        xTextChange2.setMax(this.f0 + (i * 8) + 10);
        this.d0.add(xTextChange2);
        this.r = this.f0;
        this.p = this.g - r0;
    }

    private boolean isWithinBitmap(int i, int i2, float f, float f2, Bitmap bitmap) {
        float width = f - (bitmap.getWidth() / 2);
        float width2 = f + (bitmap.getWidth() / 2);
        float height = f2 - (bitmap.getHeight() / 2);
        float height2 = f2 + (bitmap.getHeight() / 2);
        float f3 = i;
        if (f3 >= width && f3 <= width2) {
            float f4 = i2;
            if (f4 >= height && f4 <= height2) {
                return true;
            }
        }
        return false;
    }

    private int parseBlockHeight(int i) {
        if (i == 1) {
            return this.t0;
        }
        if (i == 2) {
            return this.s0;
        }
        if (i == 3) {
            return this.r0;
        }
        if (i != 5) {
            return 60;
        }
        return this.u0;
    }

    private int parseColor(int i) {
        if (i == 1) {
            return this.o0;
        }
        if (i == 2) {
            return this.n0;
        }
        if (i == 3) {
            return this.m0;
        }
        if (i != 5) {
            return -1;
        }
        return this.p0;
    }

    public List<SleepDataBean> getData() {
        return this.b0;
    }

    public boolean[] getFourAngles(int i, int i2, int i3) {
        boolean[] zArr = new boolean[4];
        if (i == 3) {
            zArr[0] = true;
            zArr[1] = true;
            if (i2 == 0) {
                zArr[3] = true;
            } else {
                zArr[3] = false;
            }
            if (i3 == 0) {
                zArr[2] = true;
            } else {
                zArr[2] = false;
            }
        } else if (i == 1) {
            zArr[2] = true;
            zArr[3] = true;
            if (i2 == 0) {
                zArr[0] = true;
            } else {
                zArr[0] = false;
            }
            if (i3 == 0) {
                zArr[1] = true;
            } else {
                zArr[1] = false;
            }
        } else if (i == 2) {
            if (i2 == 0) {
                zArr[0] = true;
                zArr[3] = true;
            } else if (i2 == 1) {
                zArr[0] = true;
                zArr[3] = false;
            } else {
                zArr[0] = false;
                zArr[3] = true;
            }
            if (i3 == 0) {
                zArr[1] = true;
                zArr[2] = true;
            } else if (i3 == 1) {
                zArr[1] = true;
                zArr[2] = false;
            } else {
                zArr[1] = false;
                zArr[2] = true;
            }
        } else if (i == 5) {
            if (i2 == 0) {
                zArr[0] = true;
                zArr[3] = true;
            } else if (i2 == 3) {
                zArr[0] = false;
                zArr[3] = true;
            } else {
                zArr[0] = true;
                zArr[3] = false;
            }
            if (i3 == 0) {
                zArr[1] = true;
                zArr[2] = true;
            } else if (i3 == 3) {
                zArr[1] = false;
                zArr[2] = true;
            } else {
                zArr[1] = true;
                zArr[2] = false;
            }
        }
        return zArr;
    }

    public OnSelectedListener getListener() {
        return this.e0;
    }

    public long getNumberRecent(long[] jArr, long j) {
        long jAbs = Math.abs(j - jArr[0]);
        long j2 = jArr[0];
        for (long j3 : jArr) {
            long jAbs2 = Math.abs(j - j3);
            if (jAbs2 <= jAbs) {
                j2 = j3;
                jAbs = jAbs2;
            }
        }
        return j2;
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
            if (TextUtils.isEmpty(xTextChange.getLabel())) {
                break;
            }
            if (this.o <= xTextChange.getMin() || this.o > xTextChange.getMax()) {
                canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.E);
            } else {
                canvas.drawText(xTextChange.c, xTextChange.d, this.O - this.n, this.E);
            }
        }
        drawSleepView(canvas);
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
        initXLabels();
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
        this.i = (int) dp2px(this.a, 200.0f);
        setMeasuredDimension(this.g, this.h);
        this.p = this.g - this.k;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = size / 2;
        this.R = i3;
        this.H0 = i3;
        this.I0 = size2 / 2;
        this.o = this.g / 2;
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
            if (this.b0.size() <= 0) {
                this.h0 = new long[]{i / 2};
                int i = this.g;
                this.o = i / 2;
            } else {
                float f4 = this.o;
                float f5 = this.r;
                if (f4 < f5) {
                    this.o = f5;
                }
                float f6 = this.o;
                float f7 = this.p;
                if (f6 > f7) {
                    this.o = f7;
                }
                long numberRecent = getNumberRecent(this.h0, (long) this.o);
                this.o = numberRecent;
                if (this.c0.get(numberRecent + "") != null) {
                    this.k0 = (SleepDataBean) this.c0.get(numberRecent + "");
                }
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
            float f8 = this.r;
            if (x2 < f8) {
                this.o = f8;
            }
            float f9 = this.o;
            float f10 = this.p;
            if (f9 > f10) {
                this.o = f10;
            }
            long numberRecent2 = getNumberRecent(this.h0, (long) this.o);
            this.o = numberRecent2;
            if (this.c0.get(numberRecent2 + "") != null) {
                this.k0 = (SleepDataBean) this.c0.get(numberRecent2 + "");
            }
            postInvalidate();
        }
        OnSelectedListener onSelectedListener = this.e0;
        if (onSelectedListener != null) {
            onSelectedListener.onSelected(this.k0);
        }
        return true;
    }

    public void setData(long j, long j2, List<SleepDataBean> list) {
        this.b0 = list;
        this.i0 = j;
        this.j0 = j2;
        if (this.g == 0) {
            this.g = getDisplay().getWidth();
        }
        if (list.size() > 0) {
            this.h0 = new long[list.size()];
        } else {
            this.h0 = new long[]{i / 2};
            int i = this.g;
            this.o = i / 2;
        }
        this.c0.clear();
        this.k0 = null;
        long j3 = j2 - j;
        this.q = (j3 / 2) + j;
        for (int i2 = 0; i2 < list.size(); i2++) {
            long j4 = this.f0;
            long sleepEnd = list.get(i2).getSleepEnd() - j;
            int i3 = this.g;
            int i4 = this.f0;
            long j5 = j4 + ((sleepEnd * ((long) (i3 - (i4 * 2)))) / j3);
            long sleepStart = ((long) i4) + (((list.get(i2).getSleepStart() - j) * ((long) (this.g - (this.f0 * 2)))) / j3);
            long j6 = sleepStart + ((j5 - sleepStart) / 2);
            this.h0[i2] = j6;
            this.c0.put(j6 + "", list.get(i2));
        }
        long numberRecent = getNumberRecent(this.h0, this.g / 2);
        this.o = numberRecent;
        if (this.c0.get(numberRecent + "") != null) {
            SleepDataBean sleepDataBean = (SleepDataBean) this.c0.get(numberRecent + "");
            this.k0 = sleepDataBean;
            OnSelectedListener onSelectedListener = this.e0;
            if (onSelectedListener != null) {
                onSelectedListener.onSelected(sleepDataBean);
            }
        }
        if (this.F0 == null) {
            this.F0 = new ArrayList();
        }
        this.F0.clear();
        this.E0 = (int) j3;
        int size = list.size();
        int i5 = 0;
        while (i5 < size) {
            SleepChartData sleepChartData = new SleepChartData();
            SleepDataBean sleepDataBean2 = list.get(i5);
            sleepChartData.setStartMinute((int) sleepDataBean2.getSleepStart());
            sleepChartData.setMinutes((int) (sleepDataBean2.getSleepEnd() - sleepDataBean2.getSleepStart()));
            sleepChartData.setBlockType(sleepDataBean2.getType());
            int i6 = i5 - 1;
            int type = i6 >= 0 ? list.get(i6).getType() : 0;
            i5++;
            int type2 = i5 < size ? list.get(i5).getType() : 0;
            sleepChartData.setNextType(type2);
            sleepChartData.setFourAngles(getFourAngles(sleepDataBean2.getType(), type, type2));
            this.F0.add(sleepChartData);
        }
        initXLabels();
        postInvalidate();
    }

    public void setListener(OnSelectedListener onSelectedListener) {
        this.e0 = onSelectedListener;
    }

    public RingEditSleepBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.f0 = 100;
        this.m0 = -17846;
        this.n0 = -6907905;
        this.o0 = -13955245;
        this.p0 = -1329156;
        this.q0 = -1996488705;
        this.r0 = 1;
        this.s0 = 1;
        this.t0 = 1;
        this.u0 = 1;
        this.v0 = 120;
        this.B0 = 5;
        this.C0 = 3;
        this.D0 = 4600;
        this.E0 = 24000;
        this.G0 = -1;
        init(context, attributeSet);
    }

    public RingEditSleepBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.f0 = 100;
        this.m0 = -17846;
        this.n0 = -6907905;
        this.o0 = -13955245;
        this.p0 = -1329156;
        this.q0 = -1996488705;
        this.r0 = 1;
        this.s0 = 1;
        this.t0 = 1;
        this.u0 = 1;
        this.v0 = 120;
        this.B0 = 5;
        this.C0 = 3;
        this.D0 = 4600;
        this.E0 = 24000;
        this.G0 = -1;
        init(context, attributeSet);
    }

    public RingEditSleepBarChart(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b0 = new ArrayList();
        this.c0 = new ArrayMap();
        this.d0 = new ArrayList();
        this.f0 = 100;
        this.m0 = -17846;
        this.n0 = -6907905;
        this.o0 = -13955245;
        this.p0 = -1329156;
        this.q0 = -1996488705;
        this.r0 = 1;
        this.s0 = 1;
        this.t0 = 1;
        this.u0 = 1;
        this.v0 = 120;
        this.B0 = 5;
        this.C0 = 3;
        this.D0 = 4600;
        this.E0 = 24000;
        this.G0 = -1;
        init(context, attributeSet);
    }
}
