package com.qcwireless.smart;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;
import com.baidu.location.LocationClient;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.model.GlideUrl;
import com.elvishew.xlog.LogConfiguration;
import com.elvishew.xlog.XLog;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.liulishuo.okdownload.core.dispatcher.DownloadDispatcher;
import com.liulishuo.okdownload.core.file.CustomProcessFileStrategy;
import com.oudmon.ble.base.bluetooth.BleAction;
import com.oudmon.ble.base.bluetooth.BleBaseControl;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.FindPhoneRsp;
import com.oudmon.ble.base.util.LogToFile;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.di.KoinModuleKt;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.lifecycle.QcLifeCycle;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.receiver.BluetoothReceiver;
import com.qcwireless.smart.ui.base.receiver.MyBluetoothReceiver;
import com.qcwireless.smart.ui.base.receiver.SystemLocaleChangeReceiver;
import com.qcwireless.smart.ui.base.util.MediaUtil;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.android.ext.koin.KoinExtKt;
import org.koin.core.KoinApplication;
import org.koin.core.context.GlobalContextKt;
import skin.support.SkinCompatManager;
import skin.support.app.SkinAppCompatViewInflater;
import skin.support.app.SkinCardViewInflater;
import skin.support.constraint.app.SkinConstraintViewInflater;
import skin.support.design.app.SkinMaterialViewInflater;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 P2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0003J\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010/\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u000b\"\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010+\u001a\u0004\b5\u0010\u000b\"\u0004\b6\u0010.R\"\u0010:\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010+\u001a\u0004\b8\u0010\u000b\"\u0004\b9\u0010.R\"\u0010>\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b<\u0010\u000b\"\u0004\b=\u0010.R\"\u0010B\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010$\u001a\u0004\b@\u0010&\"\u0004\bA\u0010(R\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/qcwireless/smart/QCApplication;", "Landroidx/multidex/MultiDexApplication;", "<init>", "()V", "", "initGlide", "initRTKSPP", "initFindPhone", "initOkDownLoad", "", "shouldInit", "()Z", "initReceiver", "init", "initSkin", "initService", "onCreate", "initXLog", "pingHwServer", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/app/Application;", "application", "getLocationOnce", "(Landroid/app/Application;)V", "defaultScan", "defaultScanDevice", "defaultScanBand", "Lcom/qcwireless/smart/base/lifecycle/QcLifeCycle;", "a", "Lcom/qcwireless/smart/base/lifecycle/QcLifeCycle;", "qcLifeCycle", "", "b", "I", "getUpdating", "()I", "setUpdating", "(I)V", "updating", "c", "Z", "getDownloadWatchFace", "setDownloadWatchFace", "(Z)V", "downloadWatchFace", "Lcom/qcwireless/smart/ui/base/util/MediaUtil;", "d", "Lcom/qcwireless/smart/ui/base/util/MediaUtil;", "mediaUtil", "e", "getPingHwServer", "setPingHwServer", "f", "getChinaServer", "setChinaServer", "chinaServer", "g", "getScreenOn", "setScreenOn", "screenOn", "h", "getStillTime", "setStillTime", "stillTime", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "handler", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "Lcom/oudmon/ble/base/communication/rsp/FindPhoneRsp;", "j", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "findPhoneRspIOdmOpResponse", "Ljava/lang/Runnable;", "k", "Ljava/lang/Runnable;", "mediaRunnable", "l", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QCApplication extends MultiDexApplication {
    public static Application m;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int updating;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean downloadWatchFace;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MediaUtil mediaUtil;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean screenOn;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int stillTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ICommandResponse findPhoneRspIOdmOpResponse;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Runnable mediaRunnable;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final ReadWriteProperty n = Delegates.a.notNull();
    public static final Lazy o = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<QCApplication>() { // from class: com.qcwireless.smart.QCApplication$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final QCApplication invoke() {
            return new QCApplication();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcLifeCycle qcLifeCycle = new QcLifeCycle();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean pingHwServer = true;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean chinaServer = true;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u0004\u0018\u00010\rR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/QCApplication$Companion;", "", "()V", "<set-?>", "Landroid/content/Context;", "CONTEXT", "getCONTEXT", "()Landroid/content/Context;", "setCONTEXT", "(Landroid/content/Context;)V", "CONTEXT$delegate", "Lkotlin/properties/ReadWriteProperty;", "application", "Landroid/app/Application;", "getInstance", "Lcom/qcwireless/smart/QCApplication;", "getGetInstance", "()Lcom/qcwireless/smart/QCApplication;", "getInstance$delegate", "Lkotlin/Lazy;", "getApplication", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ KProperty[] a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Companion.class, "CONTEXT", "getCONTEXT()Landroid/content/Context;", 0))};

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Application getApplication() {
            if (QCApplication.m != null) {
                return QCApplication.m;
            }
            throw new RuntimeException("Not support calling this, before create app or after terminate app.");
        }

        @NotNull
        public final Context getCONTEXT() {
            return (Context) QCApplication.n.getValue(this, a[0]);
        }

        @NotNull
        public final QCApplication getGetInstance() {
            return (QCApplication) QCApplication.o.getValue();
        }

        public final void setCONTEXT(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            QCApplication.n.setValue(this, a[0], context);
        }

        private Companion() {
        }
    }

    public QCApplication() {
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.QCApplication$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.findPhoneRspIOdmOpResponse = new ICommandResponse() { // from class: com.realsil.sdk.bbpro.j4.a
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                QCApplication.findPhoneRspIOdmOpResponse$lambda$0(this.a, (FindPhoneRsp) baseRspCmd);
            }
        };
        this.mediaRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.j4.b
            @Override // java.lang.Runnable
            public final void run() {
                QCApplication.mediaRunnable$lambda$1(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void findPhoneRspIOdmOpResponse$lambda$0(QCApplication this$0, FindPhoneRsp findPhoneRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(findPhoneRsp);
        if (findPhoneRsp != null) {
            try {
                if (findPhoneRsp.getSwitchStatue() != 1) {
                    if (findPhoneRsp.getSwitchStatue() == 2) {
                        MediaUtil mediaUtil = this$0.mediaUtil;
                        Intrinsics.checkNotNull(mediaUtil);
                        mediaUtil.stopRing();
                        this$0.handler.removeCallbacks(this$0.mediaRunnable);
                        return;
                    }
                    return;
                }
                try {
                    this$0.handler.removeCallbacks(this$0.mediaRunnable);
                    this$0.handler.postDelayed(this$0.mediaRunnable, 10000L);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                MediaUtil mediaUtil2 = this$0.mediaUtil;
                Intrinsics.checkNotNull(mediaUtil2);
                mediaUtil2.vibrateAndPlayTone();
            } catch (Exception unused) {
            }
        }
    }

    private final void init() {
        QJavaApplication.getInstance().setApplication(this);
        PreUtil.init(this);
        UserConfig.INSTANCE.getInstance(this);
        registerActivityLifecycleCallbacks(this.qcLifeCycle);
        GlobalContextKt.startKoin(new Function1<KoinApplication, Unit>() { // from class: com.qcwireless.smart.QCApplication.init.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(KoinApplication koinApplication) {
                invoke2(koinApplication);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull KoinApplication startKoin) {
                Intrinsics.checkNotNullParameter(startKoin, "$this$startKoin");
                Companion companion = QCApplication.INSTANCE;
                Context applicationContext = QCApplication.this.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                companion.setCONTEXT(applicationContext);
                KoinExtKt.androidContext(startKoin, QCApplication.this);
                startKoin.modules(KoinModuleKt.getAppModule());
            }
        });
        IntentFilter intentFilter = BleAction.getIntentFilter();
        MyBluetoothReceiver myBluetoothReceiver = new MyBluetoothReceiver();
        Companion companion = INSTANCE;
        LocalBroadcastManager.getInstance(companion.getCONTEXT()).registerReceiver(myBluetoothReceiver, intentFilter);
        PreUtil.putString("com.qc.app_scan_config", "R01,R02,R03,VK-5098,MERLIN,Hello Ring,RING1,boAtring,R04,R05,R06,R11,H59");
        BleBaseControl.getInstance(companion.getCONTEXT()).setmContext(this);
    }

    private final void initFindPhone() {
        this.mediaUtil = new MediaUtil(this);
        BleOperateManager.getInstance().addNotifyListener(34, this.findPhoneRspIOdmOpResponse);
    }

    private final void initGlide() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(120L, timeUnit).readTimeout(120L, timeUnit).writeTimeout(120L, timeUnit).build();
        GlideBuilder diskCache = new GlideBuilder().setMemoryCache(new LruResourceCache(104857600L)).setDiskCache(new InternalCacheDiskCacheFactory(this, "glide_cache", 104857600L));
        Intrinsics.checkNotNullExpressionValue(diskCache, "setDiskCache(...)");
        Glide.init(this, diskCache);
        Glide.get(this).getRegistry().replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(okHttpClientBuild));
    }

    private final void initOkDownLoad() {
        OkDownload.setSingletonInstance(new OkDownload.Builder(this).processFileStrategy(new CustomProcessFileStrategy()).build());
        OkDownloadProvider.a = INSTANCE.getCONTEXT();
        DownloadDispatcher.setMaxParallelRunningCount(10);
    }

    private final void initRTKSPP() {
        BleOperateManager.getInstance().initRTKSPP(this);
    }

    private final void initReceiver() {
        BleOperateManager.getInstance(this);
        BleOperateManager.getInstance().setApplication(this);
        BleOperateManager.getInstance().init();
        IntentFilter deviceIntentFilter = BleAction.getDeviceIntentFilter();
        Intrinsics.checkNotNullExpressionValue(deviceIntentFilter, "getDeviceIntentFilter(...)");
        registerReceiver(new BluetoothReceiver(), deviceIntentFilter, 2);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        registerReceiver(new SystemLocaleChangeReceiver(), intentFilter, 2);
    }

    private final void initService() {
    }

    private final void initSkin() {
        SkinCompatManager.withoutActivity(this).addInflater(new SkinAppCompatViewInflater()).addInflater(new SkinMaterialViewInflater()).addInflater(new SkinConstraintViewInflater()).addInflater(new SkinCardViewInflater()).loadSkin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mediaRunnable$lambda$1(QCApplication this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MediaUtil mediaUtil = this$0.mediaUtil;
        Intrinsics.checkNotNull(mediaUtil);
        mediaUtil.stopRing();
    }

    private final boolean shouldInit() {
        Object systemService = getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        String packageName = getPackageName();
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid && Intrinsics.areEqual(packageName, runningAppProcessInfo.processName)) {
                XLog.e("my.pid -> " + iMyPid + ",mainProcessName -> " + packageName);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    public final void defaultScan() {
        try {
            PreUtil.putString("com.qc.app_scan_config", "R01,R02,R03,VK-5098,MERLIN,Hello Ring,RING1,boAtring,R04,R05,R06,R11");
            for (String str : StringsKt.split$default((CharSequence) "R01,R02,R03,VK-5098,MERLIN,Hello Ring,RING1,boAtring,R04,R05,R06,R11", new String[]{","}, false, 0, 6, (Object) null)) {
                QJavaApplication.getInstance().putDeviceScanKeys(str);
                QJavaApplication.getInstance().putScanKeysMap(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void defaultScanBand() {
        try {
            PreUtil.putString("com.qc.app_scan_config", "Y25,H59");
            for (String str : StringsKt.split$default((CharSequence) "Y25,H59", new String[]{","}, false, 0, 6, (Object) null)) {
                QJavaApplication.getInstance().putDeviceScanKeys(str);
                QJavaApplication.getInstance().putScanKeysMap(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void defaultScanDevice() {
        try {
            PreUtil.putString("com.qc.app_scan_config", "R01,R02,R03,VK-5098,MERLIN,Hello Ring,RING1,boAtring,R04,R05,R06,R11,Y25,H59");
            for (String str : StringsKt.split$default((CharSequence) "R01,R02,R03,VK-5098,MERLIN,Hello Ring,RING1,boAtring,R04,R05,R06,R11,Y25,H59", new String[]{","}, false, 0, 6, (Object) null)) {
                QJavaApplication.getInstance().putDeviceScanKeys(str);
                QJavaApplication.getInstance().putScanKeysMap(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean getChinaServer() {
        return this.chinaServer;
    }

    public final boolean getDownloadWatchFace() {
        return this.downloadWatchFace;
    }

    public final void getLocationOnce(@Nullable Application application) {
    }

    public final boolean getPingHwServer() {
        return this.pingHwServer;
    }

    public final boolean getScreenOn() {
        return this.screenOn;
    }

    public final int getStillTime() {
        return this.stillTime;
    }

    public final int getUpdating() {
        return this.updating;
    }

    public final void initXLog() {
        XLog.init(new LogConfiguration.Builder().logLevel(Integer.MAX_VALUE).tag("QRing").enableThreadInfo().enableStackTrace(1).enableBorder().build());
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        m = this;
        INSTANCE.setCONTEXT(this);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance(this);
        LocationClient.setAgreePrivacy(true);
        initXLog();
        if (shouldInit()) {
            XLog.e("多进程拦截");
            initSkin();
            init();
            initReceiver();
            initService();
            initOkDownLoad();
            initFindPhone();
            initRTKSPP();
            pingHwServer();
            initGlide();
        }
        LogToFile.getInstance().initPath(this);
        if (companion.getInstance().getIsDebug()) {
            LogToFile.getInstance().setDebug(true);
        } else {
            LogToFile.getInstance().setDebug(false);
        }
    }

    public final void pingHwServer() {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<QCApplication, Unit>() { // from class: com.qcwireless.smart.QCApplication.pingHwServer.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QCApplication qCApplication) {
                invoke2(qCApplication);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QCApplication ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                NetWorkUtils.Companion companion = NetWorkUtils.INSTANCE;
                ktxRunOnBgFix.setPingHwServer(companion.isHwOnline());
                ktxRunOnBgFix.setChinaServer(companion.isChinaOnline());
                XLog.i("海外服务器结果:" + ktxRunOnBgFix.getPingHwServer() + "国内服务器:" + ktxRunOnBgFix.getChinaServer());
            }
        });
    }

    public final void setChinaServer(boolean z) {
        this.chinaServer = z;
    }

    public final void setDownloadWatchFace(boolean z) {
        this.downloadWatchFace = z;
    }

    public final void setPingHwServer(boolean z) {
        this.pingHwServer = z;
    }

    public final void setScreenOn(boolean z) {
        this.screenOn = z;
    }

    public final void setStillTime(int i) {
        this.stillTime = i;
    }

    public final void setUpdating(int i) {
        this.updating = i;
    }
}
