package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.haibin.calendarview.CalendarView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {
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
    public CalendarLayout n;
    public List o;
    public int p;
    public int q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public int v;
    public int w;

    public BaseView(Context context) {
        this(context, null);
    }

    public final void addSchemesFromMap() {
        Map map = this.a.s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.o) {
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

    public int getCalendarPaddingLeft() {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate != null) {
            return calendarViewDelegate.getCalendarPaddingLeft();
        }
        return 0;
    }

    public int getCalendarPaddingRight() {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate != null) {
            return calendarViewDelegate.getCalendarPaddingRight();
        }
        return 0;
    }

    public int getWeekStartWith() {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate != null) {
            return calendarViewDelegate.getWeekStart();
        }
        return 1;
    }

    public void initPaint() {
    }

    public final boolean isInRange(Calendar calendar) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        return calendarViewDelegate != null && CalendarUtil.isCalendarInRange(calendar, calendarViewDelegate);
    }

    public boolean isSelected(Calendar calendar) {
        List list = this.o;
        return list != null && list.indexOf(calendar) == this.v;
    }

    public final boolean onCalendarIntercept(Calendar calendar) {
        CalendarView.OnCalendarInterceptListener onCalendarInterceptListener = this.a.u0;
        return onCalendarInterceptListener != null && onCalendarInterceptListener.onCalendarIntercept(calendar);
    }

    public abstract void onDestroy();

    public void onPreviewHook() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.s = motionEvent.getX();
            this.t = motionEvent.getY();
            this.u = true;
        } else if (action == 1) {
            this.s = motionEvent.getX();
            this.t = motionEvent.getY();
        } else if (action == 2 && this.u) {
            this.u = Math.abs(motionEvent.getY() - this.t) <= 50.0f;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void removeSchemes() {
        for (Calendar calendar : this.o) {
            calendar.setScheme("");
            calendar.setSchemeColor(0);
            calendar.setSchemes(null);
        }
    }

    public final void setup(CalendarViewDelegate calendarViewDelegate) {
        this.a = calendarViewDelegate;
        this.w = calendarViewDelegate.getWeekStart();
        updateStyle();
        updateItemHeight();
        initPaint();
    }

    public final void update() {
        Map map = this.a.s0;
        if (map == null || map.size() == 0) {
            removeSchemes();
            invalidate();
        } else {
            addSchemesFromMap();
            invalidate();
        }
    }

    public abstract void updateCurrentDate();

    public void updateItemHeight() {
        this.p = this.a.getCalendarItemHeight();
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        this.r = ((this.p / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
    }

    public final void updateStyle() {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null) {
            return;
        }
        this.l.setColor(calendarViewDelegate.getCurDayTextColor());
        this.m.setColor(this.a.getCurDayLunarTextColor());
        this.b.setColor(this.a.getCurrentMonthTextColor());
        this.c.setColor(this.a.getOtherMonthTextColor());
        this.d.setColor(this.a.getCurrentMonthLunarTextColor());
        this.e.setColor(this.a.getSelectedLunarTextColor());
        this.k.setColor(this.a.getSelectedTextColor());
        this.f.setColor(this.a.getOtherMonthLunarTextColor());
        this.g.setColor(this.a.getSchemeLunarTextColor());
        this.h.setColor(this.a.getSchemeThemeColor());
        this.j.setColor(this.a.getSchemeTextColor());
        this.b.setTextSize(this.a.getDayTextSize());
        this.c.setTextSize(this.a.getDayTextSize());
        this.l.setTextSize(this.a.getDayTextSize());
        this.j.setTextSize(this.a.getDayTextSize());
        this.k.setTextSize(this.a.getDayTextSize());
        this.d.setTextSize(this.a.getLunarTextSize());
        this.e.setTextSize(this.a.getLunarTextSize());
        this.m.setTextSize(this.a.getLunarTextSize());
        this.f.setTextSize(this.a.getLunarTextSize());
        this.g.setTextSize(this.a.getLunarTextSize());
        this.i.setStyle(Paint.Style.FILL);
        this.i.setColor(this.a.getSelectedThemeColor());
    }

    public BaseView(Context context, @Nullable AttributeSet attributeSet) {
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
        this.u = true;
        this.v = -1;
        initPaint(context);
    }

    private void initPaint(Context context) {
        this.b.setAntiAlias(true);
        Paint paint = this.b;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        this.b.setColor(-15658735);
        this.b.setFakeBoldText(true);
        this.b.setTextSize(CalendarUtil.dipToPx(context, 14.0f));
        this.c.setAntiAlias(true);
        this.c.setTextAlign(align);
        this.c.setColor(-1973791);
        this.c.setFakeBoldText(true);
        this.c.setTextSize(CalendarUtil.dipToPx(context, 14.0f));
        this.d.setAntiAlias(true);
        this.d.setTextAlign(align);
        this.e.setAntiAlias(true);
        this.e.setTextAlign(align);
        this.f.setAntiAlias(true);
        this.f.setTextAlign(align);
        this.g.setAntiAlias(true);
        this.g.setTextAlign(align);
        this.j.setAntiAlias(true);
        Paint paint2 = this.j;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.j.setTextAlign(align);
        this.j.setColor(-1223853);
        this.j.setFakeBoldText(true);
        this.j.setTextSize(CalendarUtil.dipToPx(context, 14.0f));
        this.k.setAntiAlias(true);
        this.k.setStyle(style);
        this.k.setTextAlign(align);
        this.k.setColor(-1223853);
        this.k.setFakeBoldText(true);
        this.k.setTextSize(CalendarUtil.dipToPx(context, 14.0f));
        this.h.setAntiAlias(true);
        this.h.setStyle(style);
        this.h.setStrokeWidth(2.0f);
        this.h.setColor(-1052689);
        this.l.setAntiAlias(true);
        this.l.setTextAlign(align);
        this.l.setColor(-65536);
        this.l.setFakeBoldText(true);
        this.l.setTextSize(CalendarUtil.dipToPx(context, 14.0f));
        this.m.setAntiAlias(true);
        this.m.setTextAlign(align);
        this.m.setColor(-65536);
        this.m.setFakeBoldText(true);
        this.m.setTextSize(CalendarUtil.dipToPx(context, 14.0f));
        this.i.setAntiAlias(true);
        this.i.setStyle(style);
        this.i.setStrokeWidth(2.0f);
        setOnClickListener(this);
        setOnLongClickListener(this);
    }
}
