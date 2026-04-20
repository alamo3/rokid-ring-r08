package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class PGBloodPressureView extends View {
    public int a;
    public int b;
    public Context c;
    public Paint d;
    public Paint e;
    public Paint f;
    public int g;
    public int h;

    public PGBloodPressureView(Context context) {
        super(context);
        this.c = context;
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        this.d.setStyle(Paint.Style.STROKE);
        Paint paint2 = this.d;
        Paint.Join join = Paint.Join.ROUND;
        paint2.setStrokeJoin(join);
        this.d.setStrokeWidth(dp2px(this.c, 1.5f));
        Paint paint3 = new Paint();
        this.f = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = this.f;
        Paint.Style style = Paint.Style.FILL;
        paint4.setStyle(style);
        this.f.setStrokeJoin(join);
        this.f.setStrokeWidth(dp2px(this.c, 1.5f));
        this.f.setColor(SkinCompatResources.getColor(this.c, R.color.pg_home_heart_9));
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setAntiAlias(true);
        this.e.setStyle(style);
        this.e.setColor(SkinCompatResources.getColor(this.c, R.color.pg_home_heart_9));
        this.e.setStrokeWidth(2.0f);
        this.e.setTextSize(dp2px(this.c, 8.0f));
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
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

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.d.setColor(SkinCompatResources.getColor(this.c, R.color.pg_home_heart_8));
        canvas.drawRoundRect(2.5f, 2.5f, this.a - 2.5f, dp2px(this.c, 25.0f) - 2.5f, 10.0f, 10.0f, this.d);
        int i = this.a / 4;
        canvas.drawText("0", getTextWidth(this.e, "0"), dp2px(this.c, 36.0f), this.e);
        canvas.drawText("100", (i * 2) - (getTextWidth(this.e, "000") / 2.0f), dp2px(this.c, 36.0f), this.e);
        canvas.drawText("200", (i * 4) - getTextWidth(this.e, "000"), dp2px(this.c, 36.0f), this.e);
        int i2 = this.h;
        int i3 = this.a;
        canvas.drawRoundRect(new RectF((int) (((i2 * i3) * 1.0f) / 200.0f), dp2px(this.c, 3.0f), (int) (((this.g * i3) * 1.0f) / 200.0f), dp2px(this.c, 22.0f)), 10.0f, 10.0f, this.f);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = getMySize(200, i);
        if (getLayoutParams().height == -2) {
            this.b = (int) dp2px(this.c, 20.0f);
        } else {
            this.b = getMySize(200, i2);
        }
        setMeasuredDimension(this.a, this.b);
        postInvalidate();
    }

    public void setBpValue(int i, int i2) {
        this.g = i;
        this.h = i2;
        postInvalidate();
    }

    public PGBloodPressureView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = context;
        initView();
    }

    public PGBloodPressureView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = context;
        initView();
    }

    public PGBloodPressureView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.c = context;
        initView();
    }
}
