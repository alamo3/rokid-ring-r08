package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class BaseView extends View {
    public Paint a;
    public Context b;
    public float c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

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

    public BaseView(Context context) {
        super(context);
        this.c = 12.0f;
        this.l = 30;
        this.b = context;
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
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

    public void init() {
        this.c = dp2px(this.b, 12.0f);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setStyle(Paint.Style.FILL);
        this.a.setColor(this.d);
        this.a.setStrokeWidth(2.0f);
        this.a.setTextSize(dp2px(this.b, 10.0f));
    }

    public BaseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 12.0f;
        this.l = 30;
        this.b = context;
    }

    public BaseView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 12.0f;
        this.l = 30;
        this.b = context;
    }

    public BaseView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.c = 12.0f;
        this.l = 30;
        this.b = context;
    }
}
