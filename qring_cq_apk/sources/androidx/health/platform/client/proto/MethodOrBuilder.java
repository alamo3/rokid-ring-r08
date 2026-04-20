package androidx.health.platform.client.proto;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface MethodOrBuilder extends MessageLiteOrBuilder {
    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    String getName();

    ByteString getNameBytes();

    Option getOptions(int i);

    int getOptionsCount();

    List<Option> getOptionsList();

    boolean getRequestStreaming();

    String getRequestTypeUrl();

    ByteString getRequestTypeUrlBytes();

    boolean getResponseStreaming();

    String getResponseTypeUrl();

    ByteString getResponseTypeUrlBytes();

    Syntax getSyntax();

    int getSyntaxValue();

    @Override // androidx.health.platform.client.proto.MessageLiteOrBuilder
    /* synthetic */ boolean isInitialized();
}
