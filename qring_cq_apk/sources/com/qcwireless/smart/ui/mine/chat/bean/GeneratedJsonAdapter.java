package com.qcwireless.smart.ui.mine.chat.bean;

import com.qcwireless.smart.ui.mine.chat.bean.ChatMessageBean;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.internal.Util;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.chat.bean.ChatMessageBeanJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/bean/ChatMessageBeanJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/qcwireless/smart/ui/mine/chat/bean/ChatMessageBean;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "longAdapter", "", "nullableFromUserAdapter", "Lcom/qcwireless/smart/ui/mine/chat/bean/ChatMessageBean$FromUser;", "nullableStringAdapter", "", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<ChatMessageBean> {

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<Long> longAdapter;

    @NotNull
    private final JsonAdapter<ChatMessageBean.FromUser> nullableFromUserAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("id", "type", "going", "sendTime", "toContactId", "content", "client", "hdVersion", "fromUser");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "id");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, SetsKt.emptySet(), "type");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Long> jsonAdapterAdapter3 = moshi.adapter(Long.TYPE, SetsKt.emptySet(), "sendTime");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.longAdapter = jsonAdapterAdapter3;
        JsonAdapter<Integer> jsonAdapterAdapter4 = moshi.adapter(Integer.TYPE, SetsKt.emptySet(), "client");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.intAdapter = jsonAdapterAdapter4;
        JsonAdapter<ChatMessageBean.FromUser> jsonAdapterAdapter5 = moshi.adapter(ChatMessageBean.FromUser.class, SetsKt.emptySet(), "fromUser");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "adapter(...)");
        this.nullableFromUserAdapter = jsonAdapterAdapter5;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(37);
        sb.append("GeneratedJsonAdapter(");
        sb.append("ChatMessageBean");
        sb.append(')');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public ChatMessageBean fromJson(@NotNull JsonReader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String strFromJson = null;
        String going = null;
        Long lFromJson = null;
        String strFromJson2 = null;
        String content = null;
        Integer numFromJson = null;
        String strFromJson3 = null;
        ChatMessageBean.FromUser fromUserFromJson = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        String type = null;
        while (reader.hasNext()) {
            ChatMessageBean.FromUser fromUser = fromUserFromJson;
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    strFromJson = this.nullableStringAdapter.fromJson(reader);
                    z = true;
                    break;
                case 1:
                    type = this.stringAdapter.fromJson(reader);
                    if (type == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("type", "type", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    break;
                case 2:
                    going = this.stringAdapter.fromJson(reader);
                    if (going == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("going", "going", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    break;
                case 3:
                    lFromJson = this.longAdapter.fromJson(reader);
                    if (lFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("sendTime", "sendTime", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    break;
                case 4:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    z2 = true;
                    break;
                case 5:
                    content = this.stringAdapter.fromJson(reader);
                    if (content == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("content", "content", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    break;
                case 6:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("client", "client", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    break;
                case 7:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    z3 = true;
                    break;
                case 8:
                    fromUserFromJson = this.nullableFromUserAdapter.fromJson(reader);
                    z4 = true;
                    continue;
            }
            fromUserFromJson = fromUser;
        }
        ChatMessageBean.FromUser fromUser2 = fromUserFromJson;
        reader.endObject();
        ChatMessageBean chatMessageBean = new ChatMessageBean();
        if (z) {
            chatMessageBean.setId(strFromJson);
        }
        if (type == null) {
            type = chatMessageBean.getType();
        }
        chatMessageBean.setType(type);
        if (going == null) {
            going = chatMessageBean.getGoing();
        }
        chatMessageBean.setGoing(going);
        chatMessageBean.setSendTime(lFromJson != null ? lFromJson.longValue() : chatMessageBean.getSendTime());
        if (z2) {
            chatMessageBean.setToContactId(strFromJson2);
        }
        if (content == null) {
            content = chatMessageBean.getContent();
        }
        chatMessageBean.setContent(content);
        chatMessageBean.setClient(numFromJson != null ? numFromJson.intValue() : chatMessageBean.getClient());
        if (z3) {
            chatMessageBean.setHdVersion(strFromJson3);
        }
        if (z4) {
            chatMessageBean.setFromUser(fromUser2);
        }
        return chatMessageBean;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable ChatMessageBean value_) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("id");
        this.nullableStringAdapter.toJson(writer, value_.getId());
        writer.name("type");
        this.stringAdapter.toJson(writer, value_.getType());
        writer.name("going");
        this.stringAdapter.toJson(writer, value_.getGoing());
        writer.name("sendTime");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getSendTime()));
        writer.name("toContactId");
        this.nullableStringAdapter.toJson(writer, value_.getToContactId());
        writer.name("content");
        this.stringAdapter.toJson(writer, value_.getContent());
        writer.name("client");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getClient()));
        writer.name("hdVersion");
        this.nullableStringAdapter.toJson(writer, value_.getHdVersion());
        writer.name("fromUser");
        this.nullableFromUserAdapter.toJson(writer, value_.getFromUser());
        writer.endObject();
    }
}
