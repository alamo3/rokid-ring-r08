package androidx.camera.core.resolutionselector;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ResolutionStrategy {
    public static final ResolutionStrategy c = new ResolutionStrategy();
    public Size a;
    public int b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface ResolutionFallbackRule {
    }

    private ResolutionStrategy() {
        this.a = null;
        this.b = 0;
    }

    @Nullable
    public Size getBoundSize() {
        return this.a;
    }

    public int getFallbackRule() {
        return this.b;
    }

    public ResolutionStrategy(@NonNull Size size, int i) {
        this.a = size;
        this.b = i;
    }
}
