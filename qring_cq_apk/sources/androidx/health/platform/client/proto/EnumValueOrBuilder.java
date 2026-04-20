package androidx.health.platform.client.proto;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface EnumValueOrBuilder extends MessageLiteOrBuilder {
    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    String getName();

    ByteString getNameBytes();

    int getNumber();

    Option getOptions(int i);

    int getOptionsCount();

    List<Option> getOptionsList();

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ boolean isInitialized();
}
