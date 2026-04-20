package com.qcwireless.smart.ui.friends.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010!\u001a\u00020\bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010$\u001a\u00020\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jj\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010¨\u0006,"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/MemorialModel;", "", "coupleUid", "", "eventData", "eventId", "", "eventDate", "", "loverUid", "loverUniqueId", "pinToTop", "", "uid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/Long;Ljava/lang/Long;ZLjava/lang/String;)V", "getCoupleUid", "()Ljava/lang/String;", "getEventData", "getEventDate", "()J", "getEventId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLoverUid", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLoverUniqueId", "getPinToTop", "()Z", "getUid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/Long;Ljava/lang/Long;ZLjava/lang/String;)Lcom/qcwireless/smart/ui/friends/model/MemorialModel;", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MemorialModel {

    @Nullable
    private final String coupleUid;

    @Nullable
    private final String eventData;
    private final long eventDate;

    @Nullable
    private final Integer eventId;

    @Nullable
    private final Long loverUid;

    @Nullable
    private final Long loverUniqueId;
    private final boolean pinToTop;

    @Nullable
    private final String uid;

    public MemorialModel(@Nullable String str, @Nullable String str2, @Nullable Integer num, long j, @Nullable Long l, @Nullable Long l2, boolean z, @Nullable String str3) {
        this.coupleUid = str;
        this.eventData = str2;
        this.eventId = num;
        this.eventDate = j;
        this.loverUid = l;
        this.loverUniqueId = l2;
        this.pinToTop = z;
        this.uid = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCoupleUid() {
        return this.coupleUid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventData() {
        return this.eventData;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getEventDate() {
        return this.eventDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getLoverUid() {
        return this.loverUid;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getLoverUniqueId() {
        return this.loverUniqueId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPinToTop() {
        return this.pinToTop;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    public final MemorialModel copy(@Nullable String coupleUid, @Nullable String eventData, @Nullable Integer eventId, long eventDate, @Nullable Long loverUid, @Nullable Long loverUniqueId, boolean pinToTop, @Nullable String uid) {
        return new MemorialModel(coupleUid, eventData, eventId, eventDate, loverUid, loverUniqueId, pinToTop, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemorialModel)) {
            return false;
        }
        MemorialModel memorialModel = (MemorialModel) other;
        return Intrinsics.areEqual(this.coupleUid, memorialModel.coupleUid) && Intrinsics.areEqual(this.eventData, memorialModel.eventData) && Intrinsics.areEqual(this.eventId, memorialModel.eventId) && this.eventDate == memorialModel.eventDate && Intrinsics.areEqual(this.loverUid, memorialModel.loverUid) && Intrinsics.areEqual(this.loverUniqueId, memorialModel.loverUniqueId) && this.pinToTop == memorialModel.pinToTop && Intrinsics.areEqual(this.uid, memorialModel.uid);
    }

    @Nullable
    public final String getCoupleUid() {
        return this.coupleUid;
    }

    @Nullable
    public final String getEventData() {
        return this.eventData;
    }

    public final long getEventDate() {
        return this.eventDate;
    }

    @Nullable
    public final Integer getEventId() {
        return this.eventId;
    }

    @Nullable
    public final Long getLoverUid() {
        return this.loverUid;
    }

    @Nullable
    public final Long getLoverUniqueId() {
        return this.loverUniqueId;
    }

    public final boolean getPinToTop() {
        return this.pinToTop;
    }

    @Nullable
    public final String getUid() {
        return this.uid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v22 */
    public int hashCode() {
        String str = this.coupleUid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.eventData;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.eventId;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Long.hashCode(this.eventDate)) * 31;
        Long l = this.loverUid;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.loverUniqueId;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        boolean z = this.pinToTop;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode5 + r2) * 31;
        String str3 = this.uid;
        return i + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MemorialModel(coupleUid=" + this.coupleUid + ", eventData=" + this.eventData + ", eventId=" + this.eventId + ", eventDate=" + this.eventDate + ", loverUid=" + this.loverUid + ", loverUniqueId=" + this.loverUniqueId + ", pinToTop=" + this.pinToTop + ", uid=" + this.uid + ")";
    }

    public /* synthetic */ MemorialModel(String str, String str2, Integer num, long j, Long l, Long l2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? 0 : num, j, (i & 16) != 0 ? 0L : l, (i & 32) != 0 ? 0L : l2, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : str3);
    }
}
