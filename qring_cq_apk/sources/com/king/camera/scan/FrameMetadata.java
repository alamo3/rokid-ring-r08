package com.king.camera.scan;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class FrameMetadata {
    public final int a;
    public final int b;
    public final int c;

    public FrameMetadata(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public int getHeight() {
        return this.b;
    }

    public int getRotation() {
        return this.c;
    }

    public int getWidth() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "FrameMetadata{width=" + this.a + ", height=" + this.b + ", rotation=" + this.c + '}';
    }
}
