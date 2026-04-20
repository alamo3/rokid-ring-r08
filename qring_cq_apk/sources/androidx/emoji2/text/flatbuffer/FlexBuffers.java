package androidx.emoji2.text.flatbuffer;

import com.realsil.sdk.bbpro.vendor.VendorConstants;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class FlexBuffers {
    public static final ReadBuf a = new ArrayReadWriteBuf(new byte[]{0}, 1);

    public static class Blob extends Sized {
        public static final Blob e = new Blob(FlexBuffers.a, 1, 1);

        public Blob(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        public static Blob empty() {
            return e;
        }

        public ByteBuffer data() {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.a.data());
            byteBufferWrap.position(this.b);
            byteBufferWrap.limit(this.b + size());
            return byteBufferWrap.asReadOnlyBuffer().slice();
        }

        public byte get(int i) {
            return this.a.get(this.b + i);
        }

        public byte[] getBytes() {
            int size = size();
            byte[] bArr = new byte[size];
            for (int i = 0; i < size; i++) {
                bArr[i] = this.a.get(this.b + i);
            }
            return bArr;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            return this.a.getString(this.b, size());
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder sb) {
            sb.append('\"');
            sb.append(this.a.getString(this.b, size()));
            sb.append('\"');
            return sb;
        }
    }

    public static class FlexBufferException extends RuntimeException {
        public FlexBufferException(String str) {
            super(str);
        }
    }

    public static class Key extends Object {
        public static final Key d = new Key(FlexBuffers.a, 0, 0);

        public Key(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        public static Key empty() {
            return d;
        }

        public int compareTo(byte[] bArr) {
            byte b;
            byte b2;
            int i = this.b;
            int i2 = 0;
            do {
                b = this.a.get(i);
                b2 = bArr[i2];
                if (b == 0) {
                    return b - b2;
                }
                i++;
                i2++;
                if (i2 == bArr.length) {
                    return b - b2;
                }
            } while (b == b2);
            return b - b2;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return key.b == this.b && key.c == this.c;
        }

        public int hashCode() {
            return this.b ^ this.c;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder sb) {
            sb.append(toString());
            return sb;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            int i = this.b;
            while (this.a.get(i) != 0) {
                i++;
            }
            int i2 = this.b;
            return this.a.getString(i2, i - i2);
        }
    }

    public static class KeyVector {
        public final TypedVector a;

        public KeyVector(TypedVector typedVector) {
            this.a = typedVector;
        }

        public Key get(int i) {
            if (i >= size()) {
                return Key.d;
            }
            TypedVector typedVector = this.a;
            int i2 = typedVector.b + (i * typedVector.c);
            TypedVector typedVector2 = this.a;
            ReadBuf readBuf = typedVector2.a;
            return new Key(readBuf, FlexBuffers.indirect(readBuf, i2, typedVector2.c), 1);
        }

        public int size() {
            return this.a.size();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 0; i < this.a.size(); i++) {
                this.a.get(i).toString(sb);
                if (i != this.a.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static class Map extends Vector {
        public static final Map f = new Map(FlexBuffers.a, 1, 1);

        public Map(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        private int binarySearch(KeyVector keyVector, byte[] bArr) {
            int size = keyVector.size() - 1;
            int i = 0;
            while (i <= size) {
                int i2 = (i + size) >>> 1;
                int iCompareTo = keyVector.get(i2).compareTo(bArr);
                if (iCompareTo < 0) {
                    i = i2 + 1;
                } else {
                    if (iCompareTo <= 0) {
                        return i2;
                    }
                    size = i2 - 1;
                }
            }
            return -(i + 1);
        }

        public static Map empty() {
            return f;
        }

        public Reference get(String str) {
            return get(str.getBytes(StandardCharsets.UTF_8));
        }

        public KeyVector keys() {
            int i = this.b - (this.c * 3);
            ReadBuf readBuf = this.a;
            int iIndirect = FlexBuffers.indirect(readBuf, i, this.c);
            ReadBuf readBuf2 = this.a;
            int i2 = this.c;
            return new KeyVector(new TypedVector(readBuf, iIndirect, FlexBuffers.readInt(readBuf2, i + i2, i2), 4));
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector, androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder sb) {
            sb.append("{ ");
            KeyVector keyVectorKeys = keys();
            int size = size();
            Vector vectorValues = values();
            for (int i = 0; i < size; i++) {
                sb.append('\"');
                sb.append(keyVectorKeys.get(i).toString());
                sb.append("\" : ");
                sb.append(vectorValues.get(i).toString());
                if (i != size - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" }");
            return sb;
        }

        public Vector values() {
            return new Vector(this.a, this.b, this.c);
        }

        public Reference get(byte[] bArr) {
            KeyVector keyVectorKeys = keys();
            int size = keyVectorKeys.size();
            int iBinarySearch = binarySearch(keyVectorKeys, bArr);
            return (iBinarySearch < 0 || iBinarySearch >= size) ? Reference.f : get(iBinarySearch);
        }
    }

    public static abstract class Object {
        public ReadBuf a;
        public int b;
        public int c;

        public Object(ReadBuf readBuf, int i, int i2) {
            this.a = readBuf;
            this.b = i;
            this.c = i2;
        }

        public String toString() {
            return toString(new StringBuilder(128)).toString();
        }

        public abstract StringBuilder toString(StringBuilder sb);
    }

    public static class Reference {
        public static final Reference f = new Reference(FlexBuffers.a, 0, 1, 0);
        public ReadBuf a;
        public int b;
        public int c;
        public int d;
        public int e;

        public Reference(ReadBuf readBuf, int i, int i2, int i3) {
            this(readBuf, i, i2, 1 << (i3 & 3), i3 >> 2);
        }

        public Blob asBlob() {
            if (!isBlob() && !isString()) {
                return Blob.empty();
            }
            ReadBuf readBuf = this.a;
            return new Blob(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
        }

        public boolean asBoolean() {
            return isBoolean() ? this.a.get(this.b) != 0 : asUInt() != 0;
        }

        public double asFloat() {
            int i = this.e;
            if (i == 3) {
                return FlexBuffers.readDouble(this.a, this.b, this.c);
            }
            if (i == 1) {
                return FlexBuffers.readInt(this.a, this.b, this.c);
            }
            if (i != 2) {
                if (i == 5) {
                    return Double.parseDouble(asString());
                }
                if (i == 6) {
                    ReadBuf readBuf = this.a;
                    return FlexBuffers.readInt(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
                }
                if (i == 7) {
                    ReadBuf readBuf2 = this.a;
                    return FlexBuffers.readUInt(readBuf2, FlexBuffers.indirect(readBuf2, this.b, this.c), this.d);
                }
                if (i == 8) {
                    ReadBuf readBuf3 = this.a;
                    return FlexBuffers.readDouble(readBuf3, FlexBuffers.indirect(readBuf3, this.b, this.c), this.d);
                }
                if (i == 10) {
                    return asVector().size();
                }
                if (i != 26) {
                    return 0.0d;
                }
            }
            return FlexBuffers.readUInt(this.a, this.b, this.c);
        }

        public int asInt() {
            int i = this.e;
            if (i == 1) {
                return FlexBuffers.readInt(this.a, this.b, this.c);
            }
            if (i == 2) {
                return (int) FlexBuffers.readUInt(this.a, this.b, this.c);
            }
            if (i == 3) {
                return (int) FlexBuffers.readDouble(this.a, this.b, this.c);
            }
            if (i == 5) {
                return Integer.parseInt(asString());
            }
            if (i == 6) {
                ReadBuf readBuf = this.a;
                return FlexBuffers.readInt(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
            }
            if (i == 7) {
                ReadBuf readBuf2 = this.a;
                return (int) FlexBuffers.readUInt(readBuf2, FlexBuffers.indirect(readBuf2, this.b, this.c), this.c);
            }
            if (i == 8) {
                ReadBuf readBuf3 = this.a;
                return (int) FlexBuffers.readDouble(readBuf3, FlexBuffers.indirect(readBuf3, this.b, this.c), this.d);
            }
            if (i == 10) {
                return asVector().size();
            }
            if (i != 26) {
                return 0;
            }
            return FlexBuffers.readInt(this.a, this.b, this.c);
        }

        public Key asKey() {
            if (!isKey()) {
                return Key.empty();
            }
            ReadBuf readBuf = this.a;
            return new Key(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
        }

        public long asLong() {
            int i = this.e;
            if (i == 1) {
                return FlexBuffers.readLong(this.a, this.b, this.c);
            }
            if (i == 2) {
                return FlexBuffers.readUInt(this.a, this.b, this.c);
            }
            if (i == 3) {
                return (long) FlexBuffers.readDouble(this.a, this.b, this.c);
            }
            if (i == 5) {
                try {
                    return Long.parseLong(asString());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i == 6) {
                ReadBuf readBuf = this.a;
                return FlexBuffers.readLong(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
            }
            if (i == 7) {
                ReadBuf readBuf2 = this.a;
                return FlexBuffers.readUInt(readBuf2, FlexBuffers.indirect(readBuf2, this.b, this.c), this.c);
            }
            if (i == 8) {
                ReadBuf readBuf3 = this.a;
                return (long) FlexBuffers.readDouble(readBuf3, FlexBuffers.indirect(readBuf3, this.b, this.c), this.d);
            }
            if (i == 10) {
                return asVector().size();
            }
            if (i != 26) {
                return 0L;
            }
            return FlexBuffers.readInt(this.a, this.b, this.c);
        }

        public Map asMap() {
            if (!isMap()) {
                return Map.empty();
            }
            ReadBuf readBuf = this.a;
            return new Map(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
        }

        public String asString() {
            if (isString()) {
                int iIndirect = FlexBuffers.indirect(this.a, this.b, this.c);
                ReadBuf readBuf = this.a;
                int i = this.d;
                return this.a.getString(iIndirect, (int) FlexBuffers.readUInt(readBuf, iIndirect - i, i));
            }
            if (!isKey()) {
                return "";
            }
            int iIndirect2 = FlexBuffers.indirect(this.a, this.b, this.d);
            int i2 = iIndirect2;
            while (this.a.get(i2) != 0) {
                i2++;
            }
            return this.a.getString(iIndirect2, i2 - iIndirect2);
        }

        public long asUInt() {
            int i = this.e;
            if (i == 2) {
                return FlexBuffers.readUInt(this.a, this.b, this.c);
            }
            if (i == 1) {
                return FlexBuffers.readLong(this.a, this.b, this.c);
            }
            if (i == 3) {
                return (long) FlexBuffers.readDouble(this.a, this.b, this.c);
            }
            if (i == 10) {
                return asVector().size();
            }
            if (i == 26) {
                return FlexBuffers.readInt(this.a, this.b, this.c);
            }
            if (i == 5) {
                return Long.parseLong(asString());
            }
            if (i == 6) {
                ReadBuf readBuf = this.a;
                return FlexBuffers.readLong(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
            }
            if (i == 7) {
                ReadBuf readBuf2 = this.a;
                return FlexBuffers.readUInt(readBuf2, FlexBuffers.indirect(readBuf2, this.b, this.c), this.d);
            }
            if (i != 8) {
                return 0L;
            }
            ReadBuf readBuf3 = this.a;
            return (long) FlexBuffers.readDouble(readBuf3, FlexBuffers.indirect(readBuf3, this.b, this.c), this.c);
        }

        public Vector asVector() {
            if (isVector()) {
                ReadBuf readBuf = this.a;
                return new Vector(readBuf, FlexBuffers.indirect(readBuf, this.b, this.c), this.d);
            }
            int i = this.e;
            if (i == 15) {
                ReadBuf readBuf2 = this.a;
                return new TypedVector(readBuf2, FlexBuffers.indirect(readBuf2, this.b, this.c), this.d, 4);
            }
            if (!FlexBuffers.isTypedVector(i)) {
                return Vector.empty();
            }
            ReadBuf readBuf3 = this.a;
            return new TypedVector(readBuf3, FlexBuffers.indirect(readBuf3, this.b, this.c), this.d, FlexBuffers.toTypedVectorElementType(this.e));
        }

        public int getType() {
            return this.e;
        }

        public boolean isBlob() {
            return this.e == 25;
        }

        public boolean isBoolean() {
            return this.e == 26;
        }

        public boolean isFloat() {
            int i = this.e;
            return i == 3 || i == 8;
        }

        public boolean isInt() {
            int i = this.e;
            return i == 1 || i == 6;
        }

        public boolean isIntOrUInt() {
            return isInt() || isUInt();
        }

        public boolean isKey() {
            return this.e == 4;
        }

        public boolean isMap() {
            return this.e == 9;
        }

        public boolean isNull() {
            return this.e == 0;
        }

        public boolean isNumeric() {
            return isIntOrUInt() || isFloat();
        }

        public boolean isString() {
            return this.e == 5;
        }

        public boolean isTypedVector() {
            return FlexBuffers.isTypedVector(this.e);
        }

        public boolean isUInt() {
            int i = this.e;
            return i == 2 || i == 7;
        }

        public boolean isVector() {
            int i = this.e;
            return i == 10 || i == 9;
        }

        public String toString() {
            return toString(new StringBuilder(128)).toString();
        }

        public Reference(ReadBuf readBuf, int i, int i2, int i3, int i4) {
            this.a = readBuf;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public StringBuilder toString(StringBuilder sb) {
            int i = this.e;
            if (i != 36) {
                switch (i) {
                    case 0:
                        sb.append("null");
                        return sb;
                    case 1:
                    case 6:
                        sb.append(asLong());
                        return sb;
                    case 2:
                    case 7:
                        sb.append(asUInt());
                        return sb;
                    case 3:
                    case 8:
                        sb.append(asFloat());
                        return sb;
                    case 4:
                        Key keyAsKey = asKey();
                        sb.append('\"');
                        StringBuilder string = keyAsKey.toString(sb);
                        string.append('\"');
                        return string;
                    case 5:
                        sb.append('\"');
                        sb.append(asString());
                        sb.append('\"');
                        return sb;
                    case 9:
                        return asMap().toString(sb);
                    case 10:
                        return asVector().toString(sb);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new FlexBufferException("not_implemented:" + this.e);
                    case 25:
                        return asBlob().toString(sb);
                    case VendorConstants.Operation.SET_CONFIGURATION /* 26 */:
                        sb.append(asBoolean());
                        return sb;
                    default:
                        return sb;
                }
            }
            sb.append(asVector());
            return sb;
        }
    }

    public static abstract class Sized extends Object {
        public final int d;

        public Sized(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
            this.d = FlexBuffers.readInt(this.a, i - i2, i2);
        }

        public int size() {
            return this.d;
        }
    }

    public static class TypedVector extends Vector {
        public static final TypedVector g = new TypedVector(FlexBuffers.a, 1, 1, 1);
        public final int f;

        public TypedVector(ReadBuf readBuf, int i, int i2, int i3) {
            super(readBuf, i, i2);
            this.f = i3;
        }

        public static TypedVector empty() {
            return g;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector
        public Reference get(int i) {
            if (i >= size()) {
                return Reference.f;
            }
            return new Reference(this.a, this.b + (i * this.c), this.c, 1, this.f);
        }

        public int getElemType() {
            return this.f;
        }

        public boolean isEmptyVector() {
            return this == g;
        }
    }

    public static class Unsigned {
        public static int byteToUnsignedInt(byte b) {
            return b & 255;
        }

        public static long intToUnsignedLong(int i) {
            return ((long) i) & 4294967295L;
        }

        public static int shortToUnsignedInt(short s) {
            return s & 65535;
        }
    }

    public static class Vector extends Sized {
        public static final Vector e = new Vector(FlexBuffers.a, 1, 1);

        public Vector(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        public static Vector empty() {
            return e;
        }

        public Reference get(int i) {
            long size = size();
            long j = i;
            if (j >= size) {
                return Reference.f;
            }
            return new Reference(this.a, this.b + (i * this.c), this.c, Unsigned.byteToUnsignedInt(this.a.get((int) (((long) this.b) + (size * ((long) this.c)) + j))));
        }

        public boolean isEmpty() {
            return this == e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder sb) {
            sb.append("[ ");
            int size = size();
            for (int i = 0; i < size; i++) {
                get(i).toString(sb);
                if (i != size - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" ]");
            return sb;
        }
    }

    @Deprecated
    public static Reference getRoot(ByteBuffer byteBuffer) {
        return getRoot(byteBuffer.hasArray() ? new ArrayReadWriteBuf(byteBuffer.array(), byteBuffer.limit()) : new ByteBufferReadWriteBuf(byteBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indirect(ReadBuf readBuf, int i, int i2) {
        return (int) (((long) i) - readUInt(readBuf, i, i2));
    }

    public static boolean isTypeInline(int i) {
        return i <= 3 || i == 26;
    }

    public static boolean isTypedVector(int i) {
        return (i >= 11 && i <= 15) || i == 36;
    }

    public static boolean isTypedVectorElementType(int i) {
        return (i >= 1 && i <= 4) || i == 26;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double readDouble(ReadBuf readBuf, int i, int i2) {
        if (i2 == 4) {
            return readBuf.getFloat(i);
        }
        if (i2 != 8) {
            return -1.0d;
        }
        return readBuf.getDouble(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int readInt(ReadBuf readBuf, int i, int i2) {
        return (int) readLong(readBuf, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long readLong(ReadBuf readBuf, int i, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = readBuf.get(i);
        } else if (i2 == 2) {
            i3 = readBuf.getShort(i);
        } else {
            if (i2 != 4) {
                if (i2 != 8) {
                    return -1L;
                }
                return readBuf.getLong(i);
            }
            i3 = readBuf.getInt(i);
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long readUInt(ReadBuf readBuf, int i, int i2) {
        if (i2 == 1) {
            return Unsigned.byteToUnsignedInt(readBuf.get(i));
        }
        if (i2 == 2) {
            return Unsigned.shortToUnsignedInt(readBuf.getShort(i));
        }
        if (i2 == 4) {
            return Unsigned.intToUnsignedLong(readBuf.getInt(i));
        }
        if (i2 != 8) {
            return -1L;
        }
        return readBuf.getLong(i);
    }

    public static int toTypedVector(int i, int i2) {
        if (i2 == 0) {
            return i + 10;
        }
        if (i2 == 2) {
            return i + 15;
        }
        if (i2 == 3) {
            return i + 18;
        }
        if (i2 != 4) {
            return 0;
        }
        return i + 21;
    }

    public static int toTypedVectorElementType(int i) {
        return i - 10;
    }

    public static Reference getRoot(ReadBuf readBuf) {
        int iLimit = readBuf.limit();
        byte b = readBuf.get(iLimit - 1);
        int i = iLimit - 2;
        return new Reference(readBuf, i - b, b, Unsigned.byteToUnsignedInt(readBuf.get(i)));
    }
}
