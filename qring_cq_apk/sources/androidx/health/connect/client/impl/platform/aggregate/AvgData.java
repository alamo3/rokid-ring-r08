package androidx.health.connect.client.impl.platform.aggregate;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u000b¨\u0006$"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/AvgData;", "", "", "count", "", "total", "<init>", "(ID)V", "value", "", "plusAssign", "(D)V", "average", "()D", "component1", "()I", "component2", "copy", "(ID)Landroidx/health/connect/client/impl/platform/aggregate/AvgData;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCount", "setCount", "(I)V", "b", "D", "getTotal", "setTotal", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AvgData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int count;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public double total;

    public AvgData() {
        this(0, 0.0d, 3, null);
    }

    public static /* synthetic */ AvgData copy$default(AvgData avgData, int i, double d, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = avgData.count;
        }
        if ((i2 & 2) != 0) {
            d = avgData.total;
        }
        return avgData.copy(i, d);
    }

    public final double average() {
        return this.total / ((double) this.count);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getTotal() {
        return this.total;
    }

    @NotNull
    public final AvgData copy(int count, double total) {
        return new AvgData(count, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvgData)) {
            return false;
        }
        AvgData avgData = (AvgData) other;
        return this.count == avgData.count && Double.compare(this.total, avgData.total) == 0;
    }

    public final int getCount() {
        return this.count;
    }

    public final double getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (Integer.hashCode(this.count) * 31) + Double.hashCode(this.total);
    }

    public final void plusAssign(double value) {
        this.count++;
        this.total += value;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setTotal(double d) {
        this.total = d;
    }

    @NotNull
    public String toString() {
        return "AvgData(count=" + this.count + ", total=" + this.total + ')';
    }

    public AvgData(int i, double d) {
        this.count = i;
        this.total = d;
    }

    public /* synthetic */ AvgData(int i, double d, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? 0.0d : d);
    }
}
