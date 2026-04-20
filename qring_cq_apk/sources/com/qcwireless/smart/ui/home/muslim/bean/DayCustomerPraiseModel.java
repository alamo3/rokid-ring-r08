package com.qcwireless.smart.ui.home.muslim.bean;

import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010$R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/DayCustomerPraiseModel;", "", "", "totalCount", "", "dayTime", "", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(IJLjava/util/List;)V", "component1", "()I", "component2", "()J", "component3", "()Ljava/util/List;", "copy", "(IJLjava/util/List;)Lcom/qcwireless/smart/ui/home/muslim/bean/DayCustomerPraiseModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getTotalCount", "setTotalCount", "(I)V", "b", "J", "getDayTime", "setDayTime", "(J)V", "c", "Ljava/util/List;", "getData", "setData", "(Ljava/util/List;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DayCustomerPraiseModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int totalCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public long dayTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public List data;

    public DayCustomerPraiseModel(int i, long j, @NotNull List<CustomerPraiseEntity> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.totalCount = i;
        this.dayTime = j;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DayCustomerPraiseModel copy$default(DayCustomerPraiseModel dayCustomerPraiseModel, int i, long j, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dayCustomerPraiseModel.totalCount;
        }
        if ((i2 & 2) != 0) {
            j = dayCustomerPraiseModel.dayTime;
        }
        if ((i2 & 4) != 0) {
            list = dayCustomerPraiseModel.data;
        }
        return dayCustomerPraiseModel.copy(i, j, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDayTime() {
        return this.dayTime;
    }

    @NotNull
    public final List<CustomerPraiseEntity> component3() {
        return this.data;
    }

    @NotNull
    public final DayCustomerPraiseModel copy(int totalCount, long dayTime, @NotNull List<CustomerPraiseEntity> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new DayCustomerPraiseModel(totalCount, dayTime, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayCustomerPraiseModel)) {
            return false;
        }
        DayCustomerPraiseModel dayCustomerPraiseModel = (DayCustomerPraiseModel) other;
        return this.totalCount == dayCustomerPraiseModel.totalCount && this.dayTime == dayCustomerPraiseModel.dayTime && Intrinsics.areEqual(this.data, dayCustomerPraiseModel.data);
    }

    @NotNull
    public final List<CustomerPraiseEntity> getData() {
        return this.data;
    }

    public final long getDayTime() {
        return this.dayTime;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.totalCount) * 31) + Long.hashCode(this.dayTime)) * 31) + this.data.hashCode();
    }

    public final void setData(@NotNull List<CustomerPraiseEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public final void setDayTime(long j) {
        this.dayTime = j;
    }

    public final void setTotalCount(int i) {
        this.totalCount = i;
    }

    @NotNull
    public String toString() {
        return "DayCustomerPraiseModel(totalCount=" + this.totalCount + ", dayTime=" + this.dayTime + ", data=" + this.data + ")";
    }
}
