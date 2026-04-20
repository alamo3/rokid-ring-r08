package io.fotoapparat.capability;

import io.fotoapparat.parameter.AntiBandingMode;
import io.fotoapparat.parameter.Flash;
import io.fotoapparat.parameter.FocusMode;
import io.fotoapparat.parameter.FpsRange;
import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.parameter.Zoom;
import io.fotoapparat.util.StringExtensionsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b*\u0010)J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004HÆ\u0003¢\u0006\u0004\b+\u0010!J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004HÆ\u0003¢\u0006\u0004\b,\u0010!J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004HÆ\u0003¢\u0006\u0004\b-\u0010!J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004HÆ\u0003¢\u0006\u0004\b.\u0010!J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004HÆ\u0003¢\u0006\u0004\b/\u0010!J¼\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b2\u0010&J\u001a\u00104\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b<\u0010:\u001a\u0004\b=\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010$R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010&R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bD\u0010B\u001a\u0004\bE\u0010&R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010)R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bI\u0010G\u001a\u0004\bJ\u0010)R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\bK\u0010:\u001a\u0004\bL\u0010!R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\bM\u0010:\u001a\u0004\bN\u0010!R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bO\u0010:\u001a\u0004\bP\u0010!R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010:\u001a\u0004\bR\u0010!R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\bS\u0010:\u001a\u0004\bT\u0010!¨\u0006U"}, d2 = {"Lio/fotoapparat/capability/Capabilities;", "", "Lio/fotoapparat/parameter/Zoom;", "zoom", "", "Lio/fotoapparat/parameter/Flash;", "flashModes", "Lio/fotoapparat/parameter/FocusMode;", "focusModes", "", "canSmoothZoom", "", "maxFocusAreas", "maxMeteringAreas", "Lkotlin/ranges/IntRange;", "jpegQualityRange", "exposureCompensationRange", "Lio/fotoapparat/parameter/FpsRange;", "previewFpsRanges", "Lio/fotoapparat/parameter/AntiBandingMode;", "antiBandingModes", "Lio/fotoapparat/parameter/Resolution;", "pictureResolutions", "previewResolutions", "sensorSensitivities", "<init>", "(Lio/fotoapparat/parameter/Zoom;Ljava/util/Set;Ljava/util/Set;ZIILkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "", "toString", "()Ljava/lang/String;", "component1", "()Lio/fotoapparat/parameter/Zoom;", "component2", "()Ljava/util/Set;", "component3", "component4", "()Z", "component5", "()I", "component6", "component7", "()Lkotlin/ranges/IntRange;", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lio/fotoapparat/parameter/Zoom;Ljava/util/Set;Ljava/util/Set;ZIILkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)Lio/fotoapparat/capability/Capabilities;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/fotoapparat/parameter/Zoom;", "getZoom", "b", "Ljava/util/Set;", "getFlashModes", "c", "getFocusModes", "d", "Z", "getCanSmoothZoom", "e", "I", "getMaxFocusAreas", "f", "getMaxMeteringAreas", "g", "Lkotlin/ranges/IntRange;", "getJpegQualityRange", "h", "getExposureCompensationRange", "i", "getPreviewFpsRanges", "j", "getAntiBandingModes", "k", "getPictureResolutions", "l", "getPreviewResolutions", "m", "getSensorSensitivities", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class Capabilities {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Zoom zoom;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set flashModes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Set focusModes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean canSmoothZoom;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int maxFocusAreas;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int maxMeteringAreas;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final IntRange jpegQualityRange;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final IntRange exposureCompensationRange;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Set previewFpsRanges;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Set antiBandingModes;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Set pictureResolutions;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Set previewResolutions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Set sensorSensitivities;

    public Capabilities(@NotNull Zoom zoom, @NotNull Set<? extends Flash> flashModes, @NotNull Set<? extends FocusMode> focusModes, boolean z, int i, int i2, @NotNull IntRange jpegQualityRange, @NotNull IntRange exposureCompensationRange, @NotNull Set<FpsRange> previewFpsRanges, @NotNull Set<? extends AntiBandingMode> antiBandingModes, @NotNull Set<Resolution> pictureResolutions, @NotNull Set<Resolution> previewResolutions, @NotNull Set<Integer> sensorSensitivities) {
        Intrinsics.checkParameterIsNotNull(zoom, "zoom");
        Intrinsics.checkParameterIsNotNull(flashModes, "flashModes");
        Intrinsics.checkParameterIsNotNull(focusModes, "focusModes");
        Intrinsics.checkParameterIsNotNull(jpegQualityRange, "jpegQualityRange");
        Intrinsics.checkParameterIsNotNull(exposureCompensationRange, "exposureCompensationRange");
        Intrinsics.checkParameterIsNotNull(previewFpsRanges, "previewFpsRanges");
        Intrinsics.checkParameterIsNotNull(antiBandingModes, "antiBandingModes");
        Intrinsics.checkParameterIsNotNull(pictureResolutions, "pictureResolutions");
        Intrinsics.checkParameterIsNotNull(previewResolutions, "previewResolutions");
        Intrinsics.checkParameterIsNotNull(sensorSensitivities, "sensorSensitivities");
        this.zoom = zoom;
        this.flashModes = flashModes;
        this.focusModes = focusModes;
        this.canSmoothZoom = z;
        this.maxFocusAreas = i;
        this.maxMeteringAreas = i2;
        this.jpegQualityRange = jpegQualityRange;
        this.exposureCompensationRange = exposureCompensationRange;
        this.previewFpsRanges = previewFpsRanges;
        this.antiBandingModes = antiBandingModes;
        this.pictureResolutions = pictureResolutions;
        this.previewResolutions = previewResolutions;
        this.sensorSensitivities = sensorSensitivities;
        if (flashModes.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + Flash.class.getSimpleName() + ">.");
        }
        if (focusModes.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + FocusMode.class.getSimpleName() + ">.");
        }
        if (antiBandingModes.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + AntiBandingMode.class.getSimpleName() + ">.");
        }
        if (previewFpsRanges.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + FpsRange.class.getSimpleName() + ">.");
        }
        if (pictureResolutions.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + Resolution.class.getSimpleName() + ">.");
        }
        if (previewResolutions.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + Resolution.class.getSimpleName() + ">.");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Zoom getZoom() {
        return this.zoom;
    }

    @NotNull
    public final Set<AntiBandingMode> component10() {
        return this.antiBandingModes;
    }

    @NotNull
    public final Set<Resolution> component11() {
        return this.pictureResolutions;
    }

    @NotNull
    public final Set<Resolution> component12() {
        return this.previewResolutions;
    }

    @NotNull
    public final Set<Integer> component13() {
        return this.sensorSensitivities;
    }

    @NotNull
    public final Set<Flash> component2() {
        return this.flashModes;
    }

    @NotNull
    public final Set<FocusMode> component3() {
        return this.focusModes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCanSmoothZoom() {
        return this.canSmoothZoom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxFocusAreas() {
        return this.maxFocusAreas;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxMeteringAreas() {
        return this.maxMeteringAreas;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final IntRange getJpegQualityRange() {
        return this.jpegQualityRange;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final IntRange getExposureCompensationRange() {
        return this.exposureCompensationRange;
    }

    @NotNull
    public final Set<FpsRange> component9() {
        return this.previewFpsRanges;
    }

    @NotNull
    public final Capabilities copy(@NotNull Zoom zoom, @NotNull Set<? extends Flash> flashModes, @NotNull Set<? extends FocusMode> focusModes, boolean canSmoothZoom, int maxFocusAreas, int maxMeteringAreas, @NotNull IntRange jpegQualityRange, @NotNull IntRange exposureCompensationRange, @NotNull Set<FpsRange> previewFpsRanges, @NotNull Set<? extends AntiBandingMode> antiBandingModes, @NotNull Set<Resolution> pictureResolutions, @NotNull Set<Resolution> previewResolutions, @NotNull Set<Integer> sensorSensitivities) {
        Intrinsics.checkParameterIsNotNull(zoom, "zoom");
        Intrinsics.checkParameterIsNotNull(flashModes, "flashModes");
        Intrinsics.checkParameterIsNotNull(focusModes, "focusModes");
        Intrinsics.checkParameterIsNotNull(jpegQualityRange, "jpegQualityRange");
        Intrinsics.checkParameterIsNotNull(exposureCompensationRange, "exposureCompensationRange");
        Intrinsics.checkParameterIsNotNull(previewFpsRanges, "previewFpsRanges");
        Intrinsics.checkParameterIsNotNull(antiBandingModes, "antiBandingModes");
        Intrinsics.checkParameterIsNotNull(pictureResolutions, "pictureResolutions");
        Intrinsics.checkParameterIsNotNull(previewResolutions, "previewResolutions");
        Intrinsics.checkParameterIsNotNull(sensorSensitivities, "sensorSensitivities");
        return new Capabilities(zoom, flashModes, focusModes, canSmoothZoom, maxFocusAreas, maxMeteringAreas, jpegQualityRange, exposureCompensationRange, previewFpsRanges, antiBandingModes, pictureResolutions, previewResolutions, sensorSensitivities);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Capabilities)) {
            return false;
        }
        Capabilities capabilities = (Capabilities) other;
        return Intrinsics.areEqual(this.zoom, capabilities.zoom) && Intrinsics.areEqual(this.flashModes, capabilities.flashModes) && Intrinsics.areEqual(this.focusModes, capabilities.focusModes) && this.canSmoothZoom == capabilities.canSmoothZoom && this.maxFocusAreas == capabilities.maxFocusAreas && this.maxMeteringAreas == capabilities.maxMeteringAreas && Intrinsics.areEqual(this.jpegQualityRange, capabilities.jpegQualityRange) && Intrinsics.areEqual(this.exposureCompensationRange, capabilities.exposureCompensationRange) && Intrinsics.areEqual(this.previewFpsRanges, capabilities.previewFpsRanges) && Intrinsics.areEqual(this.antiBandingModes, capabilities.antiBandingModes) && Intrinsics.areEqual(this.pictureResolutions, capabilities.pictureResolutions) && Intrinsics.areEqual(this.previewResolutions, capabilities.previewResolutions) && Intrinsics.areEqual(this.sensorSensitivities, capabilities.sensorSensitivities);
    }

    @NotNull
    public final Set<AntiBandingMode> getAntiBandingModes() {
        return this.antiBandingModes;
    }

    public final boolean getCanSmoothZoom() {
        return this.canSmoothZoom;
    }

    @NotNull
    public final IntRange getExposureCompensationRange() {
        return this.exposureCompensationRange;
    }

    @NotNull
    public final Set<Flash> getFlashModes() {
        return this.flashModes;
    }

    @NotNull
    public final Set<FocusMode> getFocusModes() {
        return this.focusModes;
    }

    @NotNull
    public final IntRange getJpegQualityRange() {
        return this.jpegQualityRange;
    }

    public final int getMaxFocusAreas() {
        return this.maxFocusAreas;
    }

    public final int getMaxMeteringAreas() {
        return this.maxMeteringAreas;
    }

    @NotNull
    public final Set<Resolution> getPictureResolutions() {
        return this.pictureResolutions;
    }

    @NotNull
    public final Set<FpsRange> getPreviewFpsRanges() {
        return this.previewFpsRanges;
    }

    @NotNull
    public final Set<Resolution> getPreviewResolutions() {
        return this.previewResolutions;
    }

    @NotNull
    public final Set<Integer> getSensorSensitivities() {
        return this.sensorSensitivities;
    }

    @NotNull
    public final Zoom getZoom() {
        return this.zoom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public int hashCode() {
        Zoom zoom = this.zoom;
        int iHashCode = (zoom != null ? zoom.hashCode() : 0) * 31;
        Set set = this.flashModes;
        int iHashCode2 = (iHashCode + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.focusModes;
        int iHashCode3 = (iHashCode2 + (set2 != null ? set2.hashCode() : 0)) * 31;
        boolean z = this.canSmoothZoom;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (((((iHashCode3 + r2) * 31) + this.maxFocusAreas) * 31) + this.maxMeteringAreas) * 31;
        IntRange intRange = this.jpegQualityRange;
        int iHashCode4 = (i + (intRange != null ? intRange.hashCode() : 0)) * 31;
        IntRange intRange2 = this.exposureCompensationRange;
        int iHashCode5 = (iHashCode4 + (intRange2 != null ? intRange2.hashCode() : 0)) * 31;
        Set set3 = this.previewFpsRanges;
        int iHashCode6 = (iHashCode5 + (set3 != null ? set3.hashCode() : 0)) * 31;
        Set set4 = this.antiBandingModes;
        int iHashCode7 = (iHashCode6 + (set4 != null ? set4.hashCode() : 0)) * 31;
        Set set5 = this.pictureResolutions;
        int iHashCode8 = (iHashCode7 + (set5 != null ? set5.hashCode() : 0)) * 31;
        Set set6 = this.previewResolutions;
        int iHashCode9 = (iHashCode8 + (set6 != null ? set6.hashCode() : 0)) * 31;
        Set set7 = this.sensorSensitivities;
        return iHashCode9 + (set7 != null ? set7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Capabilities" + StringExtensionsKt.getLineSeparator() + "zoom:" + StringExtensionsKt.wrap(this.zoom) + "flashModes:" + StringExtensionsKt.wrap((Set<? extends Object>) this.flashModes) + "focusModes:" + StringExtensionsKt.wrap((Set<? extends Object>) this.focusModes) + "canSmoothZoom:" + StringExtensionsKt.wrap(Boolean.valueOf(this.canSmoothZoom)) + "maxFocusAreas:" + StringExtensionsKt.wrap(Integer.valueOf(this.maxFocusAreas)) + "maxMeteringAreas:" + StringExtensionsKt.wrap(Integer.valueOf(this.maxMeteringAreas)) + "jpegQualityRange:" + StringExtensionsKt.wrap(this.jpegQualityRange) + "exposureCompensationRange:" + StringExtensionsKt.wrap(this.exposureCompensationRange) + "antiBandingModes:" + StringExtensionsKt.wrap((Set<? extends Object>) this.antiBandingModes) + "previewFpsRanges:" + StringExtensionsKt.wrap((Set<? extends Object>) this.previewFpsRanges) + "pictureResolutions:" + StringExtensionsKt.wrap((Set<? extends Object>) this.pictureResolutions) + "previewResolutions:" + StringExtensionsKt.wrap((Set<? extends Object>) this.previewResolutions) + "sensorSensitivities:" + StringExtensionsKt.wrap((Set<? extends Object>) this.sensorSensitivities);
    }
}
