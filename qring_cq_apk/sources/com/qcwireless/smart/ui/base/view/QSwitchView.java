package com.qcwireless.smart.ui.base.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class QSwitchView extends View implements SkinCompatSupportable {
    public float A;
    public float B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public Paint H;
    public RectF I;
    public Path J;
    public RectF K;
    public boolean L;
    public boolean M;
    public Context N;
    public int O;
    public int P;
    public OnSwitchStateChangeListener Q;
    public boolean R;
    public ObjectAnimator a;
    public Property b;
    public ObjectAnimator c;
    public Property d;
    public ObjectAnimator e;
    public Property f;
    public GestureDetector g;
    public GestureDetector.SimpleOnGestureListener h;
    public int i;
    public int j;
    public int k;
    public int l;
    public float m;
    public int n;
    public int o;
    public Drawable p;
    public RectF q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public boolean w;
    public boolean x;
    public RectF y;
    public float z;

    public interface OnSwitchStateChangeListener {
        void onSwitchStateChange(boolean z);
    }

    public QSwitchView(Context context) {
        this(context, null);
        this.N = context;
    }

    private int RGBColorTransform(float f, int i, int i2) {
        return ((((i >> 16) & 255) + ((int) ((((i2 >> 16) & 255) - r0) * f))) << 16) | (-16777216) | ((((i >> 8) & 255) + ((int) ((((i2 >> 8) & 255) - r1) * f))) << 8) | ((i & 255) + ((int) (((i2 & 255) - r6) * f)));
    }

    private void applyBackgroundColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.O);
        if (iCheckResourceId != 0) {
            int color = SkinCompatResources.getColor(this.N, iCheckResourceId);
            this.E = color;
            this.H.setColor(color);
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.P);
        if (iCheckResourceId2 != 0) {
            int color2 = SkinCompatResources.getColor(this.N, iCheckResourceId2);
            this.D = color2;
            this.C = color2;
            this.H.setColor(color2);
        }
    }

    private void drawRoundRect(float f, float f2, float f3, float f4, float f5, Canvas canvas, Paint paint) {
        RectF rectF = this.K;
        rectF.left = f;
        rectF.top = f2;
        rectF.right = f3;
        rectF.bottom = f4;
        canvas.drawRoundRect(rectF, f5, f5, paint);
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyBackgroundColor();
        postInvalidate();
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public float getInnerContentRate() {
        return this.z;
    }

    public float getKnobExpandRate() {
        return this.t;
    }

    public float getKnobMoveRate() {
        return this.u;
    }

    public OnSwitchStateChangeListener getOnSwitchStateChangeListener() {
        return this.Q;
    }

    public boolean getOnchange() {
        return this.R;
    }

    public int getTintColor() {
        return this.C;
    }

    public boolean isOn() {
        return this.w;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        OnSwitchStateChangeListener onSwitchStateChangeListener;
        boolean z;
        super.onAttachedToWindow();
        this.M = true;
        if (this.L) {
            boolean z2 = this.w;
            this.v = z2;
            if (z2) {
                this.e.setFloatValues(this.u, 1.0f);
                this.e.start();
                this.a.setFloatValues(this.z, 0.0f);
                this.a.start();
            } else {
                this.e.setFloatValues(this.u, 0.0f);
                this.e.start();
                this.a.setFloatValues(this.z, 1.0f);
                this.a.start();
            }
            this.c.setFloatValues(this.t, 0.0f);
            this.c.start();
            if (this.R && (onSwitchStateChangeListener = this.Q) != null && (z = this.w) != this.x) {
                onSwitchStateChangeListener.onSwitchStateChange(z);
            }
            this.L = false;
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.A / 2.0f;
        float f2 = this.z;
        float f3 = f * f2;
        float f4 = (this.B / 2.0f) * f2;
        RectF rectF = this.y;
        int i = this.k;
        rectF.left = i - f3;
        int i2 = this.l;
        rectF.top = i2 - f4;
        rectF.right = i + f3;
        rectF.bottom = i2 + f4;
        float f5 = this.s;
        float f6 = f5 + ((this.r - f5) * this.t);
        RectF rectF2 = this.q;
        if (rectF2.left + (rectF2.width() / 2.0f) > this.k) {
            RectF rectF3 = this.q;
            rectF3.left = rectF3.right - f6;
        } else {
            RectF rectF4 = this.q;
            rectF4.right = rectF4.left + f6;
        }
        float fWidth = this.q.width();
        float f7 = this.u;
        float f8 = ((this.i - fWidth) - ((this.n + this.o) * 2)) * f7;
        int iRGBColorTransform = RGBColorTransform(f7, this.E, this.C);
        this.F = iRGBColorTransform;
        RectF rectF5 = this.q;
        float f9 = this.n + this.o + f8;
        rectF5.left = f9;
        rectF5.right = f9 + fWidth;
        this.H.setColor(iRGBColorTransform);
        this.H.setStyle(Paint.Style.FILL);
        int i3 = this.n;
        drawRoundRect(i3, i3, this.i - i3, this.j - i3, this.m, canvas, this.H);
        this.H.setShadowLayer(2.0f, 0.0f, this.n / 2, isEnabled() ? 536870912 : 268435456);
        this.H.setColor(isEnabled() ? 536870912 : 268435456);
        RectF rectF6 = this.q;
        float f10 = rectF6.left;
        float f11 = rectF6.top;
        int i4 = this.n;
        drawRoundRect(f10, f11 + (i4 / 2), rectF6.right, rectF6.bottom + (i4 / 2), this.m - this.o, canvas, this.H);
        this.H.setColor(-1);
        RectF rectF7 = this.q;
        float f12 = this.m;
        int i5 = this.o;
        canvas.drawRoundRect(rectF7, f12 - i5, f12 - i5, this.H);
        if (!this.w) {
            this.H.setColor(this.E);
            RectF rectF8 = this.q;
            float f13 = rectF8.left;
            float f14 = f13 + ((rectF8.right - f13) / 2.0f);
            float f15 = rectF8.top;
            canvas.drawCircle(f14, f15 + ((rectF8.bottom - f15) / 2.0f), dp2px(this.N, 4.0f), this.H);
        }
        this.H.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        this.H.setColor(this.E);
        this.H.setStyle(Paint.Style.STROKE);
        this.H.setStrokeWidth(1.0f);
        RectF rectF9 = this.q;
        float f16 = this.m;
        int i6 = this.o;
        canvas.drawRoundRect(rectF9, f16 - i6, f16 - i6, this.H);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.j = size;
        int i3 = this.i;
        if (size / i3 < 0.33333f) {
            this.j = (int) (i3 * 0.33333f);
            super.setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(i3, View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(this.j, View.MeasureSpec.getMode(i2)));
        }
        this.k = this.i / 2;
        this.l = this.j / 2;
        int i4 = this.n;
        this.m = r0 - i4;
        RectF rectF = this.y;
        int i5 = this.o;
        rectF.left = i5 + i4;
        rectF.top = i5 + i4;
        rectF.right = (r5 - i5) - i4;
        rectF.bottom = (r6 - i5) - i4;
        this.A = rectF.width();
        this.B = this.y.height();
        RectF rectF2 = this.q;
        int i6 = this.o;
        int i7 = this.n;
        rectF2.left = i6 + i7;
        rectF2.top = i6 + i7;
        int i8 = this.j;
        rectF2.right = (i8 - i6) - i7;
        rectF2.bottom = (i8 - i6) - i7;
        this.s = rectF2.height();
        float f = this.i * 0.7f;
        this.r = f;
        if (f > this.q.width() * 1.25f) {
            this.r = this.q.width() * 1.25f;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnSwitchStateChangeListener onSwitchStateChangeListener;
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            if (!this.v) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<QSwitchView, Float>) this.b, this.z, 1.0f);
                this.a = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(300L);
                this.a.setInterpolator(new DecelerateInterpolator());
                this.a.start();
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<QSwitchView, Float>) this.d, this.t, 0.0f);
            this.c = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(300L);
            this.c.setInterpolator(new DecelerateInterpolator());
            this.c.start();
            boolean z = this.v;
            this.w = z;
            if (this.R && (onSwitchStateChangeListener = this.Q) != null && z != this.x) {
                onSwitchStateChangeListener.onSwitchStateChange(z);
            }
        }
        return this.g.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            this.C = this.D;
        } else {
            this.C = RGBColorTransform(0.5f, this.D, -4868163);
        }
    }

    public void setInnerContentRate(float f) {
        this.z = f;
        invalidate();
    }

    public void setKnobExpandRate(float f) {
        this.t = f;
        invalidate();
    }

    public void setKnobMoveRate(float f) {
        this.u = f;
        invalidate();
    }

    public void setOff() {
        OnSwitchStateChangeListener onSwitchStateChangeListener;
        this.w = false;
        this.v = false;
        setKnobMoveRate(0.0f);
        setInnerContentRate(1.0f);
        setKnobExpandRate(0.0f);
        if (!this.R || (onSwitchStateChangeListener = this.Q) == null || this.w == this.x) {
            return;
        }
        onSwitchStateChangeListener.onSwitchStateChange(false);
    }

    public void setOn(boolean z) {
        setOn(z, false);
    }

    public void setOnSwitchStateChangeListener(OnSwitchStateChangeListener onSwitchStateChangeListener) {
        this.Q = onSwitchStateChangeListener;
    }

    public void setOnchange(boolean z) {
        this.R = z;
    }

    public void setTintColor(int i) {
        this.C = i;
        this.D = i;
    }

    public void setOn(boolean z, boolean z2) {
        OnSwitchStateChangeListener onSwitchStateChangeListener;
        boolean z3;
        if (this.w == z) {
            return;
        }
        if (!this.M && z2) {
            this.L = true;
            this.w = z;
            return;
        }
        this.w = z;
        this.v = z;
        if (z2) {
            if (z) {
                this.e.setFloatValues(this.u, 1.0f);
                this.e.start();
                this.a.setFloatValues(this.z, 0.0f);
                this.a.start();
            } else {
                this.e.setFloatValues(this.u, 0.0f);
                this.e.start();
                this.a.setFloatValues(this.z, 1.0f);
                this.a.start();
            }
            this.c.setFloatValues(this.t, 0.0f);
            this.c.start();
        } else {
            if (z) {
                setKnobMoveRate(1.0f);
                setInnerContentRate(0.0f);
            } else {
                setKnobMoveRate(0.0f);
                setInnerContentRate(1.0f);
            }
            setKnobExpandRate(0.0f);
        }
        if (!this.R || (onSwitchStateChangeListener = this.Q) == null || (z3 = this.w) == this.x) {
            return;
        }
        onSwitchStateChangeListener.onSwitchStateChange(z3);
    }

    public QSwitchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.N = context;
    }

    public QSwitchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Class<Float> cls = Float.class;
        this.b = new Property<QSwitchView, Float>(cls, "innerBound") { // from class: com.qcwireless.smart.ui.base.view.QSwitchView.1
            @Override // android.util.Property
            public Float get(QSwitchView qSwitchView) {
                return Float.valueOf(qSwitchView.getInnerContentRate());
            }

            @Override // android.util.Property
            public void set(QSwitchView qSwitchView, Float f) {
                qSwitchView.setInnerContentRate(f.floatValue());
            }
        };
        this.d = new Property<QSwitchView, Float>(cls, "knobExpand") { // from class: com.qcwireless.smart.ui.base.view.QSwitchView.2
            @Override // android.util.Property
            public Float get(QSwitchView qSwitchView) {
                return Float.valueOf(qSwitchView.getKnobExpandRate());
            }

            @Override // android.util.Property
            public void set(QSwitchView qSwitchView, Float f) {
                qSwitchView.setKnobExpandRate(f.floatValue());
            }
        };
        this.f = new Property<QSwitchView, Float>(cls, "knobMove") { // from class: com.qcwireless.smart.ui.base.view.QSwitchView.3
            @Override // android.util.Property
            public Float get(QSwitchView qSwitchView) {
                return Float.valueOf(qSwitchView.getKnobMoveRate());
            }

            @Override // android.util.Property
            public void set(QSwitchView qSwitchView, Float f) {
                qSwitchView.setKnobMoveRate(f.floatValue());
            }
        };
        this.h = new GestureDetector.SimpleOnGestureListener() { // from class: com.qcwireless.smart.ui.base.view.QSwitchView.4
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                if (!QSwitchView.this.isEnabled()) {
                    return false;
                }
                QSwitchView qSwitchView = QSwitchView.this;
                qSwitchView.x = qSwitchView.w;
                QSwitchView.this.a.setFloatValues(QSwitchView.this.z, 0.0f);
                QSwitchView.this.a.start();
                QSwitchView.this.c.setFloatValues(QSwitchView.this.t, 1.0f);
                QSwitchView.this.c.start();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (QSwitchView.this.R) {
                    if (motionEvent2.getX() > QSwitchView.this.k) {
                        if (!QSwitchView.this.v) {
                            QSwitchView.this.v = !r5.v;
                            QSwitchView.this.e.setFloatValues(QSwitchView.this.u, 1.0f);
                            QSwitchView.this.e.start();
                            QSwitchView.this.a.setFloatValues(QSwitchView.this.z, 0.0f);
                            QSwitchView.this.a.start();
                        }
                    } else if (QSwitchView.this.v) {
                        QSwitchView.this.v = !r5.v;
                        QSwitchView.this.e.setFloatValues(QSwitchView.this.u, 0.0f);
                        QSwitchView.this.e.start();
                    }
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (QSwitchView.this.R) {
                    QSwitchView qSwitchView = QSwitchView.this;
                    qSwitchView.w = qSwitchView.v;
                    if (QSwitchView.this.x == QSwitchView.this.w) {
                        QSwitchView.this.w = !r1.w;
                        QSwitchView.this.v = !r1.v;
                    }
                    if (QSwitchView.this.v) {
                        QSwitchView.this.e.setFloatValues(QSwitchView.this.u, 1.0f);
                        QSwitchView.this.e.start();
                        QSwitchView.this.a.setFloatValues(QSwitchView.this.z, 0.0f);
                        QSwitchView.this.a.start();
                    } else {
                        QSwitchView.this.e.setFloatValues(QSwitchView.this.u, 0.0f);
                        QSwitchView.this.e.start();
                        QSwitchView.this.a.setFloatValues(QSwitchView.this.z, 1.0f);
                        QSwitchView.this.a.start();
                    }
                    QSwitchView.this.c.setFloatValues(QSwitchView.this.t, 0.0f);
                    QSwitchView.this.c.start();
                    if (QSwitchView.this.R && QSwitchView.this.Q != null && QSwitchView.this.w != QSwitchView.this.x) {
                        QSwitchView.this.Q.onSwitchStateChange(QSwitchView.this.w);
                    }
                } else if (QSwitchView.this.Q != null) {
                    QSwitchView.this.Q.onSwitchStateChange(QSwitchView.this.w);
                }
                return true;
            }
        };
        this.z = 1.0f;
        this.E = -3355444;
        this.F = -3355444;
        this.G = -4868163;
        this.L = false;
        this.M = false;
        this.O = 0;
        this.P = 0;
        this.R = true;
        this.N = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.qc_switchView);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_switchView_qc_tintColor, 1145599);
        this.C = color;
        this.D = color;
        this.E = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_switchView_qc_bgColor, 15066597);
        this.O = typedArrayObtainStyledAttributes.getResourceId(R.styleable.qc_switchView_qc_bgColor, 15066597);
        this.P = typedArrayObtainStyledAttributes.getResourceId(R.styleable.qc_switchView_qc_tintColor, 1145599);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.5f, context.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics());
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.qc_switchView_qc_outerStrokeWidth, iApplyDimension);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.qc_switchView_qc_shadowSpace, iApplyDimension2);
        typedArrayObtainStyledAttributes.recycle();
        this.q = new RectF();
        this.y = new RectF();
        this.I = new RectF();
        this.K = new RectF();
        this.H = new Paint(1);
        this.J = new Path();
        GestureDetector gestureDetector = new GestureDetector(context, this.h);
        this.g = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        setLayerType(1, null);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<QSwitchView, Float>) this.b, this.z, 1.0f);
        this.a = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(300L);
        this.a.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<QSwitchView, Float>) this.d, this.t, 1.0f);
        this.c = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(300L);
        this.c.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, (Property<QSwitchView, Float>) this.f, this.u, 1.0f);
        this.e = objectAnimatorOfFloat3;
        objectAnimatorOfFloat3.setDuration(300L);
        this.e.setInterpolator(new DecelerateInterpolator());
        this.p = ContextCompat.getDrawable(context, R.mipmap.shadow_ios);
        applyBackgroundColor();
    }
}
