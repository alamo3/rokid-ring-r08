package io.fotoapparat.hardware.orientation;

import android.content.Context;
import android.view.OrientationEventListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR2\u0010\u0013\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\t0\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/fotoapparat/hardware/orientation/RotationListener;", "Landroid/view/OrientationEventListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lio/fotoapparat/hardware/orientation/DeviceRotationDegrees;", "orientation", "", "onOrientationChanged", "(I)V", "Lkotlin/Function1;", "a", "Lkotlin/jvm/functions/Function1;", "getOrientationChanged", "()Lkotlin/jvm/functions/Function1;", "setOrientationChanged", "(Lkotlin/jvm/functions/Function1;)V", "orientationChanged", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public class RotationListener extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1 orientationChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotationListener(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final Function1<Integer, Unit> getOrientationChanged() {
        Function1<Integer, Unit> function1 = this.orientationChanged;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orientationChanged");
        }
        return function1;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int orientation) {
        if (canDetectOrientation()) {
            Function1 function1 = this.orientationChanged;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orientationChanged");
            }
            function1.invoke(Integer.valueOf(orientation));
        }
    }

    public final void setOrientationChanged(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.orientationChanged = function1;
    }
}
