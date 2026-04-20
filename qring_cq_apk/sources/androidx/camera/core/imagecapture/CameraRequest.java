package androidx.camera.core.imagecapture;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.CaptureConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CameraRequest {
    public final List a;
    public final TakePictureCallback b;

    public CameraRequest(@NonNull List<CaptureConfig> list, @NonNull TakePictureCallback takePictureCallback) {
        this.a = list;
        this.b = takePictureCallback;
    }

    @NonNull
    public List<CaptureConfig> getCaptureConfigs() {
        return this.a;
    }

    public boolean isAborted() {
        return this.b.isAborted();
    }
}
