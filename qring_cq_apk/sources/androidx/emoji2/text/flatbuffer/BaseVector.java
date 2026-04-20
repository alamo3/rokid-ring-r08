package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class BaseVector {
    public int a;
    public int b;
    public int c;
    public ByteBuffer d;

    public int __element(int i) {
        return this.a + (i * this.c);
    }

    public void __reset(int i, int i2, ByteBuffer byteBuffer) {
        this.d = byteBuffer;
        if (byteBuffer != null) {
            this.a = i;
            this.b = byteBuffer.getInt(i - 4);
            this.c = i2;
        } else {
            this.a = 0;
            this.b = 0;
            this.c = 0;
        }
    }

    public int __vector() {
        return this.a;
    }

    public int length() {
        return this.b;
    }

    public void reset() {
        __reset(0, 0, null);
    }
}
