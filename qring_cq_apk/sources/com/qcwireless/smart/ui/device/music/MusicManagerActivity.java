package com.qcwireless.smart.ui.device.music;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.spp.LocalPlaybackDataPool;
import com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback;
import com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback;
import com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackTransferEngineCallback;
import com.oudmon.ble.base.bluetooth.spp.RtkMusicSpp;
import com.oudmon.ble.base.bluetooth.spp.RtkSppConstants;
import com.oudmon.ble.base.bluetooth.spp.bean.MyDeviceInfo;
import com.oudmon.ble.base.bluetooth.spp.bean.MySongInfo;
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
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMusicManagerBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupModel;
import com.qcwireless.smart.ui.device.music.MusicManagerActivity;
import com.qcwireless.smart.ui.device.music.adapter.MusicManagerListAdapter;
import com.qcwireless.smart.ui.device.music.adapter.MusicMenuListAdapter;
import com.qcwireless.smart.ui.device.music.bean.MenuSongBean;
import com.qcwireless.smart.ui.device.music.bean.MusicToDeviceBean;
import com.qcwireless.smart.ui.device.music.bean.Song;
import com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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
import kotlin.jvm.internal.StringCompanionObject;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003^_`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010\u0003R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>R\u0016\u0010E\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010>R\u0018\u0010G\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010;R\u0018\u0010K\u001a\u00060HR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010>R\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010>R\u0018\u0010S\u001a\u00060PR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u00060TR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00105R\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006a"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "connectDevice", "getFileList", "Landroid/view/View;", "view", "", "pos", "showPopWindow", "(Landroid/view/View;I)V", "", "text", "showMyMusicNameDialog", "(Ljava/lang/String;)V", "showMenusListDialog", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "song", "showSingleMusicToMenusListDialog", "(Lcom/qcwireless/smart/ui/device/music/bean/Song;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityMusicManagerBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMusicManagerBinding;", "binding", "Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicMenuListAdapter;", "c", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicMenuListAdapter;", "musicMenuAdapter", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter;", "d", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter;", "deviceMusicAdapter", "", "e", "Z", "editFlag", "f", "selectFlag", "Ljava/io/File;", "g", "Ljava/io/File;", "mCurrentGetFile", "h", "I", "mCurrentGetFileType", "i", "mSendPacketSize", "j", "mBufferCheckSize", "k", "mSupportFormats", "l", "currMusicFile", "Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$ProgressBarCallback;", "m", "Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$ProgressBarCallback;", "progressbarCallback", "n", "totalIndex", "o", "currIndex", "Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$TimeoutRunnable;", "p", "Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$TimeoutRunnable;", "timeoutRunnable", "Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$ConnectCallback;", "q", "Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$ConnectCallback;", "connectCallback", "r", "syncToDevice", "Landroid/os/Handler;", "s", "Landroid/os/Handler;", "handler", "ConnectCallback", "ProgressBarCallback", "TimeoutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusicManagerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusicManagerActivity.kt\ncom/qcwireless/smart/ui/device/music/MusicManagerActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,815:1\n54#2,3:816\n16#3,9:819\n25#3,2:829\n86#3,38:831\n27#3:869\n1#4:828\n*S KotlinDebug\n*F\n+ 1 MusicManagerActivity.kt\ncom/qcwireless/smart/ui/device/music/MusicManagerActivity\n*L\n50#1:816,3\n223#1:819,9\n223#1:829,2\n223#1:831,38\n223#1:869\n223#1:828\n*E\n"})
public final class MusicManagerActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMusicManagerBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MusicMenuListAdapter musicMenuAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MusicManagerListAdapter deviceMusicAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean editFlag;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean selectFlag;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public File mCurrentGetFile;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int mCurrentGetFileType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int mSendPacketSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int mBufferCheckSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int mSupportFormats;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public File currMusicFile;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ProgressBarCallback progressbarCallback;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int currIndex;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final TimeoutRunnable timeoutRunnable;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final ConnectCallback connectCallback;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean syncToDevice;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\"\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u001a\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$ConnectCallback;", "Lcom/oudmon/ble/base/bluetooth/spp/MyBumblebeeCallback;", "(Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity;)V", "onAckReceived", "", "var1", "", "var2", "", "onConnectionStateChanged", "Landroid/bluetooth/BluetoothDevice;", "var3", "onDeviceInfoChanged", "Lcom/oudmon/ble/base/bluetooth/spp/bean/MyDeviceInfo;", "onEventReported", "", "onServiceConnectionStateChanged", "", "onStateChanged", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ConnectCallback implements MyBumblebeeCallback {
        public ConnectCallback() {
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback
        public void onAckReceived(int var1, byte var2) {
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback
        public void onConnectionStateChanged(@Nullable BluetoothDevice var1, int var2, int var3) {
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback
        public void onDeviceInfoChanged(@Nullable MyDeviceInfo var1, int var2) {
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback
        public void onEventReported(int var1, @Nullable byte[] var2) {
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback
        public void onServiceConnectionStateChanged(boolean var1) {
            XLog.i(Boolean.valueOf(var1));
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback
        public void onStateChanged(int state) {
            XLog.i(Integer.valueOf(state));
            if (state == 260) {
                final MusicManagerActivity musicManagerActivity = MusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<ConnectCallback, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$ConnectCallback$onStateChanged$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.ConnectCallback connectCallback) {
                        invoke2(connectCallback);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MusicManagerActivity.ConnectCallback ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        musicManagerActivity.finish();
                        GlobalKt.showToast$default("直接断连退出", 0, 1, null);
                    }
                });
            } else {
                if (state != 264) {
                    return;
                }
                XLog.i("------------STATE_DEVICE_CONNECTED");
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$ProgressBarCallback;", "Lcom/oudmon/ble/base/bluetooth/spp/MyLocalPlaybackTransferEngineCallback;", "(Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity;)V", "onTransferProgressChanged", "", "progress", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ProgressBarCallback implements MyLocalPlaybackTransferEngineCallback {
        public ProgressBarCallback() {
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackTransferEngineCallback
        public void onTransferProgressChanged(final int progress) {
            XLog.i("progress:" + progress);
            final MusicManagerActivity musicManagerActivity = MusicManagerActivity.this;
            ThreadExtKt.ktxRunOnUi(this, new Function1<ProgressBarCallback, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$ProgressBarCallback$onTransferProgressChanged$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.ProgressBarCallback progressBarCallback) {
                    invoke2(progressBarCallback);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MusicManagerActivity.ProgressBarCallback ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    musicManagerActivity.handler.removeCallbacks(musicManagerActivity.timeoutRunnable);
                    ActivityMusicManagerBinding activityMusicManagerBinding = null;
                    if (progress > 0) {
                        musicManagerActivity.syncToDevice = true;
                        if (!musicManagerActivity.isDialogShowing() && progress <= 99) {
                            musicManagerActivity.showLoadingDialogTimeoutNotCancel(180000);
                        }
                        ActivityMusicManagerBinding activityMusicManagerBinding2 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding2 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding2.g);
                        ActivityMusicManagerBinding activityMusicManagerBinding3 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding3 = null;
                        }
                        ViewKt.invisible(activityMusicManagerBinding3.t);
                        ActivityMusicManagerBinding activityMusicManagerBinding4 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding4 = null;
                        }
                        activityMusicManagerBinding4.s.setText(progress + "%");
                        ActivityMusicManagerBinding activityMusicManagerBinding5 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding5 = null;
                        }
                        activityMusicManagerBinding5.r.setText(musicManagerActivity.currIndex + "/" + musicManagerActivity.totalIndex);
                    } else {
                        ActivityMusicManagerBinding activityMusicManagerBinding6 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding6 = null;
                        }
                        ViewKt.gone(activityMusicManagerBinding6.g);
                        ActivityMusicManagerBinding activityMusicManagerBinding7 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding7 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding7.t);
                    }
                    if (progress >= 100) {
                        if (musicManagerActivity.getViewModel().getBlockingQueue().size() <= 0) {
                            musicManagerActivity.dismissLoadingDialog();
                            final MusicManagerActivity musicManagerActivity2 = musicManagerActivity;
                            ThreadExtKt.ktxRunOnUi(ktxRunOnUi, new Function1<MusicManagerActivity.ProgressBarCallback, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$ProgressBarCallback$onTransferProgressChanged$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.ProgressBarCallback progressBarCallback) {
                                    invoke2(progressBarCallback);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull MusicManagerActivity.ProgressBarCallback ktxRunOnUi2) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi2, "$this$ktxRunOnUi");
                                    ActivityMusicManagerBinding activityMusicManagerBinding8 = musicManagerActivity2.binding;
                                    ActivityMusicManagerBinding activityMusicManagerBinding9 = null;
                                    if (activityMusicManagerBinding8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        activityMusicManagerBinding8 = null;
                                    }
                                    ViewKt.gone(activityMusicManagerBinding8.g);
                                    ActivityMusicManagerBinding activityMusicManagerBinding10 = musicManagerActivity2.binding;
                                    if (activityMusicManagerBinding10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        activityMusicManagerBinding9 = activityMusicManagerBinding10;
                                    }
                                    ViewKt.visible(activityMusicManagerBinding9.t);
                                }
                            });
                            return;
                        }
                        ActivityMusicManagerBinding activityMusicManagerBinding8 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding8 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding8.g);
                        ActivityMusicManagerBinding activityMusicManagerBinding9 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding9 = null;
                        }
                        ViewKt.invisible(activityMusicManagerBinding9.t);
                        ActivityMusicManagerBinding activityMusicManagerBinding10 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding10 = null;
                        }
                        activityMusicManagerBinding10.s.setText(progress + "%");
                        ActivityMusicManagerBinding activityMusicManagerBinding11 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMusicManagerBinding = activityMusicManagerBinding11;
                        }
                        activityMusicManagerBinding.r.setText(musicManagerActivity.currIndex + "/" + musicManagerActivity.totalIndex);
                    }
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity$TimeoutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/music/MusicManagerActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TimeoutRunnable implements Runnable {
        public TimeoutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MusicManagerActivity.this.dismissLoadingDialog();
        }
    }

    public MusicManagerActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MusicManagerViewModel>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$special$$inlined$viewModel$default$1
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
        this.progressbarCallback = new ProgressBarCallback();
        this.currIndex = 1;
        this.timeoutRunnable = new TimeoutRunnable();
        this.connectCallback = new ConnectCallback();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    private final void connectDevice() {
        BluetoothDevice macSystemBond = BleOperateManager.getInstance().getMacSystemBond(UserConfig.INSTANCE.getInstance().getClassicBluetoothMac());
        if (macSystemBond == null) {
            BleOperateManager.getInstance().classicBluetoothStartScan();
            return;
        }
        try {
            BleOperateManager.getInstance().connectRtkSPP(macSystemBond);
        } catch (Exception unused) {
            BleOperateManager.getInstance().connectRtkSPP(macSystemBond);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFileList() {
        this.mCurrentGetFileType = RtkSppConstants.a;
        try {
            Integer fileListData = RtkMusicSpp.getInstance().getFileListData(RtkSppConstants.a);
            XLog.i("error---------" + fileListData);
            int i = RtkSppConstants.d;
            if (fileListData == null || fileListData.intValue() != i) {
                if (fileListData == null || fileListData.intValue() != -1) {
                    return;
                }
            }
            String string = getString(R.string.qc_text_549);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            BleOperateManager.getInstance().classicBluetoothStartScan();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MusicManagerViewModel getViewModel() {
        return (MusicManagerViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(MusicManagerActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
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
    public static final void setupViews$lambda$3(MusicManagerActivity this$0, EasyAdapter.Operation operation, int i, boolean z) {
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
    public static final void setupViews$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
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
    public final void showMenusListDialog() {
        getViewModel().queryAllMenus();
        BottomListDialog bottomListDialogCreate = new BottomListDialog.Builder(getActivity()).create();
        bottomListDialogCreate.show();
        bottomListDialogCreate.initView();
        bottomListDialogCreate.setSubTitle(getString(R.string.qc_text_532));
        bottomListDialogCreate.setData(getViewModel().getMenusDialogList());
        bottomListDialogCreate.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.t5.f0
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                MusicManagerActivity.showMenusListDialog$lambda$10(this.a, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMenusListDialog$lambda$10(MusicManagerActivity this$0, int i) {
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
        musicEditDialog.setOnTextConfirmListener(new MusicEditDialog.OnTextConfirmListener() { // from class: com.realsil.sdk.bbpro.t5.e0
            @Override // com.qcwireless.smart.base.dialog.MusicEditDialog.OnTextConfirmListener
            public final void OnConfirm(String str) {
                MusicManagerActivity.showMyMusicNameDialog$lambda$9(this.a, str);
            }
        });
        musicEditDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMyMusicNameDialog$lambda$9(MusicManagerActivity this$0, String str) {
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
        new WPopup.Builder(this).setData(CollectionsKt.mutableListOf(new WPopupModel(string, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(ContextCompat.getColor(this, R.color.music_common_1)).setPopupBgColor(ContextCompat.getColor(this, R.color.music_common_1)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$showPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Song song = this.a.getViewModel().getDeviceMusicList().get(pos);
                if (position != 0) {
                    return;
                }
                this.a.getViewModel().deleteSingleMusic(song);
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
        bottomListDialogCreate.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.t5.w
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                MusicManagerActivity.showSingleMusicToMenusListDialog$lambda$11(this.a, song, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSingleMusicToMenusListDialog$lambda$11(MusicManagerActivity this$0, Song song, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(song, "$song");
        MenuSongBean menuSongBean = this$0.getViewModel().getMenusList().get(i);
        this$0.getViewModel().addSingleMusicToMenus(song, menuSongBean.getMenuName(), menuSongBean.getMenuId());
        this$0.getViewModel().queryAllMenus();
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
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BleOperateManager.getInstance().removeSppCallback();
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
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.onResume.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity musicManagerActivity) {
                invoke2(musicManagerActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                if (ktxRunOnBgSingle.getViewModel().existsMusic() > 0) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<MusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.onResume.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity musicManagerActivity) {
                            invoke2(musicManagerActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MusicManagerActivity ktxRunOnUi) {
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
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<MusicManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.onResume.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity musicManagerActivity) {
                            invoke2(musicManagerActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MusicManagerActivity ktxRunOnUi) {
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
    public void setupViews() {
        super.setupViews();
        this.musicMenuAdapter = new MusicMenuListAdapter(this);
        MusicManagerListAdapter musicManagerListAdapter = new MusicManagerListAdapter(this, getViewModel().getDeviceMusicList());
        this.deviceMusicAdapter = musicManagerListAdapter;
        musicManagerListAdapter.setSelectMode(EasyAdapter.SelectMode.MULTI_SELECT);
        MusicMenuListAdapter musicMenuListAdapter = this.musicMenuAdapter;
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
        MusicManagerListAdapter musicManagerListAdapter2 = this.deviceMusicAdapter;
        if (musicManagerListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
            musicManagerListAdapter2 = null;
        }
        recyclerView2.setAdapter(musicManagerListAdapter2);
        activityMusicManagerBinding.k.h.setText(getString(R.string.qc_text_530));
        ViewKt.gone(activityMusicManagerBinding.k.g);
        activityMusicManagerBinding.k.g.setText(getString(R.string.qc_text_542));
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
        GlobalKt.setOnClickListener(new View[]{textView, textView2, textView3, textView4, textView5, textView6, activityMusicManagerBinding8.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.setupViews.2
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
                ActivityMusicManagerBinding activityMusicManagerBinding9 = MusicManagerActivity.this.binding;
                ActivityMusicManagerBinding activityMusicManagerBinding10 = null;
                MusicManagerListAdapter musicManagerListAdapter3 = null;
                MusicManagerListAdapter musicManagerListAdapter4 = null;
                ActivityMusicManagerBinding activityMusicManagerBinding11 = null;
                if (activityMusicManagerBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding9 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding9.p)) {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("*/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    MusicManagerActivity.this.startActivityForResult(intent, 0);
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding12 = MusicManagerActivity.this.binding;
                if (activityMusicManagerBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding12 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding12.l)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("activityType", 2);
                    MusicManagerActivity musicManagerActivity = MusicManagerActivity.this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent2 = new Intent(musicManagerActivity, (Class<?>) MusicSelectActivity.class);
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
                    musicManagerActivity.startActivity(intent2);
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding13 = MusicManagerActivity.this.binding;
                if (activityMusicManagerBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding13 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding13.k.g)) {
                    MusicManagerActivity.this.editFlag = !r9.editFlag;
                    if (MusicManagerActivity.this.editFlag) {
                        ActivityMusicManagerBinding activityMusicManagerBinding14 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding14 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding14.f);
                        ActivityMusicManagerBinding activityMusicManagerBinding15 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding15 = null;
                        }
                        ViewKt.invisible(activityMusicManagerBinding15.e);
                        ActivityMusicManagerBinding activityMusicManagerBinding16 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding16 = null;
                        }
                        activityMusicManagerBinding16.k.g.setText(MusicManagerActivity.this.getString(R.string.qc_text_543));
                        for (Song song : MusicManagerActivity.this.getViewModel().getDeviceMusicList()) {
                            song.setSelect(false);
                            song.setEditMusic(true);
                        }
                    } else {
                        ActivityMusicManagerBinding activityMusicManagerBinding17 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding17 = null;
                        }
                        ViewKt.gone(activityMusicManagerBinding17.f);
                        ActivityMusicManagerBinding activityMusicManagerBinding18 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding18 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding18.e);
                        ActivityMusicManagerBinding activityMusicManagerBinding19 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding19 = null;
                        }
                        activityMusicManagerBinding19.k.g.setText(MusicManagerActivity.this.getString(R.string.qc_text_542));
                        Iterator<Song> it = MusicManagerActivity.this.getViewModel().getDeviceMusicList().iterator();
                        while (it.hasNext()) {
                            it.next().setEditMusic(false);
                        }
                    }
                    MusicManagerListAdapter musicManagerListAdapter5 = MusicManagerActivity.this.deviceMusicAdapter;
                    if (musicManagerListAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
                    } else {
                        musicManagerListAdapter3 = musicManagerListAdapter5;
                    }
                    musicManagerListAdapter3.notifyDataSetChanged();
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding20 = MusicManagerActivity.this.binding;
                if (activityMusicManagerBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding20 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding20.n)) {
                    MusicManagerActivity.this.getViewModel().getAddList().clear();
                    MusicManagerActivity.this.selectFlag = !r9.selectFlag;
                    Drawable drawable = ContextCompat.getDrawable(MusicManagerActivity.this, R.mipmap.music_select_all);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                        Unit unit2 = Unit.a;
                    }
                    Drawable drawable2 = ContextCompat.getDrawable(MusicManagerActivity.this, R.mipmap.music_select_all_not);
                    if (drawable2 != null) {
                        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                        Unit unit3 = Unit.a;
                    }
                    if (MusicManagerActivity.this.selectFlag) {
                        ActivityMusicManagerBinding activityMusicManagerBinding21 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding21 = null;
                        }
                        activityMusicManagerBinding21.n.setCompoundDrawables(null, drawable, null, null);
                        for (Song song2 : MusicManagerActivity.this.getViewModel().getDeviceMusicList()) {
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
                            MusicManagerActivity.this.getViewModel().getAddList().add(song3);
                        }
                    } else {
                        ActivityMusicManagerBinding activityMusicManagerBinding22 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding22 = null;
                        }
                        activityMusicManagerBinding22.n.setCompoundDrawables(null, drawable2, null, null);
                        Iterator<Song> it2 = MusicManagerActivity.this.getViewModel().getDeviceMusicList().iterator();
                        while (it2.hasNext()) {
                            it2.next().setSelect(false);
                        }
                    }
                    MusicManagerListAdapter musicManagerListAdapter6 = MusicManagerActivity.this.deviceMusicAdapter;
                    if (musicManagerListAdapter6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
                    } else {
                        musicManagerListAdapter4 = musicManagerListAdapter6;
                    }
                    musicManagerListAdapter4.notifyDataSetChanged();
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding23 = MusicManagerActivity.this.binding;
                if (activityMusicManagerBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding23 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding23.m)) {
                    if (MusicManagerActivity.this.getViewModel().getAddList().size() != 0) {
                        MusicManagerActivity.this.showMenusListDialog();
                        return;
                    }
                    String string = MusicManagerActivity.this.getString(R.string.qc_text_544);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                ActivityMusicManagerBinding activityMusicManagerBinding24 = MusicManagerActivity.this.binding;
                if (activityMusicManagerBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMusicManagerBinding24 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding24.o)) {
                    if (MusicManagerActivity.this.getViewModel().getAddList().size() == 0) {
                        String string2 = MusicManagerActivity.this.getString(R.string.qc_text_544);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        return;
                    } else {
                        MusicManagerActivity.this.getViewModel().deleteMusic(MusicManagerActivity.this.getViewModel().getAddList());
                        ActivityMusicManagerBinding activityMusicManagerBinding25 = MusicManagerActivity.this.binding;
                        if (activityMusicManagerBinding25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMusicManagerBinding11 = activityMusicManagerBinding25;
                        }
                        activityMusicManagerBinding11.k.g.performClick();
                        return;
                    }
                }
                ActivityMusicManagerBinding activityMusicManagerBinding26 = MusicManagerActivity.this.binding;
                if (activityMusicManagerBinding26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMusicManagerBinding10 = activityMusicManagerBinding26;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMusicManagerBinding10.b)) {
                    MusicManagerActivity musicManagerActivity2 = MusicManagerActivity.this;
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent3 = new Intent(musicManagerActivity2, (Class<?>) MusicSelectActivity.class);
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
                    musicManagerActivity2.startActivity(intent3);
                }
            }
        });
        MusicMenuListAdapter musicMenuListAdapter3 = this.musicMenuAdapter;
        if (musicMenuListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicMenuAdapter");
            musicMenuListAdapter3 = null;
        }
        musicMenuListAdapter3.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.t5.x
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MusicManagerActivity.setupViews$lambda$2(this.a, baseQuickAdapter, view, i);
            }
        });
        MusicManagerListAdapter musicManagerListAdapter3 = this.deviceMusicAdapter;
        if (musicManagerListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
            musicManagerListAdapter3 = null;
        }
        musicManagerListAdapter3.setOnItemMultiSelectListener(new EasyAdapter.OnItemMultiSelectListener() { // from class: com.realsil.sdk.bbpro.t5.y
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemMultiSelectListener
            public final void onSelected(EasyAdapter.Operation operation, int i, boolean z) {
                MusicManagerActivity.setupViews$lambda$3(this.a, operation, i, z);
            }
        });
        LiveData<Boolean> addMusicState = getViewModel().getAddMusicState();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.setupViews.5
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
                MusicManagerActivity.this.getViewModel().queryAllMenus();
            }
        };
        addMusicState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MusicManagerActivity.setupViews$lambda$4(function1, obj);
            }
        });
        LiveData<List<MenuSongBean>> uiRefresh = getViewModel().getUiRefresh();
        final Function1<List<MenuSongBean>, Unit> function12 = new Function1<List<MenuSongBean>, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.setupViews.6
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
                MusicManagerActivity.this.getViewModel().getMenusList().clear();
                List<MenuSongBean> menusList = MusicManagerActivity.this.getViewModel().getMenusList();
                Intrinsics.checkNotNull(list);
                menusList.addAll(list);
                MusicManagerActivity.this.getViewModel().getMenusDialogList().clear();
                Iterator<MenuSongBean> it = list.iterator();
                while (it.hasNext()) {
                    MusicManagerActivity.this.getViewModel().getMenusDialogList().add(new ListDataBean(it.next().getMenuName(), false));
                }
                MusicMenuListAdapter musicMenuListAdapter4 = MusicManagerActivity.this.musicMenuAdapter;
                if (musicMenuListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicMenuAdapter");
                    musicMenuListAdapter4 = null;
                }
                musicMenuListAdapter4.notifyDataSetChanged();
            }
        };
        uiRefresh.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MusicManagerActivity.setupViews$lambda$5(function12, obj);
            }
        });
        LiveData<List<Song>> uiMusicRefresh = getViewModel().getUiMusicRefresh();
        final Function1<List<Song>, Unit> function13 = new Function1<List<Song>, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.setupViews.7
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
                MusicManagerActivity.this.getViewModel().getDeviceMusicList().clear();
                List<Song> deviceMusicList = MusicManagerActivity.this.getViewModel().getDeviceMusicList();
                Intrinsics.checkNotNull(list);
                deviceMusicList.addAll(list);
                MusicManagerListAdapter musicManagerListAdapter4 = MusicManagerActivity.this.deviceMusicAdapter;
                if (musicManagerListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
                    musicManagerListAdapter4 = null;
                }
                musicManagerListAdapter4.notifyDataSetChanged();
            }
        };
        uiMusicRefresh.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MusicManagerActivity.setupViews$lambda$6(function13, obj);
            }
        });
        MusicManagerListAdapter musicManagerListAdapter4 = this.deviceMusicAdapter;
        if (musicManagerListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMusicAdapter");
            musicManagerListAdapter4 = null;
        }
        LiveData<MusicManagerListAdapter.PopWindowUI> itemState = musicManagerListAdapter4.getItemState();
        final Function1<MusicManagerListAdapter.PopWindowUI, Unit> function14 = new Function1<MusicManagerListAdapter.PopWindowUI, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.setupViews.8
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
                    MusicManagerActivity.this.showPopWindow(view, popWindowUI.getPosition());
                }
            }
        };
        itemState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MusicManagerActivity.setupViews$lambda$7(function14, obj);
            }
        });
        LiveData<Integer> uiAddToDeviceRefresh = getViewModel().getUiAddToDeviceRefresh();
        final Function1<Integer, Unit> function15 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.setupViews.9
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
                MusicManagerActivity.this.showLoadingDialogTimeoutNotCancel(180000);
                RtkMusicSpp.getInstance().queryDeviceInfo();
                MusicManagerActivity musicManagerActivity = MusicManagerActivity.this;
                musicManagerActivity.totalIndex = musicManagerActivity.getViewModel().getBlockingQueue().size();
                XLog.i("歌曲总数:" + MusicManagerActivity.this.getViewModel().getBlockingQueue().size());
                MusicManagerActivity.this.handler.postDelayed(MusicManagerActivity.this.timeoutRunnable, 10000L);
                MusicManagerActivity.this.syncToDevice = true;
            }
        };
        uiAddToDeviceRefresh.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MusicManagerActivity.setupViews$lambda$8(function15, obj);
            }
        });
        RtkMusicSpp.getInstance().initLocalPlaybackModelClient(QCApplication.INSTANCE.getApplication());
        BleOperateManager.getInstance().registerSppCallback(this.connectCallback);
        RtkMusicSpp.getInstance().registerMyMusicCallback(new MyLocalPlaybackModelCallback() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity.setupViews.10
            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onAddOrDeleteSongToPlaylistReport(int resultCode) {
                XLog.i("4");
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onCancelTransferReport(boolean var1) {
                XLog.i("10");
                RtkMusicSpp.getInstance().exitSongTransferMode();
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onDeleteAllSongReport(int resultCode) {
                if (resultCode == RtkSppConstants.c) {
                    LocalPlaybackDataPool.getInstance().clear();
                    LocalPlaybackDataPool.getInstance().setWhetherNeedToUpdatePlaylist(true);
                }
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onDeleteSingleSongReport(int resultCode) {
                if (resultCode == RtkSppConstants.c) {
                    LocalPlaybackDataPool.getInstance().setWhetherNeedToUpdatePlaylist(true);
                }
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onEnterSongTransferModeReport(boolean enterResult) {
                XLog.i("8" + enterResult);
                MusicManagerActivity.this.getViewModel().getBlockingQueue().clear();
                if (enterResult) {
                    RtkMusicSpp.getInstance().startTransferInit(MusicManagerActivity.this.mSendPacketSize, MusicManagerActivity.this.mBufferCheckSize);
                    RtkMusicSpp.getInstance().startTransfer(MusicManagerActivity.this.currMusicFile, MusicManagerActivity.this.progressbarCallback);
                }
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onExitSongTransferModeReport(boolean var1) {
                XLog.i("9");
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onGetDeviceInfoReport(@Nullable Bundle bundle) {
                Intrinsics.checkNotNull(bundle);
                int i = bundle.getInt("com.realsil.android.extra.SEND_PACKET_SIZE");
                int i2 = bundle.getInt("com.realsil.android.extra.BUFFER_CHECK_SIZE");
                int i3 = bundle.getInt("com.realsil.android.extra.PROTOCOL_VERSION");
                int i4 = bundle.getInt("com.realsil.android.extra.RWS_STATUS");
                int i5 = bundle.getInt("com.realsil.android.extra.SUPPORT_FORMATS");
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String str = String.format(Locale.getDefault(), "sendPacketSize: %d, bufferCheckSize: %d, protocolVersion: %d, rwsStatus: %d, supportFormats: %d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)}, 5));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                XLog.i(str + "----" + i4);
                if (i4 == 0) {
                    MusicManagerActivity.this.mSendPacketSize = i;
                    MusicManagerActivity.this.mBufferCheckSize = i2;
                    MusicManagerActivity.this.mSupportFormats = i5;
                }
                if (MusicManagerActivity.this.getViewModel().getBlockingQueue().size() > 0) {
                    MusicToDeviceBean musicToDeviceBean = MusicManagerActivity.this.getViewModel().getBlockingQueue().get(0);
                    MusicManagerActivity.this.currMusicFile = new File(musicToDeviceBean.getFilePath());
                    XLog.i(musicToDeviceBean);
                    XLog.i(musicToDeviceBean.getFilePath() + "----------");
                    RtkMusicSpp.getInstance().enterTransferMode(MusicManagerActivity.this.currMusicFile);
                }
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onGetFileContentReport(int length, @Nullable final byte[] content) {
                XLog.i("2");
                final MusicManagerActivity musicManagerActivity = MusicManagerActivity.this;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass10, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$setupViews$10$onGetFileContentReport$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.AnonymousClass10 anonymousClass10) {
                        invoke2(anonymousClass10);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MusicManagerActivity.AnonymousClass10 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        RtkMusicSpp.getInstance().writeContentToFile(musicManagerActivity.mCurrentGetFile, content);
                    }
                });
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onGetFileFooterReport(int var1, @Nullable final byte[] content) throws Throwable {
                final MusicManagerActivity musicManagerActivity = MusicManagerActivity.this;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass10, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$setupViews$10$onGetFileFooterReport$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.AnonymousClass10 anonymousClass10) {
                        invoke2(anonymousClass10);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MusicManagerActivity.AnonymousClass10 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        RtkMusicSpp.getInstance().writeContentToFile(musicManagerActivity.mCurrentGetFile, content);
                    }
                });
                if (MusicManagerActivity.this.mCurrentGetFileType == RtkSppConstants.a) {
                    MusicManagerActivity.this.mCurrentGetFileType = RtkSppConstants.b;
                    Integer fileListData = RtkMusicSpp.getInstance().getFileListData(RtkSppConstants.b);
                    if (fileListData != null && fileListData.intValue() == 0) {
                        return;
                    }
                    XLog.i("get file list <name.bin> failed");
                    return;
                }
                String cacheDirPath = RtkMusicSpp.getInstance().getCacheDirPath();
                Intrinsics.checkNotNullExpressionValue(cacheDirPath, "getCacheDirPath(...)");
                List<MySongInfo> songInfoList = RtkMusicSpp.getInstance().getSongInfoList(new File(cacheDirPath, "header.bin"), new File(cacheDirPath, "name.bin"));
                XLog.i("设备歌曲数:" + songInfoList.size());
                if (songInfoList.size() > 0) {
                    final MusicManagerActivity musicManagerActivity2 = MusicManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass10, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$setupViews$10$onGetFileFooterReport$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.AnonymousClass10 anonymousClass10) {
                            invoke2(anonymousClass10);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MusicManagerActivity.AnonymousClass10 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityMusicManagerBinding activityMusicManagerBinding9 = musicManagerActivity2.binding;
                            if (activityMusicManagerBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding9 = null;
                            }
                            ViewKt.gone(activityMusicManagerBinding9.h);
                        }
                    });
                } else {
                    final MusicManagerActivity musicManagerActivity3 = MusicManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass10, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$setupViews$10$onGetFileFooterReport$3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.AnonymousClass10 anonymousClass10) {
                            invoke2(anonymousClass10);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MusicManagerActivity.AnonymousClass10 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityMusicManagerBinding activityMusicManagerBinding9 = musicManagerActivity3.binding;
                            if (activityMusicManagerBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMusicManagerBinding9 = null;
                            }
                            ViewKt.visible(activityMusicManagerBinding9.h);
                        }
                    });
                }
                MusicManagerViewModel viewModel = MusicManagerActivity.this.getViewModel();
                Intrinsics.checkNotNull(songInfoList);
                viewModel.addMusics(songInfoList);
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onGetFileHeaderReport(int fileCrc, long fileTotalLength) {
                if (fileTotalLength == 0) {
                    MusicManagerActivity.this.getViewModel().deleteMusicsByAddress();
                    EventBus.getDefault().post(new FinishMusicAddFirstEvent());
                    XLog.i("No song information");
                    return;
                }
                String cacheDirPath = RtkMusicSpp.getInstance().getCacheDirPath();
                if (cacheDirPath == null || cacheDirPath.length() == 0) {
                    cacheDirPath = FileUtils.a.getAppRootFile(QCApplication.INSTANCE.getCONTEXT()).getAbsolutePath();
                    RtkMusicSpp.getInstance().setCacheDirPath(cacheDirPath);
                }
                if (MusicManagerActivity.this.mCurrentGetFileType == RtkSppConstants.a) {
                    File fileCreateNewHeaderFile = RtkMusicSpp.getInstance().createNewHeaderFile(cacheDirPath);
                    if (fileCreateNewHeaderFile == null) {
                        XLog.i("create [header.bin] failed");
                        return;
                    } else {
                        MusicManagerActivity.this.mCurrentGetFile = fileCreateNewHeaderFile;
                        return;
                    }
                }
                if (MusicManagerActivity.this.mCurrentGetFileType == RtkSppConstants.b) {
                    File fileCreateNewNameFile = RtkMusicSpp.getInstance().createNewNameFile(cacheDirPath);
                    if (fileCreateNewNameFile == null) {
                        XLog.i("create [name.bin] failed");
                    } else {
                        MusicManagerActivity.this.mCurrentGetFile = fileCreateNewNameFile;
                    }
                }
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onTransferWasValidReport(int var1) {
                XLog.i("13");
                MusicManagerActivity.this.syncToDevice = false;
                RtkMusicSpp.getInstance().exitSongTransferMode();
                MusicManagerActivity.this.getFileList();
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onWriteFailedReport() {
                final MusicManagerActivity musicManagerActivity = MusicManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass10, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MusicManagerActivity$setupViews$10$onWriteFailedReport$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MusicManagerActivity.AnonymousClass10 anonymousClass10) {
                        invoke2(anonymousClass10);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MusicManagerActivity.AnonymousClass10 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        musicManagerActivity.dismissLoadingDialog();
                        ActivityMusicManagerBinding activityMusicManagerBinding9 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding9 = null;
                        }
                        ViewKt.gone(activityMusicManagerBinding9.g);
                        ActivityMusicManagerBinding activityMusicManagerBinding10 = musicManagerActivity.binding;
                        if (activityMusicManagerBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMusicManagerBinding10 = null;
                        }
                        ViewKt.visible(activityMusicManagerBinding10.t);
                        String string = musicManagerActivity.getString(R.string.qc_text_548);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        musicManagerActivity.dismissLoadingDialog();
                        musicManagerActivity.syncToDevice = false;
                    }
                });
                XLog.i("onWriteFailedReport");
            }

            @Override // com.oudmon.ble.base.bluetooth.spp.MyLocalPlaybackModelCallback
            public void onWriteSuccessReport(int bufferFlag) {
                RtkMusicSpp.getInstance().updateTransferState(bufferFlag);
            }
        });
        if (RtkMusicSpp.getInstance().getConnectState()) {
            getFileList();
            return;
        }
        String string = getString(R.string.qc_text_549);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        connectDevice();
        showLoadingDialogTimeoutNotCancel(5000);
    }
}
