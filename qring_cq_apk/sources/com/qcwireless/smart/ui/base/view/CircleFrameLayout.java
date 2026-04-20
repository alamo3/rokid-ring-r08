package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class CircleFrameLayout extends FrameLayout {
    public Paint a;
    public Paint b;
    public float c;
    public int d;
    public float e;

    public CircleFrameLayout(Context context) {
        this(context, null);
    }

    private void drawBorder(Canvas canvas) {
        if (this.c != 0.0f && getWidth() == getHeight() && this.e == getWidth() / 2) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.c);
            paint.setColor(this.d);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, getWidth() / 2, paint);
        }
    }

    private void drawBottomLeft(Canvas canvas) {
        if (this.e > 0.0f) {
            int height = getHeight();
            Path path = new Path();
            float f = height;
            path.moveTo(0.0f, f - this.e);
            path.lineTo(0.0f, f);
            path.lineTo(this.e, f);
            float f2 = this.e;
            path.arcTo(new RectF(0.0f, f - (f2 * 2.0f), f2 * 2.0f, f), 90.0f, 90.0f);
            path.close();
            canvas.drawPath(path, this.a);
        }
    }

    private void drawBottomRight(Canvas canvas) {
        if (this.e > 0.0f) {
            int height = getHeight();
            int width = getWidth();
            Path path = new Path();
            float f = width;
            float f2 = height;
            path.moveTo(f - this.e, f2);
            path.lineTo(f, f2);
            path.lineTo(f, f2 - this.e);
            float f3 = this.e;
            path.arcTo(new RectF(f - (f3 * 2.0f), f2 - (f3 * 2.0f), f, f2), 0.0f, 90.0f);
            path.close();
            canvas.drawPath(path, this.a);
        }
    }

    private void drawTopLeft(Canvas canvas) {
        if (this.e > 0.0f) {
            Path path = new Path();
            path.moveTo(0.0f, this.e);
            path.lineTo(0.0f, 0.0f);
            path.lineTo(this.e, 0.0f);
            float f = this.e;
            path.arcTo(new RectF(0.0f, 0.0f, f * 2.0f, f * 2.0f), -90.0f, -90.0f);
            path.close();
            canvas.drawPath(path, this.a);
        }
    }

    private void drawTopRight(Canvas canvas) {
        if (this.e > 0.0f) {
            int width = getWidth();
            Path path = new Path();
            float f = width;
            path.moveTo(f - this.e, 0.0f);
            path.lineTo(f, 0.0f);
            path.lineTo(f, this.e);
            float f2 = this.e;
            path.arcTo(new RectF(f - (f2 * 2.0f), 0.0f, f, f2 * 2.0f), 0.0f, -90.0f);
            path.close();
            canvas.drawPath(path, this.a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), this.b, 31);
        super.dispatchDraw(canvas);
        drawBorder(canvas);
        drawTopLeft(canvas);
        drawTopRight(canvas);
        drawBottomLeft(canvas);
        drawBottomRight(canvas);
        canvas.restore();
    }

    public void setRadius(int i) {
        this.e = i;
        postInvalidate();
    }

    public CircleFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleFrameLayout);
            this.e = typedArrayObtainStyledAttributes.getDimension(R.styleable.CircleFrameLayout_radius, 0.0f);
            this.c = typedArrayObtainStyledAttributes.getDimension(R.styleable.CircleFrameLayout_borderwidth, 0.0f);
            this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleFrameLayout_borderColor, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(-65536);
        this.a.setAntiAlias(true);
        this.a.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setXfermode(null);
    }
}
