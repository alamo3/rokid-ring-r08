package androidx.health.platform.client.proto;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface StructOrBuilder extends MessageLiteOrBuilder {
    boolean containsFields(String str);

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    @Deprecated
    Map<String, Value> getFields();

    int getFieldsCount();

    Map<String, Value> getFieldsMap();

    Value getFieldsOrDefault(String str, Value value);

    Value getFieldsOrThrow(String str);

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ boolean isInitialized();
}
