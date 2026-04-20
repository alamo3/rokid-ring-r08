package com.qcwireless.smart.ui.device.push.service;

import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.friends.event.PushCidEvent;
import com.qcwireless.smart.ui.friends.event.PushMessageEvent;
import com.qcwireless.smart.ui.friends.model.PushMessageModel;
import com.squareup.moshi.JsonAdapter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/device/push/service/MyFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "()V", "handleDataMessage", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "", "onMessageReceived", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "token", "sendRegistrationToServer", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyFirebaseMessagingService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyFirebaseMessagingService.kt\ncom/qcwireless/smart/ui/device/push/service/MyFirebaseMessagingService\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,135:1\n99#2:136\n33#3:137\n85#3:138\n*S KotlinDebug\n*F\n+ 1 MyFirebaseMessagingService.kt\ncom/qcwireless/smart/ui/device/push/service/MyFirebaseMessagingService\n*L\n116#1:136\n116#1:137\n116#1:138\n*E\n"})
public final class MyFirebaseMessagingService extends FirebaseMessagingService {
    private final void handleDataMessage(Map<String, String> data) {
        XLog.tag("FireBaseTest").i("handleFirebaseMessaging->handleDataMessage: " + data);
        String str = data.get("transmission");
        if (str == null || str.length() <= 0) {
            return;
        }
        EventBus.getDefault().post(new PushMessageEvent(str));
        try {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<PushMessageModel>() { // from class: com.qcwireless.smart.ui.device.push.service.MyFirebaseMessagingService$handleDataMessage$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            new NotificationUtils(QCApplication.INSTANCE.getCONTEXT()).initLoveClickNotification((PushMessageModel) jsonAdapterAdapter.fromJson(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void sendRegistrationToServer(String token) {
        XLog.tag("FireBaseTest").i("sendRegistrationToServer: " + token);
        EventBus.getDefault().postSticky(new PushCidEvent(token));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(@NotNull RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        XLog.tag("FireBaseTest").i("handleFirebaseMessaging->onMessageReceived:111");
        Map<String, String> data = remoteMessage.getData();
        XLog.tag("FireBaseTest").i("handleFirebaseMessaging->handleDataMessage data11:" + data);
        Map<String, String> data2 = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
        if (data2.isEmpty()) {
            return;
        }
        XLog.tag("FireBaseTest").i(" handleFirebaseMessaging->handleDataMessage:" + remoteMessage.getData());
        Map<String, String> data3 = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data3, "getData(...)");
        handleDataMessage(data3);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        super.onNewToken(token);
        XLog.tag("FireBaseTest").i("onNewToken->token:" + token);
        sendRegistrationToServer(token);
    }
}
