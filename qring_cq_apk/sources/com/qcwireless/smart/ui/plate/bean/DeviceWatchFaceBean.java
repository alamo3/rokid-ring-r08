package com.qcwireless.smart.ui.plate.bean;

import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/plate/bean/DeviceWatchFaceBean;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "watchFace", "", "delete", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;Z)V", "component1", "()Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "component2", "()Z", "copy", "(Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;Z)Lcom/qcwireless/smart/ui/plate/bean/DeviceWatchFaceBean;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "getWatchFace", "b", "Z", "getDelete", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DeviceWatchFaceBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final WatchFace watchFace;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean delete;

    public DeviceWatchFaceBean(@NotNull WatchFace watchFace, boolean z) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        this.watchFace = watchFace;
        this.delete = z;
    }

    public static /* synthetic */ DeviceWatchFaceBean copy$default(DeviceWatchFaceBean deviceWatchFaceBean, WatchFace watchFace, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            watchFace = deviceWatchFaceBean.watchFace;
        }
        if ((i & 2) != 0) {
            z = deviceWatchFaceBean.delete;
        }
        return deviceWatchFaceBean.copy(watchFace, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WatchFace getWatchFace() {
        return this.watchFace;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDelete() {
        return this.delete;
    }

    @NotNull
    public final DeviceWatchFaceBean copy(@NotNull WatchFace watchFace, boolean delete) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        return new DeviceWatchFaceBean(watchFace, delete);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceWatchFaceBean)) {
            return false;
        }
        DeviceWatchFaceBean deviceWatchFaceBean = (DeviceWatchFaceBean) other;
        return Intrinsics.areEqual(this.watchFace, deviceWatchFaceBean.watchFace) && this.delete == deviceWatchFaceBean.delete;
    }

    public final boolean getDelete() {
        return this.delete;
    }

    @NotNull
    public final WatchFace getWatchFace() {
        return this.watchFace;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.watchFace.hashCode() * 31;
        boolean z = this.delete;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    @NotNull
    public String toString() {
        return "DeviceWatchFaceBean(watchFace=" + this.watchFace + ", delete=" + this.delete + ")";
    }
}
