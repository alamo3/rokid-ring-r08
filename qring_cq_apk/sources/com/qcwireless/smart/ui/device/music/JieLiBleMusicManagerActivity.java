package com.qcwireless.smart.ui.device.music;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.PowerManager;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.spp.SerialListener;
import com.oudmon.ble.base.bluetooth.spp.bean.MySongInfo;
import com.oudmon.ble.base.bluetooth.spp.jieli.BleMusicHandle;
import com.oudmon.ble.base.communication.file.EbookHandle;
import com.oudmon.ble.base.communication.file.IEbookCallback;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomListDialog;
import com.qcwireless.smart.base.dialog.MusicEditDialog;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.dialog.bean.ListDataBean;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.FinishMusicAddFirstEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MusicToDeviceEvent;
import com.qcwireless.smart.base.ktx.SystemServiceExtKt;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.GetFilePathFromUri;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMusicManagerBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.device.MusicRepository;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupModel;
import com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity;
import com.qcwireless.smart.ui.device.music.adapter.MusicManagerListAdapter;
import com.qcwireless.smart.ui.device.music.adapter.MusicMenuListAdapter;
import com.qcwireless.smart.ui.device.music.bean.MenuSongBean;
import com.qcwireless.smart.ui.device.music.bean.MusicToDeviceBean;
import com.qcwireless.smart.ui.device.music.bean.Song;
import com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001f\u0010 J)\u0010%\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0014¢\u0006\u0004\b(\u0010\u0003R\u0014\u0010,\u001a\u00020)8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0018\u0010Q\u001a\u00060NR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010AR\u0016\u0010V\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010[\u001a\b\u0018\u00010WR\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006a"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/JieLiBleMusicManagerActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "getFileList", "sendMusic", "connectDevice", "Landroid/view/View;", "view", "", "pos", "showPopWindow", "(Landroid/view/View;I)V", "", "text", "showMyMusicNameDialog", "(Ljava/lang/String;)V", "showMenusListDialog", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "song", "showSingleMusicToMenusListDialog", "(Lcom/qcwireless/smart/ui/device/music/bean/Song;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "onAttachedToWindow", "onDestroy", "", "a", "J", "FLAG_HOMEKEY_DISPATCHED", "Lcom/qcwireless/smart/databinding/ActivityMusicManagerBinding;", "b", "Lcom/qcwireless/smart/databinding/ActivityMusicManagerBinding;", "binding", "Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel;", "c", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicMenuListAdapter;", "d", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicMenuListAdapter;", "musicMenuAdapter", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter;", "e", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter;", "deviceMusicAdapter", "", "f", "Z", "editFlag", "g", "selectFlag", "Ljava/io/File;", "h", "Ljava/io/File;", "currMusicFile", "i", "I", "totalIndex", "j", "currIndex", "Lcom/qcwireless/smart/ui/device/music/JieLiBleMusicManagerActivity$TimeoutRunnable;", "k", "Lcom/qcwireless/smart/ui/device/music/JieLiBleMusicManagerActivity$TimeoutRunnable;", "timeoutRunnable", "l", "syncToDevice", "m", "Ljava/lang/String;", "musicName", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "n", "Landroid/os/PowerManager$WakeLock;", "wakeLock", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "handler", "TimeoutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJieLiBleMusicManagerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JieLiBleMusicManagerActivity.kt\ncom/qcwireless/smart/ui/device/music/JieLiBleMusicManagerActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,736:1\n54#2,3:737\n16#3,9:740\n25#3,2:750\n86#3,38:752\n27#3:790\n1#4:749\n*S KotlinDebug\n*F\n+ 1 JieLiBleMusicManagerActivity.kt\ncom/qcwireless/smart/ui/device/music/JieLiBleMusicManagerActivity\n*L\n53#1:737,3\n250#1:740,9\n250#1:750,2\n250#1:752,38\n250#1:790\n250#1:749\n*E\n"})
public final class JieLiBleMusicManagerActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long FLAG_HOMEKEY_DISPATCHED = 2147483648L;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActivityMusicManagerBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MusicMenuListAdapter musicMenuAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MusicManagerListAdapter deviceMusicAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean editFlag;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean selectFlag;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public File currMusicFile;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int currIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TimeoutRunnable timeoutRunnable;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean syncToDevice;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String musicName;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PowerManager.WakeLock wakeLock;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/JieLiBleMusicManagerActivity$TimeoutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/music/JieLiBleMusicManagerActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TimeoutRunnable implements Runnable {
        public TimeoutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JieLiBleMusicManagerActivity.this.dismissLoadingDialog();
        }
    }

    public JieLiBleMusicManagerActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MusicManagerViewModel>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MusicManagerViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MusicManagerViewModel.class), qualifier, b);
            }
        });
        this.currIndex = 1;
        this.timeoutRunnable = new TimeoutRunnable();
        this.musicName = "";
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    private final void connectDevice() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFileList() {
        BleMusicHandle.getInstance().start(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MusicManagerViewModel getViewModel() {
        return (MusicManagerViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendMusic() {
        if (getViewModel().getBlockingQueue().size() > 0) {
            final MusicToDeviceBean musicToDeviceBean = getViewModel().getBlockingQueue().get(0);
            this.currMusicFile = new File(musicToDeviceBean.getFilePath());
            XLog.i(musicToDeviceBean);
            XLog.i(musicToDeviceBean.getFilePath() + "----------");
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.sendMusic.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) {
                    invoke2(jieLiBleMusicManagerActivity);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    BleMusicHandle.getInstance().setCurrFileType(BleMusicHandle.w);
                    boolean zExecuteFilePrepare = BleMusicHandle.getInstance().executeFilePrepare(musicToDeviceBean.getFilePath());
                    XLog.i(String.valueOf(zExecuteFilePrepare));
                    if (!zExecuteFilePrepare) {
                        ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.sendMusic.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) {
                                invoke2(jieLiBleMusicManagerActivity);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                String string = ktxRunOnUi.getString(R.string.qc_text_594);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                GlobalKt.showToast$default(string, 0, 1, null);
                            }
                        });
                        return;
                    }
                    File file = ktxRunOnBgSingle.currMusicFile;
                    Intrinsics.checkNotNull(file);
                    XLog.i(file.getName());
                    File file2 = ktxRunOnBgSingle.currMusicFile;
                    Intrinsics.checkNotNull(file2);
                    String name = file2.getName();
                    Intrinsics.checkNotNull(name);
                    String strSubstring = name.substring(0, name.length() - 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (strSubstring.length() > 15) {
                        strSubstring = name.substring(0, 15);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    XLog.i(strSubstring + ".mp3");
                    if (StringsKt.endsWith$default(strSubstring, ".mp3", false, 2, (Object) null)) {
                        BleMusicHandle.getInstance().cmdFileInit(strSubstring);
                        return;
                    }
                    BleMusicHandle.getInstance().cmdFileInit(strSubstring + ".mp3");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(JieLiBleMusicManagerActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        MenuSongBean menuSongBean = this$0.getViewModel().getMenusList().get(i);
        Bundle bundle = new Bundle();
        bundle.putInt("menuId", menuSongBean.getMenuId());
        bundle.putString("menuName", menuSongBean.getMenuName());
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) MyMenuMusicActivity.class);
        intent.setFlags(1);
        intent.putExtras(bundle);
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
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(JieLiBleMusicManagerActivity this$0, EasyAdapter.Operation operation, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Song song = this$0.getViewModel().getDeviceMusicList().get(i);
        song.setSelect(!song.getSelect());
        MusicManagerListAdapter musicManagerListAdapter = this$0.deviceMusicAdapter;
        if (musicManagerListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
            musicManagerListAdapter = null;
        }
        musicManagerListAdapter.notifyDataSetChanged();
        Song song2 = new Song();
        song2.setAlbumId(song.getAlbumId());
        song2.setDuration(song.getDuration());
        song2.setFirstName(song.getFirstName());
        song2.setName(song.getName());
        song2.setPath(song.getPath());
        song2.setSelect(song.getSelect());
        song2.setSinger(song.getSinger());
        song2.setSize(song.getSize());
        if (!song.getSelect()) {
            this$0.getViewModel().getAddList().remove(song2);
        } else if (!this$0.getViewModel().getAddList().contains(song2)) {
            this$0.getViewModel().getAddList().add(song2);
        }
        Drawable drawable = ContextCompat.getDrawable(this$0, R.mipmap.music_select_all);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        }
        Drawable drawable2 = ContextCompat.getDrawable(this$0, R.mipmap.music_select_all_not);
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        }
        if (this$0.getViewModel().getAddList().size() >= this$0.getViewModel().getDeviceMusicList().size()) {
            ActivityMusicManagerBinding activityMusicManagerBinding = this$0.binding;
            if (activityMusicManagerBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMusicManagerBinding = null;
            }
            activityMusicManagerBinding.n.setCompoundDrawables(null, drawable, null, null);
            return;
        }
        ActivityMusicManagerBinding activityMusicManagerBinding2 = this$0.binding;
        if (activityMusicManagerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding2 = null;
        }
        activityMusicManagerBinding2.n.setCompoundDrawables(null, drawable2, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMenusListDialog() {
        getViewModel().queryAllMenus();
        BottomListDialog bottomListDialogCreate = new BottomListDialog.Builder(getActivity()).create();
        bottomListDialogCreate.show();
        bottomListDialogCreate.initView();
        bottomListDialogCreate.setSubTitle(getString(R.string.qc_text_532));
        bottomListDialogCreate.setData(getViewModel().getMenusDialogList());
        bottomListDialogCreate.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.t5.c
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                JieLiBleMusicManagerActivity.showMenusListDialog$lambda$11(this.a, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMenusListDialog$lambda$11(JieLiBleMusicManagerActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MenuSongBean menuSongBean = this$0.getViewModel().getMenusList().get(i);
        XLog.i(menuSongBean);
        this$0.getViewModel().addMusicToMenus(this$0.getViewModel().getAddList(), menuSongBean.getMenuName(), menuSongBean.getMenuId());
        this$0.getViewModel().queryAllMenus();
        ActivityMusicManagerBinding activityMusicManagerBinding = this$0.binding;
        if (activityMusicManagerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding = null;
        }
        activityMusicManagerBinding.k.g.performClick();
    }

    private final void showMyMusicNameDialog(String text) {
        MusicEditDialog musicEditDialog = new MusicEditDialog(this, text);
        musicEditDialog.setOnTextConfirmListener(new MusicEditDialog.OnTextConfirmListener() { // from class: com.realsil.sdk.bbpro.t5.a
            @Override // com.qcwireless.smart.base.dialog.MusicEditDialog.OnTextConfirmListener
            public final void OnConfirm(String str) {
                JieLiBleMusicManagerActivity.showMyMusicNameDialog$lambda$10(this.a, str);
            }
        });
        musicEditDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMyMusicNameDialog$lambda$10(JieLiBleMusicManagerActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            this$0.getViewModel().addSongMenu(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPopWindow(View view, final int pos) {
        String string = getString(R.string.qc_text_534);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        new WPopup.Builder(this).setData(CollectionsKt.mutableListOf(new WPopupModel(string, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(ContextCompat.getColor(this, R.color.music_common_1)).setPopupBgColor(ContextCompat.getColor(this, R.color.music_common_1)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$showPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Song song = this.a.getViewModel().getDeviceMusicList().get(pos);
                if (position != 0) {
                    return;
                }
                this.a.getViewModel().deleteSingMusicJieLiBle(song, pos);
            }
        }).create().showAtView(view);
    }

    private final void showSingleMusicToMenusListDialog(final Song song) {
        getViewModel().queryAllMenus();
        BottomListDialog bottomListDialogCreate = new BottomListDialog.Builder(getActivity()).create();
        bottomListDialogCreate.show();
        bottomListDialogCreate.initView();
        bottomListDialogCreate.setSubTitle(getString(R.string.qc_text_532));
        bottomListDialogCreate.setData(getViewModel().getMenusDialogList());
        bottomListDialogCreate.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.t5.b
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                JieLiBleMusicManagerActivity.showSingleMusicToMenusListDialog$lambda$12(this.a, song, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSingleMusicToMenusListDialog$lambda$12(JieLiBleMusicManagerActivity this$0, Song song, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(song, "$song");
        MenuSongBean menuSongBean = this$0.getViewModel().getMenusList().get(i);
        this$0.getViewModel().addSingleMusicToMenus(song, menuSongBean.getMenuName(), menuSongBean.getMenuId());
        this$0.getViewModel().queryAllMenus();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            final Uri data2 = data != null ? data.getData() : null;
            try {
                if (data2 != null) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.onActivityResult.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) throws Throwable {
                            invoke2(jieLiBleMusicManagerActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnBgSingle) throws Throwable {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            String fileAbsolutePath = GetFilePathFromUri.getFileAbsolutePath(ktxRunOnBgSingle, data2);
                            File file = new File(fileAbsolutePath);
                            Intrinsics.checkNotNull(fileAbsolutePath);
                            if (!StringsKt.endsWith$default(fileAbsolutePath, ".lrc", false, 2, (Object) null) || !file.exists()) {
                                XLog.i("文件不存在");
                                return;
                            }
                            if (!StringsKt.contains$default((CharSequence) fileAbsolutePath, (CharSequence) ktxRunOnBgSingle.musicName, false, 2, (Object) null)) {
                                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.onActivityResult.1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) {
                                        invoke2(jieLiBleMusicManagerActivity);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnUi) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        String string = ktxRunOnUi.getString(R.string.qc_text_591);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        GlobalKt.showToast$default(string, 0, 1, null);
                                    }
                                });
                                return;
                            }
                            EbookHandle.getInstance().setCurrFileType(6);
                            boolean zExecuteFilePrepare = EbookHandle.getInstance().executeFilePrepare(fileAbsolutePath);
                            XLog.i(fileAbsolutePath + "-----" + fileAbsolutePath + zExecuteFilePrepare);
                            if (zExecuteFilePrepare) {
                                EbookHandle.getInstance().cmdFileInit(file.getName());
                            } else {
                                XLog.i("文件不存在");
                            }
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(this, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.onActivityResult.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) {
                            invoke2(jieLiBleMusicManagerActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            XLog.i("格式不支持");
                        }
                    });
                }
            } catch (Exception unused) {
                XLog.i("文件不存在");
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        getWindow().addFlags((int) this.FLAG_HOMEKEY_DISPATCHED);
        super.onAttachedToWindow();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMusicManagerBinding activityMusicManagerBindingInflate = ActivityMusicManagerBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMusicManagerBindingInflate, "inflate(...)");
        this.binding = activityMusicManagerBindingInflate;
        if (activityMusicManagerBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBindingInflate = null;
        }
        ConstraintLayout root = activityMusicManagerBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        getWindow().addFlags(128);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BleOperateManager.getInstance().removeSppCallback();
        getWindow().clearFlags((int) this.FLAG_HOMEKEY_DISPATCHED);
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (messageEvent instanceof FinishMusicAddFirstEvent) {
            getViewModel().queryAllMenus();
            getViewModel().queryAllMusicNoMenus();
        } else {
            if (messageEvent instanceof MusicToDeviceEvent) {
                getViewModel().queryAddToDevice();
                return;
            }
            if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
                return;
            }
            String string = getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            finish();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            finish();
        }
        getViewModel().queryAllMenus();
        getViewModel().queryAllMusicNoMenus();
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.onResume.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) {
                invoke2(jieLiBleMusicManagerActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                if (ktxRunOnBgSingle.getViewModel().existsMusic() > 0) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.onResume.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) {
                            invoke2(jieLiBleMusicManagerActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityMusicManagerBinding activityMusicManagerBinding = ktxRunOnUi.binding;
                            if (activityMusicManagerBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding = null;
                            }
                            ViewKt.gone(activityMusicManagerBinding.h);
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<JieLiBleMusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.onResume.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity) {
                            invoke2(jieLiBleMusicManagerActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull JieLiBleMusicManagerActivity ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityMusicManagerBinding activityMusicManagerBinding = ktxRunOnUi.binding;
                            if (activityMusicManagerBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding = null;
                            }
                            ViewKt.visible(activityMusicManagerBinding.h);
                        }
                    });
                }
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"InvalidWakeLockTag"})
    public void setupViews() {
        super.setupViews();
        this.musicMenuAdapter = new MusicMenuListAdapter(this);
        MusicManagerListAdapter musicManagerListAdapter = new MusicManagerListAdapter(this, getViewModel().getDeviceMusicList());
        this.deviceMusicAdapter = musicManagerListAdapter;
        musicManagerListAdapter.setSelectMode(EasyAdapter.SelectMode.MULTI_SELECT);
        MusicMenuListAdapter musicMenuListAdapter = this.musicMenuAdapter;
        MusicManagerListAdapter musicManagerListAdapter2 = null;
        if (musicMenuListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicMenuAdapter");
            musicMenuListAdapter = null;
        }
        musicMenuListAdapter.setData$com_github_CymChad_brvah(getViewModel().getMenusList());
        ActivityMusicManagerBinding activityMusicManagerBinding = this.binding;
        if (activityMusicManagerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding = null;
        }
        if (SystemServiceExtKt.getPowerManager(this) != null) {
            PowerManager powerManager = SystemServiceExtKt.getPowerManager(this);
            Intrinsics.checkNotNull(powerManager);
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(536870913, "DeviceFirmwareUpdateActivity");
            this.wakeLock = wakeLockNewWakeLock;
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.acquire(600000L);
            }
        }
        activityMusicManagerBinding.j.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityMusicManagerBinding.j;
        MusicMenuListAdapter musicMenuListAdapter2 = this.musicMenuAdapter;
        if (musicMenuListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicMenuAdapter");
            musicMenuListAdapter2 = null;
        }
        recyclerView.setAdapter(musicMenuListAdapter2);
        activityMusicManagerBinding.i.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = activityMusicManagerBinding.i;
        MusicManagerListAdapter musicManagerListAdapter3 = this.deviceMusicAdapter;
        if (musicManagerListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
            musicManagerListAdapter3 = null;
        }
        recyclerView2.setAdapter(musicManagerListAdapter3);
        activityMusicManagerBinding.k.h.setText(getString(R.string.qc_text_530));
        ViewKt.gone(activityMusicManagerBinding.k.g);
        activityMusicManagerBinding.k.g.setText(getString(R.string.qc_text_542));
        LiveData<List<Song>> uiMusicRefresh = getViewModel().getUiMusicRefresh();
        final Function1<List<Song>, Unit> function1 = new Function1<List<Song>, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Song> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Song> list) {
                JieLiBleMusicManagerActivity.this.getViewModel().getDeviceMusicList().clear();
                List<Song> deviceMusicList = JieLiBleMusicManagerActivity.this.getViewModel().getDeviceMusicList();
                Intrinsics.checkNotNull(list);
                deviceMusicList.addAll(list);
                MusicManagerListAdapter musicManagerListAdapter4 = null;
                if (list.size() > 0) {
                    ActivityMusicManagerBinding activityMusicManagerBinding2 = JieLiBleMusicManagerActivity.this.binding;
                    if (activityMusicManagerBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMusicManagerBinding2 = null;
                    }
                    ViewKt.gone(activityMusicManagerBinding2.h);
                } else {
                    ActivityMusicManagerBinding activityMusicManagerBinding3 = JieLiBleMusicManagerActivity.this.binding;
                    if (activityMusicManagerBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMusicManagerBinding3 = null;
                    }
                    ViewKt.visible(activityMusicManagerBinding3.h);
                }
                MusicManagerListAdapter musicManagerListAdapter5 = JieLiBleMusicManagerActivity.this.deviceMusicAdapter;
                if (musicManagerListAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
                } else {
                    musicManagerListAdapter4 = musicManagerListAdapter5;
                }
                musicManagerListAdapter4.notifyDataSetChanged();
            }
        };
        uiMusicRefresh.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JieLiBleMusicManagerActivity.setupViews$lambda$1(function1, obj);
            }
        });
        ActivityMusicManagerBinding activityMusicManagerBinding2 = this.binding;
        if (activityMusicManagerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding2 = null;
        }
        TextView textView = activityMusicManagerBinding2.p;
        ActivityMusicManagerBinding activityMusicManagerBinding3 = this.binding;
        if (activityMusicManagerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding3 = null;
        }
        TextView textView2 = activityMusicManagerBinding3.l;
        ActivityMusicManagerBinding activityMusicManagerBinding4 = this.binding;
        if (activityMusicManagerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding4 = null;
        }
        TextView textView3 = activityMusicManagerBinding4.k.g;
        ActivityMusicManagerBinding activityMusicManagerBinding5 = this.binding;
        if (activityMusicManagerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding5 = null;
        }
        TextView textView4 = activityMusicManagerBinding5.n;
        ActivityMusicManagerBinding activityMusicManagerBinding6 = this.binding;
        if (activityMusicManagerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding6 = null;
        }
        TextView textView5 = activityMusicManagerBinding6.m;
        ActivityMusicManagerBinding activityMusicManagerBinding7 = this.binding;
        if (activityMusicManagerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding7 = null;
        }
        TextView textView6 = activityMusicManagerBinding7.o;
        ActivityMusicManagerBinding activityMusicManagerBinding8 = this.binding;
        if (activityMusicManagerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMusicManagerBinding8 = null;
        }
        GlobalKt.setOnClickListener(new View[]{textView, textView2, textView3, textView4, textView5, textView6, activityMusicManagerBinding8.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityMusicManagerBinding activityMusicManagerBinding9 = JieLiBleMusicManagerActivity.this.binding;
                ActivityMusicManagerBinding activityMusicManagerBinding10 = null;
                MusicManagerListAdapter musicManagerListAdapter4 = null;
                MusicManagerListAdapter musicManagerListAdapter5 = null;
                ActivityMusicManagerBinding activityMusicManagerBinding11 = null;
                if (activityMusicManagerBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding9 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding9.p)) {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("*/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    JieLiBleMusicManagerActivity.this.startActivityForResult(intent, 0);
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding12 = JieLiBleMusicManagerActivity.this.binding;
                if (activityMusicManagerBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding12 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding12.l)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("activityType", 2);
                    JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent2 = new Intent(jieLiBleMusicManagerActivity, (Class<?>) MusicSelectActivity.class);
                    intent2.setFlags(2);
                    intent2.putExtras(bundle);
                    for (Pair pair : arrayList) {
                        if (pair != null) {
                            String str = (String) pair.getFirst();
                            Object second = pair.getSecond();
                            if (second instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                            } else if (second instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                            } else if (second instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                            } else if (second instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                            } else if (second instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                            } else if (second instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                            } else if (second instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                            } else if (second instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                            } else if (second instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (String) second), "putExtra(...)");
                            } else if (second instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (CharSequence) second), "putExtra(...)");
                            } else if (second instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Parcelable) second), "putExtra(...)");
                            } else if (second instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (boolean[]) second), "putExtra(...)");
                            } else if (second instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (byte[]) second), "putExtra(...)");
                            } else if (second instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (short[]) second), "putExtra(...)");
                            } else if (second instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (char[]) second), "putExtra(...)");
                            } else if (second instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (int[]) second), "putExtra(...)");
                            } else if (second instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (long[]) second), "putExtra(...)");
                            } else if (second instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (float[]) second), "putExtra(...)");
                            } else if (second instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (double[]) second), "putExtra(...)");
                            } else if (second instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Bundle) second), "putExtra(...)");
                            } else if (second instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Parcelable) second), "putExtra(...)");
                            } else {
                                Unit unit = Unit.a;
                            }
                        }
                    }
                    jieLiBleMusicManagerActivity.startActivity(intent2);
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding13 = JieLiBleMusicManagerActivity.this.binding;
                if (activityMusicManagerBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding13 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding13.k.g)) {
                    JieLiBleMusicManagerActivity.this.editFlag = !r9.editFlag;
                    if (JieLiBleMusicManagerActivity.this.editFlag) {
                        ActivityMusicManagerBinding activityMusicManagerBinding14 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding14 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding14.f);
                        ActivityMusicManagerBinding activityMusicManagerBinding15 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding15 = null;
                        }
                        ViewKt.invisible(activityMusicManagerBinding15.e);
                        ActivityMusicManagerBinding activityMusicManagerBinding16 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding16 = null;
                        }
                        activityMusicManagerBinding16.k.g.setText(JieLiBleMusicManagerActivity.this.getString(R.string.qc_text_543));
                        for (Song song : JieLiBleMusicManagerActivity.this.getViewModel().getDeviceMusicList()) {
                            song.setSelect(false);
                            song.setEditMusic(true);
                        }
                    } else {
                        ActivityMusicManagerBinding activityMusicManagerBinding17 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding17 = null;
                        }
                        ViewKt.gone(activityMusicManagerBinding17.f);
                        ActivityMusicManagerBinding activityMusicManagerBinding18 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding18 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding18.e);
                        ActivityMusicManagerBinding activityMusicManagerBinding19 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding19 = null;
                        }
                        activityMusicManagerBinding19.k.g.setText(JieLiBleMusicManagerActivity.this.getString(R.string.qc_text_542));
                        Iterator<Song> it = JieLiBleMusicManagerActivity.this.getViewModel().getDeviceMusicList().iterator();
                        while (it.hasNext()) {
                            it.next().setEditMusic(false);
                        }
                    }
                    MusicManagerListAdapter musicManagerListAdapter6 = JieLiBleMusicManagerActivity.this.deviceMusicAdapter;
                    if (musicManagerListAdapter6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
                    } else {
                        musicManagerListAdapter4 = musicManagerListAdapter6;
                    }
                    musicManagerListAdapter4.notifyDataSetChanged();
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding20 = JieLiBleMusicManagerActivity.this.binding;
                if (activityMusicManagerBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding20 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding20.n)) {
                    JieLiBleMusicManagerActivity.this.getViewModel().getAddList().clear();
                    JieLiBleMusicManagerActivity.this.selectFlag = !r9.selectFlag;
                    Drawable drawable = ContextCompat.getDrawable(JieLiBleMusicManagerActivity.this, R.mipmap.music_select_all);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                        Unit unit2 = Unit.a;
                    }
                    Drawable drawable2 = ContextCompat.getDrawable(JieLiBleMusicManagerActivity.this, R.mipmap.music_select_all_not);
                    if (drawable2 != null) {
                        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                        Unit unit3 = Unit.a;
                    }
                    if (JieLiBleMusicManagerActivity.this.selectFlag) {
                        ActivityMusicManagerBinding activityMusicManagerBinding21 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding21 = null;
                        }
                        activityMusicManagerBinding21.n.setCompoundDrawables(null, drawable, null, null);
                        for (Song song2 : JieLiBleMusicManagerActivity.this.getViewModel().getDeviceMusicList()) {
                            song2.setSelect(true);
                            Song song3 = new Song();
                            song3.setAlbumId(song2.getAlbumId());
                            song3.setDuration(song2.getDuration());
                            song3.setFirstName(song2.getFirstName());
                            song3.setName(song2.getName());
                            song3.setPath(song2.getPath());
                            song3.setSelect(song2.getSelect());
                            song3.setSinger(song2.getSinger());
                            song3.setSize(song2.getSize());
                            JieLiBleMusicManagerActivity.this.getViewModel().getAddList().add(song3);
                        }
                    } else {
                        ActivityMusicManagerBinding activityMusicManagerBinding22 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding22 = null;
                        }
                        activityMusicManagerBinding22.n.setCompoundDrawables(null, drawable2, null, null);
                        Iterator<Song> it2 = JieLiBleMusicManagerActivity.this.getViewModel().getDeviceMusicList().iterator();
                        while (it2.hasNext()) {
                            it2.next().setSelect(false);
                        }
                    }
                    MusicManagerListAdapter musicManagerListAdapter7 = JieLiBleMusicManagerActivity.this.deviceMusicAdapter;
                    if (musicManagerListAdapter7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
                    } else {
                        musicManagerListAdapter5 = musicManagerListAdapter7;
                    }
                    musicManagerListAdapter5.notifyDataSetChanged();
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding23 = JieLiBleMusicManagerActivity.this.binding;
                if (activityMusicManagerBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding23 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding23.m)) {
                    BleMusicHandle.getInstance().registerMusicBleCallback();
                    if (JieLiBleMusicManagerActivity.this.getViewModel().getAddList().size() != 0) {
                        JieLiBleMusicManagerActivity.this.showMenusListDialog();
                        return;
                    }
                    String string = JieLiBleMusicManagerActivity.this.getString(R.string.qc_text_544);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding24 = JieLiBleMusicManagerActivity.this.binding;
                if (activityMusicManagerBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding24 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding24.o)) {
                    if (JieLiBleMusicManagerActivity.this.getViewModel().getAddList().size() == 0) {
                        String string2 = JieLiBleMusicManagerActivity.this.getString(R.string.qc_text_544);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        return;
                    } else {
                        JieLiBleMusicManagerActivity.this.getViewModel().deleteMusic(JieLiBleMusicManagerActivity.this.getViewModel().getAddList());
                        ActivityMusicManagerBinding activityMusicManagerBinding25 = JieLiBleMusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMusicManagerBinding11 = activityMusicManagerBinding25;
                        }
                        activityMusicManagerBinding11.k.g.performClick();
                        return;
                    }
                }
                ActivityMusicManagerBinding activityMusicManagerBinding26 = JieLiBleMusicManagerActivity.this.binding;
                if (activityMusicManagerBinding26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMusicManagerBinding10 = activityMusicManagerBinding26;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding10.b)) {
                    JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity2 = JieLiBleMusicManagerActivity.this;
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent3 = new Intent(jieLiBleMusicManagerActivity2, (Class<?>) MusicSelectActivity.class);
                    for (Pair pair2 : arrayList2) {
                        if (pair2 != null) {
                            String str2 = (String) pair2.getFirst();
                            Object second2 = pair2.getSecond();
                            if (second2 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                            } else if (second2 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                            } else if (second2 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                            } else if (second2 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                            } else if (second2 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                            } else if (second2 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                            } else if (second2 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                            } else if (second2 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                            } else if (second2 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (String) second2), "putExtra(...)");
                            } else if (second2 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                            } else if (second2 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                            } else if (second2 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                            } else if (second2 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (byte[]) second2), "putExtra(...)");
                            } else if (second2 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (short[]) second2), "putExtra(...)");
                            } else if (second2 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (char[]) second2), "putExtra(...)");
                            } else if (second2 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (int[]) second2), "putExtra(...)");
                            } else if (second2 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (long[]) second2), "putExtra(...)");
                            } else if (second2 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (float[]) second2), "putExtra(...)");
                            } else if (second2 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (double[]) second2), "putExtra(...)");
                            } else if (second2 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Bundle) second2), "putExtra(...)");
                            } else if (second2 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                            } else {
                                Unit unit4 = Unit.a;
                            }
                        }
                    }
                    jieLiBleMusicManagerActivity2.startActivity(intent3);
                }
            }
        });
        MusicMenuListAdapter musicMenuListAdapter3 = this.musicMenuAdapter;
        if (musicMenuListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicMenuAdapter");
            musicMenuListAdapter3 = null;
        }
        musicMenuListAdapter3.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.t5.e
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                JieLiBleMusicManagerActivity.setupViews$lambda$3(this.a, baseQuickAdapter, view, i);
            }
        });
        MusicManagerListAdapter musicManagerListAdapter4 = this.deviceMusicAdapter;
        if (musicManagerListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
            musicManagerListAdapter4 = null;
        }
        musicManagerListAdapter4.setOnItemMultiSelectListener(new EasyAdapter.OnItemMultiSelectListener() { // from class: com.realsil.sdk.bbpro.t5.f
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemMultiSelectListener
            public final void onSelected(EasyAdapter.Operation operation, int i, boolean z) {
                JieLiBleMusicManagerActivity.setupViews$lambda$4(this.a, operation, i, z);
            }
        });
        LiveData<Boolean> addMusicState = getViewModel().getAddMusicState();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                JieLiBleMusicManagerActivity.this.getViewModel().queryAllMenus();
            }
        };
        addMusicState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JieLiBleMusicManagerActivity.setupViews$lambda$5(function12, obj);
            }
        });
        LiveData<List<MenuSongBean>> uiRefresh = getViewModel().getUiRefresh();
        final Function1<List<MenuSongBean>, Unit> function13 = new Function1<List<MenuSongBean>, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<MenuSongBean> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<MenuSongBean> list) {
                JieLiBleMusicManagerActivity.this.getViewModel().getMenusList().clear();
                List<MenuSongBean> menusList = JieLiBleMusicManagerActivity.this.getViewModel().getMenusList();
                Intrinsics.checkNotNull(list);
                menusList.addAll(list);
                JieLiBleMusicManagerActivity.this.getViewModel().getMenusDialogList().clear();
                Iterator<MenuSongBean> it = list.iterator();
                while (it.hasNext()) {
                    JieLiBleMusicManagerActivity.this.getViewModel().getMenusDialogList().add(new ListDataBean(it.next().getMenuName(), false));
                }
                MusicMenuListAdapter musicMenuListAdapter4 = JieLiBleMusicManagerActivity.this.musicMenuAdapter;
                if (musicMenuListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicMenuAdapter");
                    musicMenuListAdapter4 = null;
                }
                musicMenuListAdapter4.notifyDataSetChanged();
            }
        };
        uiRefresh.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JieLiBleMusicManagerActivity.setupViews$lambda$6(function13, obj);
            }
        });
        MusicManagerListAdapter musicManagerListAdapter5 = this.deviceMusicAdapter;
        if (musicManagerListAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
            musicManagerListAdapter5 = null;
        }
        LiveData<MusicManagerListAdapter.PopWindowUI> itemState = musicManagerListAdapter5.getItemState();
        final Function1<MusicManagerListAdapter.PopWindowUI, Unit> function14 = new Function1<MusicManagerListAdapter.PopWindowUI, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerListAdapter.PopWindowUI popWindowUI) {
                invoke2(popWindowUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MusicManagerListAdapter.PopWindowUI popWindowUI) {
                View view = popWindowUI.getView();
                if (view != null) {
                    JieLiBleMusicManagerActivity.this.showPopWindow(view, popWindowUI.getPosition());
                }
            }
        };
        itemState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JieLiBleMusicManagerActivity.setupViews$lambda$7(function14, obj);
            }
        });
        MusicManagerListAdapter musicManagerListAdapter6 = this.deviceMusicAdapter;
        if (musicManagerListAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
        } else {
            musicManagerListAdapter2 = musicManagerListAdapter6;
        }
        LiveData<MusicManagerListAdapter.MusicUI> music = musicManagerListAdapter2.getMusic();
        final Function1<MusicManagerListAdapter.MusicUI, Unit> function15 = new Function1<MusicManagerListAdapter.MusicUI, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerListAdapter.MusicUI musicUI) {
                invoke2(musicUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MusicManagerListAdapter.MusicUI musicUI) {
                try {
                    JieLiBleMusicManagerActivity.this.musicName = (String) StringsKt.split$default((CharSequence) musicUI.getMusicName(), new String[]{"."}, false, 0, 6, (Object) null).get(0);
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("*/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    JieLiBleMusicManagerActivity.this.startActivityForResult(intent, 0);
                } catch (Exception unused) {
                }
            }
        };
        music.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JieLiBleMusicManagerActivity.setupViews$lambda$8(function15, obj);
            }
        });
        LiveData<Integer> uiAddToDeviceRefresh = getViewModel().getUiAddToDeviceRefresh();
        final Function1<Integer, Unit> function16 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                JieLiBleMusicManagerActivity.this.showLoadingDialogTimeoutNotCancel(180000);
                JieLiBleMusicManagerActivity.this.sendMusic();
                JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                jieLiBleMusicManagerActivity.totalIndex = jieLiBleMusicManagerActivity.getViewModel().getBlockingQueue().size();
                XLog.i("歌曲总数:" + JieLiBleMusicManagerActivity.this.getViewModel().getBlockingQueue().size());
                JieLiBleMusicManagerActivity.this.handler.postDelayed(JieLiBleMusicManagerActivity.this.timeoutRunnable, 10000L);
                JieLiBleMusicManagerActivity.this.syncToDevice = true;
            }
        };
        uiAddToDeviceRefresh.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JieLiBleMusicManagerActivity.setupViews$lambda$9(function16, obj);
            }
        });
        EbookHandle.getInstance().clearCallback();
        EbookHandle.getInstance().registerCallback(new IEbookCallback() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.11
            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onActionResult(int errCode) {
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onComplete() {
                XLog.i("onComplete");
                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass11, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$11$onComplete$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass11 anonymousClass11) {
                        invoke2(anonymousClass11);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass11 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        jieLiBleMusicManagerActivity.dismissLoadingDialog();
                        ActivityMusicManagerBinding activityMusicManagerBinding9 = jieLiBleMusicManagerActivity.binding;
                        ActivityMusicManagerBinding activityMusicManagerBinding10 = null;
                        if (activityMusicManagerBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding9 = null;
                        }
                        ViewKt.gone(activityMusicManagerBinding9.g);
                        ActivityMusicManagerBinding activityMusicManagerBinding11 = jieLiBleMusicManagerActivity.binding;
                        if (activityMusicManagerBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMusicManagerBinding10 = activityMusicManagerBinding11;
                        }
                        ViewKt.visible(activityMusicManagerBinding10.u);
                        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                        jieLiBleMusicManagerActivity.handler.removeCallbacks(jieLiBleMusicManagerActivity.timeoutRunnable);
                    }
                });
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onDeleteSuccess(int code) {
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onFileNames(@NotNull ArrayList<String> fileNames) {
                Intrinsics.checkNotNullParameter(fileNames, "fileNames");
                XLog.i(fileNames);
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onProgress(final float percent) {
                XLog.i(Float.valueOf(percent));
                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass11, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$11$onProgress$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass11 anonymousClass11) {
                        invoke2(anonymousClass11);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass11 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        if (percent >= 0.0f) {
                            if (!jieLiBleMusicManagerActivity.isDialogShowing()) {
                                jieLiBleMusicManagerActivity.showLoadingDialogTimeoutNotCancel(80000);
                            }
                            jieLiBleMusicManagerActivity.handler.removeCallbacks(jieLiBleMusicManagerActivity.timeoutRunnable);
                            jieLiBleMusicManagerActivity.handler.postDelayed(jieLiBleMusicManagerActivity.timeoutRunnable, 10000L);
                            ActivityMusicManagerBinding activityMusicManagerBinding9 = jieLiBleMusicManagerActivity.binding;
                            ActivityMusicManagerBinding activityMusicManagerBinding10 = null;
                            if (activityMusicManagerBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding9 = null;
                            }
                            ViewKt.visible(activityMusicManagerBinding9.g);
                            ActivityMusicManagerBinding activityMusicManagerBinding11 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding11 = null;
                            }
                            ViewKt.invisible(activityMusicManagerBinding11.u);
                            ActivityMusicManagerBinding activityMusicManagerBinding12 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityMusicManagerBinding10 = activityMusicManagerBinding12;
                            }
                            activityMusicManagerBinding10.s.setText(percent + "%");
                            QCApplication.INSTANCE.getGetInstance().setUpdating(4);
                        }
                    }
                });
            }
        });
        BleMusicHandle.getInstance().setOutSerialListener(new SerialListener() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.12
            @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
            public void onSerialConnect() {
                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass12, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$12$onSerialConnect$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass12 anonymousClass12) {
                        invoke2(anonymousClass12);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass12 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        jieLiBleMusicManagerActivity.dismissLoadingDialog();
                    }
                });
                JieLiBleMusicManagerActivity.this.getFileList();
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
            public void onSerialConnectError(@Nullable Exception e) {
                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass12, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$12$onSerialConnectError$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass12 anonymousClass12) {
                        invoke2(anonymousClass12);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass12 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        String string = jieLiBleMusicManagerActivity.getString(R.string.qc_text_549);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        jieLiBleMusicManagerActivity.finish();
                    }
                });
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
            public void onSerialIoError(@Nullable Exception e) {
                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass12, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$12$onSerialIoError$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass12 anonymousClass12) {
                        invoke2(anonymousClass12);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass12 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        String string = jieLiBleMusicManagerActivity.getString(R.string.qc_text_549);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                    }
                });
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
            public void onSerialRead(@Nullable ArrayDeque<byte[]> datas) {
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
            public void onSerialRead(@Nullable byte[] data) {
            }
        });
        BleMusicHandle.getInstance().clearCallback();
        BleMusicHandle.getInstance().initRegister();
        BleMusicHandle.getInstance().registerCallback(new IEbookCallback() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity.setupViews.13
            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onActionResult(int errCode) {
                if (errCode > 0) {
                    final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass13, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$13$onActionResult$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass13 anonymousClass13) {
                            invoke2(anonymousClass13);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass13 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string = jieLiBleMusicManagerActivity.getString(R.string.qc_text_592);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        }
                    });
                }
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onComplete() {
                XLog.i("onComplete");
                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass13, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$13$onComplete$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass13 anonymousClass13) {
                        invoke2(anonymousClass13);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass13 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        jieLiBleMusicManagerActivity.dismissLoadingDialog();
                        ActivityMusicManagerBinding activityMusicManagerBinding9 = jieLiBleMusicManagerActivity.binding;
                        ActivityMusicManagerBinding activityMusicManagerBinding10 = null;
                        if (activityMusicManagerBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding9 = null;
                        }
                        ViewKt.gone(activityMusicManagerBinding9.g);
                        ActivityMusicManagerBinding activityMusicManagerBinding11 = jieLiBleMusicManagerActivity.binding;
                        if (activityMusicManagerBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMusicManagerBinding10 = activityMusicManagerBinding11;
                        }
                        ViewKt.visible(activityMusicManagerBinding10.u);
                        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                        jieLiBleMusicManagerActivity.handler.removeCallbacks(jieLiBleMusicManagerActivity.timeoutRunnable);
                        BleMusicHandle.getInstance().start(0);
                    }
                });
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onDeleteSuccess(int code) {
                if (code == 0) {
                    BleMusicHandle.getInstance().start(0);
                } else {
                    final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass13, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$13$onDeleteSuccess$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass13 anonymousClass13) {
                            invoke2(anonymousClass13);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass13 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string = jieLiBleMusicManagerActivity.getString(R.string.qc_text_589);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        }
                    });
                }
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onFileNames(@Nullable final ArrayList<String> fileNames) {
                if (fileNames != null) {
                    final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass13, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$13$onFileNames$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass13 anonymousClass13) {
                            invoke2(anonymousClass13);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass13 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ArrayList arrayList = new ArrayList();
                            MusicRepository.INSTANCE.getSongName().clear();
                            for (String str : fileNames) {
                                MySongInfo mySongInfo = new MySongInfo();
                                String strSubstring = str.substring(0, str.length() - 4);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                mySongInfo.f = str;
                                mySongInfo.e = str;
                                byte[] bytes = str.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                mySongInfo.g = bytes;
                                arrayList.add(mySongInfo);
                                XLog.i(strSubstring);
                                MusicRepository.INSTANCE.getSongName().add(strSubstring);
                            }
                            jieLiBleMusicManagerActivity.getViewModel().addMusics(arrayList);
                        }
                    });
                }
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onProgress(final float progress) {
                XLog.i("progress:" + progress);
                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity = JieLiBleMusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass13, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$13$onProgress$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass13 anonymousClass13) {
                        invoke2(anonymousClass13);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass13 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        jieLiBleMusicManagerActivity.handler.removeCallbacks(jieLiBleMusicManagerActivity.timeoutRunnable);
                        ActivityMusicManagerBinding activityMusicManagerBinding9 = null;
                        if (progress > 0.0f) {
                            jieLiBleMusicManagerActivity.syncToDevice = true;
                            if (!jieLiBleMusicManagerActivity.isDialogShowing() && progress <= 99.0f) {
                                jieLiBleMusicManagerActivity.showLoadingDialogTimeoutNotCancel(180000);
                            }
                            ActivityMusicManagerBinding activityMusicManagerBinding10 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding10 = null;
                            }
                            ViewKt.visible(activityMusicManagerBinding10.g);
                            ActivityMusicManagerBinding activityMusicManagerBinding11 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding11 = null;
                            }
                            ViewKt.invisible(activityMusicManagerBinding11.t);
                            ActivityMusicManagerBinding activityMusicManagerBinding12 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding12 = null;
                            }
                            activityMusicManagerBinding12.s.setText(progress + "%");
                            ActivityMusicManagerBinding activityMusicManagerBinding13 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding13 = null;
                            }
                            activityMusicManagerBinding13.r.setText(jieLiBleMusicManagerActivity.currIndex + "/" + jieLiBleMusicManagerActivity.totalIndex);
                        } else {
                            ActivityMusicManagerBinding activityMusicManagerBinding14 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding14 = null;
                            }
                            ViewKt.gone(activityMusicManagerBinding14.g);
                            ActivityMusicManagerBinding activityMusicManagerBinding15 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding15 = null;
                            }
                            ViewKt.visible(activityMusicManagerBinding15.t);
                        }
                        if (progress >= 100.0f) {
                            if (jieLiBleMusicManagerActivity.getViewModel().getBlockingQueue().size() <= 0) {
                                jieLiBleMusicManagerActivity.dismissLoadingDialog();
                                final JieLiBleMusicManagerActivity jieLiBleMusicManagerActivity2 = jieLiBleMusicManagerActivity;
                                ThreadExtKt.ktxRunOnUi(ktxRunOnUi, new Function1<JieLiBleMusicManagerActivity.AnonymousClass13, Unit>() { // from class: com.qcwireless.smart.ui.device.music.JieLiBleMusicManagerActivity$setupViews$13$onProgress$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(JieLiBleMusicManagerActivity.AnonymousClass13 anonymousClass13) {
                                        invoke2(anonymousClass13);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull JieLiBleMusicManagerActivity.AnonymousClass13 ktxRunOnUi2) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi2, "$this$ktxRunOnUi");
                                        ActivityMusicManagerBinding activityMusicManagerBinding16 = jieLiBleMusicManagerActivity2.binding;
                                        ActivityMusicManagerBinding activityMusicManagerBinding17 = null;
                                        if (activityMusicManagerBinding16 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            activityMusicManagerBinding16 = null;
                                        }
                                        ViewKt.gone(activityMusicManagerBinding16.g);
                                        ActivityMusicManagerBinding activityMusicManagerBinding18 = jieLiBleMusicManagerActivity2.binding;
                                        if (activityMusicManagerBinding18 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        } else {
                                            activityMusicManagerBinding17 = activityMusicManagerBinding18;
                                        }
                                        ViewKt.visible(activityMusicManagerBinding17.t);
                                    }
                                });
                                return;
                            }
                            ActivityMusicManagerBinding activityMusicManagerBinding16 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding16 = null;
                            }
                            ViewKt.visible(activityMusicManagerBinding16.g);
                            ActivityMusicManagerBinding activityMusicManagerBinding17 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding17 = null;
                            }
                            ViewKt.invisible(activityMusicManagerBinding17.t);
                            ActivityMusicManagerBinding activityMusicManagerBinding18 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding18 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding18 = null;
                            }
                            activityMusicManagerBinding18.s.setText(progress + "%");
                            ActivityMusicManagerBinding activityMusicManagerBinding19 = jieLiBleMusicManagerActivity.binding;
                            if (activityMusicManagerBinding19 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityMusicManagerBinding9 = activityMusicManagerBinding19;
                            }
                            activityMusicManagerBinding9.r.setText(jieLiBleMusicManagerActivity.currIndex + "/" + jieLiBleMusicManagerActivity.totalIndex);
                        }
                    }
                });
            }
        });
        if (BleOperateManager.getInstance().isConnected()) {
            getFileList();
            return;
        }
        connectDevice();
        showLoadingDialogTimeoutNotCancel(5000);
        finish();
    }
}
