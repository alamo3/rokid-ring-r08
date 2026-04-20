package androidx.camera.core.impl.utils;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
final class ByteOrderedDataInputStream extends InputStream implements DataInput {
    public static final ByteOrder e = ByteOrder.LITTLE_ENDIAN;
    public static final ByteOrder f = ByteOrder.BIG_ENDIAN;
    public final DataInputStream a;
    public ByteOrder b;
    public final int c;
    public int d;

    public ByteOrderedDataInputStream(InputStream inputStream) throws IOException {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.a.available();
    }

    public int getLength() {
        return this.c;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        synchronized (this.a) {
            this.a.mark(i);
        }
    }

    public int peek() {
        return this.d;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.d++;
        return this.a.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        this.d++;
        return this.a.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i = this.d + 1;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        if (i2 >= 0) {
            return (byte) i2;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        this.d += 2;
        return this.a.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d + i2;
        this.d = i3;
        if (i3 > this.c) {
            throw new EOFException();
        }
        if (this.a.read(bArr, i, i2) != i2) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        int i = this.d + 4;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        int i5 = this.a.read();
        if ((i2 | i3 | i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
        }
        if (byteOrder == f) {
            return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
        }
        throw new IOException("Invalid byte order: " + this.b);
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw new UnsupportedOperationException("readLine() not implemented.");
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        int i = this.d + 8;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        int i5 = this.a.read();
        int i6 = this.a.read();
        int i7 = this.a.read();
        int i8 = this.a.read();
        int i9 = this.a.read();
        if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
        }
        if (byteOrder == f) {
            return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
        }
        throw new IOException("Invalid byte order: " + this.b);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i = this.d + 2;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (short) ((i3 << 8) + i2);
        }
        if (byteOrder == f) {
            return (short) ((i2 << 8) + i3);
        }
        throw new IOException("Invalid byte order: " + this.b);
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        this.d += 2;
        return this.a.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        this.d++;
        return this.a.readUnsignedByte();
    }

    public long readUnsignedInt() throws IOException {
        return ((long) readInt()) & 4294967295L;
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        int i = this.d + 2;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (i3 << 8) + i2;
        }
        if (byteOrder == f) {
            return (i2 << 8) + i3;
        }
        throw new IOException("Invalid byte order: " + this.b);
    }

    public void seek(long j) throws IOException {
        int i = this.d;
        if (i > j) {
            this.d = 0;
            this.a.reset();
            this.a.mark(this.c);
        } else {
            j -= (long) i;
        }
        int i2 = (int) j;
        if (skipBytes(i2) != i2) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.b = byteOrder;
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) throws IOException {
        int iMin = Math.min(i, this.c - this.d);
        int iSkipBytes = 0;
        while (iSkipBytes < iMin) {
            iSkipBytes += this.a.skipBytes(iMin - iSkipBytes);
        }
        this.d += iSkipBytes;
        return iSkipBytes;
    }

    public ByteOrderedDataInputStream(InputStream inputStream, ByteOrder byteOrder) throws IOException {
        this.b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.a = dataInputStream;
        int iAvailable = dataInputStream.available();
        this.c = iAvailable;
        this.d = 0;
        dataInputStream.mark(iAvailable);
        this.b = byteOrder;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a.read(bArr, i, i2);
        this.d += i3;
        return i3;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        int length = this.d + bArr.length;
        this.d = length;
        if (length <= this.c) {
            if (this.a.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    public ByteOrderedDataInputStream(byte[] bArr) throws IOException {
        this(new ByteArrayInputStream(bArr));
    }
}
