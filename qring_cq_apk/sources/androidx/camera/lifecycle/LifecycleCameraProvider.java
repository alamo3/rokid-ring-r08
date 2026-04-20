package androidx.camera.lifecycle;

import androidx.annotation.NonNull;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraInfoUnavailableException;
import androidx.camera.core.CameraProvider;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ExperimentalCameraInfo;
import androidx.camera.core.UseCase;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface LifecycleCameraProvider extends CameraProvider {
    @Override // androidx.camera.core.CameraProvider
    @NonNull
    /* synthetic */ List getAvailableCameraInfos();

    @Override // androidx.camera.core.CameraProvider
    @NonNull
    @ExperimentalCameraInfo
    /* bridge */ /* synthetic */ default CameraInfo getCameraInfo(@NonNull CameraSelector cameraSelector) {
        return super.getCameraInfo(cameraSelector);
    }

    @Override // androidx.camera.core.CameraProvider
    /* synthetic */ boolean hasCamera(@NonNull CameraSelector cameraSelector) throws CameraInfoUnavailableException;

    boolean isBound(@NonNull UseCase useCase);

    void unbind(@NonNull UseCase... useCaseArr);

    void unbindAll();
}
