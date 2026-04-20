package androidx.health.platform.client.proto;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ListValueOrBuilder extends MessageLiteOrBuilder {
    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Value getValues(int i);

    int getValuesCount();

    List<Value> getValuesList();

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ boolean isInitialized();
}
