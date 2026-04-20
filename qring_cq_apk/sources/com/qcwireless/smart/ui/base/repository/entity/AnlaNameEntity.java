package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"create_time"}, tableName = "anla_name_entity")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\r¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/AnlaNameEntity;", "", "createTime", "", "arabicName", "", "chineseName", "englishName", "collection", "", "index", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getArabicName", "()Ljava/lang/String;", "getChineseName", "getCollection", "()Z", "setCollection", "(Z)V", "getCreateTime", "()J", "getEnglishName", "getIndex", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AnlaNameEntity {

    @ColumnInfo(name = "arabic_name")
    @NotNull
    private final String arabicName;

    @ColumnInfo(name = "chinese_name")
    @NotNull
    private final String chineseName;

    @ColumnInfo(name = "collection")
    private boolean collection;

    @ColumnInfo(name = "create_time")
    private final long createTime;

    @ColumnInfo(name = "english_name")
    @NotNull
    private final String englishName;

    @ColumnInfo(name = "index_str")
    @NotNull
    private final String index;

    public AnlaNameEntity(long j, @NotNull String arabicName, @NotNull String chineseName, @NotNull String englishName, boolean z, @NotNull String index) {
        Intrinsics.checkNotNullParameter(arabicName, "arabicName");
        Intrinsics.checkNotNullParameter(chineseName, "chineseName");
        Intrinsics.checkNotNullParameter(englishName, "englishName");
        Intrinsics.checkNotNullParameter(index, "index");
        this.createTime = j;
        this.arabicName = arabicName;
        this.chineseName = chineseName;
        this.englishName = englishName;
        this.collection = z;
        this.index = index;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArabicName() {
        return this.arabicName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChineseName() {
        return this.chineseName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEnglishName() {
        return this.englishName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCollection() {
        return this.collection;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIndex() {
        return this.index;
    }

    @NotNull
    public final AnlaNameEntity copy(long createTime, @NotNull String arabicName, @NotNull String chineseName, @NotNull String englishName, boolean collection, @NotNull String index) {
        Intrinsics.checkNotNullParameter(arabicName, "arabicName");
        Intrinsics.checkNotNullParameter(chineseName, "chineseName");
        Intrinsics.checkNotNullParameter(englishName, "englishName");
        Intrinsics.checkNotNullParameter(index, "index");
        return new AnlaNameEntity(createTime, arabicName, chineseName, englishName, collection, index);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnlaNameEntity)) {
            return false;
        }
        AnlaNameEntity anlaNameEntity = (AnlaNameEntity) other;
        return this.createTime == anlaNameEntity.createTime && Intrinsics.areEqual(this.arabicName, anlaNameEntity.arabicName) && Intrinsics.areEqual(this.chineseName, anlaNameEntity.chineseName) && Intrinsics.areEqual(this.englishName, anlaNameEntity.englishName) && this.collection == anlaNameEntity.collection && Intrinsics.areEqual(this.index, anlaNameEntity.index);
    }

    @NotNull
    public final String getArabicName() {
        return this.arabicName;
    }

    @NotNull
    public final String getChineseName() {
        return this.chineseName;
    }

    public final boolean getCollection() {
        return this.collection;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final String getEnglishName() {
        return this.englishName;
    }

    @NotNull
    public final String getIndex() {
        return this.index;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.createTime) * 31) + this.arabicName.hashCode()) * 31) + this.chineseName.hashCode()) * 31) + this.englishName.hashCode()) * 31;
        boolean z = this.collection;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.index.hashCode();
    }

    public final void setCollection(boolean z) {
        this.collection = z;
    }

    @NotNull
    public String toString() {
        return "AnlaNameEntity(createTime=" + this.createTime + ", arabicName=" + this.arabicName + ", chineseName=" + this.chineseName + ", englishName=" + this.englishName + ", collection=" + this.collection + ", index=" + this.index + ")";
    }

    public /* synthetic */ AnlaNameEntity(long j, String str, String str2, String str3, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, (i & 16) != 0 ? false : z, str4);
    }
}
