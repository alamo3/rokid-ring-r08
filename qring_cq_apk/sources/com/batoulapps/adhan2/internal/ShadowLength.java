package com.batoulapps.adhan2.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/batoulapps/adhan2/internal/ShadowLength;", "", "shadowLength", "", "(Ljava/lang/String;ID)V", "getShadowLength", "()D", "SINGLE", "DOUBLE", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShadowLength {
    public static final /* synthetic */ ShadowLength[] a;
    public static final /* synthetic */ EnumEntries b;
    private final double shadowLength;
    public static final ShadowLength SINGLE = new ShadowLength("SINGLE", 0, 1.0d);
    public static final ShadowLength DOUBLE = new ShadowLength("DOUBLE", 1, 2.0d);

    private static final /* synthetic */ ShadowLength[] $values() {
        return new ShadowLength[]{SINGLE, DOUBLE};
    }

    static {
        ShadowLength[] shadowLengthArr$values = $values();
        a = shadowLengthArr$values;
        b = EnumEntriesKt.enumEntries(shadowLengthArr$values);
    }

    private ShadowLength(String str, int i, double d) {
        this.shadowLength = d;
    }

    @NotNull
    public static EnumEntries<ShadowLength> getEntries() {
        return b;
    }

    public static ShadowLength valueOf(String str) {
        return (ShadowLength) Enum.valueOf(ShadowLength.class, str);
    }

    public static ShadowLength[] values() {
        return (ShadowLength[]) a.clone();
    }

    public final double getShadowLength() {
        return this.shadowLength;
    }
}
