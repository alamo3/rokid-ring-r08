package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.compat.workaround.DisplaySizeCorrector;
import androidx.camera.camera2.internal.compat.workaround.MaxPreviewSize;
import androidx.camera.core.internal.utils.SizeUtil;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes.dex */
public class DisplayInfoManager {
    public static final Size e = new Size(1920, 1080);
    public static final Size f = new Size(320, 240);
    public static final Size g = new Size(640, 480);
    public static final Object h = new Object();
    public static volatile DisplayInfoManager i;
    public final DisplayManager a;
    public volatile Size b = null;
    public final MaxPreviewSize c = new MaxPreviewSize();
    public final DisplaySizeCorrector d = new DisplaySizeCorrector();

    private DisplayInfoManager(@NonNull Context context) {
        this.a = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
    }

    private Size calculatePreviewSize() {
        Size correctedDisplaySize = getCorrectedDisplaySize();
        int width = correctedDisplaySize.getWidth() * correctedDisplaySize.getHeight();
        Size size = e;
        if (width > size.getWidth() * size.getHeight()) {
            correctedDisplaySize = size;
        }
        return this.c.getMaxPreviewResolution(correctedDisplaySize);
    }

    @NonNull
    private Size getCorrectedDisplaySize() {
        Point point = new Point();
        getMaxSizeDisplay(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (SizeUtil.isSmallerByArea(size, f) && (size = this.d.getDisplaySize()) == null) {
            size = g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    @NonNull
    public static DisplayInfoManager getInstance(@NonNull Context context) {
        if (i == null) {
            synchronized (h) {
                try {
                    if (i == null) {
                        i = new DisplayInfoManager(context);
                    }
                } finally {
                }
            }
        }
        return i;
    }

    @Nullable
    private Display getMaxSizeDisplayInternal(@NonNull Display[] displayArr, boolean z) {
        Display display = null;
        int i2 = -1;
        for (Display display2 : displayArr) {
            if (!z || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i3 = point.x;
                int i4 = point.y;
                if (i3 * i4 > i2) {
                    display = display2;
                    i2 = i3 * i4;
                }
            }
        }
        return display;
    }

    @VisibleForTesting
    public static void releaseInstance() {
        i = null;
    }

    @NonNull
    public Display getMaxSizeDisplay(boolean z) {
        Display[] displays = this.a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display maxSizeDisplayInternal = getMaxSizeDisplayInternal(displays, z);
        if (maxSizeDisplayInternal == null && z) {
            maxSizeDisplayInternal = getMaxSizeDisplayInternal(displays, false);
        }
        if (maxSizeDisplayInternal != null) {
            return maxSizeDisplayInternal;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    @NonNull
    public Size getPreviewSize() {
        if (this.b != null) {
            return this.b;
        }
        this.b = calculatePreviewSize();
        return this.b;
    }

    public void refresh() {
        this.b = calculatePreviewSize();
    }
}
