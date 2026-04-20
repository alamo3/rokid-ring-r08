package io.fotoapparat.hardware;

import android.hardware.Camera;
import android.media.MediaRecorder;
import android.view.Surface;
import androidx.annotation.FloatRange;
import com.bumptech.glide.request.target.Target;
import io.fotoapparat.capability.Capabilities;
import io.fotoapparat.capability.provide.CapabilitiesProviderKt;
import io.fotoapparat.characteristic.Characteristics;
import io.fotoapparat.characteristic.LensPosition;
import io.fotoapparat.characteristic.LensPositionCharacteristicKt;
import io.fotoapparat.coroutines.AwaitBroadcastChannel;
import io.fotoapparat.exception.camera.CameraException;
import io.fotoapparat.hardware.metering.FocalRequest;
import io.fotoapparat.hardware.orientation.Orientation;
import io.fotoapparat.hardware.orientation.OrientationResolverKt;
import io.fotoapparat.hardware.orientation.OrientationState;
import io.fotoapparat.log.Logger;
import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.parameter.camera.CameraParameters;
import io.fotoapparat.preview.Frame;
import io.fotoapparat.preview.PreviewStream;
import io.fotoapparat.result.FocusResult;
import io.fotoapparat.result.Photo;
import io.fotoapparat.util.StringExtensionsKt;
import io.fotoapparat.view.Preview;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u0010\u001a\u00060\u000eR\u00020\u000f*\u00060\u000eR\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00060\u000eR\u00020\u000f*\u00060\u000eR\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\n*\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\"H\u0096@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\u00020%H\u0096@ø\u0001\u0000¢\u0006\u0004\b&\u0010$J\u001b\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020%H\u0096@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J:\u00101\u001a\u00020\n2)\u00100\u001a%\u0012\u0013\u0012\u00110+¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\n\u0018\u00010*j\u0004\u0018\u0001`/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\fJ\u000f\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u00109J\u001b\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020:H\u0096@ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\u0019J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020\n*\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0082@ø\u0001\u0000¢\u0006\u0004\bJ\u0010KR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\"0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u001c\u0010`\u001a\b\u0018\u00010\u000eR\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010h\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006o"}, d2 = {"Lio/fotoapparat/hardware/CameraDevice;", "", "Lio/fotoapparat/log/Logger;", "logger", "Lio/fotoapparat/characteristic/Characteristics;", "characteristics", "<init>", "(Lio/fotoapparat/log/Logger;Lio/fotoapparat/characteristic/Characteristics;)V", "", "level", "", "setZoomSafely", "(F)V", "setZoomUnsafe", "Landroid/hardware/Camera$Parameters;", "Landroid/hardware/Camera;", "cacheLocally", "(Landroid/hardware/Camera$Parameters;)Landroid/hardware/Camera$Parameters;", "setInCamera", "Lio/fotoapparat/result/FocusResult;", "focusSafely", "(Landroid/hardware/Camera;)Lio/fotoapparat/result/FocusResult;", "clearFocusingAreas", "(Landroid/hardware/Camera;)V", "open", "()V", "close", "startPreview", "stopPreview", "unlock", "lock", "Lio/fotoapparat/result/Photo;", "takePhoto", "()Lio/fotoapparat/result/Photo;", "Lio/fotoapparat/capability/Capabilities;", "getCapabilities", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/fotoapparat/parameter/camera/CameraParameters;", "getParameters", "cameraParameters", "updateParameters", "(Lio/fotoapparat/parameter/camera/CameraParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lio/fotoapparat/preview/Frame;", "Lkotlin/ParameterName;", "name", "frame", "Lio/fotoapparat/util/FrameProcessor;", "frameProcessor", "updateFrameProcessor", "(Lkotlin/jvm/functions/Function1;)V", "Lio/fotoapparat/hardware/orientation/OrientationState;", "orientationState", "setDisplayOrientation", "(Lio/fotoapparat/hardware/orientation/OrientationState;)V", "setZoom", "autoFocus", "()Lio/fotoapparat/result/FocusResult;", "Lio/fotoapparat/hardware/metering/FocalRequest;", "focalRequest", "setFocalPoint", "(Lio/fotoapparat/hardware/metering/FocalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearFocalPoint", "Lio/fotoapparat/view/Preview;", "preview", "setDisplaySurface", "(Lio/fotoapparat/view/Preview;)V", "Landroid/media/MediaRecorder;", "mediaRecorder", "attachRecordingCamera", "(Landroid/media/MediaRecorder;)V", "Lio/fotoapparat/parameter/Resolution;", "getPreviewResolution", "()Lio/fotoapparat/parameter/Resolution;", "updateFocusingAreas", "(Landroid/hardware/Camera;Lio/fotoapparat/hardware/metering/FocalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CompletableDeferred;", "a", "Lkotlinx/coroutines/CompletableDeferred;", "capabilities", "Lio/fotoapparat/coroutines/AwaitBroadcastChannel;", "b", "Lio/fotoapparat/coroutines/AwaitBroadcastChannel;", "Lio/fotoapparat/preview/PreviewStream;", "c", "Lio/fotoapparat/preview/PreviewStream;", "previewStream", "Landroid/view/Surface;", "d", "Landroid/view/Surface;", "surface", "e", "Landroid/hardware/Camera;", "camera", "f", "Landroid/hardware/Camera$Parameters;", "cachedCameraParameters", "Lio/fotoapparat/hardware/orientation/Orientation;", "g", "Lio/fotoapparat/hardware/orientation/Orientation;", "displayOrientation", "h", "imageOrientation", "i", "previewOrientation", "j", "Lio/fotoapparat/log/Logger;", "k", "Lio/fotoapparat/characteristic/Characteristics;", "getCharacteristics", "()Lio/fotoapparat/characteristic/Characteristics;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public class CameraDevice {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CompletableDeferred capabilities;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AwaitBroadcastChannel cameraParameters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PreviewStream previewStream;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Surface surface;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Camera camera;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Camera.Parameters cachedCameraParameters;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Orientation displayOrientation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Orientation imageOrientation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Orientation previewOrientation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Logger logger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Characteristics characteristics;

    /* JADX INFO: renamed from: io.fotoapparat.hardware.CameraDevice$setFocalPoint$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@ø\u0001\u0000"}, d2 = {"setFocalPoint", "", "focalRequest", "Lio/fotoapparat/hardware/metering/FocalRequest;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {1, 1, 13})
    @DebugMetadata(c = "io/fotoapparat/hardware/CameraDevice", f = "CameraDevice.kt", i = {0, 0, 1, 1}, l = {248, 252, 254}, m = "setFocalPoint$suspendImpl", n = {"this", "focalRequest", "this", "focalRequest"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C11001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C11001(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return CameraDevice.setFocalPoint$suspendImpl(CameraDevice.this, null, this);
        }
    }

    /* JADX INFO: renamed from: io.fotoapparat.hardware.CameraDevice$updateFocusingAreas$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@ø\u0001\u0000"}, d2 = {"updateFocusingAreas", "", "Landroid/hardware/Camera;", "focalRequest", "Lio/fotoapparat/hardware/metering/FocalRequest;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {1, 1, 13})
    @DebugMetadata(c = "io/fotoapparat/hardware/CameraDevice", f = "CameraDevice.kt", i = {0, 0, 0, 0, 0}, l = {342, 350}, m = "updateFocusingAreas", n = {"this", "$receiver", "focalRequest", "focusingAreas", "$receiver"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5"})
    public static final class C11011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C11011(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return CameraDevice.this.updateFocusingAreas(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.fotoapparat.hardware.CameraDevice$updateParameters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@ø\u0001\u0000"}, d2 = {"updateParameters", "", "cameraParameters", "Lio/fotoapparat/parameter/camera/CameraParameters;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {1, 1, 13})
    @DebugMetadata(c = "io/fotoapparat/hardware/CameraDevice", f = "CameraDevice.kt", i = {0, 0}, l = {163, 168}, m = "updateParameters$suspendImpl", n = {"this", "cameraParameters"}, s = {"L$0", "L$1"})
    public static final class C11021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C11021(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return CameraDevice.updateParameters$suspendImpl(CameraDevice.this, null, this);
        }
    }

    public CameraDevice(@NotNull Logger logger, @NotNull Characteristics characteristics) {
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        Intrinsics.checkParameterIsNotNull(characteristics, "characteristics");
        this.logger = logger;
        this.characteristics = characteristics;
        this.capabilities = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.cameraParameters = new AwaitBroadcastChannel(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final Camera.Parameters cacheLocally(@NotNull Camera.Parameters parameters) {
        this.cachedCameraParameters = parameters;
        return parameters;
    }

    private final void clearFocusingAreas(@NotNull Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        parameters.setMeteringAreas(null);
        parameters.setFocusAreas(null);
        camera.setParameters(parameters);
    }

    private final FocusResult focusSafely(@NotNull Camera camera) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            camera.autoFocus(new Camera.AutoFocusCallback() { // from class: io.fotoapparat.hardware.CameraDevice.focusSafely.1
                @Override // android.hardware.Camera.AutoFocusCallback
                public final void onAutoFocus(boolean z, Camera camera2) {
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(3L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
            return FocusResult.Focused.a;
        } catch (Exception e) {
            this.logger.log("Failed to perform autofocus using device " + this.characteristics.getCameraId() + " e: " + e.getMessage());
            return FocusResult.UnableToFocus.a;
        }
    }

    public static /* synthetic */ Object getCapabilities$suspendImpl(CameraDevice cameraDevice, Continuation continuation) {
        cameraDevice.logger.recordMethod();
        return cameraDevice.capabilities.await(continuation);
    }

    public static /* synthetic */ Object getParameters$suspendImpl(CameraDevice cameraDevice, Continuation continuation) {
        cameraDevice.logger.recordMethod();
        return cameraDevice.cameraParameters.getValue(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object setFocalPoint$suspendImpl(io.fotoapparat.hardware.CameraDevice r5, io.fotoapparat.hardware.metering.FocalRequest r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof io.fotoapparat.hardware.CameraDevice.C11001
            if (r0 == 0) goto L13
            r0 = r7
            io.fotoapparat.hardware.CameraDevice$setFocalPoint$1 r0 = (io.fotoapparat.hardware.CameraDevice.C11001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.fotoapparat.hardware.CameraDevice$setFocalPoint$1 r0 = new io.fotoapparat.hardware.CameraDevice$setFocalPoint$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L55
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r5 = r0.L$1
            io.fotoapparat.hardware.metering.FocalRequest r5 = (io.fotoapparat.hardware.metering.FocalRequest) r5
            java.lang.Object r5 = r0.L$0
            io.fotoapparat.hardware.CameraDevice r5 = (io.fotoapparat.hardware.CameraDevice) r5
            boolean r5 = r7 instanceof kotlin.Result.Failure
            if (r5 != 0) goto L35
            goto L8b
        L35:
            kotlin.Result$Failure r7 = (kotlin.Result.Failure) r7
            java.lang.Throwable r5 = r7.exception
            throw r5
        L3a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L42:
            java.lang.Object r5 = r0.L$1
            r6 = r5
            io.fotoapparat.hardware.metering.FocalRequest r6 = (io.fotoapparat.hardware.metering.FocalRequest) r6
            java.lang.Object r5 = r0.L$0
            io.fotoapparat.hardware.CameraDevice r5 = (io.fotoapparat.hardware.CameraDevice) r5
            boolean r2 = r7 instanceof kotlin.Result.Failure
            if (r2 != 0) goto L50
            goto L6d
        L50:
            kotlin.Result$Failure r7 = (kotlin.Result.Failure) r7
            java.lang.Throwable r5 = r7.exception
            throw r5
        L55:
            boolean r2 = r7 instanceof kotlin.Result.Failure
            if (r2 != 0) goto L8f
            io.fotoapparat.log.Logger r7 = r5.logger
            r7.recordMethod()
            kotlinx.coroutines.CompletableDeferred r7 = r5.capabilities
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r7.await(r0)
            if (r7 != r1) goto L6d
            return r1
        L6d:
            io.fotoapparat.capability.Capabilities r7 = (io.fotoapparat.capability.Capabilities) r7
            boolean r7 = io.fotoapparat.hardware.CameraDeviceKt.access$canSetFocusingAreas(r7)
            if (r7 == 0) goto L8c
            android.hardware.Camera r7 = r5.camera
            if (r7 != 0) goto L7e
            java.lang.String r2 = "camera"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L7e:
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r5.updateFocusingAreas(r7, r6, r0)
            if (r7 != r1) goto L8b
            return r1
        L8b:
            return r7
        L8c:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L8f:
            kotlin.Result$Failure r7 = (kotlin.Result.Failure) r7
            java.lang.Throwable r5 = r7.exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.fotoapparat.hardware.CameraDevice.setFocalPoint$suspendImpl(io.fotoapparat.hardware.CameraDevice, io.fotoapparat.hardware.metering.FocalRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Camera.Parameters setInCamera(@NotNull Camera.Parameters parameters) {
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        camera.setParameters(parameters);
        return parameters;
    }

    private final void setZoomSafely(@FloatRange(from = 0.0d, to = 1.0d) float level) {
        try {
            setZoomUnsafe(level);
        } catch (Exception e) {
            this.logger.log("Unable to change zoom level to " + level + " e: " + e.getMessage());
        }
    }

    private final void setZoomUnsafe(@FloatRange(from = 0.0d, to = 1.0d) float level) {
        Camera.Parameters parameters = this.cachedCameraParameters;
        if (parameters == null) {
            Camera camera = this.camera;
            if (camera == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camera");
            }
            parameters = camera.getParameters();
        }
        parameters.setZoom((int) (parameters.getMaxZoom() * level));
        Intrinsics.checkExpressionValueIsNotNull(parameters, "(cachedCameraParameters …toInt()\n                }");
        setInCamera(cacheLocally(parameters));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object updateParameters$suspendImpl(io.fotoapparat.hardware.CameraDevice r4, io.fotoapparat.parameter.camera.CameraParameters r5, kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof io.fotoapparat.hardware.CameraDevice.C11021
            if (r0 == 0) goto L13
            r0 = r6
            io.fotoapparat.hardware.CameraDevice$updateParameters$1 r0 = (io.fotoapparat.hardware.CameraDevice.C11021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.fotoapparat.hardware.CameraDevice$updateParameters$1 r0 = new io.fotoapparat.hardware.CameraDevice$updateParameters$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r4 = r0.L$1
            r5 = r4
            io.fotoapparat.parameter.camera.CameraParameters r5 = (io.fotoapparat.parameter.camera.CameraParameters) r5
            java.lang.Object r4 = r0.L$0
            io.fotoapparat.hardware.CameraDevice r4 = (io.fotoapparat.hardware.CameraDevice) r4
            boolean r0 = r6 instanceof kotlin.Result.Failure
            if (r0 != 0) goto L33
            goto L58
        L33:
            kotlin.Result$Failure r6 = (kotlin.Result.Failure) r6
            java.lang.Throwable r4 = r6.exception
            throw r4
        L38:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L40:
            boolean r2 = r6 instanceof kotlin.Result.Failure
            if (r2 != 0) goto L93
            io.fotoapparat.log.Logger r6 = r4.logger
            r6.recordMethod()
            io.fotoapparat.coroutines.AwaitBroadcastChannel r6 = r4.cameraParameters
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.send(r5, r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            io.fotoapparat.log.Logger r6 = r4.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "New camera parameters are: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r6.log(r0)
            android.hardware.Camera$Parameters r6 = r4.cachedCameraParameters
            if (r6 == 0) goto L73
            goto L85
        L73:
            android.hardware.Camera r6 = r4.camera
            if (r6 != 0) goto L7c
            java.lang.String r0 = "camera"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L7c:
            android.hardware.Camera$Parameters r6 = r6.getParameters()
            java.lang.String r0 = "camera.parameters"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r0)
        L85:
            android.hardware.Camera$Parameters r5 = io.fotoapparat.parameter.camera.apply.CameraParametersApplicatorKt.applyInto(r5, r6)
            android.hardware.Camera$Parameters r5 = r4.cacheLocally(r5)
            r4.setInCamera(r5)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L93:
            kotlin.Result$Failure r6 = (kotlin.Result.Failure) r6
            java.lang.Throwable r4 = r6.exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.fotoapparat.hardware.CameraDevice.updateParameters$suspendImpl(io.fotoapparat.hardware.CameraDevice, io.fotoapparat.parameter.camera.CameraParameters, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void attachRecordingCamera(@NotNull MediaRecorder mediaRecorder) {
        Intrinsics.checkParameterIsNotNull(mediaRecorder, "mediaRecorder");
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        mediaRecorder.setCamera(camera);
    }

    @NotNull
    public FocusResult autoFocus() {
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        return focusSafely(camera);
    }

    public void clearFocalPoint() {
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        clearFocusingAreas(camera);
    }

    public void close() {
        this.logger.recordMethod();
        Surface surface = this.surface;
        if (surface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
        }
        surface.release();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        camera.release();
    }

    @Nullable
    public Object getCapabilities(@NotNull Continuation<? super Capabilities> continuation) {
        return getCapabilities$suspendImpl(this, continuation);
    }

    @NotNull
    public final Characteristics getCharacteristics() {
        return this.characteristics;
    }

    @Nullable
    public Object getParameters(@NotNull Continuation<? super CameraParameters> continuation) {
        return getParameters$suspendImpl(this, continuation);
    }

    @NotNull
    public Resolution getPreviewResolution() {
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        Orientation orientation = this.previewOrientation;
        if (orientation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewOrientation");
        }
        Resolution previewResolution = CameraDeviceKt.getPreviewResolution(camera, orientation);
        this.logger.log("Preview resolution is: " + previewResolution);
        return previewResolution;
    }

    public void lock() {
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        camera.lock();
    }

    public void open() {
        this.logger.recordMethod();
        LensPosition lensPosition = this.characteristics.getLensPosition();
        int cameraId = LensPositionCharacteristicKt.toCameraId(lensPosition);
        try {
            Camera cameraOpen = Camera.open(cameraId);
            Intrinsics.checkExpressionValueIsNotNull(cameraOpen, "Camera.open(cameraId)");
            this.camera = cameraOpen;
            CompletableDeferred completableDeferred = this.capabilities;
            if (cameraOpen == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camera");
            }
            completableDeferred.complete(CapabilitiesProviderKt.getCapabilities(cameraOpen));
            Camera camera = this.camera;
            if (camera == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camera");
            }
            this.previewStream = new PreviewStream(camera);
        } catch (RuntimeException e) {
            throw new CameraException("Failed to open camera with lens position: " + lensPosition + " and id: " + cameraId, e);
        }
    }

    public void setDisplayOrientation(@NotNull OrientationState orientationState) {
        Intrinsics.checkParameterIsNotNull(orientationState, "orientationState");
        this.logger.recordMethod();
        this.imageOrientation = OrientationResolverKt.computeImageOrientation(orientationState.getDeviceOrientation(), this.characteristics.getCameraOrientation(), this.characteristics.isMirrored());
        this.displayOrientation = OrientationResolverKt.computeDisplayOrientation(orientationState.getScreenOrientation(), this.characteristics.getCameraOrientation(), this.characteristics.isMirrored());
        this.previewOrientation = OrientationResolverKt.computePreviewOrientation(orientationState.getScreenOrientation(), this.characteristics.getCameraOrientation(), this.characteristics.isMirrored());
        Logger logger = this.logger;
        StringBuilder sb = new StringBuilder();
        sb.append("Orientations: ");
        sb.append(StringExtensionsKt.getLineSeparator());
        sb.append("Screen orientation (preview) is: ");
        sb.append(orientationState.getScreenOrientation());
        sb.append(". ");
        sb.append(StringExtensionsKt.getLineSeparator());
        sb.append("Camera sensor orientation is always at: ");
        sb.append(this.characteristics.getCameraOrientation());
        sb.append(". ");
        sb.append(StringExtensionsKt.getLineSeparator());
        sb.append("Camera is ");
        sb.append(this.characteristics.isMirrored() ? "mirrored." : "not mirrored.");
        logger.log(sb.toString());
        Logger logger2 = this.logger;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Orientation adjustments: ");
        sb2.append(StringExtensionsKt.getLineSeparator());
        sb2.append("Image orientation will be adjusted by: ");
        Orientation orientation = this.imageOrientation;
        if (orientation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageOrientation");
        }
        sb2.append(orientation.getDegrees());
        sb2.append(" degrees. ");
        sb2.append(StringExtensionsKt.getLineSeparator());
        sb2.append("Display orientation will be adjusted by: ");
        Orientation orientation2 = this.displayOrientation;
        if (orientation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayOrientation");
        }
        sb2.append(orientation2.getDegrees());
        sb2.append(" degrees. ");
        sb2.append(StringExtensionsKt.getLineSeparator());
        sb2.append("Preview orientation will be adjusted by: ");
        Orientation orientation3 = this.previewOrientation;
        if (orientation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewOrientation");
        }
        sb2.append(orientation3.getDegrees());
        sb2.append(" degrees.");
        logger2.log(sb2.toString());
        PreviewStream previewStream = this.previewStream;
        if (previewStream == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewStream");
        }
        Orientation orientation4 = this.previewOrientation;
        if (orientation4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewOrientation");
        }
        previewStream.setFrameOrientation(orientation4);
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        Orientation orientation5 = this.displayOrientation;
        if (orientation5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayOrientation");
        }
        camera.setDisplayOrientation(orientation5.getDegrees());
    }

    public void setDisplaySurface(@NotNull Preview preview) throws IOException {
        Intrinsics.checkParameterIsNotNull(preview, "preview");
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        this.surface = CameraDeviceKt.setDisplaySurface(camera, preview);
    }

    @Nullable
    public Object setFocalPoint(@NotNull FocalRequest focalRequest, @NotNull Continuation<? super Unit> continuation) {
        return setFocalPoint$suspendImpl(this, focalRequest, continuation);
    }

    public void setZoom(@FloatRange(from = 0.0d, to = 1.0d) float level) {
        this.logger.recordMethod();
        setZoomSafely(level);
    }

    public void startPreview() {
        this.logger.recordMethod();
        try {
            Camera camera = this.camera;
            if (camera == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camera");
            }
            camera.startPreview();
        } catch (RuntimeException e) {
            throw new CameraException("Failed to start preview for camera with lens position: " + this.characteristics.getLensPosition() + " and id: " + this.characteristics.getCameraId(), e);
        }
    }

    public void stopPreview() {
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        camera.stopPreview();
    }

    @NotNull
    public Photo takePhoto() {
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        Orientation orientation = this.imageOrientation;
        if (orientation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageOrientation");
        }
        return CameraDeviceKt.takePhoto(camera, orientation.getDegrees());
    }

    public void unlock() {
        this.logger.recordMethod();
        Camera camera = this.camera;
        if (camera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        }
        camera.unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ java.lang.Object updateFocusingAreas(@org.jetbrains.annotations.NotNull android.hardware.Camera r6, @org.jetbrains.annotations.NotNull io.fotoapparat.hardware.metering.FocalRequest r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.fotoapparat.hardware.CameraDevice.C11011
            if (r0 == 0) goto L13
            r0 = r8
            io.fotoapparat.hardware.CameraDevice$updateFocusingAreas$1 r0 = (io.fotoapparat.hardware.CameraDevice.C11011) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.fotoapparat.hardware.CameraDevice$updateFocusingAreas$1 r0 = new io.fotoapparat.hardware.CameraDevice$updateFocusingAreas$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L53
            if (r2 != r3) goto L4b
            java.lang.Object r6 = r0.L$6
            android.hardware.Camera r6 = (android.hardware.Camera) r6
            java.lang.Object r7 = r0.L$5
            android.hardware.Camera$Parameters r7 = (android.hardware.Camera.Parameters) r7
            java.lang.Object r1 = r0.L$4
            android.hardware.Camera$Parameters r1 = (android.hardware.Camera.Parameters) r1
            java.lang.Object r2 = r0.L$3
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r0.L$2
            io.fotoapparat.hardware.metering.FocalRequest r3 = (io.fotoapparat.hardware.metering.FocalRequest) r3
            java.lang.Object r3 = r0.L$1
            android.hardware.Camera r3 = (android.hardware.Camera) r3
            java.lang.Object r0 = r0.L$0
            io.fotoapparat.hardware.CameraDevice r0 = (io.fotoapparat.hardware.CameraDevice) r0
            boolean r0 = r8 instanceof kotlin.Result.Failure
            if (r0 != 0) goto L46
            goto L8e
        L46:
            kotlin.Result$Failure r8 = (kotlin.Result.Failure) r8
            java.lang.Throwable r6 = r8.exception
            throw r6
        L4b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L53:
            boolean r2 = r8 instanceof kotlin.Result.Failure
            if (r2 != 0) goto Lbb
            io.fotoapparat.hardware.orientation.Orientation r8 = r5.displayOrientation
            if (r8 != 0) goto L60
            java.lang.String r2 = "displayOrientation"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L60:
            int r8 = r8.getDegrees()
            io.fotoapparat.characteristic.Characteristics r2 = r5.characteristics
            boolean r2 = r2.isMirrored()
            java.util.List r2 = io.fotoapparat.hardware.metering.convert.FocalPointConverterKt.toFocusAreas(r7, r8, r2)
            android.hardware.Camera$Parameters r8 = r6.getParameters()
            kotlinx.coroutines.CompletableDeferred r4 = r5.capabilities
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r2
            r0.L$4 = r8
            r0.L$5 = r8
            r0.L$6 = r6
            r0.label = r3
            java.lang.Object r7 = r4.await(r0)
            if (r7 != r1) goto L8b
            return r1
        L8b:
            r1 = r8
            r8 = r7
            r7 = r1
        L8e:
            io.fotoapparat.capability.Capabilities r8 = (io.fotoapparat.capability.Capabilities) r8
            int r0 = r8.getMaxMeteringAreas()
            if (r0 <= 0) goto L99
            r7.setMeteringAreas(r2)
        L99:
            int r0 = r8.getMaxFocusAreas()
            if (r0 <= 0) goto Lb5
            java.util.Set r8 = r8.getFocusModes()
            io.fotoapparat.parameter.FocusMode$Auto r0 = io.fotoapparat.parameter.FocusMode.Auto.a
            boolean r8 = r8.contains(r0)
            if (r8 == 0) goto Lb2
            java.lang.String r8 = io.fotoapparat.parameter.camera.convert.FocusModeConverterKt.toCode(r0)
            r7.setFocusMode(r8)
        Lb2:
            r7.setFocusAreas(r2)
        Lb5:
            r6.setParameters(r1)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        Lbb:
            kotlin.Result$Failure r8 = (kotlin.Result.Failure) r8
            java.lang.Throwable r6 = r8.exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.fotoapparat.hardware.CameraDevice.updateFocusingAreas(android.hardware.Camera, io.fotoapparat.hardware.metering.FocalRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void updateFrameProcessor(@Nullable Function1<? super Frame, Unit> frameProcessor) {
        this.logger.recordMethod();
        PreviewStream previewStream = this.previewStream;
        if (previewStream == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewStream");
        }
        previewStream.updateProcessorSafely(frameProcessor);
    }

    @Nullable
    public Object updateParameters(@NotNull CameraParameters cameraParameters, @NotNull Continuation<? super Unit> continuation) {
        return updateParameters$suspendImpl(this, cameraParameters, continuation);
    }
}
