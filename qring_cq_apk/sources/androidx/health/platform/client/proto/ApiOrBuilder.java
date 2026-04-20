package androidx.health.platform.client.proto;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ApiOrBuilder extends MessageLiteOrBuilder {
    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Method getMethods(int i);

    int getMethodsCount();

    List<Method> getMethodsList();

    Mixin getMixins(int i);

    int getMixinsCount();

    List<Mixin> getMixinsList();

    String getName();

    ByteString getNameBytes();

    Option getOptions(int i);

    int getOptionsCount();

    List<Option> getOptionsList();

    SourceContext getSourceContext();

    Syntax getSyntax();

    int getSyntaxValue();

    String getVersion();

    ByteString getVersionBytes();

    boolean hasSourceContext();

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ boolean isInitialized();
}
