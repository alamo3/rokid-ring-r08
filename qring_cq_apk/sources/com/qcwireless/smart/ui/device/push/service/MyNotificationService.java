package com.qcwireless.smart.ui.device.push.service;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.RemoteController;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcMessagePushDao;
import com.qcwireless.smart.ui.base.repository.entity.MessagePushEntity;
import com.qcwireless.smart.ui.base.thread.ThreadManager;
import com.qcwireless.smart.ui.device.push.bean.MusicBean;
import com.qcwireless.smart.ui.device.push.service.MyNotificationService;
import com.qcwireless.smart.ui.device.push.utils.MessagePushUtil;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010'J/\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b \u0010-J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u0010!J\u001d\u00103\u001a\u00020\u00052\f\u00102\u001a\b\u0018\u000100R\u000201H\u0016¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\u0004\u0018\u0001052\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00152\b\u00108\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010CR\u0016\u0010L\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"Lcom/qcwireless/smart/ui/device/push/service/MyNotificationService;", "Landroid/service/notification/NotificationListenerService;", "Landroid/media/RemoteController$OnClientUpdateListener;", "<init>", "()V", "", "wakeUpReConnect", "registerRemoteController", "Lcom/qcwireless/smart/ui/device/push/bean/MusicBean;", "bean", "cmdToDevice", "(Lcom/qcwireless/smart/ui/device/push/bean/MusicBean;)V", "Landroid/content/Context;", "context", "", "getSystemVolume", "(Landroid/content/Context;)I", "Landroid/service/notification/StatusBarNotification;", "sbn", "handlerNotification", "(Landroid/service/notification/StatusBarNotification;)V", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "isSameContext", "(Ljava/lang/String;)Z", "onCreate", "onNotificationPosted", "clearing", "onClientChange", "(Z)V", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "onClientPlaybackStateUpdate", "(I)V", "Landroid/content/Intent;", "intent", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "", "stateChangeTimeMs", "currentPosMs", "", "speed", "(IJJF)V", "transportControlFlags", "onClientTransportControlUpdate", "Landroid/media/RemoteController$MetadataEditor;", "Landroid/media/RemoteController;", "metadataEditor", "onClientMetadataUpdate", "(Landroid/media/RemoteController$MetadataEditor;)V", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "msg", "filterGroupName", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "myHandler", "b", "Landroid/media/RemoteController;", "mRemoteController", "c", "Lcom/qcwireless/smart/ui/device/push/bean/MusicBean;", "lastBean", "d", "Z", "playing", "e", "musicBean", "f", "J", "mTime", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMessagePushDao;", "g", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMessagePushDao;", "qcMessagePushDao", "h", "Ljava/lang/String;", "mLastContext", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "getRunnable", "()Ljava/lang/Runnable;", "setRunnable", "(Ljava/lang/Runnable;)V", "runnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MyNotificationService extends NotificationListenerService implements RemoteController.OnClientUpdateListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public RemoteController mRemoteController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean playing;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MusicBean musicBean;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Handler myHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MusicBean lastBean = new MusicBean();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long mTime = System.currentTimeMillis();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final QcMessagePushDao qcMessagePushDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcMessagePushDao();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String mLastContext = "";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Runnable runnable = new Runnable() { // from class: com.realsil.sdk.bbpro.w5.a
        @Override // java.lang.Runnable
        public final void run() {
            MyNotificationService.runnable$lambda$0(this.a);
        }
    };

    private final void cmdToDevice(MusicBean bean) {
        QCApplication.Companion companion = QCApplication.INSTANCE;
        if (companion.getGetInstance().getUpdating() == 1 || companion.getGetInstance().getUpdating() == 2 || companion.getGetInstance().getUpdating() == 3 || companion.getGetInstance().getUpdating() == 4) {
            XLog.i("正在固件升级返回");
            return;
        }
        if (Intrinsics.areEqual(bean, this.lastBean)) {
            return;
        }
        this.lastBean = bean;
        if ((bean != null ? bean.track : null) == null) {
            XLog.i("-------");
            return;
        }
        FileHandle fileHandle = FileHandle.getInstance();
        Boolean playing = bean.playing;
        Intrinsics.checkNotNullExpressionValue(playing, "playing");
        fileHandle.executeMusicSend(playing.booleanValue(), 0, getSystemVolume(this), bean.track);
    }

    private final int getSystemVolume(Context context) {
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        return (audioManager.getStreamVolume(3) * 100) / audioManager.getStreamMaxVolume(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.CharSequence] */
    private final void handlerNotification(final StatusBarNotification sbn) {
        try {
            final int messagePushSupport = UserConfig.INSTANCE.getInstance().getMessagePushSupport();
            final Notification notification = sbn.getNotification();
            String string = sbn.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final String packageName = sbn.getPackageName();
            CharSequence charSequence = notification.tickerText;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = notification.extras.getCharSequence("android.title");
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = notification.extras.getCharSequence("android.text");
            if (objectRef.element == 0) {
                objectRef.element = "";
            }
            if (objectRef2.element == 0) {
                objectRef2.element = "";
            }
            if (TextUtils.isEmpty(charSequence) || !StringsKt.equals("misscall", charSequence.toString(), true)) {
                Intrinsics.checkNotNull(packageName);
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.tencent.mm", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.tencent.mm");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (objectRef2.element.length() > 0) {
                                MessagePushUtil.pushMsg(3, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                return;
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 != null) {
                                Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) charSequence2;
                                if (TextUtils.isEmpty(str) || StringsKt.startsWith$default(str, "语音聊天中, 轻击以继续", false, 2, (Object) null)) {
                                    return;
                                }
                                MessagePushUtil.pushMsg(3, str);
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.tencent.mobileqq", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.tencent.mobileqq");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            CharSequence charSequence2 = objectRef2.element;
                            if (charSequence2 != null) {
                                String str = ((Object) objectRef.element) + ":" + ((Object) charSequence2);
                                if (TextUtils.isEmpty(str)) {
                                    return;
                                }
                                MessagePushUtil.pushMsg(2, str);
                                return;
                            }
                            CharSequence charSequence3 = objectRef.element;
                            if (charSequence3 == null && charSequence2 == null) {
                                if (sbn.getId() < 65535) {
                                    MessagePushUtil.pushMsg(2, "New message");
                                    return;
                                }
                                return;
                            }
                            String str2 = ((Object) charSequence3) + " " + ((Object) charSequence2);
                            ktxRunOnBgSingle.isSameContext(str2);
                            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "条新消息", false, 2, (Object) null)) {
                                return;
                            }
                            MessagePushUtil.pushMsg(2, str2);
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.twitter", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.twitter.android");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 == null) {
                                MessagePushUtil.pushMsg(7, "New message");
                                return;
                            }
                            Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                            String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                            if (TextUtils.isEmpty(strFilterGroupName)) {
                                return;
                            }
                            MessagePushUtil.pushMsg(7, strFilterGroupName);
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.facebook", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.facebook.orca");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            Notification notification2 = notification;
                            CharSequence charSequence2 = notification2.tickerText;
                            if (charSequence2 != null) {
                                Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                XLog.i(Integer.valueOf(messagePushSupport));
                                if (TextUtils.isEmpty(strFilterGroupName)) {
                                    return;
                                }
                                if ((messagePushSupport & 1) == 0) {
                                    MessagePushUtil.pushMsg(5, strFilterGroupName);
                                    return;
                                }
                                String packageName2 = packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName2, "$packageName");
                                if (StringsKt.contains$default((CharSequence) packageName2, (CharSequence) "orca", false, 2, (Object) null)) {
                                    MessagePushUtil.pushMsg(17, strFilterGroupName);
                                    return;
                                } else {
                                    MessagePushUtil.pushMsg(5, strFilterGroupName);
                                    return;
                                }
                            }
                            if (notification2.extras.getCharSequence("android.title") == null && notification.extras.getCharSequence("android.text") == null) {
                                MessagePushUtil.pushMsg(5, "New message");
                                return;
                            }
                            CharSequence charSequence3 = notification.extras.getCharSequence("android.text");
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) charSequence3);
                            String string2 = sb.toString();
                            ktxRunOnBgSingle.isSameContext(string2);
                            if (StringsKt.contains$default((CharSequence) string2, (CharSequence) "条新消息", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) string2, (CharSequence) "开始聊天", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) string2, (CharSequence) "个对话", false, 2, (Object) null)) {
                                return;
                            }
                            if ((messagePushSupport & 1) == 0) {
                                MessagePushUtil.pushMsg(5, string2);
                                return;
                            }
                            String packageName3 = packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName3, "$packageName");
                            if (StringsKt.contains$default((CharSequence) packageName3, (CharSequence) "orca", false, 2, (Object) null)) {
                                MessagePushUtil.pushMsg(17, string2);
                            } else {
                                MessagePushUtil.pushMsg(5, string2);
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.whatsapp", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingleAnother) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingleAnother.qcMessagePushDao.queryByName("com.whatsapp");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (notification.extras.getCharSequence("android.title") != null || notification.extras.getCharSequence("android.text") != null) {
                                String str = ((Object) notification.extras.getCharSequence("android.title")) + ":" + ((Object) notification.extras.getCharSequence("android.text"));
                                if (ktxRunOnBgSingleAnother.isSameContext(str) || StringsKt.contains$default((CharSequence) str, (CharSequence) "条新消息", false, 2, (Object) null)) {
                                    return;
                                }
                                MessagePushUtil.pushMsg(6, str);
                                return;
                            }
                            Notification notification2 = notification;
                            if (notification2.tickerText == null) {
                                if (sbn.getTag() == null) {
                                    MessagePushUtil.pushMsg(6, "New message");
                                    return;
                                }
                                return;
                            }
                            String strFilterGroupName = ktxRunOnBgSingleAnother.filterGroupName(((Object) notification2.extras.getCharSequence("android.title")) + " " + ((Object) notification.extras.getCharSequence("android.text")));
                            if (TextUtils.isEmpty(strFilterGroupName) || ktxRunOnBgSingleAnother.isSameContext(strFilterGroupName) || StringsKt.contains$default((CharSequence) strFilterGroupName, (CharSequence) "条新消息", false, 2, (Object) null)) {
                                return;
                            }
                            MessagePushUtil.pushMsg(6, strFilterGroupName);
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.skype", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            MessagePushEntity messagePushEntityQueryByName;
                            MessagePushEntity messagePushEntityQueryByName2;
                            MessagePushEntity messagePushEntityQueryByName3;
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            if (!Intrinsics.areEqual("com.skype.rover", sbn.getPackageName()) || ((messagePushEntityQueryByName3 = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.skype.rover")) != null && messagePushEntityQueryByName3.getOpen() == 1)) {
                                if (!Intrinsics.areEqual("com.skype.raider", sbn.getPackageName()) || ((messagePushEntityQueryByName2 = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.skype.raider")) != null && messagePushEntityQueryByName2.getOpen() == 1)) {
                                    XLog.i(packageName);
                                    if (!Intrinsics.areEqual("com.skype.insiders", sbn.getPackageName()) || ((messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.skype.insiders")) != null && messagePushEntityQueryByName.getOpen() == 1)) {
                                        Notification notification2 = notification;
                                        CharSequence charSequence2 = notification2.tickerText;
                                        if (charSequence2 != null) {
                                            Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                            String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                            if (!TextUtils.isEmpty(strFilterGroupName)) {
                                                MessagePushUtil.pushMsg(8, strFilterGroupName);
                                            }
                                        } else if (notification2.priority > 0) {
                                            MessagePushUtil.pushMsg(8, "New message");
                                        }
                                        if (objectRef2.element.length() <= 0 || notification.tickerText != null) {
                                            return;
                                        }
                                        MessagePushUtil.pushMsg(8, objectRef2.element.toString());
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "jp.naver.line", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("jp.naver.line.android");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 == null) {
                                MessagePushUtil.pushMsg(9, String.valueOf(objectRef2.element));
                                return;
                            }
                            Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                            String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                            if (TextUtils.isEmpty(strFilterGroupName)) {
                                return;
                            }
                            MessagePushUtil.pushMsg(9, strFilterGroupName);
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.linkedin.android", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.linkedin.android");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (!TextUtils.isEmpty(notification.tickerText) && !notification.tickerText.equals("null")) {
                                CharSequence charSequence2 = notification.tickerText;
                                Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                boolean zIsSameContext = ktxRunOnBgSingle.isSameContext(strFilterGroupName);
                                XLog.i("handlerNotification.. linkin: " + zIsSameContext);
                                if (zIsSameContext) {
                                    return;
                                }
                                MessagePushUtil.pushMsg(10, strFilterGroupName);
                                return;
                            }
                            if (notification.extras.getCharSequence("android.title") == null && notification.extras.getCharSequence("android.text") == null) {
                                MessagePushUtil.pushMsg(10, String.valueOf(objectRef2.element));
                                return;
                            }
                            String str = ((Object) notification.extras.getCharSequence("android.title")) + " " + ((Object) notification.extras.getCharSequence("android.text"));
                            boolean zIsSameContext2 = ktxRunOnBgSingle.isSameContext(str);
                            XLog.i("handlerNotification.. isSame: " + zIsSameContext2);
                            if (zIsSameContext2) {
                                return;
                            }
                            MessagePushUtil.pushMsg(10, str);
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.instagram.android", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingleNetWork(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.9
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingleNetWork) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingleNetWork, "$this$ktxRunOnBgSingleNetWork");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingleNetWork.qcMessagePushDao.queryByName("com.instagram.android");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (notification.extras.getCharSequence("android.title") == null && notification.extras.getCharSequence("android.text") == null) {
                                CharSequence charSequence2 = notification.tickerText;
                                if (charSequence2 != null) {
                                    Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                    String strFilterGroupName = ktxRunOnBgSingleNetWork.filterGroupName((String) charSequence2);
                                    if (TextUtils.isEmpty(strFilterGroupName)) {
                                        return;
                                    }
                                    MessagePushUtil.pushMsg(11, strFilterGroupName);
                                    return;
                                }
                                return;
                            }
                            try {
                                MessagePushUtil.pushMsg(11, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.tencent.tim", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.tencent.tim");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 == null) {
                                MessagePushUtil.pushMsg(12, "New message");
                                return;
                            }
                            Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                            String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                            if (TextUtils.isEmpty(strFilterGroupName)) {
                                return;
                            }
                            MessagePushUtil.pushMsg(12, strFilterGroupName);
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.snapchat.android", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.11
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.snapchat.android");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (notification.extras.getCharSequence("android.title") == null && notification.extras.getCharSequence("android.text") == null) {
                                CharSequence charSequence2 = notification.tickerText;
                                if (charSequence2 != null) {
                                    Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                    String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                    if (TextUtils.isEmpty(strFilterGroupName)) {
                                        return;
                                    }
                                    MessagePushUtil.pushMsg(13, strFilterGroupName);
                                    return;
                                }
                                return;
                            }
                            try {
                                MessagePushUtil.pushMsg(13, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.viber", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a5 -> B:30:0x00a8). Please report as a decompilation issue!!! */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.viber.voip");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            XLog.i(messagePushEntityQueryByName);
                            if (notification.extras.getCharSequence("android.title") == null && notification.extras.getCharSequence("android.text") == null) {
                                CharSequence charSequence2 = notification.tickerText;
                                if (charSequence2 != null) {
                                    Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                    String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                    if (TextUtils.isEmpty(strFilterGroupName)) {
                                        return;
                                    }
                                    if ((messagePushSupport & 16) != 0) {
                                        MessagePushUtil.pushMsg(21, strFilterGroupName);
                                        return;
                                    } else {
                                        MessagePushUtil.pushMsg(14, strFilterGroupName);
                                        return;
                                    }
                                }
                                return;
                            }
                            try {
                                if ((messagePushSupport & 16) != 0) {
                                    MessagePushUtil.pushMsg(21, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                } else {
                                    MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "org.telegram", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:30:0x00a5). Please report as a decompilation issue!!! */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("org.telegram.messenger");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (notification.extras.getCharSequence("android.title") == null && notification.extras.getCharSequence("android.text") == null) {
                                CharSequence charSequence2 = notification.tickerText;
                                if (charSequence2 != null) {
                                    Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                    String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                    if (TextUtils.isEmpty(strFilterGroupName)) {
                                        return;
                                    }
                                    if ((messagePushSupport & 8) != 0) {
                                        MessagePushUtil.pushMsg(20, strFilterGroupName);
                                        return;
                                    } else {
                                        MessagePushUtil.pushMsg(14, strFilterGroupName);
                                        return;
                                    }
                                }
                                return;
                            }
                            try {
                                if ((messagePushSupport & 8) != 0) {
                                    MessagePushUtil.pushMsg(20, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                } else {
                                    MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.kakao.talk", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.14
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.kakao.talk");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 != null) {
                                Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                if (TextUtils.isEmpty(strFilterGroupName)) {
                                    return;
                                }
                                if ((messagePushSupport & 4) != 0) {
                                    MessagePushUtil.pushMsg(19, strFilterGroupName);
                                    return;
                                } else {
                                    MessagePushUtil.pushMsg(14, strFilterGroupName);
                                    return;
                                }
                            }
                            try {
                                if ((messagePushSupport & 4) != 0) {
                                    MessagePushUtil.pushMsg(19, ((Object) objectRef.element) + " " + ((Object) objectRef2.element));
                                } else {
                                    MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + " " + ((Object) objectRef2.element));
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.zing.zalo", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.15
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:30:0x00a5). Please report as a decompilation issue!!! */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.zing.zalo");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (notification.extras.getCharSequence("android.title") == null && notification.extras.getCharSequence("android.text") == null) {
                                CharSequence charSequence2 = notification.tickerText;
                                if (charSequence2 != null) {
                                    Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                    String strFilterGroupName = ktxRunOnBgSingle.filterGroupName((String) charSequence2);
                                    if (TextUtils.isEmpty(strFilterGroupName)) {
                                        return;
                                    }
                                    if ((messagePushSupport & 2) != 0) {
                                        MessagePushUtil.pushMsg(18, strFilterGroupName);
                                        return;
                                    } else {
                                        MessagePushUtil.pushMsg(14, strFilterGroupName);
                                        return;
                                    }
                                }
                                return;
                            }
                            try {
                                if ((messagePushSupport & 2) != 0) {
                                    MessagePushUtil.pushMsg(18, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                } else {
                                    MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.pinterest", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.16
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.pinterest");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 != null) {
                                Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) charSequence2;
                                if (TextUtils.isEmpty(str)) {
                                    return;
                                }
                                MessagePushUtil.pushMsg(14, str);
                                return;
                            }
                            try {
                                MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + " " + ((Object) objectRef2.element));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.tumblr", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.17
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.tumblr");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 != null) {
                                Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) charSequence2;
                                if (TextUtils.isEmpty(str)) {
                                    return;
                                }
                                MessagePushUtil.pushMsg(14, str);
                                return;
                            }
                            try {
                                MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + " " + ((Object) objectRef2.element));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.google.android.gm", false, 2, (Object) null)) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.18
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                            invoke2(myNotificationService);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            MessagePushEntity messagePushEntityQueryByName = ktxRunOnBgSingle.qcMessagePushDao.queryByName("com.google.android.gm");
                            if (messagePushEntityQueryByName == null || messagePushEntityQueryByName.getOpen() != 1) {
                                return;
                            }
                            if (notification.extras.getCharSequence("android.title") != null || notification.extras.getCharSequence("android.text") != null) {
                                try {
                                    MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                    return;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            CharSequence charSequence2 = notification.tickerText;
                            if (charSequence2 != null) {
                                Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) charSequence2;
                                if (TextUtils.isEmpty(str)) {
                                    return;
                                }
                                MessagePushUtil.pushMsg(14, str);
                                return;
                            }
                            try {
                                MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + " " + ((Object) objectRef2.element));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    });
                    return;
                }
                if (!StringsKt.contains$default((CharSequence) packageName, (CharSequence) "sms", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "mms", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "conversations", false, 2, (Object) null)) {
                    if (!StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.android", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.samsung.android", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) string, (CharSequence) "sms", false, 2, (Object) null)) {
                        if (notification.tickerText == null) {
                            try {
                                if (!StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.qcwx", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.app.cq", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.qcwireless", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.app.watch", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.wacsoso", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.leband", false, 2, (Object) null)) {
                                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.20
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                                            invoke2(myNotificationService);
                                            return Unit.a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                                            CharSequence charSequence2;
                                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                                            if (UserConfig.INSTANCE.getInstance().getOtherSoftwarePush()) {
                                                CharSequence charSequence3 = objectRef.element;
                                                if ((charSequence3 == null || charSequence3.length() == 0) && ((charSequence2 = objectRef2.element) == null || charSequence2.length() == 0)) {
                                                    return;
                                                }
                                                CharSequence charSequence4 = objectRef2.element;
                                                if (charSequence4 == null || charSequence4.length() == 0) {
                                                    MessagePushUtil.pushMsg(14, String.valueOf(objectRef.element));
                                                    return;
                                                }
                                                MessagePushUtil.pushMsg(14, ((Object) objectRef.element) + ":" + ((Object) objectRef2.element));
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.android.mms", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.samsung.android.messaging", false, 2, (Object) null)) {
                            return;
                        }
                        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                        T t = objectRef2.element;
                        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.String");
                        ?? r6 = (String) t;
                        objectRef3.element = r6;
                        ?? FilterGroupName = filterGroupName(r6);
                        objectRef3.element = FilterGroupName;
                        if (TextUtils.isEmpty((CharSequence) FilterGroupName) || isSameContext((String) objectRef3.element)) {
                            return;
                        }
                        if ((!StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.tencent.qqmusic", false, 2, (Object) null) || !TextUtils.isEmpty(this.mLastContext)) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.qcwx", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.app.cq", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.qcwireless", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.app.watch", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.wacsoso", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.leband", false, 2, (Object) null)) {
                            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.handlerNotification.19
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                                    invoke2(myNotificationService);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                                    if (UserConfig.INSTANCE.getInstance().getOtherSoftwarePush()) {
                                        MessagePushUtil.pushMsg(14, objectRef3.element);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                try {
                    if (StringsKt.contains$default((CharSequence) packageName, (CharSequence) "com.miui", false, 2, (Object) null)) {
                        return;
                    }
                } catch (Exception unused) {
                }
                if (notification.tickerText != null) {
                    if (UserConfig.INSTANCE.getInstance().getSmsPushEnable()) {
                        CharSequence tickerText = notification.tickerText;
                        Intrinsics.checkNotNullExpressionValue(tickerText, "tickerText");
                        CharSequence charSequenceTrim = StringsKt.trim(tickerText);
                        Intrinsics.checkNotNull(charSequenceTrim, "null cannot be cast to non-null type kotlin.String");
                        MessagePushUtil.pushSmsMsg(1, (String) charSequenceTrim);
                        return;
                    }
                    return;
                }
                if (((CharSequence) objectRef2.element).length() <= 0 || !UserConfig.INSTANCE.getInstance().getSmsPushEnable()) {
                    return;
                }
                MessagePushUtil.pushSmsMsgFromTitle(1, StringsKt.replace$default(String.valueOf(objectRef.element), " ", "", false, 4, (Object) null) + ":" + objectRef2.element);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSameContext(String data) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mTime;
        this.mTime = System.currentTimeMillis();
        if (jCurrentTimeMillis > 300000) {
            this.mLastContext = data;
            return false;
        }
        boolean zEquals = TextUtils.equals(data, this.mLastContext);
        this.mLastContext = data;
        return zEquals;
    }

    private final void registerRemoteController() {
        this.mRemoteController = new RemoteController(this, this);
        boolean zRegisterRemoteController = false;
        try {
            Object systemService = getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            zRegisterRemoteController = ((AudioManager) systemService).registerRemoteController(this.mRemoteController);
        } catch (NullPointerException | SecurityException unused) {
        }
        if (zRegisterRemoteController) {
            try {
                RemoteController remoteController = this.mRemoteController;
                Intrinsics.checkNotNull(remoteController);
                remoteController.setArtworkConfiguration(100, 100);
                RemoteController remoteController2 = this.mRemoteController;
                Intrinsics.checkNotNull(remoteController2);
                remoteController2.setSynchronizationMode(1);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runnable$lambda$0(MyNotificationService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.wakeUpReConnect();
    }

    private final void wakeUpReConnect() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        XLog.e("mac: " + companion.getInstance().getDeviceAddressNoClear() + ", name: " + companion.getInstance().getDeviceNameNoClear());
        if (BleOperateManager.getInstance().isConnected()) {
            return;
        }
        ThreadManager.getInstance().wakeUp();
    }

    @NotNull
    public final String filterGroupName(@Nullable String msg) {
        String strReplaceFirst = Pattern.compile("\\(.+\\):").matcher(msg).replaceFirst(":");
        Intrinsics.checkNotNullExpressionValue(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    @NotNull
    public final Runnable getRunnable() {
        return this.runnable;
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return super.onBind(intent);
    }

    @Override // android.media.RemoteController.OnClientUpdateListener
    public void onClientChange(boolean clearing) {
    }

    @Override // android.media.RemoteController.OnClientUpdateListener
    public void onClientMetadataUpdate(@Nullable RemoteController.MetadataEditor metadataEditor) {
        Intrinsics.checkNotNull(metadataEditor);
        String string = metadataEditor.getString(2, "null");
        String string2 = metadataEditor.getString(1, "null");
        String string3 = metadataEditor.getString(7, "null");
        long j = metadataEditor.getLong(9, -1L);
        MusicBean musicBean = new MusicBean();
        this.musicBean = musicBean;
        Intrinsics.checkNotNull(musicBean);
        musicBean.artistName = string;
        MusicBean musicBean2 = this.musicBean;
        Intrinsics.checkNotNull(musicBean2);
        musicBean2.album = string2;
        MusicBean musicBean3 = this.musicBean;
        Intrinsics.checkNotNull(musicBean3);
        musicBean3.track = string3;
        MusicBean musicBean4 = this.musicBean;
        Intrinsics.checkNotNull(musicBean4);
        musicBean4.duration = Long.valueOf(j);
        MusicBean musicBean5 = this.musicBean;
        Intrinsics.checkNotNull(musicBean5);
        musicBean5.playing = Boolean.valueOf(this.playing);
        XLog.i(this.musicBean);
        MusicBean musicBean6 = this.musicBean;
        Intrinsics.checkNotNull(musicBean6);
        cmdToDevice(musicBean6);
    }

    @Override // android.media.RemoteController.OnClientUpdateListener
    public void onClientPlaybackStateUpdate(int state) {
        if (state == 2) {
            this.playing = false;
            MusicBean musicBean = this.musicBean;
            if (musicBean != null) {
                Intrinsics.checkNotNull(musicBean);
                musicBean.playing = Boolean.FALSE;
                MusicBean musicBean2 = this.musicBean;
                Intrinsics.checkNotNull(musicBean2);
                cmdToDevice(musicBean2);
                return;
            }
            return;
        }
        if (state != 3) {
            XLog.i("----" + state);
            return;
        }
        this.playing = true;
        MusicBean musicBean3 = this.musicBean;
        if (musicBean3 != null) {
            Intrinsics.checkNotNull(musicBean3);
            musicBean3.playing = Boolean.TRUE;
            MusicBean musicBean4 = this.musicBean;
            Intrinsics.checkNotNull(musicBean4);
            cmdToDevice(musicBean4);
        }
    }

    @Override // android.media.RemoteController.OnClientUpdateListener
    public void onClientTransportControlUpdate(int transportControlFlags) {
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            registerRemoteController();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(@NotNull StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        super.onNotificationPosted(sbn);
        try {
            if (UserConfig.INSTANCE.getInstance().getMessagePushEnable()) {
                handlerNotification(sbn);
            }
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyNotificationService, Unit>() { // from class: com.qcwireless.smart.ui.device.push.service.MyNotificationService.onNotificationPosted.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MyNotificationService myNotificationService) {
                    invoke2(myNotificationService);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MyNotificationService ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    long wakeTime = companion.getInstance().getWakeTime();
                    if (BleOperateManager.getInstance().isConnected() || new DateUtil().getUnixTimestamp() <= wakeTime) {
                        return;
                    }
                    XLog.i("---------通知唤醒线程--------");
                    ThreadManager.getInstance().wakeUp();
                    companion.getInstance().setWakeTime(new DateUtil().getUnixTimestamp() + ((long) 60));
                    companion.getInstance().save();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        return 1;
    }

    public final void setRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.runnable = runnable;
    }

    @Override // android.media.RemoteController.OnClientUpdateListener
    public void onClientPlaybackStateUpdate(int state, long stateChangeTimeMs, long currentPosMs, float speed) {
        if (state == 2) {
            this.playing = false;
            MusicBean musicBean = this.musicBean;
            if (musicBean != null) {
                Intrinsics.checkNotNull(musicBean);
                musicBean.playing = Boolean.FALSE;
                MusicBean musicBean2 = this.musicBean;
                Intrinsics.checkNotNull(musicBean2);
                cmdToDevice(musicBean2);
                return;
            }
            return;
        }
        if (state != 3) {
            XLog.i("----" + state);
            return;
        }
        this.playing = true;
        MusicBean musicBean3 = this.musicBean;
        if (musicBean3 != null) {
            Intrinsics.checkNotNull(musicBean3);
            musicBean3.playing = Boolean.TRUE;
            MusicBean musicBean4 = this.musicBean;
            Intrinsics.checkNotNull(musicBean4);
            cmdToDevice(musicBean4);
        }
    }
}
