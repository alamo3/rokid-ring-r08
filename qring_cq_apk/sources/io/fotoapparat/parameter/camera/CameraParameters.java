package io.fotoapparat.parameter.camera;

import io.fotoapparat.parameter.AntiBandingMode;
import io.fotoapparat.parameter.Flash;
import io.fotoapparat.parameter.FocusMode;
import io.fotoapparat.parameter.FpsRange;
import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.util.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b%\u0010$Jl\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b(\u0010\u001bJ\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b7\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001eR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010$R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bD\u0010B\u001a\u0004\bE\u0010$¨\u0006F"}, d2 = {"Lio/fotoapparat/parameter/camera/CameraParameters;", "", "Lio/fotoapparat/parameter/Flash;", "flashMode", "Lio/fotoapparat/parameter/FocusMode;", "focusMode", "", "jpegQuality", "exposureCompensation", "Lio/fotoapparat/parameter/FpsRange;", "previewFpsRange", "Lio/fotoapparat/parameter/AntiBandingMode;", "antiBandingMode", "sensorSensitivity", "Lio/fotoapparat/parameter/Resolution;", "pictureResolution", "previewResolution", "<init>", "(Lio/fotoapparat/parameter/Flash;Lio/fotoapparat/parameter/FocusMode;IILio/fotoapparat/parameter/FpsRange;Lio/fotoapparat/parameter/AntiBandingMode;Ljava/lang/Integer;Lio/fotoapparat/parameter/Resolution;Lio/fotoapparat/parameter/Resolution;)V", "", "toString", "()Ljava/lang/String;", "component1", "()Lio/fotoapparat/parameter/Flash;", "component2", "()Lio/fotoapparat/parameter/FocusMode;", "component3", "()I", "component4", "component5", "()Lio/fotoapparat/parameter/FpsRange;", "component6", "()Lio/fotoapparat/parameter/AntiBandingMode;", "component7", "()Ljava/lang/Integer;", "component8", "()Lio/fotoapparat/parameter/Resolution;", "component9", "copy", "(Lio/fotoapparat/parameter/Flash;Lio/fotoapparat/parameter/FocusMode;IILio/fotoapparat/parameter/FpsRange;Lio/fotoapparat/parameter/AntiBandingMode;Ljava/lang/Integer;Lio/fotoapparat/parameter/Resolution;Lio/fotoapparat/parameter/Resolution;)Lio/fotoapparat/parameter/camera/CameraParameters;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/fotoapparat/parameter/Flash;", "getFlashMode", "b", "Lio/fotoapparat/parameter/FocusMode;", "getFocusMode", "c", "I", "getJpegQuality", "d", "getExposureCompensation", "e", "Lio/fotoapparat/parameter/FpsRange;", "getPreviewFpsRange", "f", "Lio/fotoapparat/parameter/AntiBandingMode;", "getAntiBandingMode", "g", "Ljava/lang/Integer;", "getSensorSensitivity", "h", "Lio/fotoapparat/parameter/Resolution;", "getPictureResolution", "i", "getPreviewResolution", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class CameraParameters {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Flash flashMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FocusMode focusMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int jpegQuality;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int exposureCompensation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FpsRange previewFpsRange;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final AntiBandingMode antiBandingMode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Integer sensorSensitivity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Resolution pictureResolution;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Resolution previewResolution;

    public CameraParameters(@NotNull Flash flashMode, @NotNull FocusMode focusMode, int i, int i2, @NotNull FpsRange previewFpsRange, @NotNull AntiBandingMode antiBandingMode, @Nullable Integer num, @NotNull Resolution pictureResolution, @NotNull Resolution previewResolution) {
        Intrinsics.checkParameterIsNotNull(flashMode, "flashMode");
        Intrinsics.checkParameterIsNotNull(focusMode, "focusMode");
        Intrinsics.checkParameterIsNotNull(previewFpsRange, "previewFpsRange");
        Intrinsics.checkParameterIsNotNull(antiBandingMode, "antiBandingMode");
        Intrinsics.checkParameterIsNotNull(pictureResolution, "pictureResolution");
        Intrinsics.checkParameterIsNotNull(previewResolution, "previewResolution");
        this.flashMode = flashMode;
        this.focusMode = focusMode;
        this.jpegQuality = i;
        this.exposureCompensation = i2;
        this.previewFpsRange = previewFpsRange;
        this.antiBandingMode = antiBandingMode;
        this.sensorSensitivity = num;
        this.pictureResolution = pictureResolution;
        this.previewResolution = previewResolution;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Flash getFlashMode() {
        return this.flashMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FocusMode getFocusMode() {
        return this.focusMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getJpegQuality() {
        return this.jpegQuality;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExposureCompensation() {
        return this.exposureCompensation;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FpsRange getPreviewFpsRange() {
        return this.previewFpsRange;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AntiBandingMode getAntiBandingMode() {
        return this.antiBandingMode;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSensorSensitivity() {
        return this.sensorSensitivity;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Resolution getPictureResolution() {
        return this.pictureResolution;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Resolution getPreviewResolution() {
        return this.previewResolution;
    }

    @NotNull
    public final CameraParameters copy(@NotNull Flash flashMode, @NotNull FocusMode focusMode, int jpegQuality, int exposureCompensation, @NotNull FpsRange previewFpsRange, @NotNull AntiBandingMode antiBandingMode, @Nullable Integer sensorSensitivity, @NotNull Resolution pictureResolution, @NotNull Resolution previewResolution) {
        Intrinsics.checkParameterIsNotNull(flashMode, "flashMode");
        Intrinsics.checkParameterIsNotNull(focusMode, "focusMode");
        Intrinsics.checkParameterIsNotNull(previewFpsRange, "previewFpsRange");
        Intrinsics.checkParameterIsNotNull(antiBandingMode, "antiBandingMode");
        Intrinsics.checkParameterIsNotNull(pictureResolution, "pictureResolution");
        Intrinsics.checkParameterIsNotNull(previewResolution, "previewResolution");
        return new CameraParameters(flashMode, focusMode, jpegQuality, exposureCompensation, previewFpsRange, antiBandingMode, sensorSensitivity, pictureResolution, previewResolution);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraParameters)) {
            return false;
        }
        CameraParameters cameraParameters = (CameraParameters) other;
        return Intrinsics.areEqual(this.flashMode, cameraParameters.flashMode) && Intrinsics.areEqual(this.focusMode, cameraParameters.focusMode) && this.jpegQuality == cameraParameters.jpegQuality && this.exposureCompensation == cameraParameters.exposureCompensation && Intrinsics.areEqual(this.previewFpsRange, cameraParameters.previewFpsRange) && Intrinsics.areEqual(this.antiBandingMode, cameraParameters.antiBandingMode) && Intrinsics.areEqual(this.sensorSensitivity, cameraParameters.sensorSensitivity) && Intrinsics.areEqual(this.pictureResolution, cameraParameters.pictureResolution) && Intrinsics.areEqual(this.previewResolution, cameraParameters.previewResolution);
    }

    @NotNull
    public final AntiBandingMode getAntiBandingMode() {
        return this.antiBandingMode;
    }

    public final int getExposureCompensation() {
        return this.exposureCompensation;
    }

    @NotNull
    public final Flash getFlashMode() {
        return this.flashMode;
    }

    @NotNull
    public final FocusMode getFocusMode() {
        return this.focusMode;
    }

    public final int getJpegQuality() {
        return this.jpegQuality;
    }

    @NotNull
    public final Resolution getPictureResolution() {
        return this.pictureResolution;
    }

    @NotNull
    public final FpsRange getPreviewFpsRange() {
        return this.previewFpsRange;
    }

    @NotNull
    public final Resolution getPreviewResolution() {
        return this.previewResolution;
    }

    @Nullable
    public final Integer getSensorSensitivity() {
        return this.sensorSensitivity;
    }

    public int hashCode() {
        Flash flash = this.flashMode;
        int iHashCode = (flash != null ? flash.hashCode() : 0) * 31;
        FocusMode focusMode = this.focusMode;
        int iHashCode2 = (((((iHashCode + (focusMode != null ? focusMode.hashCode() : 0)) * 31) + this.jpegQuality) * 31) + this.exposureCompensation) * 31;
        FpsRange fpsRange = this.previewFpsRange;
        int iHashCode3 = (iHashCode2 + (fpsRange != null ? fpsRange.hashCode() : 0)) * 31;
        AntiBandingMode antiBandingMode = this.antiBandingMode;
        int iHashCode4 = (iHashCode3 + (antiBandingMode != null ? antiBandingMode.hashCode() : 0)) * 31;
        Integer num = this.sensorSensitivity;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        Resolution resolution = this.pictureResolution;
        int iHashCode6 = (iHashCode5 + (resolution != null ? resolution.hashCode() : 0)) * 31;
        Resolution resolution2 = this.previewResolution;
        return iHashCode6 + (resolution2 != null ? resolution2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CameraParameters" + StringExtensionsKt.getLineSeparator() + "flashMode:" + StringExtensionsKt.wrap(this.flashMode) + "focusMode:" + StringExtensionsKt.wrap(this.focusMode) + "jpegQuality:" + StringExtensionsKt.wrap(Integer.valueOf(this.jpegQuality)) + "exposureCompensation:" + StringExtensionsKt.wrap(Integer.valueOf(this.exposureCompensation)) + "previewFpsRange:" + StringExtensionsKt.wrap(this.previewFpsRange) + "antiBandingMode:" + StringExtensionsKt.wrap(this.antiBandingMode) + "sensorSensitivity:" + StringExtensionsKt.wrap(this.sensorSensitivity) + "pictureResolution:" + StringExtensionsKt.wrap(this.pictureResolution) + "previewResolution:" + StringExtensionsKt.wrap(this.previewResolution);
    }
}
