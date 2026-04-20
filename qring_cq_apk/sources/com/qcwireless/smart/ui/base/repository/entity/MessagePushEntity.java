package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(tableName = "message_push")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/MessagePushEntity;", "", "packageName", "", "open", "", "(Ljava/lang/String;I)V", "getOpen", "()I", "getPackageName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MessagePushEntity {

    @ColumnInfo(name = "open")
    private final int open;

    @PrimaryKey
    @ColumnInfo(name = "package_name")
    @NotNull
    private final String packageName;

    public MessagePushEntity(@NotNull String packageName, int i) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.packageName = packageName;
        this.open = i;
    }

    public static /* synthetic */ MessagePushEntity copy$default(MessagePushEntity messagePushEntity, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = messagePushEntity.packageName;
        }
        if ((i2 & 2) != 0) {
            i = messagePushEntity.open;
        }
        return messagePushEntity.copy(str, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOpen() {
        return this.open;
    }

    @NotNull
    public final MessagePushEntity copy(@NotNull String packageName, int open) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new MessagePushEntity(packageName, open);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagePushEntity)) {
            return false;
        }
        MessagePushEntity messagePushEntity = (MessagePushEntity) other;
        return Intrinsics.areEqual(this.packageName, messagePushEntity.packageName) && this.open == messagePushEntity.open;
    }

    public final int getOpen() {
        return this.open;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + Integer.hashCode(this.open);
    }

    @NotNull
    public String toString() {
        return "MessagePushEntity(packageName=" + this.packageName + ", open=" + this.open + ")";
    }
}
