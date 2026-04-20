package kotlinx.datetime;

import java.time.Month;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\bj\u0002`\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b\u001a\n\u0010\f\u001a\u00020\u0002*\u00020\r¨\u0006\u000e"}, d2 = {"atDate", "Lkotlinx/datetime/LocalDateTime;", "Lkotlinx/datetime/LocalTime;", "year", "", "monthNumber", "dayOfMonth", "month", "Ljava/time/Month;", "Lkotlinx/datetime/Month;", "date", "Lkotlinx/datetime/LocalDate;", "toLocalTime", "", "kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LocalTimeKt {
    @NotNull
    public static final LocalDateTime atDate(@NotNull LocalTime localTime, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(localTime, "<this>");
        return new LocalDateTime(i, i2, i3, localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNanosecond());
    }

    public static /* synthetic */ LocalDateTime atDate$default(LocalTime localTime, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return atDate(localTime, i, i2, i3);
    }

    @NotNull
    public static final LocalTime toLocalTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return LocalTime.INSTANCE.parse(str);
    }

    @NotNull
    public static final LocalDateTime atDate(@NotNull LocalTime localTime, int i, @NotNull Month month, int i2) {
        Intrinsics.checkNotNullParameter(localTime, "<this>");
        Intrinsics.checkNotNullParameter(month, "month");
        return new LocalDateTime(i, month, i2, localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNanosecond());
    }

    public static /* synthetic */ LocalDateTime atDate$default(LocalTime localTime, int i, Month month, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return atDate(localTime, i, month, i2);
    }

    @NotNull
    public static final LocalDateTime atDate(@NotNull LocalTime localTime, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localTime, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return new LocalDateTime(date, localTime);
    }
}
