package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.haibin.calendarview.CalendarView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseMonthView extends BaseView {
    public int A;
    public int B;
    public int C;
    public MonthViewPager x;
    public int y;
    public int z;

    public BaseMonthView(Context context) {
        super(context);
    }

    @SuppressLint({"WrongConstant"})
    private void initCalendar() {
        CalendarViewDelegate calendarViewDelegate;
        CalendarView.OnCalendarInterceptListener onCalendarInterceptListener;
        this.C = CalendarUtil.getMonthEndDiff(this.y, this.z, this.a.getWeekStart());
        int monthViewStartDiff = CalendarUtil.getMonthViewStartDiff(this.y, this.z, this.a.getWeekStart());
        int monthDaysCount = CalendarUtil.getMonthDaysCount(this.y, this.z);
        List<Calendar> listInitCalendarForMonthView = CalendarUtil.initCalendarForMonthView(this.y, this.z, this.a.getCurrentDay(), this.a.getWeekStart());
        this.o = listInitCalendarForMonthView;
        if (listInitCalendarForMonthView.contains(this.a.getCurrentDay())) {
            this.v = this.o.indexOf(this.a.getCurrentDay());
        } else {
            this.v = this.o.indexOf(this.a.F0);
        }
        if (this.v > 0 && (onCalendarInterceptListener = (calendarViewDelegate = this.a).u0) != null && onCalendarInterceptListener.onCalendarIntercept(calendarViewDelegate.F0)) {
            this.v = -1;
        }
        if (this.a.getMonthViewShowMode() == 0) {
            this.A = 6;
        } else {
            this.A = ((monthViewStartDiff + monthDaysCount) + this.C) / 7;
        }
        addSchemesFromMap();
        invalidate();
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
        onClickCalendarPaddingListener.onClickCalendarPadding(f, f2, true, calendar, getClickCalendarPaddingObject(f, f2, calendar));
    }

    public Object getClickCalendarPaddingObject(float f, float f2, Calendar calendar) {
        return null;
    }

    public Calendar getIndex() {
        if (this.q != 0 && this.p != 0) {
            if (this.s > this.a.getCalendarPaddingLeft() && this.s < getWidth() - this.a.getCalendarPaddingRight()) {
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
            onClickCalendarPadding();
        }
        return null;
    }

    public final int getSelectedIndex(Calendar calendar) {
        return this.o.indexOf(calendar);
    }

    public final void initMonthWithDate(int i, int i2) {
        this.y = i;
        this.z = i2;
        initCalendar();
        this.B = CalendarUtil.getMonthViewHeight(i, i2, this.p, this.a.getWeekStart(), this.a.getMonthViewShowMode());
    }

    @Override // com.haibin.calendarview.BaseView
    public void onDestroy() {
    }

    public void onLoopStart(int i, int i2) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.A != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.B, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // com.haibin.calendarview.BaseView
    public void onPreviewHook() {
    }

    public final void setSelectedCalendar(Calendar calendar) {
        this.v = this.o.indexOf(calendar);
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

    @Override // com.haibin.calendarview.BaseView
    public void updateItemHeight() {
        super.updateItemHeight();
        this.B = CalendarUtil.getMonthViewHeight(this.y, this.z, this.p, this.a.getWeekStart(), this.a.getMonthViewShowMode());
    }

    public final void updateShowMode() {
        this.A = CalendarUtil.getMonthViewLineCount(this.y, this.z, this.a.getWeekStart(), this.a.getMonthViewShowMode());
        this.B = CalendarUtil.getMonthViewHeight(this.y, this.z, this.p, this.a.getWeekStart(), this.a.getMonthViewShowMode());
        invalidate();
    }

    public final void updateWeekStart() {
        initCalendar();
        this.B = CalendarUtil.getMonthViewHeight(this.y, this.z, this.p, this.a.getWeekStart(), this.a.getMonthViewShowMode());
    }
}
