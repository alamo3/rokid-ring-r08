package com.qcwireless.smart.ui.home.sleep.adapter;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.oudmon.ble.base.communication.rsp.SleepNewProtoResp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0015J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/adapter/LunchSleepAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/oudmon/ble/base/communication/rsp/SleepNewProtoResp$LunchSleepBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "formatText", "", "minute", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LunchSleepAdapter extends BaseQuickAdapter<SleepNewProtoResp.LunchSleepBean, BaseViewHolder> {
    public LunchSleepAdapter() {
        super(R.layout.item_lunch_list, null, 2, null);
    }

    @NotNull
    public final String formatText(int minute) {
        String string;
        String string2;
        String string3;
        int i = minute / 60;
        int i2 = minute % 60;
        if (i == 0) {
            if (i2 < 10) {
                string3 = "0" + i2;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                string3 = sb.toString();
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format(GlobalKt.getString(R.string.qc_text_8053), Arrays.copyOf(new Object[]{string3}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i < 10) {
            string = "0" + i;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            string = sb2.toString();
        }
        if (i2 < 10) {
            string2 = "0" + i2;
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i2);
            string2 = sb3.toString();
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String str2 = String.format(GlobalKt.getString(R.string.qc_text_8052), Arrays.copyOf(new Object[]{string, string2}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    public void convert(@NotNull BaseViewHolder holder, @NotNull SleepNewProtoResp.LunchSleepBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) holder.getView(R.id.tv_lunch_range);
        TextView textView2 = (TextView) holder.getView(R.id.tv_lunch_value);
        textView.setText(new DateUtil(item.getStartTime(), true).getHHmmDate() + "~" + new DateUtil(item.getEndTime(), true).getHHmmDate());
        if (new DateUtil(item.getStartTime(), true).getDay() == new DateUtil(item.getEndTime(), true).getDay()) {
            textView2.setText(formatText(new DateUtil(item.getEndTime(), true).getTodayMin() - new DateUtil(item.getStartTime(), true).getTodayMin()));
        } else {
            textView2.setText(formatText((new DateUtil(item.getEndTime(), true).getTodayMin() + 1440) - new DateUtil(item.getStartTime(), true).getTodayMin()));
        }
    }
}
