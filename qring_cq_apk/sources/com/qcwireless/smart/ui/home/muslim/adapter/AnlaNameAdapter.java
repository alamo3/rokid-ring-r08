package com.qcwireless.smart.ui.home.muslim.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/adapter/AnlaNameAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/base/repository/entity/AnlaNameEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "payloads", "", "", "getAnlaNameByLanguage", "", "bean", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AnlaNameAdapter extends BaseQuickAdapter<AnlaNameEntity, BaseViewHolder> {
    public AnlaNameAdapter() {
        super(R.layout.item_anla_name_list, null, 2, null);
    }

    @NotNull
    public final String getAnlaNameByLanguage(@NotNull AnlaNameEntity bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNull(language);
        if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
            return bean.getChineseName();
        }
        if (!StringsKt.contains$default((CharSequence) language, (CharSequence) "en", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) language, (CharSequence) "ar", false, 2, (Object) null)) {
            return bean.getArabicName();
        }
        return bean.getEnglishName();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, AnlaNameEntity anlaNameEntity, List list) {
        convert2(baseViewHolder, anlaNameEntity, (List<? extends Object>) list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull AnlaNameEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setImageResource(R.id.iv_collection, item.getCollection() ? R.mipmap.ic_star_on : R.mipmap.ic_star_un);
        holder.setText(R.id.tv_name, item.getIndex() + "." + getAnlaNameByLanguage(item));
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public void convert2(@NotNull BaseViewHolder holder, @NotNull AnlaNameEntity item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.convert(holder, item, payloads);
        if (payloads.contains("collection")) {
            holder.setImageResource(R.id.iv_collection, item.getCollection() ? R.mipmap.ic_star_on : R.mipmap.ic_star_un);
        }
    }
}
