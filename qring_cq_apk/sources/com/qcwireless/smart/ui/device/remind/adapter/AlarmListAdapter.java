package com.qcwireless.smart.ui.device.remind.adapter;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.bean.device.AlarmBean;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import com.qcwireless.smart.ui.device.remind.adapter.AlarmListAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/base/bean/device/AlarmBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/content/Context;", "context", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter$InitListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "initListener", "(Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter$InitListener;)V", "holder", "item", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/base/bean/device/AlarmBean;)V", "a", "Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter$InitListener;", "InitListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlarmListAdapter extends BaseQuickAdapter<AlarmBean, BaseViewHolder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public InitListener listener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter$InitListener;", "", "onCheckChange", "", "position", "", "checked", "", "onDeleteItem", "onItemClickListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface InitListener {
        void onCheckChange(int position, boolean checked);

        void onDeleteItem(int position);

        void onItemClickListener(int position);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlarmListAdapter(@NotNull Context context, @NotNull List<AlarmBean> data) {
        super(R.layout.recycleview_item_alarm, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(AlarmListAdapter this$0, int i, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (compoundButton.isPressed()) {
            InitListener initListener = this$0.listener;
            if (initListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                initListener = null;
            }
            initListener.onCheckChange(i, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(AlarmListAdapter this$0, AlarmBean item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        int itemPosition = this$0.getItemPosition(item);
        InitListener initListener = this$0.listener;
        if (initListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            initListener = null;
        }
        initListener.onDeleteItem(itemPosition);
    }

    public final void initListener(@NotNull InitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final AlarmBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final int itemPosition = getItemPosition(item);
        QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) holder.getView(R.id.alarm_detail);
        Button button = (Button) holder.getView(R.id.btn_delete);
        qSettingItemWithClickSystem.setLeftText(DateUtil.dayMinToStr(item.getTime()));
        qSettingItemWithClickSystem.setLeftSubText(item.getTitle());
        qSettingItemWithClickSystem.setmOnLSettingItemWithClick(new QSettingItemWithClickSystem.OnLSettingItemWithClickSystem() { // from class: com.qcwireless.smart.ui.device.remind.adapter.AlarmListAdapter.convert.1
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem.OnLSettingItemWithClickSystem
            public void click(int id, boolean isChecked) {
                InitListener initListener = AlarmListAdapter.this.listener;
                if (initListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    initListener = null;
                }
                initListener.onItemClickListener(itemPosition);
            }
        });
        qSettingItemWithClickSystem.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.z5.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AlarmListAdapter.convert$lambda$0(this.a, itemPosition, compoundButton, z);
            }
        });
        qSettingItemWithClickSystem.setChecked(item.getSwitch());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlarmListAdapter.convert$lambda$1(this.a, item, view);
            }
        });
    }
}
