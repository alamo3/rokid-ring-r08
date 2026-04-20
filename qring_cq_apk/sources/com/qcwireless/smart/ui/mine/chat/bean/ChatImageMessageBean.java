package com.qcwireless.smart.ui.mine.chat.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR\"\u0010#\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\b\"\u0004\b.\u0010\nR$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/bean/ChatImageMessageBean;", "", "<init>", "()V", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "b", "getType", "setType", "type", "c", "getGoing", "setGoing", "going", "", "d", "J", "getSendTime", "()J", "setSendTime", "(J)V", "sendTime", "e", "getToContactId", "setToContactId", "toContactId", "f", "getContent", "setContent", "content", "", "g", "I", "getClient", "()I", "setClient", "(I)V", "client", "h", "getHdVersion", "setHdVersion", "hdVersion", "Lcom/qcwireless/smart/ui/mine/chat/bean/ChatImageMessageBean$FromUser;", "i", "Lcom/qcwireless/smart/ui/mine/chat/bean/ChatImageMessageBean$FromUser;", "getFromUser", "()Lcom/qcwireless/smart/ui/mine/chat/bean/ChatImageMessageBean$FromUser;", "setFromUser", "(Lcom/qcwireless/smart/ui/mine/chat/bean/ChatImageMessageBean$FromUser;)V", "fromUser", "FromUser", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChatImageMessageBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String id;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long sendTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String toContactId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String hdVersion;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public FromUser fromUser;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String type = "image";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String going = "going";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String content = "";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int client = 1;

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/bean/ChatImageMessageBean$FromUser;", "", "<init>", "()V", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "b", "getDisplayName", "setDisplayName", "displayName", "c", "getAvatar", "setAvatar", "avatar", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FromUser {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String displayName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String avatar;

        @Nullable
        public final String getAvatar() {
            return this.avatar;
        }

        @Nullable
        public final String getDisplayName() {
            return this.displayName;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        public final void setAvatar(@Nullable String str) {
            this.avatar = str;
        }

        public final void setDisplayName(@Nullable String str) {
            this.displayName = str;
        }

        public final void setId(@Nullable String str) {
            this.id = str;
        }
    }

    public final int getClient() {
        return this.client;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final FromUser getFromUser() {
        return this.fromUser;
    }

    @NotNull
    public final String getGoing() {
        return this.going;
    }

    @Nullable
    public final String getHdVersion() {
        return this.hdVersion;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final long getSendTime() {
        return this.sendTime;
    }

    @Nullable
    public final String getToContactId() {
        return this.toContactId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setClient(int i) {
        this.client = i;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setFromUser(@Nullable FromUser fromUser) {
        this.fromUser = fromUser;
    }

    public final void setGoing(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.going = str;
    }

    public final void setHdVersion(@Nullable String str) {
        this.hdVersion = str;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setSendTime(long j) {
        this.sendTime = j;
    }

    public final void setToContactId(@Nullable String str) {
        this.toContactId = str;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
