package androidx.camera.core.streamsharing;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Observable;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.streamsharing.StreamSharing;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
class VirtualCamera implements CameraInternal {
    public final CameraInternal a;
    public final VirtualCameraControl b;
    public final VirtualCameraInfo c;
    public final UseCase.StateChangeCallback d;

    public VirtualCamera(@NonNull CameraInternal cameraInternal, @NonNull UseCase.StateChangeCallback stateChangeCallback, @NonNull StreamSharing.Control control) {
        this.a = cameraInternal;
        this.d = stateChangeCallback;
        this.b = new VirtualCameraControl(cameraInternal.getCameraControlInternal(), control);
        this.c = new VirtualCameraInfo(cameraInternal.getCameraInfoInternal());
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void attachUseCases(@NonNull Collection<UseCase> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void close() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void detachUseCases(@NonNull Collection<UseCase> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.Camera
    @NonNull
    public /* bridge */ /* synthetic */ CameraControl getCameraControl() {
        return super.getCameraControl();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NonNull
    public CameraControlInternal getCameraControlInternal() {
        return this.b;
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.Camera
    @NonNull
    public /* bridge */ /* synthetic */ CameraInfo getCameraInfo() {
        return super.getCameraInfo();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NonNull
    public CameraInfoInternal getCameraInfoInternal() {
        return this.c;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NonNull
    public Observable<CameraInternal.State> getCameraState() {
        return this.a.getCameraState();
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.Camera
    @NonNull
    public /* bridge */ /* synthetic */ CameraConfig getExtendedConfig() {
        return super.getExtendedConfig();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public boolean getHasTransform() {
        return false;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public /* bridge */ /* synthetic */ boolean isFrontFacing() {
        return super.isFrontFacing();
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.Camera
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public /* bridge */ /* synthetic */ boolean isUseCasesCombinationSupported(boolean z, @NonNull UseCase... useCaseArr) {
        return super.isUseCasesCombinationSupported(z, useCaseArr);
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.Camera
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public /* bridge */ /* synthetic */ boolean isUseCasesCombinationSupportedByFramework(@NonNull UseCase... useCaseArr) {
        return super.isUseCasesCombinationSupportedByFramework(useCaseArr);
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.UseCase.StateChangeCallback
    @MainThread
    public void onUseCaseActive(@NonNull UseCase useCase) {
        Threads.checkMainThread();
        this.d.onUseCaseActive(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.UseCase.StateChangeCallback
    @MainThread
    public void onUseCaseInactive(@NonNull UseCase useCase) {
        Threads.checkMainThread();
        this.d.onUseCaseInactive(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.UseCase.StateChangeCallback
    @MainThread
    public void onUseCaseReset(@NonNull UseCase useCase) {
        Threads.checkMainThread();
        this.d.onUseCaseReset(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.UseCase.StateChangeCallback
    @MainThread
    public void onUseCaseUpdated(@NonNull UseCase useCase) {
        Threads.checkMainThread();
        this.d.onUseCaseUpdated(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void open() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NonNull
    public ListenableFuture<Void> release() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public /* bridge */ /* synthetic */ void setActiveResumingMode(boolean z) {
        super.setActiveResumingMode(z);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public /* bridge */ /* synthetic */ void setExtendedConfig(@Nullable CameraConfig cameraConfig) {
        super.setExtendedConfig(cameraConfig);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public /* bridge */ /* synthetic */ void setPrimary(boolean z) {
        super.setPrimary(z);
    }

    public void setRotationDegrees(int i) {
        this.c.setVirtualCameraRotationDegrees(i);
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.Camera
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public /* bridge */ /* synthetic */ boolean isUseCasesCombinationSupported(@NonNull UseCase... useCaseArr) {
        return super.isUseCasesCombinationSupported(useCaseArr);
    }
}
