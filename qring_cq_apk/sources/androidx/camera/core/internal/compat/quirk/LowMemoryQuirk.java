package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.Quirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LowMemoryQuirk implements Quirk {
    public static final Set a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    public static boolean load() {
        return a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
