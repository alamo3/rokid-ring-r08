package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.qcwireless.smart.ui.base.repository.dao.QcManualHeartDao;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"mac", "date_str"}, tableName = "manual_heart_entity")
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0010\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/ManualHeartEntity;", "", "mac", "", "dateStr", "content", "isUploadServer", "", "uploadServerUnixTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", "getContent", "()Ljava/lang/String;", "getDateStr", "()Z", "setUploadServer", "(Z)V", "getMac", "getUploadServerUnixTime", "()I", "setUploadServerUnixTime", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "dataEquals", "other", "equals", "hashCode", "toString", "updateFromDatabase", "", "dao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcManualHeartDao;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ManualHeartEntity {

    @ColumnInfo(name = "content")
    @NotNull
    private final String content;

    @ColumnInfo(name = "date_str")
    @NotNull
    private final String dateStr;

    @ColumnInfo(name = "isUploadServer")
    private boolean isUploadServer;

    @ColumnInfo(name = "mac")
    @NotNull
    private final String mac;

    @ColumnInfo(name = "upload_server_unit_time")
    private int uploadServerUnixTime;

    public ManualHeartEntity(@NotNull String mac, @NotNull String dateStr, @NotNull String content, boolean z, int i) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(content, "content");
        this.mac = mac;
        this.dateStr = dateStr;
        this.content = content;
        this.isUploadServer = z;
        this.uploadServerUnixTime = i;
    }

    public static /* synthetic */ ManualHeartEntity copy$default(ManualHeartEntity manualHeartEntity, String str, String str2, String str3, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manualHeartEntity.mac;
        }
        if ((i2 & 2) != 0) {
            str2 = manualHeartEntity.dateStr;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = manualHeartEntity.content;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            z = manualHeartEntity.isUploadServer;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            i = manualHeartEntity.uploadServerUnixTime;
        }
        return manualHeartEntity.copy(str, str4, str5, z2, i);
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

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsUploadServer() {
        return this.isUploadServer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    @NotNull
    public final ManualHeartEntity copy(@NotNull String mac, @NotNull String dateStr, @NotNull String content, boolean isUploadServer, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(content, "content");
        return new ManualHeartEntity(mac, dateStr, content, isUploadServer, uploadServerUnixTime);
    }

    public final boolean dataEquals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(ManualHeartEntity.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.repository.entity.ManualHeartEntity");
        return Intrinsics.areEqual(this.content, ((ManualHeartEntity) other).content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualHeartEntity)) {
            return false;
        }
        ManualHeartEntity manualHeartEntity = (ManualHeartEntity) other;
        return Intrinsics.areEqual(this.mac, manualHeartEntity.mac) && Intrinsics.areEqual(this.dateStr, manualHeartEntity.dateStr) && Intrinsics.areEqual(this.content, manualHeartEntity.content) && this.isUploadServer == manualHeartEntity.isUploadServer && this.uploadServerUnixTime == manualHeartEntity.uploadServerUnixTime;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((((this.mac.hashCode() * 31) + this.dateStr.hashCode()) * 31) + this.content.hashCode()) * 31;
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

    public final void setUploadServer(boolean z) {
        this.isUploadServer = z;
    }

    public final void setUploadServerUnixTime(int i) {
        this.uploadServerUnixTime = i;
    }

    @NotNull
    public String toString() {
        return "ManualHeartEntity(mac=" + this.mac + ", dateStr=" + this.dateStr + ", content=" + this.content + ", isUploadServer=" + this.isUploadServer + ", uploadServerUnixTime=" + this.uploadServerUnixTime + ")";
    }

    public final void updateFromDatabase(@NotNull QcManualHeartDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        ManualHeartEntity manualHeartEntityQueryByDate = dao.queryByDate(this.mac, this.dateStr);
        if (manualHeartEntityQueryByDate != null) {
            this.isUploadServer = manualHeartEntityQueryByDate.isUploadServer && dataEquals(manualHeartEntityQueryByDate);
            this.uploadServerUnixTime = manualHeartEntityQueryByDate.uploadServerUnixTime;
        }
    }

    public /* synthetic */ ManualHeartEntity(String str, String str2, String str3, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? 0 : i);
    }
}
