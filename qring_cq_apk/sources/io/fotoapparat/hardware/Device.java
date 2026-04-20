package io.fotoapparat.hardware;

import android.hardware.Camera;
import com.bumptech.glide.request.target.Target;
import com.google.firebase.messaging.Constants;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import io.fotoapparat.characteristic.CameraInfoProviderKt;
import io.fotoapparat.characteristic.LensPosition;
import io.fotoapparat.concurrent.CameraExecutor;
import io.fotoapparat.configuration.CameraConfiguration;
import io.fotoapparat.configuration.Configuration;
import io.fotoapparat.exception.camera.UnsupportedLensException;
import io.fotoapparat.hardware.display.Display;
import io.fotoapparat.hardware.orientation.Orientation;
import io.fotoapparat.log.Logger;
import io.fotoapparat.parameter.ScaleType;
import io.fotoapparat.parameter.camera.CameraParameters;
import io.fotoapparat.preview.Frame;
import io.fotoapparat.view.CameraRenderer;
import io.fotoapparat.view.FocalPointSelector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0010\u0018\u00002\u00020\u0001Bp\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012#\u0010\u0017\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012j\u0002`\u0015¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u0018\u0010\u0019J4\u0010\u001c\u001a\u00020\u001b2#\u0010\u001a\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012j\u0002`\u0015¢\u0006\u0002\b\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u0013\u0010#\u001a\u00020\"H\u0096@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J4\u0010-\u001a\u00020\u001e2#\u0010,\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012j\u0002`\u0015¢\u0006\u0002\b\u0016H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u00104J\u001b\u00107\u001a\u0002062\u0006\u00105\u001a\u00020\"H\u0096@ø\u0001\u0000¢\u0006\u0004\b7\u00108J2\u0010>\u001a%\u0012\u0013\u0012\u001109¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0012j\u0004\u0018\u0001`=H\u0016¢\u0006\u0004\b>\u0010?J,\u0010@\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012j\u0002`\u0015¢\u0006\u0002\b\u0016H\u0016¢\u0006\u0004\b@\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\"0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR3\u0010\u001a\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012j\u0002`\u0015¢\u0006\u0002\b\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020\"0G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010\u0007\u001a\u00020\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\t\u001a\u00020\b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010\r\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d"}, d2 = {"Lio/fotoapparat/hardware/Device;", "", "Lio/fotoapparat/log/Logger;", "logger", "Lio/fotoapparat/hardware/display/Display;", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "Lio/fotoapparat/parameter/ScaleType;", "scaleType", "Lio/fotoapparat/view/CameraRenderer;", "cameraRenderer", "Lio/fotoapparat/view/FocalPointSelector;", "focusPointSelector", "Lio/fotoapparat/concurrent/CameraExecutor;", "executor", "", "numberOfCameras", "Lio/fotoapparat/configuration/CameraConfiguration;", "initialConfiguration", "Lkotlin/Function1;", "", "Lio/fotoapparat/characteristic/LensPosition;", "Lio/fotoapparat/selector/LensPositionSelector;", "Lkotlin/ExtensionFunctionType;", "initialLensPositionSelector", "<init>", "(Lio/fotoapparat/log/Logger;Lio/fotoapparat/hardware/display/Display;Lio/fotoapparat/parameter/ScaleType;Lio/fotoapparat/view/CameraRenderer;Lio/fotoapparat/view/FocalPointSelector;Lio/fotoapparat/concurrent/CameraExecutor;ILio/fotoapparat/configuration/CameraConfiguration;Lkotlin/jvm/functions/Function1;)V", "lensPositionSelector", "", "canSelectCamera", "(Lkotlin/jvm/functions/Function1;)Z", "", "selectCamera", "()V", "clearSelectedCamera", "Lio/fotoapparat/hardware/CameraDevice;", "awaitSelectedCamera", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedCamera", "()Lio/fotoapparat/hardware/CameraDevice;", "hasSelectedCamera", "()Z", "Lio/fotoapparat/hardware/orientation/Orientation;", "getScreenOrientation", "()Lio/fotoapparat/hardware/orientation/Orientation;", "newLensPosition", "updateLensPositionSelector", "(Lkotlin/jvm/functions/Function1;)V", "Lio/fotoapparat/configuration/Configuration;", "newConfiguration", "updateConfiguration", "(Lio/fotoapparat/configuration/Configuration;)V", "getConfiguration", "()Lio/fotoapparat/configuration/CameraConfiguration;", "cameraDevice", "Lio/fotoapparat/parameter/camera/CameraParameters;", "getCameraParameters", "(Lio/fotoapparat/hardware/CameraDevice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/fotoapparat/preview/Frame;", "Lkotlin/ParameterName;", "name", "frame", "Lio/fotoapparat/util/FrameProcessor;", "getFrameProcessor", "()Lkotlin/jvm/functions/Function1;", "getLensPositionSelector", "", "a", "Ljava/util/List;", "cameras", "b", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/CompletableDeferred;", "c", "Lkotlinx/coroutines/CompletableDeferred;", "selectedCameraDevice", "d", "Lio/fotoapparat/configuration/CameraConfiguration;", "savedConfiguration", "e", "Lio/fotoapparat/log/Logger;", "getLogger$fotoapparat_release", "()Lio/fotoapparat/log/Logger;", "f", "Lio/fotoapparat/hardware/display/Display;", "g", "Lio/fotoapparat/parameter/ScaleType;", "getScaleType$fotoapparat_release", "()Lio/fotoapparat/parameter/ScaleType;", "h", "Lio/fotoapparat/view/CameraRenderer;", "getCameraRenderer$fotoapparat_release", "()Lio/fotoapparat/view/CameraRenderer;", "i", "Lio/fotoapparat/view/FocalPointSelector;", "getFocusPointSelector$fotoapparat_release", "()Lio/fotoapparat/view/FocalPointSelector;", "j", "Lio/fotoapparat/concurrent/CameraExecutor;", "getExecutor$fotoapparat_release", "()Lio/fotoapparat/concurrent/CameraExecutor;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public class Device {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List cameras;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1 lensPositionSelector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CompletableDeferred selectedCameraDevice;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public CameraConfiguration savedConfiguration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Logger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Display display;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ScaleType scaleType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final CameraRenderer cameraRenderer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FocalPointSelector focusPointSelector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final CameraExecutor executor;

    /* JADX INFO: renamed from: io.fotoapparat.hardware.Device$getCameraParameters$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@ø\u0001\u0000"}, d2 = {"getCameraParameters", "", "cameraDevice", "Lio/fotoapparat/hardware/CameraDevice;", "continuation", "Lkotlin/coroutines/Continuation;", "Lio/fotoapparat/parameter/camera/CameraParameters;"}, k = 3, mv = {1, 1, 13})
    @DebugMetadata(c = "io/fotoapparat/hardware/Device", f = "Device.kt", i = {0, 0}, l = {GattError.GATT_CONGESTED, GattError.GATT_DUP_REG}, m = "getCameraParameters$suspendImpl", n = {"this", "cameraDevice"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return Device.getCameraParameters$suspendImpl(Device.this, null, this);
        }
    }

    public Device(@NotNull Logger logger, @NotNull Display display, @NotNull ScaleType scaleType, @NotNull CameraRenderer cameraRenderer, @Nullable FocalPointSelector focalPointSelector, @NotNull CameraExecutor executor, int i, @NotNull CameraConfiguration initialConfiguration, @NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> initialLensPositionSelector) {
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        Intrinsics.checkParameterIsNotNull(display, "display");
        Intrinsics.checkParameterIsNotNull(scaleType, "scaleType");
        Intrinsics.checkParameterIsNotNull(cameraRenderer, "cameraRenderer");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        Intrinsics.checkParameterIsNotNull(initialConfiguration, "initialConfiguration");
        Intrinsics.checkParameterIsNotNull(initialLensPositionSelector, "initialLensPositionSelector");
        this.logger = logger;
        this.display = display;
        this.scaleType = scaleType;
        this.cameraRenderer = cameraRenderer;
        this.focusPointSelector = focalPointSelector;
        this.executor = executor;
        IntRange intRangeUntil = RangesKt.until(0, i);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(new CameraDevice(getLogger(), CameraInfoProviderKt.getCharacteristics(((IntIterator) it).nextInt())));
        }
        this.cameras = arrayList;
        this.lensPositionSelector = initialLensPositionSelector;
        this.selectedCameraDevice = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.savedConfiguration = CameraConfiguration.INSTANCE.m76default();
        updateLensPositionSelector(initialLensPositionSelector);
        this.savedConfiguration = initialConfiguration;
    }

    public static /* synthetic */ Object awaitSelectedCamera$suspendImpl(Device device, Continuation continuation) {
        return device.selectedCameraDevice.await(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object getCameraParameters$suspendImpl(io.fotoapparat.hardware.Device r5, io.fotoapparat.hardware.CameraDevice r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof io.fotoapparat.hardware.Device.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            io.fotoapparat.hardware.Device$getCameraParameters$1 r0 = (io.fotoapparat.hardware.Device.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.fotoapparat.hardware.Device$getCameraParameters$1 r0 = new io.fotoapparat.hardware.Device$getCameraParameters$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r5 = r0.L$2
            io.fotoapparat.configuration.CameraConfiguration r5 = (io.fotoapparat.configuration.CameraConfiguration) r5
            java.lang.Object r6 = r0.L$1
            io.fotoapparat.hardware.CameraDevice r6 = (io.fotoapparat.hardware.CameraDevice) r6
            java.lang.Object r6 = r0.L$0
            io.fotoapparat.hardware.Device r6 = (io.fotoapparat.hardware.Device) r6
            boolean r6 = r7 instanceof kotlin.Result.Failure
            if (r6 != 0) goto L36
            goto L5b
        L36:
            kotlin.Result$Failure r7 = (kotlin.Result.Failure) r7
            java.lang.Throwable r5 = r7.exception
            throw r5
        L3b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L43:
            boolean r2 = r7 instanceof kotlin.Result.Failure
            if (r2 != 0) goto L62
            io.fotoapparat.configuration.CameraConfiguration r7 = r5.savedConfiguration
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r5 = r6.getCapabilities(r0)
            if (r5 != r1) goto L58
            return r1
        L58:
            r4 = r7
            r7 = r5
            r5 = r4
        L5b:
            io.fotoapparat.capability.Capabilities r7 = (io.fotoapparat.capability.Capabilities) r7
            io.fotoapparat.parameter.camera.CameraParameters r5 = io.fotoapparat.parameter.camera.provide.CameraParametersProviderKt.getCameraParameters(r7, r5)
            return r5
        L62:
            kotlin.Result$Failure r7 = (kotlin.Result.Failure) r7
            java.lang.Throwable r5 = r7.exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.fotoapparat.hardware.Device.getCameraParameters$suspendImpl(io.fotoapparat.hardware.Device, io.fotoapparat.hardware.CameraDevice, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public Object awaitSelectedCamera(@NotNull Continuation<? super CameraDevice> continuation) {
        return awaitSelectedCamera$suspendImpl(this, continuation);
    }

    public boolean canSelectCamera(@NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> lensPositionSelector) {
        Intrinsics.checkParameterIsNotNull(lensPositionSelector, "lensPositionSelector");
        return DeviceKt.selectCamera(this.cameras, lensPositionSelector) != null;
    }

    public void clearSelectedCamera() {
        this.selectedCameraDevice = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    @Nullable
    public Object getCameraParameters(@NotNull CameraDevice cameraDevice, @NotNull Continuation<? super CameraParameters> continuation) {
        return getCameraParameters$suspendImpl(this, cameraDevice, continuation);
    }

    @NotNull
    /* JADX INFO: renamed from: getCameraRenderer$fotoapparat_release, reason: from getter */
    public CameraRenderer getCameraRenderer() {
        return this.cameraRenderer;
    }

    @NotNull
    /* JADX INFO: renamed from: getConfiguration, reason: from getter */
    public CameraConfiguration getSavedConfiguration() {
        return this.savedConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: getExecutor$fotoapparat_release, reason: from getter */
    public final CameraExecutor getExecutor() {
        return this.executor;
    }

    @Nullable
    /* JADX INFO: renamed from: getFocusPointSelector$fotoapparat_release, reason: from getter */
    public final FocalPointSelector getFocusPointSelector() {
        return this.focusPointSelector;
    }

    @Nullable
    public Function1<Frame, Unit> getFrameProcessor() {
        return this.savedConfiguration.getFrameProcessor();
    }

    @NotNull
    public Function1<Iterable<? extends LensPosition>, LensPosition> getLensPositionSelector() {
        return this.lensPositionSelector;
    }

    @NotNull
    /* JADX INFO: renamed from: getLogger$fotoapparat_release, reason: from getter */
    public Logger getLogger() {
        return this.logger;
    }

    @NotNull
    /* JADX INFO: renamed from: getScaleType$fotoapparat_release, reason: from getter */
    public ScaleType getScaleType() {
        return this.scaleType;
    }

    @NotNull
    public Orientation getScreenOrientation() {
        return this.display.getOrientation();
    }

    @NotNull
    public CameraDevice getSelectedCamera() {
        try {
            return (CameraDevice) this.selectedCameraDevice.getCompleted();
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("Camera has not started!");
        }
    }

    public boolean hasSelectedCamera() {
        return this.selectedCameraDevice.isCompleted();
    }

    public void selectCamera() {
        getLogger().recordMethod();
        CameraDevice cameraDeviceSelectCamera = DeviceKt.selectCamera(this.cameras, this.lensPositionSelector);
        if (cameraDeviceSelectCamera != null) {
            this.selectedCameraDevice.complete(cameraDeviceSelectCamera);
        } else {
            this.selectedCameraDevice.completeExceptionally(new UnsupportedLensException());
        }
    }

    public void updateConfiguration(@NotNull Configuration newConfiguration) {
        Intrinsics.checkParameterIsNotNull(newConfiguration, "newConfiguration");
        getLogger().recordMethod();
        this.savedConfiguration = DeviceKt.updateConfiguration(this.savedConfiguration, newConfiguration);
    }

    public void updateLensPositionSelector(@NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> newLensPosition) {
        Intrinsics.checkParameterIsNotNull(newLensPosition, "newLensPosition");
        getLogger().recordMethod();
        this.lensPositionSelector = newLensPosition;
    }

    public /* synthetic */ Device(Logger logger, Display display, ScaleType scaleType, CameraRenderer cameraRenderer, FocalPointSelector focalPointSelector, CameraExecutor cameraExecutor, int i, CameraConfiguration cameraConfiguration, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(logger, display, scaleType, cameraRenderer, focalPointSelector, cameraExecutor, (i2 & 64) != 0 ? Camera.getNumberOfCameras() : i, cameraConfiguration, function1);
    }
}
