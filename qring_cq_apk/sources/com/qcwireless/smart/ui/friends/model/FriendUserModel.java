package com.qcwireless.smart.ui.friends.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J[\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;", "", "birthday", "", "gender", "", "height", "", "nickname", "portraitUrl", "uid", "", "bgUrl", "weight", "(Ljava/lang/String;IDLjava/lang/String;Ljava/lang/String;JLjava/lang/String;D)V", "getBgUrl", "()Ljava/lang/String;", "getBirthday", "getGender", "()I", "getHeight", "()D", "getNickname", "getPortraitUrl", "getUid", "()J", "getWeight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FriendUserModel {

    @Nullable
    private final String bgUrl;

    @NotNull
    private final String birthday;
    private final int gender;
    private final double height;

    @NotNull
    private final String nickname;

    @NotNull
    private final String portraitUrl;
    private final long uid;
    private final double weight;

    public FriendUserModel(@NotNull String birthday, int i, double d, @NotNull String nickname, @NotNull String portraitUrl, long j, @Nullable String str, double d2) {
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(portraitUrl, "portraitUrl");
        this.birthday = birthday;
        this.gender = i;
        this.height = d;
        this.nickname = nickname;
        this.portraitUrl = portraitUrl;
        this.uid = j;
        this.bgUrl = str;
        this.weight = d2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getUid() {
        return this.uid;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBgUrl() {
        return this.bgUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getWeight() {
        return this.weight;
    }

    @NotNull
    public final FriendUserModel copy(@NotNull String birthday, int gender, double height, @NotNull String nickname, @NotNull String portraitUrl, long uid, @Nullable String bgUrl, double weight) {
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(portraitUrl, "portraitUrl");
        return new FriendUserModel(birthday, gender, height, nickname, portraitUrl, uid, bgUrl, weight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FriendUserModel)) {
            return false;
        }
        FriendUserModel friendUserModel = (FriendUserModel) other;
        return Intrinsics.areEqual(this.birthday, friendUserModel.birthday) && this.gender == friendUserModel.gender && Double.compare(this.height, friendUserModel.height) == 0 && Intrinsics.areEqual(this.nickname, friendUserModel.nickname) && Intrinsics.areEqual(this.portraitUrl, friendUserModel.portraitUrl) && this.uid == friendUserModel.uid && Intrinsics.areEqual(this.bgUrl, friendUserModel.bgUrl) && Double.compare(this.weight, friendUserModel.weight) == 0;
    }

    @Nullable
    public final String getBgUrl() {
        return this.bgUrl;
    }

    @NotNull
    public final String getBirthday() {
        return this.birthday;
    }

    public final int getGender() {
        return this.gender;
    }

    public final double getHeight() {
        return this.height;
    }

    @NotNull
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    public final long getUid() {
        return this.uid;
    }

    public final double getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.birthday.hashCode() * 31) + Integer.hashCode(this.gender)) * 31) + Double.hashCode(this.height)) * 31) + this.nickname.hashCode()) * 31) + this.portraitUrl.hashCode()) * 31) + Long.hashCode(this.uid)) * 31;
        String str = this.bgUrl;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Double.hashCode(this.weight);
    }

    @NotNull
    public String toString() {
        return "FriendUserModel(birthday=" + this.birthday + ", gender=" + this.gender + ", height=" + this.height + ", nickname=" + this.nickname + ", portraitUrl=" + this.portraitUrl + ", uid=" + this.uid + ", bgUrl=" + this.bgUrl + ", weight=" + this.weight + ")";
    }

    public /* synthetic */ FriendUserModel(String str, int i, double d, String str2, String str3, long j, String str4, double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, d, str2, str3, j, (i2 & 64) != 0 ? "" : str4, d2);
    }
}
