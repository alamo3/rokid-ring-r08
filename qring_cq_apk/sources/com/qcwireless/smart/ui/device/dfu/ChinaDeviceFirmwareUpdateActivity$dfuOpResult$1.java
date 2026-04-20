package com.qcwireless.smart.ui.device.dfu;

import android.os.Handler;
import com.oudmon.ble.base.communication.DfuHandle;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityDeviceFirmwareUpdateChinaBinding;
import com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1", "Lcom/oudmon/ble/base/communication/DfuHandle$IOpResult;", "onActionResult", "", "type", "", "errCode", "onProgress", "percent", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1 implements DfuHandle.IOpResult {
    public final /* synthetic */ ChinaDeviceFirmwareUpdateActivity a;

    public ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1(ChinaDeviceFirmwareUpdateActivity chinaDeviceFirmwareUpdateActivity) {
        this.a = chinaDeviceFirmwareUpdateActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActionResult$lambda$0(ChinaDeviceFirmwareUpdateActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding = this$0.binding;
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding2 = null;
        if (activityDeviceFirmwareUpdateChinaBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateChinaBinding = null;
        }
        activityDeviceFirmwareUpdateChinaBinding.g.setText("100");
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding3 = this$0.binding;
        if (activityDeviceFirmwareUpdateChinaBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceFirmwareUpdateChinaBinding2 = activityDeviceFirmwareUpdateChinaBinding3;
        }
        activityDeviceFirmwareUpdateChinaBinding2.c.setPercentage(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActionResult$lambda$1(ChinaDeviceFirmwareUpdateActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.appDisconnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProgress$lambda$2(ChinaDeviceFirmwareUpdateActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding = this$0.binding;
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding2 = null;
        if (activityDeviceFirmwareUpdateChinaBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateChinaBinding = null;
        }
        activityDeviceFirmwareUpdateChinaBinding.e.setText(this$0.getString(R.string.qc_text_360));
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding3 = this$0.binding;
        if (activityDeviceFirmwareUpdateChinaBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateChinaBinding3 = null;
        }
        activityDeviceFirmwareUpdateChinaBinding3.g.setText(String.valueOf(i));
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding4 = this$0.binding;
        if (activityDeviceFirmwareUpdateChinaBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceFirmwareUpdateChinaBinding2 = activityDeviceFirmwareUpdateChinaBinding4;
        }
        activityDeviceFirmwareUpdateChinaBinding2.c.setPercentage(i);
        this$0.handler.removeCallbacks(this$0.runnable);
        this$0.handler.postDelayed(this$0.runnable, 10000L);
    }

    @Override // com.oudmon.ble.base.communication.DfuHandle.IOpResult
    public void onActionResult(int type, int errCode) {
        if (errCode != 0) {
            final ChinaDeviceFirmwareUpdateActivity chinaDeviceFirmwareUpdateActivity = this.a;
            ThreadExtKt.ktxRunOnUi(this, new Function1<ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1, Unit>() { // from class: com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1$onActionResult$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1 chinaDeviceFirmwareUpdateActivity$dfuOpResult$1) {
                    invoke2(chinaDeviceFirmwareUpdateActivity$dfuOpResult$1);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1 ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                    String string = chinaDeviceFirmwareUpdateActivity.getString(R.string.qc_text_238);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    chinaDeviceFirmwareUpdateActivity.getViewModel().cancelTask();
                    chinaDeviceFirmwareUpdateActivity.finish();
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
        final ChinaDeviceFirmwareUpdateActivity chinaDeviceFirmwareUpdateActivity2 = this.a;
        chinaDeviceFirmwareUpdateActivity2.runOnUiThread(new Runnable() { // from class: com.realsil.sdk.bbpro.n5.e
            @Override // java.lang.Runnable
            public final void run() {
                ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1.onActionResult$lambda$0(chinaDeviceFirmwareUpdateActivity2);
            }
        });
        companion.getGetInstance().setUpdating(0);
        UserConfig.Companion companion2 = UserConfig.INSTANCE;
        companion2.getInstance().setFmVersion("");
        companion2.getInstance().save();
        Handler handler = this.a.handler;
        final ChinaDeviceFirmwareUpdateActivity chinaDeviceFirmwareUpdateActivity3 = this.a;
        handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.n5.f
            @Override // java.lang.Runnable
            public final void run() {
                ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1.onActionResult$lambda$1(chinaDeviceFirmwareUpdateActivity3);
            }
        }, 1000L);
    }

    @Override // com.oudmon.ble.base.communication.DfuHandle.IOpResult
    public void onProgress(final int percent) {
        final ChinaDeviceFirmwareUpdateActivity chinaDeviceFirmwareUpdateActivity = this.a;
        chinaDeviceFirmwareUpdateActivity.runOnUiThread(new Runnable() { // from class: com.realsil.sdk.bbpro.n5.g
            @Override // java.lang.Runnable
            public final void run() {
                ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1.onProgress$lambda$2(chinaDeviceFirmwareUpdateActivity, percent);
            }
        });
    }
}
