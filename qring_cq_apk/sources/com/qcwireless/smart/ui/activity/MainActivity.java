package com.qcwireless.smart.ui.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessaging;
import com.gyf.immersionbar.ImmersionBar;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ILargeDataResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.req.LoverEventReq;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.oudmon.qc_utils.date.LanguageUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.dialog.CommonAgreeDialog;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.CallSwitchButtonEvent;
import com.qcwireless.smart.base.event.CameraToastEvent;
import com.qcwireless.smart.base.event.DeviceConfigEvent;
import com.qcwireless.smart.base.event.DeviceFunctionEvent;
import com.qcwireless.smart.base.event.FirmCheckEvent;
import com.qcwireless.smart.base.event.GoalSettingEvent;
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.LoginSuccessEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MessagePermissionEvent;
import com.qcwireless.smart.base.event.OnThemeEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.event.UnbindDeviceEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.lifecycle.QcLifeCycle;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TelephonyHelper;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMainBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.service.NetService;
import com.qcwireless.smart.ui.base.thread.ThreadManager;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.device.camera.CameraActivity;
import com.qcwireless.smart.ui.device.dfu.DeviceFirmwareUpdateActivity;
import com.qcwireless.smart.ui.device.dfu.WatchFileDismissActivity;
import com.qcwireless.smart.ui.device.push.utils.MessagePushUtil;
import com.qcwireless.smart.ui.friends.FriendRankingActivity;
import com.qcwireless.smart.ui.friends.LoverSpaceActivity;
import com.qcwireless.smart.ui.friends.bean.InviteResult;
import com.qcwireless.smart.ui.friends.event.ChangeAccountUpCidEvent;
import com.qcwireless.smart.ui.friends.event.GSenserMessageEvent;
import com.qcwireless.smart.ui.friends.event.PushCidEvent;
import com.qcwireless.smart.ui.friends.event.PushMessageEvent;
import com.qcwireless.smart.ui.friends.event.RefreshLoverSpaceEvent;
import com.qcwireless.smart.ui.friends.event.SupportNeedPushCidEvent;
import com.qcwireless.smart.ui.friends.model.PushMessageModel;
import com.qcwireless.smart.ui.friends.vm.PushViewModel;
import com.qcwireless.smart.ui.home.MuslimHomeFragment;
import com.qcwireless.smart.ui.home.healthy.HealthyFragment;
import com.qcwireless.smart.ui.home.sleep.SleepFragment;
import com.qcwireless.smart.ui.home.step.StepFragment;
import com.qcwireless.smart.ui.mine.MineFragment;
import com.qcwireless.smart.ui.mine.skin.util.SkinType;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\f*\u0002Ó\u0001\u0018\u0000 Ö\u00012\u00020\u0001:\u000e×\u0001Ø\u0001Ù\u0001Ú\u0001Û\u0001Ü\u0001Ý\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u001eH\u0002¢\u0006\u0004\b(\u0010!J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0003J\u001d\u0010.\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060,H\u0002¢\u0006\u0004\b.\u0010/J;\u00108\u001a\u00020\b2\u0006\u00101\u001a\u0002002\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0003J\u0019\u0010?\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\b2\u0006\u0010>\u001a\u00020=H\u0014¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\bH\u0014¢\u0006\u0004\bB\u0010\u0003J\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\b2\u0006\u0010D\u001a\u00020GH\u0007¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020JH\u0017¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0003J\u000f\u0010O\u001a\u00020\bH\u0014¢\u0006\u0004\bO\u0010\u0003J\r\u0010P\u001a\u00020\b¢\u0006\u0004\bP\u0010\u0003J\u000f\u0010Q\u001a\u00020\bH\u0014¢\u0006\u0004\bQ\u0010\u0003J)\u0010V\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\b\u0010U\u001a\u0004\u0018\u00010TH\u0014¢\u0006\u0004\bV\u0010WJ\u001d\u0010X\u001a\u00020\b2\u0006\u00107\u001a\u00020\u00142\u0006\u00106\u001a\u000205¢\u0006\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010h\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010dR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001c\u0010\u0084\u0001\u001a\u00070\u0081\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R5\u0010\u0096\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000203028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R5\u0010\u009a\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000203028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0091\u0001\u001a\u0006\b\u0098\u0001\u0010\u0093\u0001\"\u0006\b\u0099\u0001\u0010\u0095\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R \u0010£\u0001\u001a\u00030\u009f\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b \u0001\u0010y\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010¦\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010ª\u0001\u001a\u00030§\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0018\u0010²\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010´\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u008e\u0001R\u001a\u0010¸\u0001\u001a\u00030µ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R(\u0010¼\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001a\u0010À\u0001\u001a\u00030½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010Â\u0001\u001a\u00030½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010¿\u0001R\u001a\u0010Ä\u0001\u001a\u00030½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010¿\u0001R\u001a\u0010Æ\u0001\u001a\u00030½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010¿\u0001R\u0018\u0010È\u0001\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÇ\u0001\u0010\\R\u0019\u0010Ê\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010\u008e\u0001R\u0018\u0010Ë\u0001\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¿\u0001\u0010\\R\u0016\u0010Í\u0001\u001a\u00020Z8\u0002X\u0082D¢\u0006\u0007\n\u0005\bÌ\u0001\u0010\\R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u0017\u0010Ò\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010gR\u0017\u0010Õ\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\\\u0010Ô\u0001¨\u0006Þ\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "clearCid", "", "uid", "", "updatePushCid", "(ZLjava/lang/String;)V", "showPermissionWarmingDialog", "showGPSDialog", "doCalcStep", "checkBluetoothEnable", "Lcom/qcwireless/smart/ui/friends/model/PushMessageModel;", "model", "showInviteStepDialog", "(Lcom/qcwireless/smart/ui/friends/model/PushMessageModel;)V", "deviceScanConfig", "", "appUpgradeCode", "showAppUpgradeDialog", "(I)V", "initDeviceRequestLocation", "upDataCollection", "doServer", "parsePushMessage", "startCallListener", "processBackPressed", "Landroid/view/View;", "index", "setTabSelection", "(Landroid/view/View;)V", "clearAllSelected", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "hideFragments", "(Landroidx/fragment/app/FragmentTransaction;)V", "selectionIndex", "notificationUiRefresh", "requestPermissions", "showPermissionInformationDialog", "showLocationWarningDialog", "", "permissions", "showPermissionSettingDialog", "(Ljava/util/List;)V", "Landroid/app/Activity;", "activity", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "type", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;I)V", "setupScreenStateListener", "startSensorDetection", "observer", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onRestoreInstanceState", "setupViews", "Lcom/qcwireless/smart/ui/friends/event/PushCidEvent;", "event", "onPushEvent", "(Lcom/qcwireless/smart/ui/friends/event/PushCidEvent;)V", "Lcom/qcwireless/smart/ui/friends/event/SupportNeedPushCidEvent;", "onSupportPushCic", "(Lcom/qcwireless/smart/ui/friends/event/SupportNeedPushCidEvent;)V", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onBackPressed", "onResume", "showAndroidHideMuslimTab", "onPause", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "doCalendar", "(ILcom/oudmon/qc_utils/date/DateUtil;)V", "", "a", "J", "backPressTime", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;", "b", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;", "homeHealth", "Lcom/qcwireless/smart/ui/home/step/StepFragment;", "c", "Lcom/qcwireless/smart/ui/home/step/StepFragment;", "homeDevice", "d", "I", "tabIndex", "e", "cnGpsDevice", "Lcom/qcwireless/smart/ui/home/sleep/SleepFragment;", "f", "Lcom/qcwireless/smart/ui/home/sleep/SleepFragment;", "homePlate", "Lcom/qcwireless/smart/ui/mine/MineFragment;", "g", "Lcom/qcwireless/smart/ui/mine/MineFragment;", "mineFragment", "Lcom/qcwireless/smart/ui/home/MuslimHomeFragment;", "h", "Lcom/qcwireless/smart/ui/home/MuslimHomeFragment;", "muslimHomeFragment", "Landroidx/fragment/app/FragmentManager;", "i", "Lkotlin/Lazy;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/qcwireless/smart/databinding/ActivityMainBinding;", "j", "Lcom/qcwireless/smart/databinding/ActivityMainBinding;", "binding", "Lcom/qcwireless/smart/ui/activity/MainActivity$ReconnectRunnable;", "k", "Lcom/qcwireless/smart/ui/activity/MainActivity$ReconnectRunnable;", "runnable", "Lcom/qcwireless/smart/base/dialog/BottomDialog;", "l", "Lcom/qcwireless/smart/base/dialog/BottomDialog;", "refuseDialog", "Landroid/bluetooth/BluetoothAdapter;", "m", "Landroid/bluetooth/BluetoothAdapter;", "bluetoothAdapter", "n", "Z", "bluetoothEnable", "o", "Ljava/util/Map;", "getStepMap", "()Ljava/util/Map;", "setStepMap", "(Ljava/util/Map;)V", "stepMap", "p", "getSleepMap", "setSleepMap", "sleepMap", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "q", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "Lcom/qcwireless/smart/ui/friends/vm/PushViewModel;", "r", "getMPushViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/PushViewModel;", "mPushViewModel", "s", "Lcom/oudmon/qc_utils/date/DateUtil;", "clickDate", "Landroid/hardware/SensorManager;", "t", "Landroid/hardware/SensorManager;", "sensorManager", "Landroid/hardware/Sensor;", "u", "Landroid/hardware/Sensor;", "accelerometer", "Landroid/os/Handler;", "v", "Landroid/os/Handler;", "handler", "w", "mIsAgree", "Lcom/qcwireless/smart/base/utils/TelephonyHelper;", "x", "Lcom/qcwireless/smart/base/utils/TelephonyHelper;", "telephonyHelper", "Lkotlin/Function1;", "y", "Lkotlin/jvm/functions/Function1;", "onMotionChanged", "", "z", "F", "threshold", "A", "lastX", "B", "lastY", "C", "lastZ", "D", "lastSensorTime", "E", "isScreenOn", "lastReportTime", "G", "REPORT_INTERVAL", "Landroid/content/BroadcastReceiver;", "H", "Landroid/content/BroadcastReceiver;", "screenReceiver", "movingCheck", "com/qcwireless/smart/ui/activity/MainActivity$sensorListener$1", "Lcom/qcwireless/smart/ui/activity/MainActivity$sensorListener$1;", "sensorListener", "K", "AllPermissionCallback", "BluetoothPermissionCallback", "CalendarSelectListener", "CameraPermissionCallback", "Companion", "PermissionCallback", "ReconnectRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/qcwireless/smart/ui/activity/MainActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1556:1\n54#2,3:1557\n99#3:1560\n33#4:1561\n85#4:1562\n16#5,9:1563\n25#5,2:1573\n86#5,38:1575\n27#5:1613\n16#5,9:1614\n25#5,2:1624\n86#5,38:1626\n27#5:1664\n1#6:1572\n1#6:1623\n262#7,2:1665\n262#7,2:1667\n262#7,2:1669\n262#7,2:1671\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/qcwireless/smart/ui/activity/MainActivity\n*L\n182#1:1557,3\n723#1:1560\n723#1:1561\n723#1:1562\n956#1:1563,9\n956#1:1573,2\n956#1:1575,38\n956#1:1613\n963#1:1614,9\n963#1:1624,2\n963#1:1626,38\n963#1:1664\n956#1:1572\n963#1:1623\n991#1:1665,2\n992#1:1667,2\n997#1:1669,2\n998#1:1671,2\n*E\n"})
public final class MainActivity extends BaseActivity {

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public float lastX;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public float lastY;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public float lastZ;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public long lastSensorTime;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public boolean isScreenOn;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public long lastReportTime;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final long REPORT_INTERVAL;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public BroadcastReceiver screenReceiver;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public int movingCheck;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final MainActivity$sensorListener$1 sensorListener;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long backPressTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public HealthyFragment homeHealth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public StepFragment homeDevice;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int tabIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public StepFragment cnGpsDevice;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public SleepFragment homePlate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public MineFragment mineFragment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public MuslimHomeFragment muslimHomeFragment;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ActivityMainBinding binding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public BottomDialog refuseDialog;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public BluetoothAdapter bluetoothAdapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean bluetoothEnable;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy mPushViewModel;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public DateUtil clickDate;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public SensorManager sensorManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Sensor accelerometer;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public boolean mIsAgree;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public TelephonyHelper telephonyHelper;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Function1 onMotionChanged;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public float threshold;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy fragmentManager = LazyKt.lazy(new Function0<FragmentManager>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$fragmentManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FragmentManager invoke() {
            FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return supportFragmentManager;
        }
    });

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ReconnectRunnable runnable = new ReconnectRunnable();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Map stepMap = new HashMap();

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Map sleepMap = new HashMap();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity$AllPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/activity/MainActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class AllPermissionCallback implements OnPermissionCallback {
        public AllPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                XXPermissions.startPermissionActivity((Activity) MainActivity.this, permissions);
                String string = MainActivity.this.getString(R.string.qc_text_387);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast(string, 1);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                return;
            }
            String string = MainActivity.this.getString(R.string.qc_text_44);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast(string, 1);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity$BluetoothPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/activity/MainActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class BluetoothPermissionCallback implements OnPermissionCallback {
        public BluetoothPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                XXPermissions.startPermissionActivity((Activity) MainActivity.this, permissions);
                String string = MainActivity.this.getString(R.string.qc_text_458);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                return;
            }
            String string = MainActivity.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/activity/MainActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CalendarSelectListener implements CalendarView.OnCalendarSelectListener {
        public CalendarSelectListener() {
        }

        @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
        public void onCalendarOutOfRange(@NotNull Calendar calendar) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
        }

        @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
        public void onCalendarSelect(@NotNull final Calendar calendar, boolean isClick) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
            if (isClick) {
                CenterDialog centerDialog = MainActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final MainActivity mainActivity = MainActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MainActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MainActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        mainActivity.clickDate = dateUtil;
                        if (!mainActivity.clickDate.futureDate()) {
                            EventBus.getDefault().post(new CalendarNotifyEvent(dateUtil));
                            return;
                        }
                        String string = mainActivity.getString(R.string.qc_text_229);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity$CameraPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/activity/MainActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/qcwireless/smart/ui/activity/MainActivity$CameraPermissionCallback\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1556:1\n16#2,9:1557\n25#2,2:1567\n86#2,38:1569\n27#2:1607\n1#3:1566\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/qcwireless/smart/ui/activity/MainActivity$CameraPermissionCallback\n*L\n805#1:1557,9\n805#1:1567,2\n805#1:1569,38\n805#1:1607\n805#1:1566\n*E\n"})
    public final class CameraPermissionCallback implements OnPermissionCallback {
        public CameraPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                String string = MainActivity.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                XXPermissions.startPermissionActivity((Activity) MainActivity.this, permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (!all) {
                String string = MainActivity.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                return;
            }
            MainActivity mainActivity = MainActivity.this;
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(mainActivity, (Class<?>) CameraActivity.class);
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
            mainActivity.startActivity(intent);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) MainActivity.class));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity$PermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/activity/MainActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class PermissionCallback implements OnPermissionCallback {
        public PermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                try {
                    MainActivity.this.showPermissionSettingDialog(permissions);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                return;
            }
            try {
                MainActivity.this.showPermissionSettingDialog(permissions);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MainActivity$ReconnectRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/activity/MainActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ReconnectRunnable implements Runnable {
        public ReconnectRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BleOperateManager.getInstance().isConnected()) {
                MainActivity.this.handler.removeCallbacks(MainActivity.this.runnable);
            } else if (QcLifeCycle.INSTANCE.isForeground()) {
                ThreadManager.getInstance().wakeUpNotWait();
                MainActivity.this.handler.postDelayed(MainActivity.this.runnable, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            } else {
                ThreadManager.getInstance().wakeUp();
                MainActivity.this.handler.postDelayed(MainActivity.this.runnable, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            }
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1", f = "MainActivity.kt", i = {0, 1, 2}, l = {476, 476, 497, 497, 519, 519}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MainActivity.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0064 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0076 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x009c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                switch(r1) {
                    case 0: goto L37;
                    case 1: goto L2f;
                    case 2: goto L27;
                    case 3: goto L1f;
                    case 4: goto L1b;
                    case 5: goto L16;
                    case 6: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L11:
                kotlin.ResultKt.throwOnFailure(r5)
                goto Lab
            L16:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L9d
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L8d
            L1f:
                java.lang.Object r1 = r4.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L77
            L27:
                java.lang.Object r1 = r4.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L65
            L2f:
                java.lang.Object r1 = r4.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L55
            L37:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                r1 = r5
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$Companion r5 = com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.INSTANCE
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository r5 = r5.getGetInstance()
                java.lang.String r2 = com.qcwireless.smart.base.view.GlobalKt.getAppName()
                r4.L$0 = r1
                r3 = 1
                r4.label = r3
                java.lang.Object r5 = r5.getDeviceScanConfigFromServer(r2, r4)
                if (r5 != r0) goto L55
                return r0
            L55:
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$1 r2 = new kotlinx.coroutines.flow.FlowCollector() { // from class: com.qcwireless.smart.ui.activity.MainActivity.deviceScanConfig.1.1
                    static {
                        /*
                            com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$1 r0 = new com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$1
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$1) com.qcwireless.smart.ui.activity.MainActivity.deviceScanConfig.1.1.a com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$1
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.C00621.<clinit>():void");
                    }

                    {
                        /*
                            r0 = this;
                            r0.<init>()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.C00621.<init>():void");
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        /*
                            r0 = this;
                            com.qcwireless.smart.ui.base.repository.mine.NetState r1 = (com.qcwireless.smart.ui.base.repository.mine.NetState) r1
                            java.lang.Object r1 = r0.emit(r1, r2)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.C00621.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }

                    @org.jetbrains.annotations.Nullable
                    public final java.lang.Object emit(@org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.base.repository.mine.NetState<java.lang.String> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                        /*
                            r6 = this;
                            java.lang.Object r8 = r7.isSuccess()     // Catch: java.lang.Exception -> L57
                            java.lang.String r0 = java.lang.String.valueOf(r8)     // Catch: java.lang.Exception -> L57
                            com.elvishew.xlog.XLog.i(r0)     // Catch: java.lang.Exception -> L57
                            int r8 = r0.length()     // Catch: java.lang.Exception -> L57
                            if (r8 <= 0) goto L69
                            int r7 = r7.getRetCode()     // Catch: java.lang.Exception -> L57
                            if (r7 != 0) goto L69
                            java.lang.String r7 = "null"
                            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)     // Catch: java.lang.Exception -> L57
                            if (r7 != 0) goto L69
                            java.lang.String r7 = "com.qc.app_scan_config"
                            com.qcwireless.smart.base.pref.PreUtil.putString(r7, r0)     // Catch: java.lang.Exception -> L57
                            com.qcwireless.smart.QJavaApplication r7 = com.qcwireless.smart.QJavaApplication.getInstance()     // Catch: java.lang.Exception -> L57
                            r7.k = r0     // Catch: java.lang.Exception -> L57
                            java.lang.String r7 = ","
                            java.lang.String[] r1 = new java.lang.String[]{r7}     // Catch: java.lang.Exception -> L57
                            r4 = 6
                            r5 = 0
                            r2 = 0
                            r3 = 0
                            java.util.List r7 = kotlin.text.StringsKt.split$default(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L57
                            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Exception -> L57
                        L3c:
                            boolean r8 = r7.hasNext()     // Catch: java.lang.Exception -> L57
                            if (r8 == 0) goto L59
                            java.lang.Object r8 = r7.next()     // Catch: java.lang.Exception -> L57
                            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L57
                            com.qcwireless.smart.QJavaApplication r0 = com.qcwireless.smart.QJavaApplication.getInstance()     // Catch: java.lang.Exception -> L57
                            r0.putDeviceScanKeys(r8)     // Catch: java.lang.Exception -> L57
                            com.qcwireless.smart.QJavaApplication r0 = com.qcwireless.smart.QJavaApplication.getInstance()     // Catch: java.lang.Exception -> L57
                            r0.putScanKeysMap(r8)     // Catch: java.lang.Exception -> L57
                            goto L3c
                        L57:
                            r7 = move-exception
                            goto L73
                        L59:
                            com.oudmon.ble.base.scan.BleScannerHelper r7 = com.oudmon.ble.base.scan.BleScannerHelper.getInstance()     // Catch: java.lang.Exception -> L57
                            com.qcwireless.smart.QJavaApplication r8 = com.qcwireless.smart.QJavaApplication.getInstance()     // Catch: java.lang.Exception -> L57
                            java.util.List r8 = r8.getDeviceKeys()     // Catch: java.lang.Exception -> L57
                            r7.setScanFilter(r8)     // Catch: java.lang.Exception -> L57
                            goto L76
                        L69:
                            com.qcwireless.smart.QCApplication$Companion r7 = com.qcwireless.smart.QCApplication.INSTANCE     // Catch: java.lang.Exception -> L57
                            com.qcwireless.smart.QCApplication r7 = r7.getGetInstance()     // Catch: java.lang.Exception -> L57
                            r7.defaultScan()     // Catch: java.lang.Exception -> L57
                            goto L76
                        L73:
                            r7.printStackTrace()
                        L76:
                            kotlin.Unit r7 = kotlin.Unit.a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.C00621.emit(com.qcwireless.smart.ui.base.repository.mine.NetState, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
                r4.L$0 = r1
                r3 = 2
                r4.label = r3
                java.lang.Object r5 = r5.collect(r2, r4)
                if (r5 != r0) goto L65
                return r0
            L65:
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$Companion r5 = com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.INSTANCE
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository r5 = r5.getGetInstance()
                r4.L$0 = r1
                r2 = 3
                r4.label = r2
                java.lang.Object r5 = r5.getAppUpgrade(r4)
                if (r5 != r0) goto L77
                return r0
            L77:
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$2 r2 = new com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$2
                com.qcwireless.smart.ui.activity.MainActivity r3 = com.qcwireless.smart.ui.activity.MainActivity.this
                r2.<init>()
                r1 = 0
                r4.L$0 = r1
                r1 = 4
                r4.label = r1
                java.lang.Object r5 = r5.collect(r2, r4)
                if (r5 != r0) goto L8d
                return r0
            L8d:
                com.qcwireless.smart.ui.base.repository.ws.WebsocketRepository$Companion r5 = com.qcwireless.smart.ui.base.repository.ws.WebsocketRepository.INSTANCE
                com.qcwireless.smart.ui.base.repository.ws.WebsocketRepository r5 = r5.getGetInstance()
                r1 = 5
                r4.label = r1
                java.lang.Object r5 = r5.getCsSupport(r4)
                if (r5 != r0) goto L9d
                return r0
            L9d:
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$3 r1 = new kotlinx.coroutines.flow.FlowCollector() { // from class: com.qcwireless.smart.ui.activity.MainActivity.deviceScanConfig.1.3
                    static {
                        /*
                            com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$3 r0 = new com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$3
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$3) com.qcwireless.smart.ui.activity.MainActivity.deviceScanConfig.1.3.a com.qcwireless.smart.ui.activity.MainActivity$deviceScanConfig$1$3
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.AnonymousClass3.<clinit>():void");
                    }

                    {
                        /*
                            r0 = this;
                            r0.<init>()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.AnonymousClass3.<init>():void");
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        /*
                            r0 = this;
                            com.qcwireless.smart.ui.base.repository.mine.NetState r1 = (com.qcwireless.smart.ui.base.repository.mine.NetState) r1
                            java.lang.Object r1 = r0.emit(r1, r2)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.AnonymousClass3.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }

                    @org.jetbrains.annotations.Nullable
                    public final java.lang.Object emit(@org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.base.repository.mine.NetState<java.util.List<com.qcwireless.smart.ui.base.bean.response.cs.SupportCsResp>> r3, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                        /*
                            r2 = this;
                            com.google.gson.Gson r4 = new com.google.gson.Gson
                            r4.<init>()
                            java.lang.Object r0 = r3.isSuccess()
                            java.lang.String r4 = r4.toJson(r0)
                            com.elvishew.xlog.XLog.i(r4)
                            com.qcwireless.smart.base.pref.UserConfig$Companion r4 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                            com.qcwireless.smart.base.pref.UserConfig r0 = r4.getInstance()
                            com.google.gson.Gson r1 = new com.google.gson.Gson
                            r1.<init>()
                            java.lang.Object r3 = r3.isSuccess()
                            java.lang.String r3 = r1.toJson(r3)
                            java.lang.String r1 = "toJson(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
                            r0.setSupportCs(r3)
                            com.qcwireless.smart.base.pref.UserConfig r3 = r4.getInstance()
                            r3.save()
                            kotlin.Unit r3 = kotlin.Unit.a
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.AnonymousClass3.emit(com.qcwireless.smart.ui.base.repository.mine.NetState, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
                r2 = 6
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto Lab
                return r0
            Lab:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.activity.MainActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.activity.MainActivity$onMessageEvent$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.activity.MainActivity$onMessageEvent$2", f = "MainActivity.kt", i = {}, l = {773, 774}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MessageEvent $messageEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MessageEvent messageEvent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$messageEvent = messageEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$messageEvent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceDisplay(deviceAddressNoClear, this);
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
            final MessageEvent messageEvent = this.$messageEvent;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.activity.MainActivity.onMessageEvent.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable Integer num, @NotNull Continuation<? super Unit> continuation) {
                    if (num == null || num.intValue() != 0) {
                        return Unit.a;
                    }
                    Object deviceConfig = DeviceSettingRepository.INSTANCE.getGetInstance().getDeviceConfig(((DeviceConfigEvent) messageEvent).getHdVersion(), continuation);
                    return deviceConfig == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deviceConfig : Unit.a;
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.qcwireless.smart.ui.activity.MainActivity$sensorListener$1] */
    public MainActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mPushViewModel = LazyKt.lazy(new Function0<PushViewModel>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.PushViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PushViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(PushViewModel.class), qualifier, b);
            }
        });
        this.clickDate = new DateUtil();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.activity.MainActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.threshold = 0.1f;
        this.isScreenOn = true;
        this.REPORT_INTERVAL = 10000L;
        this.sensorListener = new SensorEventListener() { // from class: com.qcwireless.smart.ui.activity.MainActivity$sensorListener$1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(@NotNull SensorEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.a.lastSensorTime = System.currentTimeMillis();
                float[] fArr = event.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                float fAbs = Math.abs(f - this.a.lastX) + Math.abs(f2 - this.a.lastY) + Math.abs(f3 - this.a.lastZ);
                boolean z = fAbs > this.a.threshold;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.a.lastReportTime >= this.a.REPORT_INTERVAL) {
                    this.a.lastReportTime = jCurrentTimeMillis;
                    if (z) {
                        this.a.movingCheck++;
                        XLog.i("movingCheck:" + this.a.movingCheck);
                        if (this.a.movingCheck > 1) {
                            this.a.movingCheck = 0;
                            QCApplication.INSTANCE.getGetInstance().setStillTime(0);
                        }
                    }
                    FileUtils fileUtils = FileUtils.a;
                    String y_m_d_h_m_s = new DateUtil().getY_M_D_H_M_S();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fAbs)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    QCApplication.Companion companion = QCApplication.INSTANCE;
                    String str2 = y_m_d_h_m_s + "---运动状态： moving=" + z + ", delta=" + str + "---静默时间：" + companion.getGetInstance().getStillTime() + "屏幕状态：" + companion.getGetInstance().getScreenOn();
                    String absolutePath = fileUtils.getLogDirFile().getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    fileUtils.writeToFile(str2, absolutePath, new DateUtil().getY_M_D() + "_sleep.txt");
                    Function1 function1 = this.a.onMotionChanged;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(z));
                    }
                }
                this.a.lastX = f;
                this.a.lastY = f2;
                this.a.lastZ = f3;
            }
        };
    }

    private final void checkBluetoothEnable() {
        try {
            if (BluetoothUtils.isEnabledBluetooth(this)) {
                return;
            }
            XLog.i("-----蓝牙关");
            Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
            if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT") == 0) {
                startActivityForResult(intent, 1001);
            }
        } catch (Exception unused) {
        }
    }

    private final void clearAllSelected() {
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.k.setSelected(false);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.p.setSelected(false);
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.j.setSelected(false);
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        activityMainBinding5.o.setSelected(false);
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        activityMainBinding6.n.setSelected(false);
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        activityMainBinding7.s.setSelected(false);
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        activityMainBinding8.l.setSelected(false);
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        activityMainBinding9.q.setSelected(false);
        ActivityMainBinding activityMainBinding10 = this.binding;
        if (activityMainBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding10 = null;
        }
        activityMainBinding10.m.setSelected(false);
        ActivityMainBinding activityMainBinding11 = this.binding;
        if (activityMainBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding11;
        }
        activityMainBinding2.r.setSelected(false);
    }

    private final void deviceScanConfig() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    private final void doCalcStep() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<MainActivity, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity.doCalcStep.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MainActivity mainActivity) {
                invoke2(mainActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MainActivity ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ktxRunOnBgSingleAnother.setStepMap(StepDetailRepository.INSTANCE.getGetInstance().calendarStepDetail(new DateUtil().getYear(), new DateUtil().getMonth()));
                ktxRunOnBgSingleAnother.setSleepMap(SleepDetailRepository.INSTANCE.getGetInstance().calendarSleep(new DateUtil().getYear(), new DateUtil().getMonth()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doServer() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getLastCollectionTime() < new DateUtil().getUnixTimestamp() && companion.getInstance().getDeviceAddressNoClear().length() > 0 && companion.getInstance().getFmVersion().length() > 0) {
            NetService.INSTANCE.getGetInstance().upCollectionData();
        }
        if (!companion.getInstance().getLoginStatus() || companion.getInstance().getLastSyncFromServerTime() >= new DateUtil().getUnixTimestamp()) {
            return;
        }
        NetService.Companion companion2 = NetService.INSTANCE;
        companion2.getGetInstance().downAll();
        companion2.getGetInstance().downUserProfile();
        companion2.getGetInstance().downGoalSetting();
        if (!BleOperateManager.getInstance().isConnected() || companion.getInstance().getDeviceAddressNoClear().length() <= 0) {
            return;
        }
        companion2.getGetInstance().upAll();
        companion.getInstance().setLastSyncFromServerTime(new DateUtil().getUnixTimestamp() + ((long) 43200));
        companion.getInstance().save();
    }

    private final FragmentManager getFragmentManager() {
        return (FragmentManager) this.fragmentManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PushViewModel getMPushViewModel() {
        return (PushViewModel) this.mPushViewModel.getValue();
    }

    private final void hideFragments(FragmentTransaction transaction) {
        HealthyFragment healthyFragment = this.homeHealth;
        if (healthyFragment != null) {
            Intrinsics.checkNotNull(healthyFragment);
            transaction.hide(healthyFragment);
        }
        StepFragment stepFragment = this.homeDevice;
        if (stepFragment != null) {
            Intrinsics.checkNotNull(stepFragment);
            transaction.hide(stepFragment);
        }
        StepFragment stepFragment2 = this.cnGpsDevice;
        if (stepFragment2 != null) {
            Intrinsics.checkNotNull(stepFragment2);
            transaction.hide(stepFragment2);
        }
        SleepFragment sleepFragment = this.homePlate;
        if (sleepFragment != null) {
            Intrinsics.checkNotNull(sleepFragment);
            transaction.hide(sleepFragment);
        }
        MineFragment mineFragment = this.mineFragment;
        if (mineFragment != null) {
            Intrinsics.checkNotNull(mineFragment);
            transaction.hide(mineFragment);
        }
        MuslimHomeFragment muslimHomeFragment = this.muslimHomeFragment;
        if (muslimHomeFragment != null) {
            Intrinsics.checkNotNull(muslimHomeFragment);
            transaction.hide(muslimHomeFragment);
        }
    }

    private final void initDeviceRequestLocation() {
        LargeDataHandler.getInstance().deviceRequestLocation(new ILargeDataResponse() { // from class: com.realsil.sdk.bbpro.t4.m
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public final void parseData(int i, byte[] bArr) {
                MainActivity.initDeviceRequestLocation$lambda$5(this.a, i, bArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initDeviceRequestLocation$lambda$5(MainActivity this$0, int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == 32) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new MainActivity$initDeviceRequestLocation$1$1(this$0, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notificationUiRefresh(View selectionIndex) {
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.runnable, 1000L);
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        if (Intrinsics.areEqual(selectionIndex, activityMainBinding.c)) {
            setStatusBarBackground(R.color.healthy_bg);
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding2 = activityMainBinding3;
            }
            if (activityMainBinding2.k.isSelected()) {
                EventBus.getDefault().post(new RefreshEvent(HealthyFragment.class));
                return;
            }
            return;
        }
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        if (Intrinsics.areEqual(selectionIndex, activityMainBinding4.e)) {
            setStatusBarBackground(R.color.healthy_bg);
            return;
        }
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        if (Intrinsics.areEqual(selectionIndex, activityMainBinding5.b)) {
            setStatusBarBackground(R.color.step_bg);
            ActivityMainBinding activityMainBinding6 = this.binding;
            if (activityMainBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding2 = activityMainBinding6;
            }
            if (activityMainBinding2.j.isSelected()) {
                EventBus.getDefault().post(new HomeStepRefreshEvent());
                return;
            }
            return;
        }
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        if (Intrinsics.areEqual(selectionIndex, activityMainBinding7.f)) {
            setStatusBarBackground(R.color.sleep_bg);
            ActivityMainBinding activityMainBinding8 = this.binding;
            if (activityMainBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding2 = activityMainBinding8;
            }
            if (activityMainBinding2.n.isSelected()) {
                XLog.i("--------");
                EventBus.getDefault().post(new HomeStepRefreshEvent());
                return;
            }
            return;
        }
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        if (Intrinsics.areEqual(selectionIndex, activityMainBinding9.d)) {
            setStatusBarBackground(R.color.mine_bg_1);
            ActivityMainBinding activityMainBinding10 = this.binding;
            if (activityMainBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding2 = activityMainBinding10;
            }
            if (activityMainBinding2.l.isSelected()) {
                EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
            }
        }
    }

    private final void observer() {
        MutableLiveData<Boolean> upPushCidLD = getMPushViewModel().getUpPushCidLD();
        final C04591 c04591 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity.observer.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (companion.getInstance().getUid() == 0 || !companion.getInstance().getLoginStatus()) {
                    return;
                }
                XLog.tag("qcPushCid").i("设置推送别名 push：" + companion.getInstance().getUid());
            }
        };
        upPushCidLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t4.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.observer$lambda$18(c04591, obj);
            }
        });
        PushViewModel mPushViewModel = getMPushViewModel();
        MutableLiveData<InviteResult> agreeLoverLD = mPushViewModel.getAgreeLoverLD();
        final Function1<InviteResult, Unit> function1 = new Function1<InviteResult, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$observer$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InviteResult inviteResult) {
                invoke2(inviteResult);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InviteResult inviteResult) {
                this.this$0.dismissLoadingDialog();
                int code = inviteResult.getCode();
                if (code != 0) {
                    if (code == 10404) {
                        String string = this.this$0.getString(R.string.qc_req_no_data);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        return;
                    }
                    if (code == 70001) {
                        String string2 = this.this$0.getString(R.string.lover_text_26);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        return;
                    }
                    if (code == 70004) {
                        String string3 = this.this$0.getString(R.string.lover_text_25);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        GlobalKt.showToast$default(string3, 0, 1, null);
                        return;
                    } else {
                        if (code == 70007) {
                            String string4 = this.this$0.getString(R.string.lover_text_41);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            GlobalKt.showToast$default(string4, 0, 1, null);
                            return;
                        }
                        GlobalKt.showToast$default(this.this$0.getString(R.string.lover_text_40) + "[" + code + "]", 0, 1, null);
                        return;
                    }
                }
                if (this.this$0.mIsAgree) {
                    String string5 = this.this$0.getString(R.string.lover_text_42);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    GlobalKt.showToast$default(string5, 0, 1, null);
                    EventBus.getDefault().post(new RefreshLoverSpaceEvent());
                    MainActivity mainActivity = this.this$0;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(mainActivity, (Class<?>) LoverSpaceActivity.class);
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
                    mainActivity.startActivity(intent);
                }
            }
        };
        agreeLoverLD.observeForever(new Observer() { // from class: com.realsil.sdk.bbpro.t4.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.observer$lambda$21$lambda$19(function1, obj);
            }
        });
        MutableLiveData<InviteResult> agreeFriendLD = mPushViewModel.getAgreeFriendLD();
        final Function1<InviteResult, Unit> function12 = new Function1<InviteResult, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$observer$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InviteResult inviteResult) {
                invoke2(inviteResult);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InviteResult inviteResult) {
                this.this$0.dismissLoadingDialog();
                int code = inviteResult.getCode();
                if (code != 0) {
                    if (code == 10404) {
                        String string = this.this$0.getString(R.string.qc_req_no_data);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        return;
                    }
                    if (code != 50012) {
                        if (code == 70004) {
                            String string2 = this.this$0.getString(R.string.lover_text_25);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            GlobalKt.showToast$default(string2, 0, 1, null);
                            return;
                        }
                        switch (code) {
                            case 70001:
                                String string3 = this.this$0.getString(R.string.lover_text_26);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                GlobalKt.showToast$default(string3, 0, 1, null);
                                break;
                            case 70002:
                                break;
                            default:
                                GlobalKt.showToast$default(this.this$0.getString(R.string.lover_text_40) + "[" + code + "]", 0, 1, null);
                                break;
                        }
                    }
                    String string4 = this.this$0.getString(R.string.qc_text_272);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    GlobalKt.showToast$default(string4, 0, 1, null);
                    return;
                }
                if (inviteResult.getAgree()) {
                    String string5 = this.this$0.getString(R.string.lover_text_42);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    GlobalKt.showToast$default(string5, 0, 1, null);
                    MainActivity mainActivity = this.this$0;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(mainActivity, (Class<?>) FriendRankingActivity.class);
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
                    mainActivity.startActivity(intent);
                }
            }
        };
        agreeFriendLD.observeForever(new Observer() { // from class: com.realsil.sdk.bbpro.t4.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainActivity.observer$lambda$21$lambda$20(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$18(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$19(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$20(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void parsePushMessage(PushMessageModel model) {
        if (model.getType() == 1) {
            showInviteStepDialog(model);
            return;
        }
        if (model.getType() == 2) {
            showInviteStepDialog(model);
            return;
        }
        if (model.getType() == 3) {
            String nick = model.getNick();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            XLog.i("收到对方的戳一戳" + nick + "，通知戒指" + companion.getInstance().getLoverRemindOpen());
            if (companion.getInstance().getLoverRemindOpen()) {
                CommandHandle.getInstance().executeReqCmd(new LoverEventReq(), null);
            }
        }
    }

    @SuppressLint({"StringFormatInvalid"})
    private final void processBackPressed() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.backPressTime <= 2000) {
            super.onBackPressed();
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = getString(R.string.qc_text_5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{GlobalKt.getAppName()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        GlobalKt.showToast$default(str, 0, 1, null);
        this.backPressTime = jCurrentTimeMillis;
    }

    private final void requestPermissions() {
        PermissionUtilKt.requestAllPermission(this, new AllPermissionCallback());
        PermissionUtilKt.requestBluetoothPermission(this, new BluetoothPermissionCallback());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTabSelection(View index) {
        clearAllSelected();
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
        hideFragments(fragmentTransactionBeginTransaction);
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        if (Intrinsics.areEqual(index, activityMainBinding.c)) {
            this.tabIndex = 0;
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding3 = null;
            }
            activityMainBinding3.k.setSelected(true);
            ActivityMainBinding activityMainBinding4 = this.binding;
            if (activityMainBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding2 = activityMainBinding4;
            }
            activityMainBinding2.p.setSelected(true);
            Fragment fragment = this.homeHealth;
            if (fragment == null) {
                HealthyFragment healthyFragmentNewInstance = HealthyFragment.INSTANCE.newInstance();
                this.homeHealth = healthyFragmentNewInstance;
                int i = R.id.homeContainer;
                Intrinsics.checkNotNull(healthyFragmentNewInstance);
                fragmentTransactionBeginTransaction.add(i, healthyFragmentNewInstance);
            } else {
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction.show(fragment);
            }
        } else {
            ActivityMainBinding activityMainBinding5 = this.binding;
            if (activityMainBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding5 = null;
            }
            if (Intrinsics.areEqual(index, activityMainBinding5.b)) {
                this.tabIndex = 1;
                ActivityMainBinding activityMainBinding6 = this.binding;
                if (activityMainBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding6 = null;
                }
                activityMainBinding6.j.setSelected(true);
                ActivityMainBinding activityMainBinding7 = this.binding;
                if (activityMainBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMainBinding2 = activityMainBinding7;
                }
                activityMainBinding2.o.setSelected(true);
                if (LanguageUtil.isChina()) {
                    Fragment fragment2 = this.cnGpsDevice;
                    if (fragment2 == null) {
                        StepFragment stepFragmentNewInstance = StepFragment.INSTANCE.newInstance();
                        this.cnGpsDevice = stepFragmentNewInstance;
                        int i2 = R.id.homeContainer;
                        Intrinsics.checkNotNull(stepFragmentNewInstance);
                        fragmentTransactionBeginTransaction.add(i2, stepFragmentNewInstance, "StepFragment");
                    } else {
                        Intrinsics.checkNotNull(fragment2);
                        fragmentTransactionBeginTransaction.show(fragment2);
                    }
                } else {
                    Fragment fragment3 = this.homeDevice;
                    if (fragment3 == null) {
                        StepFragment stepFragmentNewInstance2 = StepFragment.INSTANCE.newInstance();
                        this.homeDevice = stepFragmentNewInstance2;
                        int i3 = R.id.homeContainer;
                        Intrinsics.checkNotNull(stepFragmentNewInstance2);
                        fragmentTransactionBeginTransaction.add(i3, stepFragmentNewInstance2, "StepFragment");
                    } else {
                        Intrinsics.checkNotNull(fragment3);
                        fragmentTransactionBeginTransaction.show(fragment3);
                    }
                }
            } else {
                ActivityMainBinding activityMainBinding8 = this.binding;
                if (activityMainBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding8 = null;
                }
                if (Intrinsics.areEqual(index, activityMainBinding8.e)) {
                    this.tabIndex = 1;
                    ActivityMainBinding activityMainBinding9 = this.binding;
                    if (activityMainBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMainBinding9 = null;
                    }
                    activityMainBinding9.m.setSelected(true);
                    ActivityMainBinding activityMainBinding10 = this.binding;
                    if (activityMainBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMainBinding2 = activityMainBinding10;
                    }
                    activityMainBinding2.r.setSelected(true);
                    Fragment fragment4 = this.muslimHomeFragment;
                    if (fragment4 == null) {
                        MuslimHomeFragment muslimHomeFragmentNewInstance = MuslimHomeFragment.INSTANCE.newInstance();
                        this.muslimHomeFragment = muslimHomeFragmentNewInstance;
                        int i4 = R.id.homeContainer;
                        Intrinsics.checkNotNull(muslimHomeFragmentNewInstance);
                        fragmentTransactionBeginTransaction.add(i4, muslimHomeFragmentNewInstance, "MuslimHomeFragment");
                    } else {
                        Intrinsics.checkNotNull(fragment4);
                        fragmentTransactionBeginTransaction.show(fragment4);
                    }
                } else {
                    ActivityMainBinding activityMainBinding11 = this.binding;
                    if (activityMainBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMainBinding11 = null;
                    }
                    if (Intrinsics.areEqual(index, activityMainBinding11.f)) {
                        this.tabIndex = 2;
                        ActivityMainBinding activityMainBinding12 = this.binding;
                        if (activityMainBinding12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMainBinding12 = null;
                        }
                        activityMainBinding12.n.setSelected(true);
                        ActivityMainBinding activityMainBinding13 = this.binding;
                        if (activityMainBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMainBinding2 = activityMainBinding13;
                        }
                        activityMainBinding2.s.setSelected(true);
                        Fragment fragment5 = this.homePlate;
                        if (fragment5 == null) {
                            SleepFragment sleepFragmentNewInstance = SleepFragment.INSTANCE.newInstance();
                            this.homePlate = sleepFragmentNewInstance;
                            int i5 = R.id.homeContainer;
                            Intrinsics.checkNotNull(sleepFragmentNewInstance);
                            fragmentTransactionBeginTransaction.add(i5, sleepFragmentNewInstance);
                        } else {
                            Intrinsics.checkNotNull(fragment5);
                            fragmentTransactionBeginTransaction.show(fragment5);
                        }
                    } else {
                        ActivityMainBinding activityMainBinding14 = this.binding;
                        if (activityMainBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMainBinding14 = null;
                        }
                        if (Intrinsics.areEqual(index, activityMainBinding14.d)) {
                            this.tabIndex = 3;
                            ActivityMainBinding activityMainBinding15 = this.binding;
                            if (activityMainBinding15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMainBinding15 = null;
                            }
                            activityMainBinding15.l.setSelected(true);
                            ActivityMainBinding activityMainBinding16 = this.binding;
                            if (activityMainBinding16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityMainBinding2 = activityMainBinding16;
                            }
                            activityMainBinding2.q.setSelected(true);
                            Fragment fragment6 = this.mineFragment;
                            if (fragment6 == null) {
                                MineFragment mineFragmentNewInstance = MineFragment.INSTANCE.newInstance();
                                this.mineFragment = mineFragmentNewInstance;
                                int i6 = R.id.homeContainer;
                                Intrinsics.checkNotNull(mineFragmentNewInstance);
                                fragmentTransactionBeginTransaction.add(i6, mineFragmentNewInstance);
                            } else {
                                Intrinsics.checkNotNull(fragment6);
                                fragmentTransactionBeginTransaction.show(fragment6);
                            }
                        } else {
                            this.tabIndex = 0;
                            ActivityMainBinding activityMainBinding17 = this.binding;
                            if (activityMainBinding17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityMainBinding17 = null;
                            }
                            activityMainBinding17.k.setSelected(true);
                            ActivityMainBinding activityMainBinding18 = this.binding;
                            if (activityMainBinding18 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityMainBinding2 = activityMainBinding18;
                            }
                            activityMainBinding2.p.setSelected(true);
                            Fragment fragment7 = this.homeHealth;
                            if (fragment7 == null) {
                                HealthyFragment healthyFragmentNewInstance2 = HealthyFragment.INSTANCE.newInstance();
                                this.homeHealth = healthyFragmentNewInstance2;
                                int i7 = R.id.homeContainer;
                                Intrinsics.checkNotNull(healthyFragmentNewInstance2);
                                fragmentTransactionBeginTransaction.add(i7, healthyFragmentNewInstance2);
                            } else {
                                Intrinsics.checkNotNull(fragment7);
                                fragmentTransactionBeginTransaction.show(fragment7);
                            }
                        }
                    }
                }
            }
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void setupScreenStateListener() {
        this.screenReceiver = new BroadcastReceiver() { // from class: com.qcwireless.smart.ui.activity.MainActivity.setupScreenStateListener.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode == -2128145023) {
                        if (action.equals("android.intent.action.SCREEN_OFF")) {
                            MainActivity.this.isScreenOn = false;
                            QCApplication.INSTANCE.getGetInstance().setScreenOn(false);
                            System.out.println((Object) "📱 屏幕熄灭 - 继续后台检测");
                            return;
                        }
                        return;
                    }
                    if (iHashCode == -1454123155 && action.equals("android.intent.action.SCREEN_ON")) {
                        MainActivity.this.isScreenOn = true;
                        QCApplication.INSTANCE.getGetInstance().setScreenOn(true);
                        System.out.println((Object) "📱 屏幕点亮");
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.screenReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAppUpgradeDialog(int appUpgradeCode) {
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_app_upgrade);
        final CenterDialog centerDialogCreate = builder.create();
        centerDialogCreate.show();
        View contentView = centerDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showAppUpgradeDialog$lambda$3(centerDialogCreate, this, view);
            }
        });
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        if (appUpgradeCode == 1 || appUpgradeCode == 2) {
            ViewKt.visible(textView);
        } else if (appUpgradeCode == 3) {
            ViewKt.gone(textView);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                centerDialogCreate.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAppUpgradeDialog$lambda$3(CenterDialog centerDialog, MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        centerDialog.dismiss();
        this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.app.cq.ring")));
    }

    private final void showCalendarDialog(Activity activity, Map<String, Calendar> mSchemeDates, final DateUtil date, final int type) {
        CenterDialog.Builder builder = new CenterDialog.Builder(activity);
        if (type == 1) {
            builder.setContentView(R.layout.layout_dialog_calendar_target);
        } else if (type == 2) {
            builder.setContentView(R.layout.layout_dialog_calendar_sleep_target);
        }
        CenterDialog centerDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(centerDialogCreate, "create(...)");
        this.calendarDialog = centerDialogCreate;
        CenterDialog centerDialog = null;
        if (centerDialogCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
            centerDialogCreate = null;
        }
        centerDialogCreate.show();
        CenterDialog centerDialog2 = this.calendarDialog;
        if (centerDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
        } else {
            centerDialog = centerDialog2;
        }
        View contentView = centerDialog.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        final QDateMonthSwitchPubuView qDateMonthSwitchPubuView = (QDateMonthSwitchPubuView) contentView.findViewById(R.id.qc_dialog_date_change);
        final CalendarView calendarView = (CalendarView) contentView.findViewById(R.id.calendarView);
        qDateMonthSwitchPubuView.setShowFuture(true);
        qDateMonthSwitchPubuView.setMonth(date);
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.activity.MainActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final int i = type;
                final MainActivity mainActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C04631, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MainActivity.C04631 c04631) {
                        invoke2(c04631);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MainActivity.C04631 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        int i2 = i;
                        if (i2 == 1) {
                            mainActivity.setStepMap(StepDetailRepository.INSTANCE.getGetInstance().calendarStepDetail(dateUtil.getYear(), dateUtil.getMonth()));
                            calendarView2.setSchemeDate(mainActivity.getStepMap());
                        } else if (i2 == 2) {
                            mainActivity.setSleepMap(SleepDetailRepository.INSTANCE.getGetInstance().calendarSleep(dateUtil.getYear(), dateUtil.getMonth()));
                            calendarView2.setSchemeDate(mainActivity.getSleepMap());
                        }
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.t4.n
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                MainActivity.showCalendarDialog$lambda$15(date, qDateMonthSwitchPubuView, this, type, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setSchemeColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$15(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, MainActivity this$0, final int i, final CalendarView calendarView, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i2, i3, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i2, i3, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<MainActivity, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MainActivity mainActivity) {
                invoke2(mainActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MainActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                int i4 = i;
                if (i4 == 1) {
                    ktxRunOnBgSingle.setStepMap(StepDetailRepository.INSTANCE.getGetInstance().calendarStepDetail(i2, i3));
                    calendarView.setSchemeDate(ktxRunOnBgSingle.getStepMap());
                } else if (i4 == 2) {
                    ktxRunOnBgSingle.setSleepMap(SleepDetailRepository.INSTANCE.getGetInstance().calendarSleep(i2, i3));
                    calendarView.setSchemeDate(ktxRunOnBgSingle.getSleepMap());
                }
            }
        });
    }

    private final void showGPSDialog() {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        PermissionUtilKt.requestBgLocation((FragmentActivity) activity, new PermissionCallback());
    }

    private final void showInviteStepDialog(final PushMessageModel model) {
        String string;
        String nick;
        if (model.getType() == 1) {
            string = getString(R.string.friends_text_3) + "\n" + getString(R.string.friends_text_4);
        } else {
            string = getString(R.string.friends_text_3_1);
            Intrinsics.checkNotNull(string);
        }
        CommonAgreeDialog.Builder builder = new CommonAgreeDialog.Builder();
        String string2 = getString(R.string.friends_text_8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonAgreeDialog.Builder confirmMessage = builder.setConfirmMessage(string2);
        String string3 = getString(R.string.friends_text_9);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        CommonAgreeDialog.Builder cancelMessage = confirmMessage.setCancelMessage(string3);
        String nick2 = model.getNick();
        if (nick2 == null || nick2.length() == 0) {
            nick = model.getNick();
            if (nick == null) {
                nick = "";
            }
        } else {
            nick = model.getEmail();
        }
        final CommonAgreeDialog commonAgreeDialogBuild = cancelMessage.setTitle(nick).setTitleIcon(model.getType() == 1 ? 0 : R.mipmap.ic_dialog_title_icon).setContent(string).build();
        Activity activity = ActivityHelper.a.topActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        commonAgreeDialogBuild.show(((FragmentActivity) activity).getSupportFragmentManager(), model.getType() == 1 ? "invite_friend" : "invite_lover");
        commonAgreeDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity.showInviteStepDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (model.getType() == 1) {
                    this.showLoadingDialog();
                    this.mIsAgree = true;
                    this.getMPushViewModel().agreementOrRefuse(String.valueOf(model.getUid()), true);
                    commonAgreeDialogBuild.dismiss();
                    return;
                }
                if (model.getType() == 2) {
                    this.showLoadingDialog();
                    this.mIsAgree = true;
                    this.getMPushViewModel().agreementOrRefuseLover(String.valueOf(model.getUid()), true);
                    commonAgreeDialogBuild.dismiss();
                }
            }
        });
        commonAgreeDialogBuild.setOnCancelListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity.showInviteStepDialog.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (model.getType() == 1) {
                    this.showLoadingDialog();
                    this.mIsAgree = false;
                    this.getMPushViewModel().agreementOrRefuse(String.valueOf(model.getUid()), false);
                    commonAgreeDialogBuild.dismiss();
                    return;
                }
                if (model.getType() == 2) {
                    this.showLoadingDialog();
                    this.mIsAgree = false;
                    this.getMPushViewModel().agreementOrRefuseLover(String.valueOf(model.getUid()), false);
                    commonAgreeDialogBuild.dismiss();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    private final void showLocationWarningDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_location_warning);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showLocationWarningDialog$lambda$11(this.a, objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showLocationWarningDialog$lambda$12(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLocationWarningDialog$lambda$11(MainActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.showPermissionInformationDialog();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLocationWarningDialog$lambda$12(MainActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.showPermissionInformationDialog();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    private final void showPermissionInformationDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_permission_information);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showPermissionInformationDialog$lambda$9(this.a, objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showPermissionInformationDialog$lambda$10(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPermissionInformationDialog$lambda$10(MainActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.requestPermissions();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setPermissionDescFlag(false);
        companion.getInstance().save();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPermissionInformationDialog$lambda$9(MainActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.requestPermissions();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPermissionSettingDialog(final List<String> permissions) {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_permission_warming_refuse);
        if (this.refuseDialog == null) {
            BottomDialog bottomDialogCreate = builder.create();
            this.refuseDialog = bottomDialogCreate;
            Intrinsics.checkNotNull(bottomDialogCreate);
            bottomDialogCreate.show();
            BottomDialog bottomDialog = this.refuseDialog;
            Intrinsics.checkNotNull(bottomDialog);
            View contentView = bottomDialog.getContentView();
            Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
            TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
            TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.showPermissionSettingDialog$lambda$13(this.a, permissions, view);
                }
            });
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.showPermissionSettingDialog$lambda$14(this.a, permissions, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionSettingDialog$lambda$13(MainActivity this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        BottomDialog bottomDialog = this$0.refuseDialog;
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity((Activity) this$0, (List<String>) permissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionSettingDialog$lambda$14(MainActivity this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        BottomDialog bottomDialog = this$0.refuseDialog;
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity((Activity) this$0, (List<String>) permissions);
    }

    private final void showPermissionWarmingDialog() {
        if (UserConfig.INSTANCE.getInstance().getGpsPermission() >= new DateUtil().getUnixTimestamp() || PermissionUtilKt.hasLocationPermission(this) || !BleOperateManager.getInstance().isConnected()) {
            return;
        }
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_permission_warming);
        final BottomDialog bottomDialogCreate = builder.create();
        Intrinsics.checkNotNull(bottomDialogCreate);
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showPermissionWarmingDialog$lambda$1(bottomDialogCreate, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showPermissionWarmingDialog$lambda$2(bottomDialogCreate, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$1(BottomDialog bottomDialog, View view) {
        bottomDialog.dismiss();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setGpsPermission(new DateUtil().getUnixTimestamp() + ((long) 1800));
        companion.getInstance().save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$2(BottomDialog bottomDialog, MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setGpsPermission(new DateUtil().getUnixTimestamp() + ((long) 21600));
        companion.getInstance().save();
        bottomDialog.dismiss();
        this$0.showGPSDialog();
    }

    private final void startCallListener() {
        TelephonyHelper telephonyHelper = this.telephonyHelper;
        TelephonyHelper telephonyHelper2 = null;
        if (telephonyHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telephonyHelper");
            telephonyHelper = null;
        }
        telephonyHelper.unregisterCallStateListener();
        TelephonyHelper telephonyHelper3 = this.telephonyHelper;
        if (telephonyHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telephonyHelper");
        } else {
            telephonyHelper2 = telephonyHelper3;
        }
        telephonyHelper2.registerCallStateListener(new TelephonyHelper.CallStateListener() { // from class: com.qcwireless.smart.ui.activity.MainActivity.startCallListener.1
            @Override // com.qcwireless.smart.base.utils.TelephonyHelper.CallStateListener
            public void onCallEnded(@Nullable String phoneNumber) {
                XLog.i("电话状态：挂断电话，挂断电话状态不能准确监听到，当呼叫界面退到后台时也会回调此方法");
                if (UserConfig.INSTANCE.getInstance().getCallPushEnable()) {
                    MessagePushUtil.pushCallMsg(4, "Dialout");
                }
            }

            @Override // com.qcwireless.smart.base.utils.TelephonyHelper.CallStateListener
            public void onCallIdle() {
                XLog.i("电话状态：空闲电话");
                if (UserConfig.INSTANCE.getInstance().getCallPushEnable()) {
                    MessagePushUtil.pushCallMsg(4, "Dialout");
                }
            }

            @Override // com.qcwireless.smart.base.utils.TelephonyHelper.CallStateListener
            public void onCallStateChanged(int state, @Nullable String phoneNumber) {
                if (state == 0) {
                    Log.d("yufs", "电话挂断或空闲");
                    return;
                }
                if (state != 1) {
                    if (state != 2) {
                        return;
                    }
                    XLog.i("电话状态：电话已接听");
                    if (UserConfig.INSTANCE.getInstance().getCallPushEnable()) {
                        MessagePushUtil.pushCallMsg(4, "Dialout");
                        return;
                    }
                    return;
                }
                if (phoneNumber == null) {
                    phoneNumber = "未知";
                }
                Log.d("yufs", "来电响铃，号码: " + phoneNumber);
                XLog.i("电话状态：来电了");
                if (UserConfig.INSTANCE.getInstance().getCallPushEnable()) {
                    MessagePushUtil.pushCallMsg(0, "inComingNumber");
                }
            }
        });
    }

    private final void startSensorDetection() {
        Sensor sensor = this.accelerometer;
        if (sensor != null) {
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                sensorManager = null;
            }
            if (!sensorManager.registerListener(this.sensorListener, sensor, 20000, 200000)) {
                System.out.println((Object) "❌ 加速度传感器启动失败");
            } else {
                System.out.println((Object) "✅ 加速度传感器已启动");
                this.lastSensorTime = System.currentTimeMillis();
            }
        }
    }

    private final void upDataCollection() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getLastCollectionTime() >= new DateUtil().getUnixTimestamp() || companion.getInstance().getDeviceAddressNoClear().length() <= 0 || companion.getInstance().getFmVersion().length() <= 0 || companion.getInstance().getHwVersion().length() <= 0) {
            return;
        }
        NetService.INSTANCE.getGetInstance().upCollectionData();
    }

    private final void updatePushCid(boolean clearCid, String uid) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (!companion.getInstance().getSupportLoverSpace() && !companion.getInstance().getSupportFriends()) {
            XLog.tag("qcPushCid").i("设备无需推送服务，不需上报cid");
            return;
        }
        XLog.tag("qcPushCid").i("上报cid->pushCid: " + companion.getInstance().getPushCid() + " clearCid: " + clearCid);
        if (clearCid) {
            PushViewModel.upPushCid$default(getMPushViewModel(), "clearCid", 0, uid, 2, null);
            return;
        }
        if (companion.getInstance().getPushCid().length() > 0) {
            XLog.tag("qcPushCid").i("缓存上报cid：" + companion.getInstance().getPushCid());
            PushViewModel.upPushCid$default(getMPushViewModel(), companion.getInstance().getPushCid(), 0, null, 6, null);
            return;
        }
        if (FirebaseApp.getApps(this).isEmpty()) {
            FirebaseApp.initializeApp(this);
        }
        if (companion.getInstance().getUid() == 0 || !companion.getInstance().getLoginStatus()) {
            return;
        }
        try {
            Intrinsics.checkNotNullExpressionValue(FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.realsil.sdk.bbpro.t4.i
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    MainActivity.updatePushCid$lambda$0(this.a, task);
                }
            }), "addOnCompleteListener(...)");
        } catch (Exception e) {
            XLog.tag("qcPushCid").e("获取 Firebase token 失败", e);
        }
    }

    public static /* synthetic */ void updatePushCid$default(MainActivity mainActivity, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = "";
        }
        mainActivity.updatePushCid(z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePushCid$lambda$0(MainActivity this$0, Task task) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful()) {
            Log.w(this$0.getTAG(), "Fetching FCM registration token failed", task.getException());
            return;
        }
        String str = (String) task.getResult();
        XLog.tag("qcPushCid").i("手动获取上报cid：" + str);
        PushViewModel mPushViewModel = this$0.getMPushViewModel();
        Intrinsics.checkNotNull(str);
        PushViewModel.upPushCid$default(mPushViewModel, str, 0, null, 6, null);
        XLog.tag("qcPushCid").d("handleFirebaseMessaging->FirebaseMessaging.getInstance().token: " + str);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setPushCid(str);
        companion.getInstance().save();
    }

    public final void doCalendar(int type, @NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.clickDate = date;
        doCalcStep();
        if (type == 1) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
            showCalendarDialog((MainActivity) activity, this.stepMap, this.clickDate, type);
        } else {
            if (type != 2) {
                return;
            }
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
            showCalendarDialog((MainActivity) activity2, this.sleepMap, this.clickDate, type);
        }
    }

    @NotNull
    public final Map<String, Calendar> getSleepMap() {
        return this.sleepMap;
    }

    @NotNull
    public final Map<String, Calendar> getStepMap() {
        return this.stepMap;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001) {
            if (resultCode == -1) {
                XLog.i("打开蓝牙");
                return;
            }
            XLog.i("用户拒绝");
            if (this.bluetoothEnable) {
                return;
            }
            this.bluetoothEnable = true;
            checkBluetoothEnable();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
        } else {
            processBackPressed();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
        } catch (Exception unused) {
        }
        observer();
        if (FirebaseApp.getApps(this).isEmpty()) {
            FirebaseApp.initializeApp(this);
        }
        ActivityMainBinding activityMainBindingInflate = ActivityMainBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMainBindingInflate, "inflate(...)");
        this.binding = activityMainBindingInflate;
        SensorManager sensorManager = null;
        if (activityMainBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBindingInflate = null;
        }
        LinearLayout root = activityMainBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        if (PermissionUtilKt.hasLocationPermission(this)) {
            QCApplication.Companion companion = QCApplication.INSTANCE;
            companion.getGetInstance().getLocationOnce(companion.getApplication());
        }
        setStatusBarBackground(R.color.healthy_bg);
        UserConfig.Companion companion2 = UserConfig.INSTANCE;
        UserConfig companion3 = companion2.getInstance();
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        companion3.setLanguageCurr(language);
        companion2.getInstance().save();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        Intrinsics.checkNotNullExpressionValue(defaultAdapter, "getDefaultAdapter(...)");
        this.bluetoothAdapter = defaultAdapter;
        this.telephonyHelper = TelephonyHelper.INSTANCE.getInstance(this);
        if (companion2.getInstance().getCallPushEnable()) {
            startCallListener();
        }
        Object systemService = getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager2 = (SensorManager) systemService;
        this.sensorManager = sensorManager2;
        if (sensorManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
        } else {
            sensorManager = sensorManager2;
        }
        this.accelerometer = sensorManager.getDefaultSensor(1);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (messageEvent instanceof ChangeAccountUpCidEvent) {
            XLog.tag("qcPushCid").i("FireBase ChangeAccountUpCidEvent->pushCid:" + UserConfig.INSTANCE.getInstance().getPushCid());
            ChangeAccountUpCidEvent changeAccountUpCidEvent = (ChangeAccountUpCidEvent) messageEvent;
            if (changeAccountUpCidEvent.getClearCid()) {
                updatePushCid(true, changeAccountUpCidEvent.getUid());
                return;
            } else {
                updatePushCid$default(this, false, null, 3, null);
                return;
            }
        }
        if (messageEvent instanceof PushMessageEvent) {
            try {
                String msg = ((PushMessageEvent) messageEvent).getMsg();
                JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<PushMessageModel>() { // from class: com.qcwireless.smart.ui.activity.MainActivity$onMessageEvent$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                PushMessageModel pushMessageModel = (PushMessageModel) jsonAdapterAdapter.fromJson(msg);
                if (pushMessageModel != null) {
                    parsePushMessage(pushMessageModel);
                    return;
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (messageEvent instanceof GSenserMessageEvent) {
            startSensorDetection();
            return;
        }
        if (messageEvent instanceof OnThemeEvent) {
            if (UserConfig.INSTANCE.getInstance().getSkinType() == SkinType.INSTANCE.getSkin_Default()) {
                ImmersionBar.with(this).statusBarDarkFont(false).transparentStatusBar().init();
                return;
            } else {
                ImmersionBar.with(this).statusBarDarkFont(true).transparentStatusBar().init();
                return;
            }
        }
        if (messageEvent instanceof CallSwitchButtonEvent) {
            startCallListener();
            return;
        }
        if (messageEvent instanceof LoginSuccessEvent) {
            ThreadExtKt.ktxRunOnUiDelay(this, 2000L, new Function1<MainActivity, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity.onMessageEvent.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MainActivity mainActivity) {
                    invoke2(mainActivity);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MainActivity ktxRunOnUiDelay) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUiDelay, "$this$ktxRunOnUiDelay");
                    ktxRunOnUiDelay.doServer();
                }
            });
            return;
        }
        if (messageEvent instanceof FirmCheckEvent) {
            upDataCollection();
            return;
        }
        if (messageEvent instanceof CameraToastEvent) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            PermissionUtilKt.requestCameraPermission((FragmentActivity) activity, new CameraPermissionCallback());
        } else {
            if (messageEvent instanceof DeviceConfigEvent) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass2(messageEvent, null), 3, null);
                return;
            }
            if (messageEvent instanceof UnbindDeviceEvent) {
                updatePushCid$default(this, true, null, 2, null);
                showAndroidHideMuslimTab();
            } else if (messageEvent instanceof DeviceFunctionEvent) {
                showAndroidHideMuslimTab();
            } else if (messageEvent instanceof GoalSettingEvent) {
                doCalcStep();
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getLastLocationTime() >= new DateUtil().getUnixTimestamp() || !PermissionUtilKt.hasLocationPermission(this)) {
            return;
        }
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        companion2.getGetInstance().getLocationOnce(companion2.getApplication());
        companion.getInstance().setLastLocationTime((int) (new DateUtil().getUnixTimestamp() + ((long) 900)));
        companion.getInstance().save();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPushEvent(@NotNull PushCidEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getCid().length() > 0) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            if (Intrinsics.areEqual(companion.getInstance().getPushCid(), event.getCid())) {
                XLog.tag("qcPushCid").i("无需上报cid");
            } else {
                XLog.tag("qcPushCid").i("开始上报cid：onPushEvent");
                PushViewModel.upPushCid$default(getMPushViewModel(), event.getCid(), 0, null, 6, null);
            }
            XLog.tag("qcPushCid").d("onPushEvent->FirebaseMessaging.getInstance().token: " + event + ".cid");
            companion.getInstance().setPushCid(event.getCid());
            companion.getInstance().save();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        try {
            super.onRestoreInstanceState(savedInstanceState);
        } catch (Exception e) {
            e.printStackTrace();
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            intent.addFlags(268435456);
            startActivity(intent);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BleOperateManager.getInstance().isConnected()) {
            int updating = QCApplication.INSTANCE.getGetInstance().getUpdating();
            if (updating == 1) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(this, (Class<?>) DeviceFirmwareUpdateActivity.class);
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
                startActivity(intent);
            } else if (updating == 2) {
                Bundle bundle = new Bundle();
                bundle.putInt("background", 1);
                ArrayList<Pair> arrayList2 = new ArrayList();
                Intent intent2 = new Intent(this, (Class<?>) WatchFileDismissActivity.class);
                intent2.setFlags(1);
                intent2.putExtras(bundle);
                for (Pair pair2 : arrayList2) {
                    if (pair2 != null) {
                        String str2 = (String) pair2.getFirst();
                        Object second2 = pair2.getSecond();
                        if (second2 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                        } else if (second2 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                        } else if (second2 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                        } else if (second2 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                        } else if (second2 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                        } else if (second2 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                        } else if (second2 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                        } else if (second2 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                        } else if (second2 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                        } else if (second2 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                        } else if (second2 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                        } else if (second2 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                        } else if (second2 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                        } else if (second2 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                        } else if (second2 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                        } else if (second2 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                        } else if (second2 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                        } else if (second2 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                        } else if (second2 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                        } else if (second2 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                        } else if (second2 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                        } else {
                            Unit unit2 = Unit.a;
                        }
                    }
                }
                startActivity(intent2);
            }
        } else {
            this.handler.removeCallbacks(this.runnable);
            this.handler.postDelayed(this.runnable, 1000L);
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        }
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getLastLocationTime() < new DateUtil().getUnixTimestamp() && PermissionUtilKt.hasLocationPermission(this)) {
            QCApplication.Companion companion2 = QCApplication.INSTANCE;
            companion2.getGetInstance().getLocationOnce(companion2.getApplication());
            companion.getInstance().setLastLocationTime((int) (new DateUtil().getUnixTimestamp() + ((long) 900)));
            companion.getInstance().save();
        }
        EventBus.getDefault().post(new MessagePermissionEvent());
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onSupportPushCic(@NotNull SupportNeedPushCidEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        XLog.tag("qcPushCid").i("设备连接成功，支持推送，开始上报cid");
        updatePushCid$default(this, false, null, 3, null);
    }

    public final void setSleepMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sleepMap = map;
    }

    public final void setStepMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.stepMap = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        View view = activityMainBinding.c;
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        View view2 = activityMainBinding3.b;
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        View view3 = activityMainBinding4.f;
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        View view4 = activityMainBinding5.d;
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        GlobalKt.setOnClickListener(new View[]{view, view2, view3, view4, activityMainBinding6.e}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.activity.MainActivity.setupViews.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view5) {
                invoke2(view5);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityMainBinding activityMainBinding7 = MainActivity.this.binding;
                ActivityMainBinding activityMainBinding8 = null;
                if (activityMainBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding7 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMainBinding7.c)) {
                    MainActivity mainActivity = MainActivity.this;
                    ActivityMainBinding activityMainBinding9 = mainActivity.binding;
                    if (activityMainBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMainBinding9 = null;
                    }
                    View btnHealth = activityMainBinding9.c;
                    Intrinsics.checkNotNullExpressionValue(btnHealth, "btnHealth");
                    mainActivity.setTabSelection(btnHealth);
                    MainActivity mainActivity2 = MainActivity.this;
                    ActivityMainBinding activityMainBinding10 = mainActivity2.binding;
                    if (activityMainBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMainBinding8 = activityMainBinding10;
                    }
                    View btnHealth2 = activityMainBinding8.c;
                    Intrinsics.checkNotNullExpressionValue(btnHealth2, "btnHealth");
                    mainActivity2.notificationUiRefresh(btnHealth2);
                    return;
                }
                ActivityMainBinding activityMainBinding11 = MainActivity.this.binding;
                if (activityMainBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding11 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMainBinding11.e)) {
                    MainActivity mainActivity3 = MainActivity.this;
                    ActivityMainBinding activityMainBinding12 = mainActivity3.binding;
                    if (activityMainBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMainBinding12 = null;
                    }
                    View btnMuslim = activityMainBinding12.e;
                    Intrinsics.checkNotNullExpressionValue(btnMuslim, "btnMuslim");
                    mainActivity3.setTabSelection(btnMuslim);
                    MainActivity mainActivity4 = MainActivity.this;
                    ActivityMainBinding activityMainBinding13 = mainActivity4.binding;
                    if (activityMainBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMainBinding8 = activityMainBinding13;
                    }
                    View btnMuslim2 = activityMainBinding8.e;
                    Intrinsics.checkNotNullExpressionValue(btnMuslim2, "btnMuslim");
                    mainActivity4.notificationUiRefresh(btnMuslim2);
                    return;
                }
                ActivityMainBinding activityMainBinding14 = MainActivity.this.binding;
                if (activityMainBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding14 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMainBinding14.b)) {
                    if (UserConfig.INSTANCE.getInstance().getSupportWorship()) {
                        MainActivity.this.showAndroidHideMuslimTab();
                        return;
                    }
                    MainActivity mainActivity5 = MainActivity.this;
                    ActivityMainBinding activityMainBinding15 = mainActivity5.binding;
                    if (activityMainBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMainBinding15 = null;
                    }
                    View btnDevice = activityMainBinding15.b;
                    Intrinsics.checkNotNullExpressionValue(btnDevice, "btnDevice");
                    mainActivity5.setTabSelection(btnDevice);
                    MainActivity mainActivity6 = MainActivity.this;
                    ActivityMainBinding activityMainBinding16 = mainActivity6.binding;
                    if (activityMainBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMainBinding8 = activityMainBinding16;
                    }
                    View btnDevice2 = activityMainBinding8.b;
                    Intrinsics.checkNotNullExpressionValue(btnDevice2, "btnDevice");
                    mainActivity6.notificationUiRefresh(btnDevice2);
                    return;
                }
                ActivityMainBinding activityMainBinding17 = MainActivity.this.binding;
                if (activityMainBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding17 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMainBinding17.f)) {
                    MainActivity mainActivity7 = MainActivity.this;
                    ActivityMainBinding activityMainBinding18 = mainActivity7.binding;
                    if (activityMainBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMainBinding18 = null;
                    }
                    View btnPlate = activityMainBinding18.f;
                    Intrinsics.checkNotNullExpressionValue(btnPlate, "btnPlate");
                    mainActivity7.setTabSelection(btnPlate);
                    MainActivity mainActivity8 = MainActivity.this;
                    ActivityMainBinding activityMainBinding19 = mainActivity8.binding;
                    if (activityMainBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMainBinding8 = activityMainBinding19;
                    }
                    View btnPlate2 = activityMainBinding8.f;
                    Intrinsics.checkNotNullExpressionValue(btnPlate2, "btnPlate");
                    mainActivity8.notificationUiRefresh(btnPlate2);
                    return;
                }
                ActivityMainBinding activityMainBinding20 = MainActivity.this.binding;
                if (activityMainBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding20 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMainBinding20.d)) {
                    MainActivity mainActivity9 = MainActivity.this;
                    ActivityMainBinding activityMainBinding21 = mainActivity9.binding;
                    if (activityMainBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMainBinding21 = null;
                    }
                    View btnMine = activityMainBinding21.d;
                    Intrinsics.checkNotNullExpressionValue(btnMine, "btnMine");
                    mainActivity9.setTabSelection(btnMine);
                    MainActivity mainActivity10 = MainActivity.this;
                    ActivityMainBinding activityMainBinding22 = mainActivity10.binding;
                    if (activityMainBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMainBinding8 = activityMainBinding22;
                    }
                    View btnMine2 = activityMainBinding8.d;
                    Intrinsics.checkNotNullExpressionValue(btnMine2, "btnMine");
                    mainActivity10.notificationUiRefresh(btnMine2);
                }
            }
        });
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding7;
        }
        View btnHealth = activityMainBinding2.c;
        Intrinsics.checkNotNullExpressionValue(btnHealth, "btnHealth");
        setTabSelection(btnHealth);
        if (UserConfig.INSTANCE.getInstance().getPermissionDescFlag()) {
            showPermissionWarmingDialog();
        } else {
            requestPermissions();
        }
        deviceScanConfig();
        doServer();
        try {
            QCApplication.INSTANCE.getGetInstance().pingHwServer();
        } catch (Exception unused) {
        }
        checkBluetoothEnable();
        doCalcStep();
    }

    public final void showAndroidHideMuslimTab() {
        ActivityMainBinding activityMainBinding = null;
        if (UserConfig.INSTANCE.getInstance().getSupportWorship()) {
            ActivityMainBinding activityMainBinding2 = this.binding;
            if (activityMainBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding2 = null;
            }
            Group groupMuslim = activityMainBinding2.h;
            Intrinsics.checkNotNullExpressionValue(groupMuslim, "groupMuslim");
            groupMuslim.setVisibility(0);
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding3 = null;
            }
            Group groupDevice = activityMainBinding3.g;
            Intrinsics.checkNotNullExpressionValue(groupDevice, "groupDevice");
            groupDevice.setVisibility(8);
            if (this.tabIndex == 1) {
                ActivityMainBinding activityMainBinding4 = this.binding;
                if (activityMainBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMainBinding = activityMainBinding4;
                }
                activityMainBinding.e.performClick();
                return;
            }
            return;
        }
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        Group groupMuslim2 = activityMainBinding5.h;
        Intrinsics.checkNotNullExpressionValue(groupMuslim2, "groupMuslim");
        groupMuslim2.setVisibility(8);
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        Group groupDevice2 = activityMainBinding6.g;
        Intrinsics.checkNotNullExpressionValue(groupDevice2, "groupDevice");
        groupDevice2.setVisibility(0);
        if (this.tabIndex == 1) {
            ActivityMainBinding activityMainBinding7 = this.binding;
            if (activityMainBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding = activityMainBinding7;
            }
            activityMainBinding.b.performClick();
        }
    }
}
