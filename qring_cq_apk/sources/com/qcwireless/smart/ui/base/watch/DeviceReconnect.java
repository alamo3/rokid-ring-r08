package com.qcwireless.smart.ui.base.watch;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.qcwireless.smart.base.pref.UserConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/base/watch/DeviceReconnect;", "", "<init>", "()V", "", "macAddress", "", "connectWithScanValidation", "(Ljava/lang/String;)V", "a", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceReconnect {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy b = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<DeviceReconnect>() { // from class: com.qcwireless.smart.ui.base.watch.DeviceReconnect$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DeviceReconnect invoke() {
            return new DeviceReconnect(null);
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/watch/DeviceReconnect$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/watch/DeviceReconnect;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/watch/DeviceReconnect;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceReconnect getGetInstance() {
            return (DeviceReconnect) DeviceReconnect.b.getValue();
        }

        private Companion() {
        }
    }

    public /* synthetic */ DeviceReconnect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void connectWithScanValidation(@Nullable String macAddress) {
        String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
        if (deviceAddress == null || deviceAddress.length() == 0) {
            XLog.i("手环已经解绑,不用重连");
        } else {
            BleOperateManager.getInstance().connectDirectly(macAddress);
        }
    }

    private DeviceReconnect() {
    }
}
