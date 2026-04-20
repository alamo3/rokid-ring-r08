package com.hp.hpl.sparta;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;

/* JADX INFO: loaded from: classes4.dex */
class CharCircBuffer {
    public final int[] a;
    public int b = 0;
    public int c = 0;
    public boolean d = true;

    public CharCircBuffer(int i) {
        this.a = new int[i];
    }

    private void addRaw(int i) {
        if (this.d) {
            int[] iArr = this.a;
            int i2 = this.b;
            iArr[i2] = i;
            this.b = (i2 + 1) % iArr.length;
            this.c++;
        }
    }

    public void addChar(char c) {
        addRaw(c);
    }

    public void addInt(int i) {
        addRaw(i + ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
    }

    public void addString(String str) {
        for (char c : str.toCharArray()) {
            addChar(c);
        }
    }

    public void disable() {
        this.d = false;
    }

    public void enable() {
        this.d = true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer((this.a.length * 11) / 10);
        int i = this.c;
        int[] iArr = this.a;
        int length = i < iArr.length ? iArr.length - i : 0;
        while (true) {
            int[] iArr2 = this.a;
            if (length >= iArr2.length) {
                return stringBuffer.toString();
            }
            int i2 = iArr2[(this.b + length) % iArr2.length];
            if (i2 < 65536) {
                stringBuffer.append((char) i2);
            } else {
                stringBuffer.append(Integer.toString(i2 - ArrayPool.STANDARD_BUFFER_SIZE_BYTES));
            }
            length++;
        }
    }
}
