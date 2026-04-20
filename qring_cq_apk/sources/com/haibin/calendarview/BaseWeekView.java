package com.haibin.calendarview;

import android.content.Context;
import android.view.View;
import com.haibin.calendarview.CalendarView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseWeekView extends BaseView {
    public BaseWeekView(Context context) {
        super(context);
    }

    private void onClickCalendarPadding() {
        if (this.a.t0 == null) {
            return;
        }
        int calendarPaddingLeft = ((int) (this.s - r0.getCalendarPaddingLeft())) / this.q;
        if (calendarPaddingLeft >= 7) {
            calendarPaddingLeft = 6;
        }
        int i = ((((int) this.t) / this.p) * 7) + calendarPaddingLeft;
        Calendar calendar = (i < 0 || i >= this.o.size()) ? null : (Calendar) this.o.get(i);
        if (calendar == null) {
            return;
        }
        CalendarView.OnClickCalendarPaddingListener onClickCalendarPaddingListener = this.a.t0;
        float f = this.s;
        float f2 = this.t;
        onClickCalendarPaddingListener.onClickCalendarPadding(f, f2, false, calendar, getClickCalendarPaddingObject(f, f2, calendar));
    }

    public Object getClickCalendarPaddingObject(float f, float f2, Calendar calendar) {
        return null;
    }

    public final int getEdgeIndex(boolean z) {
        for (int i = 0; i < this.o.size(); i++) {
            boolean zIsInRange = isInRange((Calendar) this.o.get(i));
            if (z && zIsInRange) {
                return i;
            }
            if (!z && !zIsInRange) {
                return i - 1;
            }
        }
        return z ? 6 : 0;
    }

    public Calendar getIndex() {
        if (this.s <= this.a.getCalendarPaddingLeft() || this.s >= getWidth() - this.a.getCalendarPaddingRight()) {
            onClickCalendarPadding();
            return null;
        }
        int calendarPaddingLeft = ((int) (this.s - this.a.getCalendarPaddingLeft())) / this.q;
        if (calendarPaddingLeft >= 7) {
            calendarPaddingLeft = 6;
        }
        int i = ((((int) this.t) / this.p) * 7) + calendarPaddingLeft;
        if (i < 0 || i >= this.o.size()) {
            return null;
        }
        return (Calendar) this.o.get(i);
    }

    public final boolean isMinRangeEdge(Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(this.a.getMinYear(), this.a.getMinYearMonth() - 1, this.a.getMinYearDay());
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    @Override // com.haibin.calendarview.BaseView
    public void onDestroy() {
    }

    public void onLoopStart(int i) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.p, 1073741824));
    }

    @Override // com.haibin.calendarview.BaseView
    public void onPreviewHook() {
    }

    public final void performClickCalendar(Calendar calendar, boolean z) {
        List list;
        CalendarViewDelegate calendarViewDelegate;
        CalendarView.OnYearChangeListener onYearChangeListener;
        if (this.n == null || this.a.z0 == null || (list = this.o) == null || list.size() == 0) {
            return;
        }
        int weekViewIndexFromCalendar = CalendarUtil.getWeekViewIndexFromCalendar(calendar, this.a.getWeekStart());
        if (this.o.contains(this.a.getCurrentDay())) {
            weekViewIndexFromCalendar = CalendarUtil.getWeekViewIndexFromCalendar(this.a.getCurrentDay(), this.a.getWeekStart());
        }
        Calendar calendar2 = (Calendar) this.o.get(weekViewIndexFromCalendar);
        if (this.a.getSelectMode() != 0) {
            if (this.o.contains(this.a.F0)) {
                calendar2 = this.a.F0;
            } else {
                this.v = -1;
            }
        }
        if (!isInRange(calendar2)) {
            weekViewIndexFromCalendar = getEdgeIndex(isMinRangeEdge(calendar2));
            calendar2 = (Calendar) this.o.get(weekViewIndexFromCalendar);
        }
        calendar2.setCurrentDay(calendar2.equals(this.a.getCurrentDay()));
        this.a.z0.onWeekDateSelected(calendar2, false);
        this.n.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(calendar2, this.a.getWeekStart()));
        CalendarViewDelegate calendarViewDelegate2 = this.a;
        if (calendarViewDelegate2.v0 != null && z && calendarViewDelegate2.getSelectMode() == 0) {
            this.a.v0.onCalendarSelect(calendar2, false);
        }
        this.n.updateContentViewTranslateY();
        if (this.a.getSelectMode() == 0) {
            this.v = weekViewIndexFromCalendar;
        }
        CalendarViewDelegate calendarViewDelegate3 = this.a;
        if (!calendarViewDelegate3.a0 && calendarViewDelegate3.G0 != null && calendar.getYear() != this.a.G0.getYear() && (onYearChangeListener = (calendarViewDelegate = this.a).A0) != null) {
            onYearChangeListener.onYearChange(calendarViewDelegate.G0.getYear());
        }
        this.a.G0 = calendar2;
        invalidate();
    }

    public final void setSelectedCalendar(Calendar calendar) {
        if (this.a.getSelectMode() != 1 || calendar.equals(this.a.F0)) {
            this.v = this.o.indexOf(calendar);
        }
    }

    public final void setup(Calendar calendar) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        this.o = CalendarUtil.initCalendarForWeekView(calendar, calendarViewDelegate, calendarViewDelegate.getWeekStart());
        addSchemesFromMap();
        invalidate();
    }

    @Override // com.haibin.calendarview.BaseView
    public void updateCurrentDate() {
        List list = this.o;
        if (list == null) {
            return;
        }
        if (list.contains(this.a.getCurrentDay())) {
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((Calendar) it.next()).setCurrentDay(false);
            }
            ((Calendar) this.o.get(this.o.indexOf(this.a.getCurrentDay()))).setCurrentDay(true);
        }
        invalidate();
    }

    public final void updateShowMode() {
        invalidate();
    }

    public final void updateSingleSelect() {
        if (this.o.contains(this.a.F0)) {
            return;
        }
        this.v = -1;
        invalidate();
    }

    public final void updateWeekStart() {
        Calendar firstCalendarStartWithMinCalendar = CalendarUtil.getFirstCalendarStartWithMinCalendar(this.a.getMinYear(), this.a.getMinYearMonth(), this.a.getMinYearDay(), ((Integer) getTag()).intValue() + 1, this.a.getWeekStart());
        setSelectedCalendar(this.a.F0);
        setup(firstCalendarStartWithMinCalendar);
    }
}
