package com.qcwireless.smart.base.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BatteryRsp;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.BatteryLowEvent;
import com.qcwireless.smart.base.lifecycle.QcLifeCycle;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.ui.base.thread.ThreadManager;
import com.qcwireless.smart.ui.base.watch.DeviceReconnect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u000fR\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/base/lifecycle/QcLifeCycle;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "", "isBand", "()Z", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "", "a", "I", "getMCount", "()I", "setMCount", "(I)V", "mCount", "b", "StaticParam", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QcLifeCycle implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static boolean c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int mCount;

    /* JADX INFO: renamed from: com.qcwireless.smart.base.lifecycle.QcLifeCycle$StaticParam, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/base/lifecycle/QcLifeCycle$StaticParam;", "", "()V", "isForeground", "", "()Z", "setForeground", "(Z)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isForeground() {
            return QcLifeCycle.c;
        }

        public final void setForeground(boolean z) {
            QcLifeCycle.c = z;
        }

        private Companion() {
        }
    }

    private final boolean isBand() {
        return !TextUtils.isEmpty(UserConfig.INSTANCE.getInstance().getDeviceAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResumed$lambda$0(BatteryRsp batteryRsp) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setBattery(String.valueOf(batteryRsp.getBatteryValue()));
        companion.getInstance().save();
    }

    public final int getMCount() {
        return this.mCount;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ActivityHelper.a.addActivity(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ActivityHelper.a.removeActivity(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.mCount - 1;
        this.mCount = i;
        if (i == 0) {
            c = false;
            Log.i("QcLifeCycle", "前台到后台----当前是后台");
            ThreadManager.getInstance().setSleepMin();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.mCount + 1;
        this.mCount = i;
        if (i == 1) {
            Log.i("QcLifeCycle", "后台到前台----当前是前台");
            c = true;
            if (BleOperateManager.getInstance().isConnected()) {
                CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.p4.a
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        QcLifeCycle.onActivityResumed$lambda$0((BatteryRsp) baseRspCmd);
                    }
                });
                EventBus.getDefault().post(new BatteryLowEvent());
            }
            if (BleOperateManager.getInstance().isConnected()) {
                return;
            }
            BleOperateManager bleOperateManager = BleOperateManager.getInstance();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            bleOperateManager.setReConnectMac(companion.getInstance().getDeviceAddress());
            DeviceReconnect.INSTANCE.getGetInstance().connectWithScanValidation(companion.getInstance().getDeviceAddress());
            ThreadManager.getInstance().reSetLastConnectTime(3);
            ThreadManager.getInstance().wakeUpNotWait();
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void setMCount(int i) {
        this.mCount = i;
    }
}
