package com.qcwireless.smart.ui.friends.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.friends.model.LoveCertificateModel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/friends/adapter/LoverCertificateAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/friends/model/LoveCertificateModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoverCertificateAdapter extends BaseQuickAdapter<LoveCertificateModel, BaseViewHolder> {
    public LoverCertificateAdapter() {
        super(R.layout.item_love_certificate, null, 2, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull LoveCertificateModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setGone(R.id.iv_lock, item.getUnLock());
        holder.setText(R.id.tv_title, item.getName());
        holder.setImageResource(R.id.iv_bg, item.getBgSrc());
        int i = R.id.tv_days;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(GlobalKt.getString(R.string.lover_text_14), Arrays.copyOf(new Object[]{String.valueOf(item.getDay())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        holder.setText(i, str);
    }
}
