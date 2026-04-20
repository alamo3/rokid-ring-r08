package kotlinx.datetime;

import java.time.Month;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0006\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0000\u001a\u00020\u0001\"\u0019\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"number", "", "Ljava/time/Month;", "Lkotlinx/datetime/Month;", "getNumber", "(Ljava/time/Month;)I", "Month", "kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MonthKt {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries a = EnumEntriesKt.enumEntries(Month.values());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final Month Month(int i) {
        if (1 > i || i >= 13) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return (Month) EntriesMappings.a.get(i - 1);
    }

    public static final int getNumber(@NotNull Month month) {
        Intrinsics.checkNotNullParameter(month, "<this>");
        return month.ordinal() + 1;
    }
}
