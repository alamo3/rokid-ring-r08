package io.fotoapparat.parameter;

import kotlin.Metadata;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0096\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u000fR\u0011\u0010 \u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b \u0010\rR\u0014\u0010#\u001a\u00020\u00038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006&"}, d2 = {"Lio/fotoapparat/parameter/FpsRange;", "Lio/fotoapparat/parameter/Parameter;", "Lkotlin/ranges/ClosedRange;", "", "min", "max", "<init>", "(II)V", "value", "", "contains", "(I)Z", "isEmpty", "()Z", "component1", "()I", "component2", "copy", "(II)Lio/fotoapparat/parameter/FpsRange;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getMin", "b", "getMax", "isFixed", "getEndInclusive", "()Ljava/lang/Integer;", "endInclusive", "getStart", "start", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class FpsRange implements Parameter, ClosedRange<Integer> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int min;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int max;
    public final /* synthetic */ IntRange c;

    public FpsRange(int i, int i2) {
        this.c = new IntRange(i, i2);
        this.min = i;
        this.max = i2;
    }

    @NotNull
    public static /* synthetic */ FpsRange copy$default(FpsRange fpsRange, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fpsRange.min;
        }
        if ((i3 & 2) != 0) {
            i2 = fpsRange.max;
        }
        return fpsRange.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    public boolean contains(int value) {
        return this.c.contains(value);
    }

    @NotNull
    public final FpsRange copy(int min, int max) {
        return new FpsRange(min, max);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FpsRange)) {
            return false;
        }
        FpsRange fpsRange = (FpsRange) other;
        return this.min == fpsRange.min && this.max == fpsRange.max;
    }

    @Override // kotlin.ranges.ClosedRange
    @NotNull
    public Integer getEndInclusive() {
        return this.c.getEndInclusive();
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    @Override // kotlin.ranges.ClosedRange
    @NotNull
    public Integer getStart() {
        return this.c.getStart();
    }

    public int hashCode() {
        return (this.min * 31) + this.max;
    }

    @Override // kotlin.ranges.ClosedRange
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    public final boolean isFixed() {
        return this.max == this.min;
    }

    @NotNull
    public String toString() {
        return "FpsRange(min=" + this.min + ", max=" + this.max + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).intValue());
    }
}
