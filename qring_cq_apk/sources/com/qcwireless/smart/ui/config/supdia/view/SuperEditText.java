package com.qcwireless.smart.ui.config.supdia.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.EditText;
import com.qcwireless.smart.ui.config.supdia.auto.AutoUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SuperEditText extends EditText {
    public Paint a;

    public SuperEditText(Context context) {
        this(context, null);
    }

    private void init() {
        requestFocus();
        setFocusable(true);
        setFocusableInTouchMode(true);
        setGravity(51);
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(-16777216);
        this.a.setStrokeWidth(1.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawLine(0.0f, 0.0f, getWidth() - 1, 0.0f, this.a);
        canvas.drawLine(0.0f, 0.0f, 0.0f, getHeight() - 1, this.a);
        canvas.drawLine(getWidth() - 1, 0.0f, getWidth() - 1, getHeight() - 1, this.a);
        canvas.drawLine(0.0f, getHeight() - 1, getWidth() - 1, getHeight() - 1, this.a);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView
    public void setHeight(int i) {
        super.setHeight(AutoUtils.scaleValue(i));
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        setTextSize(0, AutoUtils.scaleValue((int) f));
    }

    public SuperEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SuperEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @TargetApi(21)
    public SuperEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }
}
