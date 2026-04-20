package com.qcwireless.smart.ui.base.view.ucenter;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class MoneySelectRuleView extends View {
    public int A;
    public int B;
    public int C;
    public Paint D;
    public TextPaint E;
    public Scroller F;
    public VelocityTracker G;
    public OnValueChangedListener H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final int a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public int m;
    public float n;
    public int o;
    public float p;
    public String q;
    public float r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;

    public interface OnValueChangedListener {
        void onValueChanged(int i);
    }

    public MoneySelectRuleView(Context context) {
        this(context, null);
    }

    private void calculateValues() {
        float f = this.t;
        int i = this.v;
        float f2 = this.p;
        this.x = (f / i) * f2;
        this.z = (int) ((this.s / i) * f2);
        this.y = (int) ((this.A / f2) * i);
    }

    private void computeValue() {
        logD("computeValue: mRangeDistance=%d, mCurrentDistance=%f", Integer.valueOf(this.z), Float.valueOf(this.x));
        float fMin = Math.min(this.z, Math.max(0.0f, this.x));
        this.x = fMin;
        int i = ((int) (fMin / this.p)) * this.v;
        this.t = i;
        OnValueChangedListener onValueChangedListener = this.H;
        if (onValueChangedListener != null) {
            onValueChangedListener.onValueChanged(i);
        }
        postInvalidate();
    }

    private int dp2px(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    private void drawIndicator(Canvas canvas) {
        this.D.setColor(this.o);
        this.D.setStrokeWidth(dp2px(2.0f));
        canvas.drawLine(this.C, dp2px(30.0f), this.C, this.f + dp2px(10.0f), this.D);
        canvas.drawCircle(this.C, (this.f + dp2px(10.0f)) - dp2px(1.5f), dp2px(3.0f), this.D);
        this.D.setColor(this.e);
    }

    private void drawRule(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f);
        int i = this.v;
        int i2 = i * 3;
        int iMax = Math.max(0, (((int) ((this.x - this.C) / this.p)) * i) - i2);
        int iMin = Math.min(this.s, iMax + i2 + this.y + i2);
        float f = this.C;
        float f2 = this.x;
        int i3 = this.v;
        float f3 = f - (f2 - ((iMax / i3) * this.p));
        int i4 = this.w * i3;
        int i5 = this.u / i3;
        logD("drawRule: mCurrentDistance=%f, start=%d, end=%d, startOffset=%f, perCount=%d", Float.valueOf(f2), Integer.valueOf(iMax), Integer.valueOf(iMin), Float.valueOf(f3), Integer.valueOf(i4));
        while (iMax <= iMin) {
            if (iMax % i4 == 0) {
                this.D.setStrokeWidth(this.j);
                canvas.drawLine(f3, 0.0f, f3, -this.h, this.D);
                this.E.setTextSize(this.l);
                this.E.setColor(this.m);
                String string = Integer.toString(iMax);
                canvas.drawText(string, f3 - (this.E.measureText(string) * 0.5f), -(this.h + this.k), this.E);
            } else {
                this.D.setStrokeWidth(this.i);
                canvas.drawLine(f3, 0.0f, f3, -this.g, this.D);
            }
            iMax += this.v;
            f3 += this.p;
        }
        canvas.restore();
    }

    private void init(Context context) {
        Paint paint = new Paint(1);
        this.D = paint;
        paint.setAntiAlias(true);
        this.D.setStyle(Paint.Style.FILL);
        this.D.setStrokeJoin(Paint.Join.ROUND);
        this.D.setStrokeCap(Paint.Cap.ROUND);
        this.D.setColor(this.e);
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(this.n);
        this.E.setColor(this.m);
        this.F = new Scroller(context);
        this.G = VelocityTracker.obtain();
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MoneySelectRuleView);
        this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.MoneySelectRuleView_zjun_bgColor, SkinCompatResources.getColor(context, R.color.color_F9F9F9));
        this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.MoneySelectRuleView_zjun_gradationColor, SkinCompatResources.getColor(context, R.color.q_view_temperature_5));
        this.f = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_gradationHeight, dp2px(20.0f));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_gradationShortLen, dp2px(15.0f));
        this.g = dimension;
        this.h = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_gradationLongLen, dimension * 2.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_gradationShortWidth, dp2px(1.2f));
        this.i = dimension2;
        this.j = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_gradationLongWidth, dimension2);
        this.k = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_gradationValueGap, dp2px(10.0f));
        this.l = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_gradationTextSize, sp2px(12.0f));
        this.m = typedArrayObtainStyledAttributes.getColor(R.styleable.MoneySelectRuleView_zjun_textColor, -7829368);
        this.o = typedArrayObtainStyledAttributes.getColor(R.styleable.MoneySelectRuleView_zjun_indicatorLineColor, SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.n = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_balanceTextSize, sp2px(10.0f));
        this.p = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_unitGap, dp2px(6.0f));
        this.q = typedArrayObtainStyledAttributes.getString(R.styleable.MoneySelectRuleView_msrv_balanceText);
        this.r = typedArrayObtainStyledAttributes.getDimension(R.styleable.MoneySelectRuleView_msrv_balanceGap, dp2px(4.0f));
        this.s = typedArrayObtainStyledAttributes.getInt(R.styleable.MoneySelectRuleView_msrv_maxValue, 50000);
        this.t = typedArrayObtainStyledAttributes.getInt(R.styleable.MoneySelectRuleView_msrv_currentValue, 0);
        this.u = typedArrayObtainStyledAttributes.getInt(R.styleable.MoneySelectRuleView_msrv_balanceValue, 0);
        this.v = typedArrayObtainStyledAttributes.getInt(R.styleable.MoneySelectRuleView_msrv_valueUnit, 100);
        this.w = typedArrayObtainStyledAttributes.getInt(R.styleable.MoneySelectRuleView_msrv_valuePerCount, 10);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void logD(String str, Object... objArr) {
        Log.d("MoneySelectRuleView", String.format("zjun@" + str, objArr));
    }

    private void scrollToGradation() {
        int iRound = Math.round(this.x / this.p) * this.v;
        this.t = iRound;
        int iMin = Math.min(this.s, Math.max(0, iRound));
        this.t = iMin;
        this.x = (iMin / this.v) * this.p;
        logD("scrollToGradation: currentValue=%d, mCurrentDistance=%f", Integer.valueOf(iMin), Float.valueOf(this.x));
        OnValueChangedListener onValueChangedListener = this.H;
        if (onValueChangedListener != null) {
            onValueChangedListener.onValueChanged(this.t);
        }
        invalidate();
    }

    private int sp2px(float f) {
        return (int) TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.F.computeScrollOffset()) {
            if (this.F.getCurrX() == this.F.getFinalX()) {
                scrollToGradation();
            } else {
                this.x = this.F.getCurrX();
                computeValue();
            }
        }
    }

    public int getBalance() {
        return this.u;
    }

    public int getValue() {
        return this.t;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawColor(this.d);
        drawRule(canvas);
        drawIndicator(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.A = size;
        this.C = size >> 1;
        int mode = View.MeasureSpec.getMode(i2);
        this.B = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            this.B = dp2px(80.0f);
            this.f = dp2px(60.0f);
        }
        int i3 = this.A;
        this.y = (int) ((i3 / this.p) * this.v);
        setMeasuredDimension(i3, this.B);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        logD("onTouchEvent: action=%d", Integer.valueOf(action));
        if (action == 0) {
            this.M = false;
            this.I = x;
            this.J = y;
            if (!this.F.isFinished()) {
                this.F.forceFinished(true);
            }
        } else if (action != 1) {
            if (action == 2) {
                int i = x - this.K;
                if (this.M) {
                    this.x -= i;
                    computeValue();
                } else {
                    int i2 = y - this.L;
                    if (Math.abs(x - this.I) > this.a && Math.abs(i) >= Math.abs(i2)) {
                        this.M = true;
                        this.x -= i;
                        computeValue();
                    }
                }
            } else if (action == 3 && !this.F.isFinished()) {
                this.F.abortAnimation();
            }
        } else if (this.M) {
            this.G.computeCurrentVelocity(1000, this.c);
            int xVelocity = (int) this.G.getXVelocity();
            logD("up: xVelocity=%d", Integer.valueOf(xVelocity));
            if (Math.abs(xVelocity) < this.b) {
                scrollToGradation();
            } else {
                this.F.fling((int) this.x, 0, -xVelocity, 0, 0, this.z, 0, 0);
                invalidate();
            }
        }
        this.K = x;
        this.L = y;
        return true;
    }

    public void setBalance(float f) {
        int i = this.v;
        this.u = (((int) f) / i) * i;
        postInvalidate();
    }

    public void setOnValueChangedListener(OnValueChangedListener onValueChangedListener) {
        this.H = onValueChangedListener;
    }

    public void setValue(float f) {
        int i = this.v;
        int i2 = (((int) f) / i) * i;
        this.t = i2;
        this.t = Math.min(this.s, Math.max(0, i2));
        if (!this.F.isFinished()) {
            this.F.forceFinished(true);
        }
        OnValueChangedListener onValueChangedListener = this.H;
        if (onValueChangedListener != null) {
            onValueChangedListener.onValueChanged(this.t);
        }
        calculateValues();
        postInvalidate();
    }

    public MoneySelectRuleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MoneySelectRuleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = "";
        initAttrs(context, attributeSet);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c = viewConfiguration.getScaledMaximumFlingVelocity();
        calculateValues();
        init(context);
        setNestedScrollingEnabled(false);
    }
}
