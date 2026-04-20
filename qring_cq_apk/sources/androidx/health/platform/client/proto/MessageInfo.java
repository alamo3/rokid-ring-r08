package androidx.health.platform.client.proto;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
interface MessageInfo {
    MessageLite getDefaultInstance();

    ProtoSyntax getSyntax();

    boolean isMessageSetWireFormat();
}
