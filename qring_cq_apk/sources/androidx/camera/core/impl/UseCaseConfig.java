package androidx.camera.core.impl;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ExtendableBuilder;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.TargetConfig;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface UseCaseConfig<T extends UseCase> extends TargetConfig<T>, ImageInputConfig {
    public static final Config.Option A;
    public static final Config.Option B;
    public static final Config.Option C;
    public static final Config.Option D;
    public static final Config.Option t = Config.Option.create("camerax.core.useCase.defaultSessionConfig", SessionConfig.class);
    public static final Config.Option u = Config.Option.create("camerax.core.useCase.defaultCaptureConfig", CaptureConfig.class);
    public static final Config.Option v = Config.Option.create("camerax.core.useCase.sessionConfigUnpacker", SessionConfig.OptionUnpacker.class);
    public static final Config.Option w = Config.Option.create("camerax.core.useCase.captureConfigUnpacker", CaptureConfig.OptionUnpacker.class);
    public static final Config.Option x;
    public static final Config.Option y;
    public static final Config.Option z;

    public interface Builder<T extends UseCase, C extends UseCaseConfig<T>, B> extends TargetConfig.Builder<T, B>, ExtendableBuilder<T> {
        @NonNull
        /* synthetic */ Object build();

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* synthetic */ MutableConfig getMutableConfig();

        @NonNull
        C getUseCaseConfig();

        @NonNull
        B setCaptureOptionUnpacker(@NonNull CaptureConfig.OptionUnpacker optionUnpacker);

        @NonNull
        B setCaptureType(@NonNull UseCaseConfigFactory.CaptureType captureType);

        @NonNull
        B setDefaultCaptureConfig(@NonNull CaptureConfig captureConfig);

        @NonNull
        B setDefaultSessionConfig(@NonNull SessionConfig sessionConfig);

        @NonNull
        B setHighResolutionDisabled(boolean z);

        @NonNull
        B setSessionOptionUnpacker(@NonNull SessionConfig.OptionUnpacker optionUnpacker);

        @NonNull
        B setSurfaceOccupancyPriority(int i);

        @Override // androidx.camera.core.internal.TargetConfig.Builder
        @NonNull
        /* synthetic */ Object setTargetClass(@NonNull Class cls);

        @Override // androidx.camera.core.internal.TargetConfig.Builder
        @NonNull
        /* synthetic */ Object setTargetName(@NonNull String str);

        @NonNull
        B setZslDisabled(boolean z);
    }

    static {
        Class cls = Integer.TYPE;
        x = Config.Option.create("camerax.core.useCase.surfaceOccupancyPriority", cls);
        y = Config.Option.create("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        z = Config.Option.create("camerax.core.useCase.zslDisabled", cls2);
        A = Config.Option.create("camerax.core.useCase.highResolutionDisabled", cls2);
        B = Config.Option.create("camerax.core.useCase.captureType", UseCaseConfigFactory.CaptureType.class);
        C = Config.Option.create("camerax.core.useCase.previewStabilizationMode", cls);
        D = Config.Option.create("camerax.core.useCase.videoStabilizationMode", cls);
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    /* bridge */ /* synthetic */ default boolean containsOption(@NonNull Config.Option option) {
        return super.containsOption(option);
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    /* bridge */ /* synthetic */ default void findOptions(@NonNull String str, @NonNull Config.OptionMatcher optionMatcher) {
        super.findOptions(str, optionMatcher);
    }

    @Nullable
    default CaptureConfig.OptionUnpacker getCaptureOptionUnpacker(@Nullable CaptureConfig.OptionUnpacker optionUnpacker) {
        return (CaptureConfig.OptionUnpacker) retrieveOption(w, optionUnpacker);
    }

    @NonNull
    default UseCaseConfigFactory.CaptureType getCaptureType() {
        return (UseCaseConfigFactory.CaptureType) retrieveOption(B);
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.ImageInputConfig
    @NonNull
    /* synthetic */ Config getConfig();

    @Nullable
    default CaptureConfig getDefaultCaptureConfig(@Nullable CaptureConfig captureConfig) {
        return (CaptureConfig) retrieveOption(u, captureConfig);
    }

    @Nullable
    default SessionConfig getDefaultSessionConfig(@Nullable SessionConfig sessionConfig) {
        return (SessionConfig) retrieveOption(t, sessionConfig);
    }

    @NonNull
    /* bridge */ /* synthetic */ default DynamicRange getDynamicRange() {
        return super.getDynamicRange();
    }

    /* bridge */ /* synthetic */ default int getInputFormat() {
        return super.getInputFormat();
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    /* bridge */ /* synthetic */ default Config.OptionPriority getOptionPriority(@NonNull Config.Option option) {
        return super.getOptionPriority(option);
    }

    default int getPreviewStabilizationMode() {
        return ((Integer) retrieveOption(C, 0)).intValue();
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    /* bridge */ /* synthetic */ default Set getPriorities(@NonNull Config.Option option) {
        return super.getPriorities(option);
    }

    @Nullable
    default SessionConfig.OptionUnpacker getSessionOptionUnpacker(@Nullable SessionConfig.OptionUnpacker optionUnpacker) {
        return (SessionConfig.OptionUnpacker) retrieveOption(v, optionUnpacker);
    }

    default int getSurfaceOccupancyPriority(int i) {
        return ((Integer) retrieveOption(x, Integer.valueOf(i))).intValue();
    }

    @Override // androidx.camera.core.internal.TargetConfig
    @NonNull
    /* bridge */ /* synthetic */ default Class getTargetClass() {
        return super.getTargetClass();
    }

    @Nullable
    default Range<Integer> getTargetFrameRate(@Nullable Range<Integer> range) {
        return (Range) retrieveOption(y, range);
    }

    @Override // androidx.camera.core.internal.TargetConfig
    @NonNull
    /* bridge */ /* synthetic */ default String getTargetName() {
        return super.getTargetName();
    }

    default int getVideoStabilizationMode() {
        return ((Integer) retrieveOption(D, 0)).intValue();
    }

    /* bridge */ /* synthetic */ default boolean hasDynamicRange() {
        return super.hasDynamicRange();
    }

    default boolean isHighResolutionDisabled(boolean z2) {
        return ((Boolean) retrieveOption(A, Boolean.valueOf(z2))).booleanValue();
    }

    default boolean isZslDisabled(boolean z2) {
        return ((Boolean) retrieveOption(z, Boolean.valueOf(z2))).booleanValue();
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    /* bridge */ /* synthetic */ default Set listOptions() {
        return super.listOptions();
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    /* bridge */ /* synthetic */ default Object retrieveOption(@NonNull Config.Option option) {
        return super.retrieveOption(option);
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    /* bridge */ /* synthetic */ default Object retrieveOptionWithPriority(@NonNull Config.Option option, @NonNull Config.OptionPriority optionPriority) {
        return super.retrieveOptionWithPriority(option, optionPriority);
    }

    @NonNull
    default CaptureConfig.OptionUnpacker getCaptureOptionUnpacker() {
        return (CaptureConfig.OptionUnpacker) retrieveOption(w);
    }

    @NonNull
    default CaptureConfig getDefaultCaptureConfig() {
        return (CaptureConfig) retrieveOption(u);
    }

    @NonNull
    default SessionConfig getDefaultSessionConfig() {
        return (SessionConfig) retrieveOption(t);
    }

    @NonNull
    default SessionConfig.OptionUnpacker getSessionOptionUnpacker() {
        return (SessionConfig.OptionUnpacker) retrieveOption(v);
    }

    default int getSurfaceOccupancyPriority() {
        return ((Integer) retrieveOption(x)).intValue();
    }

    @Override // androidx.camera.core.internal.TargetConfig
    @Nullable
    /* bridge */ /* synthetic */ default Class getTargetClass(@Nullable Class cls) {
        return super.getTargetClass(cls);
    }

    @NonNull
    default Range<Integer> getTargetFrameRate() {
        return (Range) retrieveOption(y);
    }

    @Override // androidx.camera.core.internal.TargetConfig
    @Nullable
    /* bridge */ /* synthetic */ default String getTargetName(@Nullable String str) {
        return super.getTargetName(str);
    }

    @Override // androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    /* bridge */ /* synthetic */ default Object retrieveOption(@NonNull Config.Option option, @Nullable Object obj) {
        return super.retrieveOption(option, obj);
    }
}
