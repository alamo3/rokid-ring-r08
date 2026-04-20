package androidx.health.platform.client.proto;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class NewInstanceSchemas {
    public static final NewInstanceSchema a = loadSchemaForFullRuntime();
    public static final NewInstanceSchema b = new NewInstanceSchemaLite();

    private NewInstanceSchemas() {
    }

    public static NewInstanceSchema full() {
        return a;
    }

    public static NewInstanceSchema lite() {
        return b;
    }

    private static NewInstanceSchema loadSchemaForFullRuntime() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return (NewInstanceSchema) Class.forName("androidx.health.platform.client.proto.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
