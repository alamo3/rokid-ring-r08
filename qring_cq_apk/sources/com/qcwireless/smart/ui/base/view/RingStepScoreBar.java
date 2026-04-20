package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class RingStepScoreBar extends BaseView {
    public int o;
    public Paint p;
    public Paint q;
    public int r;
    public int s;
    public int t;
    public int u;

    public RingStepScoreBar(Context context) {
        super(context);
        this.o = 50;
        this.r = 0;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.p = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.p;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.p.setStrokeWidth(0.5f);
        Paint paint3 = new Paint();
        this.q = paint3;
        paint3.setAntiAlias(true);
        this.q.setStyle(style);
        this.q.setStrokeWidth(0.5f);
        this.q.setTextSize(dp2px(context, 20.0f));
        initAttr(context, attributeSet);
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.qc_chart);
            this.g = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_ball, -16777216);
            this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_line, -16777216);
            this.i = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_text_down_value, -16777216);
            this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_value, -16777216);
            this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_value_selected, -1);
            this.h = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_bg_selected, -16777216);
            this.j = typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_value_max, 86400);
            this.k = typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_value_selected, 43200);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = (this.n - this.r) / 100;
        int i2 = (this.m - (this.o * 2)) / 3;
        XLog.i(Integer.valueOf(this.s));
        this.p.setColor(ContextCompat.getColor(this.b, R.color.ring_step_score_1));
        this.q.setColor(ContextCompat.getColor(this.b, R.color.ring_step_score_4));
        canvas.drawRect(this.o, (100 - this.s) * i, r2 + i2, this.n - this.r, this.p);
        int i3 = i2 / 3;
        canvas.drawText(this.s + "", this.o + i3, this.n - 10, this.q);
        this.p.setColor(ContextCompat.getColor(this.b, R.color.ring_step_score_2));
        int i4 = this.o;
        canvas.drawRect(i4 + i2, (100 - this.t) * i, i4 + r4, this.n - this.r, this.p);
        canvas.drawText(this.t + "", (this.m / 2) - dp2px(this.b, 10.0f), this.n - 10, this.q);
        this.p.setColor(ContextCompat.getColor(this.b, R.color.ring_step_score_3));
        int i5 = this.o;
        canvas.drawRect((float) (i5 + (i2 * 2)), (float) ((100 - this.u) * i), (float) (i5 + (i2 * 3)), (float) (this.n - this.r), this.p);
        canvas.drawText(this.u + "", r4 + this.o + i3, this.n - 10, this.q);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.m = getMySize(this.l, i);
        if (getLayoutParams().height == -2) {
            this.n = this.l;
        } else {
            this.n = getMySize(this.l, i2);
        }
        this.l = (int) dp2px(this.b, 200.0f);
        setMeasuredDimension(this.m, this.n);
        postInvalidate();
    }

    public void setData(int i, int i2, int i3) {
        if (this.m == 0) {
            this.m = getDisplay().getWidth();
        }
        this.s = i;
        this.t = i2;
        this.u = i3;
        postInvalidate();
    }

    public RingStepScoreBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = 50;
        this.r = 0;
        init(context, attributeSet);
    }

    public RingStepScoreBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = 50;
        this.r = 0;
        init(context, attributeSet);
    }

    public RingStepScoreBar(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.o = 50;
        this.r = 0;
        init(context, attributeSet);
    }
}
