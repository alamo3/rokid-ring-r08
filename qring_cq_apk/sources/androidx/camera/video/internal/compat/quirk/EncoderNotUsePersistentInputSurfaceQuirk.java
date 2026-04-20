package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.Quirk;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EncoderNotUsePersistentInputSurfaceQuirk implements Quirk {
    public static final List a = Arrays.asList("SM-N9208", "SM-G920V");

    public static boolean load() {
        return a.contains(Build.MODEL.toUpperCase());
    }
}
