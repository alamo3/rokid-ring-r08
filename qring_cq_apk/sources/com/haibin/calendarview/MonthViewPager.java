package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.haibin.calendarview.CalendarView;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MonthViewPager extends ViewPager {
    public boolean m0;
    public int n0;
    public CalendarViewDelegate o0;
    public int p0;
    public int q0;
    public int r0;
    public CalendarLayout s0;
    public WeekViewPager t0;
    public WeekBar u0;
    public boolean v0;

    public final class MonthViewPagerAdapter extends PagerAdapter {
        private MonthViewPagerAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            BaseView baseView = (BaseView) obj;
            baseView.onDestroy();
            viewGroup.removeView(baseView);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return MonthViewPager.this.n0;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            if (MonthViewPager.this.m0) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            int minYearMonth = (((MonthViewPager.this.o0.getMinYearMonth() + i) - 1) / 12) + MonthViewPager.this.o0.getMinYear();
            int minYearMonth2 = (((MonthViewPager.this.o0.getMinYearMonth() + i) - 1) % 12) + 1;
            try {
                BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.o0.getMonthViewClass().getConstructor(Context.class).newInstance(MonthViewPager.this.getContext());
                MonthViewPager monthViewPager = MonthViewPager.this;
                baseMonthView.x = monthViewPager;
                baseMonthView.n = monthViewPager.s0;
                baseMonthView.setup(monthViewPager.o0);
                baseMonthView.setTag(Integer.valueOf(i));
                baseMonthView.initMonthWithDate(minYearMonth, minYearMonth2);
                baseMonthView.setSelectedCalendar(MonthViewPager.this.o0.F0);
                viewGroup.addView(baseMonthView);
                return baseMonthView;
            } catch (Exception e) {
                e.printStackTrace();
                return new DefaultMonthView(MonthViewPager.this.getContext());
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, @NonNull Object obj) {
            return view.equals(obj);
        }
    }

    public MonthViewPager(Context context) {
        this(context, null);
    }

    private void init() {
        this.n0 = (((this.o0.getMaxYear() - this.o0.getMinYear()) * 12) - this.o0.getMinYearMonth()) + 1 + this.o0.getMaxYearMonth();
        setAdapter(new MonthViewPagerAdapter());
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.haibin.calendarview.MonthViewPager.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                float f2;
                int i3;
                if (MonthViewPager.this.o0.getMonthViewShowMode() == 0) {
                    return;
                }
                if (i < MonthViewPager.this.getCurrentItem()) {
                    f2 = MonthViewPager.this.q0 * (1.0f - f);
                    i3 = MonthViewPager.this.r0;
                } else {
                    f2 = MonthViewPager.this.r0 * (1.0f - f);
                    i3 = MonthViewPager.this.p0;
                }
                int i4 = (int) (f2 + (i3 * f));
                ViewGroup.LayoutParams layoutParams = MonthViewPager.this.getLayoutParams();
                layoutParams.height = i4;
                MonthViewPager.this.setLayoutParams(layoutParams);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                CalendarLayout calendarLayout;
                Calendar firstCalendarFromMonthViewPager = CalendarUtil.getFirstCalendarFromMonthViewPager(i, MonthViewPager.this.o0);
                if (MonthViewPager.this.getVisibility() == 0) {
                    if (!MonthViewPager.this.o0.a0 && MonthViewPager.this.o0.G0 != null && firstCalendarFromMonthViewPager.getYear() != MonthViewPager.this.o0.G0.getYear() && MonthViewPager.this.o0.A0 != null) {
                        MonthViewPager.this.o0.A0.onYearChange(firstCalendarFromMonthViewPager.getYear());
                    }
                    MonthViewPager.this.o0.G0 = firstCalendarFromMonthViewPager;
                }
                if (MonthViewPager.this.o0.B0 != null) {
                    MonthViewPager.this.o0.B0.onMonthChange(firstCalendarFromMonthViewPager.getYear(), firstCalendarFromMonthViewPager.getMonth());
                }
                if (MonthViewPager.this.t0.getVisibility() == 0) {
                    MonthViewPager.this.updateMonthViewHeight(firstCalendarFromMonthViewPager.getYear(), firstCalendarFromMonthViewPager.getMonth());
                    return;
                }
                if (MonthViewPager.this.o0.getSelectMode() == 0) {
                    if (firstCalendarFromMonthViewPager.isCurrentMonth()) {
                        MonthViewPager.this.o0.F0 = CalendarUtil.getRangeEdgeCalendar(firstCalendarFromMonthViewPager, MonthViewPager.this.o0);
                    } else {
                        MonthViewPager.this.o0.F0 = firstCalendarFromMonthViewPager;
                    }
                    MonthViewPager.this.o0.G0 = MonthViewPager.this.o0.F0;
                } else if (MonthViewPager.this.o0.J0 != null && MonthViewPager.this.o0.J0.isSameMonth(MonthViewPager.this.o0.G0)) {
                    MonthViewPager.this.o0.G0 = MonthViewPager.this.o0.J0;
                } else if (firstCalendarFromMonthViewPager.isSameMonth(MonthViewPager.this.o0.F0)) {
                    MonthViewPager.this.o0.G0 = MonthViewPager.this.o0.F0;
                }
                MonthViewPager.this.o0.updateSelectCalendarScheme();
                if (!MonthViewPager.this.v0 && MonthViewPager.this.o0.getSelectMode() == 0) {
                    MonthViewPager monthViewPager = MonthViewPager.this;
                    monthViewPager.u0.onDateSelected(monthViewPager.o0.F0, MonthViewPager.this.o0.getWeekStart(), false);
                    if (MonthViewPager.this.o0.v0 != null) {
                        MonthViewPager.this.o0.v0.onCalendarSelect(MonthViewPager.this.o0.F0, false);
                    }
                }
                BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.findViewWithTag(Integer.valueOf(i));
                if (baseMonthView != null) {
                    int selectedIndex = baseMonthView.getSelectedIndex(MonthViewPager.this.o0.G0);
                    if (MonthViewPager.this.o0.getSelectMode() == 0) {
                        baseMonthView.v = selectedIndex;
                    }
                    if (selectedIndex >= 0 && (calendarLayout = MonthViewPager.this.s0) != null) {
                        calendarLayout.updateSelectPosition(selectedIndex);
                    }
                    baseMonthView.invalidate();
                }
                MonthViewPager monthViewPager2 = MonthViewPager.this;
                monthViewPager2.t0.updateSelected(monthViewPager2.o0.G0, false);
                MonthViewPager.this.updateMonthViewHeight(firstCalendarFromMonthViewPager.getYear(), firstCalendarFromMonthViewPager.getMonth());
                MonthViewPager.this.v0 = false;
            }
        });
    }

    private void notifyAdapterDataSetChanged() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMonthViewHeight(int i, int i2) {
        if (this.o0.getMonthViewShowMode() == 0) {
            this.r0 = this.o0.getCalendarItemHeight() * 6;
            getLayoutParams().height = this.r0;
            return;
        }
        if (this.s0 != null) {
            if (getVisibility() != 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = CalendarUtil.getMonthViewHeight(i, i2, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
                setLayoutParams(layoutParams);
            }
            this.s0.updateContentViewTranslateY();
        }
        this.r0 = CalendarUtil.getMonthViewHeight(i, i2, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
        if (i2 == 1) {
            this.q0 = CalendarUtil.getMonthViewHeight(i - 1, 12, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
            this.p0 = CalendarUtil.getMonthViewHeight(i, 2, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
            return;
        }
        this.q0 = CalendarUtil.getMonthViewHeight(i, i2 - 1, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
        if (i2 == 12) {
            this.p0 = CalendarUtil.getMonthViewHeight(i + 1, 1, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
        } else {
            this.p0 = CalendarUtil.getMonthViewHeight(i, i2 + 1, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
        }
    }

    public final void clearMultiSelect() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.v = -1;
            baseMonthView.invalidate();
        }
    }

    public final void clearSelectRange() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseMonthView) getChildAt(i)).invalidate();
        }
    }

    public final void clearSingleSelect() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.v = -1;
            baseMonthView.invalidate();
        }
    }

    public List<Calendar> getCurrentMonthCalendars() {
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView == null) {
            return null;
        }
        return baseMonthView.o;
    }

    public void notifyDataSetChanged() {
        this.n0 = (((this.o0.getMaxYear() - this.o0.getMinYear()) * 12) - this.o0.getMinYearMonth()) + 1 + this.o0.getMaxYearMonth();
        notifyAdapterDataSetChanged();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.o0.isMonthViewScrollable() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.o0.isMonthViewScrollable() && super.onTouchEvent(motionEvent);
    }

    public void scrollToCalendar(int i, int i2, int i3, boolean z, boolean z2) {
        this.v0 = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i);
        calendar.setMonth(i2);
        calendar.setDay(i3);
        calendar.setCurrentDay(calendar.equals(this.o0.getCurrentDay()));
        LunarCalendar.setupLunarCalendar(calendar);
        CalendarViewDelegate calendarViewDelegate = this.o0;
        calendarViewDelegate.G0 = calendar;
        calendarViewDelegate.F0 = calendar;
        calendarViewDelegate.updateSelectCalendarScheme();
        int year = (((calendar.getYear() - this.o0.getMinYear()) * 12) + calendar.getMonth()) - this.o0.getMinYearMonth();
        if (getCurrentItem() == year) {
            this.v0 = false;
        }
        setCurrentItem(year, z);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.o0.G0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.s0;
            if (calendarLayout != null) {
                calendarLayout.updateSelectPosition(baseMonthView.getSelectedIndex(this.o0.G0));
            }
        }
        if (this.s0 != null) {
            this.s0.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(calendar, this.o0.getWeekStart()));
        }
        CalendarView.OnCalendarSelectListener onCalendarSelectListener = this.o0.v0;
        if (onCalendarSelectListener != null && z2) {
            onCalendarSelectListener.onCalendarSelect(calendar, false);
        }
        CalendarView.OnInnerDateSelectedListener onInnerDateSelectedListener = this.o0.z0;
        if (onInnerDateSelectedListener != null) {
            onInnerDateSelectedListener.onMonthDateSelected(calendar, false);
        }
        updateSelected();
    }

    public void scrollToCurrent(boolean z) {
        this.v0 = true;
        int year = (((this.o0.getCurrentDay().getYear() - this.o0.getMinYear()) * 12) + this.o0.getCurrentDay().getMonth()) - this.o0.getMinYearMonth();
        if (getCurrentItem() == year) {
            this.v0 = false;
        }
        setCurrentItem(year, z);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.o0.getCurrentDay());
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.s0;
            if (calendarLayout != null) {
                calendarLayout.updateSelectPosition(baseMonthView.getSelectedIndex(this.o0.getCurrentDay()));
            }
        }
        if (this.o0.v0 == null || getVisibility() != 0) {
            return;
        }
        CalendarViewDelegate calendarViewDelegate = this.o0;
        calendarViewDelegate.v0.onCalendarSelect(calendarViewDelegate.F0, false);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        setCurrentItem(i, true);
    }

    public void setup(CalendarViewDelegate calendarViewDelegate) {
        this.o0 = calendarViewDelegate;
        updateMonthViewHeight(calendarViewDelegate.getCurrentDay().getYear(), this.o0.getCurrentDay().getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.r0;
        setLayoutParams(layoutParams);
        init();
    }

    public void updateCurrentDate() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseMonthView) getChildAt(i)).updateCurrentDate();
        }
    }

    public void updateDefaultSelect() {
        CalendarLayout calendarLayout;
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView != null) {
            int selectedIndex = baseMonthView.getSelectedIndex(this.o0.F0);
            baseMonthView.v = selectedIndex;
            if (selectedIndex >= 0 && (calendarLayout = this.s0) != null) {
                calendarLayout.updateSelectPosition(selectedIndex);
            }
            baseMonthView.invalidate();
        }
    }

    public final void updateItemHeight() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.updateItemHeight();
            baseMonthView.requestLayout();
        }
        int year = this.o0.G0.getYear();
        int month = this.o0.G0.getMonth();
        this.r0 = CalendarUtil.getMonthViewHeight(year, month, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
        if (month == 1) {
            this.q0 = CalendarUtil.getMonthViewHeight(year - 1, 12, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
            this.p0 = CalendarUtil.getMonthViewHeight(year, 2, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
        } else {
            this.q0 = CalendarUtil.getMonthViewHeight(year, month - 1, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
            if (month == 12) {
                this.p0 = CalendarUtil.getMonthViewHeight(year + 1, 1, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
            } else {
                this.p0 = CalendarUtil.getMonthViewHeight(year, month + 1, this.o0.getCalendarItemHeight(), this.o0.getWeekStart(), this.o0.getMonthViewShowMode());
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.r0;
        setLayoutParams(layoutParams);
    }

    public void updateMonthViewClass() {
        this.m0 = true;
        notifyAdapterDataSetChanged();
        this.m0 = false;
    }

    public final void updateRange() {
        this.m0 = true;
        notifyDataSetChanged();
        this.m0 = false;
        if (getVisibility() != 0) {
            return;
        }
        this.v0 = false;
        Calendar calendar = this.o0.F0;
        int year = (((calendar.getYear() - this.o0.getMinYear()) * 12) + calendar.getMonth()) - this.o0.getMinYearMonth();
        setCurrentItem(year, false);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.o0.G0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.s0;
            if (calendarLayout != null) {
                calendarLayout.updateSelectPosition(baseMonthView.getSelectedIndex(this.o0.G0));
            }
        }
        if (this.s0 != null) {
            this.s0.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(calendar, this.o0.getWeekStart()));
        }
        CalendarView.OnInnerDateSelectedListener onInnerDateSelectedListener = this.o0.z0;
        if (onInnerDateSelectedListener != null) {
            onInnerDateSelectedListener.onMonthDateSelected(calendar, false);
        }
        CalendarView.OnCalendarSelectListener onCalendarSelectListener = this.o0.v0;
        if (onCalendarSelectListener != null) {
            onCalendarSelectListener.onCalendarSelect(calendar, false);
        }
        updateSelected();
    }

    public void updateScheme() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseMonthView) getChildAt(i)).update();
        }
    }

    public void updateSelected() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.setSelectedCalendar(this.o0.F0);
            baseMonthView.invalidate();
        }
    }

    public void updateShowMode() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.updateShowMode();
            baseMonthView.requestLayout();
        }
        if (this.o0.getMonthViewShowMode() == 0) {
            int calendarItemHeight = this.o0.getCalendarItemHeight() * 6;
            this.r0 = calendarItemHeight;
            this.p0 = calendarItemHeight;
            this.q0 = calendarItemHeight;
        } else {
            updateMonthViewHeight(this.o0.F0.getYear(), this.o0.F0.getMonth());
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.r0;
        setLayoutParams(layoutParams);
        CalendarLayout calendarLayout = this.s0;
        if (calendarLayout != null) {
            calendarLayout.updateContentViewTranslateY();
        }
    }

    public final void updateStyle() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.updateStyle();
            baseMonthView.invalidate();
        }
    }

    public void updateWeekStart() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.updateWeekStart();
            baseMonthView.requestLayout();
        }
        updateMonthViewHeight(this.o0.F0.getYear(), this.o0.F0.getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.r0;
        setLayoutParams(layoutParams);
        if (this.s0 != null) {
            CalendarViewDelegate calendarViewDelegate = this.o0;
            this.s0.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(calendarViewDelegate.F0, calendarViewDelegate.getWeekStart()));
        }
        updateSelected();
    }

    public MonthViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v0 = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean z) {
        if (Math.abs(getCurrentItem() - i) > 1) {
            super.setCurrentItem(i, false);
        } else {
            super.setCurrentItem(i, z);
        }
    }
}
