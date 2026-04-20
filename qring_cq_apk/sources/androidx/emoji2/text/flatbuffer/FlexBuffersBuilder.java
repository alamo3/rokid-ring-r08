package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class FlexBuffersBuilder {
    public final ReadWriteBuf a;
    public final ArrayList b;
    public final HashMap c;
    public final HashMap d;
    public final int e;
    public boolean f;
    public Comparator g;

    public static class Value {
        public final int a;
        public final int b;
        public final double c;
        public long d;
        public int e;

        public Value(int i, int i2, int i3, long j) {
            this.e = i;
            this.a = i2;
            this.b = i3;
            this.d = j;
            this.c = Double.MIN_VALUE;
        }

        public static Value blob(int i, int i2, int i3, int i4) {
            return new Value(i, i3, i4, i2);
        }

        public static Value bool(int i, boolean z) {
            return new Value(i, 26, 0, z ? 1L : 0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int elemWidth(int i, int i2) {
            return elemWidth(this.a, this.b, this.d, i, i2);
        }

        public static Value float32(int i, float f) {
            return new Value(i, 3, 2, f);
        }

        public static Value float64(int i, double d) {
            return new Value(i, 3, 3, d);
        }

        public static Value int16(int i, int i2) {
            return new Value(i, 1, 1, i2);
        }

        public static Value int32(int i, int i2) {
            return new Value(i, 1, 2, i2);
        }

        public static Value int64(int i, long j) {
            return new Value(i, 1, 3, j);
        }

        public static Value int8(int i, int i2) {
            return new Value(i, 1, 0, i2);
        }

        private static byte packedType(int i, int i2) {
            return (byte) (i | (i2 << 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int paddingBytes(int i, int i2) {
            return ((~i) + 1) & (i2 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte storedPackedType() {
            return storedPackedType(0);
        }

        private int storedWidth(int i) {
            return FlexBuffers.isTypeInline(this.a) ? Math.max(this.b, i) : this.b;
        }

        public static Value uInt16(int i, int i2) {
            return new Value(i, 2, 1, i2);
        }

        public static Value uInt32(int i, int i2) {
            return new Value(i, 2, 2, i2);
        }

        public static Value uInt64(int i, long j) {
            return new Value(i, 2, 3, j);
        }

        public static Value uInt8(int i, int i2) {
            return new Value(i, 2, 0, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int elemWidth(int i, int i2, long j, int i3, int i4) {
            if (FlexBuffers.isTypeInline(i)) {
                return i2;
            }
            for (int i5 = 1; i5 <= 32; i5 *= 2) {
                int iWidthUInBits = FlexBuffersBuilder.widthUInBits((int) (((long) ((paddingBytes(i3, i5) + i3) + (i4 * i5))) - j));
                if ((1 << iWidthUInBits) == i5) {
                    return iWidthUInBits;
                }
            }
            return 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte storedPackedType(int i) {
            return packedType(storedWidth(i), this.a);
        }

        public Value(int i, int i2, int i3, double d) {
            this.e = i;
            this.a = i2;
            this.b = i3;
            this.c = d;
            this.d = Long.MIN_VALUE;
        }
    }

    public FlexBuffersBuilder(int i) {
        this(new ArrayReadWriteBuf(i), 1);
    }

    private int align(int i) {
        int i2 = 1 << i;
        int iPaddingBytes = Value.paddingBytes(this.a.writePosition(), i2);
        while (true) {
            int i3 = iPaddingBytes - 1;
            if (iPaddingBytes == 0) {
                return i2;
            }
            this.a.put((byte) 0);
            iPaddingBytes = i3;
        }
    }

    private Value createKeyVector(int i, int i2) {
        long j = i2;
        int iMax = Math.max(0, widthUInBits(j));
        int i3 = i;
        while (i3 < this.b.size()) {
            i3++;
            iMax = Math.max(iMax, Value.elemWidth(4, 0, ((Value) this.b.get(i3)).e, this.a.writePosition(), i3));
        }
        int iAlign = align(iMax);
        writeInt(j, iAlign);
        int iWritePosition = this.a.writePosition();
        while (i < this.b.size()) {
            int i4 = ((Value) this.b.get(i)).e;
            writeOffset(((Value) this.b.get(i)).e, iAlign);
            i++;
        }
        return new Value(-1, FlexBuffers.toTypedVector(4, 0), iMax, iWritePosition);
    }

    private Value createVector(int i, int i2, int i3, boolean z, boolean z2, Value value) {
        int i4;
        int typedVector;
        int i5 = i3;
        long j = i5;
        int iMax = Math.max(0, widthUInBits(j));
        if (value != null) {
            iMax = Math.max(iMax, value.elemWidth(this.a.writePosition(), 0));
            i4 = 3;
        } else {
            i4 = 1;
        }
        int i6 = 4;
        int iMax2 = iMax;
        for (int i7 = i2; i7 < this.b.size(); i7++) {
            iMax2 = Math.max(iMax2, ((Value) this.b.get(i7)).elemWidth(this.a.writePosition(), i7 + i4));
            if (z && i7 == i2) {
                i6 = ((Value) this.b.get(i7)).a;
                if (!FlexBuffers.isTypedVectorElementType(i6)) {
                    throw new FlexBuffers.FlexBufferException("TypedVector does not support this element type");
                }
            }
        }
        int i8 = i2;
        int iAlign = align(iMax2);
        if (value != null) {
            writeOffset(value.d, iAlign);
            writeInt(1 << value.b, iAlign);
        }
        if (!z2) {
            writeInt(j, iAlign);
        }
        int iWritePosition = this.a.writePosition();
        for (int i9 = i8; i9 < this.b.size(); i9++) {
            writeAny((Value) this.b.get(i9), iAlign);
        }
        if (!z) {
            while (i8 < this.b.size()) {
                this.a.put(((Value) this.b.get(i8)).storedPackedType(iMax2));
                i8++;
            }
        }
        if (value != null) {
            typedVector = 9;
        } else if (z) {
            if (!z2) {
                i5 = 0;
            }
            typedVector = FlexBuffers.toTypedVector(i6, i5);
        } else {
            typedVector = 10;
        }
        return new Value(i, typedVector, iMax2, iWritePosition);
    }

    private int putKey(String str) {
        if (str == null) {
            return -1;
        }
        int iWritePosition = this.a.writePosition();
        if ((this.e & 1) == 0) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            this.a.put(bytes, 0, bytes.length);
            this.a.put((byte) 0);
            this.c.put(str, Integer.valueOf(iWritePosition));
            return iWritePosition;
        }
        Integer num = (Integer) this.c.get(str);
        if (num != null) {
            return num.intValue();
        }
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        this.a.put(bytes2, 0, bytes2.length);
        this.a.put((byte) 0);
        this.c.put(str, Integer.valueOf(iWritePosition));
        return iWritePosition;
    }

    public static int widthUInBits(long j) {
        if (j <= FlexBuffers.Unsigned.byteToUnsignedInt((byte) -1)) {
            return 0;
        }
        if (j <= FlexBuffers.Unsigned.shortToUnsignedInt((short) -1)) {
            return 1;
        }
        return j <= FlexBuffers.Unsigned.intToUnsignedLong(-1) ? 2 : 3;
    }

    private void writeAny(Value value, int i) {
        int i2 = value.a;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                writeDouble(value.c, i);
                return;
            } else if (i2 != 26) {
                writeOffset(value.d, i);
                return;
            }
        }
        writeInt(value.d, i);
    }

    private Value writeBlob(int i, byte[] bArr, int i2, boolean z) {
        int iWidthUInBits = widthUInBits(bArr.length);
        writeInt(bArr.length, align(iWidthUInBits));
        int iWritePosition = this.a.writePosition();
        this.a.put(bArr, 0, bArr.length);
        if (z) {
            this.a.put((byte) 0);
        }
        return Value.blob(i, iWritePosition, i2, iWidthUInBits);
    }

    private void writeDouble(double d, int i) {
        if (i == 4) {
            this.a.putFloat((float) d);
        } else if (i == 8) {
            this.a.putDouble(d);
        }
    }

    private void writeInt(long j, int i) {
        if (i == 1) {
            this.a.put((byte) j);
            return;
        }
        if (i == 2) {
            this.a.putShort((short) j);
        } else if (i == 4) {
            this.a.putInt((int) j);
        } else {
            if (i != 8) {
                return;
            }
            this.a.putLong(j);
        }
    }

    private void writeOffset(long j, int i) {
        writeInt((int) (((long) this.a.writePosition()) - j), i);
    }

    private Value writeString(int i, String str) {
        return writeBlob(i, str.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    public int endMap(String str, int i) {
        int iPutKey = putKey(str);
        ArrayList arrayList = this.b;
        Collections.sort(arrayList.subList(i, arrayList.size()), this.g);
        Value valueCreateVector = createVector(iPutKey, i, this.b.size() - i, false, false, createKeyVector(i, this.b.size() - i));
        while (this.b.size() > i) {
            this.b.remove(r0.size() - 1);
        }
        this.b.add(valueCreateVector);
        return (int) valueCreateVector.d;
    }

    public int endVector(String str, int i, boolean z, boolean z2) {
        Value valueCreateVector = createVector(putKey(str), i, this.b.size() - i, z, z2, null);
        while (this.b.size() > i) {
            this.b.remove(r10.size() - 1);
        }
        this.b.add(valueCreateVector);
        return (int) valueCreateVector.d;
    }

    public ByteBuffer finish() {
        int iAlign = align(((Value) this.b.get(0)).elemWidth(this.a.writePosition(), 0));
        writeAny((Value) this.b.get(0), iAlign);
        this.a.put(((Value) this.b.get(0)).storedPackedType());
        this.a.put((byte) iAlign);
        this.f = true;
        return ByteBuffer.wrap(this.a.data(), 0, this.a.writePosition());
    }

    public ReadWriteBuf getBuffer() {
        return this.a;
    }

    public int putBlob(byte[] bArr) {
        return putBlob(null, bArr);
    }

    public void putBoolean(boolean z) {
        putBoolean(null, z);
    }

    public void putFloat(float f) {
        putFloat((String) null, f);
    }

    public void putInt(int i) {
        putInt((String) null, i);
    }

    public int putString(String str) {
        return putString(null, str);
    }

    public void putUInt(int i) {
        putUInt(null, i);
    }

    public void putUInt64(BigInteger bigInteger) {
        putUInt64(null, bigInteger.longValue());
    }

    public int startMap() {
        return this.b.size();
    }

    public int startVector() {
        return this.b.size();
    }

    public FlexBuffersBuilder() {
        this(256);
    }

    private void putUInt64(String str, long j) {
        this.b.add(Value.uInt64(putKey(str), j));
    }

    public int putBlob(String str, byte[] bArr) {
        Value valueWriteBlob = writeBlob(putKey(str), bArr, 25, false);
        this.b.add(valueWriteBlob);
        return (int) valueWriteBlob.d;
    }

    public void putBoolean(String str, boolean z) {
        this.b.add(Value.bool(putKey(str), z));
    }

    public void putFloat(String str, float f) {
        this.b.add(Value.float32(putKey(str), f));
    }

    public void putInt(String str, int i) {
        putInt(str, i);
    }

    public int putString(String str, String str2) {
        int iPutKey = putKey(str);
        if ((this.e & 2) == 0) {
            Value valueWriteString = writeString(iPutKey, str2);
            this.b.add(valueWriteString);
            return (int) valueWriteString.d;
        }
        Integer num = (Integer) this.d.get(str2);
        if (num != null) {
            this.b.add(Value.blob(iPutKey, num.intValue(), 5, widthUInBits(str2.length())));
            return num.intValue();
        }
        Value valueWriteString2 = writeString(iPutKey, str2);
        this.d.put(str2, Integer.valueOf((int) valueWriteString2.d));
        this.b.add(valueWriteString2);
        return (int) valueWriteString2.d;
    }

    public void putUInt(long j) {
        putUInt(null, j);
    }

    @Deprecated
    public FlexBuffersBuilder(ByteBuffer byteBuffer, int i) {
        this(new ArrayReadWriteBuf(byteBuffer.array()), i);
    }

    private void putUInt(String str, long j) {
        Value valueUInt64;
        int iPutKey = putKey(str);
        int iWidthUInBits = widthUInBits(j);
        if (iWidthUInBits == 0) {
            valueUInt64 = Value.uInt8(iPutKey, (int) j);
        } else if (iWidthUInBits == 1) {
            valueUInt64 = Value.uInt16(iPutKey, (int) j);
        } else if (iWidthUInBits == 2) {
            valueUInt64 = Value.uInt32(iPutKey, (int) j);
        } else {
            valueUInt64 = Value.uInt64(iPutKey, j);
        }
        this.b.add(valueUInt64);
    }

    public void putFloat(double d) {
        putFloat((String) null, d);
    }

    public void putInt(String str, long j) {
        int iPutKey = putKey(str);
        if (-128 <= j && j <= 127) {
            this.b.add(Value.int8(iPutKey, (int) j));
            return;
        }
        if (-32768 <= j && j <= 32767) {
            this.b.add(Value.int16(iPutKey, (int) j));
        } else if (-2147483648L <= j && j <= 2147483647L) {
            this.b.add(Value.int32(iPutKey, (int) j));
        } else {
            this.b.add(Value.int64(iPutKey, j));
        }
    }

    public FlexBuffersBuilder(ReadWriteBuf readWriteBuf, int i) {
        this.b = new ArrayList();
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = false;
        this.g = new Comparator<Value>() { // from class: androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.1
            @Override // java.util.Comparator
            public int compare(Value value, Value value2) {
                byte b;
                byte b2;
                int i2 = value.e;
                int i3 = value2.e;
                do {
                    b = FlexBuffersBuilder.this.a.get(i2);
                    b2 = FlexBuffersBuilder.this.a.get(i3);
                    if (b == 0) {
                        return b - b2;
                    }
                    i2++;
                    i3++;
                } while (b == b2);
                return b - b2;
            }
        };
        this.a = readWriteBuf;
        this.e = i;
    }

    public void putFloat(String str, double d) {
        this.b.add(Value.float64(putKey(str), d));
    }

    public void putInt(long j) {
        putInt((String) null, j);
    }

    public FlexBuffersBuilder(ByteBuffer byteBuffer) {
        this(byteBuffer, 1);
    }
}
