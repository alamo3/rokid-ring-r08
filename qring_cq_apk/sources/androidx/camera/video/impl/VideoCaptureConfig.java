package androidx.camera.video.impl;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.ThreadConfig;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.video.VideoCapture;
import androidx.camera.video.VideoOutput;
import androidx.camera.video.internal.encoder.VideoEncoderConfig;
import androidx.camera.video.internal.encoder.VideoEncoderInfo;
import androidx.core.util.Preconditions;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class VideoCaptureConfig<T extends VideoOutput> implements UseCaseConfig<VideoCapture<T>>, ImageOutputConfig, ThreadConfig {
    public static final Config.Option J = Config.Option.create("camerax.video.VideoCapture.videoOutput", VideoOutput.class);
    public static final Config.Option K = Config.Option.create("camerax.video.VideoCapture.videoEncoderInfoFinder", Function.class);
    public static final Config.Option L = Config.Option.create("camerax.video.VideoCapture.forceEnableSurfaceProcessing", Boolean.class);
    public final OptionsBundle I;

    public VideoCaptureConfig(@NonNull OptionsBundle optionsBundle) {
        Preconditions.checkArgument(optionsBundle.containsOption(J));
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

    @Override // androidx.camera.core.internal.ThreadConfig
    @NonNull
    public /* bridge */ /* synthetic */ Executor getBackgroundExecutor() {
        return super.getBackgroundExecutor();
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

    @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.impl.ImageInputConfig
    public int getInputFormat() {
        return 34;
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

    @NonNull
    public Function<VideoEncoderConfig, VideoEncoderInfo> getVideoEncoderInfoFinder() {
        Function<VideoEncoderConfig, VideoEncoderInfo> function = (Function) retrieveOption(K);
        Objects.requireNonNull(function);
        return function;
    }

    @NonNull
    public T getVideoOutput() {
        VideoOutput videoOutput = (VideoOutput) retrieveOption(J);
        Objects.requireNonNull(videoOutput);
        return (T) videoOutput;
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public /* bridge */ /* synthetic */ int getVideoStabilizationMode() {
        return super.getVideoStabilizationMode();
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

    public boolean isSurfaceProcessingForceEnabled() {
        Boolean bool = (Boolean) retrieveOption(L, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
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

    @Override // androidx.camera.core.internal.ThreadConfig
    @Nullable
    public /* bridge */ /* synthetic */ Executor getBackgroundExecutor(@Nullable Executor executor) {
        return super.getBackgroundExecutor(executor);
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
