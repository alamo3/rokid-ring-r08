package com.qcwireless.smart.ui.home.temperature.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.home.temperature.bean.TemperatureDetailBean;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/adapter/TemperatureDetailAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/home/temperature/bean/TemperatureDetailBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "context", "Landroid/content/Context;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "(Landroid/content/Context;Ljava/util/List;)V", "convert", "", "holder", "item", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TemperatureDetailAdapter extends BaseQuickAdapter<TemperatureDetailBean, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemperatureDetailAdapter(@NotNull Context context, @NotNull List<TemperatureDetailBean> data) {
        super(R.layout.recycle_view_temperature_detail, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull TemperatureDetailBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.temperature_time, DateUtil.dayMinToStr(item.getMins()));
        if (!UserConfig.INSTANCE.getInstance().getTemperature()) {
            holder.setText(R.id.temperature_value, String.valueOf(item.getValue()));
            holder.setText(R.id.temperature_value_unit, "℃");
            return;
        }
        int i = R.id.temperature_value;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((item.getValue() * 1.8f) + 32)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        holder.setText(i, str);
        holder.setText(R.id.temperature_value_unit, "°F");
    }
}
