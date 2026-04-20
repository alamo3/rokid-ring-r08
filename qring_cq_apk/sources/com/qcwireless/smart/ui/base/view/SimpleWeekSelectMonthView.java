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
public class SimpleWeekSelectMonthView extends MonthView {
    public int D;
    public Context E;
    public Paint F;
    public Paint G;
    public Paint H;
    public Paint I;
    public Paint J;
    public Paint K;

    public SimpleWeekSelectMonthView(Context context) {
        super(context);
        this.E = context;
        Paint paint = new Paint();
        this.F = paint;
        paint.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.F.setAntiAlias(true);
        this.F.setColor(SkinCompatResources.getColor(context, R.color.ring_calorie_1_bg));
        Paint paint2 = this.F;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = this.F;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.G = paint4;
        paint4.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.G.setAntiAlias(true);
        this.G.setColor(SkinCompatResources.getColor(context, R.color.ring_calorie_1));
        this.G.setStyle(style);
        this.G.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.H = paint5;
        paint5.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.H.setAntiAlias(true);
        this.H.setColor(SkinCompatResources.getColor(context, R.color.ring_distance_1_bg));
        this.H.setStyle(style);
        this.H.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.I = paint6;
        paint6.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.I.setAntiAlias(true);
        this.I.setColor(SkinCompatResources.getColor(context, R.color.ring_distance_1));
        this.I.setStyle(style);
        this.I.setStrokeCap(cap);
        Paint paint7 = new Paint();
        this.J = paint7;
        paint7.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.J.setAntiAlias(true);
        this.J.setColor(SkinCompatResources.getColor(context, R.color.ring_step_1_bg));
        this.J.setStyle(style);
        this.J.setStrokeCap(cap);
        Paint paint8 = new Paint();
        this.K = paint8;
        paint8.setStrokeWidth(DpUtils.dp2px(getContext(), 2.0f));
        this.K.setAntiAlias(true);
        this.K.setColor(SkinCompatResources.getColor(context, R.color.ring_step_1));
        this.K.setStyle(style);
        this.K.setStrokeCap(cap);
    }

    private static int dipToPx(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawScheme(Canvas canvas, Calendar calendar, int i, int i2) {
        int i3;
        int i4;
        int iDp2px = (int) (i + DpUtils.dp2px(this.E, 5.0f));
        int iDp2px2 = (int) ((i2 + this.p) - DpUtils.dp2px(this.E, 16.0f));
        String scheme = calendar.getScheme();
        int i5 = 0;
        if (scheme == null || !scheme.contains(",")) {
            i3 = 0;
            i4 = 0;
        } else {
            String[] strArrSplit = scheme.split(",");
            i5 = (Integer.parseInt(strArrSplit[0]) * 180) / Integer.parseInt(strArrSplit[1]);
            i4 = (Integer.parseInt(strArrSplit[2]) * 180) / Integer.parseInt(strArrSplit[3]);
            i3 = (Integer.parseInt(strArrSplit[4]) * 180) / Integer.parseInt(strArrSplit[5]);
            if (i5 > 180) {
                i5 = 180;
            }
            if (i4 > 180) {
                i4 = 180;
            }
            if (i3 > 180) {
                i3 = 180;
            }
        }
        int iDp2px3 = (int) DpUtils.dp2px(this.E, 40.0f);
        int iDp2px4 = (int) DpUtils.dp2px(getContext(), 4.0f);
        int iDp2px5 = (int) DpUtils.dp2px(getContext(), 4.0f);
        RectF rectF = new RectF();
        rectF.left = iDp2px + (iDp2px3 / 6);
        rectF.top = iDp2px2 + iDp2px5;
        rectF.right = iDp2px + ((iDp2px3 * 5) / 6);
        rectF.bottom = iDp2px2 + ((iDp2px3 * 4) / 6) + iDp2px5;
        canvas.drawArc(rectF, 180.0f, 180.0f, false, this.F);
        canvas.drawArc(rectF, 180.0f, i5, false, this.G);
        RectF rectF2 = new RectF();
        rectF2.left = r14 + iDp2px4;
        rectF2.top = r13 + iDp2px4;
        rectF2.right = r1 - iDp2px4;
        rectF2.bottom = r2 - iDp2px4;
        canvas.drawArc(rectF2, 180.0f, 180.0f, false, this.H);
        canvas.drawArc(rectF2, 180.0f, i4, false, this.I);
        RectF rectF3 = new RectF();
        int i6 = iDp2px4 * 2;
        rectF3.left = r14 + i6;
        rectF3.top = r13 + i6;
        rectF3.right = r1 - i6;
        rectF3.bottom = r2 - i6;
        canvas.drawArc(rectF3, 180.0f, 180.0f, false, this.J);
        canvas.drawArc(rectF3, 180.0f, i3, false, this.K);
    }

    @Override // com.haibin.calendarview.MonthView
    public boolean onDrawSelected(Canvas canvas, Calendar calendar, int i, int i2, boolean z) {
        int i3 = i + (this.q / 2);
        int i4 = i2 + (this.p / 2);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setColor(SkinCompatResources.getColor(this.E, R.color.ring_calorie_1));
        canvas.drawCircle(i3, i4, (int) (((double) (Math.min(this.q, this.p) / 5)) * 1.3d), this.i);
        return true;
    }

    @Override // com.haibin.calendarview.MonthView
    public void onDrawText(Canvas canvas, Calendar calendar, int i, int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        int i5;
        float f = this.r + i2;
        int i6 = (this.q / 2) + i;
        if (!z2) {
            if (z) {
                canvas.drawText(String.valueOf(calendar.getDay()), i6, f, calendar.isCurrentDay() ? this.l : calendar.isCurrentMonth() ? this.j : this.c);
                return;
            }
            canvas.drawText(String.valueOf(calendar.getDay()), i6, f, calendar.isCurrentDay() ? this.l : calendar.isCurrentMonth() ? this.b : this.c);
            int iDp2px = (int) (i + DpUtils.dp2px(this.E, 5.0f));
            int iDp2px2 = (int) ((i2 + this.p) - DpUtils.dp2px(this.E, 16.0f));
            int iDp2px3 = (int) DpUtils.dp2px(this.E, 40.0f);
            int iDp2px4 = (int) DpUtils.dp2px(getContext(), 4.0f);
            int iDp2px5 = (int) DpUtils.dp2px(getContext(), 4.0f);
            RectF rectF = new RectF();
            rectF.left = iDp2px + (iDp2px3 / 6);
            rectF.top = iDp2px2 + iDp2px5;
            rectF.right = iDp2px + ((iDp2px3 * 5) / 6);
            rectF.bottom = iDp2px2 + ((iDp2px3 * 4) / 6) + iDp2px5;
            canvas.drawArc(rectF, 180.0f, 180.0f, false, this.F);
            RectF rectF2 = new RectF();
            rectF2.left = r11 + iDp2px4;
            rectF2.top = r12 + iDp2px4;
            rectF2.right = r13 - iDp2px4;
            rectF2.bottom = r10 - iDp2px4;
            canvas.drawArc(rectF2, 180.0f, 180.0f, false, this.H);
            RectF rectF3 = new RectF();
            int i7 = iDp2px4 * 2;
            rectF3.left = r11 + i7;
            rectF3.top = r12 + i7;
            rectF3.right = r13 - i7;
            rectF3.bottom = r10 - i7;
            canvas.drawArc(rectF3, 180.0f, 180.0f, false, this.J);
            return;
        }
        canvas.drawText(String.valueOf(calendar.getDay()), i6, f, this.k);
        int iDp2px6 = (int) (i + DpUtils.dp2px(this.E, 5.0f));
        int iDp2px7 = (int) ((i2 + this.p) - DpUtils.dp2px(this.E, 16.0f));
        String scheme = calendar.getScheme();
        if (scheme == null || !scheme.contains(",")) {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            String[] strArrSplit = scheme.split(",");
            int i8 = (Integer.parseInt(strArrSplit[0]) * 180) / Integer.parseInt(strArrSplit[1]);
            int i9 = (Integer.parseInt(strArrSplit[2]) * 180) / Integer.parseInt(strArrSplit[3]);
            int i10 = (Integer.parseInt(strArrSplit[4]) * 180) / Integer.parseInt(strArrSplit[5]);
            if (i8 > 180) {
                i8 = 180;
            }
            if (i9 > 180) {
                i9 = 180;
            }
            i5 = i10 > 180 ? 180 : i10;
            i4 = i9;
            i3 = i8;
        }
        int iDp2px8 = (int) DpUtils.dp2px(this.E, 40.0f);
        int iDp2px9 = (int) DpUtils.dp2px(getContext(), 4.0f);
        int iDp2px10 = (int) DpUtils.dp2px(getContext(), 4.0f);
        RectF rectF4 = new RectF();
        rectF4.left = iDp2px6 + (iDp2px8 / 6);
        rectF4.top = iDp2px7 + iDp2px10;
        rectF4.right = ((iDp2px8 * 5) / 6) + iDp2px6;
        rectF4.bottom = iDp2px7 + ((iDp2px8 * 4) / 6) + iDp2px10;
        canvas.drawArc(rectF4, 180.0f, 180.0f, false, this.F);
        canvas.drawArc(rectF4, 180.0f, i3, false, this.G);
        RectF rectF5 = new RectF();
        rectF5.left = r15 + iDp2px9;
        rectF5.top = r6 + iDp2px9;
        rectF5.right = r5 - iDp2px9;
        rectF5.bottom = r10 - iDp2px9;
        canvas.drawArc(rectF5, 180.0f, 180.0f, false, this.H);
        canvas.drawArc(rectF5, 180.0f, i4, false, this.I);
        RectF rectF6 = new RectF();
        int i11 = iDp2px9 * 2;
        rectF6.left = r15 + i11;
        rectF6.top = r6 + i11;
        rectF6.right = r5 - i11;
        rectF6.bottom = r10 - i11;
        canvas.drawArc(rectF6, 180.0f, 180.0f, false, this.J);
        canvas.drawArc(rectF6, 180.0f, i5, false, this.K);
    }

    @Override // com.haibin.calendarview.BaseMonthView, com.haibin.calendarview.BaseView
    public void onPreviewHook() {
        this.D = 5;
    }
}
