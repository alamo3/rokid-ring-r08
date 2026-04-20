package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.haibin.calendarview.CalendarView;

/* JADX INFO: loaded from: classes4.dex */
public class CalendarLayout extends LinearLayout {
    public int a;
    public int b;
    public boolean c;
    public WeekBar d;
    public MonthViewPager e;
    public CalendarView f;
    public WeekViewPager g;
    public YearViewPager h;
    public ViewGroup i;
    public int j;
    public int k;
    public int l;
    public int m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public int r;
    public VelocityTracker s;
    public int t;
    public int u;
    public CalendarViewDelegate v;

    public interface CalendarScrollView {
        boolean isScrollToTop();
    }

    public CalendarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = 0;
        this.q = false;
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CalendarLayout);
        this.r = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CalendarLayout_calendar_content_view_id, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarLayout_default_status, 0);
        this.k = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarLayout_calendar_show_mode, 0);
        this.j = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarLayout_gesture_mode, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.s = VelocityTracker.obtain();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        viewConfiguration.getScaledTouchSlop();
        this.t = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private int getCalendarViewHeight() {
        int weekBarHeight;
        int calendarItemHeight;
        if (this.e.getVisibility() == 0) {
            weekBarHeight = this.v.getWeekBarHeight();
            calendarItemHeight = this.e.getHeight();
        } else {
            weekBarHeight = this.v.getWeekBarHeight();
            calendarItemHeight = this.v.getCalendarItemHeight();
        }
        return weekBarHeight + calendarItemHeight;
    }

    private int getPointerIndex(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex == -1) {
            this.a = -1;
        }
        return iFindPointerIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideWeek(boolean z) {
        if (z) {
            onShowMonthView();
        }
        this.g.setVisibility(8);
        this.e.setVisibility(0);
    }

    private void initCalendarPosition(Calendar calendar) {
        updateSelectPosition((CalendarUtil.getMonthViewStartDiff(calendar, this.v.getWeekStart()) + calendar.getDay()) - 1);
    }

    private void onShowMonthView() {
        CalendarViewDelegate calendarViewDelegate;
        CalendarView.OnViewChangeListener onViewChangeListener;
        if (this.e.getVisibility() == 0 || (calendarViewDelegate = this.v) == null || (onViewChangeListener = calendarViewDelegate.D0) == null || !this.c) {
            return;
        }
        onViewChangeListener.onViewChange(true);
    }

    private void onShowWeekView() {
        CalendarViewDelegate calendarViewDelegate;
        CalendarView.OnViewChangeListener onViewChangeListener;
        if (this.g.getVisibility() == 0 || (calendarViewDelegate = this.v) == null || (onViewChangeListener = calendarViewDelegate.D0) == null || this.c) {
            return;
        }
        onViewChangeListener.onViewChange(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showWeek() {
        onShowWeekView();
        WeekViewPager weekViewPager = this.g;
        if (weekViewPager != null && weekViewPager.getAdapter() != null) {
            this.g.getAdapter().notifyDataSetChanged();
            this.g.setVisibility(0);
        }
        this.e.setVisibility(4);
    }

    private void translationViewPager() {
        this.e.setTranslationY(this.m * ((this.i.getTranslationY() * 1.0f) / this.l));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (!this.q && this.j != 2) {
            if (this.h == null || (calendarView = this.f) == null || calendarView.getVisibility() == 8 || (viewGroup = this.i) == null || viewGroup.getVisibility() != 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int i = this.k;
            if (i == 2 || i == 1) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (this.h.getVisibility() == 0 || this.v.a0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            float y = motionEvent.getY();
            if (action != 2 || y - this.o <= 0.0f || this.i.getTranslationY() != (-this.l) || !isScrollTop()) {
                return super.dispatchTouchEvent(motionEvent);
            }
            requestDisallowInterceptTouchEvent(false);
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean expand() {
        return expand(240);
    }

    public void hideCalendarView() {
        CalendarView calendarView = this.f;
        if (calendarView == null) {
            return;
        }
        calendarView.setVisibility(8);
        if (!isExpand()) {
            expand(0);
        }
        requestLayout();
    }

    @SuppressLint({"NewApi"})
    public final void hideContentView() {
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            return;
        }
        viewGroup.animate().translationY(getHeight() - this.e.getHeight()).setDuration(220L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarLayout.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarLayout.this.i.setVisibility(4);
                CalendarLayout.this.i.clearAnimation();
            }
        });
    }

    public final void initStatus() {
        if ((this.b != 1 && this.k != 1) || this.k == 2) {
            if (this.v.D0 == null) {
                return;
            }
            post(new Runnable() { // from class: com.haibin.calendarview.CalendarLayout.8
                @Override // java.lang.Runnable
                public void run() {
                    CalendarLayout.this.v.D0.onViewChange(true);
                }
            });
        } else if (this.i != null) {
            post(new Runnable() { // from class: com.haibin.calendarview.CalendarLayout.7
                @Override // java.lang.Runnable
                public void run() {
                    ViewGroup viewGroup = CalendarLayout.this.i;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -CalendarLayout.this.l);
                    objectAnimatorOfFloat.setDuration(0L);
                    objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.haibin.calendarview.CalendarLayout.7.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.l;
                            CalendarLayout.this.e.setTranslationY(r0.m * fFloatValue);
                            CalendarLayout.this.q = true;
                        }
                    });
                    objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarLayout.7.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            CalendarLayout.this.q = false;
                            CalendarLayout.this.c = true;
                            CalendarLayout.this.showWeek();
                            if (CalendarLayout.this.v == null || CalendarLayout.this.v.D0 == null) {
                                return;
                            }
                            CalendarLayout.this.v.D0.onViewChange(false);
                        }
                    });
                    objectAnimatorOfFloat.start();
                }
            });
        } else {
            this.g.setVisibility(0);
            this.e.setVisibility(8);
        }
    }

    public final boolean isExpand() {
        return this.e.getVisibility() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isScrollTop() {
        ViewGroup viewGroup = this.i;
        if (viewGroup instanceof CalendarScrollView) {
            return ((CalendarScrollView) viewGroup).isScrollToTop();
        }
        if (viewGroup instanceof RecyclerView) {
            return ((RecyclerView) viewGroup).computeVerticalScrollOffset() == 0;
        }
        if (!(viewGroup instanceof AbsListView)) {
            return viewGroup.getScrollY() == 0;
        }
        AbsListView absListView = (AbsListView) viewGroup;
        if (absListView.getFirstVisiblePosition() == 0) {
            return absListView.getChildAt(0).getTop() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.e = (MonthViewPager) findViewById(R.id.vp_month);
        this.g = (WeekViewPager) findViewById(R.id.vp_week);
        if (getChildCount() > 0) {
            this.f = (CalendarView) getChildAt(0);
        }
        this.i = (ViewGroup) findViewById(this.r);
        this.h = (YearViewPager) findViewById(R.id.selectLayout);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.q) {
            return true;
        }
        if (this.j == 2) {
            return false;
        }
        if (this.h == null || (calendarView = this.f) == null || calendarView.getVisibility() == 8 || (viewGroup = this.i) == null || viewGroup.getVisibility() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int i = this.k;
        if (i == 2 || i == 1) {
            return false;
        }
        if (this.h.getVisibility() == 0 || this.v.a0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        float x = motionEvent.getX();
        if (action == 0) {
            this.a = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.n = y;
            this.o = y;
            this.p = x;
        } else if (action == 2) {
            float f = y - this.o;
            float f2 = x - this.p;
            if (f < 0.0f && this.i.getTranslationY() == (-this.l)) {
                return false;
            }
            if (f > 0.0f && this.i.getTranslationY() == (-this.l) && y >= this.v.getCalendarItemHeight() + this.v.getWeekBarHeight() && !isScrollTop()) {
                return false;
            }
            if (f > 0.0f && this.i.getTranslationY() == 0.0f && y >= CalendarUtil.dipToPx(getContext(), 98.0f)) {
                return false;
            }
            if (Math.abs(f) > Math.abs(f2) && ((f > 0.0f && this.i.getTranslationY() <= 0.0f) || (f < 0.0f && this.i.getTranslationY() >= (-this.l)))) {
                this.o = y;
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.i == null || this.f == null) {
            super.onMeasure(i, i2);
            return;
        }
        int year = this.v.G0.getYear();
        int month = this.v.G0.getMonth();
        int iDipToPx = CalendarUtil.dipToPx(getContext(), 1.0f) + this.v.getWeekBarHeight();
        int monthViewHeight = CalendarUtil.getMonthViewHeight(year, month, this.v.getCalendarItemHeight(), this.v.getWeekStart(), this.v.getMonthViewShowMode()) + iDipToPx;
        int size = View.MeasureSpec.getSize(i2);
        if (this.v.isFullScreenCalendar()) {
            super.onMeasure(i, i2);
            this.i.measure(i, View.MeasureSpec.makeMeasureSpec((size - iDipToPx) - this.v.getCalendarItemHeight(), 1073741824));
            ViewGroup viewGroup = this.i;
            viewGroup.layout(viewGroup.getLeft(), this.i.getTop(), this.i.getRight(), this.i.getBottom());
            return;
        }
        if (monthViewHeight >= size && this.e.getHeight() > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(monthViewHeight + iDipToPx + this.v.getWeekBarHeight(), 1073741824);
            size = monthViewHeight;
        } else if (monthViewHeight < size && this.e.getHeight() > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        if (this.k == 2 || this.f.getVisibility() == 8) {
            monthViewHeight = this.f.getVisibility() == 8 ? 0 : this.f.getHeight();
        } else if (this.j != 2 || this.q || !isExpand()) {
            size -= iDipToPx;
            monthViewHeight = this.u;
        }
        int i3 = size - monthViewHeight;
        super.onMeasure(i, i2);
        this.i.measure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
        ViewGroup viewGroup2 = this.i;
        viewGroup2.layout(viewGroup2.getLeft(), this.i.getTop(), this.i.getRight(), this.i.getBottom());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        if (bundle.getBoolean("isExpand")) {
            post(new Runnable() { // from class: com.haibin.calendarview.CalendarLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    CalendarLayout.this.expand(0);
                }
            });
        } else {
            post(new Runnable() { // from class: com.haibin.calendarview.CalendarLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    CalendarLayout.this.shrink(0);
                }
            });
        }
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putBoolean("isExpand", isExpand());
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.haibin.calendarview.CalendarLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setModeBothMonthWeekView() {
        this.k = 0;
        requestLayout();
    }

    public void setModeOnlyMonthView() {
        this.k = 2;
        requestLayout();
    }

    public void setModeOnlyWeekView() {
        this.k = 1;
        requestLayout();
    }

    public final void setup(CalendarViewDelegate calendarViewDelegate) {
        this.v = calendarViewDelegate;
        this.u = calendarViewDelegate.getCalendarItemHeight();
        initCalendarPosition(calendarViewDelegate.F0.isAvailable() ? calendarViewDelegate.F0 : calendarViewDelegate.createCurrentDate());
        updateContentViewTranslateY();
    }

    public void showCalendarView() {
        this.f.setVisibility(0);
        requestLayout();
    }

    @SuppressLint({"NewApi"})
    public final void showContentView() {
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationY(getHeight() - this.e.getHeight());
        this.i.setVisibility(0);
        this.i.animate().translationY(0.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarLayout.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
    }

    public boolean shrink() {
        return shrink(240);
    }

    public final void updateCalendarItemHeight() {
        this.u = this.v.getCalendarItemHeight();
        if (this.i == null) {
            return;
        }
        CalendarViewDelegate calendarViewDelegate = this.v;
        Calendar calendar = calendarViewDelegate.G0;
        updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(calendar, calendarViewDelegate.getWeekStart()));
        if (this.v.getMonthViewShowMode() == 0) {
            this.l = this.u * 5;
        } else {
            this.l = CalendarUtil.getMonthViewHeight(calendar.getYear(), calendar.getMonth(), this.u, this.v.getWeekStart()) - this.u;
        }
        translationViewPager();
        if (this.g.getVisibility() == 0) {
            this.i.setTranslationY(-this.l);
        }
    }

    public void updateContentViewTranslateY() {
        ViewGroup viewGroup;
        CalendarViewDelegate calendarViewDelegate = this.v;
        Calendar calendar = calendarViewDelegate.G0;
        if (calendarViewDelegate.getMonthViewShowMode() == 0) {
            this.l = this.u * 5;
        } else {
            this.l = CalendarUtil.getMonthViewHeight(calendar.getYear(), calendar.getMonth(), this.u, this.v.getWeekStart()) - this.u;
        }
        if (this.g.getVisibility() != 0 || (viewGroup = this.i) == null) {
            return;
        }
        viewGroup.setTranslationY(-this.l);
    }

    public final void updateSelectPosition(int i) {
        this.m = (((i + 7) / 7) - 1) * this.u;
    }

    public final void updateSelectWeek(int i) {
        this.m = (i - 1) * this.u;
    }

    public boolean expand(int i) {
        if (this.q || this.k == 1 || this.i == null) {
            return false;
        }
        if (this.e.getVisibility() != 0) {
            this.g.setVisibility(8);
            onShowMonthView();
            this.c = false;
            this.e.setVisibility(0);
        }
        ViewGroup viewGroup = this.i;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(i);
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.haibin.calendarview.CalendarLayout.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.l;
                CalendarLayout.this.e.setTranslationY(r0.m * fFloatValue);
                CalendarLayout.this.q = true;
            }
        });
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarLayout.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarLayout.this.q = false;
                if (CalendarLayout.this.j == 2) {
                    CalendarLayout.this.requestLayout();
                }
                CalendarLayout.this.hideWeek(true);
                if (CalendarLayout.this.v.D0 != null && CalendarLayout.this.c) {
                    CalendarLayout.this.v.D0.onViewChange(true);
                }
                CalendarLayout.this.c = false;
            }
        });
        objectAnimatorOfFloat.start();
        return true;
    }

    public boolean shrink(int i) {
        ViewGroup viewGroup;
        if (this.j == 2) {
            requestLayout();
        }
        if (this.q || (viewGroup = this.i) == null) {
            return false;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -this.l);
        objectAnimatorOfFloat.setDuration(i);
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.haibin.calendarview.CalendarLayout.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.l;
                CalendarLayout.this.e.setTranslationY(r0.m * fFloatValue);
                CalendarLayout.this.q = true;
            }
        });
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.haibin.calendarview.CalendarLayout.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarLayout.this.q = false;
                CalendarLayout.this.showWeek();
                CalendarLayout.this.c = true;
            }
        });
        objectAnimatorOfFloat.start();
        return true;
    }
}
