package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class YearView extends View {
    public CalendarViewDelegate a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public Paint h;
    public Paint i;
    public Paint j;
    public Paint k;
    public Paint l;
    public Paint m;
    public Paint n;
    public Paint o;
    public List p;
    public int q;
    public int r;
    public float s;
    public float t;
    public float u;
    public int v;
    public int w;
    public int x;
    public int y;

    public YearView(Context context) {
        this(context, null);
    }

    private void addSchemesFromMap() {
        Map map = this.a.s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.p) {
            if (this.a.s0.containsKey(calendar.toString())) {
                Calendar calendar2 = (Calendar) this.a.s0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.a.getSchemeText() : calendar2.getScheme());
                    calendar.setSchemeColor(calendar2.getSchemeColor());
                    calendar.setSchemes(calendar2.getSchemes());
                }
            } else {
                calendar.setScheme("");
                calendar.setSchemeColor(0);
                calendar.setSchemes(null);
            }
        }
    }

    private void draw(Canvas canvas, Calendar calendar, int i, int i2, int i3) {
        int yearViewMonthPaddingLeft = (i2 * this.r) + this.a.getYearViewMonthPaddingLeft();
        int monthViewTop = (i * this.q) + getMonthViewTop();
        boolean zEquals = calendar.equals(this.a.F0);
        boolean zHasScheme = calendar.hasScheme();
        if (zHasScheme) {
            if ((zEquals ? onDrawSelected(canvas, calendar, yearViewMonthPaddingLeft, monthViewTop, true) : false) || !zEquals) {
                this.h.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.a.getSchemeThemeColor());
                onDrawScheme(canvas, calendar, yearViewMonthPaddingLeft, monthViewTop);
            }
        } else if (zEquals) {
            onDrawSelected(canvas, calendar, yearViewMonthPaddingLeft, monthViewTop, false);
        }
        onDrawText(canvas, calendar, yearViewMonthPaddingLeft, monthViewTop, zHasScheme, zEquals);
    }

    private int getMonthViewTop() {
        return this.a.getYearViewMonthPaddingTop() + this.a.getYearViewMonthHeight() + this.a.getYearViewMonthPaddingBottom() + this.a.getYearViewWeekHeight();
    }

    private void initPaint() {
        this.b.setAntiAlias(true);
        Paint paint = this.b;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        this.b.setColor(-15658735);
        this.b.setFakeBoldText(true);
        this.c.setAntiAlias(true);
        this.c.setTextAlign(align);
        this.c.setColor(-1973791);
        this.c.setFakeBoldText(true);
        this.d.setAntiAlias(true);
        this.d.setTextAlign(align);
        this.e.setAntiAlias(true);
        this.e.setTextAlign(align);
        this.f.setAntiAlias(true);
        this.f.setTextAlign(align);
        this.n.setAntiAlias(true);
        this.n.setFakeBoldText(true);
        this.o.setAntiAlias(true);
        this.o.setFakeBoldText(true);
        this.o.setTextAlign(align);
        this.g.setAntiAlias(true);
        this.g.setTextAlign(align);
        this.j.setAntiAlias(true);
        Paint paint2 = this.j;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.j.setTextAlign(align);
        this.j.setColor(-1223853);
        this.j.setFakeBoldText(true);
        this.k.setAntiAlias(true);
        this.k.setStyle(style);
        this.k.setTextAlign(align);
        this.k.setColor(-1223853);
        this.k.setFakeBoldText(true);
        this.h.setAntiAlias(true);
        this.h.setStyle(style);
        this.h.setStrokeWidth(2.0f);
        this.h.setColor(-1052689);
        this.l.setAntiAlias(true);
        this.l.setTextAlign(align);
        this.l.setColor(-65536);
        this.l.setFakeBoldText(true);
        this.m.setAntiAlias(true);
        this.m.setTextAlign(align);
        this.m.setColor(-65536);
        this.m.setFakeBoldText(true);
        this.i.setAntiAlias(true);
        this.i.setStyle(style);
        this.i.setStrokeWidth(2.0f);
    }

    private void onDrawMonth(Canvas canvas) {
        onDrawMonth(canvas, this.v, this.w, this.a.getYearViewMonthPaddingLeft(), this.a.getYearViewMonthPaddingTop(), getWidth() - (this.a.getYearViewMonthPaddingRight() * 2), this.a.getYearViewMonthHeight() + this.a.getYearViewMonthPaddingTop());
    }

    private void onDrawMonthView(Canvas canvas) {
        int i = 0;
        int i2 = 0;
        while (i2 < this.y) {
            int i3 = i;
            for (int i4 = 0; i4 < 7; i4++) {
                Calendar calendar = (Calendar) this.p.get(i3);
                if (i3 > this.p.size() - this.x) {
                    return;
                }
                if (calendar.isCurrentMonth()) {
                    draw(canvas, calendar, i2, i4, i3);
                }
                i3++;
            }
            i2++;
            i = i3;
        }
    }

    private void onDrawWeek(Canvas canvas) {
        if (this.a.getYearViewWeekHeight() <= 0) {
            return;
        }
        int weekStart = this.a.getWeekStart();
        if (weekStart > 0) {
            weekStart--;
        }
        int width = ((getWidth() - this.a.getYearViewMonthPaddingLeft()) - this.a.getYearViewMonthPaddingRight()) / 7;
        for (int i = 0; i < 7; i++) {
            onDrawWeek(canvas, weekStart, this.a.getYearViewMonthPaddingLeft() + (i * width), this.a.getYearViewMonthHeight() + this.a.getYearViewMonthPaddingTop() + this.a.getYearViewMonthPaddingBottom(), width, this.a.getYearViewWeekHeight());
            weekStart++;
            if (weekStart >= 7) {
                weekStart = 0;
            }
        }
    }

    public final void init(int i, int i2) {
        this.v = i;
        this.w = i2;
        this.x = CalendarUtil.getMonthEndDiff(i, i2, this.a.getWeekStart());
        CalendarUtil.getMonthViewStartDiff(this.v, this.w, this.a.getWeekStart());
        this.p = CalendarUtil.initCalendarForMonthView(this.v, this.w, this.a.getCurrentDay(), this.a.getWeekStart());
        this.y = 6;
        addSchemesFromMap();
    }

    public final void measureSize(int i, int i2) {
        Rect rect = new Rect();
        this.b.getTextBounds("1", 0, 1, rect);
        int iHeight = (rect.height() * 12) + getMonthViewTop();
        if (i2 < iHeight) {
            i2 = iHeight;
        }
        getLayoutParams().width = i;
        getLayoutParams().height = i2;
        this.q = (i2 - getMonthViewTop()) / 6;
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        this.s = ((this.q / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
        Paint.FontMetrics fontMetrics2 = this.n.getFontMetrics();
        this.t = ((this.a.getYearViewMonthHeight() / 2) - fontMetrics2.descent) + ((fontMetrics2.bottom - fontMetrics2.top) / 2.0f);
        Paint.FontMetrics fontMetrics3 = this.o.getFontMetrics();
        this.u = ((this.a.getYearViewWeekHeight() / 2) - fontMetrics3.descent) + ((fontMetrics3.bottom - fontMetrics3.top) / 2.0f);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.r = ((getWidth() - this.a.getYearViewMonthPaddingLeft()) - this.a.getYearViewMonthPaddingRight()) / 7;
        onPreviewHook();
        onDrawMonth(canvas);
        onDrawWeek(canvas);
        onDrawMonthView(canvas);
    }

    public abstract void onDrawMonth(Canvas canvas, int i, int i2, int i3, int i4, int i5, int i6);

    public abstract void onDrawScheme(Canvas canvas, Calendar calendar, int i, int i2);

    public abstract boolean onDrawSelected(Canvas canvas, Calendar calendar, int i, int i2, boolean z);

    public abstract void onDrawText(Canvas canvas, Calendar calendar, int i, int i2, boolean z, boolean z2);

    public abstract void onDrawWeek(Canvas canvas, int i, int i2, int i3, int i4, int i5);

    public void onPreviewHook() {
    }

    public final void setup(CalendarViewDelegate calendarViewDelegate) {
        this.a = calendarViewDelegate;
        updateStyle();
    }

    public final void updateStyle() {
        if (this.a == null) {
            return;
        }
        this.b.setTextSize(r0.getYearViewDayTextSize());
        this.j.setTextSize(this.a.getYearViewDayTextSize());
        this.c.setTextSize(this.a.getYearViewDayTextSize());
        this.l.setTextSize(this.a.getYearViewDayTextSize());
        this.k.setTextSize(this.a.getYearViewDayTextSize());
        this.j.setColor(this.a.getYearViewSchemeTextColor());
        this.b.setColor(this.a.getYearViewDayTextColor());
        this.c.setColor(this.a.getYearViewDayTextColor());
        this.l.setColor(this.a.getYearViewCurDayTextColor());
        this.k.setColor(this.a.getYearViewSelectTextColor());
        this.n.setTextSize(this.a.getYearViewMonthTextSize());
        this.n.setColor(this.a.getYearViewMonthTextColor());
        this.o.setColor(this.a.getYearViewWeekTextColor());
        this.o.setTextSize(this.a.getYearViewWeekTextSize());
    }

    public YearView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Paint();
        this.c = new Paint();
        this.d = new Paint();
        this.e = new Paint();
        this.f = new Paint();
        this.g = new Paint();
        this.h = new Paint();
        this.i = new Paint();
        this.j = new Paint();
        this.k = new Paint();
        this.l = new Paint();
        this.m = new Paint();
        this.n = new Paint();
        this.o = new Paint();
        initPaint();
    }
}
