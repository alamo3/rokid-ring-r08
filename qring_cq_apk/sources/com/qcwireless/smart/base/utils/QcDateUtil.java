package com.qcwireless.smart.base.utils;

import com.oudmon.qc_utils.date.DateUtil;
import com.oudmon.qc_utils.date.LanguageUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/base/utils/QcDateUtil;", "", "<init>", "()V", "", "initStringArray", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "", "localDateFormat", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/lang/String;", "start", "end", "localDateNoYearFormat", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/lang/String;", "localDateNoDayFormat", "localDateYMDHMSFormat", "localDateYMDHMSFormatSport", "localDateFormatSport", "", "sportIsToday", "(Lcom/oudmon/qc_utils/date/DateUtil;)Z", "", "", "a", "Ljava/util/Map;", "getMonthShorthandList", "()Ljava/util/Map;", "setMonthShorthandList", "(Ljava/util/Map;)V", "monthShorthandList", "b", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QcDateUtil {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<QcDateUtil>() { // from class: com.qcwireless.smart.base.utils.QcDateUtil$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final QcDateUtil invoke() {
            return new QcDateUtil();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Map monthShorthandList;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/base/utils/QcDateUtil$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/base/utils/QcDateUtil;", "getGetInstance", "()Lcom/qcwireless/smart/base/utils/QcDateUtil;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final QcDateUtil getGetInstance() {
            return (QcDateUtil) QcDateUtil.c.getValue();
        }

        private Companion() {
        }
    }

    public QcDateUtil() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.monthShorthandList = linkedHashMap;
        linkedHashMap.put(1, GlobalKt.getString(R.string.qc_text_435));
        this.monthShorthandList.put(2, GlobalKt.getString(R.string.qc_text_436));
        this.monthShorthandList.put(3, GlobalKt.getString(R.string.qc_text_437));
        this.monthShorthandList.put(4, GlobalKt.getString(R.string.qc_text_438));
        this.monthShorthandList.put(5, GlobalKt.getString(R.string.qc_text_439));
        this.monthShorthandList.put(6, GlobalKt.getString(R.string.qc_text_440));
        this.monthShorthandList.put(7, GlobalKt.getString(R.string.qc_text_441));
        this.monthShorthandList.put(8, GlobalKt.getString(R.string.qc_text_442));
        this.monthShorthandList.put(9, GlobalKt.getString(R.string.qc_text_443));
        this.monthShorthandList.put(10, GlobalKt.getString(R.string.qc_text_444));
        this.monthShorthandList.put(11, GlobalKt.getString(R.string.qc_text_445));
        this.monthShorthandList.put(12, GlobalKt.getString(R.string.qc_text_446));
    }

    @NotNull
    public final Map<Integer, String> getMonthShorthandList() {
        return this.monthShorthandList;
    }

    public final void initStringArray() {
        this.monthShorthandList.put(1, GlobalKt.getString(R.string.qc_text_435));
        this.monthShorthandList.put(2, GlobalKt.getString(R.string.qc_text_436));
        this.monthShorthandList.put(3, GlobalKt.getString(R.string.qc_text_437));
        this.monthShorthandList.put(4, GlobalKt.getString(R.string.qc_text_438));
        this.monthShorthandList.put(5, GlobalKt.getString(R.string.qc_text_439));
        this.monthShorthandList.put(6, GlobalKt.getString(R.string.qc_text_440));
        this.monthShorthandList.put(7, GlobalKt.getString(R.string.qc_text_441));
        this.monthShorthandList.put(8, GlobalKt.getString(R.string.qc_text_442));
        this.monthShorthandList.put(9, GlobalKt.getString(R.string.qc_text_443));
        this.monthShorthandList.put(10, GlobalKt.getString(R.string.qc_text_444));
        this.monthShorthandList.put(11, GlobalKt.getString(R.string.qc_text_445));
        this.monthShorthandList.put(12, GlobalKt.getString(R.string.qc_text_446));
    }

    @NotNull
    public final String localDateFormat(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        try {
            if (!LanguageUtil.changeDateFormat()) {
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNull(y_m_d);
                return y_m_d;
            }
            String d_m_y = dateUtil.getD_M_Y();
            Intrinsics.checkNotNullExpressionValue(d_m_y, "getD_M_Y(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) d_m_y, new String[]{"-"}, false, 0, 6, (Object) null);
            return this.monthShorthandList.get(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)))) + listSplit$default.get(0) + ", " + listSplit$default.get(2);
        } catch (Exception unused) {
            String y_m_d2 = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
            return y_m_d2;
        }
    }

    @NotNull
    public final String localDateFormatSport(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        try {
            if (!LanguageUtil.changeDateFormat()) {
                String str = simpleDateFormat.format(new Date(dateUtil.getTimestamp()));
                Intrinsics.checkNotNull(str);
                return str;
            }
            String str2 = simpleDateFormat.format(new Date(dateUtil.getTimestamp()));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{"-"}, false, 0, 6, (Object) null);
            return listSplit$default.get(0) + "," + this.monthShorthandList.get(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)))) + listSplit$default.get(2);
        } catch (Exception unused) {
            String str3 = simpleDateFormat.format(new Date(dateUtil.getTimestamp()));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
    }

    @NotNull
    public final String localDateNoDayFormat(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        try {
            if (!LanguageUtil.changeDateFormat()) {
                String yyyyMMDate = dateUtil.getYyyyMMDate();
                Intrinsics.checkNotNull(yyyyMMDate);
                return yyyyMMDate;
            }
            String d_m_y = dateUtil.getD_M_Y();
            Intrinsics.checkNotNullExpressionValue(d_m_y, "getD_M_Y(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) d_m_y, new String[]{"-"}, false, 0, 6, (Object) null);
            Object obj = this.monthShorthandList.get(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
            Object obj2 = listSplit$default.get(2);
            StringBuilder sb = new StringBuilder();
            sb.append(obj);
            sb.append(obj2);
            return sb.toString();
        } catch (Exception unused) {
            String yyyyMMDate2 = dateUtil.getYyyyMMDate();
            Intrinsics.checkNotNullExpressionValue(yyyyMMDate2, "getYyyyMMDate(...)");
            return yyyyMMDate2;
        }
    }

    @NotNull
    public final String localDateNoYearFormat(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        try {
            if (!LanguageUtil.changeDateFormat()) {
                return start.getMMddDate() + "~" + end.getMMddDate();
            }
            String d_m_y = start.getD_M_Y();
            Intrinsics.checkNotNullExpressionValue(d_m_y, "getD_M_Y(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) d_m_y, new String[]{"-"}, false, 0, 6, (Object) null);
            String d_m_y2 = end.getD_M_Y();
            Intrinsics.checkNotNullExpressionValue(d_m_y2, "getD_M_Y(...)");
            List listSplit$default2 = StringsKt.split$default((CharSequence) d_m_y2, new String[]{"-"}, false, 0, 6, (Object) null);
            return this.monthShorthandList.get(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)))) + "," + listSplit$default.get(0) + "~" + this.monthShorthandList.get(Integer.valueOf(Integer.parseInt((String) listSplit$default2.get(1))));
        } catch (Exception unused) {
            return start.getMMddDate() + "~" + end.getMMddDate();
        }
    }

    @NotNull
    public final String localDateYMDHMSFormat(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        try {
            if (!LanguageUtil.changeDateFormat()) {
                String y_m_d_h_m_s = dateUtil.getY_M_D_H_M_S();
                Intrinsics.checkNotNull(y_m_d_h_m_s);
                return y_m_d_h_m_s;
            }
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) y_m_d, new String[]{"-"}, false, 0, 6, (Object) null);
            return listSplit$default.get(2) + "," + this.monthShorthandList.get(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)))) + listSplit$default.get(0) + " " + dateUtil.getHHmmssDate();
        } catch (Exception unused) {
            String y_m_d_h_m_s2 = dateUtil.getY_M_D_H_M_S();
            Intrinsics.checkNotNullExpressionValue(y_m_d_h_m_s2, "getY_M_D_H_M_S(...)");
            return y_m_d_h_m_s2;
        }
    }

    @NotNull
    public final String localDateYMDHMSFormatSport(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        try {
            if (!LanguageUtil.changeDateFormat()) {
                String str = simpleDateFormat.format(dateUtil.toDate());
                Intrinsics.checkNotNull(str);
                return str;
            }
            String str2 = simpleDateFormat.format(dateUtil.toDate());
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{"-"}, false, 0, 6, (Object) null);
            return listSplit$default.get(2) + "," + this.monthShorthandList.get(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)))) + listSplit$default.get(0);
        } catch (Exception unused) {
            String str3 = simpleDateFormat.format(dateUtil.toDate());
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
    }

    public final void setMonthShorthandList(@NotNull Map<Integer, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.monthShorthandList = map;
    }

    public final boolean sportIsToday(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        return simpleDateFormat.format(new Date(dateUtil.getTimestamp())).equals(new DateUtil().getY_M_D());
    }
}
