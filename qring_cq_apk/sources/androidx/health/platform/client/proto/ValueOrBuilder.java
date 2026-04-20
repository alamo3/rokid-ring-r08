package androidx.health.platform.client.proto;

import androidx.health.platform.client.proto.Value;

/* JADX INFO: loaded from: classes2.dex */
public interface ValueOrBuilder extends MessageLiteOrBuilder {
    boolean getBoolValue();

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Value.KindCase getKindCase();

    ListValue getListValue();

    NullValue getNullValue();

    int getNullValueValue();

    double getNumberValue();

    String getStringValue();

    ByteString getStringValueBytes();

    Struct getStructValue();

    boolean hasBoolValue();

    boolean hasListValue();

    boolean hasNullValue();

    boolean hasNumberValue();

    boolean hasStringValue();

    boolean hasStructValue();

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ boolean isInitialized();
}
