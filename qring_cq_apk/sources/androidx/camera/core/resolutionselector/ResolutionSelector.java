package androidx.camera.core.resolutionselector;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ResolutionSelector {
    public final AspectRatioStrategy a;
    public final ResolutionStrategy b;
    public final ResolutionFilter c;
    public final int d;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface AllowedResolutionMode {
    }

    public ResolutionSelector(@NonNull AspectRatioStrategy aspectRatioStrategy, @Nullable ResolutionStrategy resolutionStrategy, @Nullable ResolutionFilter resolutionFilter, int i) {
        this.a = aspectRatioStrategy;
        this.b = resolutionStrategy;
        this.c = resolutionFilter;
        this.d = i;
    }

    public int getAllowedResolutionMode() {
        return this.d;
    }

    @NonNull
    public AspectRatioStrategy getAspectRatioStrategy() {
        return this.a;
    }

    @Nullable
    public ResolutionFilter getResolutionFilter() {
        return this.c;
    }

    @Nullable
    public ResolutionStrategy getResolutionStrategy() {
        return this.b;
    }

    public static final class Builder {
        public AspectRatioStrategy a;
        public ResolutionStrategy b;
        public ResolutionFilter c;
        public int d;

        public Builder() {
            this.a = AspectRatioStrategy.c;
            this.b = null;
            this.c = null;
            this.d = 0;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static Builder fromResolutionSelector(@NonNull ResolutionSelector resolutionSelector) {
            return new Builder(resolutionSelector);
        }

        @NonNull
        public ResolutionSelector build() {
            return new ResolutionSelector(this.a, this.b, this.c, this.d);
        }

        @NonNull
        public Builder setAllowedResolutionMode(int i) {
            this.d = i;
            return this;
        }

        @NonNull
        public Builder setAspectRatioStrategy(@NonNull AspectRatioStrategy aspectRatioStrategy) {
            this.a = aspectRatioStrategy;
            return this;
        }

        @NonNull
        public Builder setResolutionFilter(@NonNull ResolutionFilter resolutionFilter) {
            this.c = resolutionFilter;
            return this;
        }

        @NonNull
        public Builder setResolutionStrategy(@NonNull ResolutionStrategy resolutionStrategy) {
            this.b = resolutionStrategy;
            return this;
        }

        private Builder(@NonNull ResolutionSelector resolutionSelector) {
            this.a = AspectRatioStrategy.c;
            this.b = null;
            this.c = null;
            this.d = 0;
            this.a = resolutionSelector.getAspectRatioStrategy();
            this.b = resolutionSelector.getResolutionStrategy();
            this.c = resolutionSelector.getResolutionFilter();
            this.d = resolutionSelector.getAllowedResolutionMode();
        }
    }
}
