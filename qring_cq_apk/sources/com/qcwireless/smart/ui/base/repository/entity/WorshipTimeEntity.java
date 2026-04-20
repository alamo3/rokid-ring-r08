package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"worship_uuid"}, tableName = "worship_time_entity")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0002\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003JY\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0017\u0010\u0016R\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "", "worshipUUid", "", "dateStr", "worshipTime", "", "worshipTimeStr", "isSelected", "", "isReminded", "offsetTime", "advanceTime", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZII)V", "getAdvanceTime", "()I", "setAdvanceTime", "(I)V", "getDateStr", "()Ljava/lang/String;", "()Z", "setReminded", "(Z)V", "setSelected", "getOffsetTime", "setOffsetTime", "getWorshipTime", "getWorshipTimeStr", "getWorshipUUid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class WorshipTimeEntity {

    @ColumnInfo(name = "advance_time")
    private int advanceTime;

    @ColumnInfo(name = "date_str")
    @NotNull
    private final String dateStr;

    @ColumnInfo(name = "is_reminded")
    private boolean isReminded;

    @ColumnInfo(name = "is_selected")
    private boolean isSelected;

    @ColumnInfo(name = "offset_time")
    private int offsetTime;

    @ColumnInfo(name = "worship_time")
    private final int worshipTime;

    @ColumnInfo(name = "worship_time_str")
    @NotNull
    private final String worshipTimeStr;

    @ColumnInfo(name = "worship_uuid")
    @NotNull
    private final String worshipUUid;

    public WorshipTimeEntity(@NotNull String worshipUUid, @NotNull String dateStr, int i, @NotNull String worshipTimeStr, boolean z, boolean z2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(worshipUUid, "worshipUUid");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(worshipTimeStr, "worshipTimeStr");
        this.worshipUUid = worshipUUid;
        this.dateStr = dateStr;
        this.worshipTime = i;
        this.worshipTimeStr = worshipTimeStr;
        this.isSelected = z;
        this.isReminded = z2;
        this.offsetTime = i2;
        this.advanceTime = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWorshipUUid() {
        return this.worshipUUid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWorshipTime() {
        return this.worshipTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWorshipTimeStr() {
        return this.worshipTimeStr;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsReminded() {
        return this.isReminded;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getOffsetTime() {
        return this.offsetTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAdvanceTime() {
        return this.advanceTime;
    }

    @NotNull
    public final WorshipTimeEntity copy(@NotNull String worshipUUid, @NotNull String dateStr, int worshipTime, @NotNull String worshipTimeStr, boolean isSelected, boolean isReminded, int offsetTime, int advanceTime) {
        Intrinsics.checkNotNullParameter(worshipUUid, "worshipUUid");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(worshipTimeStr, "worshipTimeStr");
        return new WorshipTimeEntity(worshipUUid, dateStr, worshipTime, worshipTimeStr, isSelected, isReminded, offsetTime, advanceTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorshipTimeEntity)) {
            return false;
        }
        WorshipTimeEntity worshipTimeEntity = (WorshipTimeEntity) other;
        return Intrinsics.areEqual(this.worshipUUid, worshipTimeEntity.worshipUUid) && Intrinsics.areEqual(this.dateStr, worshipTimeEntity.dateStr) && this.worshipTime == worshipTimeEntity.worshipTime && Intrinsics.areEqual(this.worshipTimeStr, worshipTimeEntity.worshipTimeStr) && this.isSelected == worshipTimeEntity.isSelected && this.isReminded == worshipTimeEntity.isReminded && this.offsetTime == worshipTimeEntity.offsetTime && this.advanceTime == worshipTimeEntity.advanceTime;
    }

    public final int getAdvanceTime() {
        return this.advanceTime;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final int getOffsetTime() {
        return this.offsetTime;
    }

    public final int getWorshipTime() {
        return this.worshipTime;
    }

    @NotNull
    public final String getWorshipTimeStr() {
        return this.worshipTimeStr;
    }

    @NotNull
    public final String getWorshipUUid() {
        return this.worshipUUid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((this.worshipUUid.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.worshipTime)) * 31) + this.worshipTimeStr.hashCode()) * 31;
        boolean z = this.isSelected;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.isReminded;
        return ((((i + (z2 ? 1 : z2)) * 31) + Integer.hashCode(this.offsetTime)) * 31) + Integer.hashCode(this.advanceTime);
    }

    public final boolean isReminded() {
        return this.isReminded;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setAdvanceTime(int i) {
        this.advanceTime = i;
    }

    public final void setOffsetTime(int i) {
        this.offsetTime = i;
    }

    public final void setReminded(boolean z) {
        this.isReminded = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        return "WorshipTimeEntity(worshipUUid=" + this.worshipUUid + ", dateStr=" + this.dateStr + ", worshipTime=" + this.worshipTime + ", worshipTimeStr=" + this.worshipTimeStr + ", isSelected=" + this.isSelected + ", isReminded=" + this.isReminded + ", offsetTime=" + this.offsetTime + ", advanceTime=" + this.advanceTime + ")";
    }

    public /* synthetic */ WorshipTimeEntity(String str, String str2, int i, String str3, boolean z, boolean z2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? "" : str2, i, str3, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? true : z2, i2, i3);
    }
}
