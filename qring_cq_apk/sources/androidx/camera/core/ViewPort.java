package androidx.camera.core;

import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPort {
    public int a;
    public Rational b;
    public int c;
    public int d;

    public static final class Builder {
        public final Rational b;
        public final int c;
        public int a = 1;
        public int d = 0;

        public Builder(@NonNull Rational rational, int i) {
            this.b = rational;
            this.c = i;
        }

        @NonNull
        public ViewPort build() {
            Preconditions.checkNotNull(this.b, "The crop aspect ratio must be set.");
            return new ViewPort(this.a, this.b, this.c, this.d);
        }

        @NonNull
        public Builder setLayoutDirection(int i) {
            this.d = i;
            return this;
        }

        @NonNull
        public Builder setScaleType(int i) {
            this.a = i;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface LayoutDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface ScaleType {
    }

    public ViewPort(int i, @NonNull Rational rational, int i2, int i3) {
        this.a = i;
        this.b = rational;
        this.c = i2;
        this.d = i3;
    }

    @NonNull
    public Rational getAspectRatio() {
        return this.b;
    }

    public int getLayoutDirection() {
        return this.d;
    }

    public int getRotation() {
        return this.c;
    }

    public int getScaleType() {
        return this.a;
    }
}
