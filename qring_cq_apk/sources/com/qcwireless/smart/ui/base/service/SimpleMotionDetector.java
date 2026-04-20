package com.qcwireless.smart.ui.base.service;

import android.R;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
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
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.view.GlobalKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\b*\u0001f\u0018\u0000 j2\u00020\u0001:\u0002klB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J)\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0003J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000bR\u0018\u0010-\u001a\u00060*R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010B\u001a\b\u0018\u00010>R\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\t0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\t0G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010)\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0016\u0010T\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010MR\u0016\u0010V\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010MR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010PR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006m"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector;", "Landroid/app/Service;", "<init>", "()V", "", "startForeground", "setupBackgroundThread", "setupScreenStateListener", "unregisterScreenReceiver", "", "isScreenOn", "()Z", "acquireWakeLock", "releaseWakeLock", "cleanup", "createNotificationChannel", "", "contentText", "Landroid/app/Notification;", "createNotification", "(Ljava/lang/String;)Landroid/app/Notification;", "updateNotification", "(Ljava/lang/String;)V", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "", "threshold", "startDetection", "(F)V", "stopDetection", "getCurrentMotionState", "isRunning", "Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector$MotionBinder;", "a", "Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector$MotionBinder;", "binder", "Landroid/hardware/SensorManager;", "b", "Landroid/hardware/SensorManager;", "sensorManager", "Landroid/hardware/Sensor;", "c", "Landroid/hardware/Sensor;", "accelerometer", "Landroid/os/HandlerThread;", "d", "Landroid/os/HandlerThread;", "sensorThread", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "sensorHandler", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "f", "Landroid/os/PowerManager$WakeLock;", "wakeLock", "Lkotlinx/coroutines/flow/MutableStateFlow;", "g", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_isMoving", "Lkotlinx/coroutines/flow/StateFlow;", "h", "Lkotlinx/coroutines/flow/StateFlow;", "isMoving", "()Lkotlinx/coroutines/flow/StateFlow;", "i", "F", "motionThreshold", "j", "Z", "k", "lastX", "l", "lastY", "m", "lastZ", "", "n", "J", "lastUpdateTime", "o", "Ljava/lang/String;", "CHANNEL_ID", "p", "I", "NOTIFICATION_ID", "Landroid/content/BroadcastReceiver;", "q", "Landroid/content/BroadcastReceiver;", "screenReceiver", "r", "com/qcwireless/smart/ui/base/service/SimpleMotionDetector$sensorListener$1", "s", "Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector$sensorListener$1;", "sensorListener", "t", "Companion", "MotionBinder", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SimpleMotionDetector extends Service {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MotionBinder binder = new MotionBinder();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SensorManager sensorManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Sensor accelerometer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public HandlerThread sensorThread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Handler sensorHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PowerManager.WakeLock wakeLock;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableStateFlow _isMoving;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final StateFlow isMoving;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float motionThreshold;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isRunning;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float lastX;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float lastY;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public float lastZ;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public long lastUpdateTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String CHANNEL_ID;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int NOTIFICATION_ID;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public BroadcastReceiver screenReceiver;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean isScreenOn;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SimpleMotionDetector$sensorListener$1 sensorListener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector$Companion;", "", "()V", "ACTION_START", "", "ACTION_STOP", "startService", "", "context", "Landroid/content/Context;", "stopService", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startService(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SimpleMotionDetector.class);
            intent.setAction("com.example.sdk.START_MOTION_DETECTION");
            context.startForegroundService(intent);
        }

        public final void stopService(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SimpleMotionDetector.class);
            intent.setAction("com.example.sdk.STOP_MOTION_DETECTION");
            context.startService(intent);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector$MotionBinder;", "Landroid/os/Binder;", "(Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector;)V", "getService", "Lcom/qcwireless/smart/ui/base/service/SimpleMotionDetector;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MotionBinder extends Binder {
        public MotionBinder() {
        }

        @NotNull
        /* JADX INFO: renamed from: getService, reason: from getter */
        public final SimpleMotionDetector getC() {
            return SimpleMotionDetector.this;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.qcwireless.smart.ui.base.service.SimpleMotionDetector$sensorListener$1] */
    public SimpleMotionDetector() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isMoving = MutableStateFlow;
        this.isMoving = FlowKt.asStateFlow(MutableStateFlow);
        this.motionThreshold = 2.0f;
        this.CHANNEL_ID = "MotionDetectorChannel";
        this.NOTIFICATION_ID = 3001;
        this.isScreenOn = true;
        this.sensorListener = new SensorEventListener() { // from class: com.qcwireless.smart.ui.base.service.SimpleMotionDetector$sensorListener$1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(@NotNull SensorEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.a.lastUpdateTime < (this.a.isScreenOn() ? 100L : 200L)) {
                    return;
                }
                float[] fArr = event.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                float fAbs = Math.abs(f - this.a.lastX) + Math.abs(f2 - this.a.lastY) + Math.abs(f3 - this.a.lastZ);
                boolean z = fAbs > this.a.motionThreshold;
                if (((Boolean) this.a._isMoving.getValue()).booleanValue() != z) {
                    this.a._isMoving.setValue(Boolean.valueOf(z));
                    String str = this.a.isScreenOn() ? "亮屏" : "灭屏";
                    this.a.updateNotification(GlobalKt.getAppName(QCApplication.INSTANCE.getCONTEXT()));
                    String str2 = z ? "运动中" : "静止";
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fAbs)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    System.out.println((Object) ("📱 运动状态: " + str2 + " (变化值: " + str3 + ") [" + str + "]"));
                }
                this.a.lastX = f;
                this.a.lastY = f2;
                this.a.lastZ = f3;
                this.a.lastUpdateTime = jCurrentTimeMillis;
            }
        };
    }

    @SuppressLint({"Wakelock"})
    private final void acquireWakeLock() {
        Object systemService = getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(268435457, "MotionDetector::WakeLock");
        wakeLockNewWakeLock.acquire();
        System.out.println((Object) "🔋 WakeLock已申请，确保灭屏后继续运行");
        this.wakeLock = wakeLockNewWakeLock;
    }

    private final void cleanup() {
        HandlerThread handlerThread = this.sensorThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.sensorThread = null;
        this.sensorHandler = null;
        releaseWakeLock();
    }

    private final Notification createNotification(String contentText) {
        Notification notificationBuild = new NotificationCompat.Builder(this, this.CHANNEL_ID).setContentTitle("运动检测服务").setContentText(contentText).setSmallIcon(R.drawable.ic_dialog_info).setPriority(-1).setOngoing(true).setAutoCancel(false).setContentIntent(PendingIntent.getService(this, 0, new Intent(this, (Class<?>) SimpleMotionDetector.class), 201326592)).setCategory("service").setVisibility(1).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(this.CHANNEL_ID, "运动检测服务", 2);
        notificationChannel.setDescription("后台运动检测服务，确保灭屏后正常工作");
        notificationChannel.setShowBadge(false);
        notificationChannel.enableLights(false);
        notificationChannel.enableVibration(false);
        notificationChannel.setSound(null, null);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isScreenOn() {
        Object systemService = getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isInteractive();
    }

    private final void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null && wakeLock.isHeld()) {
            wakeLock.release();
        }
        this.wakeLock = null;
    }

    private final void setupBackgroundThread() {
        HandlerThread handlerThread = new HandlerThread("MotionDetectorThread");
        handlerThread.start();
        this.sensorHandler = new Handler(handlerThread.getLooper());
        this.sensorThread = handlerThread;
    }

    private final void setupScreenStateListener() {
        this.screenReceiver = new BroadcastReceiver() { // from class: com.qcwireless.smart.ui.base.service.SimpleMotionDetector.setupScreenStateListener.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -2128145023) {
                        if (iHashCode == -1454123155 && action.equals("android.intent.action.SCREEN_ON")) {
                            SimpleMotionDetector.this.isScreenOn = true;
                            System.out.println((Object) "📱 屏幕点亮");
                            return;
                        }
                        return;
                    }
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        SimpleMotionDetector.this.isScreenOn = false;
                        System.out.println((Object) "📱 屏幕熄灭 - 继续后台检测");
                        SimpleMotionDetector.this.updateNotification("后台运动检测中...");
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.screenReceiver, intentFilter);
    }

    public static /* synthetic */ void startDetection$default(SimpleMotionDetector simpleMotionDetector, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 2.0f;
        }
        simpleMotionDetector.startDetection(f);
    }

    private final void startForeground() {
        startForeground(this.NOTIFICATION_ID, createNotification("运动检测服务运行中"));
    }

    private final void unregisterScreenReceiver() {
        BroadcastReceiver broadcastReceiver = this.screenReceiver;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (Exception e) {
                System.out.println((Object) ("注销屏幕监听失败: " + e.getMessage()));
            }
        }
        this.screenReceiver = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateNotification(String contentText) {
        Notification notificationCreateNotification = createNotification(contentText);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(this.NOTIFICATION_ID, notificationCreateNotification);
    }

    public final boolean getCurrentMotionState() {
        return ((Boolean) this._isMoving.getValue()).booleanValue();
    }

    @NotNull
    public final StateFlow<Boolean> isMoving() {
        return this.isMoving;
    }

    /* JADX INFO: renamed from: isRunning, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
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
        this.accelerometer = sensorManager.getDefaultSensor(1);
        createNotificationChannel();
        setupBackgroundThread();
        setupScreenStateListener();
        System.out.println((Object) "🚀 SimpleMotionDetector 创建成功");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopDetection();
        cleanup();
        unregisterScreenReceiver();
        System.out.println((Object) "🛑 SimpleMotionDetector 销毁");
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 378668606) {
                if (iHashCode == 1382010964 && action.equals("com.example.sdk.STOP_MOTION_DETECTION")) {
                    stopDetection();
                }
            } else if (action.equals("com.example.sdk.START_MOTION_DETECTION")) {
                startDetection$default(this, 0.0f, 1, null);
            }
        }
        return 1;
    }

    public final void startDetection(float threshold) {
        if (this.isRunning) {
            return;
        }
        this.motionThreshold = threshold;
        if (this.accelerometer == null) {
            System.out.println((Object) "❌ 设备不支持加速度传感器");
            return;
        }
        startForeground();
        acquireWakeLock();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        if (!sensorManager.registerListener(this.sensorListener, this.accelerometer, 2, this.sensorHandler)) {
            System.out.println((Object) "❌ 启动运动检测失败");
            return;
        }
        this.isRunning = true;
        System.out.println((Object) ("✅ 运动检测已启动，阈值: " + threshold));
    }

    public final void stopDetection() {
        if (this.isRunning) {
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                sensorManager = null;
            }
            sensorManager.unregisterListener(this.sensorListener);
            releaseWakeLock();
            this.isRunning = false;
            this._isMoving.setValue(Boolean.FALSE);
            System.out.println((Object) "⏹️ 运动检测已停止");
        }
    }
}
