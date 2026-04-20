package io.fotoapparat.characteristic;

import io.fotoapparat.hardware.orientation.Orientation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\t\u0010\u0013¨\u0006("}, d2 = {"Lio/fotoapparat/characteristic/Characteristics;", "", "", "cameraId", "Lio/fotoapparat/characteristic/LensPosition;", "lensPosition", "Lio/fotoapparat/hardware/orientation/Orientation;", "cameraOrientation", "", "isMirrored", "<init>", "(ILio/fotoapparat/characteristic/LensPosition;Lio/fotoapparat/hardware/orientation/Orientation;Z)V", "component1", "()I", "component2", "()Lio/fotoapparat/characteristic/LensPosition;", "component3", "()Lio/fotoapparat/hardware/orientation/Orientation;", "component4", "()Z", "copy", "(ILio/fotoapparat/characteristic/LensPosition;Lio/fotoapparat/hardware/orientation/Orientation;Z)Lio/fotoapparat/characteristic/Characteristics;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCameraId", "b", "Lio/fotoapparat/characteristic/LensPosition;", "getLensPosition", "c", "Lio/fotoapparat/hardware/orientation/Orientation;", "getCameraOrientation", "d", "Z", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class Characteristics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int cameraId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final LensPosition lensPosition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Orientation cameraOrientation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isMirrored;

    public Characteristics(int i, @NotNull LensPosition lensPosition, @NotNull Orientation cameraOrientation, boolean z) {
        Intrinsics.checkParameterIsNotNull(lensPosition, "lensPosition");
        Intrinsics.checkParameterIsNotNull(cameraOrientation, "cameraOrientation");
        this.cameraId = i;
        this.lensPosition = lensPosition;
        this.cameraOrientation = cameraOrientation;
        this.isMirrored = z;
    }

    @NotNull
    public static /* synthetic */ Characteristics copy$default(Characteristics characteristics, int i, LensPosition lensPosition, Orientation orientation, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = characteristics.cameraId;
        }
        if ((i2 & 2) != 0) {
            lensPosition = characteristics.lensPosition;
        }
        if ((i2 & 4) != 0) {
            orientation = characteristics.cameraOrientation;
        }
        if ((i2 & 8) != 0) {
            z = characteristics.isMirrored;
        }
        return characteristics.copy(i, lensPosition, orientation, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCameraId() {
        return this.cameraId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LensPosition getLensPosition() {
        return this.lensPosition;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Orientation getCameraOrientation() {
        return this.cameraOrientation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsMirrored() {
        return this.isMirrored;
    }

    @NotNull
    public final Characteristics copy(int cameraId, @NotNull LensPosition lensPosition, @NotNull Orientation cameraOrientation, boolean isMirrored) {
        Intrinsics.checkParameterIsNotNull(lensPosition, "lensPosition");
        Intrinsics.checkParameterIsNotNull(cameraOrientation, "cameraOrientation");
        return new Characteristics(cameraId, lensPosition, cameraOrientation, isMirrored);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Characteristics)) {
            return false;
        }
        Characteristics characteristics = (Characteristics) other;
        return this.cameraId == characteristics.cameraId && Intrinsics.areEqual(this.lensPosition, characteristics.lensPosition) && Intrinsics.areEqual(this.cameraOrientation, characteristics.cameraOrientation) && this.isMirrored == characteristics.isMirrored;
    }

    public final int getCameraId() {
        return this.cameraId;
    }

    @NotNull
    public final Orientation getCameraOrientation() {
        return this.cameraOrientation;
    }

    @NotNull
    public final LensPosition getLensPosition() {
        return this.lensPosition;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        int i = this.cameraId * 31;
        LensPosition lensPosition = this.lensPosition;
        int iHashCode = (i + (lensPosition != null ? lensPosition.hashCode() : 0)) * 31;
        Orientation orientation = this.cameraOrientation;
        int iHashCode2 = (iHashCode + (orientation != null ? orientation.hashCode() : 0)) * 31;
        boolean z = this.isMirrored;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    public final boolean isMirrored() {
        return this.isMirrored;
    }

    @NotNull
    public String toString() {
        return "Characteristics(cameraId=" + this.cameraId + ", lensPosition=" + this.lensPosition + ", cameraOrientation=" + this.cameraOrientation + ", isMirrored=" + this.isMirrored + ")";
    }
}
