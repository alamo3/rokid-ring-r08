package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class Rect {
    public int a;
    public int b;
    public int c;
    public int d;

    public int height() {
        return this.a - this.d;
    }

    public int width() {
        return this.c - this.b;
    }
}
