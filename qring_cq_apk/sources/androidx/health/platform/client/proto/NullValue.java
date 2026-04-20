package androidx.health.platform.client.proto;

import androidx.health.platform.client.proto.Internal;

/* JADX INFO: loaded from: classes2.dex */
public enum NullValue implements Internal.EnumLite {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    public static final Internal.EnumLiteMap a = new Internal.EnumLiteMap<NullValue>() { // from class: androidx.health.platform.client.proto.NullValue.1
        @Override // androidx.health.platform.client.proto.Internal.EnumLiteMap
        public NullValue findValueByNumber(int i) {
            return NullValue.forNumber(i);
        }
    };
    private final int value;

    public static final class NullValueVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new NullValueVerifier();

        private NullValueVerifier() {
        }

        @Override // androidx.health.platform.client.proto.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return NullValue.forNumber(i) != null;
        }
    }

    NullValue(int i) {
        this.value = i;
    }

    public static NullValue forNumber(int i) {
        if (i != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static Internal.EnumLiteMap<NullValue> internalGetValueMap() {
        return a;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return NullValueVerifier.a;
    }

    @Override // androidx.health.platform.client.proto.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static NullValue valueOf(int i) {
        return forNumber(i);
    }
}
