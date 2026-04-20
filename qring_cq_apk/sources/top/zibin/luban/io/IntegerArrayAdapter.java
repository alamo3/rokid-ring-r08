package top.zibin.luban.io;

/* JADX INFO: loaded from: classes5.dex */
public final class IntegerArrayAdapter implements ArrayAdapterInterface<int[]> {
    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public int getElementSizeInBytes() {
        return 4;
    }

    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public String getTag() {
        return "IntegerArrayPool";
    }

    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public int getArrayLength(int[] iArr) {
        return iArr.length;
    }

    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public int[] newArray(int i) {
        return new int[i];
    }
}
