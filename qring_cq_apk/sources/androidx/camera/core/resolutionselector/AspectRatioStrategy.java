package androidx.camera.core.resolutionselector;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioStrategy {
    public static final AspectRatioStrategy c = new AspectRatioStrategy(0, 1);
    public static final AspectRatioStrategy d = new AspectRatioStrategy(1, 1);
    public final int a;
    public final int b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface AspectRatioFallbackRule {
    }

    public AspectRatioStrategy(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public int getFallbackRule() {
        return this.b;
    }

    public int getPreferredAspectRatio() {
        return this.a;
    }
}
