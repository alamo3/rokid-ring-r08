package com.qcwireless.smart.ui.base.repository.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0002\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003JY\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0013\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0006HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001b\"\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00062"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgModel;", "", "deviceAddress", "", "dateStr", "type", "", "dataList", "unixTime", "", "avgHeart", "isChecked", "", "isEdit", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JIZZ)V", "getAvgHeart", "()I", "setAvgHeart", "(I)V", "getDataList", "()Ljava/lang/String;", "setDataList", "(Ljava/lang/String;)V", "getDateStr", "setDateStr", "getDeviceAddress", "setDeviceAddress", "()Z", "setChecked", "(Z)V", "setEdit", "getType", "setType", "getUnixTime", "()J", "setUnixTime", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QcEcgModel {
    private int avgHeart;

    @NotNull
    private String dataList;

    @NotNull
    private String dateStr;

    @NotNull
    private String deviceAddress;
    private boolean isChecked;
    private boolean isEdit;
    private int type;
    private long unixTime;

    public QcEcgModel(@NotNull String deviceAddress, @NotNull String dateStr, int i, @NotNull String dataList, long j, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.type = i;
        this.dataList = dataList;
        this.unixTime = j;
        this.avgHeart = i2;
        this.isChecked = z;
        this.isEdit = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDataList() {
        return this.dataList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUnixTime() {
        return this.unixTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAvgHeart() {
        return this.avgHeart;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsEdit() {
        return this.isEdit;
    }

    @NotNull
    public final QcEcgModel copy(@NotNull String deviceAddress, @NotNull String dateStr, int type, @NotNull String dataList, long unixTime, int avgHeart, boolean isChecked, boolean isEdit) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return new QcEcgModel(deviceAddress, dateStr, type, dataList, unixTime, avgHeart, isChecked, isEdit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QcEcgModel)) {
            return false;
        }
        QcEcgModel qcEcgModel = (QcEcgModel) other;
        return Intrinsics.areEqual(this.deviceAddress, qcEcgModel.deviceAddress) && Intrinsics.areEqual(this.dateStr, qcEcgModel.dateStr) && this.type == qcEcgModel.type && Intrinsics.areEqual(this.dataList, qcEcgModel.dataList) && this.unixTime == qcEcgModel.unixTime && this.avgHeart == qcEcgModel.avgHeart && this.isChecked == qcEcgModel.isChecked && this.isEdit == qcEcgModel.isEdit;
    }

    public final int getAvgHeart() {
        return this.avgHeart;
    }

    @NotNull
    public final String getDataList() {
        return this.dataList;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUnixTime() {
        return this.unixTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.dataList.hashCode()) * 31) + Long.hashCode(this.unixTime)) * 31) + Integer.hashCode(this.avgHeart)) * 31;
        boolean z = this.isChecked;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.isEdit;
        return i + (z2 ? 1 : z2);
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }

    public final void setAvgHeart(int i) {
        this.avgHeart = i;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void setDataList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataList = str;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUnixTime(long j) {
        this.unixTime = j;
    }

    @NotNull
    public String toString() {
        return "QcEcgModel(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", type=" + this.type + ", dataList=" + this.dataList + ", unixTime=" + this.unixTime + ", avgHeart=" + this.avgHeart + ", isChecked=" + this.isChecked + ", isEdit=" + this.isEdit + ")";
    }

    public /* synthetic */ QcEcgModel(String str, String str2, int i, String str3, long j, int i2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, str3, j, i2, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? false : z2);
    }
}
