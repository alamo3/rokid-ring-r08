package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class FloatRect {
    public float a;
    public float b;
    public float c;
    public float d;

    public final float centerX() {
        return (this.b + this.c) * 0.5f;
    }

    public final float centerY() {
        return (this.d + this.a) * 0.5f;
    }
}
