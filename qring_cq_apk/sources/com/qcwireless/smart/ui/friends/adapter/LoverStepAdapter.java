package com.qcwireless.smart.ui.friends.adapter;

import com.baidu.location.LocationConst;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/friends/adapter/LoverStepAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "getDateFormatStr", "", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoverStepAdapter extends BaseQuickAdapter<FriendStepModel, BaseViewHolder> {
    public LoverStepAdapter() {
        super(R.layout.item_lover_step_list, null, 2, null);
    }

    @Nullable
    public final String getDateFormatStr(long timestamp) {
        return new SimpleDateFormat("MM-dd", Locale.getDefault()).format(new Date(timestamp));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull FriendStepModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = R.id.tv_step;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(GlobalKt.getString(R.string.lover_text_19), Arrays.copyOf(new Object[]{String.valueOf(item.getStep())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        holder.setText(i, str);
        holder.setText(R.id.tv_date, getDateFormatStr(item.getDate()));
    }
}
