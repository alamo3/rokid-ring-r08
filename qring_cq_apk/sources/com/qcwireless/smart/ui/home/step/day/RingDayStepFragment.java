package com.qcwireless.smart.ui.home.step.day;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.BDLocation;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener;
import com.oudmon.ble.base.communication.rsp.DeviceNotifyRsp;
import com.oudmon.ble.base.communication.rsp.ReadDetailSportDataRsp;
import com.oudmon.ble.base.communication.rsp.TodaySportDataRsp;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.FinishFirstSettingEvent;
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RingStepUpdateEvent;
import com.qcwireless.smart.base.event.ShareEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentDayStepRingBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.entity.SportPlusDetail;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QStepBarChart;
import com.qcwireless.smart.ui.base.view.RingCalorieBarChart;
import com.qcwireless.smart.ui.base.view.RingDistanceBarChart;
import com.qcwireless.smart.ui.base.view.StepDataBean;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import com.qcwireless.smart.ui.home.sport.SportActivity;
import com.qcwireless.smart.ui.home.step.StepActivity;
import com.qcwireless.smart.ui.home.step.StepScoreActivity;
import com.qcwireless.smart.ui.home.step.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.home.step.adapter.WeekDaySelectAdapter;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel;
import com.qcwireless.smart.ui.home.step.day.RingDayStepFragment;
import com.qcwireless.smart.ui.mine.goal.GoalSettingActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.math.MathKt;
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
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 V2\u00020\u0001:\u0004WXYZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J-\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0003J\u0017\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0003R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\u00060KR\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006["}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/widget/TextView;", "view", "", "textView", "(Landroid/widget/TextView;)V", "syncTodayStep", "", "step", "", "distanceSource", "distance", "", "calorie", "queryTarget", "(Ljava/lang/String;FLjava/lang/String;I)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "daySportPlusDetail", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "calcScore", "(I)V", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroid/graphics/Bitmap;", "takeScreenshot", "(Landroidx/core/widget/NestedScrollView;)Landroid/graphics/Bitmap;", "screenshot", "saveScreenshotToStorage", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "imagePath", "shareImage", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentDayStepRingBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentDayStepRingBinding;", "binding", "Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel;", "viewModel", "Ljava/text/DecimalFormat;", "c", "Ljava/text/DecimalFormat;", "df", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "Lcom/qcwireless/smart/ui/home/step/adapter/WeekDaySelectAdapter;", "e", "Lcom/qcwireless/smart/ui/home/step/adapter/WeekDaySelectAdapter;", "tagAdapter", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$MyDeviceNotifyListener;", "f", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$MyDeviceNotifyListener;", "deviceNotifyListener", "g", "I", "currStep", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "h", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "target", "i", "Companion", "MyDeviceNotifyListener", "MyTouchListener", "RecyclerViewSwipeListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRingDayStepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RingDayStepFragment.kt\ncom/qcwireless/smart/ui/home/step/day/RingDayStepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,884:1\n54#2,3:885\n29#3,9:888\n38#3,2:898\n86#3,38:900\n40#3:938\n29#3,9:939\n38#3,2:949\n86#3,38:951\n40#3:989\n29#3,9:990\n38#3,2:1000\n86#3,38:1002\n40#3:1040\n29#3,9:1041\n38#3,2:1051\n86#3,38:1053\n40#3:1091\n1#4:897\n1#4:948\n1#4:999\n1#4:1050\n*S KotlinDebug\n*F\n+ 1 RingDayStepFragment.kt\ncom/qcwireless/smart/ui/home/step/day/RingDayStepFragment\n*L\n99#1:885,3\n243#1:888,9\n243#1:898,2\n243#1:900,38\n243#1:938\n326#1:939,9\n326#1:949,2\n326#1:951,38\n326#1:989\n329#1:990,9\n329#1:1000,2\n329#1:1002,38\n329#1:1040\n335#1:1041,9\n335#1:1051,2\n335#1:1053,38\n335#1:1091\n243#1:897\n326#1:948\n329#1:999\n335#1:1050\n*E\n"})
public final class RingDayStepFragment extends BaseFragment {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentDayStepRingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DecimalFormat df;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public WeekDaySelectAdapter tagAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public MyDeviceNotifyListener deviceNotifyListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int currStep;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public TargetEntity target;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RingDayStepFragment newInstance() {
            return new RingDayStepFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener extends DeviceNotifyListener {
        public MyDeviceNotifyListener() {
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
                        if (resultEntity.getDataType() == 18) {
                            XLog.i(ByteUtil.bytesToString(resultEntity.getLoadData()));
                            final int iBytes2Int = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[1], resultEntity.getLoadData()[2], resultEntity.getLoadData()[3]});
                            final int iBytes2Int2 = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[4], resultEntity.getLoadData()[5], resultEntity.getLoadData()[6]});
                            final int iBytes2Int3 = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[7], resultEntity.getLoadData()[8], resultEntity.getLoadData()[9]});
                            EventBus.getDefault().postSticky(new RingStepUpdateEvent(iBytes2Int, iBytes2Int3, iBytes2Int2));
                            try {
                                final RingDayStepFragment ringDayStepFragment = RingDayStepFragment.this;
                                ThreadExtKt.ktxRunOnUi(this, new Function1<MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$MyDeviceNotifyListener$onDataResponse$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment.MyDeviceNotifyListener myDeviceNotifyListener) {
                                        invoke2(myDeviceNotifyListener);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull RingDayStepFragment.MyDeviceNotifyListener ktxRunOnUi) {
                                        String strValueOf;
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        if (ringDayStepFragment.date.isToday()) {
                                            FragmentDayStepRingBinding fragmentDayStepRingBinding = ringDayStepFragment.binding;
                                            FragmentDayStepRingBinding fragmentDayStepRingBinding2 = null;
                                            if (fragmentDayStepRingBinding == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                fragmentDayStepRingBinding = null;
                                            }
                                            fragmentDayStepRingBinding.v.setTitleValue(String.valueOf(iBytes2Int));
                                            FragmentDayStepRingBinding fragmentDayStepRingBinding3 = ringDayStepFragment.binding;
                                            if (fragmentDayStepRingBinding3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            } else {
                                                fragmentDayStepRingBinding2 = fragmentDayStepRingBinding3;
                                            }
                                            fragmentDayStepRingBinding2.Z.setText(String.valueOf(iBytes2Int));
                                            try {
                                                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                                    strValueOf = String.valueOf(new BigDecimal(String.valueOf((iBytes2Int3 * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP));
                                                    Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
                                                } else {
                                                    strValueOf = String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((iBytes2Int3 * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP));
                                                    Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
                                                }
                                            } catch (Exception unused) {
                                                strValueOf = "";
                                            }
                                            ringDayStepFragment.queryTarget(String.valueOf(iBytes2Int), (iBytes2Int3 * 1.0f) / 1000, strValueOf, iBytes2Int2 / 1000);
                                        }
                                    }
                                });
                                return;
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        return;
                    }
                }
                XLog.i("正在数据同步或者固件升级...");
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$MyTouchListener;", "", "touchDirection", "", "direction", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface MyTouchListener {
        void touchDirection(int direction);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$RecyclerViewSwipeListener;", "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;", "Landroid/content/Context;", "context", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$MyTouchListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment$MyTouchListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "onRequestDisallowInterceptTouchEvent", "(Z)V", "Landroidx/core/view/GestureDetectorCompat;", "a", "Landroidx/core/view/GestureDetectorCompat;", "gestureDetector", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class RecyclerViewSwipeListener implements RecyclerView.OnItemTouchListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final GestureDetectorCompat gestureDetector;

        public RecyclerViewSwipeListener(@NotNull Context context, @NotNull final MyTouchListener listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.gestureDetector = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.RecyclerViewSwipeListener.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float velocityX, float velocityY) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    float y = e2.getY();
                    Intrinsics.checkNotNull(e1);
                    float y2 = y - e1.getY();
                    float x = e2.getX() - e1.getX();
                    if (Math.abs(x) <= Math.abs(y2)) {
                        return false;
                    }
                    if (x > 0.0f) {
                        XLog.i("-----右滑");
                        listener.touchDirection(1);
                    } else {
                        XLog.i("-----左滑");
                        listener.touchDirection(2);
                    }
                    return true;
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(@NotNull MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onSingleTapUp(@NotNull MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return true;
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(@NotNull RecyclerView rv, @NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
            this.gestureDetector.onTouchEvent(e);
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(@NotNull RecyclerView rv, @NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
            this.gestureDetector.onTouchEvent(e);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$calcScore$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$calcScore$1", f = "RingDayStepFragment.kt", i = {}, l = {798}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $step;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RingDayStepFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, RingDayStepFragment ringDayStepFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$step = i;
            this.this$0 = ringDayStepFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$step, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<Integer> userAge = UserProfileRepository.INSTANCE.getGetInstance().getUserAge();
                final int i2 = this.$step;
                final RingDayStepFragment ringDayStepFragment = this.this$0;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.calcScore.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(int i3, @NotNull Continuation<? super Unit> continuation) {
                        final Ref.IntRef intRef = new Ref.IntRef();
                        if (i3 <= 12) {
                            intRef.element = MathKt.roundToInt((i2 / 150) * 1.0f);
                        } else if (13 <= i3 && i3 < 19) {
                            intRef.element = MathKt.roundToInt((i2 / BDLocation.TypeCoarseLocation) * 1.0f);
                        } else if (19 <= i3 && i3 < 36) {
                            intRef.element = MathKt.roundToInt((i2 / 187) * 1.0f);
                        } else if (36 > i3 || i3 >= 60) {
                            intRef.element = MathKt.roundToInt((i2 / 100) * 1.0f);
                        } else {
                            intRef.element = MathKt.roundToInt((i2 / 125) * 1.0f);
                        }
                        if (intRef.element > 100) {
                            intRef.element = 100;
                        }
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final RingDayStepFragment ringDayStepFragment2 = ringDayStepFragment;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.calcScore.1.1.1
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
                                FragmentDayStepRingBinding fragmentDayStepRingBinding = ringDayStepFragment2.binding;
                                FragmentDayStepRingBinding fragmentDayStepRingBinding2 = null;
                                if (fragmentDayStepRingBinding == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    fragmentDayStepRingBinding = null;
                                }
                                fragmentDayStepRingBinding.K.setText(String.valueOf(intRef.element));
                                int i4 = intRef.element;
                                if (i4 <= 59) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding3 = ringDayStepFragment2.binding;
                                    if (fragmentDayStepRingBinding3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentDayStepRingBinding2 = fragmentDayStepRingBinding3;
                                    }
                                    fragmentDayStepRingBinding2.L.setText(ringDayStepFragment2.getString(R.string.ring_text_mine_62));
                                    return;
                                }
                                if (60 <= i4 && i4 < 75) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding4 = ringDayStepFragment2.binding;
                                    if (fragmentDayStepRingBinding4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentDayStepRingBinding2 = fragmentDayStepRingBinding4;
                                    }
                                    fragmentDayStepRingBinding2.L.setText(ringDayStepFragment2.getString(R.string.ring_text_mine_61));
                                    return;
                                }
                                if (75 > i4 || i4 >= 85) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding5 = ringDayStepFragment2.binding;
                                    if (fragmentDayStepRingBinding5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentDayStepRingBinding2 = fragmentDayStepRingBinding5;
                                    }
                                    fragmentDayStepRingBinding2.L.setText(ringDayStepFragment2.getString(R.string.ring_text_mine_59));
                                    return;
                                }
                                FragmentDayStepRingBinding fragmentDayStepRingBinding6 = ringDayStepFragment2.binding;
                                if (fragmentDayStepRingBinding6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    fragmentDayStepRingBinding2 = fragmentDayStepRingBinding6;
                                }
                                fragmentDayStepRingBinding2.L.setText(ringDayStepFragment2.getString(R.string.ring_text_mine_60));
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (userAge.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public RingDayStepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DayStepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DayStepFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DayStepFragmentViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
        this.target = new TargetEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), 10000, 200.0f, 5.0f, 1.5f, 8.0f, 1320, 540, 660);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calcScore(int step) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(step, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void daySportPlusDetail(final DateUtil start) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<RingDayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.daySportPlusDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment ringDayStepFragment) {
                invoke2(ringDayStepFragment);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RingDayStepFragment ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SportPlusRepository getInstance = SportPlusRepository.INSTANCE.getGetInstance();
                DateUtil dateUtil = start;
                final SportPlusDetail sportPlusDetailQuerySportByDate = getInstance.querySportByDate(dateUtil, dateUtil);
                if (sportPlusDetailQuerySportByDate != null) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<RingDayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.daySportPlusDetail.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment ringDayStepFragment) {
                            invoke2(ringDayStepFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull RingDayStepFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDayStepRingBinding fragmentDayStepRingBinding = ktxRunOnUi.binding;
                            FragmentDayStepRingBinding fragmentDayStepRingBinding2 = null;
                            if (fragmentDayStepRingBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayStepRingBinding = null;
                            }
                            ViewKt.visible(fragmentDayStepRingBinding.w);
                            try {
                                if (sportPlusDetailQuerySportByDate.getSportType() != 4 && sportPlusDetailQuerySportByDate.getSportType() != 7 && sportPlusDetailQuerySportByDate.getSportType() != 8) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding3 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding3 = null;
                                    }
                                    ViewKt.gone(fragmentDayStepRingBinding3.e);
                                } else if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                    String strValueOf = String.valueOf(new BigDecimal(String.valueOf((sportPlusDetailQuerySportByDate.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP));
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding4 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding4 = null;
                                    }
                                    fragmentDayStepRingBinding4.F.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding5 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding5 = null;
                                    }
                                    fragmentDayStepRingBinding5.F.setText(ktxRunOnUi.getString(R.string.qc_text_6666010));
                                    if (sportPlusDetailQuerySportByDate.getDistance() > 0.0f) {
                                        FragmentDayStepRingBinding fragmentDayStepRingBinding6 = ktxRunOnUi.binding;
                                        if (fragmentDayStepRingBinding6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepRingBinding6 = null;
                                        }
                                        fragmentDayStepRingBinding6.E.setText(strValueOf);
                                    } else {
                                        FragmentDayStepRingBinding fragmentDayStepRingBinding7 = ktxRunOnUi.binding;
                                        if (fragmentDayStepRingBinding7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepRingBinding7 = null;
                                        }
                                        fragmentDayStepRingBinding7.E.setText("--");
                                    }
                                } else {
                                    String strValueOf2 = String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((sportPlusDetailQuerySportByDate.getDistance() * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP));
                                    if (sportPlusDetailQuerySportByDate.getDistance() > 0.0f) {
                                        FragmentDayStepRingBinding fragmentDayStepRingBinding8 = ktxRunOnUi.binding;
                                        if (fragmentDayStepRingBinding8 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepRingBinding8 = null;
                                        }
                                        fragmentDayStepRingBinding8.E.setText(strValueOf2);
                                    } else {
                                        FragmentDayStepRingBinding fragmentDayStepRingBinding9 = ktxRunOnUi.binding;
                                        if (fragmentDayStepRingBinding9 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepRingBinding9 = null;
                                        }
                                        fragmentDayStepRingBinding9.E.setText("---");
                                    }
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding10 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding10 = null;
                                    }
                                    fragmentDayStepRingBinding10.F.setText("mile");
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding11 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding11 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding11 = null;
                                    }
                                    fragmentDayStepRingBinding11.F.setText(ktxRunOnUi.getString(R.string.qc_text_6666011));
                                }
                                if (sportPlusDetailQuerySportByDate.getDistance() <= 0.0f && sportPlusDetailQuerySportByDate.getCalories() <= 0.0f && sportPlusDetailQuerySportByDate.getDuration() <= 0) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding12 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding12 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding12 = null;
                                    }
                                    ViewKt.gone(fragmentDayStepRingBinding12.F);
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding13 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding13 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding13 = null;
                                    }
                                    ViewKt.visible(fragmentDayStepRingBinding13.e);
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding14 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding14 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding14 = null;
                                    }
                                    fragmentDayStepRingBinding14.E.setText("--");
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding15 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding15 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding15 = null;
                                    }
                                    fragmentDayStepRingBinding15.h.setText("--:--:--");
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding16 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding16 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding16 = null;
                                    }
                                    fragmentDayStepRingBinding16.G.setText("--");
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding17 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding17 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding17 = null;
                                    }
                                    fragmentDayStepRingBinding17.I.setText("--");
                                    if (sportPlusDetailQuerySportByDate.getDistance() > 0.0f) {
                                        if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                            FragmentDayStepRingBinding fragmentDayStepRingBinding18 = ktxRunOnUi.binding;
                                            if (fragmentDayStepRingBinding18 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            } else {
                                                fragmentDayStepRingBinding2 = fragmentDayStepRingBinding18;
                                            }
                                            fragmentDayStepRingBinding2.F.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                            return;
                                        }
                                        FragmentDayStepRingBinding fragmentDayStepRingBinding19 = ktxRunOnUi.binding;
                                        if (fragmentDayStepRingBinding19 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        } else {
                                            fragmentDayStepRingBinding2 = fragmentDayStepRingBinding19;
                                        }
                                        fragmentDayStepRingBinding2.F.setText(ktxRunOnUi.getString(R.string.qc_text_358));
                                        return;
                                    }
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding20 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding20 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding20 = null;
                                    }
                                    ViewKt.gone(fragmentDayStepRingBinding20.F);
                                    if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                        FragmentDayStepRingBinding fragmentDayStepRingBinding21 = ktxRunOnUi.binding;
                                        if (fragmentDayStepRingBinding21 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        } else {
                                            fragmentDayStepRingBinding2 = fragmentDayStepRingBinding21;
                                        }
                                        fragmentDayStepRingBinding2.F.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                        return;
                                    }
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding22 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding22 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentDayStepRingBinding2 = fragmentDayStepRingBinding22;
                                    }
                                    fragmentDayStepRingBinding2.F.setText(ktxRunOnUi.getString(R.string.qc_text_358));
                                    return;
                                }
                                if (sportPlusDetailQuerySportByDate.getDuration() > 0) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding23 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding23 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding23 = null;
                                    }
                                    fragmentDayStepRingBinding23.h.setText(DateUtil.secondToStr(sportPlusDetailQuerySportByDate.getDuration()));
                                } else {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding24 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding24 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding24 = null;
                                    }
                                    fragmentDayStepRingBinding24.h.setText("--:--:--");
                                }
                                if (sportPlusDetailQuerySportByDate.getCalories() > 0.0f) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding25 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding25 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding25 = null;
                                    }
                                    fragmentDayStepRingBinding25.G.setText(String.valueOf((int) (sportPlusDetailQuerySportByDate.getCalories() / 1000)));
                                } else {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding26 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding26 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding26 = null;
                                    }
                                    fragmentDayStepRingBinding26.G.setText("--");
                                }
                                if (sportPlusDetailQuerySportByDate.getAvgRate() > 0) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding27 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding27 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding27 = null;
                                    }
                                    fragmentDayStepRingBinding27.I.setText(String.valueOf(sportPlusDetailQuerySportByDate.getAvgRate()));
                                } else {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding28 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding28 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepRingBinding28 = null;
                                    }
                                    fragmentDayStepRingBinding28.I.setText("--");
                                }
                                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                    FragmentDayStepRingBinding fragmentDayStepRingBinding29 = ktxRunOnUi.binding;
                                    if (fragmentDayStepRingBinding29 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentDayStepRingBinding2 = fragmentDayStepRingBinding29;
                                    }
                                    fragmentDayStepRingBinding2.F.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                    return;
                                }
                                FragmentDayStepRingBinding fragmentDayStepRingBinding30 = ktxRunOnUi.binding;
                                if (fragmentDayStepRingBinding30 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    fragmentDayStepRingBinding2 = fragmentDayStepRingBinding30;
                                }
                                fragmentDayStepRingBinding2.F.setText(ktxRunOnUi.getString(R.string.qc_text_358));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<RingDayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.daySportPlusDetail.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment ringDayStepFragment) {
                            invoke2(ringDayStepFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull RingDayStepFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDayStepRingBinding fragmentDayStepRingBinding = ktxRunOnUi.binding;
                            if (fragmentDayStepRingBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayStepRingBinding = null;
                            }
                            ViewKt.gone(fragmentDayStepRingBinding.w);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DayStepFragmentViewModel getViewModel() {
        return (DayStepFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$10(RingDayStepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt("step", this$0.currStep);
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) StepScoreActivity.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$12(RingDayStepFragment this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = this$0.getViewModel().getWeekTagList().get(i).getDateUtil();
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            ThreadExtKt.ktxRunOnUi(this$0, new Function1<RingDayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$loadDataOnce$7$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment ringDayStepFragment) {
                    invoke2(ringDayStepFragment);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull RingDayStepFragment ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = ktxRunOnUi.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
            return;
        }
        Intrinsics.checkNotNull(dateUtil);
        this$0.date = dateUtil;
        Iterator<WeekDayTag> it = this$0.getViewModel().getWeekTagList().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            it.next().setCheck(i2 == i);
            i2 = i3;
        }
        WeekDaySelectAdapter weekDaySelectAdapter = this$0.tagAdapter;
        FragmentDayStepRingBinding fragmentDayStepRingBinding = null;
        if (weekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter = null;
        }
        weekDaySelectAdapter.notifyDataSetChanged();
        FragmentDayStepRingBinding fragmentDayStepRingBinding2 = this$0.binding;
        if (fragmentDayStepRingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayStepRingBinding = fragmentDayStepRingBinding2;
        }
        fragmentDayStepRingBinding.n.setDateUtil(this$0.date);
        XLog.i(this$0.date.getY_M_D());
        DayStepFragmentViewModel viewModel = this$0.getViewModel();
        String y_m_d = this$0.date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        viewModel.queryStepDetailByDate(y_m_d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5$lambda$0(RingDayStepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getActivity() instanceof MainActivity) {
            Activity activity = this$0.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
            ((MainActivity) activity).doCalendar(1, this$0.date);
        } else if (this$0.getActivity() instanceof StepActivity) {
            Activity activity2 = this$0.getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.step.StepActivity");
            ((StepActivity) activity2).doCalendar(this$0.date);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5$lambda$1(RingDayStepFragment this$0, FragmentDayStepRingBinding this_run, StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (stepDataBean != null) {
            FragmentDayStepRingBinding fragmentDayStepRingBinding = this$0.binding;
            if (fragmentDayStepRingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayStepRingBinding = null;
            }
            fragmentDayStepRingBinding.q0.setText(DateUtil.dayMinToStr((int) (stepDataBean.getTimeStamp() / ((long) 60))));
            this_run.e0.setText(String.valueOf(stepDataBean.getSteps()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5$lambda$2(RingDayStepFragment this$0, StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (stepDataBean != null) {
            FragmentDayStepRingBinding fragmentDayStepRingBinding = this$0.binding;
            FragmentDayStepRingBinding fragmentDayStepRingBinding2 = null;
            if (fragmentDayStepRingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayStepRingBinding = null;
            }
            fragmentDayStepRingBinding.j0.setText(DateUtil.dayMinToStr((int) (stepDataBean.getTimeStamp() / ((long) 60))));
            try {
                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                    String strValueOf = String.valueOf(new BigDecimal(String.valueOf((stepDataBean.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP));
                    Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
                    FragmentDayStepRingBinding fragmentDayStepRingBinding3 = this$0.binding;
                    if (fragmentDayStepRingBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayStepRingBinding3 = null;
                    }
                    fragmentDayStepRingBinding3.c0.setText(strValueOf);
                    FragmentDayStepRingBinding fragmentDayStepRingBinding4 = this$0.binding;
                    if (fragmentDayStepRingBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDayStepRingBinding2 = fragmentDayStepRingBinding4;
                    }
                    fragmentDayStepRingBinding2.d0.setText(this$0.getString(R.string.qc_text_88));
                    return;
                }
                String strValueOf2 = String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((stepDataBean.getDistance() * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP));
                Intrinsics.checkNotNullExpressionValue(strValueOf2, "valueOf(...)");
                FragmentDayStepRingBinding fragmentDayStepRingBinding5 = this$0.binding;
                if (fragmentDayStepRingBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayStepRingBinding5 = null;
                }
                fragmentDayStepRingBinding5.c0.setText(strValueOf2);
                FragmentDayStepRingBinding fragmentDayStepRingBinding6 = this$0.binding;
                if (fragmentDayStepRingBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayStepRingBinding2 = fragmentDayStepRingBinding6;
                }
                fragmentDayStepRingBinding2.d0.setText(this$0.getString(R.string.qc_text_358));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5$lambda$3(RingDayStepFragment this$0, FragmentDayStepRingBinding this_run, StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (stepDataBean != null) {
            FragmentDayStepRingBinding fragmentDayStepRingBinding = this$0.binding;
            if (fragmentDayStepRingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayStepRingBinding = null;
            }
            fragmentDayStepRingBinding.P.setText(DateUtil.dayMinToStr((int) (stepDataBean.getTimeStamp() / ((long) 60))));
            this_run.a0.setText(String.valueOf(stepDataBean.getCalorie() / 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5$lambda$4(RingDayStepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$7(RingDayStepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) SportActivity.class);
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
    public static final void loadDataOnce$lambda$8(RingDayStepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) SportActivity.class);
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
    public final void queryTarget(final String step, final float distanceSource, final String distance, final int calorie) {
        if (getActivity() == null) {
            return;
        }
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<RingDayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.queryTarget.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment ringDayStepFragment) {
                invoke2(ringDayStepFragment);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [T, com.qcwireless.smart.ui.base.repository.entity.TargetEntity] */
            /* JADX WARN: Type inference failed for: r1v30, types: [T, com.qcwireless.smart.ui.base.repository.entity.TargetEntity] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final RingDayStepFragment ktxRunOnBgSingle) {
                FragmentDayStepRingBinding fragmentDayStepRingBinding;
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? QueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                objectRef.element = QueryTarget;
                if (QueryTarget == 0) {
                    objectRef.element = TargetEntity.INSTANCE.getDeFault();
                }
                ktxRunOnBgSingle.target = (TargetEntity) objectRef.element;
                FragmentDayStepRingBinding fragmentDayStepRingBinding2 = ktxRunOnBgSingle.binding;
                FragmentDayStepRingBinding fragmentDayStepRingBinding3 = null;
                if (fragmentDayStepRingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayStepRingBinding = null;
                } else {
                    fragmentDayStepRingBinding = fragmentDayStepRingBinding2;
                }
                final String str = step;
                final float f = distanceSource;
                final int i = calorie;
                final String str2 = distance;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                final String string = companion.getInstance().getMetric() ? ktxRunOnBgSingle.getString(R.string.qc_text_88) : ktxRunOnBgSingle.getString(R.string.qc_text_358);
                Intrinsics.checkNotNull(string);
                FragmentDayStepRingBinding fragmentDayStepRingBinding4 = ktxRunOnBgSingle.binding;
                if (fragmentDayStepRingBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayStepRingBinding3 = fragmentDayStepRingBinding4;
                }
                fragmentDayStepRingBinding3.o.setInches(!companion.getInstance().getMetric());
                ThreadExtKt.ktxRunOnUi(fragmentDayStepRingBinding, new Function1<FragmentDayStepRingBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$queryTarget$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepRingBinding fragmentDayStepRingBinding5) {
                        invoke2(fragmentDayStepRingBinding5);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FragmentDayStepRingBinding ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ktxRunOnUi.Z.setText(str);
                        ktxRunOnUi.Y.setText("/" + objectRef.element.getGoalSteps() + ktxRunOnBgSingle.getString(R.string.qc_text_82));
                        ktxRunOnUi.l.setProgress((Integer.parseInt(str) * 100) / objectRef.element.getGoalSteps());
                        if (UserConfig.INSTANCE.getInstance().getMetric()) {
                            ktxRunOnUi.k.setProgress((int) ((f * 100) / objectRef.element.getGoalDistance()));
                        } else {
                            ktxRunOnUi.k.setProgress((int) ((MetricUtilsKt.kmToIn(f) * 100) / objectRef.element.getGoalDistance()));
                        }
                        if (objectRef.element.getGoalCalorie() <= 1.0f) {
                            ktxRunOnUi.j.setProgress((i * 100) / 200);
                        } else {
                            ktxRunOnUi.j.setProgress((i * 100) / ((int) objectRef.element.getGoalCalorie()));
                        }
                    }
                });
                try {
                    if (companion.getInstance().getMetric()) {
                        final int goalDistance = (int) ((TargetEntity) objectRef.element).getGoalDistance();
                        ThreadExtKt.ktxRunOnUi(fragmentDayStepRingBinding, new Function1<FragmentDayStepRingBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$queryTarget$1$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepRingBinding fragmentDayStepRingBinding5) {
                                invoke2(fragmentDayStepRingBinding5);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull FragmentDayStepRingBinding ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                ktxRunOnUi.W.setText(String.valueOf(str2));
                                ktxRunOnUi.V.setText("/" + goalDistance + string);
                            }
                        });
                    } else {
                        String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn(((TargetEntity) objectRef.element).getGoalDistance() * 1.0f))).setScale(2, RoundingMode.HALF_UP));
                        final int goalDistance2 = (int) ((TargetEntity) objectRef.element).getGoalDistance();
                        ThreadExtKt.ktxRunOnUi(fragmentDayStepRingBinding, new Function1<FragmentDayStepRingBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$queryTarget$1$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepRingBinding fragmentDayStepRingBinding5) {
                                invoke2(fragmentDayStepRingBinding5);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull FragmentDayStepRingBinding ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                ktxRunOnUi.W.setText(str2);
                                ktxRunOnUi.V.setText("/" + goalDistance2 + string);
                            }
                        });
                    }
                } catch (Exception unused) {
                }
                ThreadExtKt.ktxRunOnUi(fragmentDayStepRingBinding, new Function1<FragmentDayStepRingBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$queryTarget$1$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepRingBinding fragmentDayStepRingBinding5) {
                        invoke2(fragmentDayStepRingBinding5);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FragmentDayStepRingBinding ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ktxRunOnUi.S.setText(String.valueOf(i));
                        ktxRunOnUi.R.setText("/" + ((int) objectRef.element.getGoalCalorie()) + ktxRunOnBgSingle.getString(R.string.qc_text_110));
                        float f2 = (float) 100;
                        float f3 = (float) 1000;
                        ktxRunOnUi.d.setProgress(((float) (i * 100)) / objectRef.element.getGoalCalorie(), ((Float.parseFloat(str2) * f2) * f3) / (objectRef.element.getGoalDistance() * f3), (Float.parseFloat(str) * f2) / ((float) objectRef.element.getGoalSteps()));
                    }
                });
            }
        });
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

    private final void syncTodayStep() {
        StepDetailRepository.Companion companion = StepDetailRepository.INSTANCE;
        companion.getGetInstance().syncTodayStep(new BaseDeviceResult<TodaySportDataRsp>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.syncTodayStep.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull TodaySportDataRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                XLog.i("-----1");
            }
        });
        companion.getGetInstance().syncTodayStepDetail(0, new BaseDeviceResult<ReadDetailSportDataRsp>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.syncTodayStep.2
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadDetailSportDataRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<C10342, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$syncTodayStep$2$result$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment.C10342 c10342) {
                        invoke2(c10342);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull RingDayStepFragment.C10342 ktxRunOnBgSingleAnother) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                        StepDetailRepository getInstance = StepDetailRepository.INSTANCE.getGetInstance();
                        String y_m_d = new DateUtil().getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        getInstance.queryStepDetail(y_m_d);
                    }
                });
                DayStepFragmentViewModel viewModel = RingDayStepFragment.this.getViewModel();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                viewModel.queryStepDetailByDate(y_m_d);
            }
        });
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

    private final void textView(TextView view) {
        view.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        view.setSingleLine();
        view.setSelected(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        EventBus.getDefault().register(this);
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        this.df = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        DayStepFragmentViewModel viewModel = getViewModel();
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        viewModel.queryStepDetailByDate(y_m_d);
        int whatDayRing = DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp());
        DayStepFragmentViewModel viewModel2 = getViewModel();
        DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(this.date);
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing, "firstDayOfWeekRing(...)");
        viewModel2.queryTagData(dateUtilFirstDayOfWeekRing, whatDayRing);
        this.tagAdapter = new WeekDaySelectAdapter(getActivity(), getViewModel().getWeekTagList());
        final FragmentDayStepRingBinding fragmentDayStepRingBinding = this.binding;
        FragmentDayStepRingBinding fragmentDayStepRingBinding2 = null;
        if (fragmentDayStepRingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding = null;
        }
        WeekDaySelectAdapter weekDaySelectAdapter = this.tagAdapter;
        if (weekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter = null;
        }
        weekDaySelectAdapter.setSelectMode(WeekDayAdapter.SelectMode.SINGLE_SELECT);
        RecyclerView recyclerView = fragmentDayStepRingBinding.s0;
        WeekDaySelectAdapter weekDaySelectAdapter2 = this.tagAdapter;
        if (weekDaySelectAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter2 = null;
        }
        recyclerView.setAdapter(weekDaySelectAdapter2);
        fragmentDayStepRingBinding.s0.setLayoutManager(new GridLayoutManager(getActivity(), 7));
        RecyclerViewSwipeListener recyclerViewSwipeListener = new RecyclerViewSwipeListener(getActivity(), new MyTouchListener() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$loadDataOnce$1$touch$1
            @Override // com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.MyTouchListener
            public void touchDirection(int direction) {
                FragmentDayStepRingBinding fragmentDayStepRingBinding3 = null;
                if (DateUtil.firstDayOfWeekRing(this.a.date).getUnixTimestamp() + ((long) 604800) > new DateUtil().getUnixTimestamp() && direction == 2) {
                    String string = this.a.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                DateUtil dateUtil = this.a.date;
                if (direction == 1) {
                    dateUtil.addDay(-7);
                    this.a.getViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                } else {
                    dateUtil.addDay(7);
                    if (dateUtil.getZeroTime() > new DateUtil().getUnixTimestamp()) {
                        this.a.getViewModel().queryTagData(new DateUtil(), DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp()));
                        this.a.date = new DateUtil();
                        FragmentDayStepRingBinding fragmentDayStepRingBinding4 = this.a.binding;
                        if (fragmentDayStepRingBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentDayStepRingBinding3 = fragmentDayStepRingBinding4;
                        }
                        fragmentDayStepRingBinding3.n.setDateUtil(this.a.date);
                        XLog.i(this.a.date.getY_M_D());
                        DayStepFragmentViewModel viewModel3 = this.a.getViewModel();
                        String y_m_d2 = this.a.date.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                        viewModel3.queryStepDetailByDate(y_m_d2);
                        return;
                    }
                    this.a.getViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                }
                this.a.date = dateUtil;
                FragmentDayStepRingBinding fragmentDayStepRingBinding5 = this.a.binding;
                if (fragmentDayStepRingBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayStepRingBinding3 = fragmentDayStepRingBinding5;
                }
                fragmentDayStepRingBinding3.n.setDateUtil(dateUtil);
                XLog.i(dateUtil.getY_M_D());
                DayStepFragmentViewModel viewModel4 = this.a.getViewModel();
                String y_m_d3 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d3, "getY_M_D(...)");
                viewModel4.queryStepDetailByDate(y_m_d3);
            }
        });
        FragmentDayStepRingBinding fragmentDayStepRingBinding3 = this.binding;
        if (fragmentDayStepRingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding3 = null;
        }
        fragmentDayStepRingBinding3.s0.addOnItemTouchListener(recyclerViewSwipeListener);
        fragmentDayStepRingBinding.n.setDateUtil(new DateUtil());
        fragmentDayStepRingBinding.n.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                fragmentDayStepRingBinding.n.setDateUtil(dateUtil);
                DayStepFragmentViewModel viewModel3 = this.getViewModel();
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                viewModel3.queryStepDetailByDate(y_m_d2);
                this.date = dateUtil;
                XLog.i(this.date.getY_M_D());
                XLog.i(DateUtil.firstDayOfWeekRing(this.date).getY_M_D());
                int whatDayRing2 = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
                DayStepFragmentViewModel viewModel4 = this.getViewModel();
                DateUtil dateUtilFirstDayOfWeekRing2 = DateUtil.firstDayOfWeekRing(this.date);
                Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing2, "firstDayOfWeekRing(...)");
                viewModel4.queryTagData(dateUtilFirstDayOfWeekRing2, whatDayRing2);
            }
        });
        fragmentDayStepRingBinding.n.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingDayStepFragment.loadDataOnce$lambda$5$lambda$0(this.a, view);
            }
        });
        fragmentDayStepRingBinding.p.setListener(new QStepBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.k7.i
            @Override // com.qcwireless.smart.ui.base.view.QStepBarChart.OnSelectedListener
            public final void onSelected(StepDataBean stepDataBean) {
                RingDayStepFragment.loadDataOnce$lambda$5$lambda$1(this.a, fragmentDayStepRingBinding, stepDataBean);
            }
        });
        fragmentDayStepRingBinding.o.setListener(new RingDistanceBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.k7.j
            @Override // com.qcwireless.smart.ui.base.view.RingDistanceBarChart.OnSelectedListener
            public final void onSelected(StepDataBean stepDataBean) {
                RingDayStepFragment.loadDataOnce$lambda$5$lambda$2(this.a, stepDataBean);
            }
        });
        fragmentDayStepRingBinding.m.setListener(new RingCalorieBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.k7.k
            @Override // com.qcwireless.smart.ui.base.view.RingCalorieBarChart.OnSelectedListener
            public final void onSelected(StepDataBean stepDataBean) {
                RingDayStepFragment.loadDataOnce$lambda$5$lambda$3(this.a, fragmentDayStepRingBinding, stepDataBean);
            }
        });
        fragmentDayStepRingBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingDayStepFragment.loadDataOnce$lambda$5$lambda$4(this.a, view);
            }
        });
        LiveData<DayStepFragmentViewModel.DayStepUI> uiState = getViewModel().getUiState();
        final Function1<DayStepFragmentViewModel.DayStepUI, Unit> function1 = new Function1<DayStepFragmentViewModel.DayStepUI, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayStepFragmentViewModel.DayStepUI dayStepUI) {
                invoke2(dayStepUI);
                return Unit.a;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(21:0|2|(1:4)|5|(4:8|(3:50|10|53)(1:52)|51|6)|49|(1:12)(1:13)|14|(4:43|(2:16|17)(3:21|22|23)|42|45)|24|47|25|29|(1:31)|32|(1:34)|35|(1:37)(1:38)|39|40|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0152, code lost:
            
                r14 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0153, code lost:
            
                r14.printStackTrace();
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:31:0x015e  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x017b  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0198  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x019c  */
            /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r4v14, types: [boolean] */
            /* JADX WARN: Type inference failed for: r4v15 */
            /* JADX WARN: Type inference failed for: r4v16 */
            /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v22 */
            /* JADX WARN: Type inference failed for: r4v28 */
            /* JADX WARN: Type inference failed for: r4v29 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel.DayStepUI r14) {
                /*
                    Method dump skipped, instruction units count: 431
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.AnonymousClass2.invoke2(com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel$DayStepUI):void");
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k7.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDayStepFragment.loadDataOnce$lambda$6(function1, obj);
            }
        });
        FragmentDayStepRingBinding fragmentDayStepRingBinding4 = this.binding;
        if (fragmentDayStepRingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding4 = null;
        }
        fragmentDayStepRingBinding4.w.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingDayStepFragment.loadDataOnce$lambda$7(this.a, view);
            }
        });
        FragmentDayStepRingBinding fragmentDayStepRingBinding5 = this.binding;
        if (fragmentDayStepRingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding5 = null;
        }
        fragmentDayStepRingBinding5.l0.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingDayStepFragment.loadDataOnce$lambda$8(this.a, view);
            }
        });
        FragmentDayStepRingBinding fragmentDayStepRingBinding6 = this.binding;
        if (fragmentDayStepRingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding6 = null;
        }
        fragmentDayStepRingBinding6.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingDayStepFragment.loadDataOnce$lambda$10(this.a, view);
            }
        });
        LiveData<Integer> tagState = getViewModel().getTagState();
        final Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.loadDataOnce.6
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
                WeekDaySelectAdapter weekDaySelectAdapter3 = RingDayStepFragment.this.tagAdapter;
                if (weekDaySelectAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
                    weekDaySelectAdapter3 = null;
                }
                weekDaySelectAdapter3.notifyDataSetChanged();
            }
        };
        tagState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k7.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDayStepFragment.loadDataOnce$lambda$11(function12, obj);
            }
        });
        WeekDaySelectAdapter weekDaySelectAdapter3 = this.tagAdapter;
        if (weekDaySelectAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter3 = null;
        }
        weekDaySelectAdapter3.setOnItemSingleSelectListener(new WeekDayAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.k7.h
            @Override // com.qcwireless.smart.ui.home.step.adapter.WeekDayAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                RingDayStepFragment.loadDataOnce$lambda$12(this.a, i, z);
            }
        });
        FragmentDayStepRingBinding fragmentDayStepRingBinding7 = this.binding;
        if (fragmentDayStepRingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding7 = null;
        }
        TextView tvCircleStep = fragmentDayStepRingBinding7.X;
        Intrinsics.checkNotNullExpressionValue(tvCircleStep, "tvCircleStep");
        textView(tvCircleStep);
        FragmentDayStepRingBinding fragmentDayStepRingBinding8 = this.binding;
        if (fragmentDayStepRingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding8 = null;
        }
        TextView tvCircleDistance = fragmentDayStepRingBinding8.U;
        Intrinsics.checkNotNullExpressionValue(tvCircleDistance, "tvCircleDistance");
        textView(tvCircleDistance);
        FragmentDayStepRingBinding fragmentDayStepRingBinding9 = this.binding;
        if (fragmentDayStepRingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding9 = null;
        }
        TextView tvCircleCalorie = fragmentDayStepRingBinding9.T;
        Intrinsics.checkNotNullExpressionValue(tvCircleCalorie, "tvCircleCalorie");
        textView(tvCircleCalorie);
        FragmentDayStepRingBinding fragmentDayStepRingBinding10 = this.binding;
        if (fragmentDayStepRingBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding10 = null;
        }
        TextView tvStepTitle = fragmentDayStepRingBinding10.r0;
        Intrinsics.checkNotNullExpressionValue(tvStepTitle, "tvStepTitle");
        textView(tvStepTitle);
        FragmentDayStepRingBinding fragmentDayStepRingBinding11 = this.binding;
        if (fragmentDayStepRingBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBinding11 = null;
        }
        TextView tvDistanceTitle = fragmentDayStepRingBinding11.k0;
        Intrinsics.checkNotNullExpressionValue(tvDistanceTitle, "tvDistanceTitle");
        textView(tvDistanceTitle);
        FragmentDayStepRingBinding fragmentDayStepRingBinding12 = this.binding;
        if (fragmentDayStepRingBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayStepRingBinding2 = fragmentDayStepRingBinding12;
        }
        TextView tvCalorieTitle = fragmentDayStepRingBinding2.Q;
        Intrinsics.checkNotNullExpressionValue(tvCalorieTitle, "tvCalorieTitle");
        textView(tvCalorieTitle);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentDayStepRingBinding fragmentDayStepRingBindingInflate = FragmentDayStepRingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentDayStepRingBindingInflate, "inflate(...)");
        this.binding = fragmentDayStepRingBindingInflate;
        if (fragmentDayStepRingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepRingBindingInflate = null;
        }
        return fragmentDayStepRingBindingInflate.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof ManualRefreshEvent ? true : messageEvent instanceof HomeStepRefreshEvent ? true : messageEvent instanceof FinishFirstSettingEvent) {
            ThreadExtKt.ktxRunOnUi(this, new Function1<RingDayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.onMessageEvent.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RingDayStepFragment ringDayStepFragment) {
                    invoke2(ringDayStepFragment);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull RingDayStepFragment ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    FragmentDayStepRingBinding fragmentDayStepRingBinding = ktxRunOnUi.binding;
                    if (fragmentDayStepRingBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayStepRingBinding = null;
                    }
                    fragmentDayStepRingBinding.n.setDateUtil(ktxRunOnUi.date);
                }
            });
            if (this.date.isToday()) {
                syncTodayStep();
            } else {
                DayStepFragmentViewModel viewModel = getViewModel();
                String y_m_d = this.date.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                viewModel.queryStepDetailByDate(y_m_d);
            }
            int whatDayRing = DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp());
            DayStepFragmentViewModel viewModel2 = getViewModel();
            DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(this.date);
            Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing, "firstDayOfWeekRing(...)");
            viewModel2.queryTagData(dateUtilFirstDayOfWeekRing, whatDayRing);
            daySportPlusDetail(this.date);
            return;
        }
        FragmentDayStepRingBinding fragmentDayStepRingBinding = null;
        if (!(messageEvent instanceof CalendarNotifyEvent)) {
            if ((messageEvent instanceof ShareEvent) && ((ShareEvent) messageEvent).getType() == 1) {
                FragmentDayStepRingBinding fragmentDayStepRingBinding2 = this.binding;
                if (fragmentDayStepRingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayStepRingBinding = fragmentDayStepRingBinding2;
                }
                CustomNestedScrollView shareView = fragmentDayStepRingBinding.r;
                Intrinsics.checkNotNullExpressionValue(shareView, "shareView");
                shareImage(saveScreenshotToStorage(takeScreenshot(shareView)));
                return;
            }
            return;
        }
        DateUtil date = ((CalendarNotifyEvent) messageEvent).getDate();
        this.date = date;
        FragmentDayStepRingBinding fragmentDayStepRingBinding3 = this.binding;
        if (fragmentDayStepRingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayStepRingBinding = fragmentDayStepRingBinding3;
        }
        fragmentDayStepRingBinding.n.setDateUtil(date);
        XLog.i(date.getY_M_D());
        DayStepFragmentViewModel viewModel3 = getViewModel();
        String y_m_d2 = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
        viewModel3.queryStepDetailByDate(y_m_d2);
        int whatDayRing2 = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
        DayStepFragmentViewModel viewModel4 = getViewModel();
        DateUtil dateUtilFirstDayOfWeekRing2 = DateUtil.firstDayOfWeekRing(this.date);
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing2, "firstDayOfWeekRing(...)");
        viewModel4.queryTagData(dateUtilFirstDayOfWeekRing2, whatDayRing2);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.deviceNotifyListener = new MyDeviceNotifyListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyDeviceNotifyListener myDeviceNotifyListener = this.deviceNotifyListener;
        if (myDeviceNotifyListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceNotifyListener");
            myDeviceNotifyListener = null;
        }
        bleOperateManager.addOutDeviceListener(11, myDeviceNotifyListener);
    }
}
