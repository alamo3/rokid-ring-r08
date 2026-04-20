package com.qcwireless.smart.ui.base.receiver;

import android.content.Intent;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.util.AppUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.base.event.CameraToastEvent;
import com.qcwireless.smart.base.event.DeviceConfigEvent;
import com.qcwireless.smart.base.event.FirmCheckEvent;
import com.qcwireless.smart.base.event.WatchFaceDownloadEvent;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.device.camera.CameraActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0007"}, d2 = {"parseBleData", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "parseDeviceInfoData", "uuid", "", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class BleCommonDataParseKt {
    public static final void parseBleData(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length != 0 && ((byte) (data[0] & ((byte) (~com.oudmon.ble.base.communication.Constants.m)))) == 2) {
            QCApplication.Companion companion = QCApplication.INSTANCE;
            if (companion.getGetInstance().getUpdating() == 1 || companion.getGetInstance().getUpdating() == 2 || companion.getGetInstance().getUpdating() == 3 || companion.getGetInstance().getUpdating() == 4 || data[1] != 1) {
                return;
            }
            if (AppUtil.isBackground(companion.getCONTEXT()) || AppUtil.isApplicationBroughtToBackground(companion.getCONTEXT())) {
                new NotificationUtils(QJavaApplication.getInstance().getApplication()).initCameraNotification();
            } else {
                if (!PermissionUtilKt.hasCameraPermission(companion.getCONTEXT())) {
                    EventBus.getDefault().post(new CameraToastEvent());
                    return;
                }
                Intent intent = new Intent(companion.getCONTEXT(), (Class<?>) CameraActivity.class);
                intent.addFlags(268435456);
                companion.getCONTEXT().startActivity(intent);
            }
        }
    }

    public static final void parseDeviceInfoData(@NotNull String uuid, @NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(data, "data");
        String str = new String(data, Charsets.UTF_8);
        if (Intrinsics.areEqual(uuid, com.oudmon.ble.base.communication.Constants.f.toString())) {
            XLog.i(str);
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setFmVersion(str);
            companion.getInstance().save();
            EventBus.getDefault().post(new FirmCheckEvent());
            return;
        }
        if (Intrinsics.areEqual(uuid, com.oudmon.ble.base.communication.Constants.g.toString())) {
            UserConfig.Companion companion2 = UserConfig.INSTANCE;
            companion2.getInstance().setHwVersion(str);
            companion2.getInstance().save();
            EventBus.getDefault().post(new WatchFaceDownloadEvent(str));
            EventBus.getDefault().post(new DeviceConfigEvent(str));
            XLog.i(str);
            EventBus.getDefault().post(new FirmCheckEvent());
            BleOperateManager.getInstance().setReady(true);
        }
    }
}
