package com.batoulapps.adhan2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/batoulapps/adhan2/HighLatitudeRule;", "", "(Ljava/lang/String;I)V", "MIDDLE_OF_THE_NIGHT", "SEVENTH_OF_THE_NIGHT", "TWILIGHT_ANGLE", "Companion", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HighLatitudeRule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final HighLatitudeRule MIDDLE_OF_THE_NIGHT = new HighLatitudeRule("MIDDLE_OF_THE_NIGHT", 0);
    public static final HighLatitudeRule SEVENTH_OF_THE_NIGHT = new HighLatitudeRule("SEVENTH_OF_THE_NIGHT", 1);
    public static final HighLatitudeRule TWILIGHT_ANGLE = new HighLatitudeRule("TWILIGHT_ANGLE", 2);
    public static final /* synthetic */ HighLatitudeRule[] a;
    public static final /* synthetic */ EnumEntries b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/batoulapps/adhan2/HighLatitudeRule$Companion;", "", "()V", "recommendedFor", "Lcom/batoulapps/adhan2/HighLatitudeRule;", "coordinates", "Lcom/batoulapps/adhan2/Coordinates;", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HighLatitudeRule recommendedFor(@NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            return coordinates.getLatitude() > 48.0d ? HighLatitudeRule.SEVENTH_OF_THE_NIGHT : HighLatitudeRule.MIDDLE_OF_THE_NIGHT;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ HighLatitudeRule[] $values() {
        return new HighLatitudeRule[]{MIDDLE_OF_THE_NIGHT, SEVENTH_OF_THE_NIGHT, TWILIGHT_ANGLE};
    }

    static {
        HighLatitudeRule[] highLatitudeRuleArr$values = $values();
        a = highLatitudeRuleArr$values;
        b = EnumEntriesKt.enumEntries(highLatitudeRuleArr$values);
        INSTANCE = new Companion(null);
    }

    private HighLatitudeRule(String str, int i) {
    }

    @NotNull
    public static EnumEntries<HighLatitudeRule> getEntries() {
        return b;
    }

    public static HighLatitudeRule valueOf(String str) {
        return (HighLatitudeRule) Enum.valueOf(HighLatitudeRule.class, str);
    }

    public static HighLatitudeRule[] values() {
        return (HighLatitudeRule[]) a.clone();
    }
}
