package com.qcwireless.smart.ui.friends.model;

import com.google.android.gms.common.Scopes;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0015J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J³\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0005HÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010&R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001d\"\u0004\b0\u0010&R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0017¨\u0006H"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "", Scopes.EMAIL, "", "likeNumber", "", "step", "uid", "like", "ranking", "avatar", "nickname", "bgUrl", "date", "", "calories", "distance", "heartRate", "bloodOxygen", "sleep", "lunchSleep", "(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIIILjava/lang/String;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getBgUrl", "setBgUrl", "getBloodOxygen", "()I", "getCalories", "getDate", "()J", "getDistance", "getEmail", "getHeartRate", "getLike", "setLike", "(I)V", "getLikeNumber", "setLikeNumber", "getLunchSleep", "getNickname", "setNickname", "getRanking", "setRanking", "getSleep", "getStep", "setStep", "getUid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FriendStepModel {

    @Nullable
    private String avatar;

    @Nullable
    private String bgUrl;
    private final int bloodOxygen;
    private final int calories;
    private final long date;
    private final int distance;

    @NotNull
    private final String email;
    private final int heartRate;
    private int like;
    private int likeNumber;

    @Nullable
    private final String lunchSleep;

    @Nullable
    private String nickname;
    private int ranking;

    @Nullable
    private final String sleep;
    private int step;

    @NotNull
    private final String uid;

    public FriendStepModel(@NotNull String email, int i, int i2, @NotNull String uid, int i3, int i4, @Nullable String str, @Nullable String str2, @Nullable String str3, long j, int i5, int i6, int i7, int i8, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.email = email;
        this.likeNumber = i;
        this.step = i2;
        this.uid = uid;
        this.like = i3;
        this.ranking = i4;
        this.avatar = str;
        this.nickname = str2;
        this.bgUrl = str3;
        this.date = j;
        this.calories = i5;
        this.distance = i6;
        this.heartRate = i7;
        this.bloodOxygen = i8;
        this.sleep = str4;
        this.lunchSleep = str5;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getCalories() {
        return this.calories;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getHeartRate() {
        return this.heartRate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getBloodOxygen() {
        return this.bloodOxygen;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSleep() {
        return this.sleep;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLunchSleep() {
        return this.lunchSleep;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLikeNumber() {
        return this.likeNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLike() {
        return this.like;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRanking() {
        return this.ranking;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBgUrl() {
        return this.bgUrl;
    }

    @NotNull
    public final FriendStepModel copy(@NotNull String email, int likeNumber, int step, @NotNull String uid, int like, int ranking, @Nullable String avatar, @Nullable String nickname, @Nullable String bgUrl, long date, int calories, int distance, int heartRate, int bloodOxygen, @Nullable String sleep, @Nullable String lunchSleep) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new FriendStepModel(email, likeNumber, step, uid, like, ranking, avatar, nickname, bgUrl, date, calories, distance, heartRate, bloodOxygen, sleep, lunchSleep);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FriendStepModel)) {
            return false;
        }
        FriendStepModel friendStepModel = (FriendStepModel) other;
        return Intrinsics.areEqual(this.email, friendStepModel.email) && this.likeNumber == friendStepModel.likeNumber && this.step == friendStepModel.step && Intrinsics.areEqual(this.uid, friendStepModel.uid) && this.like == friendStepModel.like && this.ranking == friendStepModel.ranking && Intrinsics.areEqual(this.avatar, friendStepModel.avatar) && Intrinsics.areEqual(this.nickname, friendStepModel.nickname) && Intrinsics.areEqual(this.bgUrl, friendStepModel.bgUrl) && this.date == friendStepModel.date && this.calories == friendStepModel.calories && this.distance == friendStepModel.distance && this.heartRate == friendStepModel.heartRate && this.bloodOxygen == friendStepModel.bloodOxygen && Intrinsics.areEqual(this.sleep, friendStepModel.sleep) && Intrinsics.areEqual(this.lunchSleep, friendStepModel.lunchSleep);
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final String getBgUrl() {
        return this.bgUrl;
    }

    public final int getBloodOxygen() {
        return this.bloodOxygen;
    }

    public final int getCalories() {
        return this.calories;
    }

    public final long getDate() {
        return this.date;
    }

    public final int getDistance() {
        return this.distance;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public final int getHeartRate() {
        return this.heartRate;
    }

    public final int getLike() {
        return this.like;
    }

    public final int getLikeNumber() {
        return this.likeNumber;
    }

    @Nullable
    public final String getLunchSleep() {
        return this.lunchSleep;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    public final int getRanking() {
        return this.ranking;
    }

    @Nullable
    public final String getSleep() {
        return this.sleep;
    }

    public final int getStep() {
        return this.step;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.email.hashCode() * 31) + Integer.hashCode(this.likeNumber)) * 31) + Integer.hashCode(this.step)) * 31) + this.uid.hashCode()) * 31) + Integer.hashCode(this.like)) * 31) + Integer.hashCode(this.ranking)) * 31;
        String str = this.avatar;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nickname;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bgUrl;
        int iHashCode4 = (((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Long.hashCode(this.date)) * 31) + Integer.hashCode(this.calories)) * 31) + Integer.hashCode(this.distance)) * 31) + Integer.hashCode(this.heartRate)) * 31) + Integer.hashCode(this.bloodOxygen)) * 31;
        String str4 = this.sleep;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lunchSleep;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setAvatar(@Nullable String str) {
        this.avatar = str;
    }

    public final void setBgUrl(@Nullable String str) {
        this.bgUrl = str;
    }

    public final void setLike(int i) {
        this.like = i;
    }

    public final void setLikeNumber(int i) {
        this.likeNumber = i;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }

    public final void setRanking(int i) {
        this.ranking = i;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    @NotNull
    public String toString() {
        return "FriendStepModel(email=" + this.email + ", likeNumber=" + this.likeNumber + ", step=" + this.step + ", uid=" + this.uid + ", like=" + this.like + ", ranking=" + this.ranking + ", avatar=" + this.avatar + ", nickname=" + this.nickname + ", bgUrl=" + this.bgUrl + ", date=" + this.date + ", calories=" + this.calories + ", distance=" + this.distance + ", heartRate=" + this.heartRate + ", bloodOxygen=" + this.bloodOxygen + ", sleep=" + this.sleep + ", lunchSleep=" + this.lunchSleep + ")";
    }

    public /* synthetic */ FriendStepModel(String str, int i, int i2, String str2, int i3, int i4, String str3, String str4, String str5, long j, int i5, int i6, int i7, int i8, String str6, String str7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, str2, (i9 & 16) != 0 ? 0 : i3, (i9 & 32) != 0 ? 0 : i4, (i9 & 64) != 0 ? null : str3, (i9 & 128) != 0 ? null : str4, (i9 & 256) != 0 ? null : str5, (i9 & 512) != 0 ? 0L : j, (i9 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? 0 : i5, (i9 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? 0 : i6, (i9 & 4096) != 0 ? 0 : i7, (i9 & 8192) != 0 ? 0 : i8, str6, str7);
    }
}
