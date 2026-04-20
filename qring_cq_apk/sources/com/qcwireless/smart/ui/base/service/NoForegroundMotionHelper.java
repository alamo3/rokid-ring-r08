package com.qcwireless.smart.ui.base.service;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionHelper;", "", "()V", "startNoForegroundDetection", "", "context", "Landroid/content/Context;", "stop", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NoForegroundMotionHelper {
    public static final NoForegroundMotionHelper a = new NoForegroundMotionHelper();

    private NoForegroundMotionHelper() {
    }

    public final void startNoForegroundDetection(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NoForegroundMotionDetector.INSTANCE.start(context);
    }

    public final void stop(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NoForegroundMotionDetector.INSTANCE.stop(context);
        System.out.println((Object) "⏹️ 无前台服务运动检测已停止");
    }
}
