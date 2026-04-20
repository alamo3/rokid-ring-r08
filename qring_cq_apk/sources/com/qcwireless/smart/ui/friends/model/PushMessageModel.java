package com.qcwireless.smart.ui.friends.model;

import com.google.android.gms.common.Scopes;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/PushMessageModel;", "", Scopes.EMAIL, "", "nick", "type", "", "uid", "", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getEmail", "()Ljava/lang/String;", "getNick", "getType", "()I", "getUid", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PushMessageModel {

    @NotNull
    private final String email;

    @Nullable
    private final String nick;
    private final int type;
    private final long uid;

    public PushMessageModel(@NotNull String email, @Nullable String str, int i, long j) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.email = email;
        this.nick = str;
        this.type = i;
        this.uid = j;
    }

    public static /* synthetic */ PushMessageModel copy$default(PushMessageModel pushMessageModel, String str, String str2, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pushMessageModel.email;
        }
        if ((i2 & 2) != 0) {
            str2 = pushMessageModel.nick;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = pushMessageModel.type;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            j = pushMessageModel.uid;
        }
        return pushMessageModel.copy(str, str3, i3, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNick() {
        return this.nick;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final PushMessageModel copy(@NotNull String email, @Nullable String nick, int type, long uid) {
        Intrinsics.checkNotNullParameter(email, "email");
        return new PushMessageModel(email, nick, type, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushMessageModel)) {
            return false;
        }
        PushMessageModel pushMessageModel = (PushMessageModel) other;
        return Intrinsics.areEqual(this.email, pushMessageModel.email) && Intrinsics.areEqual(this.nick, pushMessageModel.nick) && this.type == pushMessageModel.type && this.uid == pushMessageModel.uid;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getNick() {
        return this.nick;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = this.email.hashCode() * 31;
        String str = this.nick;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.uid);
    }

    @NotNull
    public String toString() {
        return "PushMessageModel(email=" + this.email + ", nick=" + this.nick + ", type=" + this.type + ", uid=" + this.uid + ")";
    }

    public /* synthetic */ PushMessageModel(String str, String str2, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, i, j);
    }
}
