package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RangeWeekView extends BaseWeekView {
    public RangeWeekView(Context context) {
        super(context);
    }

    public boolean isCalendarSelected(Calendar calendar) {
        if (this.a.J0 == null || onCalendarIntercept(calendar)) {
            return false;
        }
        CalendarViewDelegate calendarViewDelegate = this.a;
        return calendarViewDelegate.K0 == null ? calendar.compareTo(calendarViewDelegate.J0) == 0 : calendar.compareTo(calendarViewDelegate.J0) >= 0 && calendar.compareTo(this.a.K0) <= 0;
    }

    public final boolean isSelectNextCalendar(Calendar calendar, int i) {
        Calendar nextCalendar;
        if (i == this.o.size() - 1) {
            nextCalendar = CalendarUtil.getNextCalendar(calendar);
            this.a.updateCalendarScheme(nextCalendar);
        } else {
            nextCalendar = (Calendar) this.o.get(i + 1);
        }
        return this.a.J0 != null && isCalendarSelected(nextCalendar);
    }

    public final boolean isSelectPreCalendar(Calendar calendar, int i) {
        Calendar preCalendar;
        if (i == 0) {
            preCalendar = CalendarUtil.getPreCalendar(calendar);
            this.a.updateCalendarScheme(preCalendar);
        } else {
            preCalendar = (Calendar) this.o.get(i - 1);
        }
        return this.a.J0 != null && isCalendarSelected(preCalendar);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        if (this.u && (index = getIndex()) != null) {
            if (onCalendarIntercept(index)) {
                this.a.u0.onCalendarInterceptClick(index, true);
                return;
            }
            if (!isInRange(index)) {
                CalendarView.OnCalendarRangeSelectListener onCalendarRangeSelectListener = this.a.w0;
                if (onCalendarRangeSelectListener != null) {
                    onCalendarRangeSelectListener.onCalendarSelectOutOfRange(index);
                    return;
                }
                return;
            }
            CalendarViewDelegate calendarViewDelegate = this.a;
            Calendar calendar = calendarViewDelegate.J0;
            if (calendar != null && calendarViewDelegate.K0 == null) {
                int iDiffer = CalendarUtil.differ(index, calendar);
                if (iDiffer >= 0 && this.a.getMinSelectRange() != -1 && this.a.getMinSelectRange() > iDiffer + 1) {
                    CalendarView.OnCalendarRangeSelectListener onCalendarRangeSelectListener2 = this.a.w0;
                    if (onCalendarRangeSelectListener2 != null) {
                        onCalendarRangeSelectListener2.onSelectOutOfRange(index, true);
                        return;
                    }
                    return;
                }
                if (this.a.getMaxSelectRange() != -1 && this.a.getMaxSelectRange() < CalendarUtil.differ(index, this.a.J0) + 1) {
                    CalendarView.OnCalendarRangeSelectListener onCalendarRangeSelectListener3 = this.a.w0;
                    if (onCalendarRangeSelectListener3 != null) {
                        onCalendarRangeSelectListener3.onSelectOutOfRange(index, false);
                        return;
                    }
                    return;
                }
            }
            CalendarViewDelegate calendarViewDelegate2 = this.a;
            Calendar calendar2 = calendarViewDelegate2.J0;
            if (calendar2 == null || calendarViewDelegate2.K0 != null) {
                calendarViewDelegate2.J0 = index;
                calendarViewDelegate2.K0 = null;
            } else {
                int iCompareTo = index.compareTo(calendar2);
                if (this.a.getMinSelectRange() == -1 && iCompareTo <= 0) {
                    CalendarViewDelegate calendarViewDelegate3 = this.a;
                    calendarViewDelegate3.J0 = index;
                    calendarViewDelegate3.K0 = null;
                } else if (iCompareTo < 0) {
                    CalendarViewDelegate calendarViewDelegate4 = this.a;
                    calendarViewDelegate4.J0 = index;
                    calendarViewDelegate4.K0 = null;
                } else if (iCompareTo != 0 || this.a.getMinSelectRange() == 1) {
                    this.a.K0 = index;
                } else {
                    this.a.K0 = index;
                }
            }
            this.v = this.o.indexOf(index);
            CalendarView.OnInnerDateSelectedListener onInnerDateSelectedListener = this.a.z0;
            if (onInnerDateSelectedListener != null) {
                onInnerDateSelectedListener.onWeekDateSelected(index, true);
            }
            if (this.n != null) {
                this.n.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(index, this.a.getWeekStart()));
            }
            CalendarViewDelegate calendarViewDelegate5 = this.a;
            CalendarView.OnCalendarRangeSelectListener onCalendarRangeSelectListener4 = calendarViewDelegate5.w0;
            if (onCalendarRangeSelectListener4 != null) {
                onCalendarRangeSelectListener4.onCalendarRangeSelect(index, calendarViewDelegate5.K0 != null);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.o.size() == 0) {
            return;
        }
        this.q = ((getWidth() - this.a.getCalendarPaddingLeft()) - this.a.getCalendarPaddingRight()) / 7;
        onPreviewHook();
        for (int i = 0; i < 7; i++) {
            int calendarPaddingLeft = (this.q * i) + this.a.getCalendarPaddingLeft();
            onLoopStart(calendarPaddingLeft);
            Calendar calendar = (Calendar) this.o.get(i);
            boolean zIsCalendarSelected = isCalendarSelected(calendar);
            boolean zIsSelectPreCalendar = isSelectPreCalendar(calendar, i);
            boolean zIsSelectNextCalendar = isSelectNextCalendar(calendar, i);
            boolean zHasScheme = calendar.hasScheme();
            if (zHasScheme) {
                if ((zIsCalendarSelected ? onDrawSelected(canvas, calendar, calendarPaddingLeft, true, zIsSelectPreCalendar, zIsSelectNextCalendar) : false) || !zIsCalendarSelected) {
                    this.h.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.a.getSchemeThemeColor());
                    onDrawScheme(canvas, calendar, calendarPaddingLeft, zIsCalendarSelected);
                }
            } else if (zIsCalendarSelected) {
                onDrawSelected(canvas, calendar, calendarPaddingLeft, false, zIsSelectPreCalendar, zIsSelectNextCalendar);
            }
            onDrawText(canvas, calendar, calendarPaddingLeft, zHasScheme, zIsCalendarSelected);
        }
    }

    public abstract void onDrawScheme(Canvas canvas, Calendar calendar, int i, boolean z);

    public abstract boolean onDrawSelected(Canvas canvas, Calendar calendar, int i, boolean z, boolean z2, boolean z3);

    public abstract void onDrawText(Canvas canvas, Calendar calendar, int i, boolean z, boolean z2);

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }
}
