package io.fotoapparat;

import android.content.Context;
import io.fotoapparat.characteristic.LensPosition;
import io.fotoapparat.configuration.CameraConfiguration;
import io.fotoapparat.error.CameraErrorListener;
import io.fotoapparat.exception.camera.CameraException;
import io.fotoapparat.log.Logger;
import io.fotoapparat.log.LoggersKt;
import io.fotoapparat.parameter.Flash;
import io.fotoapparat.parameter.FocusMode;
import io.fotoapparat.parameter.FpsRange;
import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.parameter.ScaleType;
import io.fotoapparat.preview.Frame;
import io.fotoapparat.preview.FrameProcessor;
import io.fotoapparat.selector.LensPositionSelectorsKt;
import io.fotoapparat.selector.SelectorsKt;
import io.fotoapparat.view.CameraRenderer;
import io.fotoapparat.view.FocusView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ2\u0010\u0011\u001a\u00020\u00002#\u0010\u0010\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bj\u0002`\u000e¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J2\u0010\u0019\u001a\u00020\u00002#\u0010\u0010\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000bj\u0002`\u0018¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0019\u0010\u0012J2\u0010\u001a\u001a\u00020\u00002#\u0010\u0010\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000bj\u0002`\u0018¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u001a\u0010\u0012J2\u0010\u001d\u001a\u00020\u00002#\u0010\u0010\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u000bj\u0002`\u001c¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u001d\u0010\u0012J2\u0010 \u001a\u00020\u00002#\u0010\u0010\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000bj\u0002`\u001f¢\u0006\u0002\b\u000f¢\u0006\u0004\b \u0010\u0012J2\u0010#\u001a\u00020\u00002#\u0010\u0010\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\f\u0012\u0006\u0012\u0004\u0018\u00010!0\u000bj\u0002`\"¢\u0006\u0002\b\u000f¢\u0006\u0004\b#\u0010\u0012J2\u0010&\u001a\u00020\u00002#\u0010\u0010\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\f\u0012\u0006\u0012\u0004\u0018\u00010$0\u000bj\u0002`%¢\u0006\u0002\b\u000f¢\u0006\u0004\b&\u0010\u0012J,\u0010)\u001a\u00020\u00002\u001d\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010$0\u000bj\u0002`(¢\u0006\u0002\b\u000f¢\u0006\u0004\b)\u0010\u0012J,\u0010+\u001a\u00020\u00002\u001d\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010$0\u000bj\u0002`*¢\u0006\u0002\b\u000f¢\u0006\u0004\b+\u0010\u0012J4\u00102\u001a\u00020\u00002%\u00102\u001a!\u0012\u0013\u0012\u00110,¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u0002000\u000bj\u0002`1¢\u0006\u0004\b2\u0010\u0012J\u0017\u00102\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u000103¢\u0006\u0004\b2\u00104J\u0015\u00106\u001a\u00020\u00002\u0006\u00106\u001a\u000205¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00002\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J%\u0010:\u001a\u00020\u00002\u0016\u00109\u001a\u0012\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u0002000\u000bj\u0002`=¢\u0006\u0004\b:\u0010\u0012J\u0015\u0010>\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u00020\u00002\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\b¢\u0006\u0004\bC\u0010DR?\u0010K\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bj\u0002`\u000e¢\u0006\u0002\b\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR2\u0010:\u001a\u0012\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u0002000\u000bj\u0002`=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010A\u001a\u0004\u0018\u00010@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\u0014\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u00106\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010n\u001a\u00020g8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006q"}, d2 = {"Lio/fotoapparat/FotoapparatBuilder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lio/fotoapparat/view/CameraRenderer;", "renderer", "Lio/fotoapparat/Fotoapparat;", "buildInternal", "(Lio/fotoapparat/view/CameraRenderer;)Lio/fotoapparat/Fotoapparat;", "Lkotlin/Function1;", "", "Lio/fotoapparat/characteristic/LensPosition;", "Lio/fotoapparat/selector/LensPositionSelector;", "Lkotlin/ExtensionFunctionType;", "selector", "lensPosition", "(Lkotlin/jvm/functions/Function1;)Lio/fotoapparat/FotoapparatBuilder;", "Lio/fotoapparat/parameter/ScaleType;", "scaleType", "previewScaleType", "(Lio/fotoapparat/parameter/ScaleType;)Lio/fotoapparat/FotoapparatBuilder;", "Lio/fotoapparat/parameter/Resolution;", "Lio/fotoapparat/selector/ResolutionSelector;", "photoResolution", "previewResolution", "Lio/fotoapparat/parameter/FocusMode;", "Lio/fotoapparat/selector/FocusModeSelector;", "focusMode", "Lio/fotoapparat/parameter/Flash;", "Lio/fotoapparat/selector/FlashSelector;", "flash", "Lio/fotoapparat/parameter/FpsRange;", "Lio/fotoapparat/selector/FpsRangeSelector;", "previewFpsRange", "", "Lio/fotoapparat/selector/SensorSensitivitySelector;", "sensorSensitivity", "Lkotlin/ranges/IntRange;", "Lio/fotoapparat/selector/QualitySelector;", "jpegQuality", "Lio/fotoapparat/selector/ExposureSelector;", "exposureCompensation", "Lio/fotoapparat/preview/Frame;", "Lkotlin/ParameterName;", "name", "frame", "", "Lio/fotoapparat/util/FrameProcessor;", "frameProcessor", "Lio/fotoapparat/preview/FrameProcessor;", "(Lio/fotoapparat/preview/FrameProcessor;)Lio/fotoapparat/FotoapparatBuilder;", "Lio/fotoapparat/log/Logger;", "logger", "(Lio/fotoapparat/log/Logger;)Lio/fotoapparat/FotoapparatBuilder;", "Lio/fotoapparat/error/CameraErrorListener;", "callback", "cameraErrorCallback", "(Lio/fotoapparat/error/CameraErrorListener;)Lio/fotoapparat/FotoapparatBuilder;", "Lio/fotoapparat/exception/camera/CameraException;", "Lio/fotoapparat/error/CameraErrorCallback;", "into", "(Lio/fotoapparat/view/CameraRenderer;)Lio/fotoapparat/FotoapparatBuilder;", "Lio/fotoapparat/view/FocusView;", "focusView", "(Lio/fotoapparat/view/FocusView;)Lio/fotoapparat/FotoapparatBuilder;", "build", "()Lio/fotoapparat/Fotoapparat;", "a", "Lkotlin/jvm/functions/Function1;", "getLensPositionSelector$fotoapparat_release", "()Lkotlin/jvm/functions/Function1;", "setLensPositionSelector$fotoapparat_release", "(Lkotlin/jvm/functions/Function1;)V", "lensPositionSelector", "b", "getCameraErrorCallback$fotoapparat_release", "setCameraErrorCallback$fotoapparat_release", "c", "Lio/fotoapparat/view/CameraRenderer;", "getRenderer$fotoapparat_release", "()Lio/fotoapparat/view/CameraRenderer;", "setRenderer$fotoapparat_release", "(Lio/fotoapparat/view/CameraRenderer;)V", "d", "Lio/fotoapparat/view/FocusView;", "getFocusView$fotoapparat_release", "()Lio/fotoapparat/view/FocusView;", "setFocusView$fotoapparat_release", "(Lio/fotoapparat/view/FocusView;)V", "e", "Lio/fotoapparat/parameter/ScaleType;", "getScaleType$fotoapparat_release", "()Lio/fotoapparat/parameter/ScaleType;", "setScaleType$fotoapparat_release", "(Lio/fotoapparat/parameter/ScaleType;)V", "f", "Lio/fotoapparat/log/Logger;", "getLogger$fotoapparat_release", "()Lio/fotoapparat/log/Logger;", "setLogger$fotoapparat_release", "(Lio/fotoapparat/log/Logger;)V", "Lio/fotoapparat/configuration/CameraConfiguration;", "g", "Lio/fotoapparat/configuration/CameraConfiguration;", "getConfiguration$fotoapparat_release", "()Lio/fotoapparat/configuration/CameraConfiguration;", "setConfiguration$fotoapparat_release", "(Lio/fotoapparat/configuration/CameraConfiguration;)V", "configuration", "h", "Landroid/content/Context;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class FotoapparatBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1 lensPositionSelector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1 cameraErrorCallback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CameraRenderer renderer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public FocusView focusView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ScaleType scaleType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Logger logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public CameraConfiguration configuration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Context context;

    public FotoapparatBuilder(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.context = context;
        this.lensPositionSelector = SelectorsKt.firstAvailable(LensPositionSelectorsKt.back(), LensPositionSelectorsKt.front(), LensPositionSelectorsKt.external());
        this.cameraErrorCallback = new Function1<CameraException, Unit>() { // from class: io.fotoapparat.FotoapparatBuilder.cameraErrorCallback.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CameraException it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CameraException cameraException) {
                invoke2(cameraException);
                return Unit.a;
            }
        };
        this.scaleType = ScaleType.CenterCrop;
        this.logger = LoggersKt.none();
        this.configuration = CameraConfiguration.INSTANCE.m76default();
    }

    private final Fotoapparat buildInternal(CameraRenderer renderer) {
        if (renderer == null) {
            throw new IllegalStateException("CameraRenderer is mandatory.");
        }
        return new Fotoapparat(this.context, renderer, this.focusView, this.lensPositionSelector, this.scaleType, this.configuration, this.cameraErrorCallback, null, this.logger, 128, null);
    }

    @NotNull
    public final Fotoapparat build() {
        return buildInternal(this.renderer);
    }

    @NotNull
    public final FotoapparatBuilder cameraErrorCallback(@NotNull final CameraErrorListener callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.cameraErrorCallback = new Function1<CameraException, Unit>() { // from class: io.fotoapparat.FotoapparatBuilder$cameraErrorCallback$$inlined$apply$lambda$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CameraException cameraException) {
                invoke2(cameraException);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CameraException it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                callback.onError(it);
            }
        };
        return this;
    }

    @NotNull
    public final FotoapparatBuilder exposureCompensation(@NotNull Function1<? super IntRange, Integer> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, null, selector, null, null, null, null, null, null, 1015, null);
        return this;
    }

    @NotNull
    public final FotoapparatBuilder flash(@NotNull Function1<? super Iterable<? extends Flash>, ? extends Flash> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, selector, null, null, null, null, null, null, null, null, null, 1022, null);
        return this;
    }

    @NotNull
    public final FotoapparatBuilder focusMode(@NotNull Function1<? super Iterable<? extends FocusMode>, ? extends FocusMode> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, selector, null, null, null, null, null, null, null, null, 1021, null);
        return this;
    }

    @NotNull
    public final FotoapparatBuilder focusView(@NotNull FocusView focusView) {
        Intrinsics.checkParameterIsNotNull(focusView, "focusView");
        this.focusView = focusView;
        return this;
    }

    @NotNull
    public final FotoapparatBuilder frameProcessor(@NotNull Function1<? super Frame, Unit> frameProcessor) {
        Intrinsics.checkParameterIsNotNull(frameProcessor, "frameProcessor");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, null, null, frameProcessor, null, null, null, null, null, 1007, null);
        return this;
    }

    @NotNull
    public final Function1<CameraException, Unit> getCameraErrorCallback$fotoapparat_release() {
        return this.cameraErrorCallback;
    }

    @NotNull
    /* JADX INFO: renamed from: getConfiguration$fotoapparat_release, reason: from getter */
    public final CameraConfiguration getConfiguration() {
        return this.configuration;
    }

    @Nullable
    /* JADX INFO: renamed from: getFocusView$fotoapparat_release, reason: from getter */
    public final FocusView getFocusView() {
        return this.focusView;
    }

    @NotNull
    public final Function1<Iterable<? extends LensPosition>, LensPosition> getLensPositionSelector$fotoapparat_release() {
        return this.lensPositionSelector;
    }

    @NotNull
    /* JADX INFO: renamed from: getLogger$fotoapparat_release, reason: from getter */
    public final Logger getLogger() {
        return this.logger;
    }

    @Nullable
    /* JADX INFO: renamed from: getRenderer$fotoapparat_release, reason: from getter */
    public final CameraRenderer getRenderer() {
        return this.renderer;
    }

    @NotNull
    /* JADX INFO: renamed from: getScaleType$fotoapparat_release, reason: from getter */
    public final ScaleType getScaleType() {
        return this.scaleType;
    }

    @NotNull
    public final FotoapparatBuilder into(@NotNull CameraRenderer renderer) {
        Intrinsics.checkParameterIsNotNull(renderer, "renderer");
        this.renderer = renderer;
        return this;
    }

    @NotNull
    public final FotoapparatBuilder jpegQuality(@NotNull Function1<? super IntRange, Integer> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, selector, null, null, null, null, null, null, null, 1019, null);
        return this;
    }

    @NotNull
    public final FotoapparatBuilder lensPosition(@NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.lensPositionSelector = selector;
        return this;
    }

    @NotNull
    public final FotoapparatBuilder logger(@NotNull Logger logger) {
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.logger = logger;
        return this;
    }

    @NotNull
    public final FotoapparatBuilder photoResolution(@NotNull Function1<? super Iterable<Resolution>, Resolution> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, null, null, null, null, null, null, selector, null, 767, null);
        return this;
    }

    @NotNull
    public final FotoapparatBuilder previewFpsRange(@NotNull Function1<? super Iterable<FpsRange>, FpsRange> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, null, null, null, selector, null, null, null, null, 991, null);
        return this;
    }

    @NotNull
    public final FotoapparatBuilder previewResolution(@NotNull Function1<? super Iterable<Resolution>, Resolution> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, null, null, null, null, null, null, null, selector, 511, null);
        return this;
    }

    @NotNull
    public final FotoapparatBuilder previewScaleType(@NotNull ScaleType scaleType) {
        Intrinsics.checkParameterIsNotNull(scaleType, "scaleType");
        this.scaleType = scaleType;
        return this;
    }

    @NotNull
    public final FotoapparatBuilder sensorSensitivity(@NotNull Function1<? super Iterable<Integer>, Integer> selector) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, null, null, null, null, null, selector, null, null, 895, null);
        return this;
    }

    public final void setCameraErrorCallback$fotoapparat_release(@NotNull Function1<? super CameraException, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.cameraErrorCallback = function1;
    }

    public final void setConfiguration$fotoapparat_release(@NotNull CameraConfiguration cameraConfiguration) {
        Intrinsics.checkParameterIsNotNull(cameraConfiguration, "<set-?>");
        this.configuration = cameraConfiguration;
    }

    public final void setFocusView$fotoapparat_release(@Nullable FocusView focusView) {
        this.focusView = focusView;
    }

    public final void setLensPositionSelector$fotoapparat_release(@NotNull Function1<? super Iterable<? extends LensPosition>, ? extends LensPosition> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.lensPositionSelector = function1;
    }

    public final void setLogger$fotoapparat_release(@NotNull Logger logger) {
        Intrinsics.checkParameterIsNotNull(logger, "<set-?>");
        this.logger = logger;
    }

    public final void setRenderer$fotoapparat_release(@Nullable CameraRenderer cameraRenderer) {
        this.renderer = cameraRenderer;
    }

    public final void setScaleType$fotoapparat_release(@NotNull ScaleType scaleType) {
        Intrinsics.checkParameterIsNotNull(scaleType, "<set-?>");
        this.scaleType = scaleType;
    }

    @NotNull
    public final FotoapparatBuilder cameraErrorCallback(@NotNull Function1<? super CameraException, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.cameraErrorCallback = callback;
        return this;
    }

    @NotNull
    public final FotoapparatBuilder frameProcessor(@Nullable FrameProcessor frameProcessor) {
        this.configuration = CameraConfiguration.copy$default(this.configuration, null, null, null, null, frameProcessor != null ? new FotoapparatBuilder$frameProcessor$2$1$1(frameProcessor) : null, null, null, null, null, null, 1007, null);
        return this;
    }
}
