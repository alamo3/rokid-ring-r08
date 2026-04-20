package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.ui.base.view.QMuslimHomeBarChart;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0017\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimV2Item;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/base/view/QMuslimHomeBarChart$DataBean;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "dateStr", "", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "itemType", "", "getItemType", "()I", "timeStr", "getTimeStr", "setTimeStr", "total", "getTotal", "setTotal", "(I)V", "value", "getValue", "setValue", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastMuslimV2Item implements MultiItemEntity {

    @Nullable
    private List<? extends QMuslimHomeBarChart.DataBean> data;

    @NotNull
    private String dateStr;

    @NotNull
    private String timeStr;
    private int total;
    private int value;

    public LastMuslimV2Item() {
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        this.dateStr = y_m_d;
        this.timeStr = "";
    }

    @Nullable
    public final List<QMuslimHomeBarChart.DataBean> getData() {
        return this.data;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 20;
    }

    @NotNull
    public final String getTimeStr() {
        return this.timeStr;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setData(@Nullable List<? extends QMuslimHomeBarChart.DataBean> list) {
        this.data = list;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setTimeStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeStr = str;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
