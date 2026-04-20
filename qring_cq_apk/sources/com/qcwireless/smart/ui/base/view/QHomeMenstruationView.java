package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
public class QHomeMenstruationView extends View {
    public int a;
    public int b;
    public Context c;
    public Paint d;
    public int e;
    public int f;
    public int g;

    public QHomeMenstruationView(Context context) {
        super(context);
        this.f = -1;
        this.c = context;
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        this.d.setStyle(Paint.Style.FILL);
        this.d.setStrokeWidth(dp2px(this.c, 12.0f));
        this.g = (int) dp2px(this.c, 30.0f);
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
        int i = (this.a - 40) / 30;
        this.d.setColor(SkinCompatResources.getColor(this.c, R.color.menstruation_show_2));
        float f = i * 8;
        canvas.drawRect(new RectF(40.0f, 40.0f, f, this.g), this.d);
        this.d.setColor(SkinCompatResources.getColor(this.c, R.color.menstruation_show_4));
        float f2 = i * 15;
        canvas.drawRect(new RectF(f2, 40.0f, i * 26, this.g), this.d);
        this.d.setColor(SkinCompatResources.getColor(this.c, R.color.menstruation_show_3));
        canvas.drawRect(new RectF(f, 40.0f, f2, this.g), this.d);
        this.d.setColor(SkinCompatResources.getColor(this.c, R.color.menstruation_show_2));
        canvas.drawRoundRect(new RectF(20.0f, 40.0f, i * 6, this.g), 10.0f, 10.0f, this.d);
        this.d.setColor(SkinCompatResources.getColor(this.c, R.color.menstruation_show_4));
        canvas.drawRoundRect(new RectF(i * 20, 40.0f, i * 30, this.g), 10.0f, 10.0f, this.d);
        if (this.e <= 0) {
            setType(this.f);
            return;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.mipmap.menstruation_move);
        int i2 = this.e;
        canvas.drawBitmap(bitmapDecodeResource, (Rect) null, new Rect(i2, 0, bitmapDecodeResource.getWidth() + i2, bitmapDecodeResource.getHeight()), this.d);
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setType(int r4) {
        /*
            r3 = this;
            int r0 = r3.a
            int r0 = r0 + (-40)
            int r0 = r0 / 30
            r3.f = r4
            r1 = 2
            if (r4 == 0) goto L2d
            r2 = 1
            if (r4 == r2) goto L24
            if (r4 == r1) goto L1b
            r2 = 3
            if (r4 == r2) goto L1b
            r2 = 4
            if (r4 == r2) goto L2d
            r4 = -20
            r3.e = r4
            goto L35
        L1b:
            int r4 = r0 * 4
            int r0 = r0 / r1
            int r4 = r4 + r0
            int r4 = r4 + (-20)
            r3.e = r4
            goto L35
        L24:
            int r4 = r0 * 11
            int r0 = r0 / r1
            int r4 = r4 + r0
            int r4 = r4 + (-20)
            r3.e = r4
            goto L35
        L2d:
            int r4 = r0 * 23
            int r0 = r0 / r1
            int r4 = r4 + r0
            int r4 = r4 + (-20)
            r3.e = r4
        L35:
            r3.postInvalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.view.QHomeMenstruationView.setType(int):void");
    }

    public QHomeMenstruationView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = -1;
        this.c = context;
        initView();
    }

    public QHomeMenstruationView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = -1;
        this.c = context;
        initView();
    }

    public QHomeMenstruationView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = -1;
        this.c = context;
        initView();
    }
}
