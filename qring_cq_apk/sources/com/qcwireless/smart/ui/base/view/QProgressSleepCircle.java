package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QProgressSleepCircle extends View {
    public Paint a;
    public Paint b;
    public int c;
    public Context d;
    public int e;
    public int f;
    public int g;

    public QProgressSleepCircle(Context context) {
        this(context, null);
        this.d = context;
    }

    private void init() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(ContextCompat.getColor(this.d, R.color.sleep_item_progress_6));
        this.a.setAntiAlias(true);
        this.a.setStrokeWidth(dp2px(this.d, 5.0f));
        Paint paint2 = this.a;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b = new Paint();
        if (isInEditMode()) {
            this.b.setColor(ContextCompat.getColor(this.d, R.color.sleep_item_progress_2));
        } else {
            this.b.setColor(SkinCompatResources.getColor(this.d, R.color.sleep_item_progress_2));
        }
        this.b.setAntiAlias(true);
        this.b.setStrokeWidth(dp2px(this.d, 5.0f));
        this.b.setStyle(style);
        this.b.setStrokeCap(Paint.Cap.ROUND);
        this.c = 0;
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    public int getPercentage() {
        return this.c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = new RectF();
        float f = (this.c * 360) / 100;
        rectF.set(dp2px(this.d, 14.0f) * 2.0f, dp2px(this.d, 14.0f) * 2.0f, (this.g * 2) + dp2px(this.d, 14.0f), (this.g * 2) + dp2px(this.d, 14.0f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, this.a);
        canvas.drawArc(rectF, -90.0f, f, false, this.b);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e = getMySize(200, i);
        if (getLayoutParams().height == -2) {
            this.f = 200;
        } else {
            this.f = getMySize(200, i2);
        }
        setMeasuredDimension(this.e, this.f);
        this.g = ((Math.max(this.e, this.f) - 40) - ((int) dp2px(this.d, 14.0f))) / 2;
        postInvalidate();
    }

    public void setPercentage(int i) {
        this.c = i;
        postInvalidate();
    }

    public QProgressSleepCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.d = context;
    }

    public QProgressSleepCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 50;
        this.d = context;
        init();
    }
}
