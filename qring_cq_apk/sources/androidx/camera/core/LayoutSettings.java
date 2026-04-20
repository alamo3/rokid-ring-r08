package androidx.camera.core;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class LayoutSettings {
    public static final LayoutSettings f = new Builder().setAlpha(1.0f).setOffsetX(0.0f).setOffsetY(0.0f).setWidth(1.0f).setHeight(1.0f).build();
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public static final class Builder {
        public float a = 1.0f;
        public float b = 0.0f;
        public float c = 0.0f;
        public float d = 0.0f;
        public float e = 0.0f;

        @NonNull
        public LayoutSettings build() {
            return new LayoutSettings(this.a, this.b, this.c, this.d, this.e);
        }

        @NonNull
        public Builder setAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f) {
            this.a = f;
            return this;
        }

        @NonNull
        public Builder setHeight(@FloatRange(from = -1.0d, to = 1.0d) float f) {
            this.e = f;
            return this;
        }

        @NonNull
        public Builder setOffsetX(@FloatRange(from = -1.0d, to = 1.0d) float f) {
            this.b = f;
            return this;
        }

        @NonNull
        public Builder setOffsetY(@FloatRange(from = -1.0d, to = 1.0d) float f) {
            this.c = f;
            return this;
        }

        @NonNull
        public Builder setWidth(@FloatRange(from = -1.0d, to = 1.0d) float f) {
            this.d = f;
            return this;
        }
    }

    public float getAlpha() {
        return this.a;
    }

    public float getHeight() {
        return this.e;
    }

    public float getOffsetX() {
        return this.b;
    }

    public float getOffsetY() {
        return this.c;
    }

    public float getWidth() {
        return this.d;
    }

    private LayoutSettings(float f2, float f3, float f4, float f5, float f6) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
        this.e = f6;
    }
}
