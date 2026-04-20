package androidx.camera.video.internal.workaround;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.encoder.TimeProvider;

/* JADX INFO: loaded from: classes.dex */
public class VideoTimebaseConverter {
    public final TimeProvider a;
    public final Timebase b;
    public final CameraUseInconsistentTimebaseQuirk c;
    public long d = -1;
    public Timebase e;

    /* JADX INFO: renamed from: androidx.camera.video.internal.workaround.VideoTimebaseConverter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Timebase.values().length];
            a = iArr;
            try {
                iArr[Timebase.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Timebase.UPTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public VideoTimebaseConverter(@NonNull TimeProvider timeProvider, @NonNull Timebase timebase, @Nullable CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk) {
        this.a = timeProvider;
        this.b = timebase;
        this.c = cameraUseInconsistentTimebaseQuirk;
    }

    private long calculateUptimeToRealtimeOffsetUs() {
        long j = Long.MAX_VALUE;
        long j2 = 0;
        for (int i = 0; i < 3; i++) {
            long jUptimeUs = this.a.uptimeUs();
            long jRealtimeUs = this.a.realtimeUs();
            long jUptimeUs2 = this.a.uptimeUs();
            long j3 = jUptimeUs2 - jUptimeUs;
            if (i == 0 || j3 < j) {
                j2 = jRealtimeUs - ((jUptimeUs + jUptimeUs2) >> 1);
                j = j3;
            }
        }
        return Math.max(0L, j2);
    }

    private boolean exceedUptimeRealtimeDiffThreshold() {
        return this.a.realtimeUs() - this.a.uptimeUs() > 3000000;
    }

    private boolean isCloseToRealtime(long j) {
        return Math.abs(j - this.a.realtimeUs()) < Math.abs(j - this.a.uptimeUs());
    }

    @NonNull
    private Timebase resolveInputTimebase(long j) {
        boolean z;
        String str;
        if (this.c != null) {
            Logger.w("VideoTimebaseConverter", "CameraUseInconsistentTimebaseQuirk is enabled");
            z = false;
        } else {
            if (!exceedUptimeRealtimeDiffThreshold()) {
                return this.b;
            }
            z = true;
        }
        Timebase timebase = isCloseToRealtime(j) ? Timebase.REALTIME : Timebase.UPTIME;
        if (!z || timebase == this.b) {
            Logger.d("VideoTimebaseConverter", "Detect input timebase = " + timebase);
        } else {
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                str = ", SOC: " + Build.SOC_MODEL;
            } else {
                str = "";
            }
            Logger.e("VideoTimebaseConverter", String.format("Detected camera timebase inconsistent. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, Hardware: %s, API Level: %d%s].\nCamera timebase is inconsistent. The timebase reported by the camera is %s, but the actual timebase contained in the frame is detected as %s.", Build.MANUFACTURER, Build.MODEL, Build.HARDWARE, Integer.valueOf(i), str, this.b, timebase));
        }
        return timebase;
    }

    public long convertToUptimeUs(long j) {
        if (this.e == null) {
            this.e = resolveInputTimebase(j);
        }
        int i = AnonymousClass1.a[this.e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return j;
            }
            throw new AssertionError("Unknown timebase: " + this.e);
        }
        if (this.d == -1) {
            this.d = calculateUptimeToRealtimeOffsetUs();
            Logger.d("VideoTimebaseConverter", "mUptimeToRealtimeOffsetUs = " + this.d);
        }
        return j - this.d;
    }
}
