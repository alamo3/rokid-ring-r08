package androidx.health.connect.client.units;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u001f B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006!"}, d2 = {"Landroidx/health/connect/client/units/TemperatureDelta;", "", "", "value", "Landroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit;", "temperatureUnit", "<init>", "(DLandroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit;)V", "other", "", "compareTo", "(Landroidx/health/connect/client/units/TemperatureDelta;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "D", "b", "Landroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit;", "getCelsius", "()D", "inCelsius", "getFahrenheit", "inFahrenheit", "c", "Companion", "TemperatureUnit", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TemperatureDelta implements Comparable<TemperatureDelta> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TemperatureUnit temperatureUnit;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\b"}, d2 = {"Landroidx/health/connect/client/units/TemperatureDelta$Companion;", "", "()V", "celsius", "Landroidx/health/connect/client/units/TemperatureDelta;", "value", "", "fahrenheit", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TemperatureDelta celsius(double value) {
            return new TemperatureDelta(value, TemperatureUnit.CELSIUS, null);
        }

        @JvmStatic
        @NotNull
        public final TemperatureDelta fahrenheit(double value) {
            return new TemperatureDelta(value, TemperatureUnit.FAHRENHEIT, null);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit;", "", "(Ljava/lang/String;I)V", "title", "", "getTitle", "()Ljava/lang/String;", "CELSIUS", "FAHRENHEIT", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class TemperatureUnit {
        public static final TemperatureUnit CELSIUS = new CELSIUS("CELSIUS", 0);
        public static final TemperatureUnit FAHRENHEIT = new FAHRENHEIT("FAHRENHEIT", 1);
        public static final /* synthetic */ TemperatureUnit[] a = $values();

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit$CELSIUS;", "Landroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit;", "title", "", "getTitle", "()Ljava/lang/String;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class CELSIUS extends TemperatureUnit {

            @NotNull
            private final String title;

            public CELSIUS(String str, int i) {
                super(str, i, null);
                this.title = "Celsius";
            }

            @Override // androidx.health.connect.client.units.TemperatureDelta.TemperatureUnit
            @NotNull
            public String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit$FAHRENHEIT;", "Landroidx/health/connect/client/units/TemperatureDelta$TemperatureUnit;", "title", "", "getTitle", "()Ljava/lang/String;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class FAHRENHEIT extends TemperatureUnit {

            @NotNull
            private final String title;

            public FAHRENHEIT(String str, int i) {
                super(str, i, null);
                this.title = "Fahrenheit";
            }

            @Override // androidx.health.connect.client.units.TemperatureDelta.TemperatureUnit
            @NotNull
            public String getTitle() {
                return this.title;
            }
        }

        private static final /* synthetic */ TemperatureUnit[] $values() {
            return new TemperatureUnit[]{CELSIUS, FAHRENHEIT};
        }

        public /* synthetic */ TemperatureUnit(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static TemperatureUnit valueOf(String str) {
            return (TemperatureUnit) Enum.valueOf(TemperatureUnit.class, str);
        }

        public static TemperatureUnit[] values() {
            return (TemperatureUnit[]) a.clone();
        }

        @NotNull
        public abstract String getTitle();

        private TemperatureUnit(String str, int i) {
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TemperatureUnit.values().length];
            try {
                iArr[TemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ TemperatureDelta(double d, TemperatureUnit temperatureUnit, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, temperatureUnit);
    }

    @JvmStatic
    @NotNull
    public static final TemperatureDelta celsius(double d) {
        return INSTANCE.celsius(d);
    }

    @JvmStatic
    @NotNull
    public static final TemperatureDelta fahrenheit(double d) {
        return INSTANCE.fahrenheit(d);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemperatureDelta)) {
            return false;
        }
        TemperatureDelta temperatureDelta = (TemperatureDelta) other;
        return this.temperatureUnit == temperatureDelta.temperatureUnit ? this.value == temperatureDelta.value : getCelsius() == temperatureDelta.getCelsius();
    }

    @JvmName(name = "getCelsius")
    public final double getCelsius() {
        int i = WhenMappings.a[this.temperatureUnit.ordinal()];
        if (i == 1) {
            return this.value;
        }
        if (i == 2) {
            return this.value / 1.8d;
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmName(name = "getFahrenheit")
    public final double getFahrenheit() {
        int i = WhenMappings.a[this.temperatureUnit.ordinal()];
        if (i == 1) {
            return this.value * 1.8d;
        }
        if (i == 2) {
            return this.value;
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        return Double.hashCode(getCelsius());
    }

    @NotNull
    public String toString() {
        return this.value + ' ' + this.temperatureUnit.getTitle();
    }

    private TemperatureDelta(double d, TemperatureUnit temperatureUnit) {
        this.value = d;
        this.temperatureUnit = temperatureUnit;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull TemperatureDelta other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.temperatureUnit == other.temperatureUnit ? Double.compare(this.value, other.value) : Double.compare(getCelsius(), other.getCelsius());
    }
}
