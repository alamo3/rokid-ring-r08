package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface CameraConfig extends ReadableConfig {
    public static final Config.Option a = Config.Option.create("camerax.core.camera.useCaseConfigFactory", UseCaseConfigFactory.class);
    public static final Config.Option b = Config.Option.create("camerax.core.camera.compatibilityId", Identifier.class);
    public static final Config.Option c = Config.Option.create("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);
    public static final Config.Option d = Config.Option.create("camerax.core.camera.SessionProcessor", SessionProcessor.class);
    public static final Config.Option e = Config.Option.create("camerax.core.camera.isZslDisabled", Boolean.class);
    public static final Config.Option f = Config.Option.create("camerax.core.camera.isPostviewSupported", Boolean.class);
    public static final Config.Option g = Config.Option.create("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    public interface Builder<B> {
        B setCaptureProcessProgressSupported(boolean z);

        @NonNull
        B setCompatibilityId(@NonNull Identifier identifier);

        B setPostviewSupported(boolean z);

        @NonNull
        B setSessionProcessor(@NonNull SessionProcessor sessionProcessor);

        @NonNull
        B setUseCaseCombinationRequiredRule(int i);

        @NonNull
        B setUseCaseConfigFactory(@NonNull UseCaseConfigFactory useCaseConfigFactory);

        @NonNull
        B setZslDisabled(boolean z);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequiredRule {
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    /* bridge */ /* synthetic */ default boolean containsOption(@NonNull Config.Option option) {
        return super.containsOption(option);
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    /* bridge */ /* synthetic */ default void findOptions(@NonNull String str, @NonNull Config.OptionMatcher optionMatcher) {
        super.findOptions(str, optionMatcher);
    }

    @NonNull
    Identifier getCompatibilityId();

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.ImageInputConfig
    @NonNull
    /* synthetic */ Config getConfig();

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    /* bridge */ /* synthetic */ default Config.OptionPriority getOptionPriority(@NonNull Config.Option option) {
        return super.getOptionPriority(option);
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    /* bridge */ /* synthetic */ default Set getPriorities(@NonNull Config.Option option) {
        return super.getPriorities(option);
    }

    @Nullable
    default SessionProcessor getSessionProcessor(@Nullable SessionProcessor sessionProcessor) {
        return (SessionProcessor) retrieveOption(d, sessionProcessor);
    }

    default int getUseCaseCombinationRequiredRule() {
        return ((Integer) retrieveOption(c, 0)).intValue();
    }

    @NonNull
    default UseCaseConfigFactory getUseCaseConfigFactory() {
        return (UseCaseConfigFactory) retrieveOption(a, UseCaseConfigFactory.a);
    }

    default boolean isCaptureProcessProgressSupported() {
        return ((Boolean) retrieveOption(g, Boolean.FALSE)).booleanValue();
    }

    default boolean isPostviewSupported() {
        return ((Boolean) retrieveOption(f, Boolean.FALSE)).booleanValue();
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @NonNull
    /* bridge */ /* synthetic */ default Set listOptions() {
        return super.listOptions();
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    /* bridge */ /* synthetic */ default Object retrieveOption(@NonNull Config.Option option) {
        return super.retrieveOption(option);
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    /* bridge */ /* synthetic */ default Object retrieveOptionWithPriority(@NonNull Config.Option option, @NonNull Config.OptionPriority optionPriority) {
        return super.retrieveOptionWithPriority(option, optionPriority);
    }

    @NonNull
    default SessionProcessor getSessionProcessor() {
        return (SessionProcessor) retrieveOption(d);
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    /* bridge */ /* synthetic */ default Object retrieveOption(@NonNull Config.Option option, @Nullable Object obj) {
        return super.retrieveOption(option, obj);
    }
}
