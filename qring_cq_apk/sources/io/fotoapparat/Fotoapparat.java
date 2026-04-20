package io.fotoapparat;

import android.content.Context;
import androidx.annotation.FloatRange;
import com.google.firebase.messaging.Constants;
import io.fotoapparat.capability.Capabilities;
import io.fotoapparat.characteristic.LensPosition;
import io.fotoapparat.concurrent.CameraExecutor;
import io.fotoapparat.configuration.CameraConfiguration;
import io.fotoapparat.configuration.Configuration;
import io.fotoapparat.error.ErrorCallbacksKt;
import io.fotoapparat.exception.camera.CameraException;
import io.fotoapparat.hardware.Device;
import io.fotoapparat.hardware.display.Display;
import io.fotoapparat.hardware.orientation.OrientationSensor;
import io.fotoapparat.log.Logger;
import io.fotoapparat.log.LoggersKt;
import io.fotoapparat.parameter.ScaleType;
import io.fotoapparat.parameter.camera.CameraParameters;
import io.fotoapparat.result.FocusResult;
import io.fotoapparat.result.PendingResult;
import io.fotoapparat.result.PhotoResult;
import io.fotoapparat.routine.camera.StartRoutineKt;
import io.fotoapparat.routine.camera.StopRoutineKt;
import io.fotoapparat.routine.camera.SwitchCameraRoutineKt;
import io.fotoapparat.routine.camera.UpdateConfigurationRoutineKt;
import io.fotoapparat.routine.zoom.UpdateZoomLevelRoutineKt;
import io.fotoapparat.selector.LensPositionSelectorsKt;
import io.fotoapparat.selector.SelectorsKt;
import io.fotoapparat.view.CameraRenderer;
import io.fotoapparat.view.FocalPointSelector;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 R2\u00020\u0001:\u0001SB\u008e\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012%\b\u0002\u0010\r\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bj\u0002`\u000b¢\u0006\u0002\b\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0018\b\u0002\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\bj\u0002`\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\f\u0012\u0004\u0012\u00020#0\"j\u0002`$¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\f\u0012\u0004\u0012\u00020'0\"j\u0002`(¢\u0006\u0004\b)\u0010&J\u001b\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130,2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130,2\b\b\u0001\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0000¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\b\u0012\u0004\u0012\u0002050\"¢\u0006\u0004\b6\u0010&J:\u00107\u001a\u00020\u00132#\u0010\r\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bj\u0002`\u000b¢\u0006\u0002\b\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b7\u00108J2\u0010;\u001a\u00020:2#\u00109\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bj\u0002`\u000b¢\u0006\u0002\b\f¢\u0006\u0004\b;\u0010<R$\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\bj\u0002`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lio/fotoapparat/Fotoapparat;", "", "Landroid/content/Context;", "context", "Lio/fotoapparat/view/CameraRenderer;", "view", "Lio/fotoapparat/view/FocalPointSelector;", "focusView", "Lkotlin/Function1;", "", "Lio/fotoapparat/characteristic/LensPosition;", "Lio/fotoapparat/selector/LensPositionSelector;", "Lkotlin/ExtensionFunctionType;", "lensPosition", "Lio/fotoapparat/parameter/ScaleType;", "scaleType", "Lio/fotoapparat/configuration/CameraConfiguration;", "cameraConfiguration", "Lio/fotoapparat/exception/camera/CameraException;", "", "Lio/fotoapparat/error/CameraErrorCallback;", "cameraErrorCallback", "Lio/fotoapparat/concurrent/CameraExecutor;", "executor", "Lio/fotoapparat/log/Logger;", "logger", "<init>", "(Landroid/content/Context;Lio/fotoapparat/view/CameraRenderer;Lio/fotoapparat/view/FocalPointSelector;Lkotlin/jvm/functions/Function1;Lio/fotoapparat/parameter/ScaleType;Lio/fotoapparat/configuration/CameraConfiguration;Lkotlin/jvm/functions/Function1;Lio/fotoapparat/concurrent/CameraExecutor;Lio/fotoapparat/log/Logger;)V", "start", "()V", "stop", "Lio/fotoapparat/result/PhotoResult;", "takePicture", "()Lio/fotoapparat/result/PhotoResult;", "Lio/fotoapparat/result/PendingResult;", "Lio/fotoapparat/capability/Capabilities;", "Lio/fotoapparat/result/CapabilitiesResult;", "getCapabilities", "()Lio/fotoapparat/result/PendingResult;", "Lio/fotoapparat/parameter/camera/CameraParameters;", "Lio/fotoapparat/result/ParametersResult;", "getCurrentParameters", "Lio/fotoapparat/configuration/Configuration;", "newConfiguration", "Ljava/util/concurrent/Future;", "updateConfiguration", "(Lio/fotoapparat/configuration/Configuration;)Ljava/util/concurrent/Future;", "", "zoomLevel", "setZoom", "(F)Ljava/util/concurrent/Future;", "autoFocus", "()Lio/fotoapparat/Fotoapparat;", "Lio/fotoapparat/result/FocusResult;", "focus", "switchTo", "(Lkotlin/jvm/functions/Function1;Lio/fotoapparat/configuration/CameraConfiguration;)V", "selector", "", "isAvailable", "(Lkotlin/jvm/functions/Function1;)Z", "a", "Lkotlin/jvm/functions/Function1;", "mainThreadErrorCallback", "Lio/fotoapparat/hardware/display/Display;", "b", "Lio/fotoapparat/hardware/display/Display;", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "Lio/fotoapparat/hardware/Device;", "c", "Lio/fotoapparat/hardware/Device;", "device", "Lio/fotoapparat/hardware/orientation/OrientationSensor;", "d", "Lkotlin/Lazy;", "getOrientationSensor", "()Lio/fotoapparat/hardware/orientation/OrientationSensor;", "orientationSensor", "e", "Lio/fotoapparat/concurrent/CameraExecutor;", "f", "Lio/fotoapparat/log/Logger;", "i", "Companion", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class Fotoapparat {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1 mainThreadErrorCallback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Display display;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Device device;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy orientationSensor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CameraExecutor executor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Logger logger;
    public static final /* synthetic */ KProperty[] g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Fotoapparat.class), "orientationSensor", "getOrientationSensor()Lio/fotoapparat/hardware/orientation/OrientationSensor;"))};

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final CameraExecutor h = new CameraExecutor(null, 1, null);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/fotoapparat/Fotoapparat$Companion;", "", "()V", "EXECUTOR", "Lio/fotoapparat/concurrent/CameraExecutor;", "with", "Lio/fotoapparat/FotoapparatBuilder;", "context", "Landroid/content/Context;", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final FotoapparatBuilder with(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return new FotoapparatBuilder(context);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmOverloads
    public Fotoapparat(@NotNull Context context, @NotNull CameraRenderer cameraRenderer) {
        this(context, cameraRenderer, null, null, null, null, null, null, null, 508, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrientationSensor getOrientationSensor() {
        Lazy lazy = this.orientationSensor;
        KProperty kProperty = g[0];
        return (OrientationSensor) lazy.getValue();
    }

    @JvmStatic
    @NotNull
    public static final FotoapparatBuilder with(@NotNull Context context) {
        return INSTANCE.with(context);
    }

    @NotNull
    public final Fotoapparat autoFocus() {
        this.logger.recordMethod();
        focus();
        return this;
    }

    @NotNull
    public final PendingResult<FocusResult> focus() {
        this.logger.recordMethod();
        return PendingResult.INSTANCE.fromFuture$fotoapparat_release(this.executor.execute(new CameraExecutor.Operation(true, new Fotoapparat$focus$future$1(this.device))), this.logger);
    }

    @NotNull
    public final PendingResult<Capabilities> getCapabilities() {
        this.logger.recordMethod();
        return PendingResult.INSTANCE.fromFuture$fotoapparat_release(this.executor.execute(new CameraExecutor.Operation(true, new Fotoapparat$getCapabilities$future$1(this.device))), this.logger);
    }

    @NotNull
    public final PendingResult<CameraParameters> getCurrentParameters() {
        this.logger.recordMethod();
        return PendingResult.INSTANCE.fromFuture$fotoapparat_release(this.executor.execute(new CameraExecutor.Operation(true, new Fotoapparat$getCurrentParameters$future$1(this.device))), this.logger);
    }

    public final boolean isAvailable(@NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        return this.device.canSelectCamera(selector);
    }

    @NotNull
    public final Future<Unit> setZoom(@FloatRange(from = 0.0d, to = 1.0d) final float zoomLevel) {
        return this.executor.execute(new CameraExecutor.Operation(true, new Function0<Unit>() { // from class: io.fotoapparat.Fotoapparat.setZoom.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws InterruptedException {
                Fotoapparat.this.logger.recordMethod();
                UpdateZoomLevelRoutineKt.updateZoomLevel(Fotoapparat.this.device, zoomLevel);
            }
        }));
    }

    public final void start() {
        this.logger.recordMethod();
        this.executor.execute(new CameraExecutor.Operation(false, new Function0<Unit>() { // from class: io.fotoapparat.Fotoapparat.start.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws InterruptedException {
                StartRoutineKt.bootStart(Fotoapparat.this.device, Fotoapparat.this.getOrientationSensor(), Fotoapparat.this.mainThreadErrorCallback);
            }
        }, 1, null));
    }

    public final void stop() {
        this.logger.recordMethod();
        this.executor.cancelTasks();
        this.executor.execute(new CameraExecutor.Operation(false, new Function0<Unit>() { // from class: io.fotoapparat.Fotoapparat.stop.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StopRoutineKt.shutDown(Fotoapparat.this.device, Fotoapparat.this.getOrientationSensor());
            }
        }, 1, null));
    }

    public final void switchTo(@NotNull final Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> lensPosition, @NotNull final CameraConfiguration cameraConfiguration) {
        Intrinsics.checkParameterIsNotNull(lensPosition, "lensPosition");
        Intrinsics.checkParameterIsNotNull(cameraConfiguration, "cameraConfiguration");
        this.logger.recordMethod();
        this.executor.execute(new CameraExecutor.Operation(true, new Function0<Unit>() { // from class: io.fotoapparat.Fotoapparat.switchTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws InterruptedException {
                SwitchCameraRoutineKt.switchCamera(Fotoapparat.this.device, lensPosition, cameraConfiguration, Fotoapparat.this.mainThreadErrorCallback, Fotoapparat.this.getOrientationSensor());
            }
        }));
    }

    @NotNull
    public final PhotoResult takePicture() {
        this.logger.recordMethod();
        return PhotoResult.INSTANCE.fromFuture$fotoapparat_release(this.executor.execute(new CameraExecutor.Operation(true, new Fotoapparat$takePicture$future$1(this.device))), this.logger);
    }

    @NotNull
    public final Future<Unit> updateConfiguration(@NotNull final Configuration newConfiguration) {
        Intrinsics.checkParameterIsNotNull(newConfiguration, "newConfiguration");
        return this.executor.execute(new CameraExecutor.Operation(true, new Function0<Unit>() { // from class: io.fotoapparat.Fotoapparat.updateConfiguration.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws InterruptedException {
                Fotoapparat.this.logger.recordMethod();
                UpdateConfigurationRoutineKt.updateDeviceConfiguration(Fotoapparat.this.device, newConfiguration);
            }
        }));
    }

    @JvmOverloads
    public Fotoapparat(@NotNull Context context, @NotNull CameraRenderer cameraRenderer, @Nullable FocalPointSelector focalPointSelector) {
        this(context, cameraRenderer, focalPointSelector, null, null, null, null, null, null, 504, null);
    }

    @JvmOverloads
    public Fotoapparat(@NotNull Context context, @NotNull CameraRenderer cameraRenderer, @Nullable FocalPointSelector focalPointSelector, @NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> function1) {
        this(context, cameraRenderer, focalPointSelector, function1, null, null, null, null, null, 496, null);
    }

    @JvmOverloads
    public Fotoapparat(@NotNull Context context, @NotNull CameraRenderer cameraRenderer, @Nullable FocalPointSelector focalPointSelector, @NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> function1, @NotNull ScaleType scaleType) {
        this(context, cameraRenderer, focalPointSelector, function1, scaleType, null, null, null, null, 480, null);
    }

    @JvmOverloads
    public Fotoapparat(@NotNull Context context, @NotNull CameraRenderer cameraRenderer, @Nullable FocalPointSelector focalPointSelector, @NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> function1, @NotNull ScaleType scaleType, @NotNull CameraConfiguration cameraConfiguration) {
        this(context, cameraRenderer, focalPointSelector, function1, scaleType, cameraConfiguration, null, null, null, 448, null);
    }

    @JvmOverloads
    public Fotoapparat(@NotNull Context context, @NotNull CameraRenderer cameraRenderer, @Nullable FocalPointSelector focalPointSelector, @NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> function1, @NotNull ScaleType scaleType, @NotNull CameraConfiguration cameraConfiguration, @NotNull Function1<? super CameraException, Unit> function12) {
        this(context, cameraRenderer, focalPointSelector, function1, scaleType, cameraConfiguration, function12, null, null, 384, null);
    }

    @JvmOverloads
    public Fotoapparat(@NotNull Context context, @NotNull CameraRenderer cameraRenderer, @Nullable FocalPointSelector focalPointSelector, @NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> function1, @NotNull ScaleType scaleType, @NotNull CameraConfiguration cameraConfiguration, @NotNull Function1<? super CameraException, Unit> function12, @NotNull CameraExecutor cameraExecutor) {
        this(context, cameraRenderer, focalPointSelector, function1, scaleType, cameraConfiguration, function12, cameraExecutor, null, 256, null);
    }

    @JvmOverloads
    public Fotoapparat(@NotNull final Context context, @NotNull CameraRenderer view, @Nullable FocalPointSelector focalPointSelector, @NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> lensPosition, @NotNull ScaleType scaleType, @NotNull CameraConfiguration cameraConfiguration, @NotNull Function1<? super CameraException, Unit> cameraErrorCallback, @NotNull CameraExecutor executor, @NotNull Logger logger) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(lensPosition, "lensPosition");
        Intrinsics.checkParameterIsNotNull(scaleType, "scaleType");
        Intrinsics.checkParameterIsNotNull(cameraConfiguration, "cameraConfiguration");
        Intrinsics.checkParameterIsNotNull(cameraErrorCallback, "cameraErrorCallback");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.executor = executor;
        this.logger = logger;
        this.mainThreadErrorCallback = ErrorCallbacksKt.onMainThread(cameraErrorCallback);
        Display display = new Display(context);
        this.display = display;
        this.device = new Device(logger, display, scaleType, view, focalPointSelector, executor, 0, cameraConfiguration, lensPosition, 64, null);
        this.orientationSensor = LazyKt.lazy(new Function0<OrientationSensor>() { // from class: io.fotoapparat.Fotoapparat$orientationSensor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OrientationSensor invoke() {
                return new OrientationSensor(context, this.this$0.device);
            }
        });
        logger.recordMethod();
    }

    @JvmOverloads
    public /* synthetic */ Fotoapparat(Context context, CameraRenderer cameraRenderer, FocalPointSelector focalPointSelector, Function1 function1, ScaleType scaleType, CameraConfiguration cameraConfiguration, Function1 function12, CameraExecutor cameraExecutor, Logger logger, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, cameraRenderer, (i & 4) != 0 ? null : focalPointSelector, (i & 8) != 0 ? SelectorsKt.firstAvailable(LensPositionSelectorsKt.back(), LensPositionSelectorsKt.front(), LensPositionSelectorsKt.external()) : function1, (i & 16) != 0 ? ScaleType.CenterCrop : scaleType, (i & 32) != 0 ? CameraConfiguration.INSTANCE.m76default() : cameraConfiguration, (i & 64) != 0 ? new Function1<CameraException, Unit>() { // from class: io.fotoapparat.Fotoapparat.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CameraException it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CameraException cameraException) {
                invoke2(cameraException);
                return Unit.a;
            }
        } : function12, (i & 128) != 0 ? h : cameraExecutor, (i & 256) != 0 ? LoggersKt.none() : logger);
    }
}
