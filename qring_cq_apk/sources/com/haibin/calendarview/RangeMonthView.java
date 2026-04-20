package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RangeMonthView extends BaseMonthView {
    public RangeMonthView(Context context) {
        super(context);
    }

    private void draw(Canvas canvas, Calendar calendar, int i, int i2, int i3) {
        int calendarPaddingLeft = (i3 * this.q) + this.a.getCalendarPaddingLeft();
        int i4 = i2 * this.p;
        onLoopStart(calendarPaddingLeft, i4);
        boolean zIsCalendarSelected = isCalendarSelected(calendar);
        boolean zHasScheme = calendar.hasScheme();
        boolean zIsSelectPreCalendar = isSelectPreCalendar(calendar, i);
        boolean zIsSelectNextCalendar = isSelectNextCalendar(calendar, i);
        if (zHasScheme) {
            if ((zIsCalendarSelected ? onDrawSelected(canvas, calendar, calendarPaddingLeft, i4, true, zIsSelectPreCalendar, zIsSelectNextCalendar) : false) || !zIsCalendarSelected) {
                this.h.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.a.getSchemeThemeColor());
                onDrawScheme(canvas, calendar, calendarPaddingLeft, i4, true);
            }
        } else if (zIsCalendarSelected) {
            onDrawSelected(canvas, calendar, calendarPaddingLeft, i4, false, zIsSelectPreCalendar, zIsSelectNextCalendar);
        }
        onDrawText(canvas, calendar, calendarPaddingLeft, i4, zHasScheme, zIsCalendarSelected);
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
        MonthViewPager monthViewPager;
        if (this.u && (index = getIndex()) != null) {
            if (this.a.getMonthViewShowMode() != 1 || index.isCurrentMonth()) {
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
                if (!index.isCurrentMonth() && (monthViewPager = this.x) != null) {
                    int currentItem = monthViewPager.getCurrentItem();
                    this.x.setCurrentItem(this.v < 7 ? currentItem - 1 : currentItem + 1);
                }
                CalendarView.OnInnerDateSelectedListener onInnerDateSelectedListener = this.a.z0;
                if (onInnerDateSelectedListener != null) {
                    onInnerDateSelectedListener.onMonthDateSelected(index, true);
                }
                if (this.n != null) {
                    if (index.isCurrentMonth()) {
                        this.n.updateSelectPosition(this.o.indexOf(index));
                    } else {
                        this.n.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(index, this.a.getWeekStart()));
                    }
                }
                CalendarViewDelegate calendarViewDelegate5 = this.a;
                CalendarView.OnCalendarRangeSelectListener onCalendarRangeSelectListener4 = calendarViewDelegate5.w0;
                if (onCalendarRangeSelectListener4 != null) {
                    onCalendarRangeSelectListener4.onCalendarRangeSelect(index, calendarViewDelegate5.K0 != null);
                }
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.A == 0) {
            return;
        }
        this.q = ((getWidth() - this.a.getCalendarPaddingLeft()) - this.a.getCalendarPaddingRight()) / 7;
        onPreviewHook();
        int i = this.A * 7;
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.A) {
            int i4 = i2;
            for (int i5 = 0; i5 < 7; i5++) {
                Calendar calendar = (Calendar) this.o.get(i4);
                if (this.a.getMonthViewShowMode() == 1) {
                    if (i4 > this.o.size() - this.C) {
                        return;
                    }
                    if (calendar.isCurrentMonth()) {
                    }
                    i4++;
                } else if (this.a.getMonthViewShowMode() == 2 && i4 >= i) {
                    return;
                }
                draw(canvas, calendar, i4, i3, i5);
                i4++;
            }
            i3++;
            i2 = i4;
        }
    }

    public abstract void onDrawScheme(Canvas canvas, Calendar calendar, int i, int i2, boolean z);

    public abstract boolean onDrawSelected(Canvas canvas, Calendar calendar, int i, int i2, boolean z, boolean z2, boolean z3);

    public abstract void onDrawText(Canvas canvas, Calendar calendar, int i, int i2, boolean z, boolean z2);

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }
}
