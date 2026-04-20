package com.qcwireless.smart.ui.base.util;

import android.text.TextUtils;
import com.qcwireless.smart.base.pref.UserConfig;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"isSameDevice", "", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SameDeviceUtilKt {
    public static final boolean isSameDevice() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String deviceAddress = companion.getInstance().getDeviceAddress();
        String lastDeviceAddress = companion.getInstance().getLastDeviceAddress();
        if (TextUtils.isEmpty(deviceAddress)) {
            return false;
        }
        return StringsKt.equals$default(deviceAddress, lastDeviceAddress, false, 2, null);
    }
}
