package io.fotoapparat.hardware.orientation;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.fotoapparat.hardware.Device;
import io.fotoapparat.hardware.orientation.Orientation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nJ#\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0018\u001a\u0012\u0012\b\u0012\u00060\u0015j\u0002`\u0016\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\"\u0010\u001f\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lio/fotoapparat/hardware/orientation/OrientationSensor;", "", "Lio/fotoapparat/hardware/orientation/RotationListener;", "rotationListener", "Lio/fotoapparat/hardware/Device;", "device", "<init>", "(Lio/fotoapparat/hardware/orientation/RotationListener;Lio/fotoapparat/hardware/Device;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Lio/fotoapparat/hardware/Device;)V", "Lkotlin/Function1;", "Lio/fotoapparat/hardware/orientation/OrientationState;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "start", "(Lkotlin/jvm/functions/Function1;)V", "stop", "()V", "a", "Lkotlin/jvm/functions/Function1;", "", "Lio/fotoapparat/hardware/orientation/DeviceRotationDegrees;", "b", "onOrientationChanged", "c", "Lio/fotoapparat/hardware/orientation/OrientationState;", "getLastKnownOrientationState", "()Lio/fotoapparat/hardware/orientation/OrientationState;", "setLastKnownOrientationState", "(Lio/fotoapparat/hardware/orientation/OrientationState;)V", "lastKnownOrientationState", "d", "Lio/fotoapparat/hardware/orientation/RotationListener;", "e", "Lio/fotoapparat/hardware/Device;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public class OrientationSensor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1 listener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1 onOrientationChanged;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public OrientationState lastKnownOrientationState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RotationListener rotationListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Device device;

    public OrientationSensor(@NotNull RotationListener rotationListener, @NotNull Device device) {
        Intrinsics.checkParameterIsNotNull(rotationListener, "rotationListener");
        Intrinsics.checkParameterIsNotNull(device, "device");
        this.rotationListener = rotationListener;
        this.device = device;
        Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: io.fotoapparat.hardware.orientation.OrientationSensor$onOrientationChanged$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.a;
            }

            public final void invoke(int i) {
                OrientationState orientationState = new OrientationState(OrientationKt.toOrientation(RotationKt.toClosestRightAngle(i)), this.this$0.device.getScreenOrientation());
                if (Intrinsics.areEqual(orientationState, this.this$0.getLastKnownOrientationState())) {
                    return;
                }
                this.this$0.setLastKnownOrientationState(orientationState);
                OrientationSensor.access$getListener$p(this.this$0).invoke(orientationState);
            }
        };
        this.onOrientationChanged = function1;
        this.lastKnownOrientationState = new OrientationState(Orientation.Vertical.Portrait.b, device.getScreenOrientation());
        rotationListener.setOrientationChanged(function1);
    }

    @NotNull
    public static final /* synthetic */ Function1 access$getListener$p(OrientationSensor orientationSensor) {
        Function1 function1 = orientationSensor.listener;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }
        return function1;
    }

    @NotNull
    public OrientationState getLastKnownOrientationState() {
        return this.lastKnownOrientationState;
    }

    public void setLastKnownOrientationState(@NotNull OrientationState orientationState) {
        Intrinsics.checkParameterIsNotNull(orientationState, "<set-?>");
        this.lastKnownOrientationState = orientationState;
    }

    public void start(@NotNull Function1<? super OrientationState, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.listener = listener;
        this.rotationListener.enable();
    }

    public void stop() {
        this.rotationListener.disable();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrientationSensor(@NotNull Context context, @NotNull Device device) {
        this(new RotationListener(context), device);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(device, "device");
    }
}
