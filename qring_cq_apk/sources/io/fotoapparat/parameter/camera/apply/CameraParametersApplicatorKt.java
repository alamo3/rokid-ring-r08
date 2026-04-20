package io.fotoapparat.parameter.camera.apply;

import android.hardware.Camera;
import io.fotoapparat.parameter.AntiBandingMode;
import io.fotoapparat.parameter.Flash;
import io.fotoapparat.parameter.FocusMode;
import io.fotoapparat.parameter.FpsRange;
import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.parameter.camera.CameraParameters;
import io.fotoapparat.parameter.camera.convert.AntiBandingConverterKt;
import io.fotoapparat.parameter.camera.convert.FlashConverterKt;
import io.fotoapparat.parameter.camera.convert.FocusModeConverterKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00060\u0001R\u00020\u0002*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a \u0010\u0004\u001a\u00020\u0006*\u00020\t2\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0004\u0010\n\u001a \u0010\u0004\u001a\u00020\u0006*\u00020\u000b2\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0004\u0010\f\u001a \u0010\u000e\u001a\u00020\u0006*\u00020\r2\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u000e\u0010\u000f\u001a \u0010\u0010\u001a\u00020\u0006*\u00020\r2\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0010\u0010\u000f\u001a \u0010\u0004\u001a\u00020\u0006*\u00020\u00112\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0004\u0010\u0012\u001a \u0010\u0004\u001a\u00020\u0006*\u00020\u00132\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0004\u0010\u0014\u001a\"\u0010\u0015\u001a\u00020\u0006*\u0004\u0018\u00010\r2\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a \u0010\u0018\u001a\u00020\u0006*\u00020\u00172\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u0018\u0010\u0019\u001a \u0010\u001a\u001a\u00020\u0006*\u00020\u00172\n\u0010\u0003\u001a\u00060\u0001R\u00020\u0002H\u0082\u0004¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00060\u0001R\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lio/fotoapparat/parameter/camera/CameraParameters;", "Landroid/hardware/Camera$Parameters;", "Landroid/hardware/Camera;", "parameters", "applyInto", "(Lio/fotoapparat/parameter/camera/CameraParameters;Landroid/hardware/Camera$Parameters;)Landroid/hardware/Camera$Parameters;", "", "tryApplyInto", "(Lio/fotoapparat/parameter/camera/CameraParameters;Landroid/hardware/Camera$Parameters;)V", "Lio/fotoapparat/parameter/Flash;", "(Lio/fotoapparat/parameter/Flash;Landroid/hardware/Camera$Parameters;)V", "Lio/fotoapparat/parameter/FocusMode;", "(Lio/fotoapparat/parameter/FocusMode;Landroid/hardware/Camera$Parameters;)V", "", "applyJpegQualityInto", "(ILandroid/hardware/Camera$Parameters;)V", "applyExposureCompensationInto", "Lio/fotoapparat/parameter/AntiBandingMode;", "(Lio/fotoapparat/parameter/AntiBandingMode;Landroid/hardware/Camera$Parameters;)V", "Lio/fotoapparat/parameter/FpsRange;", "(Lio/fotoapparat/parameter/FpsRange;Landroid/hardware/Camera$Parameters;)V", "applySensitivityInto", "(Ljava/lang/Integer;Landroid/hardware/Camera$Parameters;)V", "Lio/fotoapparat/parameter/Resolution;", "applyPreviewInto", "(Lio/fotoapparat/parameter/Resolution;Landroid/hardware/Camera$Parameters;)V", "applyPictureResolutionInto", "", "findSensitivityKey", "(Landroid/hardware/Camera$Parameters;)Ljava/lang/String;", "", "a", "Ljava/util/List;", "currentSensitivityKeys", "fotoapparat_release"}, k = 2, mv = {1, 4, 0})
public final class CameraParametersApplicatorKt {
    public static final List a = CollectionsKt.listOf((Object[]) new String[]{"iso", "iso-speed", "nv-picture-iso"});

    private static final void applyExposureCompensationInto(int i, Camera.Parameters parameters) {
        parameters.setExposureCompensation(i);
    }

    @NotNull
    public static final Camera.Parameters applyInto(@NotNull CameraParameters receiver$0, @NotNull Camera.Parameters parameters) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(parameters, "parameters");
        tryApplyInto(receiver$0, parameters);
        return parameters;
    }

    private static final void applyJpegQualityInto(int i, Camera.Parameters parameters) {
        parameters.setJpegQuality(i);
    }

    private static final void applyPictureResolutionInto(@NotNull Resolution resolution, Camera.Parameters parameters) {
        parameters.setPictureSize(resolution.width, resolution.height);
    }

    private static final void applyPreviewInto(@NotNull Resolution resolution, Camera.Parameters parameters) {
        parameters.setPreviewSize(resolution.width, resolution.height);
    }

    private static final void applySensitivityInto(@Nullable Integer num, Camera.Parameters parameters) {
        if (num != null) {
            int iIntValue = num.intValue();
            String strFindSensitivityKey = findSensitivityKey(parameters);
            if (strFindSensitivityKey != null) {
                parameters.set(strFindSensitivityKey, iIntValue);
            }
        }
    }

    private static final String findSensitivityKey(@NotNull Camera.Parameters parameters) {
        Object next;
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (parameters.get((String) next) != null) {
                break;
            }
        }
        return (String) next;
    }

    private static final void tryApplyInto(@NotNull CameraParameters cameraParameters, Camera.Parameters parameters) {
        applyInto(cameraParameters.getFlashMode(), parameters);
        applyInto(cameraParameters.getFocusMode(), parameters);
        applyJpegQualityInto(cameraParameters.getJpegQuality(), parameters);
        applyExposureCompensationInto(cameraParameters.getExposureCompensation(), parameters);
        applyInto(cameraParameters.getAntiBandingMode(), parameters);
        applyInto(cameraParameters.getPreviewFpsRange(), parameters);
        applyPreviewInto(cameraParameters.getPreviewResolution(), parameters);
        applySensitivityInto(cameraParameters.getSensorSensitivity(), parameters);
        applyPictureResolutionInto(cameraParameters.getPictureResolution(), parameters);
    }

    private static final void applyInto(@NotNull Flash flash, Camera.Parameters parameters) {
        parameters.setFlashMode(FlashConverterKt.toCode(flash));
    }

    private static final void applyInto(@NotNull FocusMode focusMode, Camera.Parameters parameters) {
        parameters.setFocusMode(FocusModeConverterKt.toCode(focusMode));
    }

    private static final void applyInto(@NotNull AntiBandingMode antiBandingMode, Camera.Parameters parameters) {
        parameters.setAntibanding(AntiBandingConverterKt.toCode(antiBandingMode));
    }

    private static final void applyInto(@NotNull FpsRange fpsRange, Camera.Parameters parameters) {
        parameters.setPreviewFpsRange(fpsRange.getMin(), fpsRange.getMax());
    }
}
