package com.qcwireless.smart.ui.mine.chat;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.qc_utils.app.AppUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.ktx.ActivityExtKt;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityQcChatBinding;
import com.qcwireless.smart.ui.base.bean.response.cs.WsChatMessage;
import com.qcwireless.smart.ui.base.imagepicker.ImagePicker;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImage;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.ws.WebsocketRepository;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.mine.chat.QcChatActivity;
import com.qcwireless.smart.ui.mine.chat.bean.ChatMessageBean;
import com.qcwireless.smart.ui.mine.chat.bean.Message;
import com.qcwireless.smart.ui.mine.chat.bean.MessagesFixtures;
import com.squareup.moshi.JsonAdapter;
import com.stfalcon.chatkit.commons.models.IMessage;
import com.stfalcon.chatkit.messages.MessagesList;
import com.stfalcon.chatkit.messages.MessagesListAdapter;
import com.stfalcon.chatkit.messages.MessagesListStyle;
import com.zhangke.websocket.SocketListener;
import com.zhangke.websocket.WebSocketHandler;
import com.zhangke.websocket.WebSocketManager;
import com.zhangke.websocket.WebSocketSetting;
import com.zhangke.websocket.response.ErrorResponse;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.java_websocket.framing.Framedata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0003[\\]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0014¢\u0006\u0004\b&\u0010\u0003J)\u0010+\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0014¢\u0006\u0004\b-\u0010\u0003J\u0015\u0010.\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b.\u0010\u0010J\u0015\u0010/\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b/\u0010\u0010J'\u00100\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b0\u00101R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u00060ER\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\bM\u0010;R\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006^"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity;", "Lcom/qcwireless/smart/ui/mine/chat/ChatBaseActivity;", "<init>", "()V", "", "initData", "initAdapter", "", "uid", "initWebsocket", "(J)V", "destroyWs", "getContactId", "", "text", "commitChat", "(Ljava/lang/String;)V", ImagesContract.URL, "commitChatWithImage", "getChatMessage", "showPictureSelectorDialog", "toCustomCamera", "toAlbum", "filePath", "", "sampleRatio", "Landroid/graphics/Bitmap;", "compressImageBySampling", "(Ljava/lang/String;I)Landroid/graphics/Bitmap;", "bitmap", "quality", "outputFilePath", "compressImageByQuality", "(Landroid/graphics/Bitmap;ILjava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "serviceMessage", "uploadFile", "compressImage", "(Ljava/lang/String;II)V", "Lcom/qcwireless/smart/databinding/ActivityQcChatBinding;", "e", "Lcom/qcwireless/smart/databinding/ActivityQcChatBinding;", "binding", "Lcom/zhangke/websocket/WebSocketManager;", "f", "Lcom/zhangke/websocket/WebSocketManager;", "wsManager", "g", "Ljava/lang/String;", "chatMessage", "Lcom/stfalcon/chatkit/messages/MessagesList;", "h", "Lcom/stfalcon/chatkit/messages/MessagesList;", "messagesList", "Lcom/zhangke/websocket/WebSocketSetting;", "i", "Lcom/zhangke/websocket/WebSocketSetting;", "setting", "Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity$MyWsConnectListener;", "j", "Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity$MyWsConnectListener;", "myWsConnectListener", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "k", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "imagePicker", "l", "UPLOAD_URL", "Lokhttp3/OkHttpClient;", "m", "Lokhttp3/OkHttpClient;", "client", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "n", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "getCallback", "()Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "setCallback", "(Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;)V", "callback", "CameraPermissionCallback", "MyWsConnectListener", "UnsafeOkHttpClient", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQcChatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QcChatActivity.kt\ncom/qcwireless/smart/ui/mine/chat/QcChatActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,779:1\n58#2,23:780\n93#2,3:803\n54#3,9:806\n63#3,2:816\n86#3,38:818\n65#3:856\n1#4:815\n260#5:857\n*S KotlinDebug\n*F\n+ 1 QcChatActivity.kt\ncom/qcwireless/smart/ui/mine/chat/QcChatActivity\n*L\n191#1:780,23\n191#1:803,3\n115#1:806,9\n115#1:816,2\n115#1:818,38\n115#1:856\n115#1:815\n184#1:857\n*E\n"})
public final class QcChatActivity extends ChatBaseActivity {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ActivityQcChatBinding binding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public WebSocketManager wsManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public MessagesList messagesList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public WebSocketSetting setting;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String chatMessage = "";

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MyWsConnectListener myWsConnectListener = new MyWsConnectListener();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ImagePicker imagePicker = new ImagePicker();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String UPLOAD_URL = "https://api2.qcwxkjvip.com/ui/customer/image/upload";

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final OkHttpClient client = new UnsafeOkHttpClient().getUnsafeOkHttpClient();

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ImagePicker.Callback callback = new ImagePicker.Callback() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity$callback$1
        @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
        public void cropConfig(@NotNull CropImage.ActivityBuilder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.setMultiTouchEnabled(false).setCropShape(CropImageView.CropShape.RECTANGLE).setGuidelines(CropImageView.Guidelines.OFF).setAspectRatio(720, 1080);
        }

        @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
        public void onCropImage(@Nullable Uri imageUri) throws IOException {
            if (imageUri != null) {
                XLog.i(imageUri);
                QcChatActivity.compressImage$default(this.a, String.valueOf(imageUri.getPath()), 60, 0, 4, null);
                this.a.uploadFile(String.valueOf(imageUri.getPath()));
            }
        }

        @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
        public void onPickImage(@Nullable Uri imageUri) {
        }
    };

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity$CameraPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CameraPermissionCallback implements OnPermissionCallback {
        public CameraPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                String string = QcChatActivity.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                XXPermissions.startPermissionActivity((Activity) QcChatActivity.this, permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                QcChatActivity.this.toCustomCamera();
                return;
            }
            String string = QcChatActivity.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J#\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u0002H\nH\u0016¢\u0006\u0002\u0010\u000eJ#\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u0002H\nH\u0016¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity$MyWsConnectListener;", "Lcom/zhangke/websocket/SocketListener;", "(Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity;)V", "onConnectFailed", "", "e", "", "onConnected", "onDisconnect", "onMessage", "T", "bytes", "Ljava/nio/ByteBuffer;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)V", "message", "", "(Ljava/lang/String;Ljava/lang/Object;)V", "onPing", "framedata", "Lorg/java_websocket/framing/Framedata;", "onPong", "onSendDataError", "errorResponse", "Lcom/zhangke/websocket/response/ErrorResponse;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyWsConnectListener implements SocketListener {
        public MyWsConnectListener() {
        }

        @Override // com.zhangke.websocket.SocketListener
        public void onConnectFailed(@NotNull Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
        }

        @Override // com.zhangke.websocket.SocketListener
        public void onConnected() {
        }

        @Override // com.zhangke.websocket.SocketListener
        public void onDisconnect() {
        }

        @Override // com.zhangke.websocket.SocketListener
        public <T> void onMessage(@NotNull ByteBuffer bytes, T data) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
        }

        @Override // com.zhangke.websocket.SocketListener
        public void onPing(@NotNull Framedata framedata) {
            Intrinsics.checkNotNullParameter(framedata, "framedata");
        }

        @Override // com.zhangke.websocket.SocketListener
        public void onPong(@NotNull Framedata framedata) {
            Intrinsics.checkNotNullParameter(framedata, "framedata");
        }

        @Override // com.zhangke.websocket.SocketListener
        public void onSendDataError(@NotNull ErrorResponse errorResponse) {
            Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        }

        @Override // com.zhangke.websocket.SocketListener
        public <T> void onMessage(@NotNull final String message, T data) {
            Intrinsics.checkNotNullParameter(message, "message");
            final QcChatActivity qcChatActivity = QcChatActivity.this;
            ThreadExtKt.ktxRunOnUi(this, new Function1<MyWsConnectListener, Unit>() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity$MyWsConnectListener$onMessage$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(QcChatActivity.MyWsConnectListener myWsConnectListener) {
                    invoke2(myWsConnectListener);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull QcChatActivity.MyWsConnectListener ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String str = message;
                    JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<ChatMessageBean>() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity$MyWsConnectListener$onMessage$1$invoke$$inlined$fromJson$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                    ChatMessageBean chatMessageBean = (ChatMessageBean) jsonAdapterAdapter.fromJson(str);
                    if (chatMessageBean == null) {
                        XLog.i("消息体为空");
                        return;
                    }
                    XLog.i(Boolean.valueOf(AppUtil.isApplicationBroughtToBackground(qcChatActivity)));
                    qcChatActivity.serviceMessage(chatMessageBean.getContent());
                    if (!AppUtil.isApplicationBroughtToBackground(qcChatActivity) || UserConfig.INSTANCE.getInstance().getDisturbFlag()) {
                        return;
                    }
                    new NotificationUtils(QCApplication.INSTANCE.getCONTEXT()).initCSNotification();
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/QcChatActivity$UnsafeOkHttpClient;", "", "()V", "getUnsafeOkHttpClient", "Lokhttp3/OkHttpClient;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class UnsafeOkHttpClient {
        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getUnsafeOkHttpClient$lambda$0(String str, SSLSession sSLSession) {
            return true;
        }

        @NotNull
        public final OkHttpClient getUnsafeOkHttpClient() throws NoSuchAlgorithmException, KeyManagementException {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity$UnsafeOkHttpClient$getUnsafeOkHttpClient$trustAllCerts$1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(@Nullable X509Certificate[] chain, @Nullable String authType) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(@Nullable X509Certificate[] chain, @Nullable String authType) {
                }

                @Override // javax.net.ssl.X509TrustManager
                @NotNull
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            Intrinsics.checkNotNull(socketFactory);
            TrustManager trustManager = trustManagerArr[0];
            Intrinsics.checkNotNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            return builder.sslSocketFactory(socketFactory, (X509TrustManager) trustManager).hostnameVerifier(new HostnameVerifier() { // from class: com.realsil.sdk.bbpro.s7.w
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return QcChatActivity.UnsafeOkHttpClient.getUnsafeOkHttpClient$lambda$0(str, sSLSession);
                }
            }).build();
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.chat.QcChatActivity$getChatMessage$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.chat.QcChatActivity$getChatMessage$1", f = "QcChatActivity.kt", i = {0}, l = {524, 525}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = QcChatActivity.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                WebsocketRepository getInstance = WebsocketRepository.INSTANCE.getGetInstance();
                String contactId = UserConfig.INSTANCE.getInstance().getContactId();
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = getInstance.getChatList(contactId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final QcChatActivity qcChatActivity = QcChatActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity.getChatMessage.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<WsChatMessage>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull final NetState<List<WsChatMessage>> netState, @NotNull Continuation<? super Unit> continuation) {
                    CoroutineScope coroutineScope2 = coroutineScope;
                    final QcChatActivity qcChatActivity2 = qcChatActivity;
                    ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity.getChatMessage.1.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                            invoke2(coroutineScope3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            qcChatActivity2.dismissLoadingDialog();
                            List<WsChatMessage> listIsSuccess = netState.isSuccess();
                            if (listIsSuccess != null && listIsSuccess.size() == 0) {
                                QcChatActivity.super.getMessagesAdapter().clear();
                                QcChatActivity.super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServer(qcChatActivity2.getString(R.string.ring_text_mine_101)), true);
                                QcChatActivity.super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromLocal(qcChatActivity2.getString(R.string.ring_text_mine_102), qcChatActivity2.getString(R.string.ring_text_mine_103), qcChatActivity2.getString(R.string.ring_text_mine_104), qcChatActivity2.getString(R.string.ring_text_mine_105), qcChatActivity2.getString(R.string.ring_text_mine_107), qcChatActivity2.getString(R.string.ring_text_mine_110)), true);
                                return;
                            }
                            List<WsChatMessage> listIsSuccess2 = netState.isSuccess();
                            if (listIsSuccess2 != null) {
                                QcChatActivity qcChatActivity3 = qcChatActivity2;
                                for (WsChatMessage wsChatMessage : listIsSuccess2) {
                                    if (Intrinsics.areEqual(wsChatMessage.getFromUser(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()))) {
                                        String content = wsChatMessage.getContent();
                                        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
                                        if (StringsKt.startsWith$default(content, "http://api2.qcwxkjvip.com/", false, 2, (Object) null)) {
                                            QcChatActivity.super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageWithUrl("", wsChatMessage.getContent()), true);
                                        } else {
                                            QcChatActivity.super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessage(wsChatMessage.getContent()), true);
                                        }
                                    } else {
                                        String content2 = wsChatMessage.getContent();
                                        Intrinsics.checkNotNullExpressionValue(content2, "getContent(...)");
                                        if (StringsKt.startsWith$default(content2, "http://api2.qcwxkjvip.com/", false, 2, (Object) null)) {
                                            QcChatActivity.super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServerWidthImage(wsChatMessage.getContent()), true);
                                        } else {
                                            QcChatActivity.super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServer(wsChatMessage.getContent()), true);
                                        }
                                    }
                                }
                            }
                        }
                    });
                    return Unit.a;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.chat.QcChatActivity$getContactId$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.chat.QcChatActivity$getContactId$1", f = "QcChatActivity.kt", i = {}, l = {414, 414}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10511(Continuation<? super C10511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return QcChatActivity.this.new C10511(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WebsocketRepository getInstance = WebsocketRepository.INSTANCE.getGetInstance();
                this.label = 1;
                obj = getInstance.getWebsocketContactId(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final QcChatActivity qcChatActivity = QcChatActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity.getContactId.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    qcChatActivity.getChatMessage();
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10511) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    private final void commitChat(String text) {
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessage(text), true);
        WebSocketManager webSocketManager = this.wsManager;
        if (webSocketManager == null || !webSocketManager.isConnect()) {
            return;
        }
        ChatMessageBean chatMessageBean = new ChatMessageBean();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        chatMessageBean.setId(string);
        chatMessageBean.setSendTime(new Date().getTime());
        chatMessageBean.setClient(1);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        chatMessageBean.setHdVersion(companion.getInstance().getHwVersion());
        chatMessageBean.setToContactId(companion.getInstance().getContactId());
        chatMessageBean.setContent(text);
        ChatMessageBean.FromUser fromUser = new ChatMessageBean.FromUser();
        fromUser.setId(String.valueOf(companion.getInstance().getUid()));
        fromUser.setDisplayName(String.valueOf(companion.getInstance().getUid()));
        chatMessageBean.setFromUser(fromUser);
        WebSocketManager webSocketManager2 = this.wsManager;
        if (webSocketManager2 != null) {
            webSocketManager2.send(MoshiUtilsKt.toJson(chatMessageBean));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void commitChatWithImage(String url) {
        ActivityQcChatBinding activityQcChatBinding = this.binding;
        if (activityQcChatBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding = null;
        }
        ViewKt.gone(activityQcChatBinding.c);
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageWithUrl(getString(R.string.ring_text_mine_129), url), true);
        WebSocketManager webSocketManager = this.wsManager;
        if (webSocketManager == null || !webSocketManager.isConnect()) {
            return;
        }
        ChatMessageBean chatMessageBean = new ChatMessageBean();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        chatMessageBean.setType("image");
        chatMessageBean.setId(string);
        chatMessageBean.setSendTime(new Date().getTime());
        chatMessageBean.setClient(1);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        chatMessageBean.setHdVersion(companion.getInstance().getHwVersion());
        chatMessageBean.setToContactId(companion.getInstance().getContactId());
        chatMessageBean.setContent(url);
        ChatMessageBean.FromUser fromUser = new ChatMessageBean.FromUser();
        fromUser.setId(String.valueOf(companion.getInstance().getUid()));
        fromUser.setDisplayName(String.valueOf(companion.getInstance().getUid()));
        chatMessageBean.setFromUser(fromUser);
        WebSocketManager webSocketManager2 = this.wsManager;
        if (webSocketManager2 != null) {
            webSocketManager2.send(MoshiUtilsKt.toJson(chatMessageBean));
        }
    }

    public static /* synthetic */ void compressImage$default(QcChatActivity qcChatActivity, String str, int i, int i2, int i3, Object obj) throws IOException {
        if ((i3 & 4) != 0) {
            i2 = 2;
        }
        qcChatActivity.compressImage(str, i, i2);
    }

    private final void compressImageByQuality(Bitmap bitmap, int quality, String outputFilePath) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, byteArrayOutputStream);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(outputFilePath);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private final Bitmap compressImageBySampling(String filePath, int sampleRatio) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePath, options);
        options.inSampleSize = sampleRatio;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(filePath, options);
    }

    private final void destroyWs() {
        try {
            WebSocketManager webSocketManager = this.wsManager;
            if (webSocketManager != null) {
                if (webSocketManager != null) {
                    webSocketManager.removeListener(this.myWsConnectListener);
                }
                WebSocketManager webSocketManager2 = this.wsManager;
                if (webSocketManager2 != null) {
                    webSocketManager2.disConnect();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getChatMessage() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    private final void getContactId() {
        showLoadingDialogTimeout(20000);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new C10511(null), 3, null);
    }

    private final void initAdapter() {
        super.setMessagesAdapter(new MessagesListAdapter<>(super.getSenderId(), super.getImageLoader()));
        super.getMessagesAdapter().enableSelectionMode(this);
        super.getMessagesAdapter().setLoadMoreListener(this);
        MessagesList messagesList = this.messagesList;
        Intrinsics.checkNotNull(messagesList);
        messagesList.setAdapter((MessagesListAdapter) super.getMessagesAdapter());
        super.getMessagesAdapter().registerViewClickListener(R.id.messageText_1, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.g
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$7(this.a, view, (Message) iMessage);
            }
        });
        super.getMessagesAdapter().registerViewClickListener(R.id.messageText_2, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.n
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$8(this.a, view, (Message) iMessage);
            }
        });
        super.getMessagesAdapter().registerViewClickListener(R.id.messageText_3, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.o
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$9(this.a, view, (Message) iMessage);
            }
        });
        super.getMessagesAdapter().registerViewClickListener(R.id.toCs, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.p
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$10(this.a, view, (Message) iMessage);
            }
        });
        super.getMessagesAdapter().registerViewClickListener(R.id.q_toCs, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.q
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$11(this.a, view, (Message) iMessage);
            }
        });
        super.getMessagesAdapter().registerViewClickListener(R.id.qudao_messageText_1, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.r
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$12(this.a, view, (Message) iMessage);
            }
        });
        super.getMessagesAdapter().registerViewClickListener(R.id.qudao_messageText_2, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.s
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$13(this.a, view, (Message) iMessage);
            }
        });
        super.getMessagesAdapter().registerViewClickListener(R.id.qudao_messageText_3, new MessagesListAdapter.OnMessageViewClickListener() { // from class: com.realsil.sdk.bbpro.s7.t
            @Override // com.stfalcon.chatkit.messages.MessagesListAdapter.OnMessageViewClickListener
            public final void onMessageViewClick(View view, IMessage iMessage) {
                QcChatActivity.initAdapter$lambda$14(this.a, view, (Message) iMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$10(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        XLog.i(textView.getText());
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessage(textView.getText().toString()), true);
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextRespMessageFromLocalQuDao(this$0.getString(R.string.ring_text_mine_113), this$0.getString(R.string.ring_text_mine_114), this$0.getString(R.string.ring_text_mine_115), this$0.getString(R.string.ring_text_mine_116), this$0.getString(R.string.ring_text_mine_117)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$11(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        XLog.i(((TextView) view).getText());
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessage(this$0.getString(R.string.ring_text_mine_118)), true);
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextRespMessageFromLocalQuDao(this$0.getString(R.string.ring_text_mine_113), this$0.getString(R.string.ring_text_mine_114), this$0.getString(R.string.ring_text_mine_115), this$0.getString(R.string.ring_text_mine_116), this$0.getString(R.string.ring_text_mine_117)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$12(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        XLog.i(textView.getText());
        this$0.commitChat(textView.getText().toString());
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServer(this$0.getString(R.string.ring_text_mine_101)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$13(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        XLog.i(textView.getText());
        this$0.commitChat(textView.getText().toString());
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServer(this$0.getString(R.string.ring_text_mine_101)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$14(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        XLog.i(textView.getText());
        this$0.commitChat(textView.getText().toString());
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServer(this$0.getString(R.string.ring_text_mine_101)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$7(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MessagesListAdapter<Message> messagesAdapter = super.getMessagesAdapter();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        messagesAdapter.addToStart(MessagesFixtures.getTextMessage(((TextView) view).getText().toString()), true);
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextRespMessageFromLocal("", this$0.getString(R.string.ring_text_mine_109), this$0.getString(R.string.ring_text_mine_110)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$8(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MessagesListAdapter<Message> messagesAdapter = super.getMessagesAdapter();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        messagesAdapter.addToStart(MessagesFixtures.getTextMessage(((TextView) view).getText().toString()), true);
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextRespMessageFromLocal("", this$0.getString(R.string.ring_text_mine_111), this$0.getString(R.string.ring_text_mine_110)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAdapter$lambda$9(QcChatActivity this$0, View view, Message message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        XLog.i(textView.getText());
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessage(textView.getText().toString()), true);
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextRespMessageFromLocal("", this$0.getString(R.string.ring_text_mine_112), this$0.getString(R.string.ring_text_mine_110)), true);
    }

    private final void initData() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        XLog.i(companion.getInstance().getContactId());
        XLog.i(Boolean.valueOf(companion.getInstance().getContactId().length() == 0));
        if (companion.getInstance().getContactId().length() == 0) {
            getContactId();
        } else {
            showLoadingDialog();
            getChatMessage();
        }
    }

    private final void initWebsocket(long uid) {
        WebSocketSetting webSocketSetting = new WebSocketSetting();
        this.setting = webSocketSetting;
        webSocketSetting.setConnectUrl("wss://api2.qcwxkjvip.com/websocket/ws/qc/" + uid + "?req=qc");
        WebSocketSetting webSocketSetting2 = this.setting;
        WebSocketSetting webSocketSetting3 = null;
        if (webSocketSetting2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setting");
            webSocketSetting2 = null;
        }
        webSocketSetting2.setConnectTimeout(30000);
        WebSocketSetting webSocketSetting4 = this.setting;
        if (webSocketSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setting");
            webSocketSetting4 = null;
        }
        webSocketSetting4.setConnectionLostTimeout(60);
        WebSocketSetting webSocketSetting5 = this.setting;
        if (webSocketSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setting");
            webSocketSetting5 = null;
        }
        webSocketSetting5.setReconnectFrequency(40);
        WebSocketSetting webSocketSetting6 = this.setting;
        if (webSocketSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setting");
            webSocketSetting6 = null;
        }
        webSocketSetting6.setProcessDataOnBackground(true);
        WebSocketHandler.registerNetworkChangedReceiver(this);
        WebSocketSetting webSocketSetting7 = this.setting;
        if (webSocketSetting7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setting");
            webSocketSetting7 = null;
        }
        webSocketSetting7.setReconnectWithNetworkChanged(true);
        WebSocketSetting webSocketSetting8 = this.setting;
        if (webSocketSetting8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setting");
        } else {
            webSocketSetting3 = webSocketSetting8;
        }
        WebSocketManager webSocketManagerInit = WebSocketHandler.init(webSocketSetting3);
        this.wsManager = webSocketManagerInit;
        Intrinsics.checkNotNull(webSocketManagerInit);
        webSocketManagerInit.addListener(this.myWsConnectListener);
        WebSocketManager webSocketManager = this.wsManager;
        Intrinsics.checkNotNull(webSocketManager);
        webSocketManager.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(QcChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) ChatSettingActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivityForResult(intent, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(QcChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityExtKt.hideKeyboard(this$0);
        ActivityQcChatBinding activityQcChatBinding = this$0.binding;
        ActivityQcChatBinding activityQcChatBinding2 = null;
        if (activityQcChatBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding = null;
        }
        ConstraintLayout csvPicture = activityQcChatBinding.c;
        Intrinsics.checkNotNullExpressionValue(csvPicture, "csvPicture");
        if (csvPicture.getVisibility() == 0) {
            ActivityQcChatBinding activityQcChatBinding3 = this$0.binding;
            if (activityQcChatBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityQcChatBinding2 = activityQcChatBinding3;
            }
            ViewKt.gone(activityQcChatBinding2.c);
            return;
        }
        ActivityQcChatBinding activityQcChatBinding4 = this$0.binding;
        if (activityQcChatBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityQcChatBinding2 = activityQcChatBinding4;
        }
        ViewKt.visible(activityQcChatBinding2.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(QcChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toAlbum();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(QcChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        PermissionUtilKt.requestCameraPermission((FragmentActivity) activity, this$0.new CameraPermissionCallback());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(QcChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!NetWorkUtils.INSTANCE.isNetworkAvailable(this$0)) {
            String string = this$0.getString(R.string.qc_text_223);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        } else {
            if (this$0.chatMessage.length() == 0) {
                return;
            }
            this$0.commitChat(this$0.chatMessage);
            ActivityQcChatBinding activityQcChatBinding = this$0.binding;
            if (activityQcChatBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityQcChatBinding = null;
            }
            activityQcChatBinding.k.setText((CharSequence) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    private final void showPictureSelectorDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_photo);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_take_photo);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_take_picture);
        ((TextView) contentView.findViewById(R.id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.showPictureSelectorDialog$lambda$15(objectRef, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.showPictureSelectorDialog$lambda$16(this.a, objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.showPictureSelectorDialog$lambda$17(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$15(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$16(QcChatActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        PermissionUtilKt.requestCameraPermission((FragmentActivity) activity, this$0.new CameraPermissionCallback());
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$17(QcChatActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.toAlbum();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    private final void toAlbum() {
        this.imagePicker.startGallery(this, this.callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toCustomCamera() {
        this.imagePicker.startCamera(this, this.callback);
    }

    public final void compressImage(@NotNull String filePath, int quality, int sampleRatio) throws IOException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File fileCreateTempFile = File.createTempFile("temp_image", ".jpg", new File(filePath).getParentFile());
        Bitmap bitmapCompressImageBySampling = compressImageBySampling(filePath, sampleRatio);
        if (bitmapCompressImageBySampling != null) {
            String absolutePath = fileCreateTempFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            compressImageByQuality(bitmapCompressImageBySampling, quality, absolutePath);
            fileCreateTempFile.renameTo(new File(filePath));
        }
    }

    @NotNull
    public final ImagePicker.Callback getCallback() {
        return this.callback;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 101) {
            initData();
        } else {
            this.imagePicker.onActivityResult(this, requestCode, resultCode, data);
        }
    }

    @Override // com.qcwireless.smart.ui.mine.chat.ChatBaseActivity, com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityQcChatBinding activityQcChatBindingInflate = ActivityQcChatBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityQcChatBindingInflate, "inflate(...)");
        this.binding = activityQcChatBindingInflate;
        if (activityQcChatBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBindingInflate = null;
        }
        ConstraintLayout root = activityQcChatBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        destroyWs();
    }

    public final void serviceMessage(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServer(text), true);
    }

    public final void setCallback(@NotNull ImagePicker.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.callback = callback;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        getWindow().setSoftInputMode(32);
        this.messagesList = (MessagesList) findViewById(R.id.messagesList);
        ActivityQcChatBinding activityQcChatBinding = this.binding;
        ActivityQcChatBinding activityQcChatBinding2 = null;
        if (activityQcChatBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding = null;
        }
        activityQcChatBinding.m.h.setText(getString(R.string.ring_text_mine_100));
        ViewKt.visible(activityQcChatBinding.m.g);
        activityQcChatBinding.m.g.setBackgroundResource(R.mipmap.cs_setting);
        activityQcChatBinding.m.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        initAdapter();
        initData();
        ActivityQcChatBinding activityQcChatBinding3 = this.binding;
        if (activityQcChatBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding3 = null;
        }
        activityQcChatBinding3.k.requestFocus();
        ActivityQcChatBinding activityQcChatBinding4 = this.binding;
        if (activityQcChatBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding4 = null;
        }
        MessagesListStyle listStyle = activityQcChatBinding4.l.getListStyle();
        listStyle.t = SkinCompatResources.getColor(this, R.color.mine_common_1);
        listStyle.O = SkinCompatResources.getColor(this, R.color.mine_common_1);
        listStyle.A = SkinCompatResources.getColor(this, R.color.mine_common_1);
        listStyle.U = SkinCompatResources.getColor(this, R.color.mine_common_1);
        listStyle.x = SkinCompatResources.getColor(this, R.color.mine_common_1);
        listStyle.R = SkinCompatResources.getColor(this, R.color.mine_common_1);
        listStyle.c0 = SkinCompatResources.getDrawable(this, R.drawable.bg_rect_ffffff_corner_12);
        listStyle.d0 = SkinCompatResources.getDrawable(this, R.drawable.bg_rect_ffffff_corner_12_1);
        getMessagesAdapter().setStyle(listStyle);
        initWebsocket(UserConfig.INSTANCE.getInstance().getUid());
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromServer(getString(R.string.ring_text_mine_101)), true);
        super.getMessagesAdapter().addToStart(MessagesFixtures.getTextMessageFromLocal(getString(R.string.ring_text_mine_102), getString(R.string.ring_text_mine_103), getString(R.string.ring_text_mine_104), getString(R.string.ring_text_mine_105), getString(R.string.ring_text_mine_107), getString(R.string.ring_text_mine_110)), true);
        MessagesList messagesList = this.messagesList;
        if (messagesList != null) {
            messagesList.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity.setupViews.2
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, newState);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    if ((recyclerView.computeVerticalScrollOffset() / 600.0f) * 255 <= 30.0f) {
                        try {
                            if (QcChatActivity.this.getMessagesAdapter().getItemCount() >= 9) {
                                ActivityExtKt.hideKeyboard(QcChatActivity.this);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }
        ActivityQcChatBinding activityQcChatBinding5 = this.binding;
        if (activityQcChatBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding5 = null;
        }
        activityQcChatBinding5.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.setupViews$lambda$2(this.a, view);
            }
        });
        ActivityQcChatBinding activityQcChatBinding6 = this.binding;
        if (activityQcChatBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding6 = null;
        }
        EditText messageInput = activityQcChatBinding6.k;
        Intrinsics.checkNotNullExpressionValue(messageInput, "messageInput");
        messageInput.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity$setupViews$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ActivityQcChatBinding activityQcChatBinding7 = this.a.binding;
                ActivityQcChatBinding activityQcChatBinding8 = null;
                if (activityQcChatBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityQcChatBinding7 = null;
                }
                ViewKt.gone(activityQcChatBinding7.c);
                ActivityQcChatBinding activityQcChatBinding9 = this.a.binding;
                if (activityQcChatBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityQcChatBinding9 = null;
                }
                activityQcChatBinding9.k.requestFocus();
                QcChatActivity qcChatActivity = this.a;
                ActivityQcChatBinding activityQcChatBinding10 = qcChatActivity.binding;
                if (activityQcChatBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityQcChatBinding10 = null;
                }
                qcChatActivity.chatMessage = activityQcChatBinding10.k.getText().toString();
                if (this.a.chatMessage.length() > 0) {
                    ActivityQcChatBinding activityQcChatBinding11 = this.a.binding;
                    if (activityQcChatBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityQcChatBinding11 = null;
                    }
                    ViewKt.visible(activityQcChatBinding11.h);
                    ActivityQcChatBinding activityQcChatBinding12 = this.a.binding;
                    if (activityQcChatBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityQcChatBinding8 = activityQcChatBinding12;
                    }
                    ViewKt.gone(activityQcChatBinding8.d);
                    return;
                }
                ActivityQcChatBinding activityQcChatBinding13 = this.a.binding;
                if (activityQcChatBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityQcChatBinding13 = null;
                }
                ViewKt.gone(activityQcChatBinding13.h);
                ActivityQcChatBinding activityQcChatBinding14 = this.a.binding;
                if (activityQcChatBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityQcChatBinding8 = activityQcChatBinding14;
                }
                ViewKt.visible(activityQcChatBinding8.d);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        ActivityQcChatBinding activityQcChatBinding7 = this.binding;
        if (activityQcChatBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding7 = null;
        }
        activityQcChatBinding7.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.setupViews$lambda$4(this.a, view);
            }
        });
        ActivityQcChatBinding activityQcChatBinding8 = this.binding;
        if (activityQcChatBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQcChatBinding8 = null;
        }
        activityQcChatBinding8.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.setupViews$lambda$5(this.a, view);
            }
        });
        ActivityQcChatBinding activityQcChatBinding9 = this.binding;
        if (activityQcChatBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityQcChatBinding2 = activityQcChatBinding9;
        }
        activityQcChatBinding2.h.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QcChatActivity.setupViews$lambda$6(this.a, view);
            }
        });
    }

    public final void uploadFile(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File file = new File(filePath);
        this.client.newCall(new Request.Builder().url(this.UPLOAD_URL).header("token", UserConfig.INSTANCE.getInstance().getUserToken()).post(new MultipartBody.Builder(null, 1, null).setType(MultipartBody.k).addFormDataPart("file", file.getName(), RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse("application/octet-stream"))).build()).build()).enqueue(new Callback() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity.uploadFile.1
            @Override // okhttp3.Callback
            public void onFailure(@NotNull Call call, @NotNull IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                e.printStackTrace();
            }

            @Override // okhttp3.Callback
            public void onResponse(@NotNull Call call, @NotNull Response response) throws JSONException, IOException {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isSuccessful()) {
                    System.out.println((Object) ("File upload failed: " + response.message()));
                    return;
                }
                ResponseBody responseBodyBody = response.body();
                Intrinsics.checkNotNull(responseBodyBody);
                String strString = responseBodyBody.string();
                XLog.i(strString);
                final String string = new JSONObject(strString).getString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                final QcChatActivity qcChatActivity = QcChatActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<C10521, Unit>() { // from class: com.qcwireless.smart.ui.mine.chat.QcChatActivity$uploadFile$1$onResponse$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(QcChatActivity.C10521 c10521) {
                        invoke2(c10521);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull QcChatActivity.C10521 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        QcChatActivity qcChatActivity2 = qcChatActivity;
                        String url = string;
                        Intrinsics.checkNotNullExpressionValue(url, "$url");
                        qcChatActivity2.commitChatWithImage(url);
                    }
                });
            }
        });
    }
}
