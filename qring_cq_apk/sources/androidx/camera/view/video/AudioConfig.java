package androidx.camera.view.video;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;

/* JADX INFO: loaded from: classes.dex */
public class AudioConfig {
    public static final AudioConfig b = new AudioConfig(false);
    public final boolean a;

    public AudioConfig(boolean z) {
        this.a = z;
    }

    @NonNull
    @RequiresPermission("android.permission.RECORD_AUDIO")
    public static AudioConfig create(boolean z) {
        return new AudioConfig(z);
    }

    public boolean getAudioEnabled() {
        return this.a;
    }
}
