package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.util.ChartUtils;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class CircularSeekBar extends BaseView {
    public Bitmap A;
    public Bitmap B;
    public Matrix C;
    public float D;
    public int E;
    public int F;
    public OnProgressChangeListener G;
    public Paint o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public boolean y;
    public int z;

    public interface OnProgressChangeListener {
        void onProgressChange(float f, float f2, boolean z);
    }

    public CircularSeekBar(Context context) {
        this(context, null);
    }

    private void changePosition(int i, int i2) {
        double dCalSweep = ChartUtils.calSweep(i, i2, this.u);
        if (this.y) {
            updateSweepAngle(dCalSweep);
        } else {
            updateStartAngle(dCalSweep);
        }
        OnProgressChangeListener onProgressChangeListener = this.G;
        if (onProgressChangeListener != null) {
            onProgressChangeListener.onProgressChange(this.s, this.t, this.y);
        }
        invalidate();
    }

    private void drawBitmapAtPoint(Canvas canvas, Bitmap bitmap, PointF pointF) {
        this.C.reset();
        this.C.postTranslate(pointF.x - (bitmap.getWidth() / 2), pointF.y - (bitmap.getHeight() / 2));
        canvas.drawBitmap(bitmap, this.C, null);
    }

    private void init(Context context) {
        Paint paint = new Paint();
        this.o = paint;
        paint.setAntiAlias(true);
        this.p = SkinCompatResources.getColor(context, R.color.ring_sleep_target_2);
        this.q = SkinCompatResources.getColor(context, R.color.ring_sleep_target_3);
        this.r = (int) dp2px(context, 20.0f);
        this.s = 270.0f;
        this.t = 90.0f;
        this.D = 40.0f;
        this.A = BitmapFactory.decodeResource(getResources(), R.mipmap.target_sleep_start_1);
        this.B = BitmapFactory.decodeResource(getResources(), R.mipmap.target_sleep_end_1);
        this.C = new Matrix();
    }

    private boolean isTouchArc(int i, int i2) {
        PointF pointFCalcArcEndPointXY = ChartUtils.calcArcEndPointXY(this.v, this.w, this.u, this.t, this.s);
        PointF pointFCalcArcEndPointXY2 = ChartUtils.calcArcEndPointXY(this.v, this.w, this.u, 0.0f, this.s);
        float f = i;
        int iAbs = (int) Math.abs(f - pointFCalcArcEndPointXY.x);
        float f2 = i2;
        int iAbs2 = (int) Math.abs(f2 - pointFCalcArcEndPointXY.y);
        int iAbs3 = (int) Math.abs(f - pointFCalcArcEndPointXY2.x);
        int iAbs4 = (int) Math.abs(f2 - pointFCalcArcEndPointXY2.y);
        int i3 = this.E;
        if (iAbs <= i3 && iAbs2 <= i3) {
            this.y = true;
            return true;
        }
        int i4 = this.F;
        if (iAbs3 > i4 || iAbs4 > i4) {
            return false;
        }
        this.y = false;
        return true;
    }

    private boolean isTouchOnBitmap(int i, int i2) {
        PointF pointFCalcArcEndPointXY = ChartUtils.calcArcEndPointXY(this.v, this.w, this.u - (this.r * 2), this.t, this.s);
        PointF pointFCalcArcEndPointXY2 = ChartUtils.calcArcEndPointXY(this.v, this.w, this.u - (this.r * 2), 0.0f, this.s);
        if (isWithinBitmap(i, i2, pointFCalcArcEndPointXY, this.B)) {
            this.y = true;
            return true;
        }
        if (!isWithinBitmap(i, i2, pointFCalcArcEndPointXY2, this.A)) {
            return false;
        }
        this.y = false;
        return true;
    }

    private boolean isWithinBitmap(int i, int i2, PointF pointF, Bitmap bitmap) {
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = i;
        float f4 = 30;
        if (f3 >= (f - (bitmap.getWidth() / 2)) - f4 && f3 <= f + (bitmap.getWidth() / 2) + f4) {
            float f5 = i2;
            if (f5 >= (f2 - (bitmap.getHeight() / 2)) - f4 && f5 <= f2 + (bitmap.getHeight() / 2) + f4) {
                return true;
            }
        }
        return false;
    }

    private void updateStartAngle(double d) {
        float f = (float) (((d - ((double) this.s)) + 360.0d) % 360.0d);
        this.s = (float) d;
        this.t = ((this.t - f) + 360.0f) % 360.0f;
    }

    private void updateSweepAngle(double d) {
        float f = this.s;
        if (d >= f) {
            this.t = (float) (d - ((double) f));
        } else {
            this.t = (float) (360.0d - (((double) f) - d));
        }
        this.t %= 360.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.o.setColor(this.p);
        this.o.setStrokeWidth(this.r);
        this.o.setStyle(Paint.Style.STROKE);
        this.o.setStrokeCap(Paint.Cap.ROUND);
        int i = this.r;
        RectF rectF = new RectF(i * 2, i * 2, getWidth() - (this.r * 2), getHeight() - (this.r * 2));
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.o);
        this.o.setColor(this.q);
        canvas.drawArc(rectF, this.s, this.t, false, this.o);
        PointF pointFCalcArcEndPointXY = ChartUtils.calcArcEndPointXY(this.v, this.w, this.u - (this.r * 2), 0.0f, this.s);
        PointF pointFCalcArcEndPointXY2 = ChartUtils.calcArcEndPointXY(this.v, this.w, this.u - (this.r * 2), this.t, this.s);
        Paint paint = new Paint();
        paint.setColor(SkinCompatResources.getColor(this.b, R.color.ring_sleep_target_3));
        paint.setStrokeWidth(4.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(pointFCalcArcEndPointXY.x, pointFCalcArcEndPointXY.y, 40.0f, paint);
        canvas.drawCircle(pointFCalcArcEndPointXY2.x, pointFCalcArcEndPointXY2.y, 40.0f, paint);
        drawBitmapAtPoint(canvas, this.A, pointFCalcArcEndPointXY);
        drawBitmapAtPoint(canvas, this.B, pointFCalcArcEndPointXY2);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = size / 2;
        this.u = i3;
        this.v = i3;
        this.w = size2 / 2;
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action != 0) {
            if (action == 1) {
                this.x = false;
                changePosition(x, y);
            } else if (action == 2 && this.x) {
                changePosition(x, y);
                return true;
            }
        } else {
            if (isTouchOnBitmap(x, y)) {
                this.x = true;
                changePosition(x, y);
                return true;
            }
            if (isTouchArc(x, y)) {
                this.x = true;
                changePosition(x, y);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setInit(int i, int i2) {
        this.s = i;
        this.t = i2;
        postInvalidate();
    }

    public void setListener(OnProgressChangeListener onProgressChangeListener) {
        this.G = onProgressChangeListener;
    }

    public CircularSeekBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircularSeekBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y = true;
        this.z = 100;
        this.E = 20;
        this.F = 20;
        init(context);
    }
}
