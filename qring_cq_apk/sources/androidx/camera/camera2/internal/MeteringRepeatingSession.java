package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.workaround.SupportedRepeatingSurfaceSize;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.Logger;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageInputConfig;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.TargetConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
class MeteringRepeatingSession {
    public DeferrableSurface a;
    public SessionConfig b;
    public final Size d;
    public final SurfaceResetCallback f;
    public final SupportedRepeatingSurfaceSize e = new SupportedRepeatingSurfaceSize();
    public SessionConfig.CloseableErrorListener g = null;
    public final MeteringRepeatingConfig c = new MeteringRepeatingConfig();

    public static class MeteringRepeatingConfig implements UseCaseConfig<UseCase> {
        public final Config I;

        public MeteringRepeatingConfig() {
            MutableOptionsBundle mutableOptionsBundleCreate = MutableOptionsBundle.create();
            mutableOptionsBundleCreate.insertOption(UseCaseConfig.v, new Camera2SessionOptionUnpacker());
            mutableOptionsBundleCreate.insertOption(ImageInputConfig.h, 34);
            setTargetConfigs(mutableOptionsBundleCreate);
            this.I = mutableOptionsBundleCreate;
        }

        private void setTargetConfigs(MutableOptionsBundle mutableOptionsBundle) {
            mutableOptionsBundle.insertOption(TargetConfig.G, MeteringRepeatingSession.class);
            mutableOptionsBundle.insertOption(TargetConfig.F, MeteringRepeatingSession.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public /* bridge */ /* synthetic */ boolean containsOption(@NonNull Config.Option option) {
            return super.containsOption(option);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public /* bridge */ /* synthetic */ void findOptions(@NonNull String str, @NonNull Config.OptionMatcher optionMatcher) {
            super.findOptions(str, optionMatcher);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        @NonNull
        public /* bridge */ /* synthetic */ CaptureConfig.OptionUnpacker getCaptureOptionUnpacker() {
            return super.getCaptureOptionUnpacker();
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        @NonNull
        public UseCaseConfigFactory.CaptureType getCaptureType() {
            return UseCaseConfigFactory.CaptureType.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.ImageInputConfig
        @NonNull
        public Config getConfig() {
            return this.I;
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        @NonNull
        public /* bridge */ /* synthetic */ CaptureConfig getDefaultCaptureConfig() {
            return super.getDefaultCaptureConfig();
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
        public /* bridge */ /* synthetic */ int getInputFormat() {
            return super.getInputFormat();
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

        @Override // androidx.camera.core.impl.UseCaseConfig
        @NonNull
        public /* bridge */ /* synthetic */ SessionConfig.OptionUnpacker getSessionOptionUnpacker() {
            return super.getSessionOptionUnpacker();
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        public /* bridge */ /* synthetic */ int getSurfaceOccupancyPriority() {
            return super.getSurfaceOccupancyPriority();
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

        @Override // androidx.camera.core.impl.UseCaseConfig
        public /* bridge */ /* synthetic */ int getVideoStabilizationMode() {
            return super.getVideoStabilizationMode();
        }

        @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.impl.ImageInputConfig
        public /* bridge */ /* synthetic */ boolean hasDynamicRange() {
            return super.hasDynamicRange();
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        public /* bridge */ /* synthetic */ boolean isHighResolutionDisabled(boolean z) {
            return super.isHighResolutionDisabled(z);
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

        @Override // androidx.camera.core.impl.UseCaseConfig
        @Nullable
        public /* bridge */ /* synthetic */ CaptureConfig.OptionUnpacker getCaptureOptionUnpacker(@Nullable CaptureConfig.OptionUnpacker optionUnpacker) {
            return super.getCaptureOptionUnpacker(optionUnpacker);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        @Nullable
        public /* bridge */ /* synthetic */ CaptureConfig getDefaultCaptureConfig(@Nullable CaptureConfig captureConfig) {
            return super.getDefaultCaptureConfig(captureConfig);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        @Nullable
        public /* bridge */ /* synthetic */ SessionConfig getDefaultSessionConfig(@Nullable SessionConfig sessionConfig) {
            return super.getDefaultSessionConfig(sessionConfig);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        @Nullable
        public /* bridge */ /* synthetic */ SessionConfig.OptionUnpacker getSessionOptionUnpacker(@Nullable SessionConfig.OptionUnpacker optionUnpacker) {
            return super.getSessionOptionUnpacker(optionUnpacker);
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

        @Override // androidx.camera.core.impl.UseCaseConfig, androidx.camera.core.internal.TargetConfig, androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        @Nullable
        public /* bridge */ /* synthetic */ Object retrieveOption(@NonNull Config.Option option, @Nullable Object obj) {
            return super.retrieveOption(option, obj);
        }
    }

    public interface SurfaceResetCallback {
        void onSurfaceReset();
    }

    public MeteringRepeatingSession(@NonNull CameraCharacteristicsCompat cameraCharacteristicsCompat, @NonNull DisplayInfoManager displayInfoManager, @Nullable SurfaceResetCallback surfaceResetCallback) {
        this.f = surfaceResetCallback;
        Size properPreviewSize = getProperPreviewSize(cameraCharacteristicsCompat, displayInfoManager);
        this.d = properPreviewSize;
        Logger.d("MeteringRepeating", "MeteringSession SurfaceTexture size: " + properPreviewSize);
        this.b = createSessionConfig();
    }

    @NonNull
    private Size getProperPreviewSize(@NonNull CameraCharacteristicsCompat cameraCharacteristicsCompat, @NonNull DisplayInfoManager displayInfoManager) {
        Size[] outputSizes = cameraCharacteristicsCompat.getStreamConfigurationMapCompat().getOutputSizes(34);
        if (outputSizes == null) {
            Logger.e("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] supportedSizes = this.e.getSupportedSizes(outputSizes);
        List listAsList = Arrays.asList(supportedSizes);
        Collections.sort(listAsList, new Comparator() { // from class: androidx.camera.camera2.internal.f2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MeteringRepeatingSession.lambda$getProperPreviewSize$1((Size) obj, (Size) obj2);
            }
        });
        Size previewSize = displayInfoManager.getPreviewSize();
        long jMin = Math.min(((long) previewSize.getWidth()) * ((long) previewSize.getHeight()), 307200L);
        int length = supportedSizes.length;
        Size size = null;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Size size2 = supportedSizes[i];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width <= jMin) {
                i++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) listAsList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createSessionConfig$0(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.b = createSessionConfig();
        SurfaceResetCallback surfaceResetCallback = this.f;
        if (surfaceResetCallback != null) {
            surfaceResetCallback.onSurfaceReset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getProperPreviewSize$1(Size size, Size size2) {
        return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
    }

    public void clear() {
        Logger.d("MeteringRepeating", "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.a;
        if (deferrableSurface != null) {
            deferrableSurface.close();
        }
        this.a = null;
    }

    @NonNull
    public SessionConfig createSessionConfig() {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.d.getWidth(), this.d.getHeight());
        final Surface surface = new Surface(surfaceTexture);
        SessionConfig.Builder builderCreateFrom = SessionConfig.Builder.createFrom(this.c, this.d);
        builderCreateFrom.setTemplateType(1);
        ImmediateSurface immediateSurface = new ImmediateSurface(surface);
        this.a = immediateSurface;
        Futures.addCallback(immediateSurface.getTerminationFuture(), new FutureCallback<Void>() { // from class: androidx.camera.camera2.internal.MeteringRepeatingSession.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(@NonNull Throwable th) {
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(@Nullable Void r1) {
                surface.release();
                surfaceTexture.release();
            }
        }, CameraXExecutors.directExecutor());
        builderCreateFrom.addSurface(this.a);
        SessionConfig.CloseableErrorListener closeableErrorListener = this.g;
        if (closeableErrorListener != null) {
            closeableErrorListener.close();
        }
        SessionConfig.CloseableErrorListener closeableErrorListener2 = new SessionConfig.CloseableErrorListener(new SessionConfig.ErrorListener() { // from class: androidx.camera.camera2.internal.e2
            @Override // androidx.camera.core.impl.SessionConfig.ErrorListener
            public final void onError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                this.a.lambda$createSessionConfig$0(sessionConfig, sessionError);
            }
        });
        this.g = closeableErrorListener2;
        builderCreateFrom.setErrorListener(closeableErrorListener2);
        return builderCreateFrom.build();
    }

    @NonNull
    public Size getMeteringRepeatingSize() {
        return this.d;
    }

    @NonNull
    public String getName() {
        return "MeteringRepeating";
    }

    @NonNull
    public SessionConfig getSessionConfig() {
        return this.b;
    }

    @NonNull
    public UseCaseConfig<?> getUseCaseConfig() {
        return this.c;
    }
}
