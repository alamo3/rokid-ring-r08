package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CameraConfigs {
    public static final CameraConfig a = new DefaultCameraConfig();

    public static final class DefaultCameraConfig implements CameraConfig {
        public final Identifier I = Identifier.create(new Object());

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public /* bridge */ /* synthetic */ boolean containsOption(@NonNull Config.Option option) {
            return super.containsOption(option);
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public /* bridge */ /* synthetic */ void findOptions(@NonNull String str, @NonNull Config.OptionMatcher optionMatcher) {
            super.findOptions(str, optionMatcher);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        @NonNull
        public Identifier getCompatibilityId() {
            return this.I;
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.ImageInputConfig
        @NonNull
        public Config getConfig() {
            return OptionsBundle.emptyBundle();
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        @NonNull
        public /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(@NonNull Config.Option option) {
            return super.getOptionPriority(option);
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        @NonNull
        public /* bridge */ /* synthetic */ Set getPriorities(@NonNull Config.Option option) {
            return super.getPriorities(option);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        @NonNull
        public /* bridge */ /* synthetic */ SessionProcessor getSessionProcessor() {
            return super.getSessionProcessor();
        }

        @Override // androidx.camera.core.impl.CameraConfig
        public /* bridge */ /* synthetic */ int getUseCaseCombinationRequiredRule() {
            return super.getUseCaseCombinationRequiredRule();
        }

        @Override // androidx.camera.core.impl.CameraConfig
        @NonNull
        public /* bridge */ /* synthetic */ UseCaseConfigFactory getUseCaseConfigFactory() {
            return super.getUseCaseConfigFactory();
        }

        @Override // androidx.camera.core.impl.CameraConfig
        public /* bridge */ /* synthetic */ boolean isCaptureProcessProgressSupported() {
            return super.isCaptureProcessProgressSupported();
        }

        @Override // androidx.camera.core.impl.CameraConfig
        public /* bridge */ /* synthetic */ boolean isPostviewSupported() {
            return super.isPostviewSupported();
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        @NonNull
        public /* bridge */ /* synthetic */ Set listOptions() {
            return super.listOptions();
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        @Nullable
        public /* bridge */ /* synthetic */ Object retrieveOption(@NonNull Config.Option option) {
            return super.retrieveOption(option);
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        @Nullable
        public /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(@NonNull Config.Option option, @NonNull Config.OptionPriority optionPriority) {
            return super.retrieveOptionWithPriority(option, optionPriority);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        @Nullable
        public /* bridge */ /* synthetic */ SessionProcessor getSessionProcessor(@Nullable SessionProcessor sessionProcessor) {
            return super.getSessionProcessor(sessionProcessor);
        }

        @Override // androidx.camera.core.impl.CameraConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        @Nullable
        public /* bridge */ /* synthetic */ Object retrieveOption(@NonNull Config.Option option, @Nullable Object obj) {
            return super.retrieveOption(option, obj);
        }
    }

    private CameraConfigs() {
    }

    @NonNull
    public static CameraConfig defaultConfig() {
        return a;
    }
}
