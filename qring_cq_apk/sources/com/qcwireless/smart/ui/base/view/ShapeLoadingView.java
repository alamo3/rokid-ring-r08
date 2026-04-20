package com.qcwireless.smart.ui.base.view;

import android.animation.ArgbEvaluator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeLoadingView extends View {
    public Shape a;
    public ArgbEvaluator b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public Paint g;
    public float h;
    public float i;
    public float j;

    public enum Shape {
        SHAPE_TRIANGLE,
        SHAPE_RECT,
        SHAPE_CIRCLE
    }

    public ShapeLoadingView(Context context) {
        super(context);
        this.a = Shape.SHAPE_CIRCLE;
        this.b = new ArgbEvaluator();
        this.f = false;
        this.h = 0.0f;
        this.i = 0.0f;
        init(context);
    }

    private int getColor(Context context, int i) {
        return ContextCompat.getColor(context, i);
    }

    private void init(Context context) {
        this.c = SkinCompatResources.getColor(context, R.color.load_view_3);
        this.d = SkinCompatResources.getColor(context, R.color.color_FF6A00);
        this.e = SkinCompatResources.getColor(context, R.color.load_view_4);
        Paint paint = new Paint();
        this.g = paint;
        paint.setColor(this.c);
        this.g.setAntiAlias(true);
        this.g.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    private float relativeXFromView(float f) {
        return getWidth() * f;
    }

    private float relativeYFromView(float f) {
        return getHeight() * f;
    }

    public void changeShape() {
        this.f = true;
        invalidate();
    }

    public Shape getShape() {
        return this.a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getVisibility() == 8) {
            return;
        }
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            if (!this.f) {
                Path path = new Path();
                this.g.setColor(this.c);
                path.moveTo(relativeXFromView(0.5f), relativeYFromView(0.0f));
                path.lineTo(relativeXFromView(1.0f), relativeYFromView(0.8660254f));
                path.lineTo(relativeXFromView(0.0f), relativeYFromView(0.8660254f));
                this.h = relativeXFromView(0.28349364f);
                this.i = relativeYFromView(0.375f);
                this.j = 0.0f;
                path.close();
                canvas.drawPath(path, this.g);
                return;
            }
            float f = (float) (((double) this.j) + 0.1611113d);
            this.j = f;
            this.g.setColor(((Integer) this.b.evaluate(f, Integer.valueOf(this.c), Integer.valueOf(this.d))).intValue());
            Path path2 = new Path();
            path2.moveTo(relativeXFromView(0.5f), relativeYFromView(0.0f));
            if (this.j >= 1.0f) {
                this.a = Shape.SHAPE_CIRCLE;
                this.f = false;
                this.j = 1.0f;
            }
            float fRelativeXFromView = this.h - (relativeXFromView(this.j * 0.25555554f) * 1.7320508f);
            float fRelativeYFromView = this.i - relativeYFromView(this.j * 0.25555554f);
            path2.quadTo(relativeXFromView(1.0f) - fRelativeXFromView, fRelativeYFromView, relativeXFromView(0.9330127f), relativeYFromView(0.75f));
            path2.quadTo(relativeXFromView(0.5f), relativeYFromView((this.j * 2.0f * 0.25555554f) + 0.75f), relativeXFromView(0.066987306f), relativeYFromView(0.75f));
            path2.quadTo(fRelativeXFromView, fRelativeYFromView, relativeXFromView(0.5f), relativeYFromView(0.0f));
            path2.close();
            canvas.drawPath(path2, this.g);
            invalidate();
            return;
        }
        if (iOrdinal == 1) {
            if (!this.f) {
                this.g.setColor(this.e);
                this.h = relativeXFromView(0.066987306f);
                this.i = relativeYFromView(0.75f);
                Path path3 = new Path();
                path3.moveTo(relativeXFromView(0.0f), relativeYFromView(0.0f));
                path3.lineTo(relativeXFromView(1.0f), relativeYFromView(0.0f));
                path3.lineTo(relativeXFromView(1.0f), relativeYFromView(1.0f));
                path3.lineTo(relativeXFromView(0.0f), relativeYFromView(1.0f));
                path3.close();
                this.j = 0.0f;
                canvas.drawPath(path3, this.g);
                return;
            }
            float f2 = (float) (((double) this.j) + 0.15d);
            this.j = f2;
            if (f2 >= 1.0f) {
                this.a = Shape.SHAPE_TRIANGLE;
                this.f = false;
                this.j = 1.0f;
            }
            this.g.setColor(((Integer) this.b.evaluate(this.j, Integer.valueOf(this.e), Integer.valueOf(this.c))).intValue());
            Path path4 = new Path();
            path4.moveTo(relativeXFromView(this.j * 0.5f), 0.0f);
            path4.lineTo(relativeYFromView(1.0f - (this.j * 0.5f)), 0.0f);
            float f3 = this.h * this.j;
            float fRelativeYFromView2 = (relativeYFromView(1.0f) - this.i) * this.j;
            path4.lineTo(relativeXFromView(1.0f) - f3, relativeYFromView(1.0f) - fRelativeYFromView2);
            path4.lineTo(relativeXFromView(0.0f) + f3, relativeYFromView(1.0f) - fRelativeYFromView2);
            path4.close();
            canvas.drawPath(path4, this.g);
            invalidate();
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        if (!this.f) {
            this.g.setColor(this.d);
            Path path5 = new Path();
            path5.moveTo(relativeXFromView(0.5f), relativeYFromView(0.0f));
            path5.cubicTo(relativeXFromView(0.77614236f), 0.0f, relativeXFromView(1.0f), relativeYFromView(0.2761424f), relativeXFromView(1.0f), relativeYFromView(0.5f));
            path5.cubicTo(relativeXFromView(1.0f), relativeXFromView(0.77614236f), relativeXFromView(0.77614236f), relativeYFromView(1.0f), relativeXFromView(0.5f), relativeYFromView(1.0f));
            path5.cubicTo(relativeXFromView(0.22385761f), relativeXFromView(1.0f), relativeXFromView(0.0f), relativeYFromView(0.77614236f), relativeXFromView(0.0f), relativeYFromView(0.5f));
            path5.cubicTo(relativeXFromView(0.0f), relativeXFromView(0.22385761f), relativeXFromView(0.22385761f), relativeYFromView(0.0f), relativeXFromView(0.5f), relativeYFromView(0.0f));
            this.j = 0.0f;
            path5.close();
            canvas.drawPath(path5, this.g);
            return;
        }
        float f4 = this.j;
        float f5 = 0.5522848f + f4;
        float f6 = (float) (((double) f4) + 0.12d);
        this.j = f6;
        if (f5 + f6 >= 1.9f) {
            this.a = Shape.SHAPE_RECT;
            this.f = false;
        }
        this.g.setColor(((Integer) this.b.evaluate(f6, Integer.valueOf(this.d), Integer.valueOf(this.e))).intValue());
        Path path6 = new Path();
        path6.moveTo(relativeXFromView(0.5f), relativeYFromView(0.0f));
        float f7 = f5 / 2.0f;
        float f8 = f7 + 0.5f;
        float f9 = 0.5f - f7;
        path6.cubicTo(relativeXFromView(f8), relativeYFromView(0.0f), relativeXFromView(1.0f), relativeYFromView(f9), relativeXFromView(1.0f), relativeYFromView(0.5f));
        path6.cubicTo(relativeXFromView(1.0f), relativeXFromView(f8), relativeXFromView(f8), relativeYFromView(1.0f), relativeXFromView(0.5f), relativeYFromView(1.0f));
        path6.cubicTo(relativeXFromView(f9), relativeXFromView(1.0f), relativeXFromView(0.0f), relativeYFromView(f8), relativeXFromView(0.0f), relativeYFromView(0.5f));
        path6.cubicTo(relativeXFromView(0.0f), relativeXFromView(f9), relativeXFromView(f9), relativeYFromView(0.0f), relativeXFromView(0.5f), relativeYFromView(0.0f));
        path6.close();
        canvas.drawPath(path6, this.g);
        invalidate();
    }

    public void setShape(Shape shape) {
        this.f = true;
        this.a = shape;
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            invalidate();
        }
    }

    public ShapeLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = Shape.SHAPE_CIRCLE;
        this.b = new ArgbEvaluator();
        this.f = false;
        this.h = 0.0f;
        this.i = 0.0f;
        init(context);
    }

    public ShapeLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = Shape.SHAPE_CIRCLE;
        this.b = new ArgbEvaluator();
        this.f = false;
        this.h = 0.0f;
        this.i = 0.0f;
        init(context);
    }

    @TargetApi(21)
    public ShapeLoadingView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = Shape.SHAPE_CIRCLE;
        this.b = new ArgbEvaluator();
        this.f = false;
        this.h = 0.0f;
        this.i = 0.0f;
        init(context);
    }
}
