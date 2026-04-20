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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JU\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006&"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "", "nick", "", Scopes.EMAIL, "mineName", "togetherDate", "", "uid", "uniqueId", "certificateNum", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;I)V", "getCertificateNum", "()I", "setCertificateNum", "(I)V", "getEmail", "()Ljava/lang/String;", "getMineName", "getNick", "getTogetherDate", "()J", "getUid", "getUniqueId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoverSpaceModel {
    private int certificateNum;

    @Nullable
    private final String email;

    @Nullable
    private final String mineName;

    @Nullable
    private final String nick;
    private final long togetherDate;

    @NotNull
    private final String uid;

    @NotNull
    private final String uniqueId;

    public LoverSpaceModel(@Nullable String str, @Nullable String str2, @Nullable String str3, long j, @NotNull String uid, @NotNull String uniqueId, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.nick = str;
        this.email = str2;
        this.mineName = str3;
        this.togetherDate = j;
        this.uid = uid;
        this.uniqueId = uniqueId;
        this.certificateNum = i;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNick() {
        return this.nick;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMineName() {
        return this.mineName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTogetherDate() {
        return this.togetherDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCertificateNum() {
        return this.certificateNum;
    }

    @NotNull
    public final LoverSpaceModel copy(@Nullable String nick, @Nullable String email, @Nullable String mineName, long togetherDate, @NotNull String uid, @NotNull String uniqueId, int certificateNum) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return new LoverSpaceModel(nick, email, mineName, togetherDate, uid, uniqueId, certificateNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoverSpaceModel)) {
            return false;
        }
        LoverSpaceModel loverSpaceModel = (LoverSpaceModel) other;
        return Intrinsics.areEqual(this.nick, loverSpaceModel.nick) && Intrinsics.areEqual(this.email, loverSpaceModel.email) && Intrinsics.areEqual(this.mineName, loverSpaceModel.mineName) && this.togetherDate == loverSpaceModel.togetherDate && Intrinsics.areEqual(this.uid, loverSpaceModel.uid) && Intrinsics.areEqual(this.uniqueId, loverSpaceModel.uniqueId) && this.certificateNum == loverSpaceModel.certificateNum;
    }

    public final int getCertificateNum() {
        return this.certificateNum;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getMineName() {
        return this.mineName;
    }

    @Nullable
    public final String getNick() {
        return this.nick;
    }

    public final long getTogetherDate() {
        return this.togetherDate;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        String str = this.nick;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.email;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mineName;
        return ((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.togetherDate)) * 31) + this.uid.hashCode()) * 31) + this.uniqueId.hashCode()) * 31) + Integer.hashCode(this.certificateNum);
    }

    public final void setCertificateNum(int i) {
        this.certificateNum = i;
    }

    @NotNull
    public String toString() {
        return "LoverSpaceModel(nick=" + this.nick + ", email=" + this.email + ", mineName=" + this.mineName + ", togetherDate=" + this.togetherDate + ", uid=" + this.uid + ", uniqueId=" + this.uniqueId + ", certificateNum=" + this.certificateNum + ")";
    }

    public /* synthetic */ LoverSpaceModel(String str, String str2, String str3, long j, String str4, String str5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, j, str4, str5, i);
    }
}
