package androidx.camera.view.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageCapture;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ScreenFlashUiInfo {
    public final ProviderType a;
    public final ImageCapture.ScreenFlash b;

    public enum ProviderType {
        PREVIEW_VIEW,
        SCREEN_FLASH_VIEW
    }

    public ScreenFlashUiInfo(@NonNull ProviderType providerType, @Nullable ImageCapture.ScreenFlash screenFlash) {
        this.a = providerType;
        this.b = screenFlash;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenFlashUiInfo)) {
            return false;
        }
        ScreenFlashUiInfo screenFlashUiInfo = (ScreenFlashUiInfo) obj;
        return this.a == screenFlashUiInfo.a && Objects.equals(this.b, screenFlashUiInfo.b);
    }

    @NonNull
    public ProviderType getProviderType() {
        return this.a;
    }

    @Nullable
    public ImageCapture.ScreenFlash getScreenFlash() {
        return this.b;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
