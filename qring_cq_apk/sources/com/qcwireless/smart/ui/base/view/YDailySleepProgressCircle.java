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
public class YDailySleepProgressCircle extends BaseView {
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

    public YDailySleepProgressCircle(Context context) {
        super(context);
        this.x = context;
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.o = paint;
        paint.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.o.setAntiAlias(true);
        this.o.setColor(SkinCompatResources.getColor(this.x, R.color.ring_sleep_target_6));
        Paint paint2 = this.o;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.p = paint3;
        paint3.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.p.setAntiAlias(true);
        this.p.setColor(SkinCompatResources.getColor(this.x, R.color.ring_sleep_target_7));
        this.p.setStyle(style);
        Paint paint4 = new Paint();
        this.q = paint4;
        paint4.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.q.setAntiAlias(true);
        this.q.setColor(SkinCompatResources.getColor(this.x, R.color.ring_distance_1_bg));
        this.q.setStyle(style);
        Paint paint5 = new Paint();
        this.r = paint5;
        paint5.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.r.setAntiAlias(true);
        this.r.setColor(SkinCompatResources.getColor(this.x, R.color.ring_distance_1));
        this.r.setStyle(style);
        Paint paint6 = new Paint();
        this.s = paint6;
        paint6.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.s.setAntiAlias(true);
        this.s.setColor(SkinCompatResources.getColor(this.x, R.color.ring_step_1_bg));
        this.s.setStyle(style);
        Paint paint7 = new Paint();
        this.t = paint7;
        paint7.setStrokeWidth(dp2px(getContext(), 3.0f));
        this.t.setAntiAlias(true);
        this.t.setColor(SkinCompatResources.getColor(this.x, R.color.ring_step_1));
        this.t.setStyle(style);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        dp2px(getContext(), 4.0f);
        int iDp2px = (int) dp2px(getContext(), 4.0f);
        RectF rectF = new RectF();
        rectF.left = measuredWidth / 6;
        rectF.top = iDp2px;
        rectF.right = (measuredWidth * 5) / 6;
        rectF.bottom = ((measuredWidth * 4) / 6) + iDp2px;
        canvas.drawArc(rectF, 270.0f, 360.0f, false, this.o);
        canvas.drawArc(rectF, 270.0f, this.y, false, this.p);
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
        if (i5 == 0) {
            i6 = 1;
        }
        this.y = (i * 360) / i4;
        this.z = (i2 * 360) / i5;
        this.A = (i3 * 360) / i6;
        postInvalidate();
    }

    public YDailySleepProgressCircle(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = context;
        initView();
    }
}
