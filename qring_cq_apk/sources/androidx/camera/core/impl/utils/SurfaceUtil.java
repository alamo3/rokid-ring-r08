package androidx.camera.core.impl.utils;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceUtil {

    public static class SurfaceInfo {
        public int a = 0;
        public int b = 0;
        public int c = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    private SurfaceUtil() {
    }

    @NonNull
    public static SurfaceInfo getSurfaceInfo(@NonNull Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        SurfaceInfo surfaceInfo = new SurfaceInfo();
        surfaceInfo.a = iArrNativeGetSurfaceInfo[0];
        surfaceInfo.b = iArrNativeGetSurfaceInfo[1];
        surfaceInfo.c = iArrNativeGetSurfaceInfo[2];
        return surfaceInfo;
    }

    private static native int[] nativeGetSurfaceInfo(@Nullable Surface surface);
}
