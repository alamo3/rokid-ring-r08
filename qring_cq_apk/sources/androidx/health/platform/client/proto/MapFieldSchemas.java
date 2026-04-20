package androidx.health.platform.client.proto;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class MapFieldSchemas {
    public static final MapFieldSchema a = loadSchemaForFullRuntime();
    public static final MapFieldSchema b = new MapFieldSchemaLite();

    private MapFieldSchemas() {
    }

    public static MapFieldSchema full() {
        return a;
    }

    public static MapFieldSchema lite() {
        return b;
    }

    private static MapFieldSchema loadSchemaForFullRuntime() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return (MapFieldSchema) Class.forName("androidx.health.platform.client.proto.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
