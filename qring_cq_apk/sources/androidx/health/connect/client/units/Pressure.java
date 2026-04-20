package androidx.health.connect.client.units;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/health/connect/client/units/Pressure;", "", "", "value", "<init>", "(D)V", "zero$connect_client_release", "()Landroidx/health/connect/client/units/Pressure;", "zero", "other", "", "compareTo", "(Landroidx/health/connect/client/units/Pressure;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "D", "getMillimetersOfMercury", "()D", "inMillimetersOfMercury", "b", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Pressure implements Comparable<Pressure> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Pressure c = new Pressure(0.0d);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double value;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/health/connect/client/units/Pressure$Companion;", "", "()V", "ZERO", "Landroidx/health/connect/client/units/Pressure;", "millimetersOfMercury", "value", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Pressure millimetersOfMercury(double value) {
            return new Pressure(value, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ Pressure(double d, DefaultConstructorMarker defaultConstructorMarker) {
        this(d);
    }

    @JvmStatic
    @NotNull
    public static final Pressure millimetersOfMercury(double d) {
        return INSTANCE.millimetersOfMercury(d);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Pressure) && this.value == ((Pressure) other).value;
    }

    @JvmName(name = "getMillimetersOfMercury")
    /* JADX INFO: renamed from: getMillimetersOfMercury, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        return Double.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return this.value + " mmHg";
    }

    @NotNull
    public final Pressure zero$connect_client_release() {
        return c;
    }

    private Pressure(double d) {
        this.value = d;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Pressure other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Double.compare(this.value, other.value);
    }
}
