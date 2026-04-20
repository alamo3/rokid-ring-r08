package com.qcwireless.smart.ui.base.bean.response.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J}\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0007HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010!¨\u0006A"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/response/mine/UserProfileResp;", "", "uid", "", "nickname", "", "gender", "", "birthday", "portraitUrl", "height", "", "weight", "sbpFrom", "dbpFrom", "sbpTo", "dbpTo", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;FFIIII)V", "getBirthday", "()Ljava/lang/String;", "setBirthday", "(Ljava/lang/String;)V", "getDbpFrom", "()I", "setDbpFrom", "(I)V", "getDbpTo", "setDbpTo", "getGender", "setGender", "getHeight", "()F", "setHeight", "(F)V", "getNickname", "setNickname", "getPortraitUrl", "setPortraitUrl", "getSbpFrom", "setSbpFrom", "getSbpTo", "setSbpTo", "getUid", "()J", "setUid", "(J)V", "getWeight", "setWeight", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UserProfileResp {

    @Nullable
    private String birthday;
    private int dbpFrom;
    private int dbpTo;
    private int gender;
    private float height;

    @Nullable
    private String nickname;

    @Nullable
    private String portraitUrl;
    private int sbpFrom;
    private int sbpTo;
    private long uid;
    private float weight;

    public UserProfileResp(long j, @Nullable String str, int i, @Nullable String str2, @Nullable String str3, float f, float f2, int i2, int i3, int i4, int i5) {
        this.uid = j;
        this.nickname = str;
        this.gender = i;
        this.birthday = str2;
        this.portraitUrl = str3;
        this.height = f;
        this.weight = f2;
        this.sbpFrom = i2;
        this.dbpFrom = i3;
        this.sbpTo = i4;
        this.dbpTo = i5;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSbpTo() {
        return this.sbpTo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getDbpTo() {
        return this.dbpTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGender() {
        return this.gender;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSbpFrom() {
        return this.sbpFrom;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getDbpFrom() {
        return this.dbpFrom;
    }

    @NotNull
    public final UserProfileResp copy(long uid, @Nullable String nickname, int gender, @Nullable String birthday, @Nullable String portraitUrl, float height, float weight, int sbpFrom, int dbpFrom, int sbpTo, int dbpTo) {
        return new UserProfileResp(uid, nickname, gender, birthday, portraitUrl, height, weight, sbpFrom, dbpFrom, sbpTo, dbpTo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfileResp)) {
            return false;
        }
        UserProfileResp userProfileResp = (UserProfileResp) other;
        return this.uid == userProfileResp.uid && Intrinsics.areEqual(this.nickname, userProfileResp.nickname) && this.gender == userProfileResp.gender && Intrinsics.areEqual(this.birthday, userProfileResp.birthday) && Intrinsics.areEqual(this.portraitUrl, userProfileResp.portraitUrl) && Float.compare(this.height, userProfileResp.height) == 0 && Float.compare(this.weight, userProfileResp.weight) == 0 && this.sbpFrom == userProfileResp.sbpFrom && this.dbpFrom == userProfileResp.dbpFrom && this.sbpTo == userProfileResp.sbpTo && this.dbpTo == userProfileResp.dbpTo;
    }

    @Nullable
    public final String getBirthday() {
        return this.birthday;
    }

    public final int getDbpFrom() {
        return this.dbpFrom;
    }

    public final int getDbpTo() {
        return this.dbpTo;
    }

    public final int getGender() {
        return this.gender;
    }

    public final float getHeight() {
        return this.height;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    public final int getSbpFrom() {
        return this.sbpFrom;
    }

    public final int getSbpTo() {
        return this.sbpTo;
    }

    public final long getUid() {
        return this.uid;
    }

    public final float getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.uid) * 31;
        String str = this.nickname;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.gender)) * 31;
        String str2 = this.birthday;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.portraitUrl;
        return ((((((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.weight)) * 31) + Integer.hashCode(this.sbpFrom)) * 31) + Integer.hashCode(this.dbpFrom)) * 31) + Integer.hashCode(this.sbpTo)) * 31) + Integer.hashCode(this.dbpTo);
    }

    public final void setBirthday(@Nullable String str) {
        this.birthday = str;
    }

    public final void setDbpFrom(int i) {
        this.dbpFrom = i;
    }

    public final void setDbpTo(int i) {
        this.dbpTo = i;
    }

    public final void setGender(int i) {
        this.gender = i;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }

    public final void setPortraitUrl(@Nullable String str) {
        this.portraitUrl = str;
    }

    public final void setSbpFrom(int i) {
        this.sbpFrom = i;
    }

    public final void setSbpTo(int i) {
        this.sbpTo = i;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final void setWeight(float f) {
        this.weight = f;
    }

    @NotNull
    public String toString() {
        return "UserProfileResp(uid=" + this.uid + ", nickname=" + this.nickname + ", gender=" + this.gender + ", birthday=" + this.birthday + ", portraitUrl=" + this.portraitUrl + ", height=" + this.height + ", weight=" + this.weight + ", sbpFrom=" + this.sbpFrom + ", dbpFrom=" + this.dbpFrom + ", sbpTo=" + this.sbpTo + ", dbpTo=" + this.dbpTo + ")";
    }

    public /* synthetic */ UserProfileResp(long j, String str, int i, String str2, String str3, float f, float f2, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i6 & 2) != 0 ? "" : str, i, (i6 & 8) != 0 ? "1995-01" : str2, (i6 & 16) != 0 ? "" : str3, f, f2, i2, i3, i4, i5);
    }
}
