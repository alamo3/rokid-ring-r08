package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes5.dex */
public final class OpenHashSet<T> {
    public final float a;
    public int b;
    public int c;
    public int d;
    public Object[] e;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    public static int mix(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    public boolean add(T t) {
        Object obj;
        Object[] objArr = this.e;
        int i = this.b;
        int iMix = mix(t.hashCode()) & i;
        Object obj2 = objArr[iMix];
        if (obj2 != null) {
            if (obj2.equals(t)) {
                return false;
            }
            do {
                iMix = (iMix + 1) & i;
                obj = objArr[iMix];
                if (obj == null) {
                }
            } while (!obj.equals(t));
            return false;
        }
        objArr[iMix] = t;
        int i2 = this.c + 1;
        this.c = i2;
        if (i2 >= this.d) {
            rehash();
        }
        return true;
    }

    public Object[] keys() {
        return this.e;
    }

    public void rehash() {
        Object obj;
        Object[] objArr = this.e;
        int length = objArr.length;
        int i = length << 1;
        int i2 = i - 1;
        Object[] objArr2 = new Object[i];
        int i3 = this.c;
        while (true) {
            int i4 = i3 - 1;
            if (i3 == 0) {
                this.b = i2;
                this.d = (int) (i * this.a);
                this.e = objArr2;
                return;
            }
            do {
                length--;
                obj = objArr[length];
            } while (obj == null);
            int iMix = mix(obj.hashCode()) & i2;
            if (objArr2[iMix] != null) {
                do {
                    iMix = (iMix + 1) & i2;
                } while (objArr2[iMix] != null);
            }
            objArr2[iMix] = objArr[length];
            i3 = i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean remove(T t) {
        Object obj;
        Object[] objArr = this.e;
        int i = this.b;
        int iMix = mix(t.hashCode()) & i;
        Object obj2 = objArr[iMix];
        if (obj2 == null) {
            return false;
        }
        if (obj2.equals(t)) {
            return removeEntry(iMix, objArr, i);
        }
        do {
            iMix = (iMix + 1) & i;
            obj = objArr[iMix];
            if (obj == null) {
                return false;
            }
        } while (!obj.equals(t));
        return removeEntry(iMix, objArr, i);
    }

    public boolean removeEntry(int i, T[] tArr, int i2) {
        int i3;
        T t;
        this.c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                t = tArr[i3];
                if (t == null) {
                    tArr[i] = null;
                    return true;
                }
                int iMix = mix(t.hashCode()) & i2;
                if (i <= i3) {
                    if (i >= iMix || iMix > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < iMix || iMix <= i3) {
                    i4 = i3 + 1;
                }
            }
            tArr[i] = t;
            i = i3;
        }
    }

    public int size() {
        return this.c;
    }

    public OpenHashSet(int i) {
        this(i, 0.75f);
    }

    public OpenHashSet(int i, float f) {
        this.a = f;
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i);
        this.b = iRoundToPowerOfTwo - 1;
        this.d = (int) (f * iRoundToPowerOfTwo);
        this.e = new Object[iRoundToPowerOfTwo];
    }
}
