package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface CameraInternal extends Camera, UseCase.StateChangeCallback {

    public enum State {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);

        private final boolean mHoldsCameraSlot;

        State(boolean z) {
            this.mHoldsCameraSlot = z;
        }

        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    void attachUseCases(@NonNull Collection<UseCase> collection);

    void close();

    void detachUseCases(@NonNull Collection<UseCase> collection);

    @Override // androidx.camera.core.Camera
    @NonNull
    default CameraControl getCameraControl() {
        return getCameraControlInternal();
    }

    @NonNull
    CameraControlInternal getCameraControlInternal();

    @Override // androidx.camera.core.Camera
    @NonNull
    default CameraInfo getCameraInfo() {
        return getCameraInfoInternal();
    }

    @NonNull
    CameraInfoInternal getCameraInfoInternal();

    @NonNull
    Observable<State> getCameraState();

    @Override // androidx.camera.core.Camera
    @NonNull
    default CameraConfig getExtendedConfig() {
        return CameraConfigs.defaultConfig();
    }

    default boolean getHasTransform() {
        return true;
    }

    default boolean isFrontFacing() {
        return getCameraInfo().getLensFacing() == 0;
    }

    @Override // androidx.camera.core.Camera
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* bridge */ /* synthetic */ default boolean isUseCasesCombinationSupported(boolean z, @NonNull UseCase... useCaseArr) {
        return super.isUseCasesCombinationSupported(z, useCaseArr);
    }

    @Override // androidx.camera.core.Camera
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* bridge */ /* synthetic */ default boolean isUseCasesCombinationSupportedByFramework(@NonNull UseCase... useCaseArr) {
        return super.isUseCasesCombinationSupportedByFramework(useCaseArr);
    }

    /* synthetic */ void onUseCaseActive(@NonNull UseCase useCase);

    /* synthetic */ void onUseCaseInactive(@NonNull UseCase useCase);

    /* synthetic */ void onUseCaseReset(@NonNull UseCase useCase);

    /* synthetic */ void onUseCaseUpdated(@NonNull UseCase useCase);

    void open();

    @NonNull
    ListenableFuture<Void> release();

    default void setActiveResumingMode(boolean z) {
    }

    default void setExtendedConfig(@Nullable CameraConfig cameraConfig) {
    }

    default void setPrimary(boolean z) {
    }

    @Override // androidx.camera.core.Camera
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* bridge */ /* synthetic */ default boolean isUseCasesCombinationSupported(@NonNull UseCase... useCaseArr) {
        return super.isUseCasesCombinationSupported(useCaseArr);
    }
}
