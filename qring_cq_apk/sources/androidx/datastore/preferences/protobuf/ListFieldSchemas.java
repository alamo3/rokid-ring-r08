package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class ListFieldSchemas {
    public static final ListFieldSchema a = loadSchemaForFullRuntime();
    public static final ListFieldSchema b = new ListFieldSchemaLite();

    private ListFieldSchemas() {
    }

    public static ListFieldSchema full() {
        return a;
    }

    public static ListFieldSchema lite() {
        return b;
    }

    private static ListFieldSchema loadSchemaForFullRuntime() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return (ListFieldSchema) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
