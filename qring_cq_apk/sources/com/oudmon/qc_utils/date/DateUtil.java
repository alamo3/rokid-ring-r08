package com.oudmon.qc_utils.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class DateUtil {
    public static final Locale b = new Locale("en");
    public static final ThreadLocal c = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.1
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("MM/dd", DateUtil.b);
        }
    };
    public static final ThreadLocal d = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.2
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("MM-dd HH:mm", DateUtil.b);
        }
    };
    public static final ThreadLocal e = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.3
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM", DateUtil.b);
        }
    };
    public static final ThreadLocal f = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.4
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd", DateUtil.b);
        }
    };
    public static final ThreadLocal g = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.5
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("dd-MM-yyyy", DateUtil.b);
        }
    };
    public static final ThreadLocal h = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.6
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm", DateUtil.b);
        }
    };
    public static final ThreadLocal i = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.7
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", DateUtil.b);
        }
    };
    public static final ThreadLocal j = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.8
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm", DateUtil.b);
        }
    };
    public static final ThreadLocal k = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.9
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", DateUtil.b);
        }
    };
    public static final ThreadLocal l = new ThreadLocal<SimpleDateFormat>() { // from class: com.oudmon.qc_utils.date.DateUtil.10
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyyMMdd", DateUtil.b);
        }
    };
    public static SimpleDateFormat m = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static SimpleDateFormat n = new SimpleDateFormat("yyyy-MM-dd");
    public static SimpleDateFormat o = new SimpleDateFormat("yyyy-MM-dd HH:mm");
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
        dFHHmm,
        dfddMMyyy
    }

    public DateUtil() {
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
            java.text.SimpleDateFormat r5 = com.oudmon.qc_utils.date.DateUtil.n     // Catch: java.lang.Exception -> L21
            java.util.Date r0 = r5.parse(r6)     // Catch: java.lang.Exception -> L21
            goto L57
        L46:
            java.text.SimpleDateFormat r5 = com.oudmon.qc_utils.date.DateUtil.o     // Catch: java.lang.Exception -> L21
            java.util.Date r0 = r5.parse(r6)     // Catch: java.lang.Exception -> L21
            goto L57
        L4d:
            java.text.SimpleDateFormat r5 = com.oudmon.qc_utils.date.DateUtil.m     // Catch: java.lang.Exception -> L21
            java.util.Date r0 = r5.parse(r6)     // Catch: java.lang.Exception -> L21
            goto L57
        L54:
            r5.printStackTrace()
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oudmon.qc_utils.date.DateUtil.String2Date(java.lang.String, java.lang.String):java.util.Date");
    }

    public static Date convertTimezone(Date date, String str) {
        return convertTimezone(date, TimeZone.getTimeZone(str));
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

    public static String dayMinToStr(int i2) {
        String str;
        String str2;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (i3 < 10) {
            str = "0" + i3;
        } else {
            str = i3 + "";
        }
        if (i4 < 10) {
            str2 = "0" + i4;
        } else {
            str2 = i4 + "";
        }
        return str + ":" + str2;
    }

    public static String dayMinToStrChina(int i2) {
        String str;
        String str2;
        String str3;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (i3 == 0) {
            if (i4 < 10) {
                str3 = "0" + i4;
            } else {
                str3 = i4 + "";
            }
            return str3 + "分";
        }
        if (i3 < 10) {
            str = "0" + i3;
        } else {
            str = i3 + "";
        }
        if (i4 < 10) {
            str2 = "0" + i4;
        } else {
            str2 = i4 + "";
        }
        return str + "时" + str2 + "分";
    }

    public static String dayMinToStrShow(int i2) {
        return dayMinToStrShow(i2, "h", "min");
    }

    public static String dayMinToStrSymbol(int i2) {
        String str;
        String str2;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (i3 < 10) {
            str = "0" + i3;
        } else {
            str = i3 + "";
        }
        if (i4 < 10) {
            str2 = "0" + i4;
        } else {
            str2 = i4 + "";
        }
        return str + "'" + str2 + "''";
    }

    public static long daysBetween(Calendar calendar, Calendar calendar2) {
        Calendar calendar3 = (Calendar) calendar.clone();
        Calendar calendar4 = (Calendar) calendar2.clone();
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        calendar3.set(14, 0);
        calendar4.set(11, 0);
        calendar4.set(12, 0);
        calendar4.set(13, 0);
        calendar4.set(14, 0);
        return TimeUnit.MILLISECONDS.toDays(Math.abs(calendar4.getTimeInMillis() - calendar3.getTimeInMillis()));
    }

    public static int differentDaysByMillisecond(Date date, Date date2) {
        return (int) ((date2.getTime() - date.getTime()) / 86400000);
    }

    public static DateUtil firstDayOfWeek() {
        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(1);
        calendar.setMinimalDaysInFirstWeek(7);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(4, 0);
        calendar.set(7, 1);
        return new DateUtil(calendar.getTime());
    }

    public static DateUtil firstDayOfWeekRing(DateUtil dateUtil) {
        Date date = new Date(dateUtil.getTimestamp());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.setFirstDayOfWeek(2);
        int i2 = calendar.get(7);
        if (i2 == 1) {
            i2 = 8;
        }
        calendar.add(5, -(i2 - 2));
        return new DateUtil(calendar.getTime());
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

    public static DateUtil getFirstDayOfMonth(DateUtil dateUtil) {
        return new DateUtil(getFirstDayMonth(dateUtil.toDate()), false);
    }

    public static long getGMTDate(long j2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            String str = simpleDateFormat.format(new Date(1000 * j2));
            return new DateUtil(Integer.parseInt(str.substring(0, 4)), Integer.parseInt(str.substring(5, 7)), Integer.parseInt(str.substring(8, 10)), Integer.parseInt(str.substring(11, 13)), Integer.parseInt(str.substring(14, 16)), 0).getUnixTimestamp();
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            DateUtil dateUtil = new DateUtil(j2, true);
            dateUtil.setHour(0);
            dateUtil.setMinute(0);
            dateUtil.setSecond(0);
            return dateUtil.getUnixTimestamp();
        }
    }

    public static long getLastDayMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(2, 0);
        calendar.set(5, calendar.getActualMaximum(5));
        return calendar.getTimeInMillis();
    }

    public static DateUtil getLastDayOfMonth(DateUtil dateUtil) {
        return new DateUtil(getLastDayMonth(dateUtil.toDate()), false);
    }

    public static String getMarginMin(long j2, long j3) {
        return ((j2 - j3) / 60) + "";
    }

    public static long getPreOrNextTimeByDay(long j2) {
        return System.currentTimeMillis() - (j2 * 86400000);
    }

    public static long getSunDayTimeFromWeek() {
        return Calendar.getInstance().getTime().getTime() - ((long) ((r0.get(7) - 1) * 86400000));
    }

    public static String getTime(long j2) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 86400000;
        DateUtil dateUtil = new DateUtil(j2, false);
        return jCurrentTimeMillis > 0 ? dateUtil.getYyyyMMddDate() : dateUtil.getHHmmDate();
    }

    public static LocalDate getWeekStartDateFromTimestamp(long j2) {
        return Instant.ofEpochMilli(j2).atZone(ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }

    public static int getWhatDay(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2 * 1000);
        int i2 = calendar.get(7) != 5 ? calendar.get(7) != 4 ? calendar.get(7) != 3 ? calendar.get(7) != 2 ? calendar.get(7) != 1 ? calendar.get(7) == 7 ? 6 : 0 : 0 : 1 : 2 : 3 : 4;
        if (calendar.get(7) == 6) {
            return 5;
        }
        return i2;
    }

    public static int getWhatDayRing(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2 * 1000);
        int i2 = calendar.get(7) == 7 ? 5 : 0;
        if (calendar.get(7) == 1) {
            i2 = 6;
        }
        int i3 = calendar.get(7) != 5 ? calendar.get(7) != 4 ? calendar.get(7) != 3 ? calendar.get(7) != 2 ? i2 : 0 : 1 : 2 : 3;
        if (calendar.get(7) == 6) {
            return 4;
        }
        return i3;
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

    public static String minsToHHmmdd(int i2) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = i2 / 3600;
        if (i3 < 10) {
            sb = new StringBuilder();
            sb.append("0");
        } else {
            sb = new StringBuilder();
            sb.append("");
        }
        sb.append(i3);
        sb.append(":");
        stringBuffer.append(sb.toString());
        int i4 = i2 % 3600;
        int i5 = i4 / 60;
        if (i5 < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
        }
        sb2.append(i5);
        sb2.append(":");
        stringBuffer.append(sb2.toString());
        int i6 = i4 % 60;
        if (i6 < 10) {
            sb3 = new StringBuilder();
            sb3.append("0");
        } else {
            sb3 = new StringBuilder();
            sb3.append("");
        }
        sb3.append(i6);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }

    public static DateUtil parse(String str, DateFormater dateFormater) throws ParseException {
        Date date;
        int iOrdinal = dateFormater.ordinal();
        if (iOrdinal == 10) {
            date = ((SimpleDateFormat) f.get()).parse(str);
        } else if (iOrdinal != 12) {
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
                    date = ((SimpleDateFormat) l.get()).parse(str);
                    break;
                case 4:
                    date = ((SimpleDateFormat) h.get()).parse(str);
                    break;
                case 5:
                    date = ((SimpleDateFormat) i.get()).parse(str);
                    break;
                case 6:
                    date = ((SimpleDateFormat) j.get()).parse(str);
                    break;
                case 7:
                    date = ((SimpleDateFormat) k.get()).parse(str);
                    break;
                default:
                    date = null;
                    break;
            }
        } else {
            date = ((SimpleDateFormat) g.get()).parse(str);
        }
        return new DateUtil(date);
    }

    public static String secondToStr(int i2) {
        String str;
        String str2;
        String str3;
        int i3 = i2 / 3600;
        int i4 = (i2 % 3600) / 60;
        int i5 = i2 % 60;
        if (i3 < 10) {
            str = "0" + i3;
        } else {
            str = i3 + "";
        }
        if (i4 < 10) {
            str2 = "0" + i4;
        } else {
            str2 = i4 + "";
        }
        if (i5 < 10) {
            str3 = "0" + i5;
        } else {
            str3 = i5 + "";
        }
        return str + ":" + str2 + ":" + str3;
    }

    public static DateUtil valueOf(String str) {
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

    public int daysBetweenMe(DateUtil dateUtil) {
        return (int) (Math.abs(getZeroTime() - dateUtil.getZeroTime()) / 86400);
    }

    public String fetchToDay(int i2) {
        if (i2 < 10) {
            return "0" + i2;
        }
        return i2 + "";
    }

    public boolean futureDate() {
        return getUnixTimestamp() > new DateUtil().getUnixTimestamp();
    }

    public String getD_M_Y() {
        return toFormatString(DateFormater.dfddMMyyy);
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
        return new DateUtil(getYear(), getMonth(), getDay()).getUnixTimestamp();
    }

    public long getZeroTime1() {
        return new DateUtil(getYear(), getMonth(), getDay()).getTimestamp();
    }

    public String getZeroTimeYyyyMMdd_HHmmssDate() {
        return new DateUtil(getYear(), getMonth(), getDay()).getYyyyMMdd_HHmmssDate();
    }

    public String getyyyyMMddDate() {
        return toFormatString(DateFormater.yyyyMMdd);
    }

    public boolean isSameWeek(int i2) {
        return i2 == new DateUtil(new Date()).getWeekOfYear();
    }

    public boolean isToday() {
        DateUtil dateUtil = new DateUtil();
        return getYear() == dateUtil.getYear() && getMonth() == dateUtil.getMonth() && getDay() == dateUtil.getDay();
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
            case dFyyyyMMdd:
                return ((SimpleDateFormat) f.get()).format(date);
            case yyyyMMdd_HHmm:
                return ((SimpleDateFormat) h.get()).format(date);
            case yyyyMMdd_HHmmss:
                return ((SimpleDateFormat) i.get()).format(date);
            case HHmm:
                return ((SimpleDateFormat) j.get()).format(date);
            case HHmmss:
                return ((SimpleDateFormat) k.get()).format(date);
            case yyyyMMddHHmm:
            case dFHHmm:
            default:
                return "Unknown";
            case SyyyyMMdd:
                return ((SimpleDateFormat) l.get()).format(date);
            case dfddMMyyy:
                return ((SimpleDateFormat) g.get()).format(date);
        }
    }

    public String toString() {
        return getYyyyMMdd_HHmmssDate();
    }

    public static Date convertTimezone(Date date, String str, String str2) {
        return convertTimezone(date, TimeZone.getTimeZone(str), TimeZone.getTimeZone(str2));
    }

    public static String dayMinToStrShow(int i2, String str, String str2) {
        String str3;
        String str4;
        String str5;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (i3 <= 0) {
            if (i4 < 10) {
                str3 = "0" + i4;
            } else {
                str3 = i4 + "";
            }
            return str3 + str2;
        }
        if (i3 < 10) {
            str4 = "0" + i3;
        } else {
            str4 = i3 + "";
        }
        if (i4 < 10) {
            str5 = "0" + i4;
        } else {
            str5 = i4 + "";
        }
        return str4 + str + str5 + str2;
    }

    public DateUtil(TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.setTimeZone(timeZone);
    }

    public static Date convertTimezone(Date date, TimeZone timeZone) {
        return convertTimezone(date, TimeZone.getDefault(), timeZone);
    }

    public DateUtil(long j2, boolean z) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        if (z) {
            calendar.setTimeInMillis(j2 * 1000);
        } else {
            calendar.setTimeInMillis(j2);
        }
    }

    public static Date convertTimezone(Date date, TimeZone timeZone, TimeZone timeZone2) {
        Calendar calendar = Calendar.getInstance();
        long time = date.getTime();
        calendar.setTimeZone(timeZone);
        calendar.setTimeInMillis(time);
        int i2 = calendar.get(15);
        calendar.setTimeZone(timeZone2);
        calendar.setTimeInMillis(time);
        return new Date((time + ((long) (calendar.get(15) + calendar.get(16)))) - ((long) i2));
    }

    public boolean isSameMonth(int i2, int i3) {
        return i2 == getMonth() && getYear() == i3;
    }

    public DateUtil(long j2, boolean z, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.setTimeZone(timeZone);
        if (z) {
            this.a.setTimeInMillis(j2 * 1000);
        } else {
            this.a.setTimeInMillis(j2);
        }
    }

    public boolean isSameDay(long j2, boolean z) {
        DateUtil dateUtil = new DateUtil(j2, z);
        return dateUtil.getYear() == getYear() && dateUtil.getMonth() == getMonth() && dateUtil.getDay() == getDay();
    }

    public DateUtil(Date date) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.setTime(date);
    }

    public DateUtil(int i2, int i3, int i4) {
        this(i2, i3, i4, 0, 0, 0);
    }

    public DateUtil(int i2, int i3, int i4, int i5, int i6) {
        this(i2, i3, i4, i5, i6, 0);
    }

    public DateUtil(int i2, int i3, int i4, int i5, int i6, int i7) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.set(1, i2);
        this.a.set(2, i3 - 1);
        this.a.set(5, i4);
        this.a.set(11, i5);
        this.a.set(12, i6);
        this.a.set(13, i7);
    }

    public DateUtil(int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        this.a = calendar;
        calendar.set(11, i2);
        this.a.set(12, i3);
    }
}
