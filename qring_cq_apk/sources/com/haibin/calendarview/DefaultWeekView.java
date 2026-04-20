package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes4.dex */
public final class DefaultWeekView extends WeekView {
    public int A;
    public float B;
    public Paint x;
    public Paint y;
    public float z;

    public DefaultWeekView(Context context) {
        super(context);
        this.x = new Paint();
        this.y = new Paint();
        this.x.setTextSize(CalendarUtil.dipToPx(context, 8.0f));
        this.x.setColor(-1);
        this.x.setAntiAlias(true);
        this.x.setFakeBoldText(true);
        this.y.setAntiAlias(true);
        this.y.setStyle(Paint.Style.FILL);
        this.y.setTextAlign(Paint.Align.CENTER);
        this.y.setColor(-1223853);
        this.y.setFakeBoldText(true);
        this.z = CalendarUtil.dipToPx(getContext(), 7.0f);
        this.A = CalendarUtil.dipToPx(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.y.getFontMetrics();
        this.B = (this.z - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + CalendarUtil.dipToPx(getContext(), 1.0f);
    }

    private float getTextWidth(String str) {
        return this.x.measureText(str);
    }

    @Override // com.haibin.calendarview.WeekView
    public void onDrawScheme(Canvas canvas, Calendar calendar, int i) {
        this.y.setColor(calendar.getSchemeColor());
        int i2 = this.q + i;
        int i3 = this.A;
        float f = this.z;
        canvas.drawCircle((i2 - i3) - (f / 2.0f), i3 + f, f, this.y);
        canvas.drawText(calendar.getScheme(), (((i + this.q) - this.A) - (this.z / 2.0f)) - (getTextWidth(calendar.getScheme()) / 2.0f), this.A + this.B, this.x);
    }

    @Override // com.haibin.calendarview.WeekView
    public boolean onDrawSelected(Canvas canvas, Calendar calendar, int i, boolean z) {
        this.i.setStyle(Paint.Style.FILL);
        canvas.drawRect(i + r8, this.A, (i + this.q) - r8, this.p - r8, this.i);
        return true;
    }

    @Override // com.haibin.calendarview.WeekView
    public void onDrawText(Canvas canvas, Calendar calendar, int i, boolean z, boolean z2) {
        int i2 = i + (this.q / 2);
        int i3 = (-this.p) / 6;
        if (z2) {
            float f = i2;
            canvas.drawText(String.valueOf(calendar.getDay()), f, this.r + i3, this.k);
            canvas.drawText(calendar.getLunar(), f, this.r + (this.p / 10), this.e);
        } else if (z) {
            float f2 = i2;
            canvas.drawText(String.valueOf(calendar.getDay()), f2, this.r + i3, calendar.isCurrentDay() ? this.l : calendar.isCurrentMonth() ? this.j : this.c);
            canvas.drawText(calendar.getLunar(), f2, this.r + (this.p / 10), calendar.isCurrentDay() ? this.m : this.g);
        } else {
            float f3 = i2;
            canvas.drawText(String.valueOf(calendar.getDay()), f3, this.r + i3, calendar.isCurrentDay() ? this.l : calendar.isCurrentMonth() ? this.b : this.c);
            canvas.drawText(calendar.getLunar(), f3, this.r + (this.p / 10), calendar.isCurrentDay() ? this.m : calendar.isCurrentMonth() ? this.d : this.f);
        }
    }
}
