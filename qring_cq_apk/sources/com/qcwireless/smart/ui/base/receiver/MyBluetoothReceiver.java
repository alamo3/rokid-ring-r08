package com.qcwireless.smart.ui.base.receiver;

import android.bluetooth.BluetoothDevice;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BatteryRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.receiver.MyBluetoothReceiver;
import com.qcwireless.smart.ui.base.watch.DeviceCmdInit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0002J&\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/base/receiver/MyBluetoothReceiver;", "Lcom/oudmon/ble/base/bluetooth/QCBluetoothCallbackCloneReceiver;", "()V", "bleStatus", "", "status", "", "newState", "connectStatue", "device", "Landroid/bluetooth/BluetoothDevice;", "connected", "", "initCmd", "onCharacteristicChange", "address", "", "uuid", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "onCharacteristicRead", "onServiceDiscovered", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MyBluetoothReceiver extends QCBluetoothCallbackCloneReceiver {
    /* JADX INFO: Access modifiers changed from: private */
    public final void initCmd() {
        XLog.i("initCmd");
        CommandHandle.getInstance().execReadCmd(CommandHandle.getInstance().getReadHwRequest());
        CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.w4.f
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MyBluetoothReceiver.initCmd$lambda$0((BatteryRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().execReadCmd(CommandHandle.getInstance().getReadFmRequest());
        DeviceCmdInit.INSTANCE.getGetInstance().initDeviceSetting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCmd$lambda$0(BatteryRsp batteryRsp) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setBattery(String.valueOf(batteryRsp.getBatteryValue()));
        companion.getInstance().save();
    }

    @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
    public void bleStatus(int status, int newState) {
        super.bleStatus(status, newState);
    }

    @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
    public void connectStatue(@Nullable BluetoothDevice device, boolean connected) {
        if (device == null || !connected) {
            EventBus.getDefault().post(new BluetoothEvent(false));
            return;
        }
        if (device.getName() != null) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            UserConfig companion2 = companion.getInstance();
            String name = device.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            companion2.setDeviceName(name);
            UserConfig companion3 = companion.getInstance();
            String name2 = device.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            companion3.setDeviceNameNoClear(name2);
        }
        PreUtil.putString("com.qc.Action_Device_Address", device.getAddress());
        UserConfig.Companion companion4 = UserConfig.INSTANCE;
        UserConfig companion5 = companion4.getInstance();
        String address = device.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        companion5.setDeviceAddress(address);
        if (!StringsKt.equals(device.getAddress(), companion4.getInstance().getDeviceAddressNoClear(), true)) {
            companion4.getInstance().setGoogleFitLastInfo("");
            companion4.getInstance().save();
        }
        UserConfig companion6 = companion4.getInstance();
        String address2 = device.getAddress();
        Intrinsics.checkNotNullExpressionValue(address2, "getAddress(...)");
        companion6.setDeviceAddressNoClear(address2);
        companion4.getInstance().setWeatherToDeviceLastTime(0);
        companion4.getInstance().setLastTenMinSyncTime(((long) 600) + new DateUtil().getUnixTimestamp());
        companion4.getInstance().save();
    }

    @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
    public void onCharacteristicChange(@Nullable String address, @Nullable String uuid, @Nullable final byte[] data) {
        if (data != null) {
            ThreadExtKt.ktxRunOnBgSingleBle(this, new Function1<MyBluetoothReceiver, Unit>() { // from class: com.qcwireless.smart.ui.base.receiver.MyBluetoothReceiver.onCharacteristicChange.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MyBluetoothReceiver myBluetoothReceiver) {
                    invoke2(myBluetoothReceiver);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MyBluetoothReceiver ktxRunOnBgSingleBle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingleBle, "$this$ktxRunOnBgSingleBle");
                    BleCommonDataParseKt.parseBleData(data);
                }
            });
        }
    }

    @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
    public void onCharacteristicRead(@Nullable final String uuid, @Nullable final byte[] data) {
        if (uuid == null || data == null) {
            return;
        }
        ThreadExtKt.ktxRunOnBgSingleBle(this, new Function1<MyBluetoothReceiver, Unit>() { // from class: com.qcwireless.smart.ui.base.receiver.MyBluetoothReceiver.onCharacteristicRead.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyBluetoothReceiver myBluetoothReceiver) {
                invoke2(myBluetoothReceiver);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MyBluetoothReceiver ktxRunOnBgSingleBle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleBle, "$this$ktxRunOnBgSingleBle");
                BleCommonDataParseKt.parseDeviceInfoData(uuid, data);
            }
        });
    }

    @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
    public void onServiceDiscovered() {
        ThreadExtKt.ktxRunOnBgSingleBle(this, new Function1<MyBluetoothReceiver, Unit>() { // from class: com.qcwireless.smart.ui.base.receiver.MyBluetoothReceiver.onServiceDiscovered.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyBluetoothReceiver myBluetoothReceiver) {
                invoke2(myBluetoothReceiver);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MyBluetoothReceiver ktxRunOnBgSingleBle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleBle, "$this$ktxRunOnBgSingleBle");
                LargeDataHandler.getInstance().initEnable();
                EventBus.getDefault().post(new BluetoothEvent(true));
                ktxRunOnBgSingleBle.initCmd();
            }
        });
    }
}
