package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.oudmon.qc_utils.date.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/RescueItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", "date", "Lcom/oudmon/qc_utils/date/DateUtil;", "getDate", "()Lcom/oudmon/qc_utils/date/DateUtil;", "setDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "itemType", "", "getItemType", "()I", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RescueItem implements MultiItemEntity {

    @NotNull
    private DateUtil date = new DateUtil();

    @NotNull
    public final DateUtil getDate() {
        return this.date;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 16;
    }

    public final void setDate(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "<set-?>");
        this.date = dateUtil;
    }
}
