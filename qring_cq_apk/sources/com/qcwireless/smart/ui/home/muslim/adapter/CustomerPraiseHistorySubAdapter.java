package com.qcwireless.smart.ui.home.muslim.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/adapter/CustomerPraiseHistorySubAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CustomerPraiseHistorySubAdapter extends BaseQuickAdapter<CustomerPraiseEntity, BaseViewHolder> {
    public CustomerPraiseHistorySubAdapter() {
        super(R.layout.item_praise_cutomer_history_sub, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0064  */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void convert(@org.jetbrains.annotations.NotNull com.chad.library.adapter.base.viewholder.BaseViewHolder r19, @org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity r20) {
        /*
            r18 = this;
            r0 = r19
            java.lang.String r1 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "item"
            r2 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            int r1 = com.qcwireless.smart.R.id.tv_count_sub
            int r3 = r20.getPraiseCount()
            int r4 = com.qcwireless.smart.R.string.qc_muslim_77
            java.lang.String r4 = com.qcwireless.smart.base.view.GlobalKt.getString(r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            r0.setText(r1, r3)
            long r3 = r20.getStartTime()
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r3 = 1
            java.lang.String r4 = " "
            java.lang.String r7 = "getY_M_D_H_M(...)"
            r8 = 0
            java.lang.String r9 = ""
            if (r1 == 0) goto L64
            com.oudmon.qc_utils.date.DateUtil r1 = new com.oudmon.qc_utils.date.DateUtil
            long r10 = r20.getStartTime()
            r1.<init>(r10, r8)
            java.lang.String r12 = r1.getY_M_D_H_M()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r7)
            java.lang.String[] r13 = new java.lang.String[]{r4}
            r16 = 6
            r17 = 0
            r14 = 0
            r15 = 0
            java.util.List r1 = kotlin.text.StringsKt.split$default(r12, r13, r14, r15, r16, r17)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L65
        L64:
            r1 = r9
        L65:
            long r10 = r20.getEndTime()
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 == 0) goto L95
            com.oudmon.qc_utils.date.DateUtil r5 = new com.oudmon.qc_utils.date.DateUtil
            long r10 = r20.getEndTime()
            r5.<init>(r10, r8)
            java.lang.String r12 = r5.getY_M_D_H_M()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r7)
            java.lang.String[] r13 = new java.lang.String[]{r4}
            r16 = 6
            r17 = 0
            r14 = 0
            r15 = 0
            java.util.List r2 = kotlin.text.StringsKt.split$default(r12, r13, r14, r15, r16, r17)
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L94
            goto L95
        L94:
            r9 = r2
        L95:
            int r2 = com.qcwireless.smart.R.id.tv_date_sub
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "-"
            r3.append(r1)
            r3.append(r9)
            java.lang.String r1 = r3.toString()
            r0.setText(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.muslim.adapter.CustomerPraiseHistorySubAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity):void");
    }
}
