package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.AutoValue_ResolutionInfo_ResolutionInfoInternal;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes.dex */
public class ResolutionInfo {
    public final ResolutionInfoInternal a;

    @AutoValue
    public static abstract class ResolutionInfoInternal {

        @AutoValue.Builder
        public static abstract class Builder {
            @NonNull
            public abstract ResolutionInfoInternal build();

            @NonNull
            public abstract Builder setCropRect(@NonNull Rect rect);

            @NonNull
            public abstract Builder setResolution(@NonNull Size size);

            @NonNull
            public abstract Builder setRotationDegrees(int i);
        }

        @NonNull
        public abstract Rect getCropRect();

        @NonNull
        public abstract Size getResolution();

        public abstract int getRotationDegrees();
    }

    public ResolutionInfo(@NonNull Size size, @NonNull Rect rect, int i) {
        this.a = new AutoValue_ResolutionInfo_ResolutionInfoInternal.Builder().setResolution(size).setCropRect(rect).setRotationDegrees(i).build();
    }

    public boolean equals(@Nullable Object obj) {
        return this.a.equals(obj);
    }

    @NonNull
    public Rect getCropRect() {
        return this.a.getCropRect();
    }

    @NonNull
    public Size getResolution() {
        return this.a.getResolution();
    }

    public int getRotationDegrees() {
        return this.a.getRotationDegrees();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        return this.a.toString();
    }
}
