package com.qcwireless.smart.ui.plate.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/plate/util/NetworkChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/qcwireless/smart/ui/plate/util/NetworkChangeReceiver$CallBackNetWork;", "callBackNetWork", "setCallBackNetWork", "(Lcom/qcwireless/smart/ui/plate/util/NetworkChangeReceiver$CallBackNetWork;)V", "", "a", "Ljava/lang/String;", "TAG", "", "b", "I", "typeName", "c", "Lcom/qcwireless/smart/ui/plate/util/NetworkChangeReceiver$CallBackNetWork;", "CallBackNetWork", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NetworkChangeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String TAG = "NetworkChangeReceiver";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int typeName = 1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CallBackNetWork callBackNetWork;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/plate/util/NetworkChangeReceiver$CallBackNetWork;", "", "callBack", "", "str", "", "(Ljava/lang/Integer;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface CallBackNetWork {
        void callBack(@Nullable Integer str);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            this.typeName = 0;
            CallBackNetWork callBackNetWork = this.callBackNetWork;
            if (callBackNetWork != null) {
                Intrinsics.checkNotNull(callBackNetWork);
                callBackNetWork.callBack(Integer.valueOf(this.typeName));
                return;
            }
            return;
        }
        if (activeNetworkInfo.getType() == 1) {
            this.typeName = 2;
        } else if (activeNetworkInfo.getType() == 0) {
            this.typeName = 3;
        }
        CallBackNetWork callBackNetWork2 = this.callBackNetWork;
        if (callBackNetWork2 != null) {
            Intrinsics.checkNotNull(callBackNetWork2);
            callBackNetWork2.callBack(Integer.valueOf(this.typeName));
        }
    }

    public final void setCallBackNetWork(@Nullable CallBackNetWork callBackNetWork) {
        this.callBackNetWork = callBackNetWork;
    }
}
