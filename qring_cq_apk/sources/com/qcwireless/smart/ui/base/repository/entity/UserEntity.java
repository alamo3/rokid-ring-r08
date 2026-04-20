package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.google.android.gms.common.Scopes;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"uid"}, tableName = "user")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\bJ\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 Z2\u00020\u0001:\u0001ZB\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\n\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0002\u0010\u0017J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\bHÆ\u0003J\t\u0010E\u001a\u00020\nHÆ\u0003J\t\u0010F\u001a\u00020\nHÆ\u0003J\t\u0010G\u001a\u00020\nHÆ\u0003J\t\u0010H\u001a\u00020\nHÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\bHÆ\u0003J\t\u0010N\u001a\u00020\nHÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\nHÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J³\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\bHÆ\u0001J\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010W\u001a\u00020\bJ\t\u0010X\u001a\u00020\bHÖ\u0001J\t\u0010Y\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u001e\u0010\u0014\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R\u001e\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001e\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\u001e\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R\u001e\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001e\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010#R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010%\"\u0004\b?\u0010'R\u001e\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010!\"\u0004\bA\u0010#¨\u0006["}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "", "title", "", Scopes.EMAIL, "", "nickName", "gender", "", "weight", "", "weightLbs", "height", "birthday", "avatarUrl", "localAvatarUrl", "goalSteps", "goalCalorie", "goalDistance", "goalSportTime", "goalSleepTime", "registerDate", "update", "(JLjava/lang/String;Ljava/lang/String;IFIFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IFFFFLjava/lang/String;I)V", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getBirthday", "setBirthday", "getEmail", "setEmail", "getGender", "()I", "setGender", "(I)V", "getGoalCalorie", "()F", "setGoalCalorie", "(F)V", "getGoalDistance", "setGoalDistance", "getGoalSleepTime", "setGoalSleepTime", "getGoalSportTime", "setGoalSportTime", "getGoalSteps", "setGoalSteps", "getHeight", "setHeight", "getLocalAvatarUrl", "setLocalAvatarUrl", "getNickName", "setNickName", "getRegisterDate", "setRegisterDate", "getTitle", "()J", "setTitle", "(J)V", "getUpdate", "setUpdate", "getWeight", "setWeight", "getWeightLbs", "setWeightLbs", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getAge", "hashCode", "toString", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UserEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @ColumnInfo(name = "avatar_url")
    @NotNull
    private String avatarUrl;

    @ColumnInfo(name = "birthday")
    @NotNull
    private String birthday;

    @ColumnInfo(name = Scopes.EMAIL)
    @NotNull
    private String email;

    @ColumnInfo(name = "gender")
    private int gender;

    @ColumnInfo(name = "goal_calorie")
    private float goalCalorie;

    @ColumnInfo(name = "goal_distance")
    private float goalDistance;

    @ColumnInfo(name = "goal_sleep_time")
    private float goalSleepTime;

    @ColumnInfo(name = "goal_sport_time")
    private float goalSportTime;

    @ColumnInfo(name = "goal_steps")
    private int goalSteps;

    @ColumnInfo(name = "height")
    private float height;

    @ColumnInfo(name = "local_avatar_url")
    @NotNull
    private String localAvatarUrl;

    @ColumnInfo(name = "nick")
    @NotNull
    private String nickName;

    @ColumnInfo(name = "register_date")
    @NotNull
    private String registerDate;

    @ColumnInfo(name = "uid")
    private long title;

    @ColumnInfo(name = "update")
    private int update;

    @ColumnInfo(name = "weight")
    private float weight;

    @ColumnInfo(name = "weight_lbs")
    private int weightLbs;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity$Companion;", "", "()V", "getDefaultUserEntity", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getEmailPreName", "", Scopes.EMAIL, "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UserEntity getDefaultUserEntity() {
            long uid = UserConfig.INSTANCE.getInstance().getUid();
            String y_m_d = new DateUtil().getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            return new UserEntity(uid, "", "", 1, 60.0f, 120, 175.0f, "1995-01", "", "", 10000, 200.0f, 5.0f, 1.5f, 8.0f, y_m_d, 0);
        }

        @NotNull
        public final String getEmailPreName(@Nullable String email) {
            return (email == null || email.length() == 0) ? "" : StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null);
        }

        private Companion() {
        }
    }

    public UserEntity(long j, @NotNull String email, @NotNull String nickName, int i, float f, int i2, float f2, @NotNull String birthday, @NotNull String avatarUrl, @NotNull String localAvatarUrl, int i3, float f3, float f4, float f5, float f6, @NotNull String registerDate, int i4) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(localAvatarUrl, "localAvatarUrl");
        Intrinsics.checkNotNullParameter(registerDate, "registerDate");
        this.title = j;
        this.email = email;
        this.nickName = nickName;
        this.gender = i;
        this.weight = f;
        this.weightLbs = i2;
        this.height = f2;
        this.birthday = birthday;
        this.avatarUrl = avatarUrl;
        this.localAvatarUrl = localAvatarUrl;
        this.goalSteps = i3;
        this.goalCalorie = f3;
        this.goalDistance = f4;
        this.goalSportTime = f5;
        this.goalSleepTime = f6;
        this.registerDate = registerDate;
        this.update = i4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLocalAvatarUrl() {
        return this.localAvatarUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getGoalSteps() {
        return this.goalSteps;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getGoalCalorie() {
        return this.goalCalorie;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getGoalDistance() {
        return this.goalDistance;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getGoalSportTime() {
        return this.goalSportTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final float getGoalSleepTime() {
        return this.goalSleepTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRegisterDate() {
        return this.registerDate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getUpdate() {
        return this.update;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWeightLbs() {
        return this.weightLbs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @NotNull
    public final UserEntity copy(long title, @NotNull String email, @NotNull String nickName, int gender, float weight, int weightLbs, float height, @NotNull String birthday, @NotNull String avatarUrl, @NotNull String localAvatarUrl, int goalSteps, float goalCalorie, float goalDistance, float goalSportTime, float goalSleepTime, @NotNull String registerDate, int update) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(localAvatarUrl, "localAvatarUrl");
        Intrinsics.checkNotNullParameter(registerDate, "registerDate");
        return new UserEntity(title, email, nickName, gender, weight, weightLbs, height, birthday, avatarUrl, localAvatarUrl, goalSteps, goalCalorie, goalDistance, goalSportTime, goalSleepTime, registerDate, update);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserEntity)) {
            return false;
        }
        UserEntity userEntity = (UserEntity) other;
        return this.title == userEntity.title && Intrinsics.areEqual(this.email, userEntity.email) && Intrinsics.areEqual(this.nickName, userEntity.nickName) && this.gender == userEntity.gender && Float.compare(this.weight, userEntity.weight) == 0 && this.weightLbs == userEntity.weightLbs && Float.compare(this.height, userEntity.height) == 0 && Intrinsics.areEqual(this.birthday, userEntity.birthday) && Intrinsics.areEqual(this.avatarUrl, userEntity.avatarUrl) && Intrinsics.areEqual(this.localAvatarUrl, userEntity.localAvatarUrl) && this.goalSteps == userEntity.goalSteps && Float.compare(this.goalCalorie, userEntity.goalCalorie) == 0 && Float.compare(this.goalDistance, userEntity.goalDistance) == 0 && Float.compare(this.goalSportTime, userEntity.goalSportTime) == 0 && Float.compare(this.goalSleepTime, userEntity.goalSleepTime) == 0 && Intrinsics.areEqual(this.registerDate, userEntity.registerDate) && this.update == userEntity.update;
    }

    public final int getAge() {
        return DateUtil.getAgeByBirthday(DateUtil.String2Date("yyyy-MM-dd", this.birthday + "-01"));
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @NotNull
    public final String getBirthday() {
        return this.birthday;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public final int getGender() {
        return this.gender;
    }

    public final float getGoalCalorie() {
        return this.goalCalorie;
    }

    public final float getGoalDistance() {
        return this.goalDistance;
    }

    public final float getGoalSleepTime() {
        return this.goalSleepTime;
    }

    public final float getGoalSportTime() {
        return this.goalSportTime;
    }

    public final int getGoalSteps() {
        return this.goalSteps;
    }

    public final float getHeight() {
        return this.height;
    }

    @NotNull
    public final String getLocalAvatarUrl() {
        return this.localAvatarUrl;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    @NotNull
    public final String getRegisterDate() {
        return this.registerDate;
    }

    public final long getTitle() {
        return this.title;
    }

    public final int getUpdate() {
        return this.update;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final int getWeightLbs() {
        return this.weightLbs;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((Long.hashCode(this.title) * 31) + this.email.hashCode()) * 31) + this.nickName.hashCode()) * 31) + Integer.hashCode(this.gender)) * 31) + Float.hashCode(this.weight)) * 31) + Integer.hashCode(this.weightLbs)) * 31) + Float.hashCode(this.height)) * 31) + this.birthday.hashCode()) * 31) + this.avatarUrl.hashCode()) * 31) + this.localAvatarUrl.hashCode()) * 31) + Integer.hashCode(this.goalSteps)) * 31) + Float.hashCode(this.goalCalorie)) * 31) + Float.hashCode(this.goalDistance)) * 31) + Float.hashCode(this.goalSportTime)) * 31) + Float.hashCode(this.goalSleepTime)) * 31) + this.registerDate.hashCode()) * 31) + Integer.hashCode(this.update);
    }

    public final void setAvatarUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarUrl = str;
    }

    public final void setBirthday(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.birthday = str;
    }

    public final void setEmail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final void setGender(int i) {
        this.gender = i;
    }

    public final void setGoalCalorie(float f) {
        this.goalCalorie = f;
    }

    public final void setGoalDistance(float f) {
        this.goalDistance = f;
    }

    public final void setGoalSleepTime(float f) {
        this.goalSleepTime = f;
    }

    public final void setGoalSportTime(float f) {
        this.goalSportTime = f;
    }

    public final void setGoalSteps(int i) {
        this.goalSteps = i;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setLocalAvatarUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localAvatarUrl = str;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final void setRegisterDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.registerDate = str;
    }

    public final void setTitle(long j) {
        this.title = j;
    }

    public final void setUpdate(int i) {
        this.update = i;
    }

    public final void setWeight(float f) {
        this.weight = f;
    }

    public final void setWeightLbs(int i) {
        this.weightLbs = i;
    }

    @NotNull
    public String toString() {
        return "UserEntity(title=" + this.title + ", email=" + this.email + ", nickName=" + this.nickName + ", gender=" + this.gender + ", weight=" + this.weight + ", weightLbs=" + this.weightLbs + ", height=" + this.height + ", birthday=" + this.birthday + ", avatarUrl=" + this.avatarUrl + ", localAvatarUrl=" + this.localAvatarUrl + ", goalSteps=" + this.goalSteps + ", goalCalorie=" + this.goalCalorie + ", goalDistance=" + this.goalDistance + ", goalSportTime=" + this.goalSportTime + ", goalSleepTime=" + this.goalSleepTime + ", registerDate=" + this.registerDate + ", update=" + this.update + ")";
    }
}
