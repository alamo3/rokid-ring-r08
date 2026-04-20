package me.zhouzhuo.zzhorizontalprogressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes5.dex */
public class ZzHorizontalProgressBar extends View {
    public Paint A;
    public OnProgressChangedListener B;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public Paint m;
    public Paint n;
    public Paint o;
    public Paint p;
    public Paint q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public int x;
    public int y;
    public int z;

    public interface OnProgressChangedListener {
        void onProgressChanged(ZzHorizontalProgressBar zzHorizontalProgressBar, int i, int i2);

        void onSecondProgressChanged(ZzHorizontalProgressBar zzHorizontalProgressBar, int i, int i2);
    }

    public ZzHorizontalProgressBar(Context context) {
        super(context);
        this.w = false;
        this.z = 0;
        init(context, null);
    }

    private void drawBackgroundCircleMode(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        float f = height;
        float f2 = f / 2.0f;
        canvas.drawCircle(f2, f2, f2, this.q);
        float f3 = width - f2;
        canvas.drawCircle(f3, f2, f2, this.q);
        canvas.drawRect(new RectF(f2, 0.0f, f3, f), this.q);
    }

    private void drawBackgroundRectMode(Canvas canvas) {
        canvas.drawRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.q);
    }

    private void drawBackgroundRoundRectMode(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        int i = this.y;
        RectF rectF = new RectF(i / 2.0f, i / 2.0f, width - (i / 2.0f), height - (i / 2.0f));
        int i2 = this.v;
        canvas.drawRoundRect(rectF, i2, i2, this.q);
    }

    private void drawBorderCircleMode(Canvas canvas) {
        if (this.w) {
            float height = getHeight();
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), height);
            float f = height / 2.0f;
            canvas.drawRoundRect(rectF, f, f, this.A);
        }
    }

    private void drawBorderRectMode(Canvas canvas) {
        if (this.w) {
            canvas.drawRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.A);
        }
    }

    private void drawBorderRoundRect(Canvas canvas) {
        if (this.w) {
            int height = getHeight();
            int width = getWidth();
            int i = this.y;
            RectF rectF = new RectF(i / 2.0f, i / 2.0f, width - (i / 2.0f), height - (i / 2.0f));
            int i2 = this.v;
            canvas.drawRoundRect(rectF, i2, i2, this.A);
        }
    }

    private void drawProgressCircleMode(Canvas canvas) {
        int width = getWidth();
        int i = this.a;
        float f = i != 0 ? (this.b * 1.0f) / i : 0.0f;
        int height = getHeight() - (this.e * 2);
        if (this.f) {
            float f2 = (width - (r8 * 2)) * f;
            int i2 = this.e;
            float f3 = height / 2.0f;
            this.p.setShader(new LinearGradient(i2 + f3, i2, i2 + f3 + f2, i2 + height, new int[]{this.g, this.h}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR));
            int height2 = width > getHeight() ? getHeight() / 2 : width / 2;
            if (f2 >= getHeight()) {
                int i3 = this.e;
                RectF rectF = new RectF(i3, i3, i3 + f2, i3 + height);
                float f4 = height2;
                canvas.drawRoundRect(rectF, f4, f4, this.p);
            } else if (this.b != 0) {
                int i4 = this.e;
                canvas.drawCircle(i4 + f3, i4 + f3, f3, this.p);
            } else if (this.l) {
                int i5 = this.e;
                canvas.drawCircle(i5 + f3, i5 + f3, f3, this.p);
            }
        } else {
            float f5 = ((width - (r8 * 2)) - height) * f;
            this.o.setColor(this.d);
            float f6 = height / 2.0f;
            float f7 = this.e + f6;
            if (this.b != 0 || this.l) {
                canvas.drawCircle(f7, f7, f6, this.o);
            }
            if (this.b != 0 || this.l) {
                canvas.drawCircle(f7 + f5, f7, f6, this.o);
            }
            canvas.drawRect(new RectF(f7, this.e, f5 + f7, r9 + height), this.o);
        }
        if (this.i) {
            int i6 = this.a;
            float f8 = i6 != 0 ? (this.j * 1.0f) / i6 : 0.0f;
            int height3 = getHeight();
            int i7 = this.e;
            int i8 = height3 - (i7 * 2);
            if (this.r) {
                float f9 = (width - (i7 * 2)) * f8;
                int i9 = this.e;
                float f10 = i8 / 2.0f;
                this.n.setShader(new LinearGradient(i9 + f10, i9, i9 + f10 + f9, i9 + i8, new int[]{this.s, this.t}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR));
                if (width > getHeight()) {
                    width = getHeight();
                }
                int i10 = width / 2;
                if (f9 >= getHeight()) {
                    int i11 = this.e;
                    float f11 = i10;
                    canvas.drawRoundRect(new RectF(i11, i11, i11 + f9, i11 + i8), f11, f11, this.n);
                    return;
                } else if (this.j != 0) {
                    int i12 = this.e;
                    canvas.drawCircle(i12 + f10, i12 + f10, f10, this.n);
                    return;
                } else {
                    if (this.l) {
                        int i13 = this.e;
                        canvas.drawCircle(i13 + f10, i13 + f10, f10, this.n);
                        return;
                    }
                    return;
                }
            }
            if (this.k == 0) {
                float f12 = i8;
                float f13 = f12 / 2.0f;
                float f14 = i7 + f13 + ((width - (2 * i7)) * f8);
                if (f14 >= (width - i7) - f13) {
                    canvas.drawCircle(f14 - f12, i7 + f13, f13, this.m);
                    return;
                } else if (this.j != 0) {
                    canvas.drawCircle(f14, i7 + f13, f13, this.m);
                    return;
                } else {
                    if (this.l) {
                        canvas.drawCircle(f14, i7 + f13, f13, this.m);
                        return;
                    }
                    return;
                }
            }
            float f15 = ((width - (i7 * 2)) - i8) * f8;
            this.m.setColor(this.u);
            if (this.j != 0) {
                int i14 = this.e;
                float f16 = i8 / 2.0f;
                canvas.drawCircle(i14 + f16, i14 + f16, f16, this.m);
            } else if (this.l) {
                int i15 = this.e;
                float f17 = i8 / 2.0f;
                canvas.drawCircle(i15 + f17, i15 + f17, f17, this.m);
            }
            if (this.j != 0) {
                int i16 = this.e;
                float f18 = i8 / 2.0f;
                canvas.drawCircle(i16 + f18 + f15, i16 + f18, f18, this.m);
            } else if (this.l) {
                int i17 = this.e;
                float f19 = i8 / 2.0f;
                canvas.drawCircle(i17 + f19 + f15, i17 + f19, f19, this.m);
            }
            int i18 = this.e;
            float f20 = i8 / 2.0f;
            canvas.drawRect(new RectF(i18 + f20, i18, i18 + f20 + f15, i18 + i8), this.m);
        }
    }

    private void drawProgressRectMode(Canvas canvas) {
        int width = getWidth();
        int i = this.a;
        float f = i != 0 ? (this.b * 1.0f) / i : 0.0f;
        int height = getHeight() - (this.e * 2);
        if (this.f) {
            float f2 = (width - (r8 * 2)) * f;
            int i2 = this.e;
            float f3 = height / 2.0f;
            this.p.setShader(new LinearGradient(i2 + f3, i2, i2 + f3 + f2, i2 + height, new int[]{this.g, this.h}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR));
            int i3 = this.e;
            canvas.drawRect(new RectF(i3, i3, i3 + f2, i3 + height), this.p);
        } else {
            this.o.setColor(this.d);
            int i4 = this.e;
            canvas.drawRect(new RectF(i4, i4, i4 + ((width - (r8 * 2)) * f), i4 + height), this.o);
        }
        if (this.i) {
            int i5 = this.a;
            float f4 = i5 != 0 ? (this.j * 1.0f) / i5 : 0.0f;
            int height2 = getHeight() - (this.e * 2);
            if (!this.r) {
                float f5 = (width - (r5 * 2)) * f4;
                this.m.setColor(this.u);
                int i6 = this.e;
                canvas.drawRect(new RectF(i6, i6, i6 + f5, i6 + height2), this.m);
                return;
            }
            float f6 = (width - (r5 * 2)) * f4;
            int i7 = this.e;
            float f7 = height2 / 2.0f;
            this.n.setShader(new LinearGradient(i7 + f7, i7, i7 + f7 + f6, i7 + height2, new int[]{this.s, this.t}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR));
            int i8 = this.e;
            canvas.drawRect(new RectF(i8, i8, i8 + f6, i8 + height2), this.n);
        }
    }

    private void drawProgressRoundRectMode(Canvas canvas) {
        int width = getWidth();
        int i = this.a;
        float f = i != 0 ? (this.b * 1.0f) / i : 0.0f;
        int height = getHeight();
        int i2 = this.e;
        int i3 = height - (i2 * 2);
        float f2 = ((width - (i2 * 2)) - this.y) * f;
        if (this.f) {
            float f3 = i2 + (i3 / 2.0f);
            this.p.setShader(new LinearGradient(f3, this.e, f3 + f2, r11 + i3, new int[]{this.g, this.h}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR));
            int i4 = this.e;
            int i5 = this.y;
            float f4 = i4 + (i5 / 2.0f);
            float f5 = i4 + (i5 / 2.0f);
            RectF rectF = new RectF(f4, f5, f2 + f4, getHeight() - f5);
            int i6 = this.v;
            canvas.drawRoundRect(rectF, i6, i6, this.p);
        } else {
            this.o.setColor(this.d);
            int i7 = this.e;
            int i8 = this.y;
            float f6 = i7 + (i8 / 2.0f);
            float f7 = i7 + (i8 / 2.0f);
            RectF rectF2 = new RectF(f6, f7, f2 + f6, getHeight() - f7);
            int i9 = this.v;
            canvas.drawRoundRect(rectF2, i9, i9, this.o);
        }
        if (this.i) {
            int i10 = this.a;
            float f8 = i10 != 0 ? (this.j * 1.0f) / i10 : 0.0f;
            int height2 = getHeight();
            int i11 = this.e;
            int i12 = height2 - (i11 * 2);
            float f9 = ((width - (i11 * 2)) - this.y) * f8;
            if (!this.r) {
                this.m.setColor(this.u);
                int i13 = this.e;
                int i14 = this.y;
                float f10 = i13 + (i14 / 2.0f);
                float f11 = i13 + (i14 / 2.0f);
                RectF rectF3 = new RectF(f10, f11, f9 + f10, getHeight() - f11);
                int i15 = this.v;
                canvas.drawRoundRect(rectF3, i15, i15, this.m);
                return;
            }
            float f12 = i11 + (i12 / 2.0f);
            this.n.setShader(new LinearGradient(f12, this.e, f12 + f9, r6 + i12, new int[]{this.s, this.t}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR));
            int i16 = this.e;
            int i17 = this.y;
            float f13 = i16 + (i17 / 2.0f);
            float f14 = i16 + (i17 / 2.0f);
            RectF rectF4 = new RectF(f13, f14, f9 + f13, getHeight() - f14);
            int i18 = this.v;
            canvas.drawRoundRect(rectF4, i18, i18, this.n);
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        initAttrs(context, attributeSet);
        initPaths();
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ZzHorizontalProgressBar);
        this.a = typedArrayObtainStyledAttributes.getInteger(R.styleable.ZzHorizontalProgressBar_zpb_max, 100);
        this.b = typedArrayObtainStyledAttributes.getInteger(R.styleable.ZzHorizontalProgressBar_zpb_progress, 0);
        this.c = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_bg_color, -12627531);
        this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_pb_color, -49023);
        this.u = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_second_pb_color, -49023);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ZzHorizontalProgressBar_zpb_padding, 0);
        this.l = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ZzHorizontalProgressBar_zpb_show_zero_point, false);
        this.i = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ZzHorizontalProgressBar_zpb_show_second_progress, false);
        this.j = typedArrayObtainStyledAttributes.getInteger(R.styleable.ZzHorizontalProgressBar_zpb_second_progress, 0);
        this.k = typedArrayObtainStyledAttributes.getInteger(R.styleable.ZzHorizontalProgressBar_zpb_show_second_point_shape, 0);
        this.f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ZzHorizontalProgressBar_zpb_open_gradient, false);
        this.g = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_gradient_from, -49023);
        this.h = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_gradient_to, -49023);
        this.r = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ZzHorizontalProgressBar_zpb_open_second_gradient, false);
        this.z = typedArrayObtainStyledAttributes.getInt(R.styleable.ZzHorizontalProgressBar_zpb_show_mode, 0);
        this.s = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_second_gradient_from, -49023);
        this.t = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_second_gradient_to, -49023);
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ZzHorizontalProgressBar_zpb_round_rect_radius, 20);
        this.w = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ZzHorizontalProgressBar_zpb_draw_border, false);
        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ZzHorizontalProgressBar_zpb_border_width, 1);
        this.x = typedArrayObtainStyledAttributes.getColor(R.styleable.ZzHorizontalProgressBar_zpb_border_color, -65505);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initPaths() {
        Paint paint = new Paint();
        this.o = paint;
        paint.setColor(this.d);
        Paint paint2 = this.o;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.o.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.m = paint3;
        paint3.setColor(this.u);
        this.m.setStyle(style);
        this.m.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.p = paint4;
        paint4.setStyle(style);
        this.p.setAntiAlias(true);
        Paint paint5 = new Paint();
        this.n = paint5;
        paint5.setStyle(style);
        this.n.setAntiAlias(true);
        Paint paint6 = new Paint();
        this.q = paint6;
        paint6.setColor(this.c);
        this.q.setStyle(style);
        this.q.setAntiAlias(true);
        Paint paint7 = new Paint();
        this.A = paint7;
        paint7.setColor(this.x);
        this.A.setStyle(Paint.Style.STROKE);
        this.A.setStrokeWidth(this.y);
        this.A.setAntiAlias(true);
    }

    public int getBgColor() {
        return this.c;
    }

    public int getBorderColor() {
        return this.x;
    }

    public int getGradientFrom() {
        return this.g;
    }

    public int getGradientTo() {
        return this.h;
    }

    public int getMax() {
        return this.a;
    }

    public int getPadding() {
        return this.e;
    }

    public int getPercentage() {
        int i = this.a;
        if (i == 0) {
            return 0;
        }
        return (int) (((this.b * 100.0f) / i) + 0.5f);
    }

    public float getPercentageFloat() {
        int i = this.a;
        if (i == 0) {
            return 0.0f;
        }
        return (this.b * 100.0f) / i;
    }

    public int getProgress() {
        return this.b;
    }

    public int getProgressColor() {
        return this.d;
    }

    public int getSecondGradientFrom() {
        return this.s;
    }

    public int getSecondGradientTo() {
        return this.t;
    }

    public int getSecondProgress() {
        return this.j;
    }

    public int getSecondProgressColor() {
        return this.u;
    }

    public int getSecondProgressShape() {
        return this.k;
    }

    public boolean isOpenGradient() {
        return this.f;
    }

    public boolean isOpenSecondGradient() {
        return this.r;
    }

    public boolean isShowSecondProgress() {
        return this.i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.z;
        if (i == 0) {
            drawBackgroundCircleMode(canvas);
            drawProgressCircleMode(canvas);
            drawBorderCircleMode(canvas);
        } else if (i == 1) {
            drawBackgroundRectMode(canvas);
            drawProgressRectMode(canvas);
            drawBorderRectMode(canvas);
        } else {
            if (i != 2) {
                return;
            }
            drawBackgroundRoundRectMode(canvas);
            drawProgressRoundRectMode(canvas);
            drawBorderRoundRect(canvas);
        }
    }

    public void setBgColor(@ColorInt int i) {
        this.c = i;
        this.q.setColor(i);
        invalidate();
    }

    public void setBorderColor(@ColorInt int i) {
        this.x = i;
        this.A.setColor(i);
        invalidate();
    }

    public void setGradientColor(int i, int i2) {
        this.g = i;
        this.h = i2;
        invalidate();
    }

    public void setGradientColorAndBorderColor(int i, int i2, int i3) {
        this.g = i;
        this.h = i2;
        this.x = i3;
        this.A.setColor(i3);
        invalidate();
    }

    public void setMax(int i) {
        this.a = i;
        invalidate();
    }

    public void setOnProgressChangedListener(OnProgressChangedListener onProgressChangedListener) {
        this.B = onProgressChangedListener;
    }

    public void setOpenGradient(boolean z) {
        this.f = z;
        invalidate();
    }

    public void setOpenSecondGradient(boolean z) {
        this.r = z;
        invalidate();
    }

    public void setPadding(int i) {
        this.e = i;
        invalidate();
    }

    public void setProgress(int i) {
        if (i < 0) {
            this.b = 0;
        } else {
            int i2 = this.a;
            if (i > i2) {
                this.b = i2;
            } else {
                this.b = i;
            }
        }
        invalidate();
        OnProgressChangedListener onProgressChangedListener = this.B;
        if (onProgressChangedListener != null) {
            onProgressChangedListener.onProgressChanged(this, this.a, this.b);
        }
    }

    public void setProgressColor(@ColorInt int i) {
        this.d = i;
        this.o.setColor(i);
        invalidate();
    }

    public void setSecondGradientColor(int i, int i2) {
        this.s = i;
        this.t = i2;
        invalidate();
    }

    public void setSecondProgress(int i) {
        if (i < 0) {
            this.j = 0;
        } else {
            int i2 = this.a;
            if (i > i2) {
                this.j = i2;
            } else {
                this.j = i;
            }
        }
        invalidate();
        OnProgressChangedListener onProgressChangedListener = this.B;
        if (onProgressChangedListener != null) {
            onProgressChangedListener.onSecondProgressChanged(this, this.a, this.j);
        }
    }

    public void setSecondProgressColor(@ColorInt int i) {
        this.u = i;
        this.m.setColor(i);
        invalidate();
    }

    public void setSecondProgressShape(int i) {
        this.k = i;
        invalidate();
    }

    public void setShowMode(int i) {
        if (i == 0) {
            this.z = 0;
        } else if (i == 1) {
            this.z = 1;
        } else if (i == 2) {
            this.z = 2;
        }
        invalidate();
    }

    public void setShowSecondProgress(boolean z) {
        this.i = z;
        invalidate();
    }

    public ZzHorizontalProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.w = false;
        this.z = 0;
        init(context, attributeSet);
    }

    public ZzHorizontalProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = false;
        this.z = 0;
        init(context, attributeSet);
    }
}
