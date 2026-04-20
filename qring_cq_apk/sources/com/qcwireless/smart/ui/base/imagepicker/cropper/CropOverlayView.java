package com.qcwireless.smart.ui.base.imagepicker.cropper;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class CropOverlayView extends View {
    public final Rect A;
    public boolean B;
    public ScaleGestureDetector a;
    public boolean b;
    public final CropWindowHandler c;
    public CropWindowChangeListener d;
    public final RectF e;
    public Paint f;
    public Paint g;
    public Paint h;
    public Paint i;
    public Path j;
    public final float[] k;
    public final RectF l;
    public int m;
    public int n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public CropWindowMoveHandler t;
    public boolean u;
    public int v;
    public int w;
    public float x;
    public CropImageView.Guidelines y;
    public CropImageView.CropShape z;

    public interface CropWindowChangeListener {
        void onCropWindowChanged(boolean z);
    }

    public class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        @TargetApi(11)
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF rect = CropOverlayView.this.c.getRect();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f = focusY - currentSpanY;
            float f2 = focusX - currentSpanX;
            float f3 = focusX + currentSpanX;
            float f4 = focusY + currentSpanY;
            if (f2 >= f3 || f > f4 || f2 < 0.0f || f3 > CropOverlayView.this.c.getMaxCropWidth() || f < 0.0f || f4 > CropOverlayView.this.c.getMaxCropHeight()) {
                return true;
            }
            rect.set(f2, f, f3, f4);
            CropOverlayView.this.c.setRect(rect);
            CropOverlayView.this.invalidate();
            return true;
        }

        private ScaleListener() {
        }
    }

    public CropOverlayView(Context context) {
        this(context, null);
    }

    private boolean calculateBounds(RectF rectF) {
        float f;
        float f2;
        float rectLeft = BitmapUtils.getRectLeft(this.k);
        float rectTop = BitmapUtils.getRectTop(this.k);
        float rectRight = BitmapUtils.getRectRight(this.k);
        float rectBottom = BitmapUtils.getRectBottom(this.k);
        if (!isNonStraightAngleRotated()) {
            this.l.set(rectLeft, rectTop, rectRight, rectBottom);
            return false;
        }
        float[] fArr = this.k;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        if (f8 < f4) {
            float f9 = fArr[3];
            if (f4 < f9) {
                float f10 = fArr[2];
                f4 = f6;
                f2 = f7;
                f6 = f9;
                f = f8;
                f5 = f10;
                f3 = f5;
            } else {
                f3 = fArr[2];
                f2 = f5;
                f5 = f3;
                f6 = f4;
                f4 = f9;
                f = f6;
            }
        } else {
            f = fArr[3];
            if (f4 > f) {
                f2 = fArr[2];
                f5 = f7;
                f6 = f8;
            } else {
                f2 = f3;
                f = f4;
                f3 = f7;
                f4 = f8;
            }
        }
        float f11 = (f4 - f) / (f3 - f2);
        float f12 = (-1.0f) / f11;
        float f13 = f - (f11 * f2);
        float f14 = f - (f2 * f12);
        float f15 = f6 - (f11 * f5);
        float f16 = f6 - (f5 * f12);
        float fCenterY = rectF.centerY() - rectF.top;
        float fCenterX = rectF.centerX();
        float f17 = rectF.left;
        float f18 = fCenterY / (fCenterX - f17);
        float f19 = -f18;
        float f20 = rectF.top;
        float f21 = f20 - (f17 * f18);
        float f22 = rectF.right;
        float f23 = f20 - (f19 * f22);
        float f24 = f11 - f18;
        float f25 = (f21 - f13) / f24;
        float fMax = Math.max(rectLeft, f25 < f22 ? f25 : rectLeft);
        float f26 = (f21 - f14) / (f12 - f18);
        if (f26 >= rectF.right) {
            f26 = fMax;
        }
        float fMax2 = Math.max(fMax, f26);
        float f27 = f12 - f19;
        float f28 = (f23 - f16) / f27;
        if (f28 >= rectF.right) {
            f28 = fMax2;
        }
        float fMax3 = Math.max(fMax2, f28);
        float f29 = (f23 - f14) / f27;
        if (f29 <= rectF.left) {
            f29 = rectRight;
        }
        float fMin = Math.min(rectRight, f29);
        float f30 = (f23 - f15) / (f11 - f19);
        if (f30 <= rectF.left) {
            f30 = fMin;
        }
        float fMin2 = Math.min(fMin, f30);
        float f31 = (f21 - f15) / f24;
        if (f31 <= rectF.left) {
            f31 = fMin2;
        }
        float fMin3 = Math.min(fMin2, f31);
        float fMax4 = Math.max(rectTop, Math.max((f11 * fMax3) + f13, (f12 * fMin3) + f14));
        float fMin4 = Math.min(rectBottom, Math.min((f12 * fMax3) + f16, (f11 * fMin3) + f15));
        RectF rectF2 = this.l;
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    private void callOnCropWindowChanged(boolean z) {
        try {
            CropWindowChangeListener cropWindowChangeListener = this.d;
            if (cropWindowChangeListener != null) {
                cropWindowChangeListener.onCropWindowChanged(z);
            }
        } catch (Exception e) {
            Log.e("AIC", "Exception in crop window changed", e);
        }
    }

    private void drawBackground(Canvas canvas) {
        RectF rect = this.c.getRect();
        float fMax = Math.max(BitmapUtils.getRectLeft(this.k), 0.0f);
        float fMax2 = Math.max(BitmapUtils.getRectTop(this.k), 0.0f);
        float fMin = Math.min(BitmapUtils.getRectRight(this.k), getWidth());
        float fMin2 = Math.min(BitmapUtils.getRectBottom(this.k), getHeight());
        if (this.z != CropImageView.CropShape.RECTANGLE) {
            this.j.reset();
            int i = Build.VERSION.SDK_INT;
            this.e.set(rect.left, rect.top, rect.right, rect.bottom);
            this.j.addOval(this.e, Path.Direction.CW);
            canvas.save();
            if (i >= 28) {
                canvas.clipPath(this.j);
            } else {
                canvas.clipPath(this.j, Region.Op.XOR);
            }
            canvas.drawRect(fMax, fMax2, fMin, fMin2, this.i);
            canvas.restore();
            return;
        }
        if (!isNonStraightAngleRotated()) {
            canvas.drawRect(fMax, fMax2, fMin, rect.top, this.i);
            canvas.drawRect(fMax, rect.bottom, fMin, fMin2, this.i);
            canvas.drawRect(fMax, rect.top, rect.left, rect.bottom, this.i);
            canvas.drawRect(rect.right, rect.top, fMin, rect.bottom, this.i);
            return;
        }
        this.j.reset();
        Path path = this.j;
        float[] fArr = this.k;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.j;
        float[] fArr2 = this.k;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.j;
        float[] fArr3 = this.k;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.j;
        float[] fArr4 = this.k;
        path4.lineTo(fArr4[6], fArr4[7]);
        this.j.close();
        canvas.save();
        canvas.clipPath(this.j, Region.Op.INTERSECT);
        canvas.clipRect(rect, Region.Op.XOR);
        canvas.drawRect(fMax, fMax2, fMin, fMin2, this.i);
        canvas.restore();
    }

    private void drawBorders(Canvas canvas) {
        Paint paint = this.f;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF rect = this.c.getRect();
            float f = strokeWidth / 2.0f;
            rect.inset(f, f);
            if (this.z == CropImageView.CropShape.RECTANGLE) {
                canvas.drawRect(rect, this.f);
            } else {
                canvas.drawOval(rect, this.f);
            }
        }
    }

    private void drawCorners(Canvas canvas) {
        if (this.g != null) {
            Paint paint = this.f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            float strokeWidth2 = this.g.getStrokeWidth();
            float f = strokeWidth2 / 2.0f;
            float f2 = this.o + f;
            RectF rect = this.c.getRect();
            rect.inset(f2, f2);
            float f3 = (strokeWidth2 - strokeWidth) / 2.0f;
            float f4 = f + f3;
            float f5 = rect.left;
            float f6 = rect.top;
            canvas.drawLine(f5 - f3, f6 - f4, f5 - f3, f6 + this.p, this.g);
            float f7 = rect.left;
            float f8 = rect.top;
            canvas.drawLine(f7 - f4, f8 - f3, f7 + this.p, f8 - f3, this.g);
            float f9 = rect.right;
            float f10 = rect.top;
            canvas.drawLine(f9 + f3, f10 - f4, f9 + f3, f10 + this.p, this.g);
            float f11 = rect.right;
            float f12 = rect.top;
            canvas.drawLine(f11 + f4, f12 - f3, f11 - this.p, f12 - f3, this.g);
            float f13 = rect.left;
            float f14 = rect.bottom;
            canvas.drawLine(f13 - f3, f14 + f4, f13 - f3, f14 - this.p, this.g);
            float f15 = rect.left;
            float f16 = rect.bottom;
            canvas.drawLine(f15 - f4, f16 + f3, f15 + this.p, f16 + f3, this.g);
            float f17 = rect.right;
            float f18 = rect.bottom;
            canvas.drawLine(f17 + f3, f18 + f4, f17 + f3, f18 - this.p, this.g);
            float f19 = rect.right;
            float f20 = rect.bottom;
            canvas.drawLine(f19 + f4, f20 + f3, f19 - this.p, f20 + f3, this.g);
        }
    }

    private void drawGuidelines(Canvas canvas) {
        if (this.h != null) {
            Paint paint = this.f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF rect = this.c.getRect();
            rect.inset(strokeWidth, strokeWidth);
            float fWidth = rect.width() / 3.0f;
            float fHeight = rect.height() / 3.0f;
            if (this.z != CropImageView.CropShape.OVAL) {
                float f = rect.left + fWidth;
                float f2 = rect.right - fWidth;
                canvas.drawLine(f, rect.top, f, rect.bottom, this.h);
                canvas.drawLine(f2, rect.top, f2, rect.bottom, this.h);
                float f3 = rect.top + fHeight;
                float f4 = rect.bottom - fHeight;
                canvas.drawLine(rect.left, f3, rect.right, f3, this.h);
                canvas.drawLine(rect.left, f4, rect.right, f4, this.h);
                return;
            }
            float fWidth2 = (rect.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rect.height() / 2.0f) - strokeWidth;
            float f5 = rect.left + fWidth;
            float f6 = rect.right - fWidth;
            float fSin = (float) (((double) fHeight2) * Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)));
            canvas.drawLine(f5, (rect.top + fHeight2) - fSin, f5, (rect.bottom - fHeight2) + fSin, this.h);
            canvas.drawLine(f6, (rect.top + fHeight2) - fSin, f6, (rect.bottom - fHeight2) + fSin, this.h);
            float f7 = rect.top + fHeight;
            float f8 = rect.bottom - fHeight;
            float fCos = (float) (((double) fWidth2) * Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)));
            canvas.drawLine((rect.left + fWidth2) - fCos, f7, (rect.right - fWidth2) + fCos, f7, this.h);
            canvas.drawLine((rect.left + fWidth2) - fCos, f8, (rect.right - fWidth2) + fCos, f8, this.h);
        }
    }

    private void fixCropWindowRectByRules(RectF rectF) {
        if (rectF.width() < this.c.getMinCropWidth()) {
            float minCropWidth = (this.c.getMinCropWidth() - rectF.width()) / 2.0f;
            rectF.left -= minCropWidth;
            rectF.right += minCropWidth;
        }
        if (rectF.height() < this.c.getMinCropHeight()) {
            float minCropHeight = (this.c.getMinCropHeight() - rectF.height()) / 2.0f;
            rectF.top -= minCropHeight;
            rectF.bottom += minCropHeight;
        }
        if (rectF.width() > this.c.getMaxCropWidth()) {
            float fWidth = (rectF.width() - this.c.getMaxCropWidth()) / 2.0f;
            rectF.left += fWidth;
            rectF.right -= fWidth;
        }
        if (rectF.height() > this.c.getMaxCropHeight()) {
            float fHeight = (rectF.height() - this.c.getMaxCropHeight()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        calculateBounds(rectF);
        if (this.l.width() > 0.0f && this.l.height() > 0.0f) {
            float fMax = Math.max(this.l.left, 0.0f);
            float fMax2 = Math.max(this.l.top, 0.0f);
            float fMin = Math.min(this.l.right, getWidth());
            float fMin2 = Math.min(this.l.bottom, getHeight());
            if (rectF.left < fMax) {
                rectF.left = fMax;
            }
            if (rectF.top < fMax2) {
                rectF.top = fMax2;
            }
            if (rectF.right > fMin) {
                rectF.right = fMin;
            }
            if (rectF.bottom > fMin2) {
                rectF.bottom = fMin2;
            }
        }
        if (!this.u || Math.abs(rectF.width() - (rectF.height() * this.x)) <= 0.1d) {
            return;
        }
        if (rectF.width() > rectF.height() * this.x) {
            float fAbs = Math.abs((rectF.height() * this.x) - rectF.width()) / 2.0f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        } else {
            float fAbs2 = Math.abs((rectF.width() / this.x) - rectF.height()) / 2.0f;
            rectF.top += fAbs2;
            rectF.bottom -= fAbs2;
        }
    }

    private static Paint getNewPaint(int i) {
        Paint paint = new Paint();
        paint.setColor(i);
        return paint;
    }

    private static Paint getNewPaintOrNull(float f, int i) {
        if (f <= 0.0f) {
            return null;
        }
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStrokeWidth(f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    private void initCropWindow() {
        float fMax = Math.max(BitmapUtils.getRectLeft(this.k), 0.0f);
        float fMax2 = Math.max(BitmapUtils.getRectTop(this.k), 0.0f);
        float fMin = Math.min(BitmapUtils.getRectRight(this.k), getWidth());
        float fMin2 = Math.min(BitmapUtils.getRectBottom(this.k), getHeight());
        if (fMin <= fMax || fMin2 <= fMax2) {
            return;
        }
        RectF rectF = new RectF();
        this.B = true;
        float f = this.q;
        float f2 = fMin - fMax;
        float f3 = f * f2;
        float f4 = fMin2 - fMax2;
        float f5 = f * f4;
        if (this.A.width() > 0 && this.A.height() > 0) {
            rectF.left = (this.A.left / this.c.getScaleFactorWidth()) + fMax;
            rectF.top = (this.A.top / this.c.getScaleFactorHeight()) + fMax2;
            rectF.right = rectF.left + (this.A.width() / this.c.getScaleFactorWidth());
            rectF.bottom = rectF.top + (this.A.height() / this.c.getScaleFactorHeight());
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.u || fMin <= fMax || fMin2 <= fMax2) {
            rectF.left = fMax + f3;
            rectF.top = fMax2 + f5;
            rectF.right = fMin - f3;
            rectF.bottom = fMin2 - f5;
        } else if (f2 / f4 > this.x) {
            rectF.top = fMax2 + f5;
            rectF.bottom = fMin2 - f5;
            float width = getWidth() / 2.0f;
            this.x = this.v / this.w;
            float fMax3 = Math.max(this.c.getMinCropWidth(), rectF.height() * this.x) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f3;
            rectF.right = fMin - f3;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(this.c.getMinCropHeight(), rectF.width() / this.x) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        fixCropWindowRectByRules(rectF);
        this.c.setRect(rectF);
    }

    private boolean isNonStraightAngleRotated() {
        float[] fArr = this.k;
        return (fArr[0] == fArr[6] || fArr[1] == fArr[7]) ? false : true;
    }

    private void onActionDown(float f, float f2) {
        CropWindowMoveHandler moveHandler = this.c.getMoveHandler(f, f2, this.r, this.z);
        this.t = moveHandler;
        if (moveHandler != null) {
            invalidate();
        }
    }

    private void onActionMove(float f, float f2) {
        if (this.t != null) {
            float f3 = this.s;
            RectF rect = this.c.getRect();
            if (calculateBounds(rect)) {
                f3 = 0.0f;
            }
            this.t.move(rect, f, f2, this.l, this.m, this.n, f3, this.u, this.x);
            this.c.setRect(rect);
            callOnCropWindowChanged(true);
            invalidate();
        }
    }

    private void onActionUp() {
        if (this.t != null) {
            this.t = null;
            callOnCropWindowChanged(false);
            invalidate();
        }
    }

    public void fixCurrentCropWindowRect() {
        RectF cropWindowRect = getCropWindowRect();
        fixCropWindowRectByRules(cropWindowRect);
        this.c.setRect(cropWindowRect);
    }

    public int getAspectRatioX() {
        return this.v;
    }

    public int getAspectRatioY() {
        return this.w;
    }

    public CropImageView.CropShape getCropShape() {
        return this.z;
    }

    public RectF getCropWindowRect() {
        return this.c.getRect();
    }

    public CropImageView.Guidelines getGuidelines() {
        return this.y;
    }

    public Rect getInitialCropWindowRect() {
        return this.A;
    }

    public boolean isFixAspectRatio() {
        return this.u;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawBackground(canvas);
        if (this.c.showGuidelines()) {
            CropImageView.Guidelines guidelines = this.y;
            if (guidelines == CropImageView.Guidelines.ON) {
                drawGuidelines(canvas);
            } else if (guidelines == CropImageView.Guidelines.ON_TOUCH && this.t != null) {
                drawGuidelines(canvas);
            }
        }
        drawBorders(canvas);
        drawCorners(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.b) {
            this.a.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            onActionDown(motionEvent.getX(), motionEvent.getY());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                onActionMove(motionEvent.getX(), motionEvent.getY());
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        onActionUp();
        return true;
    }

    public void resetCropOverlayView() {
        if (this.B) {
            setCropWindowRect(BitmapUtils.b);
            initCropWindow();
            invalidate();
        }
    }

    public void resetCropWindowRect() {
        if (this.B) {
            initCropWindow();
            invalidate();
            callOnCropWindowChanged(false);
        }
    }

    public void setAspectRatioX(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.v != i) {
            this.v = i;
            this.x = i / this.w;
            if (this.B) {
                initCropWindow();
                invalidate();
            }
        }
    }

    public void setAspectRatioY(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.w != i) {
            this.w = i;
            this.x = this.v / i;
            if (this.B) {
                initCropWindow();
                invalidate();
            }
        }
    }

    public void setBounds(float[] fArr, int i, int i2) {
        if (fArr == null || !Arrays.equals(this.k, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.k, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.k, 0, fArr.length);
            }
            this.m = i;
            this.n = i2;
            RectF rect = this.c.getRect();
            if (rect.width() == 0.0f || rect.height() == 0.0f) {
                initCropWindow();
            }
        }
    }

    public void setCropShape(CropImageView.CropShape cropShape) {
        if (this.z != cropShape) {
            this.z = cropShape;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(CropWindowChangeListener cropWindowChangeListener) {
        this.d = cropWindowChangeListener;
    }

    public void setCropWindowLimits(float f, float f2, float f3, float f4) {
        this.c.setCropWindowLimits(f, f2, f3, f4);
    }

    public void setCropWindowRect(RectF rectF) {
        this.c.setRect(rectF);
    }

    public void setFixedAspectRatio(boolean z) {
        if (this.u != z) {
            this.u = z;
            if (this.B) {
                initCropWindow();
                invalidate();
            }
        }
    }

    public void setGuidelines(CropImageView.Guidelines guidelines) {
        if (this.y != guidelines) {
            this.y = guidelines;
            if (this.B) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(CropImageOptions cropImageOptions) {
        this.c.setInitialAttributeValues(cropImageOptions);
        setCropShape(cropImageOptions.a);
        setSnapRadius(cropImageOptions.b);
        setGuidelines(cropImageOptions.d);
        setFixedAspectRatio(cropImageOptions.l);
        setAspectRatioX(cropImageOptions.m);
        setAspectRatioY(cropImageOptions.n);
        setMultiTouchEnabled(cropImageOptions.i);
        this.r = cropImageOptions.c;
        this.q = cropImageOptions.k;
        this.f = getNewPaintOrNull(cropImageOptions.o, cropImageOptions.p);
        this.o = cropImageOptions.r;
        this.p = cropImageOptions.s;
        this.g = getNewPaintOrNull(cropImageOptions.q, cropImageOptions.t);
        this.h = getNewPaintOrNull(cropImageOptions.u, cropImageOptions.v);
        this.i = getNewPaint(cropImageOptions.w);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.A;
        if (rect == null) {
            rect = BitmapUtils.a;
        }
        rect2.set(rect);
        if (this.B) {
            initCropWindow();
            invalidate();
            callOnCropWindowChanged(false);
        }
    }

    public void setMaxCropResultSize(int i, int i2) {
        this.c.setMaxCropResultSize(i, i2);
    }

    public void setMinCropResultSize(int i, int i2) {
        this.c.setMinCropResultSize(i, i2);
    }

    public boolean setMultiTouchEnabled(boolean z) {
        if (this.b == z) {
            return false;
        }
        this.b = z;
        if (!z || this.a != null) {
            return true;
        }
        this.a = new ScaleGestureDetector(getContext(), new ScaleListener());
        return true;
    }

    public void setSnapRadius(float f) {
        this.s = f;
    }

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new CropWindowHandler();
        this.e = new RectF();
        this.j = new Path();
        this.k = new float[8];
        this.l = new RectF();
        this.x = this.v / this.w;
        this.A = new Rect();
    }
}
