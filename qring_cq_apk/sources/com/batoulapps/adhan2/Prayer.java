package com.batoulapps.adhan2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/batoulapps/adhan2/Prayer;", "", "(Ljava/lang/String;I)V", "NONE", "FAJR", "SUNRISE", "DHUHR", "ASR", "MAGHRIB", "ISHA", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Prayer {
    public static final /* synthetic */ Prayer[] a;
    public static final /* synthetic */ EnumEntries b;
    public static final Prayer NONE = new Prayer("NONE", 0);
    public static final Prayer FAJR = new Prayer("FAJR", 1);
    public static final Prayer SUNRISE = new Prayer("SUNRISE", 2);
    public static final Prayer DHUHR = new Prayer("DHUHR", 3);
    public static final Prayer ASR = new Prayer("ASR", 4);
    public static final Prayer MAGHRIB = new Prayer("MAGHRIB", 5);
    public static final Prayer ISHA = new Prayer("ISHA", 6);

    private static final /* synthetic */ Prayer[] $values() {
        return new Prayer[]{NONE, FAJR, SUNRISE, DHUHR, ASR, MAGHRIB, ISHA};
    }

    static {
        Prayer[] prayerArr$values = $values();
        a = prayerArr$values;
        b = EnumEntriesKt.enumEntries(prayerArr$values);
    }

    private Prayer(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Prayer> getEntries() {
        return b;
    }

    public static Prayer valueOf(String str) {
        return (Prayer) Enum.valueOf(Prayer.class, str);
    }

    public static Prayer[] values() {
        return (Prayer[]) a.clone();
    }
}
