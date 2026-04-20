package androidx.camera.core.impl;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class CaptureConfig {
    public static final Config.Option i = Config.Option.create("camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final Config.Option j = Config.Option.create("camerax.core.captureConfig.jpegQuality", Integer.class);
    public static final Config.Option k = Config.Option.create("camerax.core.captureConfig.resolvedFrameRate", Range.class);
    public final List a;
    public final Config b;
    public final int c;
    public final boolean d;
    public final List e;
    public final boolean f;
    public final TagBundle g;
    public final CameraCaptureResult h;

    public interface OptionUnpacker {
        void unpack(@NonNull UseCaseConfig<?> useCaseConfig, @NonNull Builder builder);
    }

    public CaptureConfig(List<DeferrableSurface> list, Config config, int i2, boolean z, List<CameraCaptureCallback> list2, boolean z2, @NonNull TagBundle tagBundle, @Nullable CameraCaptureResult cameraCaptureResult) {
        this.a = list;
        this.b = config;
        this.c = i2;
        this.e = Collections.unmodifiableList(list2);
        this.f = z2;
        this.g = tagBundle;
        this.h = cameraCaptureResult;
        this.d = z;
    }

    @NonNull
    public static CaptureConfig defaultEmptyCaptureConfig() {
        return new Builder().build();
    }

    @NonNull
    public List<CameraCaptureCallback> getCameraCaptureCallbacks() {
        return this.e;
    }

    @Nullable
    public CameraCaptureResult getCameraCaptureResult() {
        return this.h;
    }

    @NonNull
    public Range<Integer> getExpectedFrameRateRange() {
        Range<Integer> range = (Range) this.b.retrieveOption(k, StreamSpec.a);
        Objects.requireNonNull(range);
        return range;
    }

    public int getId() {
        Object tag = this.g.getTag("CAPTURE_CONFIG_ID_KEY");
        if (tag == null) {
            return -1;
        }
        return ((Integer) tag).intValue();
    }

    @NonNull
    public Config getImplementationOptions() {
        return this.b;
    }

    public int getPreviewStabilizationMode() {
        Integer num = (Integer) this.b.retrieveOption(UseCaseConfig.C, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    @NonNull
    public List<DeferrableSurface> getSurfaces() {
        return Collections.unmodifiableList(this.a);
    }

    @NonNull
    public TagBundle getTagBundle() {
        return this.g;
    }

    public int getTemplateType() {
        return this.c;
    }

    public int getVideoStabilizationMode() {
        Integer num = (Integer) this.b.retrieveOption(UseCaseConfig.D, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean isPostviewEnabled() {
        return this.d;
    }

    public boolean isUseRepeatingSurface() {
        return this.f;
    }

    public static final class Builder {
        public final Set a;
        public MutableConfig b;
        public int c;
        public boolean d;
        public List e;
        public boolean f;
        public MutableTagBundle g;
        public CameraCaptureResult h;

        public Builder() {
            this.a = new HashSet();
            this.b = MutableOptionsBundle.create();
            this.c = -1;
            this.d = false;
            this.e = new ArrayList();
            this.f = false;
            this.g = MutableTagBundle.create();
        }

        @NonNull
        public static Builder createFrom(@NonNull UseCaseConfig<?> useCaseConfig) {
            OptionUnpacker captureOptionUnpacker = useCaseConfig.getCaptureOptionUnpacker(null);
            if (captureOptionUnpacker != null) {
                Builder builder = new Builder();
                captureOptionUnpacker.unpack(useCaseConfig, builder);
                return builder;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + useCaseConfig.getTargetName(useCaseConfig.toString()));
        }

        @NonNull
        public static Builder from(@NonNull CaptureConfig captureConfig) {
            return new Builder(captureConfig);
        }

        public void addAllCameraCaptureCallbacks(@NonNull Collection<CameraCaptureCallback> collection) {
            Iterator<CameraCaptureCallback> it = collection.iterator();
            while (it.hasNext()) {
                addCameraCaptureCallback(it.next());
            }
        }

        public void addAllTags(@NonNull TagBundle tagBundle) {
            this.g.addTagBundle(tagBundle);
        }

        public void addCameraCaptureCallback(@NonNull CameraCaptureCallback cameraCaptureCallback) {
            if (this.e.contains(cameraCaptureCallback)) {
                return;
            }
            this.e.add(cameraCaptureCallback);
        }

        public <T> void addImplementationOption(@NonNull Config.Option<T> option, @NonNull T t) {
            this.b.insertOption(option, t);
        }

        public void addImplementationOptions(@NonNull Config config) {
            for (Config.Option<?> option : config.listOptions()) {
                Object objRetrieveOption = this.b.retrieveOption(option, null);
                Object objRetrieveOption2 = config.retrieveOption(option);
                if (objRetrieveOption instanceof MultiValueSet) {
                    ((MultiValueSet) objRetrieveOption).addAll(((MultiValueSet) objRetrieveOption2).getAllItems());
                } else {
                    if (objRetrieveOption2 instanceof MultiValueSet) {
                        objRetrieveOption2 = ((MultiValueSet) objRetrieveOption2).m0clone();
                    }
                    this.b.insertOption(option, config.getOptionPriority(option), objRetrieveOption2);
                }
            }
        }

        public void addSurface(@NonNull DeferrableSurface deferrableSurface) {
            this.a.add(deferrableSurface);
        }

        public void addTag(@NonNull String str, @NonNull Object obj) {
            this.g.putTag(str, obj);
        }

        @NonNull
        public CaptureConfig build() {
            return new CaptureConfig(new ArrayList(this.a), OptionsBundle.from(this.b), this.c, this.d, new ArrayList(this.e), this.f, TagBundle.from(this.g), this.h);
        }

        public void clearSurfaces() {
            this.a.clear();
        }

        @Nullable
        public Range<Integer> getExpectedFrameRateRange() {
            return (Range) this.b.retrieveOption(CaptureConfig.k, StreamSpec.a);
        }

        @NonNull
        public Config getImplementationOptions() {
            return this.b;
        }

        @NonNull
        public Set<DeferrableSurface> getSurfaces() {
            return this.a;
        }

        @Nullable
        public Object getTag(@NonNull String str) {
            return this.g.getTag(str);
        }

        public int getTemplateType() {
            return this.c;
        }

        public boolean isUseRepeatingSurface() {
            return this.f;
        }

        public boolean removeCameraCaptureCallback(@NonNull CameraCaptureCallback cameraCaptureCallback) {
            return this.e.remove(cameraCaptureCallback);
        }

        public void removeSurface(@NonNull DeferrableSurface deferrableSurface) {
            this.a.remove(deferrableSurface);
        }

        public void setCameraCaptureResult(@NonNull CameraCaptureResult cameraCaptureResult) {
            this.h = cameraCaptureResult;
        }

        public void setExpectedFrameRateRange(@NonNull Range<Integer> range) {
            addImplementationOption(CaptureConfig.k, range);
        }

        public void setId(int i) {
            this.g.putTag("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i));
        }

        public void setImplementationOptions(@NonNull Config config) {
            this.b = MutableOptionsBundle.from(config);
        }

        public void setPostviewEnabled(boolean z) {
            this.d = z;
        }

        public void setPreviewStabilization(int i) {
            if (i != 0) {
                addImplementationOption(UseCaseConfig.C, Integer.valueOf(i));
            }
        }

        public void setTemplateType(int i) {
            this.c = i;
        }

        public void setUseRepeatingSurface(boolean z) {
            this.f = z;
        }

        public void setVideoStabilization(int i) {
            if (i != 0) {
                addImplementationOption(UseCaseConfig.D, Integer.valueOf(i));
            }
        }

        private Builder(CaptureConfig captureConfig) {
            HashSet hashSet = new HashSet();
            this.a = hashSet;
            this.b = MutableOptionsBundle.create();
            this.c = -1;
            this.d = false;
            this.e = new ArrayList();
            this.f = false;
            this.g = MutableTagBundle.create();
            hashSet.addAll(captureConfig.a);
            this.b = MutableOptionsBundle.from(captureConfig.b);
            this.c = captureConfig.c;
            this.e.addAll(captureConfig.getCameraCaptureCallbacks());
            this.f = captureConfig.isUseRepeatingSurface();
            this.g = MutableTagBundle.from(captureConfig.getTagBundle());
            this.d = captureConfig.d;
        }
    }
}
