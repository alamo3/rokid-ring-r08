package com.qcwireless.smart.ui.device.camera;

import io.fotoapparat.characteristic.LensPosition;
import io.fotoapparat.configuration.CameraConfiguration;
import io.fotoapparat.preview.Frame;
import io.fotoapparat.selector.AspectRatioSelectorsKt;
import io.fotoapparat.selector.FlashSelectorsKt;
import io.fotoapparat.selector.FocusModeSelectorsKt;
import io.fotoapparat.selector.LensPositionSelectorsKt;
import io.fotoapparat.selector.PreviewFpsRangeSelectorsKt;
import io.fotoapparat.selector.ResolutionSelectorsKt;
import io.fotoapparat.selector.SelectorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B6\b\u0004\u0012#\u0010\u0007\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u0005¢\u0006\u0002\b\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0007\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u0005¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0002\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/device/camera/Camera;", "", "Lkotlin/Function1;", "", "Lio/fotoapparat/characteristic/LensPosition;", "Lio/fotoapparat/selector/LensPositionSelector;", "Lkotlin/ExtensionFunctionType;", "lensPosition", "Lio/fotoapparat/configuration/CameraConfiguration;", "configuration", "<init>", "(Lkotlin/jvm/functions/Function1;Lio/fotoapparat/configuration/CameraConfiguration;)V", "a", "Lkotlin/jvm/functions/Function1;", "getLensPosition", "()Lkotlin/jvm/functions/Function1;", "b", "Lio/fotoapparat/configuration/CameraConfiguration;", "getConfiguration", "()Lio/fotoapparat/configuration/CameraConfiguration;", "Back", "Front", "Lcom/qcwireless/smart/ui/device/camera/Camera$Back;", "Lcom/qcwireless/smart/ui/device/camera/Camera$Front;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class Camera {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1 lensPosition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CameraConfiguration configuration;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/qcwireless/smart/ui/device/camera/Camera$Back;", "Lcom/qcwireless/smart/ui/device/camera/Camera;", "()V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Back extends Camera {
        public static final Back c = new Back();

        /* JADX WARN: Illegal instructions before constructor call */
        private Back() {
            Function1<Iterable<? extends LensPosition>, LensPosition> function1Back = LensPositionSelectorsKt.back();
            Function1 function1FirstAvailable = SelectorsKt.firstAvailable(AspectRatioSelectorsKt.wideRatio$default(ResolutionSelectorsKt.highestResolution(), 0.0d, 2, null), AspectRatioSelectorsKt.standardRatio$default(ResolutionSelectorsKt.highestResolution(), 0.0d, 2, null));
            super(function1Back, new CameraConfiguration(FlashSelectorsKt.off(), SelectorsKt.firstAvailable(FocusModeSelectorsKt.continuousFocusPicture(), FocusModeSelectorsKt.autoFocus()), null, null, new Function1<Frame, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.Camera.Back.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Frame it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Frame frame) {
                    invoke2(frame);
                    return Unit.a;
                }
            }, PreviewFpsRangeSelectorsKt.highestFps(), null, null, null, function1FirstAvailable, 460, null), null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/qcwireless/smart/ui/device/camera/Camera$Front;", "Lcom/qcwireless/smart/ui/device/camera/Camera;", "()V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Front extends Camera {
        public static final Front c = new Front();

        /* JADX WARN: Illegal instructions before constructor call */
        private Front() {
            Function1<Iterable<? extends LensPosition>, LensPosition> function1Front = LensPositionSelectorsKt.front();
            Function1 function1FirstAvailable = SelectorsKt.firstAvailable(AspectRatioSelectorsKt.wideRatio$default(ResolutionSelectorsKt.highestResolution(), 0.0d, 2, null), AspectRatioSelectorsKt.standardRatio$default(ResolutionSelectorsKt.highestResolution(), 0.0d, 2, null));
            super(function1Front, new CameraConfiguration(FlashSelectorsKt.off(), SelectorsKt.firstAvailable(FocusModeSelectorsKt.fixed(), FocusModeSelectorsKt.autoFocus()), null, null, null, PreviewFpsRangeSelectorsKt.highestFps(), null, null, null, function1FirstAvailable, 476, null), null);
        }
    }

    public /* synthetic */ Camera(Function1 function1, CameraConfiguration cameraConfiguration, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, cameraConfiguration);
    }

    @NotNull
    public final CameraConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final Function1<Iterable<? extends LensPosition>, LensPosition> getLensPosition() {
        return this.lensPosition;
    }

    private Camera(Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> function1, CameraConfiguration cameraConfiguration) {
        this.lensPosition = function1;
        this.configuration = cameraConfiguration;
    }
}
