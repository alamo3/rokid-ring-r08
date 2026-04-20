package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.AspectRatio;
import androidx.camera.core.impl.Config;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface ImageOutputConfig extends ReadableConfig {
    public static final Config.Option j = Config.Option.create("camerax.core.imageOutput.targetAspectRatio", AspectRatio.class);
    public static final Config.Option k;
    public static final Config.Option l;
    public static final Config.Option m;
    public static final Config.Option n;
    public static final Config.Option o;
    public static final Config.Option p;
    public static final Config.Option q;
    public static final Config.Option r;
    public static final Config.Option s;

    public interface Builder<B> {
        @NonNull
        B setCustomOrderedResolutions(@NonNull List<Size> list);

        @NonNull
        B setDefaultResolution(@NonNull Size size);

        @NonNull
        B setMaxResolution(@NonNull Size size);

        @NonNull
        B setMirrorMode(int i);

        @NonNull
        B setResolutionSelector(@NonNull ResolutionSelector resolutionSelector);

        @NonNull
        B setSupportedResolutions(@NonNull List<Pair<Integer, Size[]>> list);

        @NonNull
        B setTargetAspectRatio(int i);

        @NonNull
        B setTargetResolution(@NonNull Size size);

        @NonNull
        B setTargetRotation(int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OptionalRotationValue {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationDegreesValue {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationValue {
    }

    static {
        Class cls = Integer.TYPE;
        k = Config.Option.create("camerax.core.imageOutput.targetRotation", cls);
        l = Config.Option.create("camerax.core.imageOutput.appTargetRotation", cls);
        m = Config.Option.create("camerax.core.imageOutput.mirrorMode", cls);
        n = Config.Option.create("camerax.core.imageOutput.targetResolution", Size.class);
        o = Config.Option.create("camerax.core.imageOutput.defaultResolution", Size.class);
        p = Config.Option.create("camerax.core.imageOutput.maxResolution", Size.class);
        q = Config.Option.create("camerax.core.imageOutput.supportedResolutions", List.class);
        r = Config.Option.create("camerax.core.imageOutput.resolutionSelector", ResolutionSelector.class);
        s = Config.Option.create("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void validateConfig(@NonNull ImageOutputConfig imageOutputConfig) {
        boolean zHasTargetAspectRatio = imageOutputConfig.hasTargetAspectRatio();
        boolean z = imageOutputConfig.getTargetResolution(null) != null;
        if (zHasTargetAspectRatio && z) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (imageOutputConfig.getResolutionSelector(null) != null) {
            if (zHasTargetAspectRatio || z) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    /* bridge */ /* synthetic */ default boolean containsOption(@NonNull Config.Option option) {
        return super.containsOption(option);
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    /* bridge */ /* synthetic */ default void findOptions(@NonNull String str, @NonNull Config.OptionMatcher optionMatcher) {
        super.findOptions(str, optionMatcher);
    }

    default int getAppTargetRotation(int i) {
        return ((Integer) retrieveOption(l, Integer.valueOf(i))).intValue();
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.ImageInputConfig
    @NonNull
    /* synthetic */ Config getConfig();

    @Nullable
    default List<Size> getCustomOrderedResolutions(@Nullable List<Size> list) {
        List list2 = (List) retrieveOption(s, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    @Nullable
    default Size getDefaultResolution(@Nullable Size size) {
        return (Size) retrieveOption(o, size);
    }

    @Nullable
    default Size getMaxResolution(@Nullable Size size) {
        return (Size) retrieveOption(p, size);
    }

    default int getMirrorMode(int i) {
        return ((Integer) retrieveOption(m, Integer.valueOf(i))).intValue();
    }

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
    default ResolutionSelector getResolutionSelector(@Nullable ResolutionSelector resolutionSelector) {
        return (ResolutionSelector) retrieveOption(r, resolutionSelector);
    }

    @Nullable
    default List<Pair<Integer, Size[]>> getSupportedResolutions(@Nullable List<Pair<Integer, Size[]>> list) {
        return (List) retrieveOption(q, list);
    }

    default int getTargetAspectRatio() {
        return ((Integer) retrieveOption(j)).intValue();
    }

    @Nullable
    default Size getTargetResolution(@Nullable Size size) {
        return (Size) retrieveOption(n, size);
    }

    default int getTargetRotation(int i) {
        return ((Integer) retrieveOption(k, Integer.valueOf(i))).intValue();
    }

    default boolean hasTargetAspectRatio() {
        return containsOption(j);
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
    default Size getDefaultResolution() {
        return (Size) retrieveOption(o);
    }

    @NonNull
    default Size getMaxResolution() {
        return (Size) retrieveOption(p);
    }

    @NonNull
    default ResolutionSelector getResolutionSelector() {
        return (ResolutionSelector) retrieveOption(r);
    }

    @NonNull
    default List<Pair<Integer, Size[]>> getSupportedResolutions() {
        return (List) retrieveOption(q);
    }

    @NonNull
    default Size getTargetResolution() {
        return (Size) retrieveOption(n);
    }

    default int getTargetRotation() {
        return ((Integer) retrieveOption(k)).intValue();
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    @Nullable
    /* bridge */ /* synthetic */ default Object retrieveOption(@NonNull Config.Option option, @Nullable Object obj) {
        return super.retrieveOption(option, obj);
    }

    @NonNull
    default List<Size> getCustomOrderedResolutions() {
        List list = (List) retrieveOption(s);
        Objects.requireNonNull(list);
        return new ArrayList(list);
    }
}
