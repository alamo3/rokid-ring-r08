package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"type_id", "feedback_id"}, tableName = "feedback")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/FeedbackEntity;", "", "typeId", "", "feedbackId", "content", "", "(IILjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getFeedbackId", "()I", "getTypeId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FeedbackEntity {

    @ColumnInfo(name = "content")
    @NotNull
    private final String content;

    @ColumnInfo(name = "feedback_id")
    private final int feedbackId;

    @ColumnInfo(name = "type_id")
    private final int typeId;

    public FeedbackEntity(int i, int i2, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.typeId = i;
        this.feedbackId = i2;
        this.content = content;
    }

    public static /* synthetic */ FeedbackEntity copy$default(FeedbackEntity feedbackEntity, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = feedbackEntity.typeId;
        }
        if ((i3 & 2) != 0) {
            i2 = feedbackEntity.feedbackId;
        }
        if ((i3 & 4) != 0) {
            str = feedbackEntity.content;
        }
        return feedbackEntity.copy(i, i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTypeId() {
        return this.typeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFeedbackId() {
        return this.feedbackId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final FeedbackEntity copy(int typeId, int feedbackId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new FeedbackEntity(typeId, feedbackId, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackEntity)) {
            return false;
        }
        FeedbackEntity feedbackEntity = (FeedbackEntity) other;
        return this.typeId == feedbackEntity.typeId && this.feedbackId == feedbackEntity.feedbackId && Intrinsics.areEqual(this.content, feedbackEntity.content);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getFeedbackId() {
        return this.feedbackId;
    }

    public final int getTypeId() {
        return this.typeId;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.typeId) * 31) + Integer.hashCode(this.feedbackId)) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "FeedbackEntity(typeId=" + this.typeId + ", feedbackId=" + this.feedbackId + ", content=" + this.content + ")";
    }
}
