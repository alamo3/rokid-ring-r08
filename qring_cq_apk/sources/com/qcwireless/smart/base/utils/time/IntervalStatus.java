package com.qcwireless.smart.base.utils.time;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/base/utils/time/IntervalStatus;", "", "(Ljava/lang/String;I)V", "STATE_ACTIVE", "STATE_IDLE", "STATE_PAUSE", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IntervalStatus {
    public static final IntervalStatus STATE_ACTIVE = new IntervalStatus("STATE_ACTIVE", 0);
    public static final IntervalStatus STATE_IDLE = new IntervalStatus("STATE_IDLE", 1);
    public static final IntervalStatus STATE_PAUSE = new IntervalStatus("STATE_PAUSE", 2);
    public static final /* synthetic */ IntervalStatus[] a;
    public static final /* synthetic */ EnumEntries b;

    private static final /* synthetic */ IntervalStatus[] $values() {
        return new IntervalStatus[]{STATE_ACTIVE, STATE_IDLE, STATE_PAUSE};
    }

    static {
        IntervalStatus[] intervalStatusArr$values = $values();
        a = intervalStatusArr$values;
        b = EnumEntriesKt.enumEntries(intervalStatusArr$values);
    }

    private IntervalStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<IntervalStatus> getEntries() {
        return b;
    }

    public static IntervalStatus valueOf(String str) {
        return (IntervalStatus) Enum.valueOf(IntervalStatus.class, str);
    }

    public static IntervalStatus[] values() {
        return (IntervalStatus[]) a.clone();
    }
}
