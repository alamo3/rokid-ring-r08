package com.qcwireless.smart.ui.home.bloodsugar.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.home.bloodsugar.bean.BloodSugarDetailBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodsugar/adapter/BloodSugarDetailAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/home/bloodsugar/bean/BloodSugarDetailBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/content/Context;", "context", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "holder", "item", "", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/bloodsugar/bean/BloodSugarDetailBean;)V", "", "a", "Z", "getApp", "()Z", "setApp", "(Z)V", "app", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodSugarDetailAdapter extends BaseQuickAdapter<BloodSugarDetailBean, BaseViewHolder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean app;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BloodSugarDetailAdapter(@NotNull Context context, @NotNull List<BloodSugarDetailBean> data) {
        super(R.layout.recycle_view_blood_sugar_detail, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final boolean getApp() {
        return this.app;
    }

    public final void setApp(boolean z) {
        this.app = z;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull BloodSugarDetailBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.app) {
            holder.setText(R.id.blood_sugar_value, item.getMaxValue() + "mmol/L");
            holder.setText(R.id.blood_sugar_time, String.valueOf(new DateUtil((long) item.getSeconds(), true).getHHmmDate()));
            return;
        }
        long zeroTime = new DateUtil().getZeroTime();
        String str = item.getMinValue() + "-" + item.getMaxValue() + "mmol/L";
        String hHmmDate = new DateUtil(((long) item.getSeconds()) + zeroTime, true).getHHmmDate();
        String hHmmDate2 = new DateUtil(zeroTime + ((long) item.getSeconds()) + 3600, true).getHHmmDate();
        holder.setText(R.id.blood_sugar_value, str);
        holder.setText(R.id.blood_sugar_time, hHmmDate + "-" + hHmmDate2);
    }
}
