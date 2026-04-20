package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.haibin.calendarview.YearRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CalendarView extends FrameLayout {
    public final CalendarViewDelegate a;
    public MonthViewPager b;
    public WeekViewPager c;
    public View d;
    public YearViewPager e;
    public WeekBar f;
    public CalendarLayout g;

    public interface OnCalendarInterceptListener {
        boolean onCalendarIntercept(Calendar calendar);

        void onCalendarInterceptClick(Calendar calendar, boolean z);
    }

    public interface OnCalendarLongClickListener {
        void onCalendarLongClick(Calendar calendar);

        void onCalendarLongClickOutOfRange(Calendar calendar);
    }

    public interface OnCalendarMultiSelectListener {
        void onCalendarMultiSelect(Calendar calendar, int i, int i2);

        void onCalendarMultiSelectOutOfRange(Calendar calendar);

        void onMultiSelectOutOfSize(Calendar calendar, int i);
    }

    public interface OnCalendarRangeSelectListener {
        void onCalendarRangeSelect(Calendar calendar, boolean z);

        void onCalendarSelectOutOfRange(Calendar calendar);

        void onSelectOutOfRange(Calendar calendar, boolean z);
    }

    public interface OnCalendarSelectListener {
        void onCalendarOutOfRange(Calendar calendar);

        void onCalendarSelect(Calendar calendar, boolean z);
    }

    public interface OnClickCalendarPaddingListener {
        void onClickCalendarPadding(float f, float f2, boolean z, Calendar calendar, Object obj);
    }

    public interface OnInnerDateSelectedListener {
        void onMonthDateSelected(Calendar calendar, boolean z);

        void onWeekDateSelected(Calendar calendar, boolean z);
    }

    public interface OnMonthChangeListener {
        void onMonthChange(int i, int i2);
    }

    public interface OnViewChangeListener {
        void onViewChange(boolean z);
    }

    public interface OnWeekChangeListener {
        void onWeekChange(List<Calendar> list);
    }

    public interface OnYearChangeListener {
        void onYearChange(int i);
    }

    public interface OnYearViewChangeListener {
        void onYearViewChange(boolean z);
    }

    public CalendarView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeSelectLayout(int i) {
        this.e.setVisibility(8);
        this.f.setVisibility(0);
        if (i == this.b.getCurrentItem()) {
            CalendarViewDelegate calendarViewDelegate = this.a;
            if (calendarViewDelegate.v0 != null && calendarViewDelegate.getSelectMode() != 1) {
                CalendarViewDelegate calendarViewDelegate2 = this.a;
                calendarViewDelegate2.v0.onCalendarSelect(calendarViewDelegate2.F0, false);
            }
        } else {
            this.b.setCurrentItem(i, false);
        }
        this.f.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(280L).setListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarView.this.f.setVisibility(0);
            }
        });
        this.b.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarView.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (CalendarView.this.a.E0 != null) {
                    CalendarView.this.a.E0.onYearViewChange(true);
                }
                CalendarView calendarView = CalendarView.this;
                CalendarLayout calendarLayout = calendarView.g;
                if (calendarLayout != null) {
                    calendarLayout.showContentView();
                    if (CalendarView.this.g.isExpand()) {
                        CalendarView.this.b.setVisibility(0);
                    } else {
                        CalendarView.this.c.setVisibility(0);
                        CalendarView.this.g.shrink();
                    }
                } else {
                    calendarView.b.setVisibility(0);
                }
                CalendarView.this.b.clearAnimation();
            }
        });
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.cv_layout_calendar_view, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frameContent);
        WeekViewPager weekViewPager = (WeekViewPager) findViewById(R.id.vp_week);
        this.c = weekViewPager;
        weekViewPager.setup(this.a);
        try {
            this.f = (WeekBar) this.a.getWeekBarClass().getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
        frameLayout.addView(this.f, 2);
        this.f.setup(this.a);
        this.f.onWeekStartChange(this.a.getWeekStart());
        View viewFindViewById = findViewById(R.id.line);
        this.d = viewFindViewById;
        viewFindViewById.setBackgroundColor(this.a.getWeekLineBackground());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.setMargins(this.a.getWeekLineMargin(), this.a.getWeekBarHeight(), this.a.getWeekLineMargin(), 0);
        this.d.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(R.id.vp_month);
        this.b = monthViewPager;
        monthViewPager.t0 = this.c;
        monthViewPager.u0 = this.f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) monthViewPager.getLayoutParams();
        layoutParams2.setMargins(0, this.a.getWeekBarHeight() + CalendarUtil.dipToPx(context, 1.0f), 0, 0);
        this.c.setLayoutParams(layoutParams2);
        YearViewPager yearViewPager = (YearViewPager) findViewById(R.id.selectLayout);
        this.e = yearViewPager;
        yearViewPager.setPadding(this.a.getYearViewPaddingLeft(), 0, this.a.getYearViewPaddingRight(), 0);
        this.e.setBackgroundColor(this.a.getYearViewBackground());
        this.e.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.haibin.calendarview.CalendarView.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                if (CalendarView.this.c.getVisibility() == 0 || CalendarView.this.a.A0 == null) {
                    return;
                }
                CalendarView.this.a.A0.onYearChange(i + CalendarView.this.a.getMinYear());
            }
        });
        this.a.z0 = new OnInnerDateSelectedListener() { // from class: com.haibin.calendarview.CalendarView.2
            @Override // com.haibin.calendarview.CalendarView.OnInnerDateSelectedListener
            public void onMonthDateSelected(Calendar calendar, boolean z) {
                if (calendar.getYear() == CalendarView.this.a.getCurrentDay().getYear() && calendar.getMonth() == CalendarView.this.a.getCurrentDay().getMonth() && CalendarView.this.b.getCurrentItem() != CalendarView.this.a.r0) {
                    return;
                }
                CalendarView.this.a.G0 = calendar;
                if (CalendarView.this.a.getSelectMode() == 0 || z) {
                    CalendarView.this.a.F0 = calendar;
                }
                CalendarView.this.c.updateSelected(CalendarView.this.a.G0, false);
                CalendarView.this.b.updateSelected();
                if (CalendarView.this.f != null) {
                    if (CalendarView.this.a.getSelectMode() == 0 || z) {
                        CalendarView.this.f.onDateSelected(calendar, CalendarView.this.a.getWeekStart(), z);
                    }
                }
            }

            @Override // com.haibin.calendarview.CalendarView.OnInnerDateSelectedListener
            public void onWeekDateSelected(Calendar calendar, boolean z) {
                CalendarView.this.a.G0 = calendar;
                if (CalendarView.this.a.getSelectMode() == 0 || z || CalendarView.this.a.G0.equals(CalendarView.this.a.F0)) {
                    CalendarView.this.a.F0 = calendar;
                }
                int year = (((calendar.getYear() - CalendarView.this.a.getMinYear()) * 12) + CalendarView.this.a.G0.getMonth()) - CalendarView.this.a.getMinYearMonth();
                CalendarView.this.c.updateSingleSelect();
                CalendarView.this.b.setCurrentItem(year, false);
                CalendarView.this.b.updateSelected();
                if (CalendarView.this.f != null) {
                    if (CalendarView.this.a.getSelectMode() == 0 || z || CalendarView.this.a.G0.equals(CalendarView.this.a.F0)) {
                        CalendarView.this.f.onDateSelected(calendar, CalendarView.this.a.getWeekStart(), z);
                    }
                }
            }
        };
        if (this.a.getSelectMode() != 0) {
            this.a.F0 = new Calendar();
        } else if (isInRange(this.a.getCurrentDay())) {
            CalendarViewDelegate calendarViewDelegate = this.a;
            calendarViewDelegate.F0 = calendarViewDelegate.createCurrentDate();
        } else {
            CalendarViewDelegate calendarViewDelegate2 = this.a;
            calendarViewDelegate2.F0 = calendarViewDelegate2.getMinRangeCalendar();
        }
        CalendarViewDelegate calendarViewDelegate3 = this.a;
        Calendar calendar = calendarViewDelegate3.F0;
        calendarViewDelegate3.G0 = calendar;
        this.f.onDateSelected(calendar, calendarViewDelegate3.getWeekStart(), false);
        this.b.setup(this.a);
        this.b.setCurrentItem(this.a.r0);
        this.e.setOnMonthSelectedListener(new YearRecyclerView.OnMonthSelectedListener() { // from class: com.haibin.calendarview.CalendarView.3
            @Override // com.haibin.calendarview.YearRecyclerView.OnMonthSelectedListener
            public void onMonthSelected(int i, int i2) {
                CalendarView.this.closeSelectLayout((((i - CalendarView.this.a.getMinYear()) * 12) + i2) - CalendarView.this.a.getMinYearMonth());
                CalendarView.this.a.a0 = false;
            }
        });
        this.e.setup(this.a);
        this.c.updateSelected(this.a.createCurrentDate(), false);
    }

    private void setShowMode(int i) {
        if ((i == 0 || i == 1 || i == 2) && this.a.getMonthViewShowMode() != i) {
            this.a.setMonthViewShowMode(i);
            this.c.updateShowMode();
            this.b.updateShowMode();
            this.c.notifyDataSetChanged();
        }
    }

    private void setWeekStart(int i) {
        if ((i == 1 || i == 2 || i == 7) && i != this.a.getWeekStart()) {
            this.a.setWeekStart(i);
            this.f.onWeekStartChange(i);
            this.f.onDateSelected(this.a.F0, i, false);
            this.c.updateWeekStart();
            this.b.updateWeekStart();
            this.e.updateWeekStart();
        }
    }

    private void showSelectLayout(final int i) {
        CalendarLayout calendarLayout = this.g;
        if (calendarLayout != null && calendarLayout.i != null && !calendarLayout.isExpand()) {
            this.g.expand();
        }
        this.c.setVisibility(8);
        this.a.a0 = true;
        CalendarLayout calendarLayout2 = this.g;
        if (calendarLayout2 != null) {
            calendarLayout2.hideContentView();
        }
        this.f.animate().translationY(-this.f.getHeight()).setInterpolator(new LinearInterpolator()).setDuration(260L).setListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarView.this.f.setVisibility(8);
                CalendarView.this.e.setVisibility(0);
                CalendarView.this.e.scrollToYear(i, false);
                CalendarLayout calendarLayout3 = CalendarView.this.g;
                if (calendarLayout3 == null || calendarLayout3.i == null) {
                    return;
                }
                calendarLayout3.expand();
            }
        });
        this.b.animate().scaleX(0.0f).scaleY(0.0f).setDuration(260L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarView.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (CalendarView.this.a.E0 != null) {
                    CalendarView.this.a.E0.onYearViewChange(false);
                }
            }
        });
    }

    public final void addSchemeDate(Calendar calendar) {
        if (calendar == null || !calendar.isAvailable()) {
            return;
        }
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate.s0 == null) {
            calendarViewDelegate.s0 = new HashMap();
        }
        this.a.s0.remove(calendar.toString());
        this.a.s0.put(calendar.toString(), calendar);
        this.a.updateSelectCalendarScheme();
        this.e.update();
        this.b.updateScheme();
        this.c.updateScheme();
    }

    public final void clearMultiSelect() {
        this.a.H0.clear();
        this.b.clearMultiSelect();
        this.c.clearMultiSelect();
    }

    public final void clearSchemeDate() {
        CalendarViewDelegate calendarViewDelegate = this.a;
        calendarViewDelegate.s0 = null;
        calendarViewDelegate.clearSelectedScheme();
        this.e.update();
        this.b.updateScheme();
        this.c.updateScheme();
    }

    public final void clearSelectRange() {
        this.a.clearSelectRange();
        this.b.clearSelectRange();
        this.c.clearSelectRange();
    }

    public final void clearSingleSelect() {
        this.a.F0 = new Calendar();
        this.b.clearSingleSelect();
        this.c.clearSingleSelect();
    }

    public void closeYearSelectLayout() {
        if (this.e.getVisibility() == 8) {
            return;
        }
        closeSelectLayout((((this.a.F0.getYear() - this.a.getMinYear()) * 12) + this.a.F0.getMonth()) - this.a.getMinYearMonth());
        this.a.a0 = false;
    }

    public int getCurDay() {
        return this.a.getCurrentDay().getDay();
    }

    public int getCurMonth() {
        return this.a.getCurrentDay().getMonth();
    }

    public int getCurYear() {
        return this.a.getCurrentDay().getYear();
    }

    public List<Calendar> getCurrentMonthCalendars() {
        return this.b.getCurrentMonthCalendars();
    }

    public List<Calendar> getCurrentWeekCalendars() {
        return this.c.getCurrentWeekCalendars();
    }

    public final int getMaxMultiSelectSize() {
        return this.a.getMaxMultiSelectSize();
    }

    public Calendar getMaxRangeCalendar() {
        return this.a.getMaxRangeCalendar();
    }

    public final int getMaxSelectRange() {
        return this.a.getMaxSelectRange();
    }

    public Calendar getMinRangeCalendar() {
        return this.a.getMinRangeCalendar();
    }

    public final int getMinSelectRange() {
        return this.a.getMinSelectRange();
    }

    public MonthViewPager getMonthViewPager() {
        return this.b;
    }

    public final List<Calendar> getMultiSelectCalendars() {
        ArrayList arrayList = new ArrayList();
        if (this.a.H0.size() == 0) {
            return arrayList;
        }
        arrayList.addAll(this.a.H0.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public final List<Calendar> getSelectCalendarRange() {
        return this.a.getSelectCalendarRange();
    }

    public Calendar getSelectedCalendar() {
        return this.a.F0;
    }

    public WeekViewPager getWeekViewPager() {
        return this.c;
    }

    public final boolean isInRange(Calendar calendar) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        return calendarViewDelegate != null && CalendarUtil.isCalendarInRange(calendar, calendarViewDelegate);
    }

    public boolean isSingleSelectMode() {
        return this.a.getSelectMode() == 1;
    }

    public boolean isYearSelectLayoutVisible() {
        return this.e.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() == null || !(getParent() instanceof CalendarLayout)) {
            return;
        }
        CalendarLayout calendarLayout = (CalendarLayout) getParent();
        this.g = calendarLayout;
        this.b.s0 = calendarLayout;
        this.c.p0 = calendarLayout;
        calendarLayout.d = this.f;
        calendarLayout.setup(this.a);
        this.g.initStatus();
    }

    public final boolean onCalendarIntercept(Calendar calendar) {
        OnCalendarInterceptListener onCalendarInterceptListener = this.a.u0;
        return onCalendarInterceptListener != null && onCalendarInterceptListener.onCalendarIntercept(calendar);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null || !calendarViewDelegate.isFullScreenCalendar()) {
            super.onMeasure(i, i2);
        } else {
            setCalendarItemHeight((size - this.a.getWeekBarHeight()) / 6);
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        this.a.F0 = (Calendar) bundle.getSerializable("selected_calendar");
        this.a.G0 = (Calendar) bundle.getSerializable("index_calendar");
        CalendarViewDelegate calendarViewDelegate = this.a;
        OnCalendarSelectListener onCalendarSelectListener = calendarViewDelegate.v0;
        if (onCalendarSelectListener != null) {
            onCalendarSelectListener.onCalendarSelect(calendarViewDelegate.F0, false);
        }
        Calendar calendar = this.a.G0;
        if (calendar != null) {
            scrollToCalendar(calendar.getYear(), this.a.G0.getMonth(), this.a.G0.getDay());
        }
        update();
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        if (this.a == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", this.a.F0);
        bundle.putSerializable("index_calendar", this.a.G0);
        return bundle;
    }

    public final void putMultiSelect(Calendar... calendarArr) {
        if (calendarArr == null || calendarArr.length == 0) {
            return;
        }
        for (Calendar calendar : calendarArr) {
            if (calendar != null && !this.a.H0.containsKey(calendar.toString())) {
                this.a.H0.put(calendar.toString(), calendar);
            }
        }
        update();
    }

    public final void removeMultiSelect(Calendar... calendarArr) {
        if (calendarArr == null || calendarArr.length == 0) {
            return;
        }
        for (Calendar calendar : calendarArr) {
            if (calendar != null && this.a.H0.containsKey(calendar.toString())) {
                this.a.H0.remove(calendar.toString());
            }
        }
        update();
    }

    public final void removeSchemeDate(Calendar calendar) {
        Map map;
        if (calendar == null || (map = this.a.s0) == null || map.size() == 0) {
            return;
        }
        this.a.s0.remove(calendar.toString());
        if (this.a.F0.equals(calendar)) {
            this.a.clearSelectedScheme();
        }
        this.e.update();
        this.b.updateScheme();
        this.c.updateScheme();
    }

    public void scrollToCalendar(int i, int i2, int i3) {
        scrollToCalendar(i, i2, i3, false, true);
    }

    public void scrollToCurrent() {
        scrollToCurrent(false);
    }

    public void scrollToNext() {
        scrollToNext(false);
    }

    public void scrollToPre() {
        scrollToPre(false);
    }

    public void scrollToSelectCalendar() {
        if (this.a.F0.isAvailable()) {
            scrollToCalendar(this.a.F0.getYear(), this.a.F0.getMonth(), this.a.F0.getDay(), false, true);
        }
    }

    public void scrollToYear(int i) {
        scrollToYear(i, false);
    }

    public void setAllMode() {
        setShowMode(0);
    }

    public void setBackground(int i, int i2, int i3) {
        this.f.setBackgroundColor(i2);
        this.e.setBackgroundColor(i);
        this.d.setBackgroundColor(i3);
    }

    public final void setCalendarItemHeight(int i) {
        if (this.a.getCalendarItemHeight() == i) {
            return;
        }
        this.a.setCalendarItemHeight(i);
        this.b.updateItemHeight();
        this.c.updateItemHeight();
        CalendarLayout calendarLayout = this.g;
        if (calendarLayout == null) {
            return;
        }
        calendarLayout.updateCalendarItemHeight();
    }

    public void setCalendarPadding(int i) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null) {
            return;
        }
        calendarViewDelegate.setCalendarPadding(i);
        update();
    }

    public void setCalendarPaddingLeft(int i) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null) {
            return;
        }
        calendarViewDelegate.setCalendarPaddingLeft(i);
        update();
    }

    public void setCalendarPaddingRight(int i) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null) {
            return;
        }
        calendarViewDelegate.setCalendarPaddingRight(i);
        update();
    }

    public final void setDefaultMonthViewSelectDay() {
        this.a.setDefaultCalendarSelectDay(0);
    }

    public void setFixMode() {
        setShowMode(2);
    }

    public final void setLastMonthViewSelectDay() {
        this.a.setDefaultCalendarSelectDay(1);
    }

    public final void setLastMonthViewSelectDayIgnoreCurrent() {
        this.a.setDefaultCalendarSelectDay(2);
    }

    public final void setMaxMultiSelectSize(int i) {
        this.a.setMaxMultiSelectSize(i);
    }

    public final void setMonthView(Class<?> cls) {
        if (cls == null || this.a.getMonthViewClass().equals(cls)) {
            return;
        }
        this.a.setMonthViewClass(cls);
        this.b.updateMonthViewClass();
    }

    public final void setMonthViewScrollable(boolean z) {
        this.a.setMonthViewScrollable(z);
    }

    public final void setOnCalendarInterceptListener(OnCalendarInterceptListener onCalendarInterceptListener) {
        if (onCalendarInterceptListener == null) {
            this.a.u0 = null;
        }
        if (onCalendarInterceptListener == null || this.a.getSelectMode() == 0) {
            return;
        }
        CalendarViewDelegate calendarViewDelegate = this.a;
        calendarViewDelegate.u0 = onCalendarInterceptListener;
        if (onCalendarInterceptListener.onCalendarIntercept(calendarViewDelegate.F0)) {
            this.a.F0 = new Calendar();
        }
    }

    public void setOnCalendarLongClickListener(OnCalendarLongClickListener onCalendarLongClickListener) {
        this.a.y0 = onCalendarLongClickListener;
    }

    public final void setOnCalendarMultiSelectListener(OnCalendarMultiSelectListener onCalendarMultiSelectListener) {
        this.a.x0 = onCalendarMultiSelectListener;
    }

    public final void setOnCalendarRangeSelectListener(OnCalendarRangeSelectListener onCalendarRangeSelectListener) {
        this.a.w0 = onCalendarRangeSelectListener;
    }

    public void setOnCalendarSelectListener(OnCalendarSelectListener onCalendarSelectListener) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        calendarViewDelegate.v0 = onCalendarSelectListener;
        if (onCalendarSelectListener != null && calendarViewDelegate.getSelectMode() == 0 && isInRange(this.a.F0)) {
            this.a.updateSelectCalendarScheme();
        }
    }

    public final void setOnClickCalendarPaddingListener(OnClickCalendarPaddingListener onClickCalendarPaddingListener) {
        if (onClickCalendarPaddingListener == null) {
            this.a.t0 = null;
        }
        if (onClickCalendarPaddingListener == null) {
            return;
        }
        this.a.t0 = onClickCalendarPaddingListener;
    }

    public void setOnMonthChangeListener(OnMonthChangeListener onMonthChangeListener) {
        this.a.B0 = onMonthChangeListener;
    }

    public void setOnViewChangeListener(OnViewChangeListener onViewChangeListener) {
        this.a.D0 = onViewChangeListener;
    }

    public void setOnWeekChangeListener(OnWeekChangeListener onWeekChangeListener) {
        this.a.C0 = onWeekChangeListener;
    }

    public void setOnYearChangeListener(OnYearChangeListener onYearChangeListener) {
        this.a.A0 = onYearChangeListener;
    }

    public void setOnYearViewChangeListener(OnYearViewChangeListener onYearViewChangeListener) {
        this.a.E0 = onYearViewChangeListener;
    }

    public void setOnlyCurrentMode() {
        setShowMode(1);
    }

    public void setRange(int i, int i2, int i3, int i4, int i5, int i6) {
        if (CalendarUtil.compareTo(i, i2, i3, i4, i5, i6) > 0) {
            return;
        }
        this.a.setRange(i, i2, i3, i4, i5, i6);
        this.c.notifyDataSetChanged();
        this.e.notifyDataSetChanged();
        this.b.notifyDataSetChanged();
        if (!isInRange(this.a.F0)) {
            CalendarViewDelegate calendarViewDelegate = this.a;
            calendarViewDelegate.F0 = calendarViewDelegate.getMinRangeCalendar();
            this.a.updateSelectCalendarScheme();
            CalendarViewDelegate calendarViewDelegate2 = this.a;
            calendarViewDelegate2.G0 = calendarViewDelegate2.F0;
        }
        this.c.updateRange();
        this.b.updateRange();
        this.e.updateRange();
    }

    public void setSchemeColor(int i, int i2, int i3) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null || this.b == null || this.c == null) {
            return;
        }
        calendarViewDelegate.setSchemeColor(i, i2, i3);
        this.b.updateStyle();
        this.c.updateStyle();
    }

    public final void setSchemeDate(Map<String, Calendar> map) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        calendarViewDelegate.s0 = map;
        calendarViewDelegate.updateSelectCalendarScheme();
        this.e.update();
        this.b.updateScheme();
        this.c.updateScheme();
    }

    public final void setSelectCalendarRange(int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.a.getSelectMode() != 2) {
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i);
        calendar.setMonth(i2);
        calendar.setDay(i3);
        Calendar calendar2 = new Calendar();
        calendar2.setYear(i4);
        calendar2.setMonth(i5);
        calendar2.setDay(i6);
        setSelectCalendarRange(calendar, calendar2);
    }

    public final void setSelectDefaultMode() {
        if (this.a.getSelectMode() == 0) {
            return;
        }
        CalendarViewDelegate calendarViewDelegate = this.a;
        calendarViewDelegate.F0 = calendarViewDelegate.G0;
        calendarViewDelegate.setSelectMode(0);
        WeekBar weekBar = this.f;
        CalendarViewDelegate calendarViewDelegate2 = this.a;
        weekBar.onDateSelected(calendarViewDelegate2.F0, calendarViewDelegate2.getWeekStart(), false);
        this.b.updateDefaultSelect();
        this.c.updateDefaultSelect();
    }

    public final void setSelectEndCalendar(int i, int i2, int i3) {
        if (this.a.getSelectMode() == 2 && this.a.J0 != null) {
            Calendar calendar = new Calendar();
            calendar.setYear(i);
            calendar.setMonth(i2);
            calendar.setDay(i3);
            setSelectEndCalendar(calendar);
        }
    }

    public void setSelectMultiMode() {
        if (this.a.getSelectMode() == 3) {
            return;
        }
        this.a.setSelectMode(3);
        clearMultiSelect();
    }

    public final void setSelectRange(int i, int i2) {
        if (i > i2) {
            return;
        }
        this.a.setSelectRange(i, i2);
    }

    public void setSelectRangeMode() {
        if (this.a.getSelectMode() == 2) {
            return;
        }
        this.a.setSelectMode(2);
        clearSelectRange();
    }

    public void setSelectSingleMode() {
        if (this.a.getSelectMode() == 1) {
            return;
        }
        this.a.setSelectMode(1);
        this.c.updateSelected();
        this.b.updateSelected();
    }

    public final void setSelectStartCalendar(int i, int i2, int i3) {
        if (this.a.getSelectMode() != 2) {
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i);
        calendar.setMonth(i2);
        calendar.setDay(i3);
        setSelectStartCalendar(calendar);
    }

    public void setSelectedColor(int i, int i2, int i3) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null || this.b == null || this.c == null) {
            return;
        }
        calendarViewDelegate.setSelectColor(i, i2, i3);
        this.b.updateStyle();
        this.c.updateStyle();
    }

    public void setTextColor(int i, int i2, int i3, int i4, int i5) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null || this.b == null || this.c == null) {
            return;
        }
        calendarViewDelegate.setTextColor(i, i2, i3, i4, i5);
        this.b.updateStyle();
        this.c.updateStyle();
    }

    public void setThemeColor(int i, int i2) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null || this.b == null || this.c == null) {
            return;
        }
        calendarViewDelegate.setThemeColor(i, i2);
        this.b.updateStyle();
        this.c.updateStyle();
    }

    public void setWeeColor(int i, int i2) {
        WeekBar weekBar = this.f;
        if (weekBar == null) {
            return;
        }
        weekBar.setBackgroundColor(i);
        this.f.setTextColor(i2);
    }

    public final void setWeekBar(Class<?> cls) {
        if (cls == null || this.a.getWeekBarClass().equals(cls)) {
            return;
        }
        this.a.setWeekBarClass(cls);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frameContent);
        frameLayout.removeView(this.f);
        try {
            this.f = (WeekBar) cls.getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
        frameLayout.addView(this.f, 2);
        this.f.setup(this.a);
        this.f.onWeekStartChange(this.a.getWeekStart());
        MonthViewPager monthViewPager = this.b;
        WeekBar weekBar = this.f;
        monthViewPager.u0 = weekBar;
        CalendarViewDelegate calendarViewDelegate = this.a;
        weekBar.onDateSelected(calendarViewDelegate.F0, calendarViewDelegate.getWeekStart(), false);
    }

    public void setWeekStarWithMon() {
        setWeekStart(2);
    }

    public void setWeekStarWithSat() {
        setWeekStart(7);
    }

    public void setWeekStarWithSun() {
        setWeekStart(1);
    }

    public final void setWeekView(Class<?> cls) {
        if (cls == null || this.a.getWeekBarClass().equals(cls)) {
            return;
        }
        this.a.setWeekViewClass(cls);
        this.c.updateWeekViewClass();
    }

    public final void setWeekViewScrollable(boolean z) {
        this.a.setWeekViewScrollable(z);
    }

    public final void setYearViewScrollable(boolean z) {
        this.a.setYearViewScrollable(z);
    }

    public void setYearViewTextColor(int i, int i2, int i3) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate == null || this.e == null) {
            return;
        }
        calendarViewDelegate.setYearViewTextColor(i, i2, i3);
        this.e.updateStyle();
    }

    public void showYearSelectLayout(int i) {
        showSelectLayout(i);
    }

    public final void update() {
        this.f.onWeekStartChange(this.a.getWeekStart());
        this.e.update();
        this.b.updateScheme();
        this.c.updateScheme();
    }

    public final void updateCurrentDate() {
        if (this.a == null || this.b == null || this.c == null) {
            return;
        }
        if (getCurDay() == java.util.Calendar.getInstance().get(5)) {
            return;
        }
        this.a.updateCurrentDay();
        this.b.updateCurrentDate();
        this.c.updateCurrentDate();
    }

    public void updateWeekBar() {
        this.f.onWeekStartChange(this.a.getWeekStart());
    }

    public CalendarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new CalendarViewDelegate(context, attributeSet);
        init(context);
    }

    public void scrollToCalendar(int i, int i2, int i3, boolean z) {
        scrollToCalendar(i, i2, i3, z, true);
    }

    public void scrollToCurrent(boolean z) {
        if (isInRange(this.a.getCurrentDay())) {
            Calendar calendarCreateCurrentDate = this.a.createCurrentDate();
            OnCalendarInterceptListener onCalendarInterceptListener = this.a.u0;
            if (onCalendarInterceptListener != null && onCalendarInterceptListener.onCalendarIntercept(calendarCreateCurrentDate)) {
                this.a.u0.onCalendarInterceptClick(calendarCreateCurrentDate, false);
                return;
            }
            CalendarViewDelegate calendarViewDelegate = this.a;
            calendarViewDelegate.F0 = calendarViewDelegate.createCurrentDate();
            CalendarViewDelegate calendarViewDelegate2 = this.a;
            calendarViewDelegate2.G0 = calendarViewDelegate2.F0;
            calendarViewDelegate2.updateSelectCalendarScheme();
            WeekBar weekBar = this.f;
            CalendarViewDelegate calendarViewDelegate3 = this.a;
            weekBar.onDateSelected(calendarViewDelegate3.F0, calendarViewDelegate3.getWeekStart(), false);
            if (this.b.getVisibility() == 0) {
                this.b.scrollToCurrent(z);
                this.c.updateSelected(this.a.G0, false);
            } else {
                this.c.scrollToCurrent(z);
            }
            this.e.scrollToYear(this.a.getCurrentDay().getYear(), z);
        }
    }

    public void scrollToNext(boolean z) {
        if (isYearSelectLayoutVisible()) {
            YearViewPager yearViewPager = this.e;
            yearViewPager.setCurrentItem(yearViewPager.getCurrentItem() + 1, z);
        } else if (this.c.getVisibility() == 0) {
            WeekViewPager weekViewPager = this.c;
            weekViewPager.setCurrentItem(weekViewPager.getCurrentItem() + 1, z);
        } else {
            MonthViewPager monthViewPager = this.b;
            monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() + 1, z);
        }
    }

    public void scrollToPre(boolean z) {
        if (isYearSelectLayoutVisible()) {
            this.e.setCurrentItem(r0.getCurrentItem() - 1, z);
        } else if (this.c.getVisibility() == 0) {
            this.c.setCurrentItem(r0.getCurrentItem() - 1, z);
        } else {
            this.b.setCurrentItem(r0.getCurrentItem() - 1, z);
        }
    }

    public void scrollToYear(int i, boolean z) {
        if (this.e.getVisibility() != 0) {
            return;
        }
        this.e.scrollToYear(i, z);
    }

    public void setOnCalendarLongClickListener(OnCalendarLongClickListener onCalendarLongClickListener, boolean z) {
        CalendarViewDelegate calendarViewDelegate = this.a;
        calendarViewDelegate.y0 = onCalendarLongClickListener;
        calendarViewDelegate.setPreventLongPressedSelected(z);
    }

    public void scrollToCalendar(int i, int i2, int i3, boolean z, boolean z2) {
        Calendar calendar = new Calendar();
        calendar.setYear(i);
        calendar.setMonth(i2);
        calendar.setDay(i3);
        if (calendar.isAvailable() && isInRange(calendar)) {
            OnCalendarInterceptListener onCalendarInterceptListener = this.a.u0;
            if (onCalendarInterceptListener != null && onCalendarInterceptListener.onCalendarIntercept(calendar)) {
                this.a.u0.onCalendarInterceptClick(calendar, false);
            } else if (this.c.getVisibility() == 0) {
                this.c.scrollToCalendar(i, i2, i3, z, z2);
            } else {
                this.b.scrollToCalendar(i, i2, i3, z, z2);
            }
        }
    }

    public final void setSelectStartCalendar(Calendar calendar) {
        if (this.a.getSelectMode() == 2 && calendar != null) {
            if (!isInRange(calendar)) {
                OnCalendarRangeSelectListener onCalendarRangeSelectListener = this.a.w0;
                if (onCalendarRangeSelectListener != null) {
                    onCalendarRangeSelectListener.onSelectOutOfRange(calendar, true);
                    return;
                }
                return;
            }
            if (onCalendarIntercept(calendar)) {
                OnCalendarInterceptListener onCalendarInterceptListener = this.a.u0;
                if (onCalendarInterceptListener != null) {
                    onCalendarInterceptListener.onCalendarInterceptClick(calendar, false);
                    return;
                }
                return;
            }
            CalendarViewDelegate calendarViewDelegate = this.a;
            calendarViewDelegate.K0 = null;
            calendarViewDelegate.J0 = calendar;
            scrollToCalendar(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    public final void setSelectEndCalendar(Calendar calendar) {
        Calendar calendar2;
        if (this.a.getSelectMode() == 2 && (calendar2 = this.a.J0) != null) {
            setSelectCalendarRange(calendar2, calendar);
        }
    }

    public final void addSchemeDate(Map<String, Calendar> map) {
        if (this.a == null || map == null || map.size() == 0) {
            return;
        }
        CalendarViewDelegate calendarViewDelegate = this.a;
        if (calendarViewDelegate.s0 == null) {
            calendarViewDelegate.s0 = new HashMap();
        }
        this.a.addSchemes(map);
        this.a.updateSelectCalendarScheme();
        this.e.update();
        this.b.updateScheme();
        this.c.updateScheme();
    }

    public final void setSelectCalendarRange(Calendar calendar, Calendar calendar2) {
        if (this.a.getSelectMode() != 2 || calendar == null || calendar2 == null) {
            return;
        }
        if (onCalendarIntercept(calendar)) {
            OnCalendarInterceptListener onCalendarInterceptListener = this.a.u0;
            if (onCalendarInterceptListener != null) {
                onCalendarInterceptListener.onCalendarInterceptClick(calendar, false);
                return;
            }
            return;
        }
        if (onCalendarIntercept(calendar2)) {
            OnCalendarInterceptListener onCalendarInterceptListener2 = this.a.u0;
            if (onCalendarInterceptListener2 != null) {
                onCalendarInterceptListener2.onCalendarInterceptClick(calendar2, false);
                return;
            }
            return;
        }
        int iDiffer = calendar2.differ(calendar);
        if (iDiffer >= 0 && isInRange(calendar) && isInRange(calendar2)) {
            if (this.a.getMinSelectRange() != -1 && this.a.getMinSelectRange() > iDiffer + 1) {
                OnCalendarRangeSelectListener onCalendarRangeSelectListener = this.a.w0;
                if (onCalendarRangeSelectListener != null) {
                    onCalendarRangeSelectListener.onSelectOutOfRange(calendar2, true);
                    return;
                }
                return;
            }
            if (this.a.getMaxSelectRange() != -1 && this.a.getMaxSelectRange() < iDiffer + 1) {
                OnCalendarRangeSelectListener onCalendarRangeSelectListener2 = this.a.w0;
                if (onCalendarRangeSelectListener2 != null) {
                    onCalendarRangeSelectListener2.onSelectOutOfRange(calendar2, false);
                    return;
                }
                return;
            }
            if (this.a.getMinSelectRange() == -1 && iDiffer == 0) {
                CalendarViewDelegate calendarViewDelegate = this.a;
                calendarViewDelegate.J0 = calendar;
                calendarViewDelegate.K0 = null;
                OnCalendarRangeSelectListener onCalendarRangeSelectListener3 = calendarViewDelegate.w0;
                if (onCalendarRangeSelectListener3 != null) {
                    onCalendarRangeSelectListener3.onCalendarRangeSelect(calendar, false);
                }
                scrollToCalendar(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                return;
            }
            CalendarViewDelegate calendarViewDelegate2 = this.a;
            calendarViewDelegate2.J0 = calendar;
            calendarViewDelegate2.K0 = calendar2;
            OnCalendarRangeSelectListener onCalendarRangeSelectListener4 = calendarViewDelegate2.w0;
            if (onCalendarRangeSelectListener4 != null) {
                onCalendarRangeSelectListener4.onCalendarRangeSelect(calendar, false);
                this.a.w0.onCalendarRangeSelect(calendar2, true);
            }
            scrollToCalendar(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }
}
