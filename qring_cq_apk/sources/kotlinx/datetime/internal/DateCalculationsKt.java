package kotlinx.datetime.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "year", "", "isLeapYear", "(I)Z", "monthLength", "(IZ)I", "kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DateCalculationsKt {
    public static final boolean isLeapYear(int i) {
        long j = i;
        return (3 & j) == 0 && (j % ((long) 100) != 0 || j % ((long) 400) == 0);
    }

    public static final int monthLength(int i, boolean z) {
        return i != 2 ? (i == 4 || i == 6 || i == 9 || i == 11) ? 30 : 31 : z ? 29 : 28;
    }
}
