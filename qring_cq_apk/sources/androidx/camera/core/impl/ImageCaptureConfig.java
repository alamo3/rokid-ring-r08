package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageReaderProxyProvider;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.IoConfig;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureConfig implements UseCaseConfig<ImageCapture>, ImageOutputConfig, IoConfig {
    public static final Config.Option J;
    public static final Config.Option K;
    public static final Config.Option L;
    public static final Config.Option M;
    public static final Config.Option N;
    public static final Config.Option O;
    public static final Config.Option P;
    public static final Config.Option Q;
    public static final Config.Option R;
    public static final Config.Option S;
    public static final Config.Option T;
    public static final Config.Option U;
    public static final Config.Option V;
    public final OptionsBundle I;

    static {
        Class cls = Integer.TYPE;
        J = Config.Option.create("camerax.core.imageCapture.captureMode", cls);
        K = Config.Option.create("camerax.core.imageCapture.flashMode", cls);
        L = Config.Option.create("camerax.core.imageCapture.captureBundle", CaptureBundle.class);
        M = Config.Option.create("camerax.core.imageCapture.bufferFormat", Integer.class);
        N = Config.Option.create("camerax.core.imageCapture.outputFormat", Integer.class);
        O = Config.Option.create("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        P = Config.Option.create("camerax.core.imageCapture.imageReaderProxyProvider", ImageReaderProxyProvider.class);
        Q = Config.Option.create("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        R = Config.Option.create("camerax.core.imageCapture.flashType", cls);
        S = Config.Option.create("camerax.core.imageCapture.jpegCompressionQuality", cls);
        T = Config.Option.create("camerax.core.imageCapture.screenFlash", ImageCapture.ScreenFlash.class);
        U = Config.Option.create("camerax.core.useCase.postviewResolutionSelector", ResolutionSelector.class);
        V = Config.Option.create("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public ImageCaptureConfig(@NonNull OptionsBundle optionsBundle) {
        this.I = optionsBundle;
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    public /* bridge */ /* synthetic */ boolean containsOption(@NonNull Config.Option option) {
        return super.containsOption(option);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    public /* bridge */ /* synthetic */ void findOptions(@NonNull String str, @NonNull Config.OptionMatcher optionMatcher) {
        super.findOptions(str, optionMatcher);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public /* bridge */ /* synthetic */ int getAppTargetRotation(int i) {
        return super.getAppTargetRotation(i);
    }

    @Nullable
    public Integer getBufferFormat(@Nullable Integer num) {
        return (Integer) retrieveOption(M, num);
    }

    @Nullable
    public CaptureBundle getCaptureBundle(@Nullable CaptureBundle captureBundle) {
        return (CaptureBundle) retrieveOption(L, captureBundle);
    }

    public int getCaptureMode() {
        return ((Integer) retrieveOption(J)).intValue();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @NonNull
    public /* bridge */ /* synthetic */ CaptureConfig.OptionUnpacker getCaptureOptionUnpacker() {
        return super.getCaptureOptionUnpacker();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @NonNull
    public /* bridge */ /* synthetic */ UseCaseConfigFactory.CaptureType getCaptureType() {
        return super.getCaptureType();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.ImageInputConfig
    @NonNull
    public Config getConfig() {
        return this.I;
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @NonNull
    public /* bridge */ /* synthetic */ List getCustomOrderedResolutions() {
        return super.getCustomOrderedResolutions();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @NonNull
    public /* bridge */ /* synthetic */ CaptureConfig getDefaultCaptureConfig() {
        return super.getDefaultCaptureConfig();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @NonNull
    public /* bridge */ /* synthetic */ Size getDefaultResolution() {
        return super.getDefaultResolution();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @NonNull
    public /* bridge */ /* synthetic */ SessionConfig getDefaultSessionConfig() {
        return super.getDefaultSessionConfig();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.impl.ImageInputConfig
    @NonNull
    public /* bridge */ /* synthetic */ DynamicRange getDynamicRange() {
        return super.getDynamicRange();
    }

    public int getFlashMode(int i) {
        return ((Integer) retrieveOption(K, Integer.valueOf(i))).intValue();
    }

    public int getFlashType(int i) {
        return ((Integer) retrieveOption(R, Integer.valueOf(i))).intValue();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ImageReaderProxyProvider getImageReaderProxyProvider() {
        return (ImageReaderProxyProvider) retrieveOption(P, null);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.impl.ImageInputConfig
    public int getInputFormat() {
        return ((Integer) retrieveOption(ImageInputConfig.h)).intValue();
    }

    @Override // androidx.camera.core.internal.IoConfig
    @Nullable
    public Executor getIoExecutor(@Nullable Executor executor) {
        return (Executor) retrieveOption(IoConfig.E, executor);
    }

    @IntRange(from = 1, to = 100)
    public int getJpegQuality(@IntRange(from = 1, to = 100) int i) {
        return ((Integer) retrieveOption(S, Integer.valueOf(i))).intValue();
    }

    public int getMaxCaptureStages(int i) {
        return ((Integer) retrieveOption(O, Integer.valueOf(i))).intValue();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @NonNull
    public /* bridge */ /* synthetic */ Size getMaxResolution() {
        return super.getMaxResolution();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public /* bridge */ /* synthetic */ int getMirrorMode(int i) {
        return super.getMirrorMode(i);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    public /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(@NonNull Config.Option option) {
        return super.getOptionPriority(option);
    }

    @Nullable
    public ResolutionSelector getPostviewResolutionSelector() {
        return (ResolutionSelector) retrieveOption(U, null);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public /* bridge */ /* synthetic */ int getPreviewStabilizationMode() {
        return super.getPreviewStabilizationMode();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    public /* bridge */ /* synthetic */ Set getPriorities(@NonNull Config.Option option) {
        return super.getPriorities(option);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @NonNull
    public /* bridge */ /* synthetic */ ResolutionSelector getResolutionSelector() {
        return super.getResolutionSelector();
    }

    @Nullable
    public ImageCapture.ScreenFlash getScreenFlash() {
        return (ImageCapture.ScreenFlash) retrieveOption(T, null);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @NonNull
    public /* bridge */ /* synthetic */ SessionConfig.OptionUnpacker getSessionOptionUnpacker() {
        return super.getSessionOptionUnpacker();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @NonNull
    public /* bridge */ /* synthetic */ List getSupportedResolutions() {
        return super.getSupportedResolutions();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public /* bridge */ /* synthetic */ int getSurfaceOccupancyPriority() {
        return super.getSurfaceOccupancyPriority();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public /* bridge */ /* synthetic */ int getTargetAspectRatio() {
        return super.getTargetAspectRatio();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig
    @NonNull
    public /* bridge */ /* synthetic */ Class getTargetClass() {
        return super.getTargetClass();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @NonNull
    public /* bridge */ /* synthetic */ Range getTargetFrameRate() {
        return super.getTargetFrameRate();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig
    @NonNull
    public /* bridge */ /* synthetic */ String getTargetName() {
        return super.getTargetName();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @NonNull
    public /* bridge */ /* synthetic */ Size getTargetResolution() {
        return super.getTargetResolution();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public /* bridge */ /* synthetic */ int getTargetRotation() {
        return super.getTargetRotation();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public /* bridge */ /* synthetic */ int getVideoStabilizationMode() {
        return super.getVideoStabilizationMode();
    }

    public boolean hasCaptureMode() {
        return containsOption(J);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.impl.ImageInputConfig
    public /* bridge */ /* synthetic */ boolean hasDynamicRange() {
        return super.hasDynamicRange();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public /* bridge */ /* synthetic */ boolean hasTargetAspectRatio() {
        return super.hasTargetAspectRatio();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public /* bridge */ /* synthetic */ boolean isHighResolutionDisabled(boolean z) {
        return super.isHighResolutionDisabled(z);
    }

    public boolean isPostviewEnabled() {
        return ((Boolean) retrieveOption(V, Boolean.FALSE)).booleanValue();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isSoftwareJpegEncoderRequested() {
        return ((Boolean) retrieveOption(Q, Boolean.FALSE)).booleanValue();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public /* bridge */ /* synthetic */ boolean isZslDisabled(boolean z) {
        return super.isZslDisabled(z);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    public /* bridge */ /* synthetic */ Set listOptions() {
        return super.listOptions();
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    public /* bridge */ /* synthetic */ Object retrieveOption(@NonNull Config.Option option) {
        return super.retrieveOption(option);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    public /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(@NonNull Config.Option option, @NonNull Config.OptionPriority optionPriority) {
        return super.retrieveOptionWithPriority(option, optionPriority);
    }

    @NonNull
    public Integer getBufferFormat() {
        return (Integer) retrieveOption(M);
    }

    @NonNull
    public CaptureBundle getCaptureBundle() {
        return (CaptureBundle) retrieveOption(L);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @Nullable
    public /* bridge */ /* synthetic */ CaptureConfig.OptionUnpacker getCaptureOptionUnpacker(@Nullable CaptureConfig.OptionUnpacker optionUnpacker) {
        return super.getCaptureOptionUnpacker(optionUnpacker);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @Nullable
    public /* bridge */ /* synthetic */ List getCustomOrderedResolutions(@Nullable List list) {
        return super.getCustomOrderedResolutions(list);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @Nullable
    public /* bridge */ /* synthetic */ CaptureConfig getDefaultCaptureConfig(@Nullable CaptureConfig captureConfig) {
        return super.getDefaultCaptureConfig(captureConfig);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @Nullable
    public /* bridge */ /* synthetic */ Size getDefaultResolution(@Nullable Size size) {
        return super.getDefaultResolution(size);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @Nullable
    public /* bridge */ /* synthetic */ SessionConfig getDefaultSessionConfig(@Nullable SessionConfig sessionConfig) {
        return super.getDefaultSessionConfig(sessionConfig);
    }

    public int getFlashMode() {
        return ((Integer) retrieveOption(K)).intValue();
    }

    public int getFlashType() {
        return ((Integer) retrieveOption(R)).intValue();
    }

    @Override // androidx.camera.core.internal.IoConfig
    @NonNull
    public Executor getIoExecutor() {
        return (Executor) retrieveOption(IoConfig.E);
    }

    @IntRange(from = 1, to = 100)
    public int getJpegQuality() {
        return ((Integer) retrieveOption(S)).intValue();
    }

    public int getMaxCaptureStages() {
        return ((Integer) retrieveOption(O)).intValue();
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @Nullable
    public /* bridge */ /* synthetic */ Size getMaxResolution(@Nullable Size size) {
        return super.getMaxResolution(size);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @Nullable
    public /* bridge */ /* synthetic */ ResolutionSelector getResolutionSelector(@Nullable ResolutionSelector resolutionSelector) {
        return super.getResolutionSelector(resolutionSelector);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @Nullable
    public /* bridge */ /* synthetic */ SessionConfig.OptionUnpacker getSessionOptionUnpacker(@Nullable SessionConfig.OptionUnpacker optionUnpacker) {
        return super.getSessionOptionUnpacker(optionUnpacker);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @Nullable
    public /* bridge */ /* synthetic */ List getSupportedResolutions(@Nullable List list) {
        return super.getSupportedResolutions(list);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public /* bridge */ /* synthetic */ int getSurfaceOccupancyPriority(int i) {
        return super.getSurfaceOccupancyPriority(i);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig
    @Nullable
    public /* bridge */ /* synthetic */ Class getTargetClass(@Nullable Class cls) {
        return super.getTargetClass(cls);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    @Nullable
    public /* bridge */ /* synthetic */ Range getTargetFrameRate(@Nullable Range range) {
        return super.getTargetFrameRate(range);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig
    @Nullable
    public /* bridge */ /* synthetic */ String getTargetName(@Nullable String str) {
        return super.getTargetName(str);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    @Nullable
    public /* bridge */ /* synthetic */ Size getTargetResolution(@Nullable Size size) {
        return super.getTargetResolution(size);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public /* bridge */ /* synthetic */ int getTargetRotation(int i) {
        return super.getTargetRotation(i);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    public /* bridge */ /* synthetic */ Object retrieveOption(@NonNull Config.Option option, @Nullable Object obj) {
        return super.retrieveOption(option, obj);
    }
}
