package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class YDailySportProgressCircle extends BaseView {
    public int A;
    public Paint o;
    public Paint p;
    public Paint q;
    public Paint r;
    public Paint s;
    public Paint t;
    public int u;
    public int v;
    public int w;
    public Context x;
    public int y;
    public int z;

    public YDailySportProgressCircle(Context context) {
        super(context);
        this.x = context;
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.o = paint;
        paint.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.o.setAntiAlias(true);
        this.o.setColor(SkinCompatResources.getColor(this.x, R.color.ring_calorie_1_bg));
        Paint paint2 = this.o;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = this.o;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.p = paint4;
        paint4.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.p.setAntiAlias(true);
        this.p.setColor(SkinCompatResources.getColor(this.x, R.color.ring_calorie_1));
        this.p.setStyle(style);
        this.p.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.q = paint5;
        paint5.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.q.setAntiAlias(true);
        this.q.setColor(SkinCompatResources.getColor(this.x, R.color.ring_distance_1_bg));
        this.q.setStyle(style);
        this.q.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.r = paint6;
        paint6.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.r.setAntiAlias(true);
        this.r.setColor(SkinCompatResources.getColor(this.x, R.color.ring_distance_1));
        this.r.setStyle(style);
        this.r.setStrokeCap(cap);
        Paint paint7 = new Paint();
        this.s = paint7;
        paint7.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.s.setAntiAlias(true);
        this.s.setColor(SkinCompatResources.getColor(this.x, R.color.ring_step_1_bg));
        this.s.setStyle(style);
        this.s.setStrokeCap(cap);
        Paint paint8 = new Paint();
        this.t = paint8;
        paint8.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.t.setAntiAlias(true);
        this.t.setColor(SkinCompatResources.getColor(this.x, R.color.ring_step_1));
        this.t.setStyle(style);
        this.t.setStrokeCap(cap);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        int iDp2px = (int) dp2px(getContext(), 4.0f);
        int iDp2px2 = (int) dp2px(getContext(), 4.0f);
        RectF rectF = new RectF();
        rectF.left = measuredWidth / 6;
        rectF.top = iDp2px2;
        rectF.right = (measuredWidth * 5) / 6;
        rectF.bottom = ((measuredWidth * 4) / 6) + iDp2px2;
        canvas.drawArc(rectF, 180.0f, 180.0f, false, this.o);
        canvas.drawArc(rectF, 180.0f, this.y, false, this.p);
        RectF rectF2 = new RectF();
        rectF2.left = r11 + iDp2px;
        rectF2.top = iDp2px2 + iDp2px;
        rectF2.right = r12 - iDp2px;
        rectF2.bottom = r1 - iDp2px;
        canvas.drawArc(rectF2, 180.0f, 180.0f, false, this.q);
        canvas.drawArc(rectF2, 180.0f, this.z, false, this.r);
        RectF rectF3 = new RectF();
        int i = iDp2px * 2;
        rectF3.left = r11 + i;
        rectF3.top = iDp2px2 + i;
        rectF3.right = r12 - i;
        rectF3.bottom = r1 - i;
        canvas.drawArc(rectF3, 180.0f, 180.0f, false, this.s);
        canvas.drawArc(rectF3, 180.0f, this.A, false, this.t);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void refreshView(int i, int i2, int i3, int i4, int i5, int i6) {
        this.u = i;
        this.v = i2;
        this.w = i3;
        if (i4 == 0) {
            i4 = 1;
        }
        if (i5 == 0) {
            i5 = 1;
        }
        if (i6 == 0) {
            i6 = 1;
        }
        int i7 = (i * 180) / i4;
        this.y = i7;
        int i8 = (i2 * 180) / i5;
        this.z = i8;
        int i9 = (i3 * 180) / i6;
        this.A = i9;
        if (i7 > 180) {
            this.y = 180;
        }
        if (i8 > 180) {
            this.z = 180;
        }
        if (i9 > 180) {
            this.A = 180;
        }
        postInvalidate();
    }

    public YDailySportProgressCircle(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = context;
        initView();
    }
}
