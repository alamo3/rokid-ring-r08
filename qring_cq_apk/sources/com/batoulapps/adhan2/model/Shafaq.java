package com.batoulapps.adhan2.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/batoulapps/adhan2/model/Shafaq;", "", "(Ljava/lang/String;I)V", "GENERAL", "AHMER", "ABYAD", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Shafaq {
    public static final /* synthetic */ Shafaq[] a;
    public static final /* synthetic */ EnumEntries b;
    public static final Shafaq GENERAL = new Shafaq("GENERAL", 0);
    public static final Shafaq AHMER = new Shafaq("AHMER", 1);
    public static final Shafaq ABYAD = new Shafaq("ABYAD", 2);

    private static final /* synthetic */ Shafaq[] $values() {
        return new Shafaq[]{GENERAL, AHMER, ABYAD};
    }

    static {
        Shafaq[] shafaqArr$values = $values();
        a = shafaqArr$values;
        b = EnumEntriesKt.enumEntries(shafaqArr$values);
    }

    private Shafaq(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Shafaq> getEntries() {
        return b;
    }

    public static Shafaq valueOf(String str) {
        return (Shafaq) Enum.valueOf(Shafaq.class, str);
    }

    public static Shafaq[] values() {
        return (Shafaq[]) a.clone();
    }
}
