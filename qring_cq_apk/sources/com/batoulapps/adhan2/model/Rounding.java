package com.batoulapps.adhan2.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/batoulapps/adhan2/model/Rounding;", "", "(Ljava/lang/String;I)V", "NEAREST", "UP", "NONE", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Rounding {
    public static final /* synthetic */ Rounding[] a;
    public static final /* synthetic */ EnumEntries b;
    public static final Rounding NEAREST = new Rounding("NEAREST", 0);
    public static final Rounding UP = new Rounding("UP", 1);
    public static final Rounding NONE = new Rounding("NONE", 2);

    private static final /* synthetic */ Rounding[] $values() {
        return new Rounding[]{NEAREST, UP, NONE};
    }

    static {
        Rounding[] roundingArr$values = $values();
        a = roundingArr$values;
        b = EnumEntriesKt.enumEntries(roundingArr$values);
    }

    private Rounding(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Rounding> getEntries() {
        return b;
    }

    public static Rounding valueOf(String str) {
        return (Rounding) Enum.valueOf(Rounding.class, str);
    }

    public static Rounding[] values() {
        return (Rounding[]) a.clone();
    }
}
