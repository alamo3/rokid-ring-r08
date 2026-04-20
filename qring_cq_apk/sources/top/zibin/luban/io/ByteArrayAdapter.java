package top.zibin.luban.io;

/* JADX INFO: loaded from: classes5.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {
    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public int getElementSizeInBytes() {
        return 1;
    }

    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public String getTag() {
        return "ByteArrayPool";
    }

    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public int getArrayLength(byte[] bArr) {
        return bArr.length;
    }

    @Override // top.zibin.luban.io.ArrayAdapterInterface
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
