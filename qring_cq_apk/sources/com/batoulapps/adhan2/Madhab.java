package com.batoulapps.adhan2;

import com.batoulapps.adhan2.internal.ShadowLength;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/batoulapps/adhan2/Madhab;", "", "(Ljava/lang/String;I)V", "shadowLength", "Lcom/batoulapps/adhan2/internal/ShadowLength;", "getShadowLength", "()Lcom/batoulapps/adhan2/internal/ShadowLength;", "SHAFI", "HANAFI", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Madhab {
    public static final /* synthetic */ Madhab[] a;
    public static final /* synthetic */ EnumEntries b;
    public static final Madhab SHAFI = new Madhab("SHAFI", 0);
    public static final Madhab HANAFI = new Madhab("HANAFI", 1);

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Madhab.values().length];
            try {
                iArr[Madhab.SHAFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Madhab.HANAFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    private static final /* synthetic */ Madhab[] $values() {
        return new Madhab[]{SHAFI, HANAFI};
    }

    static {
        Madhab[] madhabArr$values = $values();
        a = madhabArr$values;
        b = EnumEntriesKt.enumEntries(madhabArr$values);
    }

    private Madhab(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Madhab> getEntries() {
        return b;
    }

    public static Madhab valueOf(String str) {
        return (Madhab) Enum.valueOf(Madhab.class, str);
    }

    public static Madhab[] values() {
        return (Madhab[]) a.clone();
    }

    @NotNull
    public final ShadowLength getShadowLength() {
        int i = WhenMappings.a[ordinal()];
        if (i == 1) {
            return ShadowLength.SINGLE;
        }
        if (i == 2) {
            return ShadowLength.DOUBLE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
