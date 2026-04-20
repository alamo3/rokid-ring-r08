package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.util.SizeUtilsJava;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class ColorPickerView extends View implements SkinCompatSupportable {
    public int a;
    public boolean b;
    public final Paint c;
    public final Paint d;
    public LinearGradient e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final Rect j;
    public final Rect k;
    public int l;
    public Orientation m;
    public Bitmap n;
    public Bitmap o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public int[] t;
    public int u;
    public Context v;
    public int w;
    public int x;
    public boolean y;
    public OnColorPickerChangeListener z;

    public interface OnColorPickerChangeListener {
        void onColorChanged(ColorPickerView colorPickerView, int i);

        void onErrorTouch(ColorPickerView colorPickerView);

        void onStartTrackingTouch(ColorPickerView colorPickerView);

        void onStopTrackingTouch(ColorPickerView colorPickerView);
    }

    public enum Orientation {
        HORIZONTAL,
        VERTICAL
    }

    public class SavedState extends View.BaseSavedState {
        public int a;
        public int b;
        public int[] c;
        public Bitmap d;
        public Bitmap e;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.e = null;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            try {
                parcel.writeInt(this.a);
                parcel.writeInt(this.b);
                parcel.writeParcelable(this.d, i);
                parcel.writeIntArray(this.c);
                Bitmap bitmap = this.e;
                if (bitmap != null) {
                    parcel.writeParcelable(bitmap, i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public ColorPickerView(Context context) {
        super(context);
        this.j = new Rect();
        this.k = new Rect();
        this.p = true;
        this.q = true;
        this.t = null;
        this.y = true;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.n = Bitmap.createBitmap(1, 1, config);
        this.o = Bitmap.createBitmap(1, 1, config);
        setLayerType(1, null);
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.d = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        this.s = Integer.MAX_VALUE;
        this.r = Integer.MAX_VALUE;
        this.v = context;
        init();
    }

    private void calcBounds() {
        int height;
        int width;
        int i;
        int height2;
        int i2 = this.i - this.f;
        int i3 = this.h - this.g;
        int iMin = Math.min(i3, i2);
        Orientation orientation = this.m;
        Orientation orientation2 = Orientation.HORIZONTAL;
        if (orientation == orientation2) {
            if (i3 <= i2) {
                iMin = i3 / 6;
            }
        } else if (i3 >= i2) {
            iMin = i2 / 6;
        }
        int i4 = iMin / 9;
        int i5 = (i4 * 7) / 2;
        this.l = i5;
        int i6 = (i4 * 3) / 2;
        if (orientation == orientation2) {
            i = this.g + i5;
            width = this.h - i5;
            height2 = (getHeight() / 2) - i6;
            height = (getHeight() / 2) + i6;
        } else {
            int i7 = this.f + i5;
            height = this.i - i5;
            int width2 = (getWidth() / 2) - i6;
            width = (getWidth() / 2) + i6;
            i = width2;
            height2 = i7;
        }
        this.j.set(i, height2, width, height);
    }

    private int calcuColor() {
        int height;
        if (this.m == Orientation.HORIZONTAL) {
            Rect rect = this.j;
            height = (rect.bottom - rect.top) / 2;
            int i = this.r;
            int i2 = rect.left;
            if (i >= i2) {
                width = i > rect.right ? this.n.getWidth() - 1 : i - i2;
            }
        } else {
            Rect rect2 = this.j;
            int i3 = (rect2.right - rect2.left) / 2;
            int i4 = this.s;
            int i5 = rect2.top;
            width = i3;
            height = i4 >= i5 ? i4 > rect2.bottom ? this.n.getHeight() - 1 : i4 - i5 : 1;
        }
        int iPixelToColor = pixelToColor(this.n.getPixel(width, height));
        this.u = iPixelToColor;
        return iPixelToColor;
    }

    private void createBitmap() {
        int iHeight = this.j.height();
        int iWidth = this.j.width();
        int i = this.l * 2;
        Bitmap bitmap = this.n;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.n.recycle();
            this.n = null;
        }
        Bitmap bitmap2 = this.o;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.o.recycle();
            this.o = null;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.n = Bitmap.createBitmap(iWidth, iHeight, config);
        this.o = Bitmap.createBitmap(i, i, config);
    }

    private void createColorTableBitmap() {
        Canvas canvas = new Canvas(this.n);
        RectF rectF = new RectF(0.0f, 0.0f, this.n.getWidth(), this.n.getHeight());
        int height = this.m == Orientation.HORIZONTAL ? this.n.getHeight() / 2 : this.n.getWidth() / 2;
        this.c.setColor(-16777216);
        float f = height;
        canvas.drawRoundRect(rectF, f, f, this.c);
        this.c.setShader(this.e);
        canvas.drawRoundRect(rectF, f, f, this.c);
        this.c.setShader(null);
        this.p = false;
    }

    private boolean inBoundOfColorTable(int i, int i2) {
        if (this.m == Orientation.HORIZONTAL) {
            int i3 = this.g;
            int i4 = this.l;
            return i > i3 + i4 && i < this.h - i4;
        }
        int i5 = this.f;
        int i6 = this.l;
        return i2 > i5 + i6 && i2 < this.i - i6;
    }

    private void init() {
        this.w = (int) SizeUtilsJava.dp2px(this.v, 8.0f);
        this.x = (int) SizeUtilsJava.dp2px(this.v, 1.0f);
    }

    private int pixelToColor(int i) {
        return Color.argb(Color.alpha(i), Color.red(i), Color.green(i), Color.blue(i));
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
    }

    public int[] createDefaultColorTable() {
        return new int[]{Color.rgb(255, 0, 0), Color.rgb(255, 255, 0), Color.rgb(0, 255, 0), Color.rgb(0, 255, 255), Color.rgb(0, 0, 255), Color.rgb(255, 0, 255), Color.rgb(255, 0, 0)};
    }

    public int getColor() {
        return calcuColor();
    }

    public int getIndicatorColor() {
        return this.a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.p) {
            createColorTableBitmap();
        }
        canvas.drawBitmap(this.n, (Rect) null, this.j, this.c);
        this.d.setColor(ContextCompat.getColor(this.v, R.color.color_FFFFFF));
        canvas.drawCircle(this.r, this.s, this.w, this.d);
        this.d.setColor(SkinCompatResources.getColor(this.v, R.color.color_FF6A00));
        canvas.drawCircle(this.r, this.s, this.w - this.x, this.d);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f = getPaddingTop();
        this.g = getPaddingLeft();
        this.i = getMeasuredHeight() - getPaddingBottom();
        this.h = getMeasuredWidth() - getPaddingRight();
        int i5 = this.r;
        int i6 = this.s;
        if (i5 == i6 || i6 == Integer.MAX_VALUE) {
            this.r = getWidth() / 2;
            this.s = getHeight() / 2;
        }
        calcBounds();
        int[] iArr = this.t;
        if (iArr == null) {
            setColors(createDefaultColorTable());
        } else {
            setColors(iArr);
        }
        createBitmap();
        if (this.b) {
            this.q = true;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size = getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight();
        }
        if (mode2 != 1073741824) {
            size2 = getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom();
        }
        Orientation orientation = this.m;
        Orientation orientation2 = Orientation.HORIZONTAL;
        setMeasuredDimension(Math.max(size, orientation == orientation2 ? 420 : 70), Math.max(size2, this.m != orientation2 ? 420 : 70));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.r = savedState.a;
        this.s = savedState.b;
        this.t = savedState.c;
        this.n = savedState.d;
        if (this.b) {
            this.o = savedState.e;
            this.q = true;
        }
        this.p = true;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.r;
        savedState.b = this.s;
        savedState.d = this.n;
        if (this.b) {
            savedState.e = this.o;
        }
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!inBoundOfColorTable(x, y)) {
            if (this.y) {
                this.y = false;
                if (this.z != null) {
                    calcuColor();
                    this.z.onColorChanged(this, this.u);
                    this.z.onErrorTouch(this);
                }
            }
            return true;
        }
        this.y = true;
        if (this.m == Orientation.HORIZONTAL) {
            this.r = x;
            this.s = getHeight() / 2;
        } else {
            this.r = getWidth() / 2;
            this.s = y;
        }
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            OnColorPickerChangeListener onColorPickerChangeListener = this.z;
            if (onColorPickerChangeListener != null) {
                onColorPickerChangeListener.onStartTrackingTouch(this);
                calcuColor();
                this.z.onColorChanged(this, this.u);
            }
        } else if (motionEvent.getAction() == 1) {
            OnColorPickerChangeListener onColorPickerChangeListener2 = this.z;
            if (onColorPickerChangeListener2 != null) {
                onColorPickerChangeListener2.onStopTrackingTouch(this);
                calcuColor();
                this.z.onColorChanged(this, this.u);
            }
        } else if (this.z != null) {
            calcuColor();
            this.z.onColorChanged(this, this.u);
        }
        invalidate();
        return true;
    }

    public void setColors(int... iArr) {
        this.e = null;
        this.t = iArr;
        if (this.m == Orientation.HORIZONTAL) {
            Rect rect = this.j;
            float f = rect.left;
            int i = rect.top;
            this.e = new LinearGradient(f, i, rect.right, i, iArr, (float[]) null, Shader.TileMode.CLAMP);
        } else {
            int i2 = this.j.left;
            this.e = new LinearGradient(i2, r1.top, i2, r1.bottom, iArr, (float[]) null, Shader.TileMode.CLAMP);
        }
        this.p = true;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.a = i;
        this.q = true;
        invalidate();
    }

    public void setOnColorPickerChangeListener(OnColorPickerChangeListener onColorPickerChangeListener) {
        this.z = onColorPickerChangeListener;
    }

    public void setOrientation(Orientation orientation) {
        this.m = orientation;
        this.q = true;
        this.p = true;
        requestLayout();
    }

    public void setPosition(int i, int i2) {
        if (inBoundOfColorTable(i, i2)) {
            this.r = i;
            this.s = i2;
            if (this.b) {
                this.q = true;
            }
            invalidate();
        }
    }

    public void showDefaultColorTable() {
        setColors(createDefaultColorTable());
    }

    public ColorPickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.v = context;
        init();
    }

    public ColorPickerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new Rect();
        this.k = new Rect();
        this.p = true;
        this.q = true;
        this.t = null;
        this.y = true;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.n = Bitmap.createBitmap(1, 1, config);
        this.o = Bitmap.createBitmap(1, 1, config);
        setLayerType(1, null);
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.d = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        this.s = Integer.MAX_VALUE;
        this.r = Integer.MAX_VALUE;
        this.v = context;
        init();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.QColorView, i, 0);
        this.a = typedArrayObtainStyledAttributes.getColor(R.styleable.QColorView_indicatorColor, -1);
        this.m = typedArrayObtainStyledAttributes.getInteger(R.styleable.QColorView_orientation, 0) == 0 ? Orientation.HORIZONTAL : Orientation.VERTICAL;
        this.b = typedArrayObtainStyledAttributes.getBoolean(R.styleable.QColorView_indicatorEnable, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
