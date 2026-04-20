package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.core.impl.Quirks;

/* JADX INFO: loaded from: classes.dex */
public class OverrideAeModeForStillCapture {
    public final boolean a;
    public boolean b = false;

    public OverrideAeModeForStillCapture(@NonNull Quirks quirks) {
        this.a = quirks.get(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void onAePrecaptureFinished() {
        this.b = false;
    }

    public void onAePrecaptureStarted() {
        this.b = true;
    }

    public boolean shouldSetAeModeAlwaysFlash(int i) {
        return this.b && i == 0 && this.a;
    }
}
