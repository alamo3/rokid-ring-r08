package com.qcwireless.smart.ui.device.dfu;

import android.os.Handler;
import com.oudmon.ble.base.communication.DfuHandle;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityDeviceFirmwareUpdateBinding;
import com.qcwireless.smart.ui.device.dfu.DeviceFirmwareUpdateActivity$dfuOpResult$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/qcwireless/smart/ui/device/dfu/DeviceFirmwareUpdateActivity$dfuOpResult$1", "Lcom/oudmon/ble/base/communication/DfuHandle$IOpResult;", "onActionResult", "", "type", "", "errCode", "onProgress", "percent", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceFirmwareUpdateActivity$dfuOpResult$1 implements DfuHandle.IOpResult {
    public final /* synthetic */ DeviceFirmwareUpdateActivity a;

    public DeviceFirmwareUpdateActivity$dfuOpResult$1(DeviceFirmwareUpdateActivity deviceFirmwareUpdateActivity) {
        this.a = deviceFirmwareUpdateActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActionResult$lambda$0(DeviceFirmwareUpdateActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityDeviceFirmwareUpdateBinding activityDeviceFirmwareUpdateBinding = this$0.binding;
        ActivityDeviceFirmwareUpdateBinding activityDeviceFirmwareUpdateBinding2 = null;
        if (activityDeviceFirmwareUpdateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateBinding = null;
        }
        activityDeviceFirmwareUpdateBinding.f.setText("100");
        ActivityDeviceFirmwareUpdateBinding activityDeviceFirmwareUpdateBinding3 = this$0.binding;
        if (activityDeviceFirmwareUpdateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceFirmwareUpdateBinding2 = activityDeviceFirmwareUpdateBinding3;
        }
        activityDeviceFirmwareUpdateBinding2.b.setPercentage(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActionResult$lambda$1(DeviceFirmwareUpdateActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.appDisconnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProgress$lambda$2(DeviceFirmwareUpdateActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityDeviceFirmwareUpdateBinding activityDeviceFirmwareUpdateBinding = this$0.binding;
        ActivityDeviceFirmwareUpdateBinding activityDeviceFirmwareUpdateBinding2 = null;
        if (activityDeviceFirmwareUpdateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateBinding = null;
        }
        activityDeviceFirmwareUpdateBinding.d.setText(this$0.getString(R.string.qc_text_360));
        ActivityDeviceFirmwareUpdateBinding activityDeviceFirmwareUpdateBinding3 = this$0.binding;
        if (activityDeviceFirmwareUpdateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateBinding3 = null;
        }
        activityDeviceFirmwareUpdateBinding3.f.setText(String.valueOf(i));
        ActivityDeviceFirmwareUpdateBinding activityDeviceFirmwareUpdateBinding4 = this$0.binding;
        if (activityDeviceFirmwareUpdateBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceFirmwareUpdateBinding2 = activityDeviceFirmwareUpdateBinding4;
        }
        activityDeviceFirmwareUpdateBinding2.b.setPercentage(i);
        this$0.handler.removeCallbacks(this$0.runnable);
        this$0.handler.postDelayed(this$0.runnable, 10000L);
    }

    @Override // com.oudmon.ble.base.communication.DfuHandle.IOpResult
    public void onActionResult(int type, int errCode) {
        if (errCode != 0) {
            final DeviceFirmwareUpdateActivity deviceFirmwareUpdateActivity = this.a;
            ThreadExtKt.ktxRunOnUi(this, new Function1<DeviceFirmwareUpdateActivity$dfuOpResult$1, Unit>() { // from class: com.qcwireless.smart.ui.device.dfu.DeviceFirmwareUpdateActivity$dfuOpResult$1$onActionResult$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DeviceFirmwareUpdateActivity$dfuOpResult$1 deviceFirmwareUpdateActivity$dfuOpResult$1) {
                    invoke2(deviceFirmwareUpdateActivity$dfuOpResult$1);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DeviceFirmwareUpdateActivity$dfuOpResult$1 ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                    String string = deviceFirmwareUpdateActivity.getString(R.string.qc_text_238);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    deviceFirmwareUpdateActivity.getViewModel().cancelTask();
                    deviceFirmwareUpdateActivity.finish();
                }
            });
            return;
        }
        QCApplication.Companion companion = QCApplication.INSTANCE;
        companion.getGetInstance().setUpdating(1);
        DfuHandle dfuHandle = null;
        if (type == 1) {
            DfuHandle dfuHandle2 = this.a.dfuHandle;
            if (dfuHandle2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dfuHandle");
            } else {
                dfuHandle = dfuHandle2;
            }
            dfuHandle.init();
            return;
        }
        if (type == 2) {
            DfuHandle dfuHandle3 = this.a.dfuHandle;
            if (dfuHandle3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dfuHandle");
            } else {
                dfuHandle = dfuHandle3;
            }
            dfuHandle.sendPacket();
            return;
        }
        if (type == 3) {
            DfuHandle dfuHandle4 = this.a.dfuHandle;
            if (dfuHandle4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dfuHandle");
            } else {
                dfuHandle = dfuHandle4;
            }
            dfuHandle.check();
            return;
        }
        if (type != 4) {
            return;
        }
        DfuHandle dfuHandle5 = this.a.dfuHandle;
        if (dfuHandle5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dfuHandle");
        } else {
            dfuHandle = dfuHandle5;
        }
        dfuHandle.endAndRelease();
        this.a.handler.removeCallbacks(this.a.runnable);
        final DeviceFirmwareUpdateActivity deviceFirmwareUpdateActivity2 = this.a;
        deviceFirmwareUpdateActivity2.runOnUiThread(new Runnable() { // from class: com.realsil.sdk.bbpro.n5.j
            @Override // java.lang.Runnable
            public final void run() {
                DeviceFirmwareUpdateActivity$dfuOpResult$1.onActionResult$lambda$0(deviceFirmwareUpdateActivity2);
            }
        });
        companion.getGetInstance().setUpdating(0);
        UserConfig.Companion companion2 = UserConfig.INSTANCE;
        companion2.getInstance().setFmVersion("");
        companion2.getInstance().save();
        Handler handler = this.a.handler;
        final DeviceFirmwareUpdateActivity deviceFirmwareUpdateActivity3 = this.a;
        handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.n5.k
            @Override // java.lang.Runnable
            public final void run() {
                DeviceFirmwareUpdateActivity$dfuOpResult$1.onActionResult$lambda$1(deviceFirmwareUpdateActivity3);
            }
        }, 1000L);
    }

    @Override // com.oudmon.ble.base.communication.DfuHandle.IOpResult
    public void onProgress(final int percent) {
        final DeviceFirmwareUpdateActivity deviceFirmwareUpdateActivity = this.a;
        deviceFirmwareUpdateActivity.runOnUiThread(new Runnable() { // from class: com.realsil.sdk.bbpro.n5.l
            @Override // java.lang.Runnable
            public final void run() {
                DeviceFirmwareUpdateActivity$dfuOpResult$1.onProgress$lambda$2(deviceFirmwareUpdateActivity, percent);
            }
        });
    }
}
