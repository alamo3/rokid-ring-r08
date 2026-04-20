package io.fotoapparat.hardware.metering;

import io.fotoapparat.parameter.Resolution;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lio/fotoapparat/hardware/metering/FocalRequest;", "", "Lio/fotoapparat/hardware/metering/PointF;", "point", "Lio/fotoapparat/parameter/Resolution;", "previewResolution", "<init>", "(Lio/fotoapparat/hardware/metering/PointF;Lio/fotoapparat/parameter/Resolution;)V", "component1", "()Lio/fotoapparat/hardware/metering/PointF;", "component2", "()Lio/fotoapparat/parameter/Resolution;", "copy", "(Lio/fotoapparat/hardware/metering/PointF;Lio/fotoapparat/parameter/Resolution;)Lio/fotoapparat/hardware/metering/FocalRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/fotoapparat/hardware/metering/PointF;", "getPoint", "b", "Lio/fotoapparat/parameter/Resolution;", "getPreviewResolution", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class FocalRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final PointF point;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Resolution previewResolution;

    public FocalRequest(@NotNull PointF point, @NotNull Resolution previewResolution) {
        Intrinsics.checkParameterIsNotNull(point, "point");
        Intrinsics.checkParameterIsNotNull(previewResolution, "previewResolution");
        this.point = point;
        this.previewResolution = previewResolution;
    }

    @NotNull
    public static /* synthetic */ FocalRequest copy$default(FocalRequest focalRequest, PointF pointF, Resolution resolution, int i, Object obj) {
        if ((i & 1) != 0) {
            pointF = focalRequest.point;
        }
        if ((i & 2) != 0) {
            resolution = focalRequest.previewResolution;
        }
        return focalRequest.copy(pointF, resolution);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PointF getPoint() {
        return this.point;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Resolution getPreviewResolution() {
        return this.previewResolution;
    }

    @NotNull
    public final FocalRequest copy(@NotNull PointF point, @NotNull Resolution previewResolution) {
        Intrinsics.checkParameterIsNotNull(point, "point");
        Intrinsics.checkParameterIsNotNull(previewResolution, "previewResolution");
        return new FocalRequest(point, previewResolution);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FocalRequest)) {
            return false;
        }
        FocalRequest focalRequest = (FocalRequest) other;
        return Intrinsics.areEqual(this.point, focalRequest.point) && Intrinsics.areEqual(this.previewResolution, focalRequest.previewResolution);
    }

    @NotNull
    public final PointF getPoint() {
        return this.point;
    }

    @NotNull
    public final Resolution getPreviewResolution() {
        return this.previewResolution;
    }

    public int hashCode() {
        PointF pointF = this.point;
        int iHashCode = (pointF != null ? pointF.hashCode() : 0) * 31;
        Resolution resolution = this.previewResolution;
        return iHashCode + (resolution != null ? resolution.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FocalRequest(point=" + this.point + ", previewResolution=" + this.previewResolution + ")";
    }
}
