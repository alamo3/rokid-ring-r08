package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ConcurrentCamera {
    public List a;

    public static final class SingleCameraConfig {
        public CameraSelector a;
        public LifecycleOwner b;
        public UseCaseGroup c;
        public LayoutSettings d;

        public SingleCameraConfig(@NonNull CameraSelector cameraSelector, @NonNull UseCaseGroup useCaseGroup, @NonNull LifecycleOwner lifecycleOwner) {
            this(cameraSelector, useCaseGroup, LayoutSettings.f, lifecycleOwner);
        }

        @NonNull
        public CameraSelector getCameraSelector() {
            return this.a;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public LayoutSettings getLayoutSettings() {
            return this.d;
        }

        @NonNull
        public LifecycleOwner getLifecycleOwner() {
            return this.b;
        }

        @NonNull
        public UseCaseGroup getUseCaseGroup() {
            return this.c;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public SingleCameraConfig(@NonNull CameraSelector cameraSelector, @NonNull UseCaseGroup useCaseGroup, @NonNull LayoutSettings layoutSettings, @NonNull LifecycleOwner lifecycleOwner) {
            this.a = cameraSelector;
            this.c = useCaseGroup;
            this.d = layoutSettings;
            this.b = lifecycleOwner;
        }
    }

    public ConcurrentCamera(@NonNull List<Camera> list) {
        this.a = list;
    }

    @NonNull
    public List<Camera> getCameras() {
        return this.a;
    }
}
