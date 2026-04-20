package androidx.camera.core.impl;

import android.util.Size;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.CameraFilter;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ExperimentalZeroShutterLag;
import androidx.camera.core.ExposureState;
import androidx.camera.core.FocusMeteringAction;
import androidx.core.util.Preconditions;
import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface CameraInfoInternal extends CameraInfo {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default List lambda$getCameraSelector$0(List list) {
        String cameraId = getCameraId();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraInfo cameraInfo = (CameraInfo) it.next();
            Preconditions.checkArgument(cameraInfo instanceof CameraInfoInternal);
            if (((CameraInfoInternal) cameraInfo).getCameraId().equals(cameraId)) {
                return Collections.singletonList(cameraInfo);
            }
        }
        throw new IllegalStateException("Unable to find camera with id " + cameraId + " from list of available cameras.");
    }

    void addSessionCaptureCallback(@NonNull Executor executor, @NonNull CameraCaptureCallback cameraCaptureCallback);

    @NonNull
    Object getCameraCharacteristics();

    @NonNull
    String getCameraId();

    @NonNull
    Quirks getCameraQuirks();

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    default CameraSelector getCameraSelector() {
        return new CameraSelector.Builder().addCameraFilter(new CameraFilter() { // from class: com.realsil.sdk.bbpro.a0.d
            @Override // androidx.camera.core.CameraFilter
            public final List filter(List list) {
                return this.b.lambda$getCameraSelector$0(list);
            }
        }).addCameraFilter(new LensFacingCameraFilter(getLensFacing())).build();
    }

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    /* synthetic */ LiveData getCameraState();

    @NonNull
    EncoderProfilesProvider getEncoderProfilesProvider();

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    /* synthetic */ ExposureState getExposureState();

    @NonNull
    default CameraInfoInternal getImplementation() {
        return this;
    }

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* synthetic */ String getImplementationType();

    @Override // androidx.camera.core.CameraInfo
    @FloatRange(from = 0.0d, fromInclusive = false)
    /* bridge */ /* synthetic */ default float getIntrinsicZoomRatio() {
        return super.getIntrinsicZoomRatio();
    }

    @Override // androidx.camera.core.CameraInfo
    /* bridge */ /* synthetic */ default int getLensFacing() {
        return super.getLensFacing();
    }

    @Nullable
    Object getPhysicalCameraCharacteristics(@NonNull String str);

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    /* bridge */ /* synthetic */ default Set getPhysicalCameraInfos() {
        return super.getPhysicalCameraInfos();
    }

    @Override // androidx.camera.core.CameraInfo
    /* synthetic */ int getSensorRotationDegrees();

    @Override // androidx.camera.core.CameraInfo
    /* synthetic */ int getSensorRotationDegrees(int i);

    @NonNull
    Set<DynamicRange> getSupportedDynamicRanges();

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    /* bridge */ /* synthetic */ default Set getSupportedFrameRateRanges() {
        return super.getSupportedFrameRateRanges();
    }

    @NonNull
    List<Size> getSupportedHighResolutions(int i);

    @NonNull
    Set<Integer> getSupportedOutputFormats();

    @NonNull
    List<Size> getSupportedResolutions(int i);

    @NonNull
    Timebase getTimebase();

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    /* synthetic */ LiveData getTorchState();

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    /* synthetic */ LiveData getZoomState();

    @Override // androidx.camera.core.CameraInfo
    /* synthetic */ boolean hasFlashUnit();

    default boolean isCaptureProcessProgressSupported() {
        return false;
    }

    @Override // androidx.camera.core.CameraInfo
    /* bridge */ /* synthetic */ default boolean isFocusMeteringSupported(@NonNull FocusMeteringAction focusMeteringAction) {
        return super.isFocusMeteringSupported(focusMeteringAction);
    }

    @Override // androidx.camera.core.CameraInfo
    /* bridge */ /* synthetic */ default boolean isLogicalMultiCameraSupported() {
        return super.isLogicalMultiCameraSupported();
    }

    default boolean isPostviewSupported() {
        return false;
    }

    boolean isPreviewStabilizationSupported();

    @Override // androidx.camera.core.CameraInfo
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* bridge */ /* synthetic */ default boolean isPrivateReprocessingSupported() {
        return super.isPrivateReprocessingSupported();
    }

    boolean isVideoStabilizationSupported();

    @Override // androidx.camera.core.CameraInfo
    @ExperimentalZeroShutterLag
    /* bridge */ /* synthetic */ default boolean isZslSupported() {
        return super.isZslSupported();
    }

    @Override // androidx.camera.core.CameraInfo
    @NonNull
    /* bridge */ /* synthetic */ default Set querySupportedDynamicRanges(@NonNull Set set) {
        return super.querySupportedDynamicRanges(set);
    }

    void removeSessionCaptureCallback(@NonNull CameraCaptureCallback cameraCaptureCallback);
}
