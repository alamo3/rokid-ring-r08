package com.qcwireless.smart.ui.base.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import java.text.DecimalFormat;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class BaseChartView extends View implements SkinCompatSupportable {
    public Path A;
    public Paint B;
    public Paint C;
    public Paint D;
    public Paint E;
    public Paint F;
    public Paint G;
    public Paint H;
    public Paint I;
    public int J;
    public int K;
    public int L;
    public ValueAnimator M;
    public ValueAnimator N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public Path S;
    public Path T;
    public int U;
    public int V;
    public int W;
    public Context a;
    public int a0;
    public DecimalFormat b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public class XTextChange {
        public int a;
        public int b;
        public String c;
        public float d;
        public float e;

        public XTextChange() {
        }

        public String getLabel() {
            return this.c;
        }

        public int getMax() {
            return this.b;
        }

        public int getMin() {
            return this.a;
        }

        public float getX() {
            return this.d;
        }

        public float getY() {
            return this.e;
        }

        public void setLabel(String str) {
            this.c = str;
        }

        public void setMax(int i) {
            this.b = i;
        }

        public void setMin(int i) {
            this.a = i;
        }

        public void setX(float f) {
            this.d = f;
        }

        public void setY(float f) {
            this.e = f;
        }
    }

    public BaseChartView(Context context) {
        super(context);
        this.i = 30;
        this.j = 10.0f;
        this.k = 8.0f;
        this.l = 1.5f * 8.0f;
        this.m = 8.0f;
        this.n = 10.0f;
        this.r = 8.0f * 2.0f;
        this.s = 14.0f;
        this.t = 12.0f;
        this.P = 80;
        this.Q = 50;
        this.R = 24;
        this.S = new Path();
        this.T = new Path();
        initBase(context);
        initPublic(context, null);
    }

    private void applyTextColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.U);
        if (iCheckResourceId != 0) {
            if (isInEditMode()) {
                this.E.setColor(ContextCompat.getColor(this.a, iCheckResourceId));
            } else {
                this.E.setColor(SkinCompatResources.getColor(this.a, iCheckResourceId));
            }
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.V);
        if (iCheckResourceId2 != 0) {
            if (isInEditMode()) {
                int color = ContextCompat.getColor(this.a, iCheckResourceId2);
                this.I.setColor(color);
                this.B.setColor(color);
            } else {
                int color2 = SkinCompatResources.getColor(this.a, iCheckResourceId2);
                this.I.setColor(color2);
                this.B.setColor(color2);
            }
        }
        int iCheckResourceId3 = SkinCompatHelper.checkResourceId(this.W);
        if (iCheckResourceId3 != 0) {
            if (isInEditMode()) {
                this.H.setColor(ContextCompat.getColor(this.a, iCheckResourceId3));
            } else {
                this.H.setColor(SkinCompatResources.getColor(this.a, iCheckResourceId3));
            }
        }
        int iCheckResourceId4 = SkinCompatHelper.checkResourceId(this.a0);
        if (iCheckResourceId4 != 0) {
            if (isInEditMode()) {
                this.F.setColor(ContextCompat.getColor(this.a, iCheckResourceId4));
            } else {
                this.F.setColor(SkinCompatResources.getColor(this.a, iCheckResourceId4));
            }
        }
    }

    private void initBase(Context context) {
        this.a = context;
        this.b = new DecimalFormat("#");
        this.s = dp2px(context, 14.0f);
        this.t = dp2px(context, 12.0f);
        this.K = 86400;
        int iDp2px = (int) dp2px(context, 60.0f);
        this.P = iDp2px;
        this.J = iDp2px;
        this.u = -16777216;
        this.w = -16777216;
        this.x = -16777216;
        this.v = -1;
        this.o = 100.0f;
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyTextColor();
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getColorBall() {
        return this.x;
    }

    public int getColorLine() {
        return this.w;
    }

    public int getColorValue() {
        return this.u;
    }

    public int getColorValueSelected() {
        return this.v;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    public Integer getNumberThree(int[] iArr, Integer num) {
        int iAbs = Math.abs(num.intValue() - iArr[0]);
        int i = iArr[0];
        for (int i2 : iArr) {
            int iAbs2 = Math.abs(num.intValue() - i2);
            if (iAbs2 <= iAbs) {
                i = i2;
                iAbs = iAbs2;
            }
        }
        return Integer.valueOf(i);
    }

    public float getTextHeight(Paint paint, String str) {
        paint.getTextBounds(str, 0, str.length(), new Rect());
        return r0.height();
    }

    public float getTextWidth(Paint paint, String str) {
        float fCeil = 0.0f;
        if (str != null && str.length() > 0) {
            int length = str.length();
            paint.getTextWidths(str, new float[length]);
            for (int i = 0; i < length; i++) {
                fCeil += (float) Math.ceil(r2[i]);
            }
        }
        return fCeil;
    }

    public int getValueMax() {
        return this.K;
    }

    public int getValueMin() {
        return this.J;
    }

    public int getValueSelected() {
        return this.L;
    }

    public void initPublic(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.qc_chart);
        this.U = typedArrayObtainStyledAttributes.getResourceId(R.styleable.qc_chart_qc_text_down_value, 0);
        this.V = typedArrayObtainStyledAttributes.getResourceId(R.styleable.qc_chart_qc_color_bg_selected, 0);
        this.W = typedArrayObtainStyledAttributes.getResourceId(R.styleable.qc_chart_qc_color_bg_line, 0);
        this.a0 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.qc_chart_qc_color_line, 0);
        this.a = context;
        Paint paint = new Paint();
        this.B = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.B;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.B.setColor(this.w);
        this.B.setStrokeWidth(2.0f);
        Paint paint3 = new Paint();
        this.F = paint3;
        paint3.setAntiAlias(true);
        this.F.setStyle(style);
        this.F.setStrokeCap(Paint.Cap.ROUND);
        this.F.setColor(this.w);
        this.F.setStrokeWidth(8.0f);
        Paint paint4 = new Paint();
        this.D = paint4;
        paint4.setAntiAlias(true);
        Paint paint5 = this.D;
        Paint.Style style2 = Paint.Style.FILL;
        paint5.setStyle(style2);
        this.D.setColor(this.u);
        this.D.setStrokeWidth(2.0f);
        this.D.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        this.D.setTextSize(this.s);
        Paint paint6 = new Paint();
        this.H = paint6;
        paint6.setAntiAlias(true);
        this.H.setStyle(style2);
        this.H.setColor(this.z);
        this.H.setStrokeWidth(1.5f);
        this.H.setTextSize(this.s);
        Paint paint7 = new Paint();
        this.G = paint7;
        paint7.setAntiAlias(true);
        this.G.setStyle(style2);
        this.G.setColor(this.u);
        this.G.setStyle(style);
        this.G.setStrokeWidth(2.0f);
        this.G.setTextSize(this.s);
        Paint paint8 = new Paint();
        this.I = paint8;
        paint8.setAntiAlias(true);
        this.I.setColor(this.y);
        this.I.setStyle(style2);
        Paint paint9 = new Paint();
        this.E = paint9;
        paint9.setAntiAlias(true);
        this.E.setStyle(style2);
        this.E.setColor(this.u);
        this.E.setStrokeWidth(2.0f);
        this.E.setTextSize(dp2px(context, 10.0f));
        Paint paint10 = new Paint();
        this.C = paint10;
        paint10.setAntiAlias(true);
        this.C.setStyle(style2);
        this.C.setColor(this.x);
        Path path = new Path();
        this.A = path;
        this.q = 200.0f;
        path.moveTo(this.o, 100.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.M = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.M.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.N = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(200L);
        this.N.setInterpolator(new LinearInterpolator());
        this.M.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.base.view.BaseChartView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseChartView.this.I.setAlpha((int) ((fFloatValue - 0.15f) * 255.0f));
                if (fFloatValue >= 0.95f) {
                    BaseChartView baseChartView = BaseChartView.this;
                    baseChartView.D.setColor(baseChartView.v);
                } else {
                    BaseChartView baseChartView2 = BaseChartView.this;
                    baseChartView2.D.setColor(baseChartView2.u);
                }
                BaseChartView baseChartView3 = BaseChartView.this;
                float f = baseChartView3.l;
                baseChartView3.j = 1.5f * f * fFloatValue;
                float f2 = baseChartView3.k;
                baseChartView3.m = ((f - f2) * fFloatValue) + f2;
                baseChartView3.n = f2 * 2.0f * (1.0f - fFloatValue);
                baseChartView3.postInvalidate();
            }
        });
        this.N.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.base.view.BaseChartView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseChartView.this.I.setAlpha((int) ((fFloatValue - 0.15f) * 255.0f));
                if (fFloatValue >= 0.95f) {
                    BaseChartView baseChartView = BaseChartView.this;
                    baseChartView.D.setColor(baseChartView.v);
                } else {
                    BaseChartView baseChartView2 = BaseChartView.this;
                    baseChartView2.D.setColor(baseChartView2.u);
                }
                BaseChartView baseChartView3 = BaseChartView.this;
                float f = baseChartView3.l;
                baseChartView3.j = 1.5f * f * fFloatValue;
                float f2 = baseChartView3.k;
                baseChartView3.m = ((f - f2) * fFloatValue) + f2;
                baseChartView3.n = f2 * 2.0f * (1.0f - fFloatValue);
                baseChartView3.postInvalidate();
            }
        });
        this.m = dp2px(context, 8.0f);
        float fDp2px = dp2px(context, 8.0f);
        this.k = fDp2px;
        this.l = fDp2px * 1.2f;
        applyTextColor();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.l;
        this.j = (f * 1.0f) + 5.0f;
        float f2 = this.k;
        this.m = (f - f2) + f2;
        this.n = f2 * 2.0f;
        Paint paint = this.B;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.S.reset();
        this.T.reset();
        RectF rectF = new RectF(0.0f, this.O, this.R * 2, 0.0f);
        RectF rectF2 = new RectF(r6 - (this.R * 2), 0.0f, this.g, this.O);
        Path path = this.S;
        int i = this.R;
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, i, i, i, i};
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, fArr, direction);
        canvas.drawPath(this.S, this.B);
        Path path2 = this.T;
        int i2 = this.R;
        path2.addRoundRect(rectF2, new float[]{0.0f, 0.0f, 0.0f, 0.0f, i2, i2, i2, i2}, direction);
        canvas.drawPath(this.T, this.B);
        this.A.reset();
        this.A.moveTo(this.R, 0.0f);
        this.A.lineTo(this.R, this.O);
        this.A.lineTo(this.o - ((this.l * 1.1f) * 3.0f), this.O);
        Path path3 = this.A;
        float f3 = this.o;
        float f4 = this.l;
        int i3 = this.O;
        float f5 = this.j;
        path3.cubicTo(f3 - (f4 * 1.1f), i3, f3 - ((f4 * 1.1f) * 1.0f), i3 - f5, f3, i3 - f5);
        this.A.moveTo(this.o, this.O - this.j);
        Path path4 = this.A;
        float f6 = this.o;
        float f7 = this.l;
        int i4 = this.O;
        path4.cubicTo(f6 + (f7 * 1.1f), i4 - this.j, f6 + (f7 * 1.1f), i4, f6 + (f7 * 1.1f * 3.0f), i4);
        this.A.lineTo(this.g - this.R, this.O);
        this.A.lineTo(this.g - this.R, 0.0f);
        this.A.lineTo(this.R, 0.0f);
        this.A.close();
        this.B.setStyle(style);
        canvas.drawPath(this.A, this.B);
        canvas.drawCircle(this.o, this.O + 5, this.m, this.C);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c = getPaddingStart();
        this.d = getPaddingEnd();
        this.e = getPaddingTop();
        this.f = getPaddingBottom();
        this.j = 0.0f;
    }

    public float px2dp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void setColorBall(int i) {
        this.x = i;
        this.C.setColor(i);
    }

    public void setColorBgSelected(int i) {
        this.y = i;
        this.I.setColor(i);
    }

    public void setColorLine(int i) {
        this.w = i;
        this.B.setColor(i);
    }

    public void setColorValue(int i) {
        this.u = i;
        this.E.setColor(i);
    }

    public void setColorValueSelected(int i) {
        this.v = i;
        this.D.setColor(this.u);
    }

    public void setValueMax(int i) {
        this.K = i;
    }

    public void setValueMin(int i) {
        this.J = i;
    }

    public BaseChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 30;
        this.j = 10.0f;
        this.k = 8.0f;
        this.l = 1.5f * 8.0f;
        this.m = 8.0f;
        this.n = 10.0f;
        this.r = 8.0f * 2.0f;
        this.s = 14.0f;
        this.t = 12.0f;
        this.P = 80;
        this.Q = 50;
        this.R = 24;
        this.S = new Path();
        this.T = new Path();
        initBase(context);
        initPublic(context, attributeSet);
    }

    public BaseChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 30;
        this.j = 10.0f;
        this.k = 8.0f;
        this.l = 1.5f * 8.0f;
        this.m = 8.0f;
        this.n = 10.0f;
        this.r = 8.0f * 2.0f;
        this.s = 14.0f;
        this.t = 12.0f;
        this.P = 80;
        this.Q = 50;
        this.R = 24;
        this.S = new Path();
        this.T = new Path();
        initBase(context);
        initPublic(context, attributeSet);
    }

    public BaseChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = 30;
        this.j = 10.0f;
        this.k = 8.0f;
        this.l = 1.5f * 8.0f;
        this.m = 8.0f;
        this.n = 10.0f;
        this.r = 8.0f * 2.0f;
        this.s = 14.0f;
        this.t = 12.0f;
        this.P = 80;
        this.Q = 50;
        this.R = 24;
        this.S = new Path();
        this.T = new Path();
        initBase(context);
        initPublic(context, attributeSet);
    }
}
