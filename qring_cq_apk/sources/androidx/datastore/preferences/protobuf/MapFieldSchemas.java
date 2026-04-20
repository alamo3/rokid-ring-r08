package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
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
            return (MapFieldSchema) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
