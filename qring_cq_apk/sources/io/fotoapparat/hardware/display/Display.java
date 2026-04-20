package io.fotoapparat.hardware.display;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import io.fotoapparat.hardware.orientation.Orientation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lio/fotoapparat/hardware/display/Display;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lio/fotoapparat/hardware/orientation/Orientation;", "getOrientation", "()Lio/fotoapparat/hardware/orientation/Orientation;", "Landroid/view/Display;", "kotlin.jvm.PlatformType", "a", "Landroid/view/Display;", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public class Display {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final android.view.Display display;

    public Display(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.display = DisplayKt.getDisplay(context);
    }

    @NotNull
    public Orientation getOrientation() {
        android.view.Display display = this.display;
        Intrinsics.checkExpressionValueIsNotNull(display, "display");
        int rotation = display.getRotation();
        return rotation != 0 ? rotation != 1 ? rotation != 2 ? rotation != 3 ? Orientation.Vertical.Portrait.b : Orientation.Horizontal.ReverseLandscape.b : Orientation.Vertical.ReversePortrait.b : Orientation.Horizontal.Landscape.b : Orientation.Vertical.Portrait.b;
    }
}
