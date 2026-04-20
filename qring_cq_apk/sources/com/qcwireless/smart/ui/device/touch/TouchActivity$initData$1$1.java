package com.qcwireless.smart.ui.device.touch;

import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityTouchBinding;
import com.qcwireless.smart.ui.device.touch.adapter.RevisionAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/device/touch/TouchActivity;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class TouchActivity$initData$1$1 extends Lambda implements Function1<TouchActivity, Unit> {
    public static final TouchActivity$initData$1$1 INSTANCE = new TouchActivity$initData$1$1();

    public TouchActivity$initData$1$1() {
        super(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(TouchControlResp touchControlResp) {
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TouchActivity touchActivity) {
        invoke2(touchActivity);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull TouchActivity ktxRunOnUi) {
        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
        ActivityTouchBinding activityTouchBinding = ktxRunOnUi.binding;
        RevisionAdapter revisionAdapter = null;
        if (activityTouchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding = null;
        }
        activityTouchBinding.f.setText(ktxRunOnUi.getString(R.string.ring_text_mine_180, String.valueOf(ktxRunOnUi.sleepMin)));
        if (ktxRunOnUi.appType != 0) {
            CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(0, false, 0, 0), new ICommandResponse() { // from class: com.qcwireless.smart.ui.device.touch.b
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    TouchActivity$initData$1$1.invoke$lambda$0((TouchControlResp) baseRspCmd);
                }
            });
        }
        RevisionAdapter revisionAdapter2 = ktxRunOnUi.adapter;
        if (revisionAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            revisionAdapter = revisionAdapter2;
        }
        revisionAdapter.notifyDataSetChanged();
    }
}
