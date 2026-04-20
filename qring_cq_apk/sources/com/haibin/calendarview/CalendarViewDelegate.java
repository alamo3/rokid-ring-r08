package com.haibin.calendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.haibin.calendarview.CalendarView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class CalendarViewDelegate {
    public int A;
    public CalendarView.OnYearChangeListener A0;
    public int B;
    public CalendarView.OnMonthChangeListener B0;
    public int C;
    public CalendarView.OnWeekChangeListener C0;
    public int D;
    public CalendarView.OnViewChangeListener D0;
    public int E;
    public CalendarView.OnYearViewChangeListener E0;
    public int F;
    public Calendar F0;
    public int G;
    public Calendar G0;
    public int H;
    public Map H0 = new HashMap();
    public int I;
    public int I0;
    public int J;
    public Calendar J0;
    public int K;
    public Calendar K0;
    public int L;
    public int L0;
    public int M;
    public int M0;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public String S;
    public Class T;
    public String U;
    public Class V;
    public String W;
    public Class X;
    public String Y;
    public Class Z;
    public int a;
    public boolean a0;
    public int b;
    public String b0;
    public int c;
    public int c0;
    public int d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public int f0;
    public int g;
    public int g0;
    public int h;
    public int h0;
    public int i;
    public int i0;
    public int j;
    public int j0;
    public int k;
    public int k0;
    public int l;
    public boolean l0;
    public int m;
    public int m0;
    public int n;
    public Calendar n0;
    public int o;
    public boolean o0;
    public boolean p;
    public boolean p0;
    public int q;
    public boolean q0;
    public int r;
    public int r0;
    public int s;
    public Map s0;
    public int t;
    public CalendarView.OnClickCalendarPaddingListener t0;
    public int u;
    public CalendarView.OnCalendarInterceptListener u0;
    public int v;
    public CalendarView.OnCalendarSelectListener v0;
    public int w;
    public CalendarView.OnCalendarRangeSelectListener w0;
    public int x;
    public CalendarView.OnCalendarMultiSelectListener x0;
    public int y;
    public CalendarView.OnCalendarLongClickListener y0;
    public int z;
    public CalendarView.OnInnerDateSelectedListener z0;

    public CalendarViewDelegate(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CalendarView);
        LunarCalendar.init(context);
        this.x = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_calendar_padding, 0.0f);
        this.y = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_calendar_padding_left, 0.0f);
        this.z = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_calendar_padding_right, 0.0f);
        int i = this.x;
        if (i != 0) {
            this.y = i;
            this.z = i;
        }
        this.h = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_scheme_text_color, -1);
        this.i = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_scheme_lunar_text_color, -1973791);
        this.Q = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_scheme_theme_color, 1355796431);
        this.S = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_month_view);
        this.W = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_year_view);
        this.U = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_week_view);
        this.Y = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_week_bar_view);
        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_week_text_size, CalendarUtil.dipToPx(context, 12.0f));
        this.m0 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_week_bar_height, CalendarUtil.dipToPx(context, 40.0f));
        this.O = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_week_line_margin, CalendarUtil.dipToPx(context, 0.0f));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_scheme_text);
        this.b0 = string;
        if (TextUtils.isEmpty(string)) {
            this.b0 = "记";
        }
        this.o0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_month_view_scrollable, true);
        this.p0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_week_view_scrollable, true);
        this.q0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_year_view_scrollable, true);
        this.a = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_month_view_auto_select_day, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_month_view_show_mode, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_week_start_with, 1);
        this.d = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_select_mode, 0);
        this.I0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_multi_select_size, Integer.MAX_VALUE);
        this.L0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_select_range, -1);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_select_range, -1);
        this.M0 = i2;
        setSelectRange(this.L0, i2);
        this.N = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_week_background, -1);
        this.L = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_week_line_background, 0);
        this.M = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_background, -1);
        this.g = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_week_text_color, -13421773);
        this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_day_text_color, -65536);
        this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_day_lunar_text_color, -65536);
        this.R = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_selected_theme_color, 1355796431);
        this.l = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_selected_text_color, -15658735);
        this.m = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_selected_lunar_text_color, -15658735);
        this.k = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_month_text_color, -15658735);
        this.j = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_other_month_text_color, -1973791);
        this.n = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_month_lunar_text_color, -1973791);
        this.o = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_other_month_lunar_text_color, -1973791);
        this.c0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_year, 1971);
        this.d0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_year, 2055);
        this.e0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_year_month, 1);
        this.f0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_year_month, 12);
        this.g0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_year_day, 1);
        this.h0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_year_day, -1);
        this.i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_day_text_size, CalendarUtil.dipToPx(context, 16.0f));
        this.j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_lunar_text_size, CalendarUtil.dipToPx(context, 10.0f));
        this.k0 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_calendar_height, CalendarUtil.dipToPx(context, 56.0f));
        this.l0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_calendar_match_parent, false);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_month_text_size, CalendarUtil.dipToPx(context, 18.0f));
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_day_text_size, CalendarUtil.dipToPx(context, 7.0f));
        this.F = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_month_text_color, -15658735);
        this.G = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_day_text_color, -15658735);
        this.H = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_scheme_color, this.Q);
        this.K = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_week_text_color, -13421773);
        this.J = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_current_day_text_color, this.e);
        this.I = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_select_text_color, -13421773);
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_week_text_size, CalendarUtil.dipToPx(context, 8.0f));
        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_month_height, CalendarUtil.dipToPx(context, 32.0f));
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_week_height, CalendarUtil.dipToPx(context, 0.0f));
        this.q = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_padding, CalendarUtil.dipToPx(context, 12.0f));
        this.r = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_padding_left, CalendarUtil.dipToPx(context, 12.0f));
        this.s = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_padding_right, CalendarUtil.dipToPx(context, 12.0f));
        int i3 = this.q;
        if (i3 != 0) {
            this.r = i3;
            this.s = i3;
        }
        this.v = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_month_padding_top, CalendarUtil.dipToPx(context, 4.0f));
        this.w = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_month_padding_bottom, CalendarUtil.dipToPx(context, 4.0f));
        this.t = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_month_padding_left, CalendarUtil.dipToPx(context, 4.0f));
        this.u = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_month_padding_right, CalendarUtil.dipToPx(context, 4.0f));
        if (this.c0 <= 1900) {
            this.c0 = 1900;
        }
        if (this.d0 >= 2099) {
            this.d0 = 2099;
        }
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    private void init() {
        Class cls;
        Class cls2;
        this.n0 = new Calendar();
        Date date = new Date();
        this.n0.setYear(CalendarUtil.getDate("yyyy", date));
        this.n0.setMonth(CalendarUtil.getDate("MM", date));
        this.n0.setDay(CalendarUtil.getDate("dd", date));
        this.n0.setCurrentDay(true);
        LunarCalendar.setupLunarCalendar(this.n0);
        setRange(this.c0, this.e0, this.d0, this.f0);
        try {
            if (TextUtils.isEmpty(this.Y)) {
                cls2 = WeekBar.class;
                this.Z = cls2;
            } else {
                cls2 = Class.forName(this.Y);
            }
            this.Z = cls2;
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (TextUtils.isEmpty(this.W)) {
                cls = DefaultYearView.class;
                this.X = cls;
            } else {
                cls = Class.forName(this.W);
            }
            this.X = cls;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            this.T = TextUtils.isEmpty(this.S) ? DefaultMonthView.class : Class.forName(this.S);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            this.V = TextUtils.isEmpty(this.U) ? DefaultWeekView.class : Class.forName(this.U);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private void setRange(int i, int i2, int i3, int i4) {
        this.c0 = i;
        this.e0 = i2;
        this.d0 = i3;
        this.f0 = i4;
        if (i3 < this.n0.getYear()) {
            this.d0 = this.n0.getYear();
        }
        if (this.h0 == -1) {
            this.h0 = CalendarUtil.getMonthDaysCount(this.d0, this.f0);
        }
        this.r0 = (((this.n0.getYear() - this.c0) * 12) + this.n0.getMonth()) - this.e0;
    }

    public final void addSchemes(Map<String, Calendar> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = new HashMap();
        }
        for (String str : map.keySet()) {
            this.s0.remove(str);
            Calendar calendar = map.get(str);
            if (calendar != null) {
                this.s0.put(str, calendar);
            }
        }
    }

    public final void addSchemesFromMap(List<Calendar> list) {
        Map map = this.s0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : list) {
            if (this.s0.containsKey(calendar.toString())) {
                Calendar calendar2 = (Calendar) this.s0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? getSchemeText() : calendar2.getScheme());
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

    public final void clearSelectRange() {
        this.J0 = null;
        this.K0 = null;
    }

    public void clearSelectedScheme() {
        this.F0.clearScheme();
    }

    public Calendar createCurrentDate() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.n0.getYear());
        calendar.setWeek(this.n0.getWeek());
        calendar.setMonth(this.n0.getMonth());
        calendar.setDay(this.n0.getDay());
        calendar.setCurrentDay(true);
        LunarCalendar.setupLunarCalendar(calendar);
        return calendar;
    }

    public int getCalendarItemHeight() {
        return this.k0;
    }

    public int getCalendarPadding() {
        return this.x;
    }

    public int getCalendarPaddingLeft() {
        return this.y;
    }

    public int getCalendarPaddingRight() {
        return this.z;
    }

    public int getCurDayLunarTextColor() {
        return this.f;
    }

    public int getCurDayTextColor() {
        return this.e;
    }

    public Calendar getCurrentDay() {
        return this.n0;
    }

    public int getCurrentMonthLunarTextColor() {
        return this.n;
    }

    public int getCurrentMonthTextColor() {
        return this.k;
    }

    public int getDayTextSize() {
        return this.i0;
    }

    public int getDefaultCalendarSelectDay() {
        return this.a;
    }

    public int getLunarTextSize() {
        return this.j0;
    }

    public int getMaxMultiSelectSize() {
        return this.I0;
    }

    public final Calendar getMaxRangeCalendar() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.d0);
        calendar.setMonth(this.f0);
        calendar.setDay(this.h0);
        calendar.setCurrentDay(calendar.equals(this.n0));
        LunarCalendar.setupLunarCalendar(calendar);
        return calendar;
    }

    public int getMaxSelectRange() {
        return this.M0;
    }

    public int getMaxYear() {
        return this.d0;
    }

    public int getMaxYearDay() {
        return this.h0;
    }

    public int getMaxYearMonth() {
        return this.f0;
    }

    public final Calendar getMinRangeCalendar() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.c0);
        calendar.setMonth(this.e0);
        calendar.setDay(this.g0);
        calendar.setCurrentDay(calendar.equals(this.n0));
        LunarCalendar.setupLunarCalendar(calendar);
        return calendar;
    }

    public int getMinSelectRange() {
        return this.L0;
    }

    public int getMinYear() {
        return this.c0;
    }

    public int getMinYearDay() {
        return this.g0;
    }

    public int getMinYearMonth() {
        return this.e0;
    }

    public Class<?> getMonthViewClass() {
        return this.T;
    }

    public int getMonthViewShowMode() {
        return this.c;
    }

    public int getOtherMonthLunarTextColor() {
        return this.o;
    }

    public int getOtherMonthTextColor() {
        return this.j;
    }

    public int getSchemeLunarTextColor() {
        return this.i;
    }

    public String getSchemeText() {
        return this.b0;
    }

    public int getSchemeTextColor() {
        return this.h;
    }

    public int getSchemeThemeColor() {
        return this.Q;
    }

    public final List<Calendar> getSelectCalendarRange() {
        if (this.d != 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.J0 != null && this.K0 != null) {
            java.util.Calendar calendar = java.util.Calendar.getInstance();
            calendar.set(this.J0.getYear(), this.J0.getMonth() - 1, this.J0.getDay());
            calendar.set(this.K0.getYear(), this.K0.getMonth() - 1, this.K0.getDay());
            long timeInMillis = calendar.getTimeInMillis();
            for (long timeInMillis2 = calendar.getTimeInMillis(); timeInMillis2 <= timeInMillis; timeInMillis2 += 86400000) {
                calendar.setTimeInMillis(timeInMillis2);
                Calendar calendar2 = new Calendar();
                calendar2.setYear(calendar.get(1));
                calendar2.setMonth(calendar.get(2) + 1);
                calendar2.setDay(calendar.get(5));
                LunarCalendar.setupLunarCalendar(calendar2);
                updateCalendarScheme(calendar2);
                CalendarView.OnCalendarInterceptListener onCalendarInterceptListener = this.u0;
                if (onCalendarInterceptListener == null || !onCalendarInterceptListener.onCalendarIntercept(calendar2)) {
                    arrayList.add(calendar2);
                }
            }
            addSchemesFromMap(arrayList);
        }
        return arrayList;
    }

    public int getSelectMode() {
        return this.d;
    }

    public int getSelectedLunarTextColor() {
        return this.m;
    }

    public int getSelectedTextColor() {
        return this.l;
    }

    public int getSelectedThemeColor() {
        return this.R;
    }

    public int getWeekBackground() {
        return this.N;
    }

    public Class<?> getWeekBarClass() {
        return this.Z;
    }

    public int getWeekBarHeight() {
        return this.m0;
    }

    public int getWeekLineBackground() {
        return this.L;
    }

    public int getWeekLineMargin() {
        return this.O;
    }

    public int getWeekStart() {
        return this.b;
    }

    public int getWeekTextColor() {
        return this.g;
    }

    public int getWeekTextSize() {
        return this.P;
    }

    public Class<?> getWeekViewClass() {
        return this.V;
    }

    public int getYearViewBackground() {
        return this.M;
    }

    public Class<?> getYearViewClass() {
        return this.X;
    }

    public String getYearViewClassPath() {
        return this.W;
    }

    public int getYearViewCurDayTextColor() {
        return this.J;
    }

    public int getYearViewDayTextColor() {
        return this.G;
    }

    public int getYearViewDayTextSize() {
        return this.B;
    }

    public int getYearViewMonthHeight() {
        return this.D;
    }

    public int getYearViewMonthPaddingBottom() {
        return this.w;
    }

    public int getYearViewMonthPaddingLeft() {
        return this.t;
    }

    public int getYearViewMonthPaddingRight() {
        return this.u;
    }

    public int getYearViewMonthPaddingTop() {
        return this.v;
    }

    public int getYearViewMonthTextColor() {
        return this.F;
    }

    public int getYearViewMonthTextSize() {
        return this.A;
    }

    public int getYearViewPadding() {
        return this.q;
    }

    public int getYearViewPaddingLeft() {
        return this.r;
    }

    public int getYearViewPaddingRight() {
        return this.s;
    }

    public int getYearViewSchemeTextColor() {
        return this.H;
    }

    public int getYearViewSelectTextColor() {
        return this.I;
    }

    public int getYearViewWeekHeight() {
        return this.E;
    }

    public int getYearViewWeekTextColor() {
        return this.K;
    }

    public int getYearViewWeekTextSize() {
        return this.C;
    }

    public boolean isFullScreenCalendar() {
        return this.l0;
    }

    public boolean isMonthViewScrollable() {
        return this.o0;
    }

    public boolean isPreventLongPressedSelected() {
        return this.p;
    }

    public boolean isWeekViewScrollable() {
        return this.p0;
    }

    public boolean isYearViewScrollable() {
        return this.q0;
    }

    public void setCalendarItemHeight(int i) {
        this.k0 = i;
    }

    public void setCalendarPadding(int i) {
        this.x = i;
        this.y = i;
        this.z = i;
    }

    public void setCalendarPaddingLeft(int i) {
        this.y = i;
    }

    public void setCalendarPaddingRight(int i) {
        this.z = i;
    }

    public void setDefaultCalendarSelectDay(int i) {
        this.a = i;
    }

    public void setMaxMultiSelectSize(int i) {
        this.I0 = i;
    }

    public void setMonthViewClass(Class<?> cls) {
        this.T = cls;
    }

    public void setMonthViewScrollable(boolean z) {
        this.o0 = z;
    }

    public void setMonthViewShowMode(int i) {
        this.c = i;
    }

    public void setPreventLongPressedSelected(boolean z) {
        this.p = z;
    }

    public void setSchemeColor(int i, int i2, int i3) {
        this.Q = i;
        this.h = i2;
        this.i = i3;
    }

    public void setSelectColor(int i, int i2, int i3) {
        this.R = i;
        this.l = i2;
        this.m = i3;
    }

    public void setSelectMode(int i) {
        this.d = i;
    }

    public final void setSelectRange(int i, int i2) {
        if (i > i2 && i2 > 0) {
            this.M0 = i;
            this.L0 = i;
            return;
        }
        if (i <= 0) {
            this.L0 = -1;
        } else {
            this.L0 = i;
        }
        if (i2 <= 0) {
            this.M0 = -1;
        } else {
            this.M0 = i2;
        }
    }

    public void setTextColor(int i, int i2, int i3, int i4, int i5) {
        this.e = i;
        this.j = i3;
        this.k = i2;
        this.n = i4;
        this.o = i5;
    }

    public void setThemeColor(int i, int i2) {
        this.R = i;
        this.Q = i2;
    }

    public void setWeekBarClass(Class<?> cls) {
        this.Z = cls;
    }

    public void setWeekStart(int i) {
        this.b = i;
    }

    public void setWeekViewClass(Class<?> cls) {
        this.V = cls;
    }

    public void setWeekViewScrollable(boolean z) {
        this.p0 = z;
    }

    public void setYearViewScrollable(boolean z) {
        this.q0 = z;
    }

    public void setYearViewTextColor(int i, int i2, int i3) {
        this.F = i;
        this.G = i2;
        this.H = i3;
    }

    public final void updateCalendarScheme(Calendar calendar) {
        Map map;
        if (calendar == null || (map = this.s0) == null || map.size() == 0) {
            return;
        }
        String string = calendar.toString();
        if (this.s0.containsKey(string)) {
            calendar.mergeScheme((Calendar) this.s0.get(string), getSchemeText());
        }
    }

    public void updateCurrentDay() {
        Date date = new Date();
        this.n0.setYear(CalendarUtil.getDate("yyyy", date));
        this.n0.setMonth(CalendarUtil.getDate("MM", date));
        this.n0.setDay(CalendarUtil.getDate("dd", date));
        LunarCalendar.setupLunarCalendar(this.n0);
    }

    public final void updateSelectCalendarScheme() {
        Map map = this.s0;
        if (map == null || map.size() <= 0) {
            clearSelectedScheme();
            return;
        }
        String string = this.F0.toString();
        if (this.s0.containsKey(string)) {
            this.F0.mergeScheme((Calendar) this.s0.get(string), getSchemeText());
        }
    }

    public void setRange(int i, int i2, int i3, int i4, int i5, int i6) {
        this.c0 = i;
        this.e0 = i2;
        this.g0 = i3;
        this.d0 = i4;
        this.f0 = i5;
        this.h0 = i6;
        if (i6 == -1) {
            this.h0 = CalendarUtil.getMonthDaysCount(i4, i5);
        }
        this.r0 = (((this.n0.getYear() - this.c0) * 12) + this.n0.getMonth()) - this.e0;
    }
}
