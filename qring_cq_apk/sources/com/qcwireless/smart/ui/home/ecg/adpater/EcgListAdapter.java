package com.qcwireless.smart.ui.home.ecg.adpater;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/adpater/EcgListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "getEcgTypeStr", "", "ecgType", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EcgListAdapter extends BaseQuickAdapter<QcEcgModel, BaseViewHolder> {
    public EcgListAdapter() {
        super(R.layout.recycleview_item_ecg_data, null, 2, null);
    }

    @NotNull
    public final String getEcgTypeStr(int ecgType) {
        return ecgType != 1 ? ecgType != 2 ? ecgType != 3 ? ecgType != 4 ? GlobalKt.getString(R.string.ecg_text_5) : GlobalKt.getString(R.string.ecg_text_4) : GlobalKt.getString(R.string.ecg_text_3) : GlobalKt.getString(R.string.ecg_text_2) : GlobalKt.getString(R.string.ecg_text_1);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull QcEcgModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.tv_ecg_type, getEcgTypeStr(item.getType()));
        holder.setText(R.id.tv_time, item.getDateStr());
        holder.setText(R.id.tv_avg_heart_last, GlobalKt.getString(R.string.qc_text_379) + " " + item.getAvgHeart() + " " + GlobalKt.getString(R.string.qc_text_89));
        holder.setTextColorRes(R.id.tv_ecg_type, item.getType() == 0 ? R.color.sport_detail_heart : R.color.ecg_color_text);
        ImageView imageView = (ImageView) holder.getView(R.id.iv_check);
        if (item.isEdit()) {
            imageView.setImageResource(item.isChecked() ? R.mipmap.ic_ecg_check_on : R.mipmap.ic_ecg_check_un);
        } else {
            imageView.setImageResource(R.mipmap.ic_ecg_item_arrow);
        }
    }
}
