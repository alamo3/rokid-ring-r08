package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class RingSleepLineView extends BaseView {
    public Paint o;
    public Context p;
    public int q;
    public long r;
    public long s;
    public int t;
    public int u;
    public boolean v;

    public RingSleepLineView(Context context) {
        super(context);
        this.p = context;
        init(context);
    }

    private void init(Context context) {
        Paint paint = new Paint();
        this.o = paint;
        paint.setAntiAlias(true);
        this.o.setColor(SkinCompatResources.getColor(context, R.color.ring_sleep_target_10));
        this.o.setStyle(Paint.Style.FILL);
        this.o.setStrokeWidth(dp2px(context, 12.0f));
        this.o.setStyle(Paint.Style.STROKE);
        this.o.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int todayMin;
        int todayMin2;
        int todayMin3;
        int i;
        super.onDraw(canvas);
        if (this.r > 0 || this.s > 0) {
            int i2 = this.t;
            int i3 = i2 >= 1080 ? (1440 - i2) + this.u : this.u - i2;
            if (i3 == 0) {
                i3 = 1;
            }
            float f = (this.q * 1.0f) / i3;
            if (new DateUtil(this.r, true).getY_M_D().equalsIgnoreCase(new DateUtil(this.s, true).getY_M_D())) {
                if (this.t <= 1080) {
                    todayMin3 = new DateUtil(this.r, true).getTodayMin();
                    i = this.t;
                } else {
                    todayMin3 = new DateUtil(this.r, true).getTodayMin() + 1440;
                    i = this.t;
                }
                todayMin = todayMin3 - i;
                todayMin2 = new DateUtil(this.s, true).getTodayMin() - new DateUtil(this.r, true).getTodayMin();
            } else {
                todayMin = this.t <= 1080 ? (1440 - new DateUtil(this.r, true).getTodayMin()) + this.t : new DateUtil(this.r, true).getTodayMin() - this.t;
                todayMin2 = new DateUtil(this.s, true).getTodayMin() + (1440 - new DateUtil(this.r, true).getTodayMin());
            }
            if (todayMin < 0) {
                todayMin = 0;
            }
            if (this.v) {
                this.o.setColor(SkinCompatResources.getColor(this.p, R.color.ring_sleep_target_9));
            } else {
                this.o.setColor(SkinCompatResources.getColor(this.p, R.color.ring_sleep_target_10));
            }
            XLog.i(todayMin2 + "======" + i3);
            float f2 = ((float) (todayMin2 + todayMin)) * f;
            if (f2 >= this.q) {
                canvas.drawLine((todayMin * f) + dp2px(this.p, 8.0f), dp2px(this.p, 10.0f), this.q - dp2px(this.p, 10.0f), dp2px(this.p, 10.0f), this.o);
            } else {
                canvas.drawLine((todayMin * f) + dp2px(this.p, 8.0f), dp2px(this.p, 10.0f), f2, dp2px(this.p, 10.0f), this.o);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.q = getMySize(this.l, i);
    }

    public void updateUI(int i, int i2, int i3, int i4, boolean z) {
        this.r = i;
        this.s = i2;
        this.t = i3;
        this.u = i4;
        this.v = z;
        XLog.i(Boolean.valueOf(z));
        postInvalidate();
    }

    public RingSleepLineView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = context;
        init(context);
    }

    public RingSleepLineView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = context;
        init(context);
    }
}
