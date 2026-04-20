package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class BatteryImage extends View implements SkinCompatSupportable {
    public int a;
    public int b;
    public Paint c;
    public Context d;
    public int e;

    public BatteryImage(Context context) {
        super(context);
        this.d = context;
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setStrokeWidth(dp2px(this.d, 26.0f));
        this.c.setColor(SkinCompatResources.getColor(this.d, R.color.mine_11111));
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        postInvalidate();
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawLine(0.0f, 0.0f, ((this.e * dp2px(this.d, 26.0f)) / 100.0f) - dp2px(this.d, 2.0f), 0.0f, this.c);
        canvas.drawBitmap(((BitmapDrawable) SkinCompatResources.getDrawable(this.d, R.mipmap.battery_ing)).getBitmap(), (Rect) null, new Rect(0, 0, (int) dp2px(this.d, 26.0f), (int) dp2px(this.d, 14.0f)), this.c);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = getMySize(50, i);
        if (getLayoutParams().height == -2) {
            this.b = (int) dp2px(this.d, 30.0f);
        } else {
            this.b = getMySize(30, i2);
        }
        setMeasuredDimension(this.a, this.b);
        postInvalidate();
    }

    public void setNumber(int i) {
        this.e = i;
        postInvalidate();
    }

    public BatteryImage(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = context;
        initView();
    }

    public BatteryImage(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = context;
        initView();
    }

    public BatteryImage(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.d = context;
        initView();
    }
}
