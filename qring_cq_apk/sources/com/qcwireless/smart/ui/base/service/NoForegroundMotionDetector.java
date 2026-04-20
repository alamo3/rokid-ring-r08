package com.qcwireless.smart.ui.base.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.service.NoForegroundMotionDetector;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0004\n\u0002\b\b*\u0002^b\u0018\u0000 f2\u00020\u0001:\u0002ghB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J)\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J!\u0010!\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00040\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u001f¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*0)¢\u0006\u0004\b+\u0010,R\u0018\u00100\u001a\u00060-R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u0010=\u001a\b\u0018\u000109R\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010'\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010M\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010HR\u0016\u0010O\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010HR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010CR\u0016\u0010[\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010RR\u0014\u0010]\u001a\u00020P8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010RR\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006i"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector;", "Landroid/app/Service;", "<init>", "()V", "", "startSensorDetection", "setupSystemEventListener", "startKeepAliveMonitoring", "startKeepAliveMode", "keepServiceAlive", "checkSensorHealth", "checkAndRestartSensor", "setupWakeLock", "", "contentText", "showNotification", "(Ljava/lang/String;)V", "cleanup", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Lkotlin/Function1;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnMotionChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "", "value", "setThreshold", "(F)V", "isMoving", "()Z", "", "", "getSensorStatus", "()Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$MotionBinder;", "a", "Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$MotionBinder;", "binder", "Landroid/hardware/SensorManager;", "b", "Landroid/hardware/SensorManager;", "sensorManager", "Landroid/hardware/Sensor;", "c", "Landroid/hardware/Sensor;", "accelerometer", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "d", "Landroid/os/PowerManager$WakeLock;", "wakeLock", "Ljava/util/concurrent/ScheduledExecutorService;", "e", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "f", "Z", "g", "Lkotlin/jvm/functions/Function1;", "onMotionChanged", "h", "F", "threshold", "i", "lastX", "j", "lastY", "k", "lastZ", "", "l", "J", "lastSensorTime", "Landroid/content/BroadcastReceiver;", "m", "Landroid/content/BroadcastReceiver;", "keepAliveReceiver", "n", "isScreenOn", "o", "lastReportTime", "p", "REPORT_INTERVAL", "com/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$sensorListener$1", "q", "Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$sensorListener$1;", "sensorListener", "com/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$systemEventReceiver$1", "r", "Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$systemEventReceiver$1;", "systemEventReceiver", "s", "Companion", "MotionBinder", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NoForegroundMotionDetector extends Service {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SensorManager sensorManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Sensor accelerometer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PowerManager.WakeLock wakeLock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ScheduledExecutorService executor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isMoving;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Function1 onMotionChanged;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float lastX;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float lastY;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float lastZ;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long lastSensorTime;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public BroadcastReceiver keepAliveReceiver;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long lastReportTime;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MotionBinder binder = new MotionBinder();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float threshold = 0.1f;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isScreenOn = true;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final long REPORT_INTERVAL = 10000;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final NoForegroundMotionDetector$sensorListener$1 sensorListener = new SensorEventListener() { // from class: com.qcwireless.smart.ui.base.service.NoForegroundMotionDetector$sensorListener$1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(@NotNull SensorEvent event) {
            float f;
            float f2;
            Intrinsics.checkNotNullParameter(event, "event");
            this.a.lastSensorTime = System.currentTimeMillis();
            float[] fArr = event.values;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[2];
            float fAbs = Math.abs(f3 - this.a.lastX) + Math.abs(f4 - this.a.lastY) + Math.abs(f5 - this.a.lastZ);
            boolean z = fAbs > this.a.threshold;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.a.lastReportTime >= this.a.REPORT_INTERVAL) {
                this.a.lastReportTime = jCurrentTimeMillis;
                if (z) {
                    QCApplication.INSTANCE.getGetInstance().setStillTime(0);
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fAbs)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                QCApplication.Companion companion = QCApplication.INSTANCE;
                XLog.i("运动状态： moving=" + z + ", delta=" + str + "---静默时间：" + companion.getGetInstance().getStillTime() + "屏幕状态：" + companion.getGetInstance().getScreenOn());
                FileUtils fileUtils = FileUtils.a;
                String y_m_d_h_m_s = new DateUtil().getY_M_D_H_M_S();
                String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fAbs)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                f = f5;
                f2 = f4;
                String str3 = y_m_d_h_m_s + "---运动状态： moving=" + z + ", delta=" + str2 + "---静默时间：" + companion.getGetInstance().getStillTime() + "屏幕状态：" + companion.getGetInstance().getScreenOn();
                String absolutePath = fileUtils.getLogDirFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                fileUtils.writeToFile(str3, absolutePath, new DateUtil().getY_M_D() + "_sleep.txt");
                Function1 function1 = this.a.onMotionChanged;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
                String str4 = z ? "检测到运动" : "设备静止";
                this.a.showNotification(GlobalKt.getAppName(companion.getCONTEXT()));
                String str5 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fAbs)}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                System.out.println((Object) ("📱 " + str4 + " - 变化值: " + str5));
            } else {
                f = f5;
                f2 = f4;
            }
            this.a.lastX = f3;
            this.a.lastY = f2;
            this.a.lastZ = f;
        }
    };

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final NoForegroundMotionDetector$systemEventReceiver$1 systemEventReceiver = new BroadcastReceiver() { // from class: com.qcwireless.smart.ui.base.service.NoForegroundMotionDetector$systemEventReceiver$1
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                switch (action.hashCode()) {
                    case -2128145023:
                        if (action.equals("android.intent.action.SCREEN_OFF")) {
                            this.a.isScreenOn = false;
                            System.out.println((Object) "📱 屏幕熄灭 - 启动保活模式");
                            this.a.startKeepAliveMode();
                            break;
                        }
                        break;
                    case -1538406691:
                        if (action.equals("android.intent.action.BATTERY_CHANGED")) {
                            this.a.keepServiceAlive();
                            break;
                        }
                        break;
                    case -1513032534:
                        if (action.equals("android.intent.action.TIME_TICK")) {
                            this.a.checkSensorHealth();
                            break;
                        }
                        break;
                    case -1454123155:
                        if (action.equals("android.intent.action.SCREEN_ON")) {
                            this.a.isScreenOn = true;
                            System.out.println((Object) "📱 屏幕点亮 - 检查传感器状态");
                            this.a.checkAndRestartSensor();
                        }
                        break;
                }
            }
        }
    };

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "stop", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                context.startService(new Intent(context, (Class<?>) NoForegroundMotionDetector.class));
                System.out.println((Object) "🚀 无前台服务运动检测启动成功");
            } catch (Exception e) {
                System.out.println((Object) ("❌ 服务启动失败: " + e.getMessage()));
            }
        }

        public final void stop(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.stopService(new Intent(context, (Class<?>) NoForegroundMotionDetector.class));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector$MotionBinder;", "Landroid/os/Binder;", "(Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector;)V", "getService", "Lcom/qcwireless/smart/ui/base/service/NoForegroundMotionDetector;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MotionBinder extends Binder {
        public MotionBinder() {
        }

        @NotNull
        /* JADX INFO: renamed from: getService, reason: from getter */
        public final NoForegroundMotionDetector getC() {
            return NoForegroundMotionDetector.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndRestartSensor() {
        try {
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                sensorManager = null;
            }
            sensorManager.unregisterListener(this.sensorListener);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.y4.b
                @Override // java.lang.Runnable
                public final void run() {
                    NoForegroundMotionDetector.checkAndRestartSensor$lambda$4(this.a);
                }
            }, 1000L);
        } catch (Exception e) {
            System.out.println((Object) ("重启传感器失败: " + e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndRestartSensor$lambda$4(NoForegroundMotionDetector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startSensorDetection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkSensorHealth() {
        if (System.currentTimeMillis() - this.lastSensorTime > 120000) {
            System.out.println((Object) "⚠️ 传感器长时间无响应，重启传感器");
            checkAndRestartSensor();
        }
    }

    private final void cleanup() {
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        sensorManager.unregisterListener(this.sensorListener);
        BroadcastReceiver broadcastReceiver = this.keepAliveReceiver;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (Exception unused) {
                System.out.println((Object) "注销系统事件监听失败");
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        wakeLock.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void keepServiceAlive() {
        try {
            if (this.isMoving) {
                showNotification(GlobalKt.getString(R.string.ring_text_mine_203));
            } else {
                showNotification(GlobalKt.getString(R.string.ring_text_mine_204));
            }
            sendBroadcast(new Intent("com.example.sdk.KEEP_ALIVE"));
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock == null || !wakeLock.isHeld()) {
                setupWakeLock();
            }
        } catch (Exception e) {
            System.out.println((Object) ("保活操作失败: " + e.getMessage()));
        }
    }

    private final void setupSystemEventListener() {
        this.keepAliveReceiver = this.systemEventReceiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        registerReceiver(this.keepAliveReceiver, intentFilter);
        System.out.println((Object) "✅ 系统事件监听已启动");
    }

    private final void setupWakeLock() {
        try {
            Object systemService = getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager powerManager = (PowerManager) systemService;
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "NoForegroundMotion::WakeLock");
            this.wakeLock = wakeLockNewWakeLock;
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.acquire();
            }
            System.out.println((Object) "🔋 WakeLock已申请");
        } catch (Exception e) {
            System.out.println((Object) ("❌ WakeLock申请失败: " + e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNotification(String contentText) {
        try {
            new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
        } catch (Exception e) {
            System.out.println((Object) ("显示通知失败: " + e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startKeepAliveMode() {
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: com.realsil.sdk.bbpro.y4.c
                @Override // java.lang.Runnable
                public final void run() {
                    NoForegroundMotionDetector.startKeepAliveMode$lambda$3(this.a);
                }
            }, 0L, 15L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startKeepAliveMode$lambda$3(NoForegroundMotionDetector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isScreenOn) {
            return;
        }
        this$0.keepServiceAlive();
        if (System.currentTimeMillis() - this$0.lastSensorTime > 60000) {
            System.out.println((Object) "⚠️ 传感器可能已停止，尝试重启");
            this$0.checkAndRestartSensor();
        }
    }

    private final void startKeepAliveMonitoring() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.executor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        if (scheduledExecutorServiceNewSingleThreadScheduledExecutor != null) {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new Runnable() { // from class: com.realsil.sdk.bbpro.y4.a
                @Override // java.lang.Runnable
                public final void run() {
                    NoForegroundMotionDetector.startKeepAliveMonitoring$lambda$2(this.a);
                }
            }, 0L, 30L, TimeUnit.SECONDS);
        }
        System.out.println((Object) "💓 保活监控已启动");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startKeepAliveMonitoring$lambda$2(NoForegroundMotionDetector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.keepServiceAlive();
            this$0.checkSensorHealth();
        } catch (Exception e) {
            System.out.println((Object) ("保活监控异常: " + e.getMessage()));
        }
    }

    private final void startSensorDetection() {
        Sensor sensor = this.accelerometer;
        if (sensor != null) {
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                sensorManager = null;
            }
            if (!sensorManager.registerListener(this.sensorListener, sensor, 1)) {
                System.out.println((Object) "❌ 加速度传感器启动失败");
            } else {
                System.out.println((Object) "✅ 加速度传感器已启动");
                this.lastSensorTime = System.currentTimeMillis();
            }
        }
    }

    @NotNull
    public final Map<String, Object> getSensorStatus() {
        Pair pair = TuplesKt.to("运动状态", Boolean.valueOf(this.isMoving));
        Pair pair2 = TuplesKt.to("屏幕状态", this.isScreenOn ? "亮屏" : "灭屏");
        Pair pair3 = TuplesKt.to("最后传感器数据时间", Long.valueOf(this.lastSensorTime));
        PowerManager.WakeLock wakeLock = this.wakeLock;
        return MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to("WakeLock状态", Boolean.valueOf(wakeLock != null ? wakeLock.isHeld() : false)), TuplesKt.to("检测阈值", Float.valueOf(this.threshold)));
    }

    /* JADX INFO: renamed from: isMoving, reason: from getter */
    public final boolean getIsMoving() {
        return this.isMoving;
    }

    @Override // android.app.Service
    @NotNull
    public IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Object systemService = getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        this.accelerometer = defaultSensor;
        if (defaultSensor == null) {
            System.out.println((Object) "❌ 设备不支持加速度传感器");
            stopSelf();
            return;
        }
        setupWakeLock();
        setupSystemEventListener();
        startSensorDetection();
        startKeepAliveMonitoring();
        String string = getString(R.string.ring_text_mine_202);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showNotification(string);
        PrintStream printStream = System.out;
        printStream.println((Object) "🚀 无前台服务运动检测器启动");
        printStream.println((Object) "💡 使用普通服务 + 多重保活策略");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        cleanup();
        System.out.println((Object) "🛑 无前台服务运动检测器停止");
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        return 1;
    }

    public final void setOnMotionChangedListener(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMotionChanged = listener;
    }

    public final void setThreshold(float value) {
        this.threshold = value;
        System.out.println((Object) ("🎚️ 阈值设置为: " + value));
    }
}
