package com.qcwireless.smart.ui.device.touch;

import android.widget.TextView;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityGestureBinding;
import com.qcwireless.smart.ui.device.touch.adapter.RevisionAdapter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/device/touch/RingGestureActivity;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class RingGestureActivity$initData$1$1 extends Lambda implements Function1<RingGestureActivity, Unit> {
    final /* synthetic */ TouchControlResp $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RingGestureActivity$initData$1$1(TouchControlResp touchControlResp) {
        super(1);
        this.$it = touchControlResp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(TouchControlResp touchControlResp) {
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RingGestureActivity ringGestureActivity) {
        invoke2(ringGestureActivity);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RingGestureActivity ktxRunOnUi) {
        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
        ktxRunOnUi.currStrength = this.$it.getStrength();
        if (ktxRunOnUi.currStrength == 0) {
            ktxRunOnUi.currStrength = 1;
        }
        ActivityGestureBinding activityGestureBinding = ktxRunOnUi.binding;
        RevisionAdapter revisionAdapter = null;
        if (activityGestureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGestureBinding = null;
        }
        TextView textView = activityGestureBinding.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = ktxRunOnUi.getString(R.string.ring_text_mine_2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(ktxRunOnUi.currStrength)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        RevisionAdapter revisionAdapter2 = ktxRunOnUi.adapter;
        if (revisionAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            revisionAdapter = revisionAdapter2;
        }
        revisionAdapter.notifyDataSetChanged();
        if (ktxRunOnUi.appType != 0) {
            CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(0, true, 0, QJavaApplication.getInstance().getTouchSleepTime()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.device.touch.a
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    RingGestureActivity$initData$1$1.invoke$lambda$0((TouchControlResp) baseRspCmd);
                }
            });
        }
    }
}
