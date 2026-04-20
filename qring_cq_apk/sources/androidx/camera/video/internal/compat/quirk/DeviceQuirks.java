package androidx.camera.video.internal.compat.quirk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Quirk;
import androidx.camera.core.impl.QuirkSettings;
import androidx.camera.core.impl.QuirkSettingsHolder;
import androidx.camera.core.impl.Quirks;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.video.internal.compat.quirk.DeviceQuirks;
import androidx.core.util.Consumer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceQuirks {
    public static volatile Quirks a;

    static {
        QuirkSettingsHolder.instance().observe(CameraXExecutors.directExecutor(), new Consumer() { // from class: com.realsil.sdk.bbpro.m0.b
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                DeviceQuirks.lambda$static$0((QuirkSettings) obj);
            }
        });
    }

    private DeviceQuirks() {
    }

    @Nullable
    public static <T extends Quirk> T get(@NonNull Class<T> cls) {
        return (T) a.get(cls);
    }

    @NonNull
    public static Quirks getAll() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(QuirkSettings quirkSettings) {
        a = new Quirks(DeviceQuirksLoader.loadQuirks(quirkSettings));
        Logger.d("DeviceQuirks", "video DeviceQuirks = " + Quirks.toString(a));
    }

    @NonNull
    public static <T extends Quirk> List<T> getAll(@NonNull Class<T> cls) {
        return a.getAll(cls);
    }
}
