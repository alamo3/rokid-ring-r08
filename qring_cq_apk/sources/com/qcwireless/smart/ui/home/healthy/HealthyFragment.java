package com.qcwireless.smart.ui.home.healthy;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RequiresPermission;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.Logger;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.req.PhoneStillTime;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.req.TargetSettingReq;
import com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener;
import com.oudmon.ble.base.communication.responseImpl.DeviceSportNotifyListener;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BatteryRsp;
import com.oudmon.ble.base.communication.rsp.DeviceNotifyRsp;
import com.oudmon.ble.base.communication.rsp.MuslimRsp;
import com.oudmon.ble.base.communication.rsp.TargetSettingRsp;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.oudmon.qc_utils.date.LanguageUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.dialog.MuslimNotificationDialog;
import com.qcwireless.smart.base.event.BatteryLowEvent;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.BluetoothInitDeviceEvent;
import com.qcwireless.smart.base.event.BluetoothSyncEvent;
import com.qcwireless.smart.base.event.DeviceCustomerPraiseCountEvent;
import com.qcwireless.smart.base.event.DeviceFunctionEvent;
import com.qcwireless.smart.base.event.DeviceHeartChangeEvent;
import com.qcwireless.smart.base.event.DeviceNotifyTypeEvent;
import com.qcwireless.smart.base.event.DeviceSyncTodayStepsAndDetailEvent;
import com.qcwireless.smart.base.event.DeviceSyncTodayStepsEvent;
import com.qcwireless.smart.base.event.DeviceToAppSyncEvent;
import com.qcwireless.smart.base.event.DeviceUnitEvent;
import com.qcwireless.smart.base.event.EcgConnectEvent;
import com.qcwireless.smart.base.event.FinishFirstSettingEvent;
import com.qcwireless.smart.base.event.FirmUpdateEvent;
import com.qcwireless.smart.base.event.LoginSuccessEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MuslimCountDownEvent;
import com.qcwireless.smart.base.event.MuslimDataDeleteEvent;
import com.qcwireless.smart.base.event.MuslimDataEvent;
import com.qcwireless.smart.base.event.MuslimPraiseCountRefreshEvent;
import com.qcwireless.smart.base.event.MuslimWorshipSupportEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.event.RingGameDataEvent;
import com.qcwireless.smart.base.event.RingStepUpdateEvent;
import com.qcwireless.smart.base.event.TodayDataSyncEvent;
import com.qcwireless.smart.base.event.UnbindDeviceEvent;
import com.qcwireless.smart.base.event.WatchFaceDownloadEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.base.utils.AndroidVersion;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.utils.time.Interval;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentHealthyBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.activity.SelectDeviceActivity;
import com.qcwireless.smart.ui.activity.ShowWebActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.bean.device.AlarmBean;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.bean.event.HealthItemRefreshEvent;
import com.qcwireless.smart.ui.base.bean.response.cs.SupportCsResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.ShowPageResp;
import com.qcwireless.smart.ui.base.ext.LiveDataExtKt;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.thread.ThreadManager;
import com.qcwireless.smart.ui.base.util.LocationUtils;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.base.view.MyRecycleView;
import com.qcwireless.smart.ui.device.connect.DeviceBindActivity;
import com.qcwireless.smart.ui.device.dfu.DeviceFirmwareUpdateActivity;
import com.qcwireless.smart.ui.device.dfu.WatchFileDismissActivity;
import com.qcwireless.smart.ui.device.more.SystemSettingActivity;
import com.qcwireless.smart.ui.device.vm.DeviceViewModel;
import com.qcwireless.smart.ui.friends.DeleteLoverActivity;
import com.qcwireless.smart.ui.friends.FriendRankingActivity;
import com.qcwireless.smart.ui.friends.LoverSpaceActivity;
import com.qcwireless.smart.ui.friends.bean.FriendsViewBean;
import com.qcwireless.smart.ui.friends.event.GSenserMessageEvent;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity;
import com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity;
import com.qcwireless.smart.ui.home.bp.BloodPressureActivity;
import com.qcwireless.smart.ui.home.drag.DragSelectActivity;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import com.qcwireless.smart.ui.home.ecg.EcgActivity;
import com.qcwireless.smart.ui.home.healthy.HealthyFragment;
import com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$3;
import com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter;
import com.qcwireless.smart.ui.home.healthy.bean.LastActivityItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBloodSugarItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastEcgItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastFriendItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastHeartItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMenstruationItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimV2Item;
import com.qcwireless.smart.ui.home.healthy.bean.LastPressureItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastSleepItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastSportItem;
import com.qcwireless.smart.ui.home.healthy.bean.MeasureBean;
import com.qcwireless.smart.ui.home.healthy.bean.RescueItem;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel;
import com.qcwireless.smart.ui.home.heart.HeartActivity;
import com.qcwireless.smart.ui.home.heart.HrvActivity;
import com.qcwireless.smart.ui.home.menstruation.MenstruationActivity;
import com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimDetailActivity;
import com.qcwireless.smart.ui.home.muslim.PrayDirectionActivity;
import com.qcwireless.smart.ui.home.muslim.bean.MuslimTimeCalcSuccessEvent;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshMuslimCardEvent;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshWorshipTimeEvent;
import com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt;
import com.qcwireless.smart.ui.home.pressure.RingPressureActivity;
import com.qcwireless.smart.ui.home.rescue.RescueDetailActivity;
import com.qcwireless.smart.ui.home.sleep.SleepActivity;
import com.qcwireless.smart.ui.home.sport.SportActivity;
import com.qcwireless.smart.ui.home.sport.SportGoActivity;
import com.qcwireless.smart.ui.home.sport.SportRunningActivity;
import com.qcwireless.smart.ui.home.step.StepActivity;
import com.qcwireless.smart.ui.home.temperature.TemperatureActivity;
import com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity;
import com.qcwireless.smart.ui.mine.about.AboutActivity;
import com.qcwireless.smart.ui.mine.chat.QcChatActivity;
import com.qcwireless.smart.ui.mine.chat.dialog.DialogPager;
import com.qcwireless.smart.ui.mine.chat.dialog.GuideDialogPager;
import com.qcwireless.smart.ui.mine.chat.dialog.OnDialogDismissListener;
import com.qcwireless.smart.ui.mine.goal.GoalSettingActivity;
import com.qcwireless.smart.ui.mine.login.LoginActivity;
import com.qcwireless.smart.ui.mine.question.FQuestionActivity;
import com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync;
import com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.squareup.moshi.JsonAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 ð\u00012\u00020\u0001:\u0012ñ\u0001ò\u0001ó\u0001ô\u0001õ\u0001ö\u0001÷\u0001ø\u0001ù\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u001d\u0010&\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010+J'\u00101\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001cH\u0002¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u001cH\u0002¢\u0006\u0004\b5\u0010 J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010\u0003J\u0017\u0010>\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020$2\u0006\u0010E\u001a\u00020BH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00042\u0006\u0010H\u001a\u00020$H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010\u0003J\u000f\u0010L\u001a\u00020\u0004H\u0002¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\u0004H\u0002¢\u0006\u0004\bM\u0010\u0003J-\u0010U\u001a\u0004\u0018\u00010T2\u0006\u0010O\u001a\u00020N2\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u0004¢\u0006\u0004\bW\u0010\u0003J\u001d\u0010Z\u001a\u00020\u00042\u0006\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020$¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010\u0003J\u000f\u0010]\u001a\u00020\u0004H\u0016¢\u0006\u0004\b]\u0010\u0003J\u0017\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020)H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0004H\u0016¢\u0006\u0004\ba\u0010\u0003J\u000f\u0010b\u001a\u00020\u0004H\u0016¢\u0006\u0004\bb\u0010\u0003J\r\u0010c\u001a\u00020\u0004¢\u0006\u0004\bc\u0010\u0003J\u0017\u0010f\u001a\u00020\u00042\u0006\u0010e\u001a\u00020dH\u0007¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\u00042\u0006\u0010i\u001a\u00020hH\u0007¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u0004¢\u0006\u0004\bl\u0010\u0003J\u000f\u0010m\u001a\u00020\u0004H\u0007¢\u0006\u0004\bm\u0010\u0003J\r\u0010n\u001a\u00020\u0004¢\u0006\u0004\bn\u0010\u0003J)\u0010s\u001a\u00020\u00042\u0006\u0010o\u001a\u00020\u001c2\u0006\u0010p\u001a\u00020\u001c2\b\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u0004H\u0016¢\u0006\u0004\bu\u0010\u0003J\r\u0010v\u001a\u00020\u0004¢\u0006\u0004\bv\u0010\u0003J\u0013\u0010x\u001a\b\u0012\u0004\u0012\u00020\u001c0w¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020\u0004¢\u0006\u0004\bz\u0010\u0003J\u0015\u0010|\u001a\u00020\u00042\u0006\u0010{\u001a\u00020\u001c¢\u0006\u0004\b|\u0010}R\u001f\u0010\u0083\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001a\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009d\u0001\u001a\u00030\u0098\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009a\u0001R\u001c\u0010¡\u0001\u001a\u00070\u009e\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001f\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u00070¥\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001e\u0010¬\u0001\u001a\u00070©\u0001R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\u00070\u00ad\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0019\u0010³\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0019\u0010¶\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¸\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010µ\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R!\u0010Á\u0001\u001a\u00030½\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¾\u0001\u0010\u0080\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Ã\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010²\u0001R\u0019\u0010Å\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010µ\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001a\u0010Í\u0001\u001a\u00030Ê\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R,\u0010Õ\u0001\u001a\u0005\u0018\u00010Î\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Ù\u0001\u001a\u00070Ö\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0018\u0010á\u0001\u001a\u00030Þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001a\u0010å\u0001\u001a\u00030â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u001c\u0010é\u0001\u001a\u0005\u0018\u00010æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u0019\u0010ë\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010µ\u0001R\u0019\u0010í\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010²\u0001R\u001a\u0010ï\u0001\u001a\u00030â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ä\u0001¨\u0006ú\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "observe", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$HealthUI;", "it", "homePageRefreshTodayData", "(Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$HealthUI;)V", "showPages", "startRotationAnimation", "stopRotationAnimation", "startSyncData", "calcPhoneDirection", "calculateWorshipTimeByLocationAndDate", "startCountDownTime", "", "latitude", "longitude", "locationCallback", "(DD)V", "getLocationByGoogle", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient", "requestNewLocationData", "(Lcom/google/android/gms/location/FusedLocationProviderClient;)V", "refreshMuslimCardSort", "", "countDownTime", "timeIndex", "startMuslimRemind", "(II)V", "tenSecondsRefresh", "healthyModule", "", "", "permissions", "showPermissionWarmingDialog", "(Ljava/util/List;)V", "showLocationWarningDialog", "", "checkPermission", "()Z", "showNotificationDialog", "isNotificationListenerEnabled", "step", "distance", "calorie", "deviceNotification", "(III)V", "type", "day", "queryTodayMenstruationAndShow", "Landroid/content/Context;", "context", "openNotificationSettings", "(Landroid/content/Context;)V", "showRingBatteryLowDialog", "showChinaOnlyDialog", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "getTotalItemsHeight", "(Landroidx/recyclerview/widget/RecyclerView;)I", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroid/graphics/Bitmap;", "takeScreenshot", "(Landroidx/core/widget/NestedScrollView;)Landroid/graphics/Bitmap;", "screenshot", "saveScreenshotToStorage", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "imagePath", "shareImage", "(Ljava/lang/String;)V", "showNeedLoginWhenFriendsRanking", "showNeedLoginWhenLoverZone", "closeDrawerLayout", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "showMuslimNotificationDialog", "content", "title", "showCmdRemindDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "onResume", "onStop", "hidden", "onHiddenChanged", "(Z)V", "onPause", "loadDataOnce", "syncHealthDataToFit", "Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshWorshipTimeEvent;", "event", "onModifyWorshipTime", "(Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshWorshipTimeEvent;)V", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "getMuslimLocation", "reqSystemLocation", "queryCurrentTimeHasRemind", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "sendPhoneStatus", "Lkotlinx/coroutines/flow/Flow;", "queryTodayStatus", "()Lkotlinx/coroutines/flow/Flow;", "checkAndShowAlarmRemindDialog", "heart", "saveOneTestHeartToDB", "(I)V", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;", "a", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/healthy/adapter/MultipleItemQuickAdapter;", "b", "Lcom/qcwireless/smart/ui/home/healthy/adapter/MultipleItemQuickAdapter;", "healthyAdapter", "Lcom/qcwireless/smart/databinding/FragmentHealthyBinding;", "c", "Lcom/qcwireless/smart/databinding/FragmentHealthyBinding;", "binding", "Landroidx/constraintlayout/widget/ConstraintLayout;", "d", "Landroidx/constraintlayout/widget/ConstraintLayout;", "noBinding", "Landroid/widget/Button;", "e", "Landroid/widget/Button;", "btnAdd", "Landroidx/constraintlayout/widget/Group;", "f", "Landroidx/constraintlayout/widget/Group;", "showPage", "Landroid/widget/ImageView;", "g", "Landroid/widget/ImageView;", "toShowPage", "h", "bleStatus", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyRunnable;", "i", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyRunnable;", "myRunnable", "j", "Ljava/util/List;", "warmingList", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$TenSecondsRefreshRunnable;", "k", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$TenSecondsRefreshRunnable;", "tenSecondsRefreshRunnable", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyDeviceNotifyListener;", "l", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyDeviceNotifyListener;", "deviceNotifyListener", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MySportDeviceNotifyListener;", "m", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MySportDeviceNotifyListener;", "mySportDeviceNotifyListener", "n", "Z", "sportRunning", "o", "I", "sportType", "p", "sportStatus", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "q", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "batteryDialog", "Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;", "r", "getDeviceViewModel", "()Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;", "deviceViewModel", "s", "muslimRefresh", "t", "muslimTemp", "Landroid/animation/ObjectAnimator;", "u", "Landroid/animation/ObjectAnimator;", "rotationAnimator", "Landroid/hardware/SensorManager;", "v", "Landroid/hardware/SensorManager;", "sensorManager", "Lcom/baidu/location/LocationClient;", "w", "Lcom/baidu/location/LocationClient;", "getMLocationClient", "()Lcom/baidu/location/LocationClient;", "setMLocationClient", "(Lcom/baidu/location/LocationClient;)V", "mLocationClient", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyLocationListener;", "x", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyLocationListener;", "mLocationListener", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MuslimSensorEventListener;", "y", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MuslimSensorEventListener;", "muslimSensorEventListener", "Landroid/os/Handler;", "z", "Landroid/os/Handler;", "handler", "", "A", "J", "lastShowMuslimNotificationTime", "Lcom/qcwireless/smart/base/utils/time/Interval;", "B", "Lcom/qcwireless/smart/base/utils/time/Interval;", "intervalMuslimRemind", "C", "lastMinute", "D", "currentHasMinuteReminded", "E", "lastShowBatteryLowDialogTime", "F", "Companion", "LocationPermissionCallback", "MuslimSensorEventListener", "MyDeviceNotifyListener", "MyLocationListener", "MyRunnable", "MySportDeviceNotifyListener", "ScanLocationPermissionCallback", "TenSecondsRefreshRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,3275:1\n54#2,3:3276\n54#2,3:3279\n99#3:3282\n99#3:3285\n33#4:3283\n85#4:3284\n33#4:3286\n85#4:3287\n29#5,9:3288\n38#5,2:3298\n86#5,38:3300\n40#5:3338\n29#5,9:3350\n38#5,2:3360\n86#5,38:3362\n40#5:3400\n29#5,9:3401\n38#5,2:3411\n86#5,38:3413\n40#5:3451\n29#5,9:3452\n38#5,2:3462\n86#5,38:3464\n40#5:3502\n29#5,9:3503\n38#5,2:3513\n86#5,38:3515\n40#5:3553\n29#5,9:3554\n38#5,2:3564\n86#5,38:3566\n40#5:3604\n29#5,9:3605\n38#5,2:3615\n86#5,38:3617\n40#5:3655\n29#5,9:3656\n38#5,2:3666\n86#5,38:3668\n40#5:3706\n29#5,9:3707\n38#5,2:3717\n86#5,38:3719\n40#5:3757\n29#5,9:3758\n38#5,2:3768\n86#5,38:3770\n40#5:3808\n29#5,9:3809\n38#5,2:3819\n86#5,38:3821\n40#5:3859\n29#5,9:3860\n38#5,2:3870\n86#5,38:3872\n40#5:3910\n29#5,9:3911\n38#5,2:3921\n86#5,38:3923\n40#5:3961\n29#5,9:3962\n38#5,2:3972\n86#5,38:3974\n40#5:4012\n29#5,9:4013\n38#5,2:4023\n86#5,38:4025\n40#5:4063\n29#5,9:4064\n38#5,2:4074\n86#5,38:4076\n40#5:4114\n29#5,9:4115\n38#5,2:4125\n86#5,38:4127\n40#5:4165\n29#5,9:4166\n38#5,2:4176\n86#5,38:4178\n40#5:4216\n29#5,9:4217\n38#5,2:4227\n86#5,38:4229\n40#5:4267\n29#5,9:4268\n38#5,2:4278\n86#5,38:4280\n40#5:4318\n29#5,9:4319\n38#5,2:4329\n86#5,38:4331\n40#5:4369\n29#5,9:4370\n38#5,2:4380\n86#5,38:4382\n40#5:4420\n29#5,9:4421\n38#5,2:4431\n86#5,38:4433\n40#5:4471\n29#5,9:4472\n38#5,2:4482\n86#5,38:4484\n40#5:4522\n29#5,9:4523\n38#5,2:4533\n86#5,38:4535\n40#5:4573\n29#5,9:4574\n38#5,2:4584\n86#5,38:4586\n40#5:4624\n29#5,9:4625\n38#5,2:4635\n86#5,38:4637\n40#5:4675\n29#5,9:4676\n38#5,2:4686\n86#5,38:4688\n40#5:4726\n29#5,9:4727\n38#5,2:4737\n86#5,38:4739\n40#5:4777\n29#5,9:4778\n38#5,2:4788\n86#5,38:4790\n40#5:4828\n29#5,9:4829\n38#5,2:4839\n86#5,38:4841\n40#5:4879\n29#5,9:4880\n38#5,2:4890\n86#5,38:4892\n40#5:4930\n1#6:3297\n1#6:3359\n1#6:3410\n1#6:3461\n1#6:3512\n1#6:3563\n1#6:3614\n1#6:3665\n1#6:3716\n1#6:3767\n1#6:3818\n1#6:3869\n1#6:3920\n1#6:3971\n1#6:4022\n1#6:4073\n1#6:4124\n1#6:4175\n1#6:4226\n1#6:4277\n1#6:4328\n1#6:4379\n1#6:4430\n1#6:4481\n1#6:4532\n1#6:4583\n1#6:4634\n1#6:4685\n1#6:4736\n1#6:4787\n1#6:4838\n1#6:4889\n1872#7,3:3339\n1872#7,3:3344\n1872#7,3:3347\n37#8,2:3342\n*S KotlinDebug\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment\n*L\n260#1:3276,3\n295#1:3279,3\n1606#1:3282\n1657#1:3285\n1606#1:3283\n1606#1:3284\n1657#1:3286\n1657#1:3287\n1748#1:3288,9\n1748#1:3298,2\n1748#1:3300,38\n1748#1:3338\n851#1:3350,9\n851#1:3360,2\n851#1:3362,38\n851#1:3400\n888#1:3401,9\n888#1:3411,2\n888#1:3413,38\n888#1:3451\n896#1:3452,9\n896#1:3462,2\n896#1:3464,38\n896#1:3502\n904#1:3503,9\n904#1:3513,2\n904#1:3515,38\n904#1:3553\n913#1:3554,9\n913#1:3564,2\n913#1:3566,38\n913#1:3604\n920#1:3605,9\n920#1:3615,2\n920#1:3617,38\n920#1:3655\n967#1:3656,9\n967#1:3666,2\n967#1:3668,38\n967#1:3706\n1015#1:3707,9\n1015#1:3717,2\n1015#1:3719,38\n1015#1:3757\n1020#1:3758,9\n1020#1:3768,2\n1020#1:3770,38\n1020#1:3808\n1058#1:3809,9\n1058#1:3819,2\n1058#1:3821,38\n1058#1:3859\n1060#1:3860,9\n1060#1:3870,2\n1060#1:3872,38\n1060#1:3910\n1232#1:3911,9\n1232#1:3921,2\n1232#1:3923,38\n1232#1:3961\n1236#1:3962,9\n1236#1:3972,2\n1236#1:3974,38\n1236#1:4012\n1240#1:4013,9\n1240#1:4023,2\n1240#1:4025,38\n1240#1:4063\n1244#1:4064,9\n1244#1:4074,2\n1244#1:4076,38\n1244#1:4114\n1249#1:4115,9\n1249#1:4125,2\n1249#1:4127,38\n1249#1:4165\n1253#1:4166,9\n1253#1:4176,2\n1253#1:4178,38\n1253#1:4216\n1257#1:4217,9\n1257#1:4227,2\n1257#1:4229,38\n1257#1:4267\n1261#1:4268,9\n1261#1:4278,2\n1261#1:4280,38\n1261#1:4318\n1265#1:4319,9\n1265#1:4329,2\n1265#1:4331,38\n1265#1:4369\n1269#1:4370,9\n1269#1:4380,2\n1269#1:4382,38\n1269#1:4420\n1280#1:4421,9\n1280#1:4431,2\n1280#1:4433,38\n1280#1:4471\n1304#1:4472,9\n1304#1:4482,2\n1304#1:4484,38\n1304#1:4522\n1319#1:4523,9\n1319#1:4533,2\n1319#1:4535,38\n1319#1:4573\n1323#1:4574,9\n1323#1:4584,2\n1323#1:4586,38\n1323#1:4624\n1327#1:4625,9\n1327#1:4635,2\n1327#1:4637,38\n1327#1:4675\n1331#1:4676,9\n1331#1:4686,2\n1331#1:4688,38\n1331#1:4726\n1336#1:4727,9\n1336#1:4737,2\n1336#1:4739,38\n1336#1:4777\n1338#1:4778,9\n1338#1:4788,2\n1338#1:4790,38\n1338#1:4828\n1362#1:4829,9\n1362#1:4839,2\n1362#1:4841,38\n1362#1:4879\n1364#1:4880,9\n1364#1:4890,2\n1364#1:4892,38\n1364#1:4930\n1748#1:3297\n851#1:3359\n888#1:3410\n896#1:3461\n904#1:3512\n913#1:3563\n920#1:3614\n967#1:3665\n1015#1:3716\n1020#1:3767\n1058#1:3818\n1060#1:3869\n1232#1:3920\n1236#1:3971\n1240#1:4022\n1244#1:4073\n1249#1:4124\n1253#1:4175\n1257#1:4226\n1261#1:4277\n1265#1:4328\n1269#1:4379\n1280#1:4430\n1304#1:4481\n1319#1:4532\n1323#1:4583\n1327#1:4634\n1331#1:4685\n1336#1:4736\n1338#1:4787\n1362#1:4838\n1364#1:4889\n1991#1:3339,3\n2632#1:3344,3\n344#1:3347,3\n2577#1:3342,2\n*E\n"})
public final class HealthyFragment extends BaseFragment {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public long lastShowMuslimNotificationTime;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Interval intervalMuslimRemind;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int lastMinute;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean currentHasMinuteReminded;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public long lastShowBatteryLowDialogTime;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public MultipleItemQuickAdapter healthyAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FragmentHealthyBinding binding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ConstraintLayout noBinding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Button btnAdd;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Group showPage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ImageView toShowPage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ImageView bleStatus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MyRunnable myRunnable;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List warmingList;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TenSecondsRefreshRunnable tenSecondsRefreshRunnable;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public MyDeviceNotifyListener deviceNotifyListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final MySportDeviceNotifyListener mySportDeviceNotifyListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean sportRunning;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int sportType;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int sportStatus;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public CenterDialog batteryDialog;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy deviceViewModel;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean muslimRefresh;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int muslimTemp;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ObjectAnimator rotationAnimator;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public SensorManager sensorManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public LocationClient mLocationClient;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final MyLocationListener mLocationListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public MuslimSensorEventListener muslimSensorEventListener;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HealthyFragment newInstance() {
            return new HealthyFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$LocationPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class LocationPermissionCallback implements OnPermissionCallback {
        public LocationPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                XXPermissions.startPermissionActivity(HealthyFragment.this.getActivity(), permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MuslimSensorEventListener;", "Landroid/hardware/SensorEventListener;", "Ljava/lang/ref/WeakReference;", "Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;", "fragment", "<init>", "(Ljava/lang/ref/WeakReference;)V", "", "hasBetterSensor", "()Z", "", "rotationVector", "", "processRotationVector", "([F)V", "gravity", "processAccelerometer", "processOrientation", "()V", "", "normalizedAzimuth", "updateUIWithDirection", "(F)V", "Landroid/hardware/SensorEvent;", "event", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "a", "Ljava/lang/ref/WeakReference;", "getFragment", "()Ljava/lang/ref/WeakReference;", "b", "[F", "rotationMatrix", "c", "orientationAngles", "", "d", "J", "lastUpdateAngelTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHealthyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment$MuslimSensorEventListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3275:1\n1872#2,3:3276\n*S KotlinDebug\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment$MuslimSensorEventListener\n*L\n1886#1:3276,3\n*E\n"})
    public static final class MuslimSensorEventListener implements SensorEventListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final WeakReference fragment;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final float[] rotationMatrix;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final float[] orientationAngles;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public long lastUpdateAngelTime;

        public MuslimSensorEventListener(@NotNull WeakReference<HealthyFragment> fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.fragment = fragment;
            this.rotationMatrix = new float[9];
            this.orientationAngles = new float[3];
        }

        private final boolean hasBetterSensor() {
            HealthyFragment healthyFragment = (HealthyFragment) this.fragment.get();
            if (healthyFragment == null) {
                return false;
            }
            SensorManager sensorManager = healthyFragment.sensorManager;
            if (sensorManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                sensorManager = null;
            }
            return (sensorManager.getDefaultSensor(11) == null && sensorManager.getDefaultSensor(15) == null) ? false : true;
        }

        private final void processAccelerometer(float[] gravity) {
            float f = 360;
            float degrees = (((float) Math.toDegrees((float) Math.atan2(-gravity[1], -gravity[0]))) + f) % f;
            if (System.currentTimeMillis() - this.lastUpdateAngelTime >= 1000) {
                this.lastUpdateAngelTime = System.currentTimeMillis();
                updateUIWithDirection(degrees);
            }
        }

        private final void processOrientation() {
            SensorManager.getOrientation(this.rotationMatrix, this.orientationAngles);
            float f = 360;
            float degrees = (((float) Math.toDegrees(this.orientationAngles[0])) + f) % f;
            if (System.currentTimeMillis() - this.lastUpdateAngelTime >= 100) {
                this.lastUpdateAngelTime = System.currentTimeMillis();
                updateUIWithDirection(degrees);
            }
        }

        private final void processRotationVector(float[] rotationVector) {
            SensorManager.getRotationMatrixFromVector(this.rotationMatrix, rotationVector);
            processOrientation();
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void updateUIWithDirection(float r10) {
            /*
                r9 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "手机方位角："
                r0.append(r1)
                r0.append(r10)
                java.lang.String r0 = r0.toString()
                com.elvishew.xlog.XLog.i(r0)
                java.lang.ref.WeakReference r0 = r9.fragment
                java.lang.Object r0 = r0.get()
                com.qcwireless.smart.ui.home.healthy.HealthyFragment r0 = (com.qcwireless.smart.ui.home.healthy.HealthyFragment) r0
                r1 = 0
                if (r0 == 0) goto L2e
                android.hardware.SensorManager r0 = com.qcwireless.smart.ui.home.healthy.HealthyFragment.access$getSensorManager$p(r0)
                if (r0 != 0) goto L2b
                java.lang.String r0 = "sensorManager"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = r1
            L2b:
                r0.unregisterListener(r9)
            L2e:
                com.qcwireless.smart.base.pref.UserConfig$Companion r0 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                com.qcwireless.smart.base.pref.UserConfig r2 = r0.getInstance()
                r2.setLastPhoneAngle(r10)
                com.qcwireless.smart.base.pref.UserConfig r0 = r0.getInstance()
                r0.save()
                java.lang.ref.WeakReference r0 = r9.fragment
                java.lang.Object r0 = r0.get()
                com.qcwireless.smart.ui.home.healthy.HealthyFragment r0 = (com.qcwireless.smart.ui.home.healthy.HealthyFragment) r0
                java.lang.String r2 = "healthyAdapter"
                r3 = -1
                if (r0 == 0) goto L80
                com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter r0 = com.qcwireless.smart.ui.home.healthy.HealthyFragment.access$getHealthyAdapter$p(r0)
                if (r0 != 0) goto L55
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L55:
                java.util.List r0 = r0.getData()
                if (r0 == 0) goto L80
                java.util.Iterator r0 = r0.iterator()
                r4 = 0
                r5 = r3
            L61:
                boolean r6 = r0.hasNext()
                if (r6 == 0) goto L81
                java.lang.Object r6 = r0.next()
                int r7 = r4 + 1
                if (r4 >= 0) goto L72
                kotlin.collections.CollectionsKt.throwIndexOverflow()
            L72:
                com.chad.library.adapter.base.entity.MultiItemEntity r6 = (com.chad.library.adapter.base.entity.MultiItemEntity) r6
                boolean r8 = r6 instanceof com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem
                if (r8 == 0) goto L7e
                com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem r6 = (com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem) r6
                r6.setNormalizedAzimuth(r10)
                r5 = r4
            L7e:
                r4 = r7
                goto L61
            L80:
                r5 = r3
            L81:
                if (r5 == r3) goto L9f
                java.lang.ref.WeakReference r10 = r9.fragment
                java.lang.Object r10 = r10.get()
                com.qcwireless.smart.ui.home.healthy.HealthyFragment r10 = (com.qcwireless.smart.ui.home.healthy.HealthyFragment) r10
                if (r10 == 0) goto L9f
                com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter r10 = com.qcwireless.smart.ui.home.healthy.HealthyFragment.access$getHealthyAdapter$p(r10)
                if (r10 != 0) goto L97
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                goto L98
            L97:
                r1 = r10
            L98:
                int r5 = r5 + 1
                java.lang.String r10 = "muslimAngle"
                r1.notifyItemChanged(r5, r10)
            L9f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.healthy.HealthyFragment.MuslimSensorEventListener.updateUIWithDirection(float):void");
        }

        @NotNull
        public final WeakReference<HealthyFragment> getFragment() {
            return this.fragment;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(@Nullable SensorEvent event) {
            if (event == null || ((HealthyFragment) this.fragment.get()) == null) {
                return;
            }
            int type = event.sensor.getType();
            if (type == 1) {
                if (hasBetterSensor()) {
                    return;
                }
                float[] values = event.values;
                Intrinsics.checkNotNullExpressionValue(values, "values");
                processAccelerometer(values);
                return;
            }
            if (type == 11 || type == 15) {
                float[] values2 = event.values;
                Intrinsics.checkNotNullExpressionValue(values2, "values");
                processRotationVector(values2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener extends DeviceNotifyListener {
        public MyDeviceNotifyListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onDataResponse$lambda$0(HealthyFragment this$0, BatteryRsp batteryRsp) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setBattery(String.valueOf(batteryRsp.getBatteryValue()));
            companion.getInstance().save();
            if (batteryRsp.getBatteryValue() > 19) {
                companion.getInstance().setBatteryLow(false);
                NotificationUtils.c = false;
                companion.getInstance().save();
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1(this$0, null), 3, null);
            }
            EventBus.getDefault().post(new FirmUpdateEvent());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onDataResponse$lambda$1(MyDeviceNotifyListener this$0, final TargetSettingRsp targetSettingRsp) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            XLog.i(targetSettingRsp);
            if (targetSettingRsp.getAction() == 1) {
                ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HealthyFragment.MyDeviceNotifyListener myDeviceNotifyListener) {
                        invoke2(myDeviceNotifyListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HealthyFragment.MyDeviceNotifyListener ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        if (targetSettingRsp.getStep() > 0) {
                            UserProfileRepository.INSTANCE.getGetInstance().insertTarget(new TargetEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), targetSettingRsp.getStep(), targetSettingRsp.getCalorie() / 1000.0f, targetSettingRsp.getDistance() / 1000.0f, 3.0f, 8.0f, 1320, 540, 660));
                            EventBus.getDefault().post(new DeviceNotifyTypeEvent(16));
                        }
                    }
                });
            }
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0) {
                SyncStatus.Companion companion = SyncStatus.INSTANCE;
                if (!companion.getGetInstance().getSync() && !companion.getGetInstance().getSyncSportPlus()) {
                    QCApplication.Companion companion2 = QCApplication.INSTANCE;
                    if (companion2.getGetInstance().getUpdating() != 1 && companion2.getGetInstance().getUpdating() != 2 && companion2.getGetInstance().getUpdating() != 3) {
                        XLog.i("设备触发刷新，数据类型:" + resultEntity.getDataType());
                        BleOperateManager.getInstance().removeOthersListener();
                        int dataType = resultEntity.getDataType();
                        if (dataType == 1) {
                            HealthyFragment.this.getViewModel().syncTodayHeartSingleData();
                            return;
                        }
                        if (dataType == 2) {
                            HealthyFragment.this.getViewModel().syncBpSingle();
                            return;
                        }
                        if (dataType == 3) {
                            HealthyFragment.this.getViewModel().syncTodaySpo2Single(0);
                            return;
                        }
                        if (dataType == 4) {
                            HealthyFragment.this.getViewModel().syncTodayStepDetailSingle();
                            return;
                        }
                        if (dataType == 5) {
                            HealthyFragment.this.getViewModel().syncTodayTemperatureSingle();
                            return;
                        }
                        if (dataType == 7) {
                            HealthyFragment.this.sportRunning = false;
                            HealthyFragment.this.sportType = 0;
                            HealthyFragment.this.sportStatus = 0;
                            HealthyFragment.this.getViewModel().syncTodaySportPlusDetailSingle();
                            return;
                        }
                        if (dataType != 9) {
                            if (dataType == 37) {
                                final int iBytes2Int = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[1], resultEntity.getLoadData()[2], resultEntity.getLoadData()[3], resultEntity.getLoadData()[4]});
                                XLog.i(Integer.valueOf(iBytes2Int));
                                EventBus.getDefault().post(new RingGameDataEvent());
                                EventBus.getDefault().post(new MuslimDataEvent(iBytes2Int, false));
                                final HealthyFragment healthyFragment = HealthyFragment.this;
                                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(HealthyFragment.MyDeviceNotifyListener myDeviceNotifyListener) {
                                        invoke2(myDeviceNotifyListener);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull HealthyFragment.MyDeviceNotifyListener ktxRunOnBgSingle) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                                        MuslimRepository.INSTANCE.getGetInstance().saveMuslimTotal(iBytes2Int);
                                        healthyFragment.muslimTemp++;
                                        final HealthyFragment healthyFragment2 = healthyFragment;
                                        final int i = iBytes2Int;
                                        ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<HealthyFragment.MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$3.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(HealthyFragment.MyDeviceNotifyListener myDeviceNotifyListener) {
                                                invoke2(myDeviceNotifyListener);
                                                return Unit.a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(@NotNull HealthyFragment.MyDeviceNotifyListener ktxRunOnUi) {
                                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                                try {
                                                    if (healthyFragment2.muslimRefresh && healthyFragment2.muslimTemp <= 10) {
                                                        return;
                                                    }
                                                    healthyFragment2.muslimRefresh = true;
                                                    healthyFragment2.muslimTemp = 0;
                                                    HealthyViewModel viewModel = healthyFragment2.getViewModel();
                                                    final HealthyFragment healthyFragment3 = healthyFragment2;
                                                    final int i2 = i;
                                                    viewModel.syncMuslimTodayOnly(new BaseDeviceResult<MuslimRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.MyDeviceNotifyListener.onDataResponse.3.1.1
                                                        @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                                                        public void result(int errorCode, @NotNull MuslimRsp t) {
                                                            Intrinsics.checkNotNullParameter(t, "t");
                                                            final HealthyFragment healthyFragment4 = healthyFragment3;
                                                            final int i3 = i2;
                                                            ThreadExtKt.ktxRunOnUi(this, new Function1<C02381, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$3$1$1$result$1
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(1);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(HealthyFragment$MyDeviceNotifyListener$onDataResponse$3.AnonymousClass1.C02381 c02381) {
                                                                    invoke2(c02381);
                                                                    return Unit.a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2(@NotNull HealthyFragment$MyDeviceNotifyListener$onDataResponse$3.AnonymousClass1.C02381 ktxRunOnUi2) {
                                                                    Intrinsics.checkNotNullParameter(ktxRunOnUi2, "$this$ktxRunOnUi");
                                                                    MultipleItemQuickAdapter multipleItemQuickAdapter = healthyFragment4.healthyAdapter;
                                                                    if (multipleItemQuickAdapter == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                                                                        multipleItemQuickAdapter = null;
                                                                    }
                                                                    multipleItemQuickAdapter.updateMuslimCount(i3, true);
                                                                    EventBus.getDefault().post(new MuslimPraiseCountRefreshEvent(i3, false));
                                                                }
                                                            });
                                                        }
                                                    });
                                                    if (i > 1) {
                                                        healthyFragment2.healthyModule();
                                                        EventBus.getDefault().post(new MuslimPraiseCountRefreshEvent(i, true));
                                                    }
                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        });
                                    }
                                });
                                final HealthyFragment healthyFragment2 = HealthyFragment.this;
                                ThreadExtKt.ktxRunOnUi(this, new Function1<MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$4
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(HealthyFragment.MyDeviceNotifyListener myDeviceNotifyListener) {
                                        invoke2(myDeviceNotifyListener);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull HealthyFragment.MyDeviceNotifyListener ktxRunOnUi) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        try {
                                            int i = iBytes2Int;
                                            UserConfig.Companion companion3 = UserConfig.INSTANCE;
                                            if (i < companion3.getInstance().getMuslimCustomTarget()) {
                                                XLog.i("----notification11");
                                            } else if (!Intrinsics.areEqual(companion3.getInstance().getMuslimNotification(), new DateUtil().getY_M_D())) {
                                                UserConfig companion4 = companion3.getInstance();
                                                String y_m_d = new DateUtil().getY_M_D();
                                                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                                                companion4.setMuslimNotification(y_m_d);
                                                companion3.getInstance().save();
                                                XLog.i("----notification");
                                                new NotificationUtils(healthyFragment2.getContext()).initMuslinNotification();
                                            }
                                            MultipleItemQuickAdapter multipleItemQuickAdapter = healthyFragment2.healthyAdapter;
                                            if (multipleItemQuickAdapter == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                                                multipleItemQuickAdapter = null;
                                            }
                                            multipleItemQuickAdapter.updateMuslimCount(iBytes2Int, true);
                                            EventBus.getDefault().post(new MuslimPraiseCountRefreshEvent(iBytes2Int, false));
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                });
                                return;
                            }
                            if (dataType == 39) {
                                HealthyFragment.this.getViewModel().syncTodayTemperatureSingle();
                                return;
                            }
                            if (dataType == 41) {
                                EventBus.getDefault().post(new RingGameDataEvent());
                                return;
                            }
                            if (dataType == 43) {
                                HealthyFragment.this.getViewModel().syncTodayHrvSingle();
                                return;
                            }
                            if (dataType == 44) {
                                HealthyFragment.this.getViewModel().syncTodayPressureSingle();
                                return;
                            }
                            if (dataType == 62) {
                                EventBus.getDefault().post(new GSenserMessageEvent(""));
                                HealthyFragment.this.sendPhoneStatus();
                                QCApplication getInstance = companion2.getGetInstance();
                                getInstance.setStillTime(getInstance.getStillTime() + 1);
                                return;
                            }
                            if (dataType == 63) {
                                int iByteToInt = ByteUtil.byteToInt(resultEntity.getLoadData()[1]);
                                EventBus.getDefault().post(new EcgConnectEvent(iByteToInt));
                                XLog.i("设备上报ecg：" + iByteToInt);
                                return;
                            }
                            switch (dataType) {
                                case 11:
                                    break;
                                case 12:
                                    try {
                                        CommandHandle commandHandle = CommandHandle.getInstance();
                                        SimpleKeyReq simpleKeyReq = new SimpleKeyReq((byte) 3);
                                        final HealthyFragment healthyFragment3 = HealthyFragment.this;
                                        commandHandle.executeReqCmd(simpleKeyReq, new ICommandResponse() { // from class: com.realsil.sdk.bbpro.n6.j0
                                            @Override // com.oudmon.ble.base.communication.ICommandResponse
                                            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                                                HealthyFragment.MyDeviceNotifyListener.onDataResponse$lambda$0(healthyFragment3, (BatteryRsp) baseRspCmd);
                                            }
                                        });
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        return;
                                    }
                                    break;
                                case 13:
                                    HealthyFragment.this.getViewModel().syncTodayBloodSugar(0);
                                    break;
                                default:
                                    switch (dataType) {
                                        case 16:
                                            CommandHandle.getInstance().executeReqCmd(TargetSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.n6.k0
                                                @Override // com.oudmon.ble.base.communication.ICommandResponse
                                                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                                                    HealthyFragment.MyDeviceNotifyListener.onDataResponse$lambda$1(this.a, (TargetSettingRsp) baseRspCmd);
                                                }
                                            });
                                            break;
                                        case 17:
                                            XLog.i(ByteUtil.bytesToString(resultEntity.getLoadData()));
                                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new HealthyFragment$MyDeviceNotifyListener$onDataResponse$5(BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[2]}), null), 3, null);
                                            break;
                                        case 18:
                                            XLog.i(ByteUtil.bytesToString(resultEntity.getLoadData()));
                                            HealthyFragment.this.deviceNotification(BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[1], resultEntity.getLoadData()[2], resultEntity.getLoadData()[3]}), BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[7], resultEntity.getLoadData()[8], resultEntity.getLoadData()[9]}), BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[4], resultEntity.getLoadData()[5], resultEntity.getLoadData()[6]}));
                                            break;
                                        default:
                                            switch (dataType) {
                                                case 48:
                                                    UserConfig.Companion companion3 = UserConfig.INSTANCE;
                                                    XLog.d("情侣双击按键事件:" + companion3.getInstance().getLoverRemindOpen());
                                                    if (companion3.getInstance().getLoverRemindOpen() && companion3.getInstance().isLogin()) {
                                                        HealthyFragment.this.getViewModel().getLoverSpaceInfo();
                                                        break;
                                                    }
                                                    break;
                                                case 49:
                                                    XLog.i("当前心率值：" + String.valueOf(ByteUtil.byteToInt(resultEntity.getLoadData()[1])));
                                                    String string = HealthyFragment.this.getString(R.string.qc_muslim_54, String.valueOf(ByteUtil.byteToInt(resultEntity.getLoadData()[1])));
                                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                    HealthyFragment healthyFragment4 = HealthyFragment.this;
                                                    String string2 = healthyFragment4.getString(R.string.qc_muslim_55);
                                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                                    healthyFragment4.showCmdRemindDialog(string, string2);
                                                    break;
                                                case 50:
                                                    HealthyFragment healthyFragment5 = HealthyFragment.this;
                                                    String string3 = healthyFragment5.getString(R.string.qc_muslim_56);
                                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                                    String string4 = HealthyFragment.this.getString(R.string.qc_text_51);
                                                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                                    healthyFragment5.showCmdRemindDialog(string3, string4);
                                                    break;
                                                case 51:
                                                    HealthyFragment healthyFragment6 = HealthyFragment.this;
                                                    String string5 = healthyFragment6.getString(R.string.qc_muslim_57);
                                                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                                    String string6 = HealthyFragment.this.getString(R.string.qc_text_50);
                                                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                                    healthyFragment6.showCmdRemindDialog(string5, string6);
                                                    break;
                                                case 52:
                                                    HealthyFragment.this.checkAndShowAlarmRemindDialog();
                                                    break;
                                                default:
                                                    switch (dataType) {
                                                        case 55:
                                                            int iByteToInt2 = ByteUtil.byteToInt(resultEntity.getLoadData()[1]);
                                                            if (!(ActivityHelper.a.topActivity() instanceof HeartActivity)) {
                                                                HealthyFragment.this.saveOneTestHeartToDB(iByteToInt2);
                                                            } else {
                                                                EventBus.getDefault().post(new DeviceHeartChangeEvent(iByteToInt2));
                                                            }
                                                            break;
                                                        case 56:
                                                            int iBytesToInt = ByteUtil.bytesToInt(new byte[]{resultEntity.getLoadData()[2], resultEntity.getLoadData()[3]});
                                                            EventBus.getDefault().post(new DeviceCustomerPraiseCountEvent(iBytesToInt));
                                                            XLog.i("设备赞念：" + iBytesToInt);
                                                            break;
                                                        case 57:
                                                            HealthyFragment.this.queryTodayMenstruationAndShow(ByteUtil.byteToInt(resultEntity.getLoadData()[1]), ByteUtil.byteToInt(resultEntity.getLoadData()[2]));
                                                            break;
                                                        case 58:
                                                            int iByteToInt3 = ByteUtil.byteToInt(resultEntity.getLoadData()[1]);
                                                            if (iByteToInt3 == 1) {
                                                                HealthyFragment healthyFragment7 = HealthyFragment.this;
                                                                String string7 = healthyFragment7.getString(R.string.qc_text_9006);
                                                                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                                                healthyFragment7.showCmdRemindDialog(string7, "");
                                                                break;
                                                            } else if (iByteToInt3 == 2) {
                                                                HealthyFragment healthyFragment8 = HealthyFragment.this;
                                                                String string8 = healthyFragment8.getString(R.string.qc_text_9007);
                                                                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                                                healthyFragment8.showCmdRemindDialog(string8, "");
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }
                        EventBus.getDefault().post(new DeviceToAppSyncEvent(resultEntity.getDataType()));
                        return;
                    }
                }
                XLog.i("正在数据同步或者固件升级...");
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyLocationListener;", "Lcom/baidu/location/BDAbstractLocationListener;", "(Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;)V", "onReceiveLocation", "", "location", "Lcom/baidu/location/BDLocation;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyLocationListener extends BDAbstractLocationListener {
        public MyLocationListener() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(@Nullable BDLocation location) {
            if (location == null) {
                HealthyFragment.this.getLocationByGoogle();
                return;
            }
            location.getLocType();
            if (location.getLatitude() == Double.MIN_VALUE) {
                HealthyFragment.this.getLocationByGoogle();
            } else {
                HealthyFragment.this.locationCallback(location.getLatitude(), location.getLongitude());
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setLastPrayLocation(location.getLatitude() + "," + location.getLongitude());
                companion.getInstance().save();
            }
            XLog.e("baidu location:" + location.getLocType() + location.getLatitude() + "---" + location.getLongitude() + "---" + location.getCity());
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SyncStatus.INSTANCE.getGetInstance().setSync(false);
            FragmentHealthyBinding fragmentHealthyBinding = HealthyFragment.this.binding;
            FragmentHealthyBinding fragmentHealthyBinding2 = null;
            if (fragmentHealthyBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentHealthyBinding = null;
            }
            if (fragmentHealthyBinding.i.isRefreshing()) {
                FragmentHealthyBinding fragmentHealthyBinding3 = HealthyFragment.this.binding;
                if (fragmentHealthyBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentHealthyBinding2 = fragmentHealthyBinding3;
                }
                fragmentHealthyBinding2.i.finishRefresh();
            }
            HealthyFragment.this.stopRotationAnimation();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            if (companion.getInstance().getFmVersion().length() > 0) {
                HealthyFragment.this.getDeviceViewModel().checkOta();
            }
            if (companion.getInstance().getNotificationGoTo()) {
                return;
            }
            Object systemService = HealthyFragment.this.getActivity().getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            if (((NotificationManager) systemService).areNotificationsEnabled()) {
                return;
            }
            HealthyFragment healthyFragment = HealthyFragment.this;
            healthyFragment.openNotificationSettings(healthyFragment.getActivity());
            companion.getInstance().setNotificationGoTo(true);
            companion.getInstance().save();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$MySportDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceSportNotifyListener;", "(Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MySportDeviceNotifyListener extends DeviceSportNotifyListener {
        public MySportDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceSportNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            super.onDataResponse(resultEntity);
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0) {
                HealthyFragment.this.sportRunning = true;
                HealthyFragment.this.sportType = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[0]});
                HealthyFragment.this.sportStatus = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[1]});
                XLog.i(Integer.valueOf(HealthyFragment.this.sportType));
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$ScanLocationPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHealthyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment$ScanLocationPermissionCallback\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3275:1\n29#2,9:3276\n38#2,2:3286\n86#2,38:3288\n40#2:3326\n29#2,9:3327\n38#2,2:3337\n86#2,38:3339\n40#2:3377\n1#3:3285\n1#3:3336\n*S KotlinDebug\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment$ScanLocationPermissionCallback\n*L\n2468#1:3276,9\n2468#1:3286,2\n2468#1:3288,38\n2468#1:3326\n2470#1:3327,9\n2470#1:3337,2\n2470#1:3339,38\n2470#1:3377\n2468#1:3285\n2470#1:3336\n*E\n"})
    public final class ScanLocationPermissionCallback implements OnPermissionCallback {
        public ScanLocationPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            XLog.i(permissions);
            XLog.i(Boolean.valueOf(never));
            if (never) {
                try {
                    HealthyFragment.this.showPermissionWarmingDialog(permissions);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            QCApplication.Companion companion = QCApplication.INSTANCE;
            companion.getGetInstance().getLocationOnce(companion.getApplication());
            if (UserConfig.INSTANCE.getInstance().getIsCombineScanDevice()) {
                HealthyFragment healthyFragment = HealthyFragment.this;
                FragmentActivity activity = healthyFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) DeviceBindActivity.class);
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
                    healthyFragment.startActivity(intent);
                }
            } else {
                HealthyFragment healthyFragment2 = HealthyFragment.this;
                FragmentActivity activity2 = healthyFragment2.getActivity();
                if (activity2 != null) {
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent2 = new Intent(activity2, (Class<?>) SelectDeviceActivity.class);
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
                    healthyFragment2.startActivity(intent2);
                }
            }
            XLog.i(permissions);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment$TenSecondsRefreshRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/healthy/HealthyFragment;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TenSecondsRefreshRunnable implements Runnable {
        public TenSecondsRefreshRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HealthyFragment.this.isVisible() && BleOperateManager.getInstance().isConnected()) {
                XLog.i("---10秒同步--");
            }
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$checkAndShowAlarmRemindDialog$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$checkAndShowAlarmRemindDialog$1", f = "HealthyFragment.kt", i = {0}, l = {3079, 3080}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C08941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C08941(Continuation<? super C08941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08941 c08941 = HealthyFragment.this.new C08941(continuation);
            c08941.L$0 = obj;
            return c08941;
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
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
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
            final HealthyFragment healthyFragment = HealthyFragment.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.checkAndShowAlarmRemindDialog.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        final DateUtil dateUtil = new DateUtil();
                        int hour = (dateUtil.getHour() * 60) + dateUtil.getMinute();
                        List<AlarmBean> alarmList = deviceSetting.getAlarmList();
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final HealthyFragment healthyFragment2 = healthyFragment;
                        for (final AlarmBean alarmBean : alarmList) {
                            if (alarmBean.getTime() == hour) {
                                ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$checkAndShowAlarmRemindDialog$1$1$1$1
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
                                        String y_m_d_h_m = dateUtil.getY_M_D_H_M();
                                        Intrinsics.checkNotNullExpressionValue(y_m_d_h_m, "getY_M_D_H_M(...)");
                                        String str = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) y_m_d_h_m, new String[]{" "}, false, 0, 6, (Object) null), 1);
                                        if (str == null) {
                                            str = "";
                                        }
                                        String str2 = str + " " + alarmBean.getTitle();
                                        XLog.i("闹钟提醒：" + str2);
                                        HealthyFragment healthyFragment3 = healthyFragment2;
                                        String string = healthyFragment3.getString(R.string.qc_muslim_81);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        healthyFragment3.showCmdRemindDialog(str2, string);
                                    }
                                });
                            }
                        }
                    }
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
            return ((C08941) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$healthyModule$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$healthyModule$1", f = "HealthyFragment.kt", i = {0}, l = {2277, 2278}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C08961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddressNoClear;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HealthyFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08961(String str, HealthyFragment healthyFragment, Continuation<? super C08961> continuation) {
            super(2, continuation);
            this.$deviceAddressNoClear = str;
            this.this$0 = healthyFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08961 c08961 = new C08961(this.$deviceAddressNoClear, this.this$0, continuation);
            c08961.L$0 = obj;
            return c08961;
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
                DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
                String str = this.$deviceAddressNoClear;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = getInstance.getDeviceSupport(str, this);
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
            final HealthyFragment healthyFragment = this.this$0;
            final String str2 = this.$deviceAddressNoClear;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.healthyModule.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Map<Integer, ItemEntity>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable final Map<Integer, ItemEntity> map, @NotNull Continuation<? super Unit> continuation) {
                    CoroutineScope coroutineScope2 = coroutineScope;
                    final HealthyFragment healthyFragment2 = healthyFragment;
                    final String str3 = str2;
                    ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.healthyModule.1.1.1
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
                            healthyFragment2.getViewModel().getItemList().clear();
                            String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
                            boolean z = deviceAddress.length() > 0 && Intrinsics.areEqual(deviceAddress, str3);
                            Map<Integer, ItemEntity> map2 = map;
                            if (map2 == null || map2.isEmpty()) {
                                HealthyViewModel viewModel = healthyFragment2.getViewModel();
                                viewModel.getItemList().clear();
                                viewModel.getItemList().add(new LastActivityItem());
                                viewModel.getItemList().add(new LastSleepItem());
                                viewModel.getItemList().add(new LastHeartItem());
                                viewModel.getItemList().add(new LastSportItem());
                            } else {
                                Map<Integer, ItemEntity> map3 = map;
                                HealthyFragment healthyFragment3 = healthyFragment2;
                                for (Map.Entry<Integer, ItemEntity> entry : map3.entrySet()) {
                                    if (entry.getValue().isChecked()) {
                                        switch (entry.getValue().getModelType()) {
                                            case -1:
                                                healthyFragment3.getViewModel().getItemList().add(new LastActivityItem());
                                                break;
                                            case 1:
                                                healthyFragment3.getViewModel().getItemList().add(new LastSleepItem());
                                                break;
                                            case 2:
                                                healthyFragment3.getViewModel().getItemList().add(new LastHeartItem());
                                                break;
                                            case 3:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastHrvItem());
                                                }
                                                break;
                                            case 4:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastBloodOxygenItem());
                                                }
                                                break;
                                            case 5:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastPressureItem());
                                                }
                                                break;
                                            case 6:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastBloodPressureItem());
                                                }
                                                break;
                                            case 8:
                                                healthyFragment3.getViewModel().getItemList().add(new LastSportItem());
                                                break;
                                            case 11:
                                                if (entry.getValue().getShowOrNot()) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastMenstruationItem());
                                                }
                                                break;
                                            case 12:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastBloodSugarItem());
                                                }
                                                break;
                                            case 13:
                                                if (z && !UserConfig.INSTANCE.getInstance().getNoSingleTemperature()) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastBodyTemperatureItem());
                                                }
                                                break;
                                            case 14:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastMuslimItem());
                                                }
                                                break;
                                            case 15:
                                                healthyFragment3.getViewModel().getItemList().add(new LastEcgItem());
                                                break;
                                            case 16:
                                                if (z && LanguageUtil.isSimplifiedChinese()) {
                                                    healthyFragment3.getViewModel().getItemList().add(new RescueItem());
                                                }
                                                break;
                                            case 17:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastLoverSpaceItem());
                                                }
                                                break;
                                            case 18:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastQiblaDirectionItem());
                                                }
                                                break;
                                            case 19:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastFriendItem());
                                                }
                                                break;
                                            case 20:
                                                if (z) {
                                                    healthyFragment3.getViewModel().getItemList().add(new LastMuslimV2Item());
                                                }
                                                break;
                                        }
                                    }
                                }
                            }
                            MultipleItemQuickAdapter multipleItemQuickAdapter = healthyFragment2.healthyAdapter;
                            if (multipleItemQuickAdapter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                                multipleItemQuickAdapter = null;
                            }
                            multipleItemQuickAdapter.notifyDataSetChanged();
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
            return ((C08961) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$onMessageEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$onMessageEvent$1", f = "HealthyFragment.kt", i = {0}, l = {1542, 1543}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C08971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C08971(Continuation<? super C08971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08971 c08971 = HealthyFragment.this.new C08971(continuation);
            c08971.L$0 = obj;
            return c08971;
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
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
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
            final HealthyFragment healthyFragment = HealthyFragment.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.onMessageEvent.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null && deviceSetting.getBatteryWarming() && !UserConfig.INSTANCE.getInstance().getBatteryLow()) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final HealthyFragment healthyFragment2 = healthyFragment;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.onMessageEvent.1.1.1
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
                                if (BleOperateManager.getInstance().isConnected()) {
                                    healthyFragment2.showRingBatteryLowDialog();
                                }
                            }
                        });
                    }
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
            return ((C08971) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$onResume$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$onResume$1", f = "HealthyFragment.kt", i = {0}, l = {672, 673}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C08981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C08981(Continuation<? super C08981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08981 c08981 = HealthyFragment.this.new C08981(continuation);
            c08981.L$0 = obj;
            return c08981;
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
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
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
            final HealthyFragment healthyFragment = HealthyFragment.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.onResume.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null && deviceSetting.getBatteryWarming() && !UserConfig.INSTANCE.getInstance().getBatteryLow()) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final HealthyFragment healthyFragment2 = healthyFragment;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.onResume.1.1.1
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
                                if (BleOperateManager.getInstance().isConnected()) {
                                    healthyFragment2.showRingBatteryLowDialog();
                                }
                            }
                        });
                    }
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
            return ((C08981) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryCurrentTimeHasRemind$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryCurrentTimeHasRemind$1", f = "HealthyFragment.kt", i = {}, l = {2229}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nHealthyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment$queryCurrentTimeHasRemind$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3275:1\n1872#2,3:3276\n*S KotlinDebug\n*F\n+ 1 HealthyFragment.kt\ncom/qcwireless/smart/ui/home/healthy/HealthyFragment$queryCurrentTimeHasRemind$1\n*L\n2235#1:3276,3\n*E\n"})
    public static final class C09001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $hour;
        final /* synthetic */ int $minute;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HealthyFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09001(int i, int i2, HealthyFragment healthyFragment, Continuation<? super C09001> continuation) {
            super(2, continuation);
            this.$hour = i;
            this.$minute = i2;
            this.this$0 = healthyFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09001 c09001 = new C09001(this.$hour, this.$minute, this.this$0, continuation);
            c09001.L$0 = obj;
            return c09001;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new HealthyFragment$queryCurrentTimeHasRemind$1$allTimes$1(null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            if (!list.isEmpty()) {
                int i2 = (this.$hour * 60) + this.$minute;
                HealthyFragment healthyFragment = this.this$0;
                int i3 = 0;
                for (Object obj2 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    WorshipTimeEntity worshipTimeEntity = (WorshipTimeEntity) obj2;
                    if (i2 == worshipTimeEntity.getWorshipTime() + (worshipTimeEntity.getOffsetTime() - 100) + (worshipTimeEntity.getAdvanceTime() - 100)) {
                        XLog.i("开始延时心率提醒：" + worshipTimeEntity.getWorshipTimeStr() + ",延时:" + (worshipTimeEntity.getAdvanceTime() - 100) + ",时钟差异：" + (worshipTimeEntity.getOffsetTime() - 100));
                        if (worshipTimeEntity.isReminded() && !healthyFragment.currentHasMinuteReminded) {
                            healthyFragment.currentHasMinuteReminded = true;
                            healthyFragment.showMuslimNotificationDialog();
                        }
                    } else {
                        healthyFragment.currentHasMinuteReminded = false;
                    }
                    i3 = i4;
                }
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09001) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryTodayStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryTodayStatus$1", f = "HealthyFragment.kt", i = {0, 0}, l = {3026, 3026}, m = "invokeSuspend", n = {"$this$flow", "dateStr"}, s = {"L$0", "L$1"})
    public static final class C09011 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C09011(Continuation<? super C09011> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09011 c09011 = new C09011(continuation);
            c09011.L$0 = obj;
            return c09011;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final String y_m_d;
            final FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                MenstruationRepository getInstance = MenstruationRepository.INSTANCE.getGetInstance();
                DateUtil dateUtil = new DateUtil();
                this.L$0 = flowCollector2;
                this.L$1 = y_m_d;
                this.label = 1;
                Object objAddMenstruationData = getInstance.addMenstruationData(dateUtil, this);
                if (objAddMenstruationData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                flowCollector = flowCollector2;
                obj = objAddMenstruationData;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                y_m_d = (String) this.L$1;
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector3 = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.queryTodayStatus.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Map<String, Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation) {
                    Integer num = map.get(y_m_d);
                    Object objEmit = flowCollector.emit(Boxing.boxInt(num != null ? num.intValue() : 4), continuation);
                    return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.a;
                }
            };
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super Integer> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C09011) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryTodayStatus$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryTodayStatus$2", f = "HealthyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09022 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        int label;

        public C09022(Continuation<? super C09022> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C09022(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super Integer> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C09022) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryTodayStatus$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$queryTodayStatus$3", f = "HealthyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Throwable) this.L$0).printStackTrace();
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super Integer> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$showPages$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$showPages$1", f = "HealthyFragment.kt", i = {0}, l = {704, 704}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C09081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C09081(Continuation<? super C09081> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09081 c09081 = HealthyFragment.this.new C09081(continuation);
            c09081.L$0 = obj;
            return c09081;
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
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = getInstance.getShowPage(this);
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
            final HealthyFragment healthyFragment = HealthyFragment.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.showPages.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<ShowPageResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<ShowPageResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        QJavaApplication qJavaApplication = QJavaApplication.getInstance();
                        ShowPageResp showPageRespIsSuccess = netState.isSuccess();
                        Intrinsics.checkNotNull(showPageRespIsSuccess);
                        qJavaApplication.setShowWebUrl(showPageRespIsSuccess.getAdsUrl());
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final HealthyFragment healthyFragment2 = healthyFragment;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.showPages.1.1.1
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
                                Group group = null;
                                if (UserConfig.INSTANCE.getInstance().getDeviceAddress().length() > 0) {
                                    Group group2 = healthyFragment2.showPage;
                                    if (group2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("showPage");
                                    } else {
                                        group = group2;
                                    }
                                    ViewKt.visible(group);
                                    return;
                                }
                                Group group3 = healthyFragment2.showPage;
                                if (group3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("showPage");
                                } else {
                                    group = group3;
                                }
                                ViewKt.gone(group);
                            }
                        });
                    } else {
                        QJavaApplication.getInstance().setShowWebUrl("");
                        CoroutineScope coroutineScope3 = coroutineScope;
                        final HealthyFragment healthyFragment3 = healthyFragment;
                        ThreadExtKt.ktxRunOnUi(coroutineScope3, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.showPages.1.1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope4) {
                                invoke2(coroutineScope4);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                Group group = healthyFragment3.showPage;
                                if (group == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("showPage");
                                    group = null;
                                }
                                ViewKt.gone(group);
                            }
                        });
                    }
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
            return ((C09081) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$startCountDownTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$startCountDownTime$1", f = "HealthyFragment.kt", i = {0}, l = {1933}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C09091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C09091(Continuation<? super C09091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09091 c09091 = HealthyFragment.this.new C09091(continuation);
            c09091.L$0 = obj;
            return c09091;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new HealthyFragment$startCountDownTime$1$allTimes$1(null), 3, null);
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                obj = objAwait;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final List list = (List) obj;
            if (!list.isEmpty()) {
                final HealthyFragment healthyFragment = HealthyFragment.this;
                ThreadExtKt.ktxRunOnUi(coroutineScope, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.startCountDownTime.1.1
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
                        Calendar calendar = Calendar.getInstance();
                        int i2 = calendar.get(11);
                        int i3 = calendar.get(12);
                        int i4 = calendar.get(13);
                        int i5 = (i2 * 60) + i3;
                        Iterator<WorshipTimeEntity> it = list.iterator();
                        int i6 = -1;
                        while (it.hasNext()) {
                            i6++;
                            if (i5 < it.next().getWorshipTime() + (r4.getOffsetTime() - 100)) {
                                break;
                            }
                        }
                        if (i6 != -1) {
                            if (i6 >= list.size()) {
                                i6 = 0;
                            }
                            WorshipTimeEntity worshipTimeEntity = (WorshipTimeEntity) CollectionsKt.getOrNull(list, i6);
                            if (worshipTimeEntity != null) {
                                int worshipTime = ((worshipTimeEntity.getWorshipTime() + (worshipTimeEntity.getOffsetTime() - 100)) * 60) - ((i5 * 60) + i4);
                                boolean z = worshipTime > 0;
                                int iAbs = Math.abs(worshipTime);
                                if (z) {
                                    healthyFragment.startMuslimRemind(iAbs, i6);
                                }
                            }
                        }
                    }
                });
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09091) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public HealthyFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HealthyViewModel>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HealthyViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(HealthyViewModel.class), qualifier, b);
            }
        });
        this.myRunnable = new MyRunnable();
        this.warmingList = new ArrayList();
        this.tenSecondsRefreshRunnable = new TenSecondsRefreshRunnable();
        this.mySportDeviceNotifyListener = new MySportDeviceNotifyListener();
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.deviceViewModel = LazyKt.lazy(new Function0<DeviceViewModel>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.vm.DeviceViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DeviceViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DeviceViewModel.class), b2, b3);
            }
        });
        this.mLocationListener = new MyLocationListener();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    private final void calcPhoneDirection() {
        Object systemService = requireContext().getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        SensorManager sensorManager2 = null;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        SensorManager sensorManager3 = this.sensorManager;
        if (sensorManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager3 = null;
        }
        Sensor defaultSensor2 = sensorManager3.getDefaultSensor(15);
        this.muslimSensorEventListener = new MuslimSensorEventListener(new WeakReference(this));
        if (defaultSensor != null) {
            SensorManager sensorManager4 = this.sensorManager;
            if (sensorManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            } else {
                sensorManager2 = sensorManager4;
            }
            sensorManager2.registerListener(this.muslimSensorEventListener, defaultSensor, 2);
            return;
        }
        if (defaultSensor2 != null) {
            SensorManager sensorManager5 = this.sensorManager;
            if (sensorManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            } else {
                sensorManager2 = sensorManager5;
            }
            sensorManager2.registerListener(this.muslimSensorEventListener, defaultSensor2, 2);
            return;
        }
        SensorManager sensorManager6 = this.sensorManager;
        if (sensorManager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager6 = null;
        }
        Sensor defaultSensor3 = sensorManager6.getDefaultSensor(1);
        if (defaultSensor3 != null) {
            SensorManager sensorManager7 = this.sensorManager;
            if (sensorManager7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            } else {
                sensorManager2 = sensorManager7;
            }
            sensorManager2.registerListener(this.muslimSensorEventListener, defaultSensor3, 2);
        }
    }

    private final void calculateWorshipTimeByLocationAndDate() {
        MutableLiveData<Boolean> worshipTimeCalculateSuccessLD = getViewModel().getWorshipTimeCalculateSuccessLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.calculateWorshipTimeByLocationAndDate.1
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
                if (HealthyFragment.this.healthyAdapter != null) {
                    MultipleItemQuickAdapter multipleItemQuickAdapter = HealthyFragment.this.healthyAdapter;
                    MultipleItemQuickAdapter multipleItemQuickAdapter2 = null;
                    if (multipleItemQuickAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                        multipleItemQuickAdapter = null;
                    }
                    int i = 0;
                    int i2 = -1;
                    for (Object obj : multipleItemQuickAdapter.getData()) {
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        if (((MultiItemEntity) obj) instanceof LastMuslimV2Item) {
                            i2 = i;
                        }
                        i = i3;
                    }
                    if (i2 != -1) {
                        MultipleItemQuickAdapter multipleItemQuickAdapter3 = HealthyFragment.this.healthyAdapter;
                        if (multipleItemQuickAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                        } else {
                            multipleItemQuickAdapter2 = multipleItemQuickAdapter3;
                        }
                        multipleItemQuickAdapter2.notifyItemChanged(i2 + 1);
                    }
                }
                XLog.i("calculateWorshipTimeByLocationAndDate");
                HealthyFragment.this.startCountDownTime();
            }
        };
        worshipTimeCalculateSuccessLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n6.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyFragment.calculateWorshipTimeByLocationAndDate$lambda$32(function1, obj);
            }
        });
        getMuslimLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void calculateWorshipTimeByLocationAndDate$lambda$32(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean checkPermission() {
        Object systemService = getActivity().getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isIgnoringBatteryOptimizations(getActivity().getPackageName());
    }

    private final void closeDrawerLayout() {
        FragmentHealthyBinding fragmentHealthyBinding = this.binding;
        if (fragmentHealthyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding = null;
        }
        fragmentHealthyBinding.c.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.n6.x
            @Override // java.lang.Runnable
            public final void run() {
                HealthyFragment.closeDrawerLayout$lambda$48(this.a);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeDrawerLayout$lambda$48(HealthyFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ThreadExtKt.ktxRunOnUi(this$0, new Function1<HealthyFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$closeDrawerLayout$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyFragment healthyFragment) {
                invoke2(healthyFragment);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyFragment ktxRunOnUi) {
                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                FragmentHealthyBinding fragmentHealthyBinding = ktxRunOnUi.binding;
                if (fragmentHealthyBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentHealthyBinding = null;
                }
                fragmentHealthyBinding.c.setDrawerLockMode(1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deviceNotification(int step, int distance, int calorie) {
        MultipleItemQuickAdapter multipleItemQuickAdapter = this.healthyAdapter;
        MultipleItemQuickAdapter multipleItemQuickAdapter2 = null;
        if (multipleItemQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            multipleItemQuickAdapter = null;
        }
        int i = 0;
        int i2 = -1;
        for (Object obj : multipleItemQuickAdapter.getData()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MultiItemEntity multiItemEntity = (MultiItemEntity) obj;
            if (multiItemEntity instanceof LastActivityItem) {
                LastActivityItem lastActivityItem = (LastActivityItem) multiItemEntity;
                lastActivityItem.setStep(step);
                lastActivityItem.setDistance(distance);
                lastActivityItem.setCalorie(calorie);
                i2 = i;
            }
            i = i3;
        }
        XLog.tag("StepTest").d("(currentIndex:" + i2);
        if (i2 != -1) {
            XLog.tag("StepTest").d("(currentIndex != -1");
            MultipleItemQuickAdapter multipleItemQuickAdapter3 = this.healthyAdapter;
            if (multipleItemQuickAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            } else {
                multipleItemQuickAdapter2 = multipleItemQuickAdapter3;
            }
            multipleItemQuickAdapter2.notifyItemChanged(i2 + 1, "todaySteps");
        }
        PreUtil.putInt("com.qc.today_steps", step);
        new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceViewModel getDeviceViewModel() {
        return (DeviceViewModel) this.deviceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getLocationByGoogle() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNull(contextRequireContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) contextRequireContext);
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            XLog.i("没有权限");
            return;
        }
        try {
            Task<Location> lastLocation = fusedLocationProviderClient.getLastLocation();
            final Function1<Location, Unit> function1 = new Function1<Location, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.getLocationByGoogle.1

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.HealthyFragment$getLocationByGoogle$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$getLocationByGoogle$1$1", f = "HealthyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                public static final class C02401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Location $location;
                    int label;
                    final /* synthetic */ HealthyFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C02401(HealthyFragment healthyFragment, Location location, Continuation<? super C02401> continuation) {
                        super(2, continuation);
                        this.this$0 = healthyFragment;
                        this.$location = location;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C02401(this.this$0, this.$location, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.locationCallback(this.$location.getLatitude(), this.$location.getLongitude());
                        return Unit.a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C02401) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Location location) {
                    invoke2(location);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Location location) {
                    if (location != null) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C02401(HealthyFragment.this, location, null), 3, null);
                        return;
                    }
                    String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
                    if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
                        HealthyFragment.this.requestNewLocationData(fusedLocationProviderClient);
                        return;
                    }
                    XLog.i("获取缓存的定位信息");
                    List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
                    HealthyFragment.this.locationCallback(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                }
            };
            lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.realsil.sdk.bbpro.n6.w
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    HealthyFragment.getLocationByGoogle$lambda$34(function1, obj);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLocationByGoogle$lambda$34(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final int getTotalItemsHeight(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return 0;
        }
        int itemCount = adapter.getItemCount();
        int height = 0;
        for (int i = 0; i < itemCount; i++) {
            View viewFindViewByPosition = layoutManager.findViewByPosition(i);
            if (viewFindViewByPosition != null) {
                height += viewFindViewByPosition.getHeight();
            }
        }
        return height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HealthyViewModel getViewModel() {
        return (HealthyViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void healthyModule() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C08961(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void homePageRefreshTodayData(HealthyViewModel.HealthUI it) {
        try {
            ConstraintLayout constraintLayout = null;
            if (UserConfig.INSTANCE.getInstance().getDeviceAddress().length() == 0) {
                ConstraintLayout constraintLayout2 = this.noBinding;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                } else {
                    constraintLayout = constraintLayout2;
                }
                ViewKt.visible(constraintLayout);
                return;
            }
            ConstraintLayout constraintLayout3 = this.noBinding;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noBinding");
            } else {
                constraintLayout = constraintLayout3;
            }
            ViewKt.gone(constraintLayout);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final boolean isNotificationListenerEnabled() {
        QCApplication.Companion companion = QCApplication.INSTANCE;
        String packageName = companion.getCONTEXT().getPackageName();
        String string = Settings.Secure.getString(companion.getCONTEXT().getContentResolver(), "enabled_notification_listeners");
        if (!TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
            for (String str : (String[]) new Regex(":").split(string, 0).toArray(new String[0])) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && TextUtils.equals(packageName, componentNameUnflattenFromString.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$10(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String showWebUrl = QJavaApplication.getInstance().getShowWebUrl();
        Intrinsics.checkNotNullExpressionValue(showWebUrl, "getShowWebUrl(...)");
        if (showWebUrl.length() > 0) {
            Bundle bundle = new Bundle();
            bundle.putString("showUrl", QJavaApplication.getInstance().getShowWebUrl());
            FragmentActivity activity = this$0.getActivity();
            if (activity != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(activity, (Class<?>) ShowWebActivity.class);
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
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$11(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHealthyBinding fragmentHealthyBinding = this$0.binding;
        if (fragmentHealthyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding = null;
        }
        NestedScrollView healthyCardNet = fragmentHealthyBinding.e;
        Intrinsics.checkNotNullExpressionValue(healthyCardNet, "healthyCardNet");
        this$0.shareImage(this$0.saveScreenshotToStorage(this$0.takeScreenshot(healthyCardNet)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$12(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (!companion.getInstance().getLoginStatus()) {
            companion.getInstance().setUid(51668L);
            companion.getInstance().save();
        }
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) UserProfileActivity.class);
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
        this$0.closeDrawerLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$13(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) GoalSettingActivity.class);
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
        this$0.closeDrawerLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$14(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) SystemSettingActivity.class);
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
        this$0.closeDrawerLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$15(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!UserConfig.INSTANCE.getInstance().getLoginStatus()) {
            this$0.showNeedLoginWhenLoverZone();
            return;
        }
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) LoverSpaceActivity.class);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$16(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!UserConfig.INSTANCE.getInstance().getLoginStatus()) {
            this$0.showNeedLoginWhenFriendsRanking();
            return;
        }
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) FriendRankingActivity.class);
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
        this$0.closeDrawerLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$19(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (UserConfig.INSTANCE.getInstance().getIsBindBand()) {
            String language = Locale.getDefault().getLanguage();
            Intrinsics.checkNotNull(language);
            String str = StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_cn" : StringsKt.contains$default((CharSequence) language, (CharSequence) "es", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_es" : StringsKt.contains$default((CharSequence) language, (CharSequence) "ja", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_ja" : StringsKt.contains$default((CharSequence) language, (CharSequence) "de", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_de" : StringsKt.contains$default((CharSequence) language, (CharSequence) "fr", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_fr" : StringsKt.contains$default((CharSequence) language, (CharSequence) "cs", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_cs" : StringsKt.contains$default((CharSequence) language, (CharSequence) "sk", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_sk" : StringsKt.contains$default((CharSequence) language, (CharSequence) "hu", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_hu" : "https://api2.qcwxkjvip.com/questionWeb/y25/index.html#/q_en";
            Bundle bundle = new Bundle();
            bundle.putString(ImagesContract.URL, str);
            FragmentActivity activity = this$0.getActivity();
            if (activity != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(activity, (Class<?>) FQuestionActivity.class);
                intent.setFlags(1);
                intent.putExtras(bundle);
                for (Pair pair : arrayList) {
                    if (pair != null) {
                        String str2 = (String) pair.getFirst();
                        Object second = pair.getSecond();
                        if (second instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).intValue()), "putExtra(...)");
                        } else if (second instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).byteValue()), "putExtra(...)");
                        } else if (second instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Character) second).charValue()), "putExtra(...)");
                        } else if (second instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).shortValue()), "putExtra(...)");
                        } else if (second instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Boolean) second).booleanValue()), "putExtra(...)");
                        } else if (second instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).longValue()), "putExtra(...)");
                        } else if (second instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).floatValue()), "putExtra(...)");
                        } else if (second instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).doubleValue()), "putExtra(...)");
                        } else if (second instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (String) second), "putExtra(...)");
                        } else if (second instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (CharSequence) second), "putExtra(...)");
                        } else if (second instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                        } else if (second instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (boolean[]) second), "putExtra(...)");
                        } else if (second instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (byte[]) second), "putExtra(...)");
                        } else if (second instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (short[]) second), "putExtra(...)");
                        } else if (second instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (char[]) second), "putExtra(...)");
                        } else if (second instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (int[]) second), "putExtra(...)");
                        } else if (second instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (long[]) second), "putExtra(...)");
                        } else if (second instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (float[]) second), "putExtra(...)");
                        } else if (second instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (double[]) second), "putExtra(...)");
                        } else if (second instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Bundle) second), "putExtra(...)");
                        } else if (second instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                        } else {
                            Unit unit = Unit.a;
                        }
                    }
                }
                this$0.startActivity(intent);
                return;
            }
            return;
        }
        String language2 = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNull(language2);
        String str3 = StringsKt.contains$default((CharSequence) language2, (CharSequence) "zh", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_cn" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "es", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_es" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "ja", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_ja" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "de", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_de" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "fr", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_fr" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "cs", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_cs" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "sk", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_sk" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "hu", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_hu" : StringsKt.contains$default((CharSequence) language2, (CharSequence) "pt", false, 2, (Object) null) ? "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_pt" : "https://api2.qcwxkjvip.com/questionWeb/qring2/index.html#/q_en";
        Bundle bundle2 = new Bundle();
        bundle2.putString(ImagesContract.URL, str3);
        FragmentActivity activity2 = this$0.getActivity();
        if (activity2 != null) {
            ArrayList<Pair> arrayList2 = new ArrayList();
            Intent intent2 = new Intent(activity2, (Class<?>) FQuestionActivity.class);
            intent2.setFlags(1);
            intent2.putExtras(bundle2);
            for (Pair pair2 : arrayList2) {
                if (pair2 != null) {
                    String str4 = (String) pair2.getFirst();
                    Object second2 = pair2.getSecond();
                    if (second2 instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second2).intValue()), "putExtra(...)");
                    } else if (second2 instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second2).byteValue()), "putExtra(...)");
                    } else if (second2 instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Character) second2).charValue()), "putExtra(...)");
                    } else if (second2 instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second2).shortValue()), "putExtra(...)");
                    } else if (second2 instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Boolean) second2).booleanValue()), "putExtra(...)");
                    } else if (second2 instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second2).longValue()), "putExtra(...)");
                    } else if (second2 instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second2).floatValue()), "putExtra(...)");
                    } else if (second2 instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second2).doubleValue()), "putExtra(...)");
                    } else if (second2 instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (String) second2), "putExtra(...)");
                    } else if (second2 instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (CharSequence) second2), "putExtra(...)");
                    } else if (second2 instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Parcelable) second2), "putExtra(...)");
                    } else if (second2 instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Serializable) second2), "putExtra(...)");
                    } else if (second2 instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Serializable) second2), "putExtra(...)");
                    } else if (second2 instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Serializable) second2), "putExtra(...)");
                    } else if (second2 instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (boolean[]) second2), "putExtra(...)");
                    } else if (second2 instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (byte[]) second2), "putExtra(...)");
                    } else if (second2 instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (short[]) second2), "putExtra(...)");
                    } else if (second2 instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (char[]) second2), "putExtra(...)");
                    } else if (second2 instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (int[]) second2), "putExtra(...)");
                    } else if (second2 instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (long[]) second2), "putExtra(...)");
                    } else if (second2 instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (float[]) second2), "putExtra(...)");
                    } else if (second2 instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (double[]) second2), "putExtra(...)");
                    } else if (second2 instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Bundle) second2), "putExtra(...)");
                    } else if (second2 instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Parcelable) second2), "putExtra(...)");
                    } else {
                        Unit unit2 = Unit.a;
                    }
                }
            }
            this$0.startActivity(intent2);
        }
        this$0.closeDrawerLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$20(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) AboutActivity.class);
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
        this$0.closeDrawerLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$21(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHealthyBinding fragmentHealthyBinding = this$0.binding;
        if (fragmentHealthyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding = null;
        }
        fragmentHealthyBinding.c.openDrawer(8388611);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$22(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!LocationUtils.isGPSEnable(this$0.getActivity())) {
            String string = this$0.getString(R.string.qc_text_291);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            this$0.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            return;
        }
        if (!StringsKt.equals(Build.BRAND, "oppo", true)) {
            String language = Locale.getDefault().getLanguage();
            Intrinsics.checkNotNull(language);
            if (!StringsKt.startsWith$default(language, "zh", false, 2, (Object) null)) {
                Activity activity = this$0.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                PermissionUtilKt.requestLocationPermission((FragmentActivity) activity, this$0.new ScanLocationPermissionCallback());
                return;
            } else {
                if (!UserConfig.INSTANCE.getInstance().getChinaOnly()) {
                    this$0.showChinaOnlyDialog();
                    return;
                }
                Activity activity2 = this$0.getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                PermissionUtilKt.requestLocationPermission((FragmentActivity) activity2, this$0.new ScanLocationPermissionCallback());
                return;
            }
        }
        if (!AndroidVersion.isAndroid12()) {
            String language2 = Locale.getDefault().getLanguage();
            Intrinsics.checkNotNull(language2);
            if (!StringsKt.startsWith$default(language2, "zh", false, 2, (Object) null)) {
                Activity activity3 = this$0.getActivity();
                Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                PermissionUtilKt.requestLocationPermission((FragmentActivity) activity3, this$0.new ScanLocationPermissionCallback());
                return;
            } else {
                if (!UserConfig.INSTANCE.getInstance().getChinaOnly()) {
                    this$0.showChinaOnlyDialog();
                    return;
                }
                Activity activity4 = this$0.getActivity();
                Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                PermissionUtilKt.requestLocationPermission((FragmentActivity) activity4, this$0.new ScanLocationPermissionCallback());
                return;
            }
        }
        if (UserConfig.INSTANCE.getInstance().getIsCombineScanDevice()) {
            FragmentActivity activity5 = this$0.getActivity();
            if (activity5 != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(activity5, (Class<?>) DeviceBindActivity.class);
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
                return;
            }
            return;
        }
        FragmentActivity activity6 = this$0.getActivity();
        if (activity6 != null) {
            ArrayList<Pair> arrayList2 = new ArrayList();
            Intent intent2 = new Intent(activity6, (Class<?>) SelectDeviceActivity.class);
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
            this$0.startActivity(intent2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$23(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (BleOperateManager.getInstance().isConnected()) {
            this$0.startSyncData();
        } else {
            ThreadManager.getInstance().reSetLastConnectTime(0);
            ThreadManager.getInstance().wakeUpNotWait();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$24(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DragSelectActivity.INSTANCE.start(this$0.getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$26$lambda$25(HealthyFragment this$0, FragmentHealthyBinding this_run, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            this_run.i.finishRefresh(false);
            this$0.stopRotationAnimation();
            return;
        }
        XLog.i("开始同步数据，下拉刷新,...");
        this$0.getViewModel().syncWatchData();
        SyncStatus.INSTANCE.getGetInstance().setSync(true);
        this$0.handler.removeCallbacks(this$0.myRunnable);
        this$0.handler.postDelayed(this$0.myRunnable, 13000L);
        this$0.startRotationAnimation();
        this$0.syncHealthDataToFit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$27(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$28(HealthyFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        String userEmail;
        String json;
        String json2;
        String json3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        MultiItemEntity multiItemEntity = this$0.getViewModel().getItemList().get(i);
        String str = "";
        switch (multiItemEntity.getItemType()) {
            case -1:
                FragmentActivity activity = this$0.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) StepActivity.class);
                    for (Pair pair : arrayList) {
                        if (pair != null) {
                            String str2 = (String) pair.getFirst();
                            Object second = pair.getSecond();
                            if (second instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).intValue()), "putExtra(...)");
                            } else if (second instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).byteValue()), "putExtra(...)");
                            } else if (second instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Character) second).charValue()), "putExtra(...)");
                            } else if (second instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).shortValue()), "putExtra(...)");
                            } else if (second instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Boolean) second).booleanValue()), "putExtra(...)");
                            } else if (second instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).longValue()), "putExtra(...)");
                            } else if (second instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).floatValue()), "putExtra(...)");
                            } else if (second instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).doubleValue()), "putExtra(...)");
                            } else if (second instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (String) second), "putExtra(...)");
                            } else if (second instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (CharSequence) second), "putExtra(...)");
                            } else if (second instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                            } else if (second instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (boolean[]) second), "putExtra(...)");
                            } else if (second instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (byte[]) second), "putExtra(...)");
                            } else if (second instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (short[]) second), "putExtra(...)");
                            } else if (second instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (char[]) second), "putExtra(...)");
                            } else if (second instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (int[]) second), "putExtra(...)");
                            } else if (second instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (long[]) second), "putExtra(...)");
                            } else if (second instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (float[]) second), "putExtra(...)");
                            } else if (second instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (double[]) second), "putExtra(...)");
                            } else if (second instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Bundle) second), "putExtra(...)");
                            } else if (second instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                            } else {
                                Unit unit = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent);
                    Unit unit2 = Unit.a;
                }
                break;
            case 1:
                FragmentActivity activity2 = this$0.getActivity();
                if (activity2 != null) {
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent2 = new Intent(activity2, (Class<?>) SleepActivity.class);
                    for (Pair pair2 : arrayList2) {
                        if (pair2 != null) {
                            String str3 = (String) pair2.getFirst();
                            Object second2 = pair2.getSecond();
                            if (second2 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).intValue()), "putExtra(...)");
                            } else if (second2 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).byteValue()), "putExtra(...)");
                            } else if (second2 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Character) second2).charValue()), "putExtra(...)");
                            } else if (second2 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).shortValue()), "putExtra(...)");
                            } else if (second2 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Boolean) second2).booleanValue()), "putExtra(...)");
                            } else if (second2 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).longValue()), "putExtra(...)");
                            } else if (second2 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).floatValue()), "putExtra(...)");
                            } else if (second2 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).doubleValue()), "putExtra(...)");
                            } else if (second2 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (String) second2), "putExtra(...)");
                            } else if (second2 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (CharSequence) second2), "putExtra(...)");
                            } else if (second2 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Parcelable) second2), "putExtra(...)");
                            } else if (second2 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (boolean[]) second2), "putExtra(...)");
                            } else if (second2 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (byte[]) second2), "putExtra(...)");
                            } else if (second2 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (short[]) second2), "putExtra(...)");
                            } else if (second2 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (char[]) second2), "putExtra(...)");
                            } else if (second2 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (int[]) second2), "putExtra(...)");
                            } else if (second2 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (long[]) second2), "putExtra(...)");
                            } else if (second2 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (float[]) second2), "putExtra(...)");
                            } else if (second2 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (double[]) second2), "putExtra(...)");
                            } else if (second2 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Bundle) second2), "putExtra(...)");
                            } else if (second2 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Parcelable) second2), "putExtra(...)");
                            } else {
                                Unit unit3 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent2);
                    Unit unit4 = Unit.a;
                }
                break;
            case 2:
                FragmentActivity activity3 = this$0.getActivity();
                if (activity3 != null) {
                    ArrayList<Pair> arrayList3 = new ArrayList();
                    Intent intent3 = new Intent(activity3, (Class<?>) HeartActivity.class);
                    for (Pair pair3 : arrayList3) {
                        if (pair3 != null) {
                            String str4 = (String) pair3.getFirst();
                            Object second3 = pair3.getSecond();
                            if (second3 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).intValue()), "putExtra(...)");
                            } else if (second3 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).byteValue()), "putExtra(...)");
                            } else if (second3 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Character) second3).charValue()), "putExtra(...)");
                            } else if (second3 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).shortValue()), "putExtra(...)");
                            } else if (second3 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Boolean) second3).booleanValue()), "putExtra(...)");
                            } else if (second3 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).longValue()), "putExtra(...)");
                            } else if (second3 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).floatValue()), "putExtra(...)");
                            } else if (second3 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).doubleValue()), "putExtra(...)");
                            } else if (second3 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (String) second3), "putExtra(...)");
                            } else if (second3 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (CharSequence) second3), "putExtra(...)");
                            } else if (second3 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Parcelable) second3), "putExtra(...)");
                            } else if (second3 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Serializable) second3), "putExtra(...)");
                            } else if (second3 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Serializable) second3), "putExtra(...)");
                            } else if (second3 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Serializable) second3), "putExtra(...)");
                            } else if (second3 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (boolean[]) second3), "putExtra(...)");
                            } else if (second3 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (byte[]) second3), "putExtra(...)");
                            } else if (second3 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (short[]) second3), "putExtra(...)");
                            } else if (second3 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (char[]) second3), "putExtra(...)");
                            } else if (second3 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (int[]) second3), "putExtra(...)");
                            } else if (second3 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (long[]) second3), "putExtra(...)");
                            } else if (second3 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (float[]) second3), "putExtra(...)");
                            } else if (second3 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (double[]) second3), "putExtra(...)");
                            } else if (second3 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Bundle) second3), "putExtra(...)");
                            } else if (second3 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Parcelable) second3), "putExtra(...)");
                            } else {
                                Unit unit5 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent3);
                    Unit unit6 = Unit.a;
                }
                break;
            case 3:
                FragmentActivity activity4 = this$0.getActivity();
                if (activity4 != null) {
                    ArrayList<Pair> arrayList4 = new ArrayList();
                    Intent intent4 = new Intent(activity4, (Class<?>) HrvActivity.class);
                    for (Pair pair4 : arrayList4) {
                        if (pair4 != null) {
                            String str5 = (String) pair4.getFirst();
                            Object second4 = pair4.getSecond();
                            if (second4 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).intValue()), "putExtra(...)");
                            } else if (second4 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).byteValue()), "putExtra(...)");
                            } else if (second4 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Character) second4).charValue()), "putExtra(...)");
                            } else if (second4 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).shortValue()), "putExtra(...)");
                            } else if (second4 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Boolean) second4).booleanValue()), "putExtra(...)");
                            } else if (second4 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).longValue()), "putExtra(...)");
                            } else if (second4 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).floatValue()), "putExtra(...)");
                            } else if (second4 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).doubleValue()), "putExtra(...)");
                            } else if (second4 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (String) second4), "putExtra(...)");
                            } else if (second4 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (CharSequence) second4), "putExtra(...)");
                            } else if (second4 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Parcelable) second4), "putExtra(...)");
                            } else if (second4 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Serializable) second4), "putExtra(...)");
                            } else if (second4 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Serializable) second4), "putExtra(...)");
                            } else if (second4 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Serializable) second4), "putExtra(...)");
                            } else if (second4 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (boolean[]) second4), "putExtra(...)");
                            } else if (second4 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (byte[]) second4), "putExtra(...)");
                            } else if (second4 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (short[]) second4), "putExtra(...)");
                            } else if (second4 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (char[]) second4), "putExtra(...)");
                            } else if (second4 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (int[]) second4), "putExtra(...)");
                            } else if (second4 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (long[]) second4), "putExtra(...)");
                            } else if (second4 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (float[]) second4), "putExtra(...)");
                            } else if (second4 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (double[]) second4), "putExtra(...)");
                            } else if (second4 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Bundle) second4), "putExtra(...)");
                            } else if (second4 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Parcelable) second4), "putExtra(...)");
                            } else {
                                Unit unit7 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent4);
                    Unit unit8 = Unit.a;
                }
                break;
            case 4:
                FragmentActivity activity5 = this$0.getActivity();
                if (activity5 != null) {
                    ArrayList<Pair> arrayList5 = new ArrayList();
                    Intent intent5 = new Intent(activity5, (Class<?>) BloodOxygenActivity.class);
                    for (Pair pair5 : arrayList5) {
                        if (pair5 != null) {
                            String str6 = (String) pair5.getFirst();
                            Object second5 = pair5.getSecond();
                            if (second5 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).intValue()), "putExtra(...)");
                            } else if (second5 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).byteValue()), "putExtra(...)");
                            } else if (second5 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Character) second5).charValue()), "putExtra(...)");
                            } else if (second5 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).shortValue()), "putExtra(...)");
                            } else if (second5 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Boolean) second5).booleanValue()), "putExtra(...)");
                            } else if (second5 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).longValue()), "putExtra(...)");
                            } else if (second5 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).floatValue()), "putExtra(...)");
                            } else if (second5 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).doubleValue()), "putExtra(...)");
                            } else if (second5 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (String) second5), "putExtra(...)");
                            } else if (second5 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (CharSequence) second5), "putExtra(...)");
                            } else if (second5 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Parcelable) second5), "putExtra(...)");
                            } else if (second5 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Serializable) second5), "putExtra(...)");
                            } else if (second5 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Serializable) second5), "putExtra(...)");
                            } else if (second5 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Serializable) second5), "putExtra(...)");
                            } else if (second5 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (boolean[]) second5), "putExtra(...)");
                            } else if (second5 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (byte[]) second5), "putExtra(...)");
                            } else if (second5 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (short[]) second5), "putExtra(...)");
                            } else if (second5 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (char[]) second5), "putExtra(...)");
                            } else if (second5 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (int[]) second5), "putExtra(...)");
                            } else if (second5 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (long[]) second5), "putExtra(...)");
                            } else if (second5 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (float[]) second5), "putExtra(...)");
                            } else if (second5 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (double[]) second5), "putExtra(...)");
                            } else if (second5 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Bundle) second5), "putExtra(...)");
                            } else if (second5 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Parcelable) second5), "putExtra(...)");
                            } else {
                                Unit unit9 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent5);
                    Unit unit10 = Unit.a;
                }
                break;
            case 5:
                FragmentActivity activity6 = this$0.getActivity();
                if (activity6 != null) {
                    ArrayList<Pair> arrayList6 = new ArrayList();
                    Intent intent6 = new Intent(activity6, (Class<?>) RingPressureActivity.class);
                    for (Pair pair6 : arrayList6) {
                        if (pair6 != null) {
                            String str7 = (String) pair6.getFirst();
                            Object second6 = pair6.getSecond();
                            if (second6 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).intValue()), "putExtra(...)");
                            } else if (second6 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).byteValue()), "putExtra(...)");
                            } else if (second6 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Character) second6).charValue()), "putExtra(...)");
                            } else if (second6 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).shortValue()), "putExtra(...)");
                            } else if (second6 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Boolean) second6).booleanValue()), "putExtra(...)");
                            } else if (second6 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).longValue()), "putExtra(...)");
                            } else if (second6 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).floatValue()), "putExtra(...)");
                            } else if (second6 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).doubleValue()), "putExtra(...)");
                            } else if (second6 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (String) second6), "putExtra(...)");
                            } else if (second6 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (CharSequence) second6), "putExtra(...)");
                            } else if (second6 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Parcelable) second6), "putExtra(...)");
                            } else if (second6 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Serializable) second6), "putExtra(...)");
                            } else if (second6 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Serializable) second6), "putExtra(...)");
                            } else if (second6 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Serializable) second6), "putExtra(...)");
                            } else if (second6 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (boolean[]) second6), "putExtra(...)");
                            } else if (second6 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (byte[]) second6), "putExtra(...)");
                            } else if (second6 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (short[]) second6), "putExtra(...)");
                            } else if (second6 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (char[]) second6), "putExtra(...)");
                            } else if (second6 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (int[]) second6), "putExtra(...)");
                            } else if (second6 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (long[]) second6), "putExtra(...)");
                            } else if (second6 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (float[]) second6), "putExtra(...)");
                            } else if (second6 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (double[]) second6), "putExtra(...)");
                            } else if (second6 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Bundle) second6), "putExtra(...)");
                            } else if (second6 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Parcelable) second6), "putExtra(...)");
                            } else {
                                Unit unit11 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent6);
                    Unit unit12 = Unit.a;
                }
                break;
            case 6:
                FragmentActivity activity7 = this$0.getActivity();
                if (activity7 != null) {
                    ArrayList<Pair> arrayList7 = new ArrayList();
                    Intent intent7 = new Intent(activity7, (Class<?>) BloodPressureActivity.class);
                    for (Pair pair7 : arrayList7) {
                        if (pair7 != null) {
                            String str8 = (String) pair7.getFirst();
                            Object second7 = pair7.getSecond();
                            if (second7 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).intValue()), "putExtra(...)");
                            } else if (second7 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).byteValue()), "putExtra(...)");
                            } else if (second7 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Character) second7).charValue()), "putExtra(...)");
                            } else if (second7 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).shortValue()), "putExtra(...)");
                            } else if (second7 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Boolean) second7).booleanValue()), "putExtra(...)");
                            } else if (second7 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).longValue()), "putExtra(...)");
                            } else if (second7 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).floatValue()), "putExtra(...)");
                            } else if (second7 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).doubleValue()), "putExtra(...)");
                            } else if (second7 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (String) second7), "putExtra(...)");
                            } else if (second7 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (CharSequence) second7), "putExtra(...)");
                            } else if (second7 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Parcelable) second7), "putExtra(...)");
                            } else if (second7 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Serializable) second7), "putExtra(...)");
                            } else if (second7 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Serializable) second7), "putExtra(...)");
                            } else if (second7 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Serializable) second7), "putExtra(...)");
                            } else if (second7 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (boolean[]) second7), "putExtra(...)");
                            } else if (second7 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (byte[]) second7), "putExtra(...)");
                            } else if (second7 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (short[]) second7), "putExtra(...)");
                            } else if (second7 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (char[]) second7), "putExtra(...)");
                            } else if (second7 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (int[]) second7), "putExtra(...)");
                            } else if (second7 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (long[]) second7), "putExtra(...)");
                            } else if (second7 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (float[]) second7), "putExtra(...)");
                            } else if (second7 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (double[]) second7), "putExtra(...)");
                            } else if (second7 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Bundle) second7), "putExtra(...)");
                            } else if (second7 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Parcelable) second7), "putExtra(...)");
                            } else {
                                Unit unit13 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent7);
                    Unit unit14 = Unit.a;
                }
                break;
            case 8:
                FragmentActivity activity8 = this$0.getActivity();
                if (activity8 != null) {
                    ArrayList<Pair> arrayList8 = new ArrayList();
                    Intent intent8 = new Intent(activity8, (Class<?>) SportActivity.class);
                    for (Pair pair8 : arrayList8) {
                        if (pair8 != null) {
                            String str9 = (String) pair8.getFirst();
                            Object second8 = pair8.getSecond();
                            if (second8 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).intValue()), "putExtra(...)");
                            } else if (second8 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).byteValue()), "putExtra(...)");
                            } else if (second8 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Character) second8).charValue()), "putExtra(...)");
                            } else if (second8 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).shortValue()), "putExtra(...)");
                            } else if (second8 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Boolean) second8).booleanValue()), "putExtra(...)");
                            } else if (second8 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).longValue()), "putExtra(...)");
                            } else if (second8 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).floatValue()), "putExtra(...)");
                            } else if (second8 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).doubleValue()), "putExtra(...)");
                            } else if (second8 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (String) second8), "putExtra(...)");
                            } else if (second8 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (CharSequence) second8), "putExtra(...)");
                            } else if (second8 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Parcelable) second8), "putExtra(...)");
                            } else if (second8 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Serializable) second8), "putExtra(...)");
                            } else if (second8 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Serializable) second8), "putExtra(...)");
                            } else if (second8 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Serializable) second8), "putExtra(...)");
                            } else if (second8 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (boolean[]) second8), "putExtra(...)");
                            } else if (second8 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (byte[]) second8), "putExtra(...)");
                            } else if (second8 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (short[]) second8), "putExtra(...)");
                            } else if (second8 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (char[]) second8), "putExtra(...)");
                            } else if (second8 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (int[]) second8), "putExtra(...)");
                            } else if (second8 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (long[]) second8), "putExtra(...)");
                            } else if (second8 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (float[]) second8), "putExtra(...)");
                            } else if (second8 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (double[]) second8), "putExtra(...)");
                            } else if (second8 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Bundle) second8), "putExtra(...)");
                            } else if (second8 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Parcelable) second8), "putExtra(...)");
                            } else {
                                Unit unit15 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent8);
                    Unit unit16 = Unit.a;
                }
                break;
            case 11:
                if (UserConfig.INSTANCE.getInstance().getMenstruationSetting()) {
                    FragmentActivity activity9 = this$0.getActivity();
                    if (activity9 != null) {
                        ArrayList<Pair> arrayList9 = new ArrayList();
                        Intent intent9 = new Intent(activity9, (Class<?>) MenstruationActivity.class);
                        for (Pair pair9 : arrayList9) {
                            if (pair9 != null) {
                                String str10 = (String) pair9.getFirst();
                                Object second9 = pair9.getSecond();
                                if (second9 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Number) second9).intValue()), "putExtra(...)");
                                } else if (second9 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Number) second9).byteValue()), "putExtra(...)");
                                } else if (second9 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Character) second9).charValue()), "putExtra(...)");
                                } else if (second9 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Number) second9).shortValue()), "putExtra(...)");
                                } else if (second9 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Boolean) second9).booleanValue()), "putExtra(...)");
                                } else if (second9 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Number) second9).longValue()), "putExtra(...)");
                                } else if (second9 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Number) second9).floatValue()), "putExtra(...)");
                                } else if (second9 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, ((Number) second9).doubleValue()), "putExtra(...)");
                                } else if (second9 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (String) second9), "putExtra(...)");
                                } else if (second9 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (CharSequence) second9), "putExtra(...)");
                                } else if (second9 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (Parcelable) second9), "putExtra(...)");
                                } else if (second9 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (Serializable) second9), "putExtra(...)");
                                } else if (second9 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (Serializable) second9), "putExtra(...)");
                                } else if (second9 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (Serializable) second9), "putExtra(...)");
                                } else if (second9 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (boolean[]) second9), "putExtra(...)");
                                } else if (second9 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (byte[]) second9), "putExtra(...)");
                                } else if (second9 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (short[]) second9), "putExtra(...)");
                                } else if (second9 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (char[]) second9), "putExtra(...)");
                                } else if (second9 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (int[]) second9), "putExtra(...)");
                                } else if (second9 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (long[]) second9), "putExtra(...)");
                                } else if (second9 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (float[]) second9), "putExtra(...)");
                                } else if (second9 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (double[]) second9), "putExtra(...)");
                                } else if (second9 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (Bundle) second9), "putExtra(...)");
                                } else if (second9 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str10, (Parcelable) second9), "putExtra(...)");
                                } else {
                                    Unit unit17 = Unit.a;
                                }
                            }
                        }
                        this$0.startActivity(intent9);
                        Unit unit18 = Unit.a;
                    }
                } else {
                    FragmentActivity activity10 = this$0.getActivity();
                    if (activity10 != null) {
                        ArrayList<Pair> arrayList10 = new ArrayList();
                        Intent intent10 = new Intent(activity10, (Class<?>) MenstruationSettingActivity.class);
                        for (Pair pair10 : arrayList10) {
                            if (pair10 != null) {
                                String str11 = (String) pair10.getFirst();
                                Object second10 = pair10.getSecond();
                                if (second10 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Number) second10).intValue()), "putExtra(...)");
                                } else if (second10 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Number) second10).byteValue()), "putExtra(...)");
                                } else if (second10 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Character) second10).charValue()), "putExtra(...)");
                                } else if (second10 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Number) second10).shortValue()), "putExtra(...)");
                                } else if (second10 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Boolean) second10).booleanValue()), "putExtra(...)");
                                } else if (second10 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Number) second10).longValue()), "putExtra(...)");
                                } else if (second10 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Number) second10).floatValue()), "putExtra(...)");
                                } else if (second10 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, ((Number) second10).doubleValue()), "putExtra(...)");
                                } else if (second10 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (String) second10), "putExtra(...)");
                                } else if (second10 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (CharSequence) second10), "putExtra(...)");
                                } else if (second10 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (Parcelable) second10), "putExtra(...)");
                                } else if (second10 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (Serializable) second10), "putExtra(...)");
                                } else if (second10 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (Serializable) second10), "putExtra(...)");
                                } else if (second10 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (Serializable) second10), "putExtra(...)");
                                } else if (second10 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (boolean[]) second10), "putExtra(...)");
                                } else if (second10 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (byte[]) second10), "putExtra(...)");
                                } else if (second10 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (short[]) second10), "putExtra(...)");
                                } else if (second10 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (char[]) second10), "putExtra(...)");
                                } else if (second10 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (int[]) second10), "putExtra(...)");
                                } else if (second10 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (long[]) second10), "putExtra(...)");
                                } else if (second10 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (float[]) second10), "putExtra(...)");
                                } else if (second10 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (double[]) second10), "putExtra(...)");
                                } else if (second10 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (Bundle) second10), "putExtra(...)");
                                } else if (second10 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str11, (Parcelable) second10), "putExtra(...)");
                                } else {
                                    Unit unit19 = Unit.a;
                                }
                            }
                        }
                        this$0.startActivity(intent10);
                        Unit unit20 = Unit.a;
                    }
                }
                break;
            case 12:
                FragmentActivity activity11 = this$0.getActivity();
                if (activity11 != null) {
                    ArrayList<Pair> arrayList11 = new ArrayList();
                    Intent intent11 = new Intent(activity11, (Class<?>) BloodSugarActivity.class);
                    for (Pair pair11 : arrayList11) {
                        if (pair11 != null) {
                            String str12 = (String) pair11.getFirst();
                            Object second11 = pair11.getSecond();
                            if (second11 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Number) second11).intValue()), "putExtra(...)");
                            } else if (second11 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Number) second11).byteValue()), "putExtra(...)");
                            } else if (second11 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Character) second11).charValue()), "putExtra(...)");
                            } else if (second11 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Number) second11).shortValue()), "putExtra(...)");
                            } else if (second11 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Boolean) second11).booleanValue()), "putExtra(...)");
                            } else if (second11 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Number) second11).longValue()), "putExtra(...)");
                            } else if (second11 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Number) second11).floatValue()), "putExtra(...)");
                            } else if (second11 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, ((Number) second11).doubleValue()), "putExtra(...)");
                            } else if (second11 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (String) second11), "putExtra(...)");
                            } else if (second11 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (CharSequence) second11), "putExtra(...)");
                            } else if (second11 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (Parcelable) second11), "putExtra(...)");
                            } else if (second11 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (Serializable) second11), "putExtra(...)");
                            } else if (second11 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (Serializable) second11), "putExtra(...)");
                            } else if (second11 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (Serializable) second11), "putExtra(...)");
                            } else if (second11 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (boolean[]) second11), "putExtra(...)");
                            } else if (second11 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (byte[]) second11), "putExtra(...)");
                            } else if (second11 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (short[]) second11), "putExtra(...)");
                            } else if (second11 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (char[]) second11), "putExtra(...)");
                            } else if (second11 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (int[]) second11), "putExtra(...)");
                            } else if (second11 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (long[]) second11), "putExtra(...)");
                            } else if (second11 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (float[]) second11), "putExtra(...)");
                            } else if (second11 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (double[]) second11), "putExtra(...)");
                            } else if (second11 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (Bundle) second11), "putExtra(...)");
                            } else if (second11 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str12, (Parcelable) second11), "putExtra(...)");
                            } else {
                                Unit unit21 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent11);
                    Unit unit22 = Unit.a;
                }
                break;
            case 13:
                if (UserConfig.INSTANCE.getInstance().getSupportSkinTemperature()) {
                    FragmentActivity activity12 = this$0.getActivity();
                    if (activity12 != null) {
                        ArrayList<Pair> arrayList12 = new ArrayList();
                        Intent intent12 = new Intent(activity12, (Class<?>) TemperatureActivity.class);
                        for (Pair pair12 : arrayList12) {
                            if (pair12 != null) {
                                String str13 = (String) pair12.getFirst();
                                Object second12 = pair12.getSecond();
                                if (second12 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Number) second12).intValue()), "putExtra(...)");
                                } else if (second12 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Number) second12).byteValue()), "putExtra(...)");
                                } else if (second12 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Character) second12).charValue()), "putExtra(...)");
                                } else if (second12 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Number) second12).shortValue()), "putExtra(...)");
                                } else if (second12 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Boolean) second12).booleanValue()), "putExtra(...)");
                                } else if (second12 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Number) second12).longValue()), "putExtra(...)");
                                } else if (second12 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Number) second12).floatValue()), "putExtra(...)");
                                } else if (second12 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, ((Number) second12).doubleValue()), "putExtra(...)");
                                } else if (second12 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (String) second12), "putExtra(...)");
                                } else if (second12 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (CharSequence) second12), "putExtra(...)");
                                } else if (second12 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (Parcelable) second12), "putExtra(...)");
                                } else if (second12 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (Serializable) second12), "putExtra(...)");
                                } else if (second12 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (Serializable) second12), "putExtra(...)");
                                } else if (second12 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (Serializable) second12), "putExtra(...)");
                                } else if (second12 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (boolean[]) second12), "putExtra(...)");
                                } else if (second12 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (byte[]) second12), "putExtra(...)");
                                } else if (second12 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (short[]) second12), "putExtra(...)");
                                } else if (second12 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (char[]) second12), "putExtra(...)");
                                } else if (second12 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (int[]) second12), "putExtra(...)");
                                } else if (second12 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (long[]) second12), "putExtra(...)");
                                } else if (second12 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (float[]) second12), "putExtra(...)");
                                } else if (second12 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (double[]) second12), "putExtra(...)");
                                } else if (second12 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (Bundle) second12), "putExtra(...)");
                                } else if (second12 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str13, (Parcelable) second12), "putExtra(...)");
                                } else {
                                    Unit unit23 = Unit.a;
                                }
                            }
                        }
                        this$0.startActivity(intent12);
                        Unit unit24 = Unit.a;
                    }
                } else {
                    FragmentActivity activity13 = this$0.getActivity();
                    if (activity13 != null) {
                        ArrayList<Pair> arrayList13 = new ArrayList();
                        Intent intent13 = new Intent(activity13, (Class<?>) TemperatureBodyActivity.class);
                        for (Pair pair13 : arrayList13) {
                            if (pair13 != null) {
                                String str14 = (String) pair13.getFirst();
                                Object second13 = pair13.getSecond();
                                if (second13 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Number) second13).intValue()), "putExtra(...)");
                                } else if (second13 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Number) second13).byteValue()), "putExtra(...)");
                                } else if (second13 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Character) second13).charValue()), "putExtra(...)");
                                } else if (second13 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Number) second13).shortValue()), "putExtra(...)");
                                } else if (second13 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Boolean) second13).booleanValue()), "putExtra(...)");
                                } else if (second13 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Number) second13).longValue()), "putExtra(...)");
                                } else if (second13 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Number) second13).floatValue()), "putExtra(...)");
                                } else if (second13 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, ((Number) second13).doubleValue()), "putExtra(...)");
                                } else if (second13 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (String) second13), "putExtra(...)");
                                } else if (second13 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (CharSequence) second13), "putExtra(...)");
                                } else if (second13 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (Parcelable) second13), "putExtra(...)");
                                } else if (second13 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (Serializable) second13), "putExtra(...)");
                                } else if (second13 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (Serializable) second13), "putExtra(...)");
                                } else if (second13 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (Serializable) second13), "putExtra(...)");
                                } else if (second13 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (boolean[]) second13), "putExtra(...)");
                                } else if (second13 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (byte[]) second13), "putExtra(...)");
                                } else if (second13 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (short[]) second13), "putExtra(...)");
                                } else if (second13 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (char[]) second13), "putExtra(...)");
                                } else if (second13 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (int[]) second13), "putExtra(...)");
                                } else if (second13 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (long[]) second13), "putExtra(...)");
                                } else if (second13 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (float[]) second13), "putExtra(...)");
                                } else if (second13 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (double[]) second13), "putExtra(...)");
                                } else if (second13 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (Bundle) second13), "putExtra(...)");
                                } else if (second13 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str14, (Parcelable) second13), "putExtra(...)");
                                } else {
                                    Unit unit25 = Unit.a;
                                }
                            }
                        }
                        this$0.startActivity(intent13);
                        Unit unit26 = Unit.a;
                    }
                }
                break;
            case 14:
                FragmentActivity activity14 = this$0.getActivity();
                if (activity14 != null) {
                    ArrayList<Pair> arrayList14 = new ArrayList();
                    Intent intent14 = new Intent(activity14, (Class<?>) MuslimActivity.class);
                    for (Pair pair14 : arrayList14) {
                        if (pair14 != null) {
                            String str15 = (String) pair14.getFirst();
                            Object second14 = pair14.getSecond();
                            if (second14 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Number) second14).intValue()), "putExtra(...)");
                            } else if (second14 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Number) second14).byteValue()), "putExtra(...)");
                            } else if (second14 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Character) second14).charValue()), "putExtra(...)");
                            } else if (second14 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Number) second14).shortValue()), "putExtra(...)");
                            } else if (second14 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Boolean) second14).booleanValue()), "putExtra(...)");
                            } else if (second14 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Number) second14).longValue()), "putExtra(...)");
                            } else if (second14 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Number) second14).floatValue()), "putExtra(...)");
                            } else if (second14 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, ((Number) second14).doubleValue()), "putExtra(...)");
                            } else if (second14 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (String) second14), "putExtra(...)");
                            } else if (second14 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (CharSequence) second14), "putExtra(...)");
                            } else if (second14 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (Parcelable) second14), "putExtra(...)");
                            } else if (second14 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (Serializable) second14), "putExtra(...)");
                            } else if (second14 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (Serializable) second14), "putExtra(...)");
                            } else if (second14 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (Serializable) second14), "putExtra(...)");
                            } else if (second14 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (boolean[]) second14), "putExtra(...)");
                            } else if (second14 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (byte[]) second14), "putExtra(...)");
                            } else if (second14 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (short[]) second14), "putExtra(...)");
                            } else if (second14 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (char[]) second14), "putExtra(...)");
                            } else if (second14 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (int[]) second14), "putExtra(...)");
                            } else if (second14 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (long[]) second14), "putExtra(...)");
                            } else if (second14 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (float[]) second14), "putExtra(...)");
                            } else if (second14 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (double[]) second14), "putExtra(...)");
                            } else if (second14 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (Bundle) second14), "putExtra(...)");
                            } else if (second14 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str15, (Parcelable) second14), "putExtra(...)");
                            } else {
                                Unit unit27 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent14);
                    Unit unit28 = Unit.a;
                }
                break;
            case 15:
                FragmentActivity activity15 = this$0.getActivity();
                if (activity15 != null) {
                    ArrayList<Pair> arrayList15 = new ArrayList();
                    Intent intent15 = new Intent(activity15, (Class<?>) EcgActivity.class);
                    for (Pair pair15 : arrayList15) {
                        if (pair15 != null) {
                            String str16 = (String) pair15.getFirst();
                            Object second15 = pair15.getSecond();
                            if (second15 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Number) second15).intValue()), "putExtra(...)");
                            } else if (second15 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Number) second15).byteValue()), "putExtra(...)");
                            } else if (second15 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Character) second15).charValue()), "putExtra(...)");
                            } else if (second15 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Number) second15).shortValue()), "putExtra(...)");
                            } else if (second15 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Boolean) second15).booleanValue()), "putExtra(...)");
                            } else if (second15 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Number) second15).longValue()), "putExtra(...)");
                            } else if (second15 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Number) second15).floatValue()), "putExtra(...)");
                            } else if (second15 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, ((Number) second15).doubleValue()), "putExtra(...)");
                            } else if (second15 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (String) second15), "putExtra(...)");
                            } else if (second15 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (CharSequence) second15), "putExtra(...)");
                            } else if (second15 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (Parcelable) second15), "putExtra(...)");
                            } else if (second15 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (Serializable) second15), "putExtra(...)");
                            } else if (second15 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (Serializable) second15), "putExtra(...)");
                            } else if (second15 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (Serializable) second15), "putExtra(...)");
                            } else if (second15 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (boolean[]) second15), "putExtra(...)");
                            } else if (second15 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (byte[]) second15), "putExtra(...)");
                            } else if (second15 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (short[]) second15), "putExtra(...)");
                            } else if (second15 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (char[]) second15), "putExtra(...)");
                            } else if (second15 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (int[]) second15), "putExtra(...)");
                            } else if (second15 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (long[]) second15), "putExtra(...)");
                            } else if (second15 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (float[]) second15), "putExtra(...)");
                            } else if (second15 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (double[]) second15), "putExtra(...)");
                            } else if (second15 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (Bundle) second15), "putExtra(...)");
                            } else if (second15 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str16, (Parcelable) second15), "putExtra(...)");
                            } else {
                                Unit unit29 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent15);
                    Unit unit30 = Unit.a;
                }
                break;
            case 16:
                FragmentActivity activity16 = this$0.getActivity();
                if (activity16 != null) {
                    ArrayList<Pair> arrayList16 = new ArrayList();
                    Intent intent16 = new Intent(activity16, (Class<?>) RescueDetailActivity.class);
                    for (Pair pair16 : arrayList16) {
                        if (pair16 != null) {
                            String str17 = (String) pair16.getFirst();
                            Object second16 = pair16.getSecond();
                            if (second16 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Number) second16).intValue()), "putExtra(...)");
                            } else if (second16 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Number) second16).byteValue()), "putExtra(...)");
                            } else if (second16 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Character) second16).charValue()), "putExtra(...)");
                            } else if (second16 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Number) second16).shortValue()), "putExtra(...)");
                            } else if (second16 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Boolean) second16).booleanValue()), "putExtra(...)");
                            } else if (second16 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Number) second16).longValue()), "putExtra(...)");
                            } else if (second16 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Number) second16).floatValue()), "putExtra(...)");
                            } else if (second16 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, ((Number) second16).doubleValue()), "putExtra(...)");
                            } else if (second16 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (String) second16), "putExtra(...)");
                            } else if (second16 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (CharSequence) second16), "putExtra(...)");
                            } else if (second16 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (Parcelable) second16), "putExtra(...)");
                            } else if (second16 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (Serializable) second16), "putExtra(...)");
                            } else if (second16 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (Serializable) second16), "putExtra(...)");
                            } else if (second16 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (Serializable) second16), "putExtra(...)");
                            } else if (second16 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (boolean[]) second16), "putExtra(...)");
                            } else if (second16 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (byte[]) second16), "putExtra(...)");
                            } else if (second16 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (short[]) second16), "putExtra(...)");
                            } else if (second16 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (char[]) second16), "putExtra(...)");
                            } else if (second16 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (int[]) second16), "putExtra(...)");
                            } else if (second16 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (long[]) second16), "putExtra(...)");
                            } else if (second16 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (float[]) second16), "putExtra(...)");
                            } else if (second16 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (double[]) second16), "putExtra(...)");
                            } else if (second16 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (Bundle) second16), "putExtra(...)");
                            } else if (second16 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str17, (Parcelable) second16), "putExtra(...)");
                            } else {
                                Unit unit31 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent16);
                    Unit unit32 = Unit.a;
                }
                break;
            case 17:
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (!companion.getInstance().getLoginStatus()) {
                    this$0.showNeedLoginWhenLoverZone();
                } else if (multiItemEntity instanceof LastLoverSpaceItem) {
                    Logger.Builder builderTag = XLog.tag("LoverSpaceTest");
                    LastLoverSpaceItem.Companion companion2 = LastLoverSpaceItem.INSTANCE;
                    builderTag.i("setupViews2 hasLover:" + companion2.getLoverSpace());
                    UserEntity userEntity = companion2.getUserEntity();
                    String nickName = userEntity != null ? userEntity.getNickName() : null;
                    if (nickName == null || nickName.length() == 0) {
                        userEmail = companion.getInstance().getUserEmail();
                    } else {
                        UserEntity userEntity2 = companion2.getUserEntity();
                        Intrinsics.checkNotNull(userEntity2);
                        userEmail = userEntity2.getNickName();
                    }
                    Pair pair17 = new Pair("mine_name", userEmail);
                    LoverSpaceModel loverSpace = companion2.getLoverSpace();
                    if (loverSpace != null && (json = MoshiUtilsKt.toJson(loverSpace)) != null) {
                        str = json;
                    }
                    List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair17, new Pair("lover_data", str), new Pair(DeleteLoverActivity.HAS_LOVER, Boolean.valueOf(companion2.getLoverSpace() != null))});
                    FragmentActivity activity17 = this$0.getActivity();
                    if (activity17 != null) {
                        ArrayList<Pair> arrayList17 = new ArrayList();
                        if (listListOf != null) {
                            arrayList17.addAll(listListOf);
                        }
                        Intent intent17 = new Intent(activity17, (Class<?>) LoverSpaceActivity.class);
                        for (Pair pair18 : arrayList17) {
                            if (pair18 != null) {
                                String str18 = (String) pair18.getFirst();
                                Object second17 = pair18.getSecond();
                                if (second17 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Number) second17).intValue()), "putExtra(...)");
                                } else if (second17 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Number) second17).byteValue()), "putExtra(...)");
                                } else if (second17 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Character) second17).charValue()), "putExtra(...)");
                                } else if (second17 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Number) second17).shortValue()), "putExtra(...)");
                                } else if (second17 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Boolean) second17).booleanValue()), "putExtra(...)");
                                } else if (second17 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Number) second17).longValue()), "putExtra(...)");
                                } else if (second17 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Number) second17).floatValue()), "putExtra(...)");
                                } else if (second17 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, ((Number) second17).doubleValue()), "putExtra(...)");
                                } else if (second17 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (String) second17), "putExtra(...)");
                                } else if (second17 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (CharSequence) second17), "putExtra(...)");
                                } else if (second17 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (Parcelable) second17), "putExtra(...)");
                                } else if (second17 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (Serializable) second17), "putExtra(...)");
                                } else if (second17 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (Serializable) second17), "putExtra(...)");
                                } else if (second17 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (Serializable) second17), "putExtra(...)");
                                } else if (second17 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (boolean[]) second17), "putExtra(...)");
                                } else if (second17 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (byte[]) second17), "putExtra(...)");
                                } else if (second17 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (short[]) second17), "putExtra(...)");
                                } else if (second17 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (char[]) second17), "putExtra(...)");
                                } else if (second17 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (int[]) second17), "putExtra(...)");
                                } else if (second17 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (long[]) second17), "putExtra(...)");
                                } else if (second17 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (float[]) second17), "putExtra(...)");
                                } else if (second17 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (double[]) second17), "putExtra(...)");
                                } else if (second17 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (Bundle) second17), "putExtra(...)");
                                } else if (second17 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str18, (Parcelable) second17), "putExtra(...)");
                                } else {
                                    Unit unit33 = Unit.a;
                                }
                            }
                        }
                        this$0.startActivity(intent17);
                        Unit unit34 = Unit.a;
                    }
                }
                break;
            case 18:
                FragmentActivity activity18 = this$0.getActivity();
                if (activity18 != null) {
                    ArrayList<Pair> arrayList18 = new ArrayList();
                    Intent intent18 = new Intent(activity18, (Class<?>) PrayDirectionActivity.class);
                    for (Pair pair19 : arrayList18) {
                        if (pair19 != null) {
                            String str19 = (String) pair19.getFirst();
                            Object second18 = pair19.getSecond();
                            if (second18 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Number) second18).intValue()), "putExtra(...)");
                            } else if (second18 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Number) second18).byteValue()), "putExtra(...)");
                            } else if (second18 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Character) second18).charValue()), "putExtra(...)");
                            } else if (second18 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Number) second18).shortValue()), "putExtra(...)");
                            } else if (second18 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Boolean) second18).booleanValue()), "putExtra(...)");
                            } else if (second18 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Number) second18).longValue()), "putExtra(...)");
                            } else if (second18 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Number) second18).floatValue()), "putExtra(...)");
                            } else if (second18 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, ((Number) second18).doubleValue()), "putExtra(...)");
                            } else if (second18 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (String) second18), "putExtra(...)");
                            } else if (second18 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (CharSequence) second18), "putExtra(...)");
                            } else if (second18 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (Parcelable) second18), "putExtra(...)");
                            } else if (second18 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (Serializable) second18), "putExtra(...)");
                            } else if (second18 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (Serializable) second18), "putExtra(...)");
                            } else if (second18 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (Serializable) second18), "putExtra(...)");
                            } else if (second18 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (boolean[]) second18), "putExtra(...)");
                            } else if (second18 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (byte[]) second18), "putExtra(...)");
                            } else if (second18 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (short[]) second18), "putExtra(...)");
                            } else if (second18 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (char[]) second18), "putExtra(...)");
                            } else if (second18 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (int[]) second18), "putExtra(...)");
                            } else if (second18 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (long[]) second18), "putExtra(...)");
                            } else if (second18 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (float[]) second18), "putExtra(...)");
                            } else if (second18 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (double[]) second18), "putExtra(...)");
                            } else if (second18 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (Bundle) second18), "putExtra(...)");
                            } else if (second18 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str19, (Parcelable) second18), "putExtra(...)");
                            } else {
                                Unit unit35 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent18);
                    Unit unit36 = Unit.a;
                }
                break;
            case 19:
                if (!UserConfig.INSTANCE.getInstance().getLoginStatus()) {
                    this$0.showNeedLoginWhenFriendsRanking();
                } else if (multiItemEntity instanceof LastFriendItem) {
                    LastFriendItem.Companion companion3 = LastFriendItem.INSTANCE;
                    List<FriendStepModel> rankList = companion3.getRankList();
                    if (rankList == null || (json2 = MoshiUtilsKt.toJson(rankList)) == null) {
                        json2 = "";
                    }
                    Pair pair20 = new Pair(FriendRankingActivity.RANK_LIST, json2);
                    FriendsViewBean viewBean = companion3.getViewBean();
                    if (viewBean != null && (json3 = MoshiUtilsKt.toJson(viewBean)) != null) {
                        str = json3;
                    }
                    List listListOf2 = CollectionsKt.listOf((Object[]) new Pair[]{pair20, new Pair(FriendRankingActivity.MINE_RANK, str)});
                    FragmentActivity activity19 = this$0.getActivity();
                    if (activity19 != null) {
                        ArrayList<Pair> arrayList19 = new ArrayList();
                        if (listListOf2 != null) {
                            arrayList19.addAll(listListOf2);
                        }
                        Intent intent19 = new Intent(activity19, (Class<?>) FriendRankingActivity.class);
                        for (Pair pair21 : arrayList19) {
                            if (pair21 != null) {
                                String str20 = (String) pair21.getFirst();
                                Object second19 = pair21.getSecond();
                                if (second19 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Number) second19).intValue()), "putExtra(...)");
                                } else if (second19 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Number) second19).byteValue()), "putExtra(...)");
                                } else if (second19 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Character) second19).charValue()), "putExtra(...)");
                                } else if (second19 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Number) second19).shortValue()), "putExtra(...)");
                                } else if (second19 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Boolean) second19).booleanValue()), "putExtra(...)");
                                } else if (second19 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Number) second19).longValue()), "putExtra(...)");
                                } else if (second19 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Number) second19).floatValue()), "putExtra(...)");
                                } else if (second19 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, ((Number) second19).doubleValue()), "putExtra(...)");
                                } else if (second19 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (String) second19), "putExtra(...)");
                                } else if (second19 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (CharSequence) second19), "putExtra(...)");
                                } else if (second19 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (Parcelable) second19), "putExtra(...)");
                                } else if (second19 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (Serializable) second19), "putExtra(...)");
                                } else if (second19 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (Serializable) second19), "putExtra(...)");
                                } else if (second19 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (Serializable) second19), "putExtra(...)");
                                } else if (second19 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (boolean[]) second19), "putExtra(...)");
                                } else if (second19 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (byte[]) second19), "putExtra(...)");
                                } else if (second19 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (short[]) second19), "putExtra(...)");
                                } else if (second19 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (char[]) second19), "putExtra(...)");
                                } else if (second19 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (int[]) second19), "putExtra(...)");
                                } else if (second19 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (long[]) second19), "putExtra(...)");
                                } else if (second19 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (float[]) second19), "putExtra(...)");
                                } else if (second19 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (double[]) second19), "putExtra(...)");
                                } else if (second19 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (Bundle) second19), "putExtra(...)");
                                } else if (second19 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str20, (Parcelable) second19), "putExtra(...)");
                                } else {
                                    Unit unit37 = Unit.a;
                                }
                            }
                        }
                        this$0.startActivity(intent19);
                        Unit unit38 = Unit.a;
                    }
                }
                break;
            case 20:
                FragmentActivity activity20 = this$0.getActivity();
                if (activity20 != null) {
                    ArrayList<Pair> arrayList20 = new ArrayList();
                    Intent intent20 = new Intent(activity20, (Class<?>) MuslimDetailActivity.class);
                    for (Pair pair22 : arrayList20) {
                        if (pair22 != null) {
                            String str21 = (String) pair22.getFirst();
                            Object second20 = pair22.getSecond();
                            if (second20 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Number) second20).intValue()), "putExtra(...)");
                            } else if (second20 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Number) second20).byteValue()), "putExtra(...)");
                            } else if (second20 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Character) second20).charValue()), "putExtra(...)");
                            } else if (second20 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Number) second20).shortValue()), "putExtra(...)");
                            } else if (second20 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Boolean) second20).booleanValue()), "putExtra(...)");
                            } else if (second20 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Number) second20).longValue()), "putExtra(...)");
                            } else if (second20 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Number) second20).floatValue()), "putExtra(...)");
                            } else if (second20 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, ((Number) second20).doubleValue()), "putExtra(...)");
                            } else if (second20 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (String) second20), "putExtra(...)");
                            } else if (second20 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (CharSequence) second20), "putExtra(...)");
                            } else if (second20 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (Parcelable) second20), "putExtra(...)");
                            } else if (second20 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (Serializable) second20), "putExtra(...)");
                            } else if (second20 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (Serializable) second20), "putExtra(...)");
                            } else if (second20 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (Serializable) second20), "putExtra(...)");
                            } else if (second20 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (boolean[]) second20), "putExtra(...)");
                            } else if (second20 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (byte[]) second20), "putExtra(...)");
                            } else if (second20 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (short[]) second20), "putExtra(...)");
                            } else if (second20 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (char[]) second20), "putExtra(...)");
                            } else if (second20 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (int[]) second20), "putExtra(...)");
                            } else if (second20 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (long[]) second20), "putExtra(...)");
                            } else if (second20 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (float[]) second20), "putExtra(...)");
                            } else if (second20 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (double[]) second20), "putExtra(...)");
                            } else if (second20 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (Bundle) second20), "putExtra(...)");
                            } else if (second20 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str21, (Parcelable) second20), "putExtra(...)");
                            } else {
                                Unit unit39 = Unit.a;
                            }
                        }
                    }
                    this$0.startActivity(intent20);
                    Unit unit40 = Unit.a;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$30$lambda$29(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$8(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void locationCallback(double latitude, double longitude) {
        getViewModel().calculateWorshipTime(latitude, longitude);
        float fCalculateQibla = MuslimUtilKt.calculateQibla(latitude, longitude);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setLastQiblaAngle(fCalculateQibla);
        companion.getInstance().save();
        MultipleItemQuickAdapter multipleItemQuickAdapter = this.healthyAdapter;
        MultipleItemQuickAdapter multipleItemQuickAdapter2 = null;
        if (multipleItemQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            multipleItemQuickAdapter = null;
        }
        int i = 0;
        int i2 = -1;
        for (Object obj : multipleItemQuickAdapter.getData()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MultiItemEntity multiItemEntity = (MultiItemEntity) obj;
            if (multiItemEntity instanceof LastQiblaDirectionItem) {
                ((LastQiblaDirectionItem) multiItemEntity).setQiblaAngle(fCalculateQibla);
                i2 = i;
            }
            i = i3;
        }
        if (i2 != -1) {
            MultipleItemQuickAdapter multipleItemQuickAdapter3 = this.healthyAdapter;
            if (multipleItemQuickAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            } else {
                multipleItemQuickAdapter2 = multipleItemQuickAdapter3;
            }
            multipleItemQuickAdapter2.notifyItemChanged(i2 + 1, "muslimV2Time");
        }
    }

    private final void observe() {
        HealthyViewModel viewModel = getViewModel();
        MutableLiveData<WorshipTimeEntity> worshipTimeStatusLD = viewModel.getWorshipTimeStatusLD();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LiveDataExtKt.observeForeverUntil(worshipTimeStatusLD, viewLifecycleOwner, new Observer() { // from class: com.realsil.sdk.bbpro.n6.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyFragment.observe$lambda$4$lambda$1(this.a, (WorshipTimeEntity) obj);
            }
        });
        LiveData<HealthyViewModel.HealthUI> uiState = viewModel.getUiState();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final Function1<HealthyViewModel.HealthUI, Unit> function1 = new Function1<HealthyViewModel.HealthUI, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$observe$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel.HealthUI healthUI) {
                invoke2(healthUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HealthyViewModel.HealthUI healthUI) {
                if (healthUI.getRefreshType() == 1) {
                    SyncStatus.INSTANCE.getGetInstance().setSync(false);
                    FragmentHealthyBinding fragmentHealthyBinding = this.this$0.binding;
                    if (fragmentHealthyBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentHealthyBinding = null;
                    }
                    fragmentHealthyBinding.i.finishRefresh();
                    this.this$0.stopRotationAnimation();
                }
                if (healthUI.getRefreshType() == 3) {
                    if (healthUI.getTotalSteps() != null) {
                        HealthyFragment healthyFragment = this.this$0;
                        Intrinsics.checkNotNull(healthUI);
                        healthyFragment.homePageRefreshTodayData(healthUI);
                        return;
                    }
                    return;
                }
                if (healthUI.getRefreshType() == 4) {
                    if (healthUI.getTotalSteps() != null) {
                        HealthyFragment healthyFragment2 = this.this$0;
                        Intrinsics.checkNotNull(healthUI);
                        healthyFragment2.homePageRefreshTodayData(healthUI);
                    }
                    healthUI.getStepHourData();
                    if (healthUI.getTotalSteps() != null) {
                        StepTotal totalSteps = healthUI.getTotalSteps();
                        Intrinsics.checkNotNull(totalSteps);
                        PreUtil.putInt("com.qc.today_steps", totalSteps.getStep());
                    }
                    new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
                    return;
                }
                if (healthUI.getTotalSteps() != null) {
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    if (companion.getInstance().getDeviceAddressNoClear().length() > 0) {
                        HealthyFragment healthyFragment3 = this.this$0;
                        Intrinsics.checkNotNull(healthUI);
                        healthyFragment3.homePageRefreshTodayData(healthUI);
                        StepTotal totalSteps2 = healthUI.getTotalSteps();
                        Intrinsics.checkNotNull(totalSteps2);
                        PreUtil.putInt("com.qc.today_steps", totalSteps2.getStep());
                        new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
                        companion.getInstance().setLastSyncTodaySteps(new DateUtil().getUnixTimestamp() + ((long) 180));
                        companion.getInstance().save();
                    }
                }
                healthUI.getStepHourData();
                this.this$0.healthyModule();
                this.this$0.getViewModel().syncTodayStepNotification();
            }
        };
        uiState.observe(viewLifecycleOwner2, new Observer() { // from class: com.realsil.sdk.bbpro.n6.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyFragment.observe$lambda$4$lambda$2(function1, obj);
            }
        });
        LiveData<ArrayList<String>> fileDismissStatue = viewModel.getFileDismissStatue();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final Function1<ArrayList<String>, Unit> function12 = new Function1<ArrayList<String>, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$observe$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ArrayList<String> arrayList) {
                invoke2(arrayList);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ArrayList<String> arrayList) {
                Bundle bundle = new Bundle();
                Intrinsics.checkNotNull(arrayList);
                bundle.putString("fileNames", MoshiUtilsKt.toJson(arrayList));
                bundle.putInt("background", 0);
                HealthyFragment healthyFragment = this.this$0;
                FragmentActivity activity = healthyFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) WatchFileDismissActivity.class);
                    intent.setFlags(1);
                    intent.putExtras(bundle);
                    for (Pair pair : arrayList2) {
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
                    healthyFragment.startActivity(intent);
                }
            }
        };
        fileDismissStatue.observe(viewLifecycleOwner3, new Observer() { // from class: com.realsil.sdk.bbpro.n6.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyFragment.observe$lambda$4$lambda$3(function12, obj);
            }
        });
        viewModel.queryInitHealthData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$4$lambda$1(HealthyFragment this$0, WorshipTimeEntity worshipTimeEntity) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (worshipTimeEntity == null) {
            XLog.i("提醒时间查询失败");
        } else if (worshipTimeEntity.isReminded() && worshipTimeEntity.getAdvanceTime() == 100) {
            XLog.i("提醒时间到：11");
            this$0.showMuslimNotificationDialog();
        }
        MultipleItemQuickAdapter multipleItemQuickAdapter = this$0.healthyAdapter;
        MultipleItemQuickAdapter multipleItemQuickAdapter2 = null;
        if (multipleItemQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            multipleItemQuickAdapter = null;
        }
        int i = 0;
        int i2 = -1;
        for (Object obj : multipleItemQuickAdapter.getData()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((MultiItemEntity) obj) instanceof LastMuslimV2Item) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 != -1) {
            MultipleItemQuickAdapter multipleItemQuickAdapter3 = this$0.healthyAdapter;
            if (multipleItemQuickAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            } else {
                multipleItemQuickAdapter2 = multipleItemQuickAdapter3;
            }
            multipleItemQuickAdapter2.notifyItemChanged(i2 + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$4$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$4$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openNotificationSettings(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryTodayMenstruationAndShow(int type, int day) {
        String string = type == 1 ? getString(R.string.qc_muslim_101, String.valueOf(day)) : getString(R.string.qc_muslim_100, String.valueOf(day));
        Intrinsics.checkNotNull(string);
        String string2 = getString(R.string.qc_muslim_85);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        showCmdRemindDialog(string, string2);
    }

    private final void refreshMuslimCardSort() {
        getViewModel().refreshMuslimCardSort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reqSystemLocation$lambda$36(HealthyFragment this$0, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(location, "location");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new HealthyFragment$reqSystemLocation$1$1(this$0, location, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reqSystemLocation$lambda$37(HealthyFragment this$0, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(location, "location");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new HealthyFragment$reqSystemLocation$2$1(this$0, location, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestNewLocationData(final FusedLocationProviderClient fusedLocationClient) {
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setPriority(100);
        locationRequestCreate.setInterval(10000L);
        locationRequestCreate.setFastestInterval(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
        locationRequestCreate.setNumUpdates(1);
        Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "apply(...)");
        try {
            fusedLocationClient.requestLocationUpdates(locationRequestCreate, new LocationCallback() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.requestNewLocationData.1
                @Override // com.google.android.gms.location.LocationCallback
                public void onLocationResult(@NotNull LocationResult locationResult) {
                    Intrinsics.checkNotNullParameter(locationResult, "locationResult");
                    Location lastLocation = locationResult.getLastLocation();
                    Double dValueOf = lastLocation != null ? Double.valueOf(lastLocation.getLatitude()) : null;
                    Double dValueOf2 = lastLocation != null ? Double.valueOf(lastLocation.getLongitude()) : null;
                    XLog.d("Location", "New Latitude: " + dValueOf + ", Longitude: " + dValueOf2);
                    fusedLocationClient.removeLocationUpdates(this);
                    if (lastLocation == null) {
                        String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
                        if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
                            this.reqSystemLocation();
                            return;
                        }
                        XLog.i("获取缓存的定位信息");
                        List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
                        this.locationCallback(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                        return;
                    }
                    XLog.i("保存缓存的定位信息");
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setLastPrayLocation(dValueOf + "," + dValueOf2);
                    companion.getInstance().save();
                }
            }, Looper.getMainLooper());
        } catch (SecurityException e) {
            XLog.e("Location", "Security Exception: " + e.getMessage());
        }
    }

    private final String saveScreenshotToStorage(Bitmap screenshot) {
        FileUtils fileUtils = FileUtils.a;
        File file = new File(fileUtils.getGuideDirFile().getAbsoluteFile(), new DateUtil().getUnixTimestamp() + "screenshot.png");
        String absolutePath = fileUtils.getGuideDirFile().getAbsoluteFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fileUtils.createDirs(absolutePath);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            screenshot.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String absolutePath2 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }

    private final void shareImage(String imagePath) {
        Uri uriForFile = FileProvider.getUriForFile(getActivity(), getActivity().getPackageName() + ".imagePicker.provider", new File(imagePath));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        startActivity(Intent.createChooser(intent, "分享截图到"));
    }

    private final void showChinaOnlyDialog() {
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_battery_china_only);
        CenterDialog centerDialog = this.batteryDialog;
        if (centerDialog != null) {
            Intrinsics.checkNotNull(centerDialog);
            if (centerDialog.isShowing()) {
                XLog.i("battery dialog dismiss");
                return;
            }
        }
        CenterDialog centerDialogCreate = builder.create();
        this.batteryDialog = centerDialogCreate;
        Intrinsics.checkNotNull(centerDialogCreate);
        centerDialogCreate.show();
        CenterDialog centerDialog2 = this.batteryDialog;
        Intrinsics.checkNotNull(centerDialog2);
        View contentView = centerDialog2.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.showChinaOnlyDialog$lambda$47(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showChinaOnlyDialog$lambda$47(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setChinaOnly(true);
        companion.getInstance().save();
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        PermissionUtilKt.requestLocationPermission((FragmentActivity) activity, this$0.new ScanLocationPermissionCallback());
        CenterDialog centerDialog = this$0.batteryDialog;
        Intrinsics.checkNotNull(centerDialog);
        centerDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCmdRemindDialog$lambda$6(FragmentActivity activity, MuslimNotificationDialog dialog) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        if (activity.isFinishing() || activity.getSupportFragmentManager().isStateSaved()) {
            return;
        }
        dialog.show(activity.getSupportFragmentManager(), "cmd_remind_notification");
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
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.showLocationWarningDialog$lambda$41(objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.showLocationWarningDialog$lambda$42(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLocationWarningDialog$lambda$41(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLocationWarningDialog$lambda$42(HealthyFragment this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        if (!StringsKt.equals(Build.BRAND, "oppo", true)) {
            Activity activity = this$0.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            PermissionUtilKt.requestLocationPermission((FragmentActivity) activity, this$0.new LocationPermissionCallback());
        } else if (!AndroidVersion.isAndroid12()) {
            Activity activity2 = this$0.getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            PermissionUtilKt.requestLocationPermission((FragmentActivity) activity2, this$0.new LocationPermissionCallback());
        }
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMuslimNotificationDialog$lambda$5(FragmentActivity activity, MuslimNotificationDialog dialog) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        if (activity.isFinishing() || activity.getSupportFragmentManager().isStateSaved()) {
            return;
        }
        dialog.show(activity.getSupportFragmentManager(), "muslim_notification");
    }

    private final void showNeedLoginWhenFriendsRanking() {
        CommonDialog.Builder builder = new CommonDialog.Builder();
        String string = getString(R.string.friends_text_11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CommonDialog.Builder title = builder.setConfirmMessage(string).hideCancelButton(true).setTitle("");
        String string2 = getString(R.string.friends_text_31);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonDialog commonDialogBuild = title.setContent(string2).build();
        commonDialogBuild.show(getChildFragmentManager(), "dialog_need_login_friends");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.showNeedLoginWhenFriendsRanking.1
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
                HealthyFragment healthyFragment = HealthyFragment.this;
                FragmentActivity activity = healthyFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) LoginActivity.class);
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
                    healthyFragment.startActivity(intent);
                }
            }
        });
    }

    private final void showNeedLoginWhenLoverZone() {
        CommonDialog.Builder builder = new CommonDialog.Builder();
        String string = getString(R.string.friends_text_11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CommonDialog.Builder title = builder.setConfirmMessage(string).hideCancelButton(true).setTitle("");
        String string2 = getString(R.string.friends_text_10);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonDialog commonDialogBuild = title.setContent(string2).build();
        commonDialogBuild.show(getChildFragmentManager(), "dialog_need_login");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.showNeedLoginWhenLoverZone.1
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
                HealthyFragment healthyFragment = HealthyFragment.this;
                FragmentActivity activity = healthyFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) LoginActivity.class);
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
                    healthyFragment.startActivity(intent);
                }
            }
        });
    }

    private final void showNotificationDialog() {
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_notification);
        final CenterDialog centerDialogCreate = builder.create();
        centerDialogCreate.show();
        View contentView = centerDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.showNotificationDialog$lambda$43(centerDialogCreate, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNotificationDialog$lambda$43(CenterDialog centerDialog, HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        centerDialog.dismiss();
        try {
            this$0.startActivityForResult(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"), 100);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
    }

    private final void showPages() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09081(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPermissionWarmingDialog(final List<String> permissions) {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_permission_warming);
        final BottomDialog bottomDialogCreate = builder.create();
        Intrinsics.checkNotNull(bottomDialogCreate);
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.showPermissionWarmingDialog$lambda$39(bottomDialogCreate, this, permissions, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.showPermissionWarmingDialog$lambda$40(bottomDialogCreate, this, permissions, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$39(BottomDialog bottomDialog, HealthyFragment this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity(this$0.getActivity(), (List<String>) permissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$40(BottomDialog bottomDialog, HealthyFragment this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity(this$0.getActivity(), (List<String>) permissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRingBatteryLowDialog() {
        if (System.currentTimeMillis() - this.lastShowBatteryLowDialogTime < 2000) {
            return;
        }
        this.lastShowBatteryLowDialogTime = System.currentTimeMillis();
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_battery_low);
        CenterDialog centerDialog = this.batteryDialog;
        if (centerDialog != null) {
            Intrinsics.checkNotNull(centerDialog);
            if (centerDialog.isShowing()) {
                XLog.i("battery dialog dismiss");
                return;
            }
        }
        CenterDialog centerDialogCreate = builder.create();
        this.batteryDialog = centerDialogCreate;
        Intrinsics.checkNotNull(centerDialogCreate);
        centerDialogCreate.show();
        CenterDialog centerDialog2 = this.batteryDialog;
        Intrinsics.checkNotNull(centerDialog2);
        View contentView = centerDialog2.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.showRingBatteryLowDialog$lambda$46(this.a, view);
            }
        });
        try {
            Object systemService = getActivity().getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            if (!((NotificationManager) systemService).areNotificationsEnabled()) {
                openNotificationSettings(getActivity());
            } else if (!NotificationUtils.c) {
                new NotificationUtils(QJavaApplication.getInstance().getApplication()).initLowBatteryNotification();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRingBatteryLowDialog$lambda$46(HealthyFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setBatteryLow(true);
        companion.getInstance().save();
        CenterDialog centerDialog = this$0.batteryDialog;
        Intrinsics.checkNotNull(centerDialog);
        centerDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCountDownTime() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C09091(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startMuslimRemind(int countDownTime, int timeIndex) {
        Interval intervalFinish;
        Interval interval = this.intervalMuslimRemind;
        if (interval != null) {
            interval.cancel();
        }
        XLog.i("开始朝拜倒计时提醒：" + countDownTime);
        Interval intervalLife$default = Interval.life$default(new Interval(1L, 1L, TimeUnit.SECONDS, (long) countDownTime, 0L, 16, null), (Fragment) this, (Lifecycle.Event) null, 2, (Object) null);
        this.intervalMuslimRemind = intervalLife$default;
        if (intervalLife$default == null || (intervalFinish = intervalLife$default.subscribe(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$startMuslimRemind$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval2, Long l) {
                invoke(interval2, l.longValue());
                return Unit.a;
            }

            public final void invoke(@NotNull Interval subscribe, long j) {
                Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
                MultipleItemQuickAdapter multipleItemQuickAdapter = this.this$0.healthyAdapter;
                MultipleItemQuickAdapter multipleItemQuickAdapter2 = null;
                if (multipleItemQuickAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                    multipleItemQuickAdapter = null;
                }
                int i = (int) j;
                multipleItemQuickAdapter.setCurrentMuslimTimeOffsetTime(i);
                EventBus.getDefault().post(new MuslimCountDownEvent(i));
                MultipleItemQuickAdapter multipleItemQuickAdapter3 = this.this$0.healthyAdapter;
                if (multipleItemQuickAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                    multipleItemQuickAdapter3 = null;
                }
                int i2 = 0;
                int i3 = -1;
                for (Object obj : multipleItemQuickAdapter3.getData()) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (((MultiItemEntity) obj) instanceof LastMuslimV2Item) {
                        i3 = i2;
                    }
                    i2 = i4;
                }
                if (i3 != -1) {
                    MultipleItemQuickAdapter multipleItemQuickAdapter4 = this.this$0.healthyAdapter;
                    if (multipleItemQuickAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                    } else {
                        multipleItemQuickAdapter2 = multipleItemQuickAdapter4;
                    }
                    multipleItemQuickAdapter2.notifyItemChanged(i3 + 1, "muslimV2Time");
                }
                this.this$0.queryCurrentTimeHasRemind();
            }
        }).finish(new HealthyFragment$startMuslimRemind$1$2(timeIndex, this))) == null) {
            return;
        }
        intervalFinish.start();
    }

    private final void startRotationAnimation() {
        if (BleOperateManager.getInstance().isConnected()) {
            ImageView imageView = this.bleStatus;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                imageView = null;
            }
            imageView.setImageDrawable(SkinCompatResources.getDrawable(getActivity(), R.mipmap.ble_connect_sync));
            ImageView imageView3 = this.bleStatus;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
            } else {
                imageView2 = imageView3;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "rotation", 0.0f, 360.0f);
            this.rotationAnimator = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(2000L);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.start();
            }
        }
    }

    private final void startSyncData() {
        FragmentHealthyBinding fragmentHealthyBinding = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        FragmentHealthyBinding fragmentHealthyBinding2 = this.binding;
        if (fragmentHealthyBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentHealthyBinding = fragmentHealthyBinding2;
        }
        if (fragmentHealthyBinding.i.isRefreshing()) {
            return;
        }
        SyncStatus.INSTANCE.getGetInstance().setSync(true);
        fragmentHealthyBinding.i.autoRefresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRotationAnimation() {
        try {
            ImageView imageView = null;
            if (BleOperateManager.getInstance().isConnected()) {
                ImageView imageView2 = this.bleStatus;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                } else {
                    imageView = imageView2;
                }
                imageView.setImageDrawable(SkinCompatResources.getDrawable(getActivity(), R.mipmap.ble_connect));
            } else {
                ImageView imageView3 = this.bleStatus;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                } else {
                    imageView = imageView3;
                }
                imageView.setImageDrawable(SkinCompatResources.getDrawable(getActivity(), R.mipmap.ble_disconnect));
            }
            ObjectAnimator objectAnimator = this.rotationAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final Bitmap takeScreenshot(NestedScrollView nestedScrollView) {
        int childCount = nestedScrollView.getChildCount();
        int height = 0;
        for (int i = 0; i < childCount; i++) {
            height += nestedScrollView.getChildAt(i).getHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nestedScrollView.getWidth(), height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, nestedScrollView.getWidth(), height);
        Paint paint = new Paint();
        paint.setColor(SkinCompatResources.getColor(getActivity(), R.color.color_F9F9F9));
        canvas.drawRect(rect, paint);
        nestedScrollView.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final void tenSecondsRefresh() {
        try {
            getViewModel().syncTodayStepNotification();
        } catch (Exception unused) {
        }
    }

    public final void checkAndShowAlarmRemindDialog() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new C08941(null), 2, null);
    }

    @Nullable
    public final LocationClient getMLocationClient() {
        return this.mLocationClient;
    }

    public final void getMuslimLocation() {
        if (this.mLocationClient == null) {
            this.mLocationClient = new LocationClient(requireContext().getApplicationContext());
        }
        LocationClient locationClient = this.mLocationClient;
        Intrinsics.checkNotNull(locationClient);
        locationClient.registerLocationListener(this.mLocationListener);
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
        locationClientOption.setCoorType(BDLocation.BDLOCATION_COOR_TYPE_GCJ02);
        locationClientOption.setIsNeedAddress(true);
        locationClientOption.setIsNeedLocationDescribe(false);
        locationClientOption.setNeedDeviceDirect(false);
        locationClientOption.setLocationNotify(false);
        locationClientOption.setIgnoreKillProcess(true);
        locationClientOption.setIsNeedLocationDescribe(false);
        locationClientOption.setIsNeedLocationPoiList(false);
        locationClientOption.SetIgnoreCacheException(false);
        locationClientOption.setOpenGnss(true);
        locationClientOption.setIsNeedAltitude(false);
        locationClientOption.isOnceLocation = true;
        locationClientOption.autoNotifyMinTimeInterval = 60000;
        locationClientOption.timeOut = 20000;
        LocationClient locationClient2 = this.mLocationClient;
        if (locationClient2 != null) {
            Intrinsics.checkNotNull(locationClient2);
            locationClient2.setLocOption(locationClientOption);
            LocationClient locationClient3 = this.mLocationClient;
            Intrinsics.checkNotNull(locationClient3);
            locationClient3.stop();
            LocationClient locationClient4 = this.mLocationClient;
            Intrinsics.checkNotNull(locationClient4);
            locationClient4.start();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        MultipleItemQuickAdapter multipleItemQuickAdapter;
        MultipleItemQuickAdapter multipleItemQuickAdapter2;
        super.loadDataOnce();
        this.healthyAdapter = new MultipleItemQuickAdapter(getActivity(), getViewModel().getItemList());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 1);
        MultipleItemQuickAdapter multipleItemQuickAdapter3 = null;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.recycleview_item_footer, (ViewGroup) null);
        View viewInflate2 = LayoutInflater.from(getActivity()).inflate(R.layout.recycleview_item_header, (ViewGroup) null);
        View viewFindViewById = viewInflate2.findViewById(R.id.image_ble_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.bleStatus = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate2.findViewById(R.id.btn_add_device);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.btnAdd = (Button) viewFindViewById2;
        View viewFindViewById3 = viewInflate2.findViewById(R.id.data_no_binding);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.noBinding = (ConstraintLayout) viewFindViewById3;
        ImageView imageView = (ImageView) viewInflate2.findViewById(R.id.to_menu);
        ImageView imageView2 = (ImageView) viewInflate2.findViewById(R.id.image_share);
        View viewFindViewById4 = viewInflate2.findViewById(R.id.show_pages);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.showPage = (Group) viewFindViewById4;
        View viewFindViewById5 = viewInflate2.findViewById(R.id.to_show_page);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.toShowPage = (ImageView) viewFindViewById5;
        FragmentHealthyBinding fragmentHealthyBinding = this.binding;
        if (fragmentHealthyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding = null;
        }
        fragmentHealthyBinding.h.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$8(view);
            }
        });
        ImageView imageView3 = this.toShowPage;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toShowPage");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$10(this.a, view);
            }
        });
        try {
            if (UserConfig.INSTANCE.getInstance().getDeviceName().length() == 0) {
                ConstraintLayout constraintLayout = this.noBinding;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    constraintLayout = null;
                }
                ViewKt.visible(constraintLayout);
            } else {
                ConstraintLayout constraintLayout2 = this.noBinding;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    constraintLayout2 = null;
                }
                ViewKt.gone(constraintLayout2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$11(this.a, view);
            }
        });
        FragmentHealthyBinding fragmentHealthyBinding2 = this.binding;
        if (fragmentHealthyBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding2 = null;
        }
        fragmentHealthyBinding2.n.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$12(this.a, view);
            }
        });
        FragmentHealthyBinding fragmentHealthyBinding3 = this.binding;
        if (fragmentHealthyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding3 = null;
        }
        fragmentHealthyBinding3.q.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$13(this.a, view);
            }
        });
        FragmentHealthyBinding fragmentHealthyBinding4 = this.binding;
        if (fragmentHealthyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding4 = null;
        }
        fragmentHealthyBinding4.p.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$14(this.a, view);
            }
        });
        FragmentHealthyBinding fragmentHealthyBinding5 = this.binding;
        if (fragmentHealthyBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding5 = null;
        }
        fragmentHealthyBinding5.m.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$15(this.a, view);
            }
        });
        FragmentHealthyBinding fragmentHealthyBinding6 = this.binding;
        if (fragmentHealthyBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding6 = null;
        }
        fragmentHealthyBinding6.l.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$16(this.a, view);
            }
        });
        FragmentHealthyBinding fragmentHealthyBinding7 = this.binding;
        if (fragmentHealthyBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding7 = null;
        }
        fragmentHealthyBinding7.k.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$19(this.a, view);
            }
        });
        FragmentHealthyBinding fragmentHealthyBinding8 = this.binding;
        if (fragmentHealthyBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding8 = null;
        }
        fragmentHealthyBinding8.j.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$20(this.a, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$21(this.a, view);
            }
        });
        try {
            if (UserConfig.INSTANCE.getInstance().getDeviceName().length() == 0) {
                ConstraintLayout constraintLayout3 = this.noBinding;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    constraintLayout3 = null;
                }
                ViewKt.visible(constraintLayout3);
            } else {
                ConstraintLayout constraintLayout4 = this.noBinding;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    constraintLayout4 = null;
                }
                ViewKt.gone(constraintLayout4);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Button button = this.btnAdd;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAdd");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$22(this.a, view);
            }
        });
        ImageView imageView4 = this.bleStatus;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
            imageView4 = null;
        }
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$23(this.a, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.healthy_tv_bottom_edit)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n6.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthyFragment.loadDataOnce$lambda$24(this.a, view);
            }
        });
        MultipleItemQuickAdapter multipleItemQuickAdapter4 = this.healthyAdapter;
        if (multipleItemQuickAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            multipleItemQuickAdapter = null;
        } else {
            multipleItemQuickAdapter = multipleItemQuickAdapter4;
        }
        Intrinsics.checkNotNull(viewInflate);
        BaseQuickAdapter.addFooterView$default(multipleItemQuickAdapter, viewInflate, 0, 0, 6, null);
        MultipleItemQuickAdapter multipleItemQuickAdapter5 = this.healthyAdapter;
        if (multipleItemQuickAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            multipleItemQuickAdapter2 = null;
        } else {
            multipleItemQuickAdapter2 = multipleItemQuickAdapter5;
        }
        Intrinsics.checkNotNull(viewInflate2);
        BaseQuickAdapter.addHeaderView$default(multipleItemQuickAdapter2, viewInflate2, 0, 0, 6, null);
        final FragmentHealthyBinding fragmentHealthyBinding9 = this.binding;
        if (fragmentHealthyBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding9 = null;
        }
        fragmentHealthyBinding9.f.setLayoutManager(gridLayoutManager);
        MyRecycleView myRecycleView = fragmentHealthyBinding9.f;
        MultipleItemQuickAdapter multipleItemQuickAdapter6 = this.healthyAdapter;
        if (multipleItemQuickAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            multipleItemQuickAdapter6 = null;
        }
        myRecycleView.setAdapter(multipleItemQuickAdapter6);
        fragmentHealthyBinding9.i.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.n6.h0
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                HealthyFragment.loadDataOnce$lambda$26$lambda$25(this.a, fragmentHealthyBinding9, refreshLayout);
            }
        });
        MultipleItemQuickAdapter multipleItemQuickAdapter7 = this.healthyAdapter;
        if (multipleItemQuickAdapter7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            multipleItemQuickAdapter7 = null;
        }
        LiveData<MeasureBean> clickType = multipleItemQuickAdapter7.getClickType();
        final Function1<MeasureBean, Unit> function1 = new Function1<MeasureBean, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.loadDataOnce.16
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MeasureBean measureBean) {
                invoke2(measureBean);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MeasureBean measureBean) {
                measureBean.getStart();
                if (measureBean.getType() == 8) {
                    if (!HealthyFragment.this.sportRunning) {
                        HealthyFragment.this.sportRunning = false;
                        HealthyFragment healthyFragment = HealthyFragment.this;
                        FragmentActivity activity = healthyFragment.getActivity();
                        if (activity != null) {
                            ArrayList<Pair> arrayList = new ArrayList();
                            Intent intent = new Intent(activity, (Class<?>) SportGoActivity.class);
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
                            healthyFragment.startActivity(intent);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    HealthyFragment healthyFragment2 = HealthyFragment.this;
                    bundle.putInt("sportType", healthyFragment2.sportType);
                    bundle.putInt("sportStatus", healthyFragment2.sportStatus);
                    bundle.putInt("running", -1);
                    HealthyFragment.this.sportRunning = false;
                    HealthyFragment healthyFragment3 = HealthyFragment.this;
                    FragmentActivity activity2 = healthyFragment3.getActivity();
                    if (activity2 != null) {
                        ArrayList<Pair> arrayList2 = new ArrayList();
                        Intent intent2 = new Intent(activity2, (Class<?>) SportRunningActivity.class);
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
                        healthyFragment3.startActivity(intent2);
                    }
                }
            }
        };
        clickType.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n6.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyFragment.loadDataOnce$lambda$27(function1, obj);
            }
        });
        MultipleItemQuickAdapter multipleItemQuickAdapter8 = this.healthyAdapter;
        if (multipleItemQuickAdapter8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
        } else {
            multipleItemQuickAdapter3 = multipleItemQuickAdapter8;
        }
        multipleItemQuickAdapter3.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.n6.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HealthyFragment.loadDataOnce$lambda$28(this.a, baseQuickAdapter, view, i);
            }
        });
        observe();
        getViewModel().syncTodayStepNotification();
        try {
            if (BleOperateManager.getInstance().isConnected()) {
                startSyncData();
            }
        } catch (Exception unused) {
        }
        this.handler.postDelayed(this.tenSecondsRefreshRunnable, 0L);
        DeviceViewModel deviceViewModel = getDeviceViewModel();
        deviceViewModel.init();
        LiveData<DeviceViewModel.DeviceFragmentUI> uiState = deviceViewModel.getUiState();
        final Function1<DeviceViewModel.DeviceFragmentUI, Unit> function12 = new Function1<DeviceViewModel.DeviceFragmentUI, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$loadDataOnce$18$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceViewModel.DeviceFragmentUI deviceFragmentUI) {
                invoke2(deviceFragmentUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceViewModel.DeviceFragmentUI deviceFragmentUI) {
                HealthyFragment healthyFragment;
                FragmentActivity activity;
                if (deviceFragmentUI.getRefreshType() == 2 && BleOperateManager.getInstance().isConnected() && deviceFragmentUI.getDfuType() == 2 && (activity = (healthyFragment = this.this$0).getActivity()) != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) DeviceFirmwareUpdateActivity.class);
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
                    healthyFragment.startActivity(intent);
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n6.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyFragment.loadDataOnce$lambda$30$lambda$29(function12, obj);
            }
        });
        showPages();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100) {
            isNotificationListenerEnabled();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentHealthyBinding fragmentHealthyBindingInflate = FragmentHealthyBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentHealthyBindingInflate, "inflate(...)");
        this.binding = fragmentHealthyBindingInflate;
        EventBus.getDefault().register(this);
        FragmentHealthyBinding fragmentHealthyBinding = this.binding;
        if (fragmentHealthyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding = null;
        }
        return fragmentHealthyBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BleOperateManager.getInstance().removeOutDeviceListener(100);
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            XLog.i("----hidden---");
            this.handler.removeCallbacks(this.tenSecondsRefreshRunnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        boolean z = messageEvent instanceof RefreshEvent;
        if (z && !Intrinsics.areEqual(HealthyFragment.class, ((RefreshEvent) messageEvent).getActivityClass())) {
            this.handler.removeCallbacks(this.tenSecondsRefreshRunnable);
        }
        ImageView imageView = null;
        Group group = null;
        ConstraintLayout constraintLayout = null;
        if (z && Intrinsics.areEqual(HealthyFragment.class, ((RefreshEvent) messageEvent).getActivityClass())) {
            this.handler.removeCallbacks(this.tenSecondsRefreshRunnable);
            this.handler.postDelayed(this.tenSecondsRefreshRunnable, 10000L);
            if (BleOperateManager.getInstance().isConnected()) {
                ImageView imageView2 = this.bleStatus;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                    imageView2 = null;
                }
                imageView2.setImageResource(R.mipmap.ble_connect);
            } else {
                ImageView imageView3 = this.bleStatus;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                    imageView3 = null;
                }
                imageView3.setImageResource(R.mipmap.ble_disconnect);
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setLastSyncTodaySteps(0L);
                companion.getInstance().save();
            }
            healthyModule();
            try {
                if (UserConfig.INSTANCE.getInstance().getDeviceName().length() == 0) {
                    ConstraintLayout constraintLayout2 = this.noBinding;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                        constraintLayout2 = null;
                    }
                    ViewKt.visible(constraintLayout2);
                } else {
                    ConstraintLayout constraintLayout3 = this.noBinding;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                        constraintLayout3 = null;
                    }
                    ViewKt.gone(constraintLayout3);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (messageEvent instanceof DeviceUnitEvent ? true : messageEvent instanceof HealthItemRefreshEvent ? true : messageEvent instanceof MuslimDataDeleteEvent) {
            getViewModel().queryNotificationHealthData();
            healthyModule();
            return;
        }
        if (messageEvent instanceof BatteryLowEvent) {
            try {
                String battery = UserConfig.INSTANCE.getInstance().getBattery();
                if (battery != null) {
                    int i = Integer.parseInt(battery);
                    if (1 > i || i >= 20) {
                        z = false;
                    }
                    if (z) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C08971(null), 3, null);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (messageEvent instanceof FinishFirstSettingEvent) {
            getViewModel().queryNotificationHealthData();
            healthyModule();
            return;
        }
        if (messageEvent instanceof BluetoothSyncEvent) {
            UserConfig.Companion companion2 = UserConfig.INSTANCE;
            if (!companion2.getInstance().getBindDevice()) {
                companion2.getInstance().setBindDevice(true);
                companion2.getInstance().save();
            }
            startSyncData();
            return;
        }
        if (messageEvent instanceof BluetoothInitDeviceEvent) {
            getViewModel().insertOrReplaceDevice();
            return;
        }
        if (messageEvent instanceof MuslimWorshipSupportEvent) {
            calculateWorshipTimeByLocationAndDate();
            calcPhoneDirection();
            return;
        }
        if (messageEvent instanceof RefreshMuslimCardEvent) {
            refreshMuslimCardSort();
            return;
        }
        if (messageEvent instanceof DeviceFunctionEvent) {
            UserConfig.Companion companion3 = UserConfig.INSTANCE;
            if (companion3.getInstance().getShowBindGuideDialog()) {
                return;
            }
            try {
                companion3.getInstance().setShowBindGuideDialog(true);
                companion3.getInstance().save();
                String supportCs = companion3.getInstance().getSupportCs();
                XLog.i(supportCs);
                if ((supportCs.length() > 0) == true) {
                    JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<List<? extends SupportCsResp>>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$onMessageEvent$$inlined$fromJson$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                    List list = (List) jsonAdapterAdapter.fromJson(supportCs);
                    if (list != null) {
                        Iterator it = list.iterator();
                        byte b = true;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            SupportCsResp supportCsResp = (SupportCsResp) it.next();
                            String hardVersion = supportCsResp.getHardVersion();
                            UserConfig.Companion companion4 = UserConfig.INSTANCE;
                            if (Intrinsics.areEqual(hardVersion, companion4.getInstance().getHwVersion()) && StringsKt.startsWith$default(companion4.getInstance().getDeviceName(), supportCsResp.getDeviceName(), false, 2, (Object) null)) {
                                if (!companion4.getInstance().getIsBindBand() && !Intrinsics.areEqual(companion4.getInstance().getTouchGuideMac(), companion4.getInstance().getDeviceAddressNoClear())) {
                                    companion4.getInstance().setTouchGuideMac(companion4.getInstance().getDeviceAddressNoClear());
                                    companion4.getInstance().save();
                                    DialogPager dialogPager = new DialogPager();
                                    dialogPager.show(getChildFragmentManager(), "dialog_pager");
                                    dialogPager.setDialogDismissListener(new OnDialogDismissListener() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.onMessageEvent.2
                                        @Override // com.qcwireless.smart.ui.mine.chat.dialog.OnDialogDismissListener
                                        public void onClose() {
                                            XLog.i("99999---GuideDialogPager-");
                                            String deviceSupportList = UserConfig.INSTANCE.getInstance().getDeviceSupportList();
                                            XLog.i(deviceSupportList);
                                            if (deviceSupportList.length() > 0) {
                                                JsonAdapter jsonAdapterAdapter2 = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$onMessageEvent$2$onClose$$inlined$fromJson$1
                                                }.getType());
                                                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
                                                DeviceFunctionSupport deviceFunctionSupport = (DeviceFunctionSupport) jsonAdapterAdapter2.fromJson(deviceSupportList);
                                                Intrinsics.checkNotNull(deviceFunctionSupport);
                                                if (deviceFunctionSupport.getSupportTouch()) {
                                                    new GuideDialogPager().show(HealthyFragment.this.getChildFragmentManager(), "guideDialog");
                                                }
                                            }
                                        }
                                    });
                                    b = false;
                                    break;
                                }
                                b = false;
                            }
                        }
                        if (b == true) {
                            UserConfig.Companion companion5 = UserConfig.INSTANCE;
                            XLog.i("99999---GuideDialogPager-" + companion5.getInstance().getTouchGuideMac());
                            XLog.i("99999---GuideDialogPager-" + companion5.getInstance().getDeviceAddressNoClear());
                            if (Intrinsics.areEqual(companion5.getInstance().getTouchGuideMac(), companion5.getInstance().getDeviceAddressNoClear())) {
                                return;
                            }
                            companion5.getInstance().setTouchGuideMac(companion5.getInstance().getDeviceAddressNoClear());
                            companion5.getInstance().save();
                            String deviceSupportList = companion5.getInstance().getDeviceSupportList();
                            XLog.i(deviceSupportList);
                            if (deviceSupportList.length() <= 0) {
                                z = false;
                            }
                            if (z) {
                                JsonAdapter jsonAdapterAdapter2 = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$onMessageEvent$$inlined$fromJson$2
                                }.getType());
                                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
                                DeviceFunctionSupport deviceFunctionSupport = (DeviceFunctionSupport) jsonAdapterAdapter2.fromJson(deviceSupportList);
                                Intrinsics.checkNotNull(deviceFunctionSupport);
                                if (deviceFunctionSupport.getSupportTouch()) {
                                    new GuideDialogPager().show(getChildFragmentManager(), "guideDialog");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        if (messageEvent instanceof BluetoothEvent) {
            if (((BluetoothEvent) messageEvent).getConnect()) {
                try {
                    ConstraintLayout constraintLayout4 = this.noBinding;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                        constraintLayout4 = null;
                    }
                    ViewKt.gone(constraintLayout4);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                ImageView imageView4 = this.bleStatus;
                if (imageView4 != null) {
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                    } else {
                        imageView = imageView4;
                    }
                    imageView.setImageResource(R.mipmap.ble_connect);
                    return;
                }
                return;
            }
            FileHandle.getInstance().clearCallback();
            FragmentHealthyBinding fragmentHealthyBinding = this.binding;
            if (fragmentHealthyBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentHealthyBinding = null;
            }
            fragmentHealthyBinding.i.finishRefresh();
            stopRotationAnimation();
            this.muslimRefresh = false;
            this.muslimTemp = 0;
            ImageView imageView5 = this.bleStatus;
            if (imageView5 != null) {
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                    imageView5 = null;
                }
                imageView5.setImageResource(R.mipmap.ble_disconnect);
                UserConfig.Companion companion6 = UserConfig.INSTANCE;
                companion6.getInstance().setLastSyncTodaySteps(0L);
                companion6.getInstance().save();
            }
            try {
                MultipleItemQuickAdapter multipleItemQuickAdapter = this.healthyAdapter;
                if (multipleItemQuickAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                    multipleItemQuickAdapter = null;
                }
                multipleItemQuickAdapter.removeMeasure();
                if (UserConfig.INSTANCE.getInstance().getDeviceAddress().length() != 0) {
                    z = false;
                }
                if (!z) {
                    ConstraintLayout constraintLayout5 = this.noBinding;
                    if (constraintLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    } else {
                        constraintLayout = constraintLayout5;
                    }
                    ViewKt.gone(constraintLayout);
                    return;
                }
                ConstraintLayout constraintLayout6 = this.noBinding;
                if (constraintLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    constraintLayout6 = null;
                }
                ViewKt.visible(constraintLayout6);
                Group group2 = this.showPage;
                if (group2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showPage");
                } else {
                    group = group2;
                }
                ViewKt.gone(group);
                return;
            } catch (Exception e5) {
                e5.printStackTrace();
                return;
            }
        }
        if (messageEvent instanceof ManualRefreshEvent ? true : messageEvent instanceof TodayDataSyncEvent) {
            XLog.i("---ManualRefreshEvent");
            healthyModule();
            return;
        }
        if (messageEvent instanceof WatchFaceDownloadEvent) {
            UserConfig.Companion companion7 = UserConfig.INSTANCE;
            if (companion7.getInstance().getLoginStatus()) {
                return;
            }
            if (companion7.getInstance().getUserToken().length() == 0) {
                getViewModel().getTokenNotLogin();
                return;
            }
            return;
        }
        try {
            if (messageEvent instanceof DeviceSyncTodayStepsEvent) {
                if (getActivity() instanceof MainActivity) {
                    getViewModel().syncTodayStepNotification();
                    return;
                } else if (UserConfig.INSTANCE.getInstance().getLastSyncTodaySteps() < new DateUtil().getUnixTimestamp()) {
                    XLog.i("三分钟限制");
                    return;
                } else {
                    getViewModel().syncTodayStepNotification();
                    return;
                }
            }
            if (!(messageEvent instanceof LoginSuccessEvent)) {
                if (!(messageEvent instanceof UnbindDeviceEvent)) {
                    if (messageEvent instanceof DeviceSyncTodayStepsAndDetailEvent) {
                        getViewModel().queryStepAndDetail();
                        return;
                    } else {
                        boolean z2 = messageEvent instanceof RingStepUpdateEvent;
                        return;
                    }
                }
                Interval interval = this.intervalMuslimRemind;
                if (interval != null) {
                    interval.cancel();
                    Unit unit = Unit.a;
                    return;
                }
                return;
            }
            if (((LoginSuccessEvent) messageEvent).getLoginType() != 1 || (activity = getActivity()) == null) {
                return;
            }
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) QcChatActivity.class);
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
                        Unit unit2 = Unit.a;
                    }
                }
            }
            startActivity(intent);
            Unit unit3 = Unit.a;
        } catch (Exception unused) {
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onModifyWorshipTime(@NotNull RefreshWorshipTimeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBus.getDefault().post(new MuslimTimeCalcSuccessEvent());
        XLog.i("时间重新worshipTimeCalculateSuccessLD onModifyWorshipTime");
        getViewModel().getWorshipTimeCalculateSuccessLD().postValue(Boolean.TRUE);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.handler.removeCallbacks(this.tenSecondsRefreshRunnable);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        super.onResume();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (!companion.getInstance().getLoginStatus() && companion.getInstance().getUserToken().length() == 0) {
            getViewModel().getTokenNotLogin();
        }
        if (!BleOperateManager.getInstance().isConnected()) {
            ThreadManager.getInstance().wakeUpNotWait();
        }
        try {
            if (companion.getInstance().getDeviceName().length() == 0) {
                ConstraintLayout constraintLayout = this.noBinding;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    constraintLayout = null;
                }
                ViewKt.visible(constraintLayout);
            } else {
                ConstraintLayout constraintLayout2 = this.noBinding;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noBinding");
                    constraintLayout2 = null;
                }
                ViewKt.gone(constraintLayout2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (BleOperateManager.getInstance().isConnected()) {
            ImageView imageView = this.bleStatus;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                imageView = null;
            }
            imageView.setImageResource(R.mipmap.ble_connect);
        } else {
            FragmentHealthyBinding fragmentHealthyBinding = this.binding;
            if (fragmentHealthyBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentHealthyBinding = null;
            }
            if (fragmentHealthyBinding.i.isRefreshing()) {
                FragmentHealthyBinding fragmentHealthyBinding2 = this.binding;
                if (fragmentHealthyBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentHealthyBinding2 = null;
                }
                fragmentHealthyBinding2.i.finishRefresh();
                stopRotationAnimation();
            }
            ImageView imageView2 = this.bleStatus;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleStatus");
                imageView2 = null;
            }
            imageView2.setImageResource(R.mipmap.ble_disconnect);
        }
        this.handler.removeCallbacks(this.tenSecondsRefreshRunnable);
        this.handler.postDelayed(this.tenSecondsRefreshRunnable, 10000L);
        try {
            if (BleOperateManager.getInstance().isConnected() && UserConfig.INSTANCE.getInstance().getLastTenMinSyncTime() < new DateUtil().getUnixTimestamp()) {
                startSyncData();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        XLog.i("-----onResume--------");
        this.deviceNotifyListener = new MyDeviceNotifyListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyDeviceNotifyListener myDeviceNotifyListener = this.deviceNotifyListener;
        if (myDeviceNotifyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceNotifyListener");
            myDeviceNotifyListener = null;
        }
        bleOperateManager.addOutDeviceListener(100, myDeviceNotifyListener);
        BleOperateManager.getInstance().addSportDeviceListener(120, this.mySportDeviceNotifyListener);
        getViewModel().queryNotificationHealthData();
        healthyModule();
        String battery = UserConfig.INSTANCE.getInstance().getBattery();
        if (battery != null && 1 <= (i = Integer.parseInt(battery)) && i < 20) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C08981(null), 3, null);
        }
        final RingStepUpdateEvent ringStepUpdateEvent = (RingStepUpdateEvent) EventBus.getDefault().getStickyEvent(RingStepUpdateEvent.class);
        if (ringStepUpdateEvent != null) {
            ThreadExtKt.ktxRunOnUiDelay(this, 100L, new Function1<HealthyFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.onResume.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(HealthyFragment healthyFragment) {
                    invoke2(healthyFragment);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull HealthyFragment ktxRunOnUiDelay) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUiDelay, "$this$ktxRunOnUiDelay");
                    ktxRunOnUiDelay.deviceNotification(ringStepUpdateEvent.getStep(), ringStepUpdateEvent.getDistance(), ringStepUpdateEvent.getCalorie());
                }
            });
            EventBus.getDefault().removeStickyEvent(ringStepUpdateEvent);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        XLog.i("----------onStop");
        try {
            MultipleItemQuickAdapter multipleItemQuickAdapter = this.healthyAdapter;
            if (multipleItemQuickAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                multipleItemQuickAdapter = null;
            }
            multipleItemQuickAdapter.removeMeasure();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.handler.removeCallbacks(this.tenSecondsRefreshRunnable);
    }

    public final void queryCurrentTimeHasRemind() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        if (this.lastMinute != i2) {
            this.lastMinute = i2;
            XLog.i("一分钟监测一次礼拜提醒：" + i2);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new C09001(i, i2, this, null), 2, null);
        }
    }

    @NotNull
    public final Flow<Integer> queryTodayStatus() {
        return FlowKt.flowOn(FlowKt.m1614catch(FlowKt.onStart(FlowKt.flow(new C09011(null)), new C09022(null)), new AnonymousClass3(null)), Dispatchers.getIO());
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})
    public final void reqSystemLocation() {
        XLog.i("无法获取位置信息,请求系统定位");
        Object systemService = requireContext().getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        if (locationManager.isProviderEnabled("gps")) {
            locationManager.requestLocationUpdates("gps", DeviceOrientationRequest.OUTPUT_PERIOD_FAST, 10.0f, new LocationListener() { // from class: com.realsil.sdk.bbpro.n6.u
                @Override // android.location.LocationListener
                public final void onLocationChanged(Location location) {
                    HealthyFragment.reqSystemLocation$lambda$36(this.a, location);
                }
            });
        } else {
            locationManager.requestLocationUpdates("network", DeviceOrientationRequest.OUTPUT_PERIOD_FAST, 10.0f, new LocationListener() { // from class: com.realsil.sdk.bbpro.n6.v
                @Override // android.location.LocationListener
                public final void onLocationChanged(Location location) {
                    HealthyFragment.reqSystemLocation$lambda$37(this.a, location);
                }
            });
        }
    }

    public final void saveOneTestHeartToDB(int heart) {
        HeartRateDetailRepository.INSTANCE.getGetInstance().saveManualHeartRate(new DateUtil().getUnixTimestamp(), heart);
    }

    public final void sendPhoneStatus() {
        QCApplication.Companion companion = QCApplication.INSTANCE;
        PhoneStillTime phoneStillTime = new PhoneStillTime(companion.getGetInstance().getScreenOn(), companion.getGetInstance().getStillTime());
        if (companion.getGetInstance().getStillTime() > 5) {
            companion.getGetInstance().setScreenOn(false);
        } else {
            companion.getGetInstance().setScreenOn(true);
        }
        XLog.i(companion.getGetInstance().getScreenOn() + "-----" + companion.getGetInstance().getStillTime());
        FileUtils fileUtils = FileUtils.a;
        String str = new DateUtil().getY_M_D_H_M_S() + ":" + companion.getGetInstance().getScreenOn() + "-----" + companion.getGetInstance().getStillTime() + "---" + ByteUtil.bytesToString(phoneStillTime.getData());
        String absolutePath = fileUtils.getLogDirFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fileUtils.writeToFile(str, absolutePath, new DateUtil().getY_M_D() + "_sleep.txt");
        CommandHandle.getInstance().executeReqCmdNoCallback(phoneStillTime);
    }

    public final void setMLocationClient(@Nullable LocationClient locationClient) {
        this.mLocationClient = locationClient;
    }

    public final void showCmdRemindDialog(@NotNull String content, @NotNull String title) {
        View decorView;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        MuslimNotificationDialog.Builder builder = new MuslimNotificationDialog.Builder();
        String string = getString(R.string.qc_muslim_13);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final MuslimNotificationDialog muslimNotificationDialogBuild = builder.setConfirmMessage(string).setTitle(title).setContent(content).build();
        Activity activity = ActivityHelper.a.topActivity();
        final FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        if (fragmentActivity.getSupportFragmentManager().isStateSaved()) {
            Window window = fragmentActivity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.post(new Runnable() { // from class: com.realsil.sdk.bbpro.n6.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        HealthyFragment.showCmdRemindDialog$lambda$6(fragmentActivity, muslimNotificationDialogBuild);
                    }
                });
            }
        } else {
            muslimNotificationDialogBuild.show(fragmentActivity.getSupportFragmentManager(), "cmd_remind_notification");
        }
        muslimNotificationDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.showCmdRemindDialog.2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }
        });
        try {
            Object systemService = fragmentActivity.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            if (((NotificationManager) systemService).areNotificationsEnabled()) {
                new NotificationUtils(QJavaApplication.getInstance().getApplication()).initCmdNotification(title, content);
            } else {
                openNotificationSettings(fragmentActivity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void showMuslimNotificationDialog() {
        View decorView;
        if (System.currentTimeMillis() - this.lastShowMuslimNotificationTime < 60000) {
            return;
        }
        this.lastShowMuslimNotificationTime = System.currentTimeMillis();
        MuslimNotificationDialog.Builder builder = new MuslimNotificationDialog.Builder();
        String string = getString(R.string.qc_muslim_13);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MuslimNotificationDialog.Builder confirmMessage = builder.setConfirmMessage(string);
        String string2 = getString(R.string.qc_muslim_14);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        MuslimNotificationDialog.Builder title = confirmMessage.setTitle(string2);
        String string3 = getString(R.string.qc_muslim_15);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        final MuslimNotificationDialog muslimNotificationDialogBuild = title.setContent(string3).build();
        Activity activity = ActivityHelper.a.topActivity();
        final FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        if (fragmentActivity.getSupportFragmentManager().isStateSaved()) {
            Window window = fragmentActivity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.post(new Runnable() { // from class: com.realsil.sdk.bbpro.n6.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        HealthyFragment.showMuslimNotificationDialog$lambda$5(fragmentActivity, muslimNotificationDialogBuild);
                    }
                });
            }
        } else {
            muslimNotificationDialogBuild.show(fragmentActivity.getSupportFragmentManager(), "muslim_notification");
        }
        muslimNotificationDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.showMuslimNotificationDialog.2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }
        });
        try {
            Object systemService = fragmentActivity.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            if (!((NotificationManager) systemService).areNotificationsEnabled()) {
                openNotificationSettings(fragmentActivity);
            } else if (!NotificationUtils.c) {
                new NotificationUtils(QJavaApplication.getInstance().getApplication()).initMuslinWorshipNotification();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void syncHealthDataToFit() {
        String country = Locale.getDefault().getCountry();
        if (UserConfig.INSTANCE.getInstance().getGoogleFit()) {
            Intrinsics.checkNotNull(country);
            if (StringsKt.contains$default((CharSequence) country, (CharSequence) "CN", false, 2, (Object) null)) {
                return;
            }
            try {
                GoogleFitSync.Companion companion = GoogleFitSync.INSTANCE;
                GoogleFitSync getInstance = companion.getGetInstance();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                getInstance.init(contextRequireContext);
                companion.getGetInstance().syncGoogleFit();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
