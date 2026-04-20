package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.MonthView;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class SimpleSleepWeekSelectMonthView extends MonthView {
    public int D;
    public Context E;
    public Paint F;
    public Paint G;

    public SimpleSleepWeekSelectMonthView(Context context) {
        super(context);
        this.E = context;
        Paint paint = new Paint();
        this.F = paint;
        paint.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.F.setAntiAlias(true);
        this.F.setColor(SkinCompatResources.getColor(context, R.color.ring_sleep_target_6));
        Paint paint2 = this.F;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.G = paint3;
        paint3.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.G.setAntiAlias(true);
        this.G.setColor(SkinCompatResources.getColor(context, R.color.ring_sleep_target_7));
        this.G.setStyle(style);
    }

    private static int dipToPx(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawScheme(Canvas canvas, Calendar calendar, int i, int i2) {
        int iDp2px = (int) (i + DpUtils.dp2px(this.E, 5.0f));
        int iDp2px2 = (int) ((i2 + this.p) - DpUtils.dp2px(this.E, 16.0f));
        String scheme = calendar.getScheme();
        int i3 = 0;
        if (scheme != null && scheme.contains(",")) {
            String[] strArrSplit = scheme.split(",");
            i3 = (Integer.parseInt(strArrSplit[0]) * 360) / Integer.parseInt(strArrSplit[1]);
        }
        int iDp2px3 = (int) DpUtils.dp2px(this.E, 40.0f);
        DpUtils.dp2px(getContext(), 4.0f);
        int iDp2px4 = (int) DpUtils.dp2px(getContext(), 4.0f);
        RectF rectF = new RectF();
        rectF.left = (iDp2px3 / 6) + iDp2px;
        rectF.top = iDp2px2 + iDp2px4;
        rectF.right = iDp2px + ((iDp2px3 * 5) / 6);
        rectF.bottom = iDp2px2 + ((iDp2px3 * 4) / 6) + iDp2px4;
        canvas.drawArc(rectF, 270.0f, 360.0f, false, this.F);
        canvas.drawArc(rectF, 270.0f, i3, false, this.G);
    }

    @Override // com.haibin.calendarview.MonthView
    public boolean onDrawSelected(Canvas canvas, Calendar calendar, int i, int i2, boolean z) {
        int i3 = i + (this.q / 2);
        int i4 = i2 + (this.p / 2);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setColor(SkinCompatResources.getColor(this.E, R.color.ring_sleep_target_7));
        canvas.drawCircle(i3, i4, (int) (((double) (Math.min(this.q, this.p) / 5)) * 1.3d), this.i);
        return true;
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawText(Canvas canvas, Calendar calendar, int i, int i2, boolean z, boolean z2) {
        float f = this.r + i2;
        int i3 = (this.q / 2) + i;
        if (!z2) {
            if (z) {
                canvas.drawText(String.valueOf(calendar.getDay()), i3, f, calendar.isCurrentDay() ? this.l : calendar.isCurrentMonth() ? this.j : this.c);
                return;
            }
            canvas.drawText(String.valueOf(calendar.getDay()), i3, f, calendar.isCurrentDay() ? this.l : calendar.isCurrentMonth() ? this.b : this.c);
            int iDp2px = (int) (i + DpUtils.dp2px(this.E, 5.0f));
            int iDp2px2 = (int) ((i2 + this.p) - DpUtils.dp2px(this.E, 16.0f));
            int iDp2px3 = (int) DpUtils.dp2px(this.E, 40.0f);
            DpUtils.dp2px(getContext(), 4.0f);
            int iDp2px4 = (int) DpUtils.dp2px(getContext(), 4.0f);
            RectF rectF = new RectF();
            rectF.left = (iDp2px3 / 6) + iDp2px;
            rectF.top = iDp2px2 + iDp2px4;
            rectF.right = iDp2px + ((iDp2px3 * 5) / 6);
            rectF.bottom = iDp2px2 + ((iDp2px3 * 4) / 6) + iDp2px4;
            canvas.drawArc(rectF, 270.0f, 360.0f, false, this.F);
            return;
        }
        canvas.drawText(String.valueOf(calendar.getDay()), i3, f, this.k);
        int iDp2px5 = (int) (i + DpUtils.dp2px(this.E, 5.0f));
        int iDp2px6 = (int) ((i2 + this.p) - DpUtils.dp2px(this.E, 16.0f));
        String scheme = calendar.getScheme();
        int i4 = 0;
        if (scheme != null && scheme.contains(",")) {
            String[] strArrSplit = scheme.split(",");
            i4 = (Integer.parseInt(strArrSplit[0]) * 360) / Integer.parseInt(strArrSplit[1]);
        }
        int iDp2px7 = (int) DpUtils.dp2px(this.E, 40.0f);
        DpUtils.dp2px(getContext(), 4.0f);
        int iDp2px8 = (int) DpUtils.dp2px(getContext(), 4.0f);
        RectF rectF2 = new RectF();
        rectF2.left = (iDp2px7 / 6) + iDp2px5;
        rectF2.top = iDp2px6 + iDp2px8;
        rectF2.right = iDp2px5 + ((iDp2px7 * 5) / 6);
        rectF2.bottom = iDp2px6 + ((iDp2px7 * 4) / 6) + iDp2px8;
        canvas.drawArc(rectF2, 270.0f, 360.0f, false, this.F);
        canvas.drawArc(rectF2, 270.0f, i4, false, this.G);
    }

    @Override // com.haibin.calendarview.BaseMonthView, com.haibin.calendarview.BaseView
    public void onPreviewHook() {
        this.D = 5;
    }
}
