package com.qcwireless.smart.ui.friends.model;

import com.google.android.gms.common.Scopes;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.model.LoverSpaceModelJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModelJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "constructorRef", "Ljava/lang/reflect/Constructor;", "intAdapter", "", "longAdapter", "", "nullableStringAdapter", "", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoverSpaceModelJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoverSpaceModelJsonAdapter.kt\ncom/qcwireless/smart/ui/friends/model/LoverSpaceModelJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<LoverSpaceModel> {

    @Nullable
    private volatile Constructor<LoverSpaceModel> constructorRef;

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<Long> longAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("nick", Scopes.EMAIL, "mineName", "togetherDate", "uid", "uniqueId", "certificateNum");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "nick");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterAdapter;
        JsonAdapter<Long> jsonAdapterAdapter2 = moshi.adapter(Long.TYPE, SetsKt.emptySet(), "togetherDate");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.longAdapter = jsonAdapterAdapter2;
        JsonAdapter<String> jsonAdapterAdapter3 = moshi.adapter(String.class, SetsKt.emptySet(), "uid");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter3;
        JsonAdapter<Integer> jsonAdapterAdapter4 = moshi.adapter(Integer.TYPE, SetsKt.emptySet(), "certificateNum");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.intAdapter = jsonAdapterAdapter4;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(37);
        sb.append("GeneratedJsonAdapter(");
        sb.append("LoverSpaceModel");
        sb.append(')');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public LoverSpaceModel fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String strFromJson = null;
        int i = -1;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Long lFromJson = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Integer numFromJson = null;
        while (reader.hasNext()) {
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    strFromJson = this.nullableStringAdapter.fromJson(reader);
                    i &= -2;
                    break;
                case 1:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    i &= -3;
                    break;
                case 2:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    i &= -5;
                    break;
                case 3:
                    lFromJson = this.longAdapter.fromJson(reader);
                    if (lFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("togetherDate", "togetherDate", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    break;
                    break;
                case 4:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("uid", "uid", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    break;
                    break;
                case 5:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("uniqueId", "uniqueId", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    break;
                    break;
                case 6:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("certificateNum", "certificateNum", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    break;
                    break;
            }
        }
        reader.endObject();
        if (i == -8) {
            if (lFromJson == null) {
                JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("togetherDate", "togetherDate", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty;
            }
            long jLongValue = lFromJson.longValue();
            if (strFromJson4 == null) {
                JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("uid", "uid", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty2;
            }
            if (strFromJson5 == null) {
                JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("uniqueId", "uniqueId", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty3;
            }
            if (numFromJson != null) {
                return new LoverSpaceModel(strFromJson, strFromJson2, strFromJson3, jLongValue, strFromJson4, strFromJson5, numFromJson.intValue());
            }
            JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("certificateNum", "certificateNum", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty4;
        }
        Constructor<LoverSpaceModel> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            str = "togetherDate";
            declaredConstructor = LoverSpaceModel.class.getDeclaredConstructor(String.class, String.class, String.class, cls, String.class, String.class, cls2, cls2, Util.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        } else {
            str = "togetherDate";
        }
        Constructor<LoverSpaceModel> constructor = declaredConstructor;
        if (lFromJson == null) {
            String str2 = str;
            JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty(str2, str2, reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty5;
        }
        if (strFromJson4 == null) {
            JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("uid", "uid", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty6;
        }
        if (strFromJson5 == null) {
            JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("uniqueId", "uniqueId", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty7;
        }
        if (numFromJson == null) {
            JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty("certificateNum", "certificateNum", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty8;
        }
        LoverSpaceModel loverSpaceModelNewInstance = constructor.newInstance(strFromJson, strFromJson2, strFromJson3, lFromJson, strFromJson4, strFromJson5, numFromJson, Integer.valueOf(i), null);
        Intrinsics.checkNotNullExpressionValue(loverSpaceModelNewInstance, "newInstance(...)");
        return loverSpaceModelNewInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable LoverSpaceModel value_) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("nick");
        this.nullableStringAdapter.toJson(writer, value_.getNick());
        writer.name(Scopes.EMAIL);
        this.nullableStringAdapter.toJson(writer, value_.getEmail());
        writer.name("mineName");
        this.nullableStringAdapter.toJson(writer, value_.getMineName());
        writer.name("togetherDate");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getTogetherDate()));
        writer.name("uid");
        this.stringAdapter.toJson(writer, value_.getUid());
        writer.name("uniqueId");
        this.stringAdapter.toJson(writer, value_.getUniqueId());
        writer.name("certificateNum");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getCertificateNum()));
        writer.endObject();
    }
}
