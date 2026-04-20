package com.qcwireless.smart.ui.base.util;

import android.net.TrafficStats;
import com.qcwireless.smart.QCApplication;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/base/util/NetSpeedUtils;", "", "<init>", "()V", "", "calculateNetSpeed", "", "getTotalReceiveBytes", "()J", "getTotalTransferBytes", "startMeasuringNetSpeed", "stopMeasuringNetSpeed", "Lcom/qcwireless/smart/ui/base/util/NetSpeedUtils$NetSpeedCallback;", "b", "Lcom/qcwireless/smart/ui/base/util/NetSpeedUtils$NetSpeedCallback;", "getNetSpeedCallback", "()Lcom/qcwireless/smart/ui/base/util/NetSpeedUtils$NetSpeedCallback;", "setNetSpeedCallback", "(Lcom/qcwireless/smart/ui/base/util/NetSpeedUtils$NetSpeedCallback;)V", "netSpeedCallback", "Ljava/util/Timer;", "c", "Ljava/util/Timer;", "timer", "Ljava/util/TimerTask;", "d", "Ljava/util/TimerTask;", "timerTask", "e", "J", "lastTotalReceiveBytes", "f", "lastTotalTransferBytes", "NetSpeedCallback", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetSpeedUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetSpeedUtils.kt\ncom/qcwireless/smart/ui/base/util/NetSpeedUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n"})
public final class NetSpeedUtils {
    public static final NetSpeedUtils a = new NetSpeedUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static NetSpeedCallback netSpeedCallback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static Timer timer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static TimerTask timerTask;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static long lastTotalReceiveBytes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static long lastTotalTransferBytes;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/base/util/NetSpeedUtils$NetSpeedCallback;", "", "onNetSpeedChange", "", "downloadSpeed", "", "uploadSpeed", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface NetSpeedCallback {
        void onNetSpeedChange(@NotNull String downloadSpeed, @NotNull String uploadSpeed);
    }

    private NetSpeedUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calculateNetSpeed() {
        QCApplication.INSTANCE.getCONTEXT();
        NetSpeedUtils netSpeedUtils = a;
        long totalReceiveBytes = netSpeedUtils.getTotalReceiveBytes();
        long totalTransferBytes = netSpeedUtils.getTotalTransferBytes();
        long j = totalReceiveBytes - lastTotalReceiveBytes;
        long j2 = totalTransferBytes - lastTotalTransferBytes;
        lastTotalReceiveBytes = totalReceiveBytes;
        lastTotalTransferBytes = totalTransferBytes;
        NetSpeedCallback netSpeedCallback2 = netSpeedCallback;
        if (netSpeedCallback2 != null) {
            netSpeedCallback2.onNetSpeedChange(j + " kb/s", j2 + " kb/s");
        }
    }

    @Nullable
    public final NetSpeedCallback getNetSpeedCallback() {
        return netSpeedCallback;
    }

    public final long getTotalReceiveBytes() {
        long uidRxBytes = TrafficStats.getUidRxBytes(QCApplication.INSTANCE.getCONTEXT().getApplicationInfo().uid);
        if (uidRxBytes == -1) {
            return 0L;
        }
        return uidRxBytes / ((long) EqConstants.CodeIndex.REALTIME_EQ_2);
    }

    public final long getTotalTransferBytes() {
        long uidTxBytes = TrafficStats.getUidTxBytes(QCApplication.INSTANCE.getCONTEXT().getApplicationInfo().uid);
        if (uidTxBytes == -1) {
            return 0L;
        }
        return uidTxBytes / ((long) EqConstants.CodeIndex.REALTIME_EQ_2);
    }

    public final void setNetSpeedCallback(@Nullable NetSpeedCallback netSpeedCallback2) {
        netSpeedCallback = netSpeedCallback2;
    }

    public final void startMeasuringNetSpeed() {
        if (timer == null && timerTask == null) {
            timer = new Timer();
            TimerTask timerTask2 = new TimerTask() { // from class: com.qcwireless.smart.ui.base.util.NetSpeedUtils.startMeasuringNetSpeed.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    NetSpeedUtils.a.calculateNetSpeed();
                }
            };
            timerTask = timerTask2;
            Timer timer2 = timer;
            if (timer2 != null) {
                timer2.schedule(timerTask2, 0L, 1000L);
            }
        }
    }

    public final void stopMeasuringNetSpeed() {
        TimerTask timerTask2 = timerTask;
        if (timerTask2 != null) {
            timerTask2.cancel();
        }
        timerTask = null;
        Timer timer2 = timer;
        if (timer2 != null) {
            timer2.cancel();
        }
        timer = null;
    }
}
