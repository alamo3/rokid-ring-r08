package com.qcwireless.smart.ui.mine.skin.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.view.skin.QSkinItemView;
import com.qcwireless.smart.ui.mine.skin.bean.SkinSelectBean;
import com.qcwireless.smart.ui.mine.skin.util.SkinType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/mine/skin/adapter/SkinSelectAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/mine/skin/bean/SkinSelectBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SkinSelectAdapter extends BaseQuickAdapter<SkinSelectBean, BaseViewHolder> {
    public SkinSelectAdapter() {
        super(R.layout.recycleview_item_skin, null, 2, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull SkinSelectBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        QSkinItemView qSkinItemView = (QSkinItemView) holder.getView(R.id.skin_item);
        qSkinItemView.setCheckStatus(item.getCheck());
        int type = item.getType();
        SkinType.Companion companion = SkinType.INSTANCE;
        if (type == companion.getSkin_Default()) {
            qSkinItemView.setSkinBg(R.drawable.bg_gradient_skin_defalut);
            qSkinItemView.setSkinName(GlobalKt.getString(R.string.qc_text_298));
        } else if (type == companion.getSkin_Pink()) {
            qSkinItemView.setSkinBg(R.drawable.bg_gradient_skin_pink);
            qSkinItemView.setSkinName(GlobalKt.getString(R.string.qc_text_8081));
        }
    }
}
