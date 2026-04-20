package com.oudmon.ble.base.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class DateLogUtil {
    public static final Locale b = new Locale("en");
    public static final ThreadLocal c = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.1
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("MM-dd", DateLogUtil.b);
        }
    };
    public static final ThreadLocal d = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.2
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("MM-dd HH:mm", DateLogUtil.b);
        }
    };
    public static final ThreadLocal e = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.3
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM", DateLogUtil.b);
        }
    };
    public static final ThreadLocal f = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.4
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd", DateLogUtil.b);
        }
    };
    public static final ThreadLocal g = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.5
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm", DateLogUtil.b);
        }
    };
    public static final ThreadLocal h = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.6
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", DateLogUtil.b);
        }
    };
    public static final ThreadLocal i = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.7
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm", DateLogUtil.b);
        }
    };
    public static final ThreadLocal j = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.8
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", DateLogUtil.b);
        }
    };
    public static final ThreadLocal k = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.ble.base.util.DateLogUtil.9
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyyMMdd", DateLogUtil.b);
        }
    };
    public static SimpleDateFormat l = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static SimpleDateFormat m = new SimpleDateFormat("yyyy-MM-dd");
    public static SimpleDateFormat n = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    public Calendar a;

    public enum DateFormater {
        MMdd,
        MMdd_HHmm,
        yyyyMM,
        yyyyMMdd,
        yyyyMMdd_HHmm,
        yyyyMMdd_HHmmss,
        HHmm,
        HHmmss,
        yyyyMMddHHmm,
        SyyyyMMdd,
        dFyyyyMMdd,
        dFHHmm
    }

    public DateLogUtil() {
        this.a = Calendar.getInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Date String2Date(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 0
            int r1 = r5.hashCode()     // Catch: java.lang.Exception -> L21
            r2 = -1172057030(0xffffffffba23d43a, float:-6.249581E-4)
            r3 = 1
            r4 = 2
            if (r1 == r2) goto L2d
            r2 = -159776256(0xfffffffff67a0200, float:-1.2676902E33)
            if (r1 == r2) goto L23
            r2 = 1333195168(0x4f76f1a0, float:4.1430303E9)
            if (r1 == r2) goto L17
            goto L37
        L17:
            java.lang.String r1 = "yyyy-MM-dd HH:mm:ss"
            boolean r5 = r5.equals(r1)     // Catch: java.lang.Exception -> L21
            if (r5 == 0) goto L37
            r5 = 0
            goto L38
        L21:
            r5 = move-exception
            goto L54
        L23:
            java.lang.String r1 = "yyyy-MM-dd"
            boolean r5 = r5.equals(r1)     // Catch: java.lang.Exception -> L21
            if (r5 == 0) goto L37
            r5 = r4
            goto L38
        L2d:
            java.lang.String r1 = "yyyy-MM-dd HH:mm"
            boolean r5 = r5.equals(r1)     // Catch: java.lang.Exception -> L21
            if (r5 == 0) goto L37
            r5 = r3
            goto L38
        L37:
            r5 = -1
        L38:
            if (r5 == 0) goto L4d
            if (r5 == r3) goto L46
            if (r5 == r4) goto L3f
            goto L57
        L3f:
            java.text.SimpleDateFormat r5 = com.oudmon.ble.base.util.DateLogUtil.m     // Catch: java.lang.Exception -> L21
            java.util.Date r0 = r5.parse(r6)     // Catch: java.lang.Exception -> L21
            goto L57
        L46:
            java.text.SimpleDateFormat r5 = com.oudmon.ble.base.util.DateLogUtil.n     // Catch: java.lang.Exception -> L21
            java.util.Date r0 = r5.parse(r6)     // Catch: java.lang.Exception -> L21
            goto L57
        L4d:
            java.text.SimpleDateFormat r5 = com.oudmon.ble.base.util.DateLogUtil.l     // Catch: java.lang.Exception -> L21
            java.util.Date r0 = r5.parse(r6)     // Catch: java.lang.Exception -> L21
            goto L57
        L54:
            r5.printStackTrace()
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oudmon.ble.base.util.DateLogUtil.String2Date(java.lang.String, java.lang.String):java.util.Date");
    }

    public static long dateStr2Stamp(String str) {
        try {
            return Long.parseLong(String.valueOf(new SimpleDateFormat("yyyyMMdd").parse(str).getTime()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static long dateY_M_D2Stamp(String str) {
        try {
            return Long.parseLong(String.valueOf(new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static int differentDaysByMillisecond(Date date, Date date2) {
        return (int) ((date2.getTime() - date.getTime()) / 86400000);
    }

    public static int getAgeByBirthday(Date date) {
        Calendar calendar = Calendar.getInstance();
        if (calendar.before(date)) {
            throw new IllegalArgumentException("The birthDay is before Now.It's unbelievable!");
        }
        int i2 = calendar.get(1);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(5);
        calendar.setTime(date);
        int i5 = calendar.get(1);
        int i6 = calendar.get(2) + 1;
        int i7 = i2 - i5;
        return i3 <= i6 ? (i3 != i6 || i4 < calendar.get(5)) ? i7 - 1 : i7 : i7;
    }

    public static Date getDateByWeekMagin(int i2) {
        return new Date(getSunDayTimeFromWeek() + ((long) (i2 * 86400000)));
    }

    public static int getDayOfMonth() {
        Calendar.getInstance().setTime(new Date());
        return r0.get(5) - 1;
    }

    public static int getDaysOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.getActualMaximum(5);
    }

    public static long getFirstDayMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(2, 0);
        calendar.set(5, 1);
        return calendar.getTimeInMillis();
    }

    public static long getGMTDate(long j2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            String str = simpleDateFormat.format(new Date(1000 * j2));
            return new DateLogUtil(Integer.parseInt(str.substring(0, 4)), Integer.parseInt(str.substring(5, 7)), Integer.parseInt(str.substring(8, 10)), Integer.parseInt(str.substring(11, 13)), Integer.parseInt(str.substring(14, 16)), 0).getUnixTimestamp();
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            DateLogUtil dateLogUtil = new DateLogUtil(j2, true);
            dateLogUtil.setHour(0);
            dateLogUtil.setMinute(0);
            dateLogUtil.setSecond(0);
            return dateLogUtil.getUnixTimestamp();
        }
    }

    public static long getLastDayMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(2, 0);
        calendar.set(5, calendar.getActualMaximum(5));
        return calendar.getTimeInMillis();
    }

    public static String getMarginMin(long j2, long j3) {
        return ((j2 - j3) / 60) + "";
    }

    public static long getPreOrNextTimeByDay(long j2) {
        return System.currentTimeMillis() - (j2 * 86400000);
    }

    public static long getSunDayTimeFromWeek() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        return calendar.getTime().getTime() - ((long) ((calendar.get(7) - 1) * 86400000));
    }

    public static String getTime(long j2) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 86400000;
        DateLogUtil dateLogUtil = new DateLogUtil(j2, false);
        return jCurrentTimeMillis > 0 ? dateLogUtil.getYyyyMMddDate() : dateLogUtil.getHHmmDate();
    }

    public static boolean isSameDay(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static boolean isSameMonth(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2);
    }

    public static DateLogUtil parse(String str, DateFormater dateFormater) throws ParseException {
        Date date;
        int iOrdinal = dateFormater.ordinal();
        if (iOrdinal != 10) {
            switch (iOrdinal) {
                case 0:
                    date = ((SimpleDateFormat) c.get()).parse(str);
                    break;
                case 1:
                    date = ((SimpleDateFormat) d.get()).parse(str);
                    break;
                case 2:
                    date = ((SimpleDateFormat) e.get()).parse(str);
                    break;
                case 3:
                    date = ((SimpleDateFormat) k.get()).parse(str);
                    break;
                case 4:
                    date = ((SimpleDateFormat) g.get()).parse(str);
                    break;
                case 5:
                    date = ((SimpleDateFormat) h.get()).parse(str);
                    break;
                case 6:
                    date = ((SimpleDateFormat) i.get()).parse(str);
                    break;
                case 7:
                    date = ((SimpleDateFormat) j.get()).parse(str);
                    break;
                default:
                    date = null;
                    break;
            }
        } else {
            date = ((SimpleDateFormat) f.get()).parse(str);
        }
        return new DateLogUtil(date);
    }

    public static DateLogUtil valueOf(String str) {
        Pattern.compile("[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}");
        try {
            if (Pattern.compile("[0-9]{2}-[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.MMdd);
            }
            if (Pattern.compile("[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.MMdd_HHmm);
            }
            if (Pattern.compile("[0-9]{4}-[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.yyyyMM);
            }
            if (Pattern.compile("[0-9]{4}-[0-9]{2}-[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.yyyyMMdd);
            }
            if (Pattern.compile("[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.yyyyMMdd_HHmm);
            }
            if (Pattern.compile("[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.yyyyMMdd_HHmmss);
            }
            if (Pattern.compile("[0-9]{2}:[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.HHmm);
            }
            if (Pattern.compile("[0-9]{2}:[0-9]{2}:[0-9]{2}").matcher(str).matches()) {
                return parse(str, DateFormater.HHmmss);
            }
            return null;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void addDay(int i2) {
        this.a.add(5, i2);
    }

    public void addMonth(int i2) {
        this.a.add(2, i2);
    }

    public int daysBetweenMe(DateLogUtil dateLogUtil) {
        return (int) (Math.abs(getUnixTimestamp() - dateLogUtil.getUnixTimestamp()) / 86400);
    }

    public int getDay() {
        return this.a.get(5);
    }

    public int getDayOfWeek() {
        return this.a.get(7);
    }

    public int getDaysOfThisMonth() {
        return this.a.get(5);
    }

    public String getHHmmDate() {
        return toFormatString(DateFormater.HHmm);
    }

    public String getHHmmssDate() {
        return toFormatString(DateFormater.HHmmss);
    }

    public int getHour() {
        return this.a.get(11);
    }

    public String getMMddDate() {
        return toFormatString(DateFormater.MMdd);
    }

    public String getMMdd_HHmmDate() {
        return toFormatString(DateFormater.MMdd_HHmm);
    }

    public int getMinute() {
        return this.a.get(12);
    }

    public String getMonDate() {
        int dayOfWeek = getDayOfWeek();
        Calendar calendar = this.a;
        calendar.add(5, calendar.getFirstDayOfWeek() - dayOfWeek);
        return new SimpleDateFormat("yyyyMMdd").format(this.a.getTime());
    }

    public int getMonth() {
        return this.a.get(2) + 1;
    }

    public int getSecond() {
        return this.a.get(13);
    }

    public String getSyyyyMMddDate() {
        return toFormatString(DateFormater.SyyyyMMdd);
    }

    public long getTimestamp() {
        return this.a.getTimeInMillis();
    }

    public int getTodayMin() {
        return Math.round((this.a.getTimeInMillis() - getZeroTime1()) / 60000) + 1;
    }

    public int getTodayMinNoPlus() {
        return Math.round((this.a.getTimeInMillis() - getZeroTime1()) / 60000);
    }

    public long getUnixTimestamp() {
        return this.a.getTimeInMillis() / 1000;
    }

    public int getWeekOfMonth() {
        return this.a.get(4);
    }

    public int getWeekOfYear() {
        return this.a.get(3);
    }

    public String getY_M_D() {
        return toFormatString(DateFormater.dFyyyyMMdd);
    }

    public String getY_M_D_H_M() {
        return toFormatString(DateFormater.yyyyMMdd_HHmm);
    }

    public String getY_M_D_H_M_S() {
        return toFormatString(DateFormater.yyyyMMdd_HHmmss);
    }

    public int getYear() {
        return this.a.get(1);
    }

    public String getYyyyMMDate() {
        return toFormatString(DateFormater.yyyyMM);
    }

    public String getYyyyMMddDate() {
        return toFormatString(DateFormater.yyyyMMdd);
    }

    public String getYyyyMMdd_HHmmDate() {
        return toFormatString(DateFormater.yyyyMMdd_HHmm);
    }

    public String getYyyyMMdd_HHmmssDate() {
        return toFormatString(DateFormater.yyyyMMdd_HHmmss);
    }

    public long getZeroTime() {
        return new DateLogUtil(getYear(), getMonth(), getDay()).getUnixTimestamp();
    }

    public long getZeroTime1() {
        return new DateLogUtil(getYear(), getMonth(), getDay()).getTimestamp();
    }

    public String getZeroTimeYyyyMMdd_HHmmssDate() {
        return new DateLogUtil(getYear(), getMonth(), getDay()).getYyyyMMdd_HHmmssDate();
    }

    public String getyyyyMMddDate() {
        return toFormatString(DateFormater.yyyyMMdd);
    }

    public boolean isSameWeek(int i2) {
        return i2 == new DateLogUtil(new Date()).getWeekOfYear();
    }

    public boolean isToday() {
        DateLogUtil dateLogUtil = new DateLogUtil();
        return getYear() == dateLogUtil.getYear() && getMonth() == dateLogUtil.getMonth() && getDay() == dateLogUtil.getDay();
    }

    public void setDay(int i2) {
        this.a.set(5, i2);
    }

    public void setHour(int i2) {
        this.a.set(11, i2);
    }

    public void setMinute(int i2) {
        this.a.set(12, i2);
    }

    public void setMonth(int i2) {
        this.a.set(2, i2 - 1);
    }

    public void setSecond(int i2) {
        this.a.set(13, i2);
    }

    public void setTimestamp(long j2) {
        this.a.setTimeInMillis(j2);
    }

    public void setUnixTimestamp(long j2) {
        this.a.setTimeInMillis(j2 * 1000);
    }

    public void setYear(int i2) {
        this.a.set(1, i2);
    }

    public Date toDate() {
        return this.a.getTime();
    }

    public String toFormatString(DateFormater dateFormater) {
        Date date = toDate();
        switch (dateFormater) {
            case MMdd:
                return ((SimpleDateFormat) c.get()).format(date);
            case MMdd_HHmm:
                return ((SimpleDateFormat) d.get()).format(date);
            case yyyyMM:
                return ((SimpleDateFormat) e.get()).format(date);
            case yyyyMMdd:
                return ((SimpleDateFormat) f.get()).format(date);
            case yyyyMMdd_HHmm:
                return ((SimpleDateFormat) g.get()).format(date);
            case yyyyMMdd_HHmmss:
                return ((SimpleDateFormat) h.get()).format(date);
            case HHmm:
                return ((SimpleDateFormat) i.get()).format(date);
            case HHmmss:
                return ((SimpleDateFormat) j.get()).format(date);
            case yyyyMMddHHmm:
            default:
                return "Unknown";
            case SyyyyMMdd:
                return ((SimpleDateFormat) k.get()).format(date);
            case dFyyyyMMdd:
                return ((SimpleDateFormat) f.get()).format(date);
        }
    }

    public String toString() {
        return getYyyyMMdd_HHmmssDate();
    }

    public DateLogUtil(long j2, boolean z) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        if (z) {
            calendar.setTimeInMillis(j2 * 1000);
        } else {
            calendar.setTimeInMillis(j2);
        }
    }

    public DateLogUtil(Date date) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.setTime(date);
    }

    public boolean isSameMonth(int i2, int i3) {
        return i2 == getMonth() && getYear() == i3;
    }

    public DateLogUtil(int i2, int i3, int i4) {
        this(i2, i3, i4, 0, 0, 0);
    }

    public boolean isSameDay(long j2, boolean z) {
        DateLogUtil dateLogUtil = new DateLogUtil(j2, z);
        return dateLogUtil.getYear() == getYear() && dateLogUtil.getMonth() == getMonth() && dateLogUtil.getDay() == getDay();
    }

    public DateLogUtil(int i2, int i3, int i4, int i5, int i6) {
        this(i2, i3, i4, i5, i6, 0);
    }

    public DateLogUtil(int i2, int i3, int i4, int i5, int i6, int i7) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.set(1, i2);
        this.a.set(2, i3 - 1);
        this.a.set(5, i4);
        this.a.set(11, i5);
        this.a.set(12, i6);
        this.a.set(13, i7);
    }

    public DateLogUtil(int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.set(11, i2);
        this.a.set(12, i3);
    }
}
