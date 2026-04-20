package com.qcwireless.smart.base.utils;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0014J%\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0017J&\u0010\f\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0086\b¢\u0006\u0004\b\f\u0010\u0018J\"\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b\f\u0010\u0019J\"\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b\f\u0010\u001aJ\"\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u0016\u001a\u00020\u0015H\u0086\b¢\u0006\u0004\b\f\u0010\u001bJ&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0086\b¢\u0006\u0004\b\u001d\u0010\u001eJ&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b\u001d\u0010\u001fJ&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b\u001d\u0010 J&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u0016\u001a\u00020\u0015H\u0086\b¢\u0006\u0004\b\u001d\u0010!J4\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$\"\u0006\b\u0000\u0010\"\u0018\u0001\"\u0006\b\u0001\u0010#\u0018\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0086\b¢\u0006\u0004\b%\u0010&J4\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$\"\u0006\b\u0000\u0010\"\u0018\u0001\"\u0006\b\u0001\u0010#\u0018\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b%\u0010'J4\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$\"\u0006\b\u0000\u0010\"\u0018\u0001\"\u0006\b\u0001\u0010#\u0018\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b%\u0010(J4\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010$\"\u0006\b\u0000\u0010\"\u0018\u0001\"\u0006\b\u0001\u0010#\u0018\u00012\u0006\u0010\u0016\u001a\u00020\u0015H\u0086\b¢\u0006\u0004\b%\u0010)J \u0010+\u001a\u00020\n\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010*\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b+\u0010,J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0006\b\u0000\u0010\u0004\u0018\u0001H\u0086\b¢\u0006\u0004\b\b\u0010-R\u001f\u00104\u001a\n /*\u0004\u0018\u00010.0.8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/qcwireless/smart/base/utils/MoshiUtils;", "", "<init>", "()V", "T", "Ljava/lang/reflect/Type;", "type", "Lcom/squareup/moshi/JsonAdapter;", "getAdapter", "(Ljava/lang/reflect/Type;)Lcom/squareup/moshi/JsonAdapter;", "", "json", "fromJson", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "Lokio/BufferedSource;", "buffer", "fromJons", "(Lokio/BufferedSource;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "Ljava/io/InputStream;", "is", "(Ljava/io/InputStream;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "Lcom/squareup/moshi/JsonReader;", "reader", "(Lcom/squareup/moshi/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "(Lokio/BufferedSource;)Ljava/lang/Object;", "(Ljava/io/InputStream;)Ljava/lang/Object;", "(Lcom/squareup/moshi/JsonReader;)Ljava/lang/Object;", "", "listFromJson", "(Ljava/lang/String;)Ljava/util/List;", "(Lokio/BufferedSource;)Ljava/util/List;", "(Ljava/io/InputStream;)Ljava/util/List;", "(Lcom/squareup/moshi/JsonReader;)Ljava/util/List;", "K", "V", "", "mapFromJson", "(Ljava/lang/String;)Ljava/util/Map;", "(Lokio/BufferedSource;)Ljava/util/Map;", "(Ljava/io/InputStream;)Ljava/util/Map;", "(Lcom/squareup/moshi/JsonReader;)Ljava/util/Map;", "t", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "()Lcom/squareup/moshi/JsonAdapter;", "Lcom/squareup/moshi/Moshi;", "kotlin.jvm.PlatformType", "b", "Lcom/squareup/moshi/Moshi;", "getMoshiBuild", "()Lcom/squareup/moshi/Moshi;", "moshiBuild", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoshiUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,103:1\n85#1:104\n85#1:105\n85#1:106\n85#1:107\n85#1:108\n*S KotlinDebug\n*F\n+ 1 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n33#1:104\n34#1:105\n36#1:106\n38#1:107\n81#1:108\n*E\n"})
public final class MoshiUtils {
    public static final MoshiUtils a = new MoshiUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Moshi moshiBuild = new Moshi.Builder().build();

    private MoshiUtils() {
    }

    private final <T> JsonAdapter<T> getAdapter(Type type) {
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild.adapter(type);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        return jsonAdapterAdapter;
    }

    @Nullable
    public final <T> T fromJons(@NotNull BufferedSource buffer, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(type, "type");
        return getAdapter(type).fromJson(buffer);
    }

    @Nullable
    public final <T> T fromJson(@NotNull String json, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(type, "type");
        return getAdapter(type).fromJson(json);
    }

    public final Moshi getMoshiBuild() {
        return moshiBuild;
    }

    public final /* synthetic */ <T> List<T> listFromJson(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.reifiedOperationMarker(4, "T");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        List<T> list = (List) fromJson(json, parameterizedTypeNewParameterizedType);
        return list != null ? list : new ArrayList();
    }

    public final /* synthetic */ <K, V> Map<K, V> mapFromJson(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.reifiedOperationMarker(4, "K");
        Intrinsics.reifiedOperationMarker(4, "V");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, Object.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        Map<K, V> map = (Map) fromJson(json, parameterizedTypeNewParameterizedType);
        return map != null ? map : new LinkedHashMap();
    }

    public final /* synthetic */ <T> String toJson(T t) {
        Moshi moshiBuild2 = getMoshiBuild();
        Intrinsics.needClassReification();
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild2.adapter(new TypeToken<T>() { // from class: com.qcwireless.smart.base.utils.MoshiUtils$toJson$$inlined$getAdapter$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        String json = jsonAdapterAdapter.toJson(t);
        return json == null ? "" : json;
    }

    @Nullable
    public final <T> T fromJons(@NotNull InputStream is, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(is, "is");
        Intrinsics.checkNotNullParameter(type, "type");
        return getAdapter(type).fromJson(new Buffer().readFrom(is));
    }

    public final /* synthetic */ <T> T fromJson(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Moshi moshiBuild2 = getMoshiBuild();
        Intrinsics.needClassReification();
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild2.adapter(new TypeToken<T>() { // from class: com.qcwireless.smart.base.utils.MoshiUtils$fromJson$$inlined$getAdapter$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        return jsonAdapterAdapter.fromJson(json);
    }

    public final /* synthetic */ <T> JsonAdapter<T> getAdapter() {
        Moshi moshiBuild2 = getMoshiBuild();
        Intrinsics.needClassReification();
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild2.adapter(new TypeToken<T>() { // from class: com.qcwireless.smart.base.utils.MoshiUtils.getAdapter.1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        return jsonAdapterAdapter;
    }

    @Nullable
    public final <T> T fromJons(@NotNull JsonReader reader, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(type, "type");
        return getAdapter(type).fromJson(reader);
    }

    public final /* synthetic */ <T> List<T> listFromJson(BufferedSource buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.reifiedOperationMarker(4, "T");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        List<T> list = (List) fromJons(buffer, parameterizedTypeNewParameterizedType);
        return list != null ? list : new ArrayList();
    }

    public final /* synthetic */ <T> T fromJson(BufferedSource buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Moshi moshiBuild2 = getMoshiBuild();
        Intrinsics.needClassReification();
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild2.adapter(new TypeToken<T>() { // from class: com.qcwireless.smart.base.utils.MoshiUtils$fromJson$$inlined$getAdapter$2
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        return jsonAdapterAdapter.fromJson(buffer);
    }

    public final /* synthetic */ <K, V> Map<K, V> mapFromJson(BufferedSource buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.reifiedOperationMarker(4, "K");
        Intrinsics.reifiedOperationMarker(4, "V");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, Object.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        Map<K, V> map = (Map) fromJons(buffer, parameterizedTypeNewParameterizedType);
        return map != null ? map : new LinkedHashMap();
    }

    public final /* synthetic */ <T> List<T> listFromJson(InputStream is) {
        Intrinsics.checkNotNullParameter(is, "is");
        Intrinsics.reifiedOperationMarker(4, "T");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        List<T> list = (List) fromJons(is, parameterizedTypeNewParameterizedType);
        return list != null ? list : new ArrayList();
    }

    public final /* synthetic */ <T> T fromJson(InputStream is) {
        Intrinsics.checkNotNullParameter(is, "is");
        Moshi moshiBuild2 = getMoshiBuild();
        Intrinsics.needClassReification();
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild2.adapter(new TypeToken<T>() { // from class: com.qcwireless.smart.base.utils.MoshiUtils$fromJson$$inlined$getAdapter$3
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        return jsonAdapterAdapter.fromJson(new Buffer().readFrom(is));
    }

    public final /* synthetic */ <T> List<T> listFromJson(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.reifiedOperationMarker(4, "T");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        List<T> list = (List) fromJons(reader, parameterizedTypeNewParameterizedType);
        return list != null ? list : new ArrayList();
    }

    public final /* synthetic */ <K, V> Map<K, V> mapFromJson(InputStream is) {
        Intrinsics.checkNotNullParameter(is, "is");
        Intrinsics.reifiedOperationMarker(4, "K");
        Intrinsics.reifiedOperationMarker(4, "V");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, Object.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        Map<K, V> map = (Map) fromJons(is, parameterizedTypeNewParameterizedType);
        return map != null ? map : new LinkedHashMap();
    }

    public final /* synthetic */ <T> T fromJson(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Moshi moshiBuild2 = getMoshiBuild();
        Intrinsics.needClassReification();
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild2.adapter(new TypeToken<T>() { // from class: com.qcwireless.smart.base.utils.MoshiUtils$fromJson$$inlined$getAdapter$4
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        return jsonAdapterAdapter.fromJson(reader);
    }

    public final /* synthetic */ <K, V> Map<K, V> mapFromJson(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.reifiedOperationMarker(4, "K");
        Intrinsics.reifiedOperationMarker(4, "V");
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, Object.class, Object.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
        Map<K, V> map = (Map) fromJons(reader, parameterizedTypeNewParameterizedType);
        return map != null ? map : new LinkedHashMap();
    }
}
