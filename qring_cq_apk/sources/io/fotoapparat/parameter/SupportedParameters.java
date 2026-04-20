package io.fotoapparat.parameter;

import android.hardware.Camera;
import io.fotoapparat.parameter.Zoom;
import io.fotoapparat.parameter.extract.RawValuesExtractorKt;
import io.fotoapparat.util.ListConvertionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR%\u0010\u0014\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00030\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\fR%\u0010\u0017\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00030\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\fR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\fR\u001b\u0010$\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\n\u001a\u0004\b'\u0010(R)\u0010-\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\b0\b0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b,\u0010\fR\u001b\u00102\u001a\u00020.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\n\u001a\u0004\b0\u00101R\u001b\u00105\u001a\u00020.8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\n\u001a\u0004\b4\u00101R\u001b\u00109\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\n\u001a\u0004\b7\u00108R\u001b\u0010<\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\n\u001a\u0004\b;\u00108R\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lio/fotoapparat/parameter/SupportedParameters;", "", "Landroid/hardware/Camera$Parameters;", "Landroid/hardware/Camera;", "cameraParameters", "<init>", "(Landroid/hardware/Camera$Parameters;)V", "", "", "a", "Lkotlin/Lazy;", "getFlashModes", "()Ljava/util/List;", "flashModes", "b", "getFocusModes", "focusModes", "Landroid/hardware/Camera$Size;", "c", "getPreviewResolutions", "previewResolutions", "d", "getPictureResolutions", "pictureResolutions", "", "e", "getSupportedPreviewFpsRanges", "supportedPreviewFpsRanges", "", "f", "getSensorSensitivities", "sensorSensitivities", "Lio/fotoapparat/parameter/Zoom;", "g", "getSupportedZoom", "()Lio/fotoapparat/parameter/Zoom;", "supportedZoom", "", "h", "getSupportedSmoothZoom", "()Z", "supportedSmoothZoom", "kotlin.jvm.PlatformType", "i", "getSupportedAutoBandingModes", "supportedAutoBandingModes", "Lkotlin/ranges/IntRange;", "j", "getJpegQualityRange", "()Lkotlin/ranges/IntRange;", "jpegQualityRange", "k", "getExposureCompensationRange", "exposureCompensationRange", "l", "getMaxNumFocusAreas", "()I", "maxNumFocusAreas", "m", "getMaxNumMeteringAreas", "maxNumMeteringAreas", "n", "Landroid/hardware/Camera$Parameters;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class SupportedParameters {
    public static final /* synthetic */ KProperty[] o = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "flashModes", "getFlashModes()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "focusModes", "getFocusModes()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "previewResolutions", "getPreviewResolutions()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "pictureResolutions", "getPictureResolutions()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "supportedPreviewFpsRanges", "getSupportedPreviewFpsRanges()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "sensorSensitivities", "getSensorSensitivities()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "supportedZoom", "getSupportedZoom()Lio/fotoapparat/parameter/Zoom;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "supportedSmoothZoom", "getSupportedSmoothZoom()Z")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "supportedAutoBandingModes", "getSupportedAutoBandingModes()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "jpegQualityRange", "getJpegQualityRange()Lkotlin/ranges/IntRange;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "exposureCompensationRange", "getExposureCompensationRange()Lkotlin/ranges/IntRange;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "maxNumFocusAreas", "getMaxNumFocusAreas()I")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SupportedParameters.class), "maxNumMeteringAreas", "getMaxNumMeteringAreas()I"))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy flashModes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy focusModes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy previewResolutions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy pictureResolutions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy supportedPreviewFpsRanges;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy sensorSensitivities;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy supportedZoom;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Lazy supportedSmoothZoom;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy supportedAutoBandingModes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy jpegQualityRange;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy exposureCompensationRange;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy maxNumFocusAreas;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy maxNumMeteringAreas;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Camera.Parameters cameraParameters;

    public SupportedParameters(@NotNull Camera.Parameters cameraParameters) {
        Intrinsics.checkParameterIsNotNull(cameraParameters, "cameraParameters");
        this.cameraParameters = cameraParameters;
        this.flashModes = LazyKt.lazy(new Function0<List<? extends String>>() { // from class: io.fotoapparat.parameter.SupportedParameters$flashModes$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends String> invoke() {
                List<String> supportedFlashModes = this.this$0.cameraParameters.getSupportedFlashModes();
                return supportedFlashModes != null ? supportedFlashModes : CollectionsKt.listOf("off");
            }
        });
        this.focusModes = LazyKt.lazy(new Function0<List<String>>() { // from class: io.fotoapparat.parameter.SupportedParameters$focusModes$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<String> invoke() {
                return this.this$0.cameraParameters.getSupportedFocusModes();
            }
        });
        this.previewResolutions = LazyKt.lazy(new Function0<List<Camera.Size>>() { // from class: io.fotoapparat.parameter.SupportedParameters$previewResolutions$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<Camera.Size> invoke() {
                return this.this$0.cameraParameters.getSupportedPreviewSizes();
            }
        });
        this.pictureResolutions = LazyKt.lazy(new Function0<List<Camera.Size>>() { // from class: io.fotoapparat.parameter.SupportedParameters$pictureResolutions$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<Camera.Size> invoke() {
                return this.this$0.cameraParameters.getSupportedPictureSizes();
            }
        });
        this.supportedPreviewFpsRanges = LazyKt.lazy(new Function0<List<int[]>>() { // from class: io.fotoapparat.parameter.SupportedParameters$supportedPreviewFpsRanges$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<int[]> invoke() {
                return this.this$0.cameraParameters.getSupportedPreviewFpsRange();
            }
        });
        this.sensorSensitivities = LazyKt.lazy(new Function0<List<? extends Integer>>() { // from class: io.fotoapparat.parameter.SupportedParameters$sensorSensitivities$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends Integer> invoke() {
                return ListConvertionsKt.toInts(RawValuesExtractorKt.extractRawCameraValues(this.this$0.cameraParameters, SupportedParametersKt.a));
            }
        });
        this.supportedZoom = LazyKt.lazy(new Function0<Zoom>() { // from class: io.fotoapparat.parameter.SupportedParameters$supportedZoom$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Zoom invoke() {
                if (!this.this$0.cameraParameters.isZoomSupported()) {
                    return Zoom.FixedZoom.a;
                }
                int maxZoom = this.this$0.cameraParameters.getMaxZoom();
                List<Integer> zoomRatios = this.this$0.cameraParameters.getZoomRatios();
                Intrinsics.checkExpressionValueIsNotNull(zoomRatios, "cameraParameters.zoomRatios");
                return new Zoom.VariableZoom(maxZoom, zoomRatios);
            }
        });
        this.supportedSmoothZoom = LazyKt.lazy(new Function0<Boolean>() { // from class: io.fotoapparat.parameter.SupportedParameters$supportedSmoothZoom$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2() {
                return this.this$0.cameraParameters.isSmoothZoomSupported();
            }
        });
        this.supportedAutoBandingModes = LazyKt.lazy(new Function0<List<? extends String>>() { // from class: io.fotoapparat.parameter.SupportedParameters$supportedAutoBandingModes$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends String> invoke() {
                List<String> supportedAntibanding = this.this$0.cameraParameters.getSupportedAntibanding();
                return supportedAntibanding != null ? supportedAntibanding : CollectionsKt.listOf("off");
            }
        });
        this.jpegQualityRange = LazyKt.lazy(new Function0<IntRange>() { // from class: io.fotoapparat.parameter.SupportedParameters$jpegQualityRange$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final IntRange invoke() {
                return new IntRange(0, 100);
            }
        });
        this.exposureCompensationRange = LazyKt.lazy(new Function0<IntRange>() { // from class: io.fotoapparat.parameter.SupportedParameters$exposureCompensationRange$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final IntRange invoke() {
                return new IntRange(this.this$0.cameraParameters.getMinExposureCompensation(), this.this$0.cameraParameters.getMaxExposureCompensation());
            }
        });
        this.maxNumFocusAreas = LazyKt.lazy(new Function0<Integer>() { // from class: io.fotoapparat.parameter.SupportedParameters$maxNumFocusAreas$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return this.this$0.cameraParameters.getMaxNumFocusAreas();
            }
        });
        this.maxNumMeteringAreas = LazyKt.lazy(new Function0<Integer>() { // from class: io.fotoapparat.parameter.SupportedParameters$maxNumMeteringAreas$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return this.this$0.cameraParameters.getMaxNumMeteringAreas();
            }
        });
    }

    @NotNull
    public final IntRange getExposureCompensationRange() {
        Lazy lazy = this.exposureCompensationRange;
        KProperty kProperty = o[10];
        return (IntRange) lazy.getValue();
    }

    @NotNull
    public final List<String> getFlashModes() {
        Lazy lazy = this.flashModes;
        KProperty kProperty = o[0];
        return (List) lazy.getValue();
    }

    @NotNull
    public final List<String> getFocusModes() {
        Lazy lazy = this.focusModes;
        KProperty kProperty = o[1];
        return (List) lazy.getValue();
    }

    @NotNull
    public final IntRange getJpegQualityRange() {
        Lazy lazy = this.jpegQualityRange;
        KProperty kProperty = o[9];
        return (IntRange) lazy.getValue();
    }

    public final int getMaxNumFocusAreas() {
        Lazy lazy = this.maxNumFocusAreas;
        KProperty kProperty = o[11];
        return ((Number) lazy.getValue()).intValue();
    }

    public final int getMaxNumMeteringAreas() {
        Lazy lazy = this.maxNumMeteringAreas;
        KProperty kProperty = o[12];
        return ((Number) lazy.getValue()).intValue();
    }

    @NotNull
    public final List<Camera.Size> getPictureResolutions() {
        Lazy lazy = this.pictureResolutions;
        KProperty kProperty = o[3];
        return (List) lazy.getValue();
    }

    @NotNull
    public final List<Camera.Size> getPreviewResolutions() {
        Lazy lazy = this.previewResolutions;
        KProperty kProperty = o[2];
        return (List) lazy.getValue();
    }

    @NotNull
    public final List<Integer> getSensorSensitivities() {
        Lazy lazy = this.sensorSensitivities;
        KProperty kProperty = o[5];
        return (List) lazy.getValue();
    }

    @NotNull
    public final List<String> getSupportedAutoBandingModes() {
        Lazy lazy = this.supportedAutoBandingModes;
        KProperty kProperty = o[8];
        return (List) lazy.getValue();
    }

    @NotNull
    public final List<int[]> getSupportedPreviewFpsRanges() {
        Lazy lazy = this.supportedPreviewFpsRanges;
        KProperty kProperty = o[4];
        return (List) lazy.getValue();
    }

    public final boolean getSupportedSmoothZoom() {
        Lazy lazy = this.supportedSmoothZoom;
        KProperty kProperty = o[7];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    @NotNull
    public final Zoom getSupportedZoom() {
        Lazy lazy = this.supportedZoom;
        KProperty kProperty = o[6];
        return (Zoom) lazy.getValue();
    }
}
