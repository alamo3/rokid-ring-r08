package kotlinx.datetime;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0001¨\u0006\u0004"}, d2 = {"UtcOffset", "Lkotlinx/datetime/UtcOffset;", "asTimeZone", "Lkotlinx/datetime/FixedOffsetTimeZone;", "kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UtcOffsetKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use UtcOffset.ZERO instead", replaceWith = @ReplaceWith(expression = "UtcOffset.ZERO", imports = {}))
    @NotNull
    public static final UtcOffset UtcOffset() {
        return UtcOffset.INSTANCE.getZERO();
    }

    @NotNull
    public static final FixedOffsetTimeZone asTimeZone(@NotNull UtcOffset utcOffset) {
        Intrinsics.checkNotNullParameter(utcOffset, "<this>");
        return new FixedOffsetTimeZone(utcOffset);
    }
}
