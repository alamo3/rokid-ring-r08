package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"content_uuid"}, tableName = "quran_entity")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003JY\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u001cR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u001cR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/QuranEntity;", "", "contentUUid", "", "titleJson", "contentType", "", "listJsonChinese", "listJsonEnglish", "listJsonAr", "isCollection", "", "collectionTime", "", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getCollectionTime", "()J", "setCollectionTime", "(J)V", "getContentType", "()I", "getContentUUid", "()Ljava/lang/String;", "()Z", "setCollection", "(Z)V", "getListJsonAr", "setListJsonAr", "(Ljava/lang/String;)V", "getListJsonChinese", "setListJsonChinese", "getListJsonEnglish", "setListJsonEnglish", "getTitleJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QuranEntity {

    @ColumnInfo(name = "collection_time")
    private long collectionTime;

    @ColumnInfo(name = "content_type")
    private final int contentType;

    @ColumnInfo(name = "content_uuid")
    @NotNull
    private final String contentUUid;

    @ColumnInfo(name = "is_collection")
    private boolean isCollection;

    @ColumnInfo(name = "list_json_ar")
    @NotNull
    private String listJsonAr;

    @ColumnInfo(name = "list_json_chinese")
    @NotNull
    private String listJsonChinese;

    @ColumnInfo(name = "list_json_english")
    @NotNull
    private String listJsonEnglish;

    @ColumnInfo(name = "title_json")
    @NotNull
    private final String titleJson;

    public QuranEntity(@NotNull String contentUUid, @NotNull String titleJson, int i, @NotNull String listJsonChinese, @NotNull String listJsonEnglish, @NotNull String listJsonAr, boolean z, long j) {
        Intrinsics.checkNotNullParameter(contentUUid, "contentUUid");
        Intrinsics.checkNotNullParameter(titleJson, "titleJson");
        Intrinsics.checkNotNullParameter(listJsonChinese, "listJsonChinese");
        Intrinsics.checkNotNullParameter(listJsonEnglish, "listJsonEnglish");
        Intrinsics.checkNotNullParameter(listJsonAr, "listJsonAr");
        this.contentUUid = contentUUid;
        this.titleJson = titleJson;
        this.contentType = i;
        this.listJsonChinese = listJsonChinese;
        this.listJsonEnglish = listJsonEnglish;
        this.listJsonAr = listJsonAr;
        this.isCollection = z;
        this.collectionTime = j;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentUUid() {
        return this.contentUUid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleJson() {
        return this.titleJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getContentType() {
        return this.contentType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getListJsonChinese() {
        return this.listJsonChinese;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getListJsonEnglish() {
        return this.listJsonEnglish;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getListJsonAr() {
        return this.listJsonAr;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsCollection() {
        return this.isCollection;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCollectionTime() {
        return this.collectionTime;
    }

    @NotNull
    public final QuranEntity copy(@NotNull String contentUUid, @NotNull String titleJson, int contentType, @NotNull String listJsonChinese, @NotNull String listJsonEnglish, @NotNull String listJsonAr, boolean isCollection, long collectionTime) {
        Intrinsics.checkNotNullParameter(contentUUid, "contentUUid");
        Intrinsics.checkNotNullParameter(titleJson, "titleJson");
        Intrinsics.checkNotNullParameter(listJsonChinese, "listJsonChinese");
        Intrinsics.checkNotNullParameter(listJsonEnglish, "listJsonEnglish");
        Intrinsics.checkNotNullParameter(listJsonAr, "listJsonAr");
        return new QuranEntity(contentUUid, titleJson, contentType, listJsonChinese, listJsonEnglish, listJsonAr, isCollection, collectionTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuranEntity)) {
            return false;
        }
        QuranEntity quranEntity = (QuranEntity) other;
        return Intrinsics.areEqual(this.contentUUid, quranEntity.contentUUid) && Intrinsics.areEqual(this.titleJson, quranEntity.titleJson) && this.contentType == quranEntity.contentType && Intrinsics.areEqual(this.listJsonChinese, quranEntity.listJsonChinese) && Intrinsics.areEqual(this.listJsonEnglish, quranEntity.listJsonEnglish) && Intrinsics.areEqual(this.listJsonAr, quranEntity.listJsonAr) && this.isCollection == quranEntity.isCollection && this.collectionTime == quranEntity.collectionTime;
    }

    public final long getCollectionTime() {
        return this.collectionTime;
    }

    public final int getContentType() {
        return this.contentType;
    }

    @NotNull
    public final String getContentUUid() {
        return this.contentUUid;
    }

    @NotNull
    public final String getListJsonAr() {
        return this.listJsonAr;
    }

    @NotNull
    public final String getListJsonChinese() {
        return this.listJsonChinese;
    }

    @NotNull
    public final String getListJsonEnglish() {
        return this.listJsonEnglish;
    }

    @NotNull
    public final String getTitleJson() {
        return this.titleJson;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        int iHashCode = ((((((((((this.contentUUid.hashCode() * 31) + this.titleJson.hashCode()) * 31) + Integer.hashCode(this.contentType)) * 31) + this.listJsonChinese.hashCode()) * 31) + this.listJsonEnglish.hashCode()) * 31) + this.listJsonAr.hashCode()) * 31;
        boolean z = this.isCollection;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + Long.hashCode(this.collectionTime);
    }

    public final boolean isCollection() {
        return this.isCollection;
    }

    public final void setCollection(boolean z) {
        this.isCollection = z;
    }

    public final void setCollectionTime(long j) {
        this.collectionTime = j;
    }

    public final void setListJsonAr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.listJsonAr = str;
    }

    public final void setListJsonChinese(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.listJsonChinese = str;
    }

    public final void setListJsonEnglish(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.listJsonEnglish = str;
    }

    @NotNull
    public String toString() {
        return "QuranEntity(contentUUid=" + this.contentUUid + ", titleJson=" + this.titleJson + ", contentType=" + this.contentType + ", listJsonChinese=" + this.listJsonChinese + ", listJsonEnglish=" + this.listJsonEnglish + ", listJsonAr=" + this.listJsonAr + ", isCollection=" + this.isCollection + ", collectionTime=" + this.collectionTime + ")";
    }

    public /* synthetic */ QuranEntity(String str, String str2, int i, String str3, String str4, String str5, boolean z, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, str3, str4, str5, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? 0L : j);
    }
}
