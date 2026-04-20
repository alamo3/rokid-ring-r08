package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.baidu.location.LocationConst;
import com.qcwireless.smart.ui.base.repository.dao.QcAppManualHeartDao;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"mac", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP}, tableName = "app_heart")
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0010\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0018¨\u0006+"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/AppHeartEntity;", "", "mac", "", "dateStr", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "heart", "isUploadServer", "", "uploadServerUnixTime", "(Ljava/lang/String;Ljava/lang/String;IIZI)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getHeart", "()I", "()Z", "setUploadServer", "(Z)V", "getMac", "getTimestamp", "setTimestamp", "(I)V", "getUploadServerUnixTime", "setUploadServerUnixTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "dataEquals", "other", "equals", "hashCode", "toString", "updateFromDatabase", "", "dao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualHeartDao;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AppHeartEntity {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "heart")
    private final int heart;

    @ColumnInfo(name = "isUploadServer")
    private boolean isUploadServer;

    @ColumnInfo(name = "mac")
    @NotNull
    private final String mac;

    @ColumnInfo(name = LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)
    private int timestamp;

    @ColumnInfo(name = "upload_server_unit_time")
    private int uploadServerUnixTime;

    public AppHeartEntity(@NotNull String mac, @NotNull String dateStr, int i, int i2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.mac = mac;
        this.dateStr = dateStr;
        this.timestamp = i;
        this.heart = i2;
        this.isUploadServer = z;
        this.uploadServerUnixTime = i3;
    }

    public static /* synthetic */ AppHeartEntity copy$default(AppHeartEntity appHeartEntity, String str, String str2, int i, int i2, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = appHeartEntity.mac;
        }
        if ((i4 & 2) != 0) {
            str2 = appHeartEntity.dateStr;
        }
        String str3 = str2;
        if ((i4 & 4) != 0) {
            i = appHeartEntity.timestamp;
        }
        int i5 = i;
        if ((i4 & 8) != 0) {
            i2 = appHeartEntity.heart;
        }
        int i6 = i2;
        if ((i4 & 16) != 0) {
            z = appHeartEntity.isUploadServer;
        }
        boolean z2 = z;
        if ((i4 & 32) != 0) {
            i3 = appHeartEntity.uploadServerUnixTime;
        }
        return appHeartEntity.copy(str, str3, i5, i6, z2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeart() {
        return this.heart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsUploadServer() {
        return this.isUploadServer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    @NotNull
    public final AppHeartEntity copy(@NotNull String mac, @NotNull String dateStr, int timestamp, int heart, boolean isUploadServer, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new AppHeartEntity(mac, dateStr, timestamp, heart, isUploadServer, uploadServerUnixTime);
    }

    public final boolean dataEquals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AppHeartEntity.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.repository.entity.AppHeartEntity");
        return this.heart == ((AppHeartEntity) other).heart;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppHeartEntity)) {
            return false;
        }
        AppHeartEntity appHeartEntity = (AppHeartEntity) other;
        return Intrinsics.areEqual(this.mac, appHeartEntity.mac) && Intrinsics.areEqual(this.dateStr, appHeartEntity.dateStr) && this.timestamp == appHeartEntity.timestamp && this.heart == appHeartEntity.heart && this.isUploadServer == appHeartEntity.isUploadServer && this.uploadServerUnixTime == appHeartEntity.uploadServerUnixTime;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final int getHeart() {
        return this.heart;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((this.mac.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.heart)) * 31;
        boolean z = this.isUploadServer;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + Integer.hashCode(this.uploadServerUnixTime);
    }

    public final boolean isUploadServer() {
        return this.isUploadServer;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setTimestamp(int i) {
        this.timestamp = i;
    }

    public final void setUploadServer(boolean z) {
        this.isUploadServer = z;
    }

    public final void setUploadServerUnixTime(int i) {
        this.uploadServerUnixTime = i;
    }

    @NotNull
    public String toString() {
        return "AppHeartEntity(mac=" + this.mac + ", dateStr=" + this.dateStr + ", timestamp=" + this.timestamp + ", heart=" + this.heart + ", isUploadServer=" + this.isUploadServer + ", uploadServerUnixTime=" + this.uploadServerUnixTime + ")";
    }

    public final void updateFromDatabase(@NotNull QcAppManualHeartDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        AppHeartEntity appHeartEntityQueryByTimestamp = dao.queryByTimestamp(this.mac, this.timestamp);
        if (appHeartEntityQueryByTimestamp != null) {
            this.isUploadServer = appHeartEntityQueryByTimestamp.isUploadServer && dataEquals(appHeartEntityQueryByTimestamp);
            this.uploadServerUnixTime = appHeartEntityQueryByTimestamp.uploadServerUnixTime;
        }
    }

    public /* synthetic */ AppHeartEntity(String str, String str2, int i, int i2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? 0 : i3);
    }
}
