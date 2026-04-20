package com.qcwireless.smart.ui.home.muslim.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.ext.NumberExt;
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/adapter/WorshipTimeAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "payloads", "", "", "getAnlaNameByLanguage", "", "bean", "Lcom/qcwireless/smart/ui/base/repository/entity/AnlaNameEntity;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WorshipTimeAdapter extends BaseQuickAdapter<WorshipTimeEntity, BaseViewHolder> {
    public WorshipTimeAdapter() {
        super(R.layout.item_muslim_time, null, 2, null);
    }

    @NotNull
    public final String getAnlaNameByLanguage(@NotNull AnlaNameEntity bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNull(language);
        return StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null) ? bean.getChineseName() : StringsKt.contains$default((CharSequence) language, (CharSequence) "ar", false, 2, (Object) null) ? bean.getArabicName() : bean.getEnglishName();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, WorshipTimeEntity worshipTimeEntity, List list) {
        convert2(baseViewHolder, worshipTimeEntity, (List<? extends Object>) list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull WorshipTimeEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setImageResource(R.id.iv_notification, item.isReminded() ? R.mipmap.ic_muslim_notification_on : R.mipmap.ic_muslim_notification_off);
        holder.setText(R.id.tv_name, (CharSequence) CollectionsKt.listOf((Object[]) new String[]{GlobalKt.getString(R.string.qc_muslim_worship_1), GlobalKt.getString(R.string.qc_muslim_worship_2), GlobalKt.getString(R.string.qc_muslim_worship_3), GlobalKt.getString(R.string.qc_muslim_worship_4), GlobalKt.getString(R.string.qc_muslim_worship_5), GlobalKt.getString(R.string.qc_muslim_worship_6)}).get(holder.getLayoutPosition()));
        int worshipTime = (item.getWorshipTime() + (item.getOffsetTime() - 100)) / 60;
        int worshipTime2 = (item.getWorshipTime() + (item.getOffsetTime() - 100)) % 60;
        int i = R.id.tv_time;
        NumberExt numberExt = NumberExt.a;
        holder.setText(i, numberExt.toTwoDigits(worshipTime) + ":" + numberExt.toTwoDigits(worshipTime2));
        holder.setGone(R.id.view_bg, item.isSelected() ^ true);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public void convert2(@NotNull BaseViewHolder holder, @NotNull WorshipTimeEntity item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.convert(holder, item, payloads);
        if (payloads.contains("notification")) {
            holder.setImageResource(R.id.iv_notification, item.isReminded() ? R.mipmap.ic_muslim_notification_on : R.mipmap.ic_muslim_notification_off);
        }
    }
}
