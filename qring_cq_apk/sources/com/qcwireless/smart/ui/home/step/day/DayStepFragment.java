package com.qcwireless.smart.ui.home.step.day;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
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
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentDayStepBinding;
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
import com.qcwireless.smart.ui.base.view.StepDataBean;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import com.qcwireless.smart.ui.home.sport.SportActivity;
import com.qcwireless.smart.ui.home.step.StepActivity;
import com.qcwireless.smart.ui.home.step.day.DayStepFragment;
import com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J/\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00109\u001a\u000606R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006A"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/DayStepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "syncTodayStep", "", "step", "", "distanceSource", "distance", "", "calorie", "queryTarget", "(Ljava/lang/String;FLjava/lang/String;I)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "daySportPlusDetail", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentDayStepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentDayStepBinding;", "binding", "Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel;", "viewModel", "Ljava/text/DecimalFormat;", "c", "Ljava/text/DecimalFormat;", "df", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "Lcom/qcwireless/smart/ui/home/step/day/DayStepFragment$MyDeviceNotifyListener;", "e", "Lcom/qcwireless/smart/ui/home/step/day/DayStepFragment$MyDeviceNotifyListener;", "deviceNotifyListener", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "f", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "target", "g", "Companion", "MyDeviceNotifyListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDayStepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayStepFragment.kt\ncom/qcwireless/smart/ui/home/step/day/DayStepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,490:1\n54#2,3:491\n29#3,9:494\n38#3,2:504\n86#3,38:506\n40#3:544\n29#3,9:545\n38#3,2:555\n86#3,38:557\n40#3:595\n1#4:503\n1#4:554\n*S KotlinDebug\n*F\n+ 1 DayStepFragment.kt\ncom/qcwireless/smart/ui/home/step/day/DayStepFragment\n*L\n62#1:491,3\n182#1:494,9\n182#1:504,2\n182#1:506,38\n182#1:544\n185#1:545,9\n185#1:555,2\n185#1:557,38\n185#1:595\n182#1:503\n185#1:554\n*E\n"})
public final class DayStepFragment extends BaseFragment {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentDayStepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DecimalFormat df;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MyDeviceNotifyListener deviceNotifyListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public TargetEntity target;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/DayStepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/step/day/DayStepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DayStepFragment newInstance() {
            return new DayStepFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/DayStepFragment$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/home/step/day/DayStepFragment;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                            int iBytes2Int = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[1], resultEntity.getLoadData()[2], resultEntity.getLoadData()[3]});
                            try {
                                if (DayStepFragment.this.date.isToday()) {
                                    FragmentDayStepBinding fragmentDayStepBinding = DayStepFragment.this.binding;
                                    if (fragmentDayStepBinding == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding = null;
                                    }
                                    fragmentDayStepBinding.p.setTitleValue(String.valueOf(iBytes2Int));
                                    return;
                                }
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

    public DayStepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DayStepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment$special$$inlined$viewModel$default$1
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
        this.target = TargetEntity.INSTANCE.getDeFault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void daySportPlusDetail(final DateUtil start) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.daySportPlusDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayStepFragment dayStepFragment) {
                invoke2(dayStepFragment);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DayStepFragment ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SportPlusRepository getInstance = SportPlusRepository.INSTANCE.getGetInstance();
                DateUtil dateUtil = start;
                final SportPlusDetail sportPlusDetailQuerySportByDate = getInstance.querySportByDate(dateUtil, dateUtil);
                if (sportPlusDetailQuerySportByDate != null) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.daySportPlusDetail.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DayStepFragment dayStepFragment) {
                            invoke2(dayStepFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DayStepFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDayStepBinding fragmentDayStepBinding = ktxRunOnUi.binding;
                            FragmentDayStepBinding fragmentDayStepBinding2 = null;
                            if (fragmentDayStepBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayStepBinding = null;
                            }
                            ViewKt.visible(fragmentDayStepBinding.q);
                            try {
                                if (sportPlusDetailQuerySportByDate.getSportType() != 4 && sportPlusDetailQuerySportByDate.getSportType() != 7 && sportPlusDetailQuerySportByDate.getSportType() != 8) {
                                    FragmentDayStepBinding fragmentDayStepBinding3 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding3 = null;
                                    }
                                    ViewKt.gone(fragmentDayStepBinding3.b);
                                } else if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                    String strValueOf = String.valueOf(new BigDecimal(String.valueOf((sportPlusDetailQuerySportByDate.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP));
                                    FragmentDayStepBinding fragmentDayStepBinding4 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding4 = null;
                                    }
                                    fragmentDayStepBinding4.x.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                    FragmentDayStepBinding fragmentDayStepBinding5 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding5 = null;
                                    }
                                    fragmentDayStepBinding5.x.setText(ktxRunOnUi.getString(R.string.qc_text_6666010));
                                    if (sportPlusDetailQuerySportByDate.getDistance() > 0.0f) {
                                        FragmentDayStepBinding fragmentDayStepBinding6 = ktxRunOnUi.binding;
                                        if (fragmentDayStepBinding6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepBinding6 = null;
                                        }
                                        fragmentDayStepBinding6.w.setText(strValueOf);
                                    } else {
                                        FragmentDayStepBinding fragmentDayStepBinding7 = ktxRunOnUi.binding;
                                        if (fragmentDayStepBinding7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepBinding7 = null;
                                        }
                                        fragmentDayStepBinding7.w.setText("--");
                                    }
                                } else {
                                    String strValueOf2 = String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((sportPlusDetailQuerySportByDate.getDistance() * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP));
                                    if (sportPlusDetailQuerySportByDate.getDistance() > 0.0f) {
                                        FragmentDayStepBinding fragmentDayStepBinding8 = ktxRunOnUi.binding;
                                        if (fragmentDayStepBinding8 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepBinding8 = null;
                                        }
                                        fragmentDayStepBinding8.w.setText(strValueOf2);
                                    } else {
                                        FragmentDayStepBinding fragmentDayStepBinding9 = ktxRunOnUi.binding;
                                        if (fragmentDayStepBinding9 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            fragmentDayStepBinding9 = null;
                                        }
                                        fragmentDayStepBinding9.w.setText("---");
                                    }
                                    FragmentDayStepBinding fragmentDayStepBinding10 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding10 = null;
                                    }
                                    fragmentDayStepBinding10.x.setText("mile");
                                    FragmentDayStepBinding fragmentDayStepBinding11 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding11 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding11 = null;
                                    }
                                    fragmentDayStepBinding11.x.setText(ktxRunOnUi.getString(R.string.qc_text_6666011));
                                }
                                if (sportPlusDetailQuerySportByDate.getDistance() <= 0.0f && sportPlusDetailQuerySportByDate.getCalories() <= 0.0f && sportPlusDetailQuerySportByDate.getDuration() <= 0) {
                                    FragmentDayStepBinding fragmentDayStepBinding12 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding12 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding12 = null;
                                    }
                                    ViewKt.gone(fragmentDayStepBinding12.x);
                                    FragmentDayStepBinding fragmentDayStepBinding13 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding13 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding13 = null;
                                    }
                                    ViewKt.visible(fragmentDayStepBinding13.b);
                                    FragmentDayStepBinding fragmentDayStepBinding14 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding14 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding14 = null;
                                    }
                                    fragmentDayStepBinding14.w.setText("--");
                                    FragmentDayStepBinding fragmentDayStepBinding15 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding15 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding15 = null;
                                    }
                                    fragmentDayStepBinding15.e.setText("--:--:--");
                                    FragmentDayStepBinding fragmentDayStepBinding16 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding16 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding16 = null;
                                    }
                                    fragmentDayStepBinding16.y.setText("--");
                                    FragmentDayStepBinding fragmentDayStepBinding17 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding17 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding17 = null;
                                    }
                                    fragmentDayStepBinding17.A.setText("--");
                                    if (sportPlusDetailQuerySportByDate.getDistance() > 0.0f) {
                                        if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                            FragmentDayStepBinding fragmentDayStepBinding18 = ktxRunOnUi.binding;
                                            if (fragmentDayStepBinding18 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            } else {
                                                fragmentDayStepBinding2 = fragmentDayStepBinding18;
                                            }
                                            fragmentDayStepBinding2.x.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                            return;
                                        }
                                        FragmentDayStepBinding fragmentDayStepBinding19 = ktxRunOnUi.binding;
                                        if (fragmentDayStepBinding19 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        } else {
                                            fragmentDayStepBinding2 = fragmentDayStepBinding19;
                                        }
                                        fragmentDayStepBinding2.x.setText(ktxRunOnUi.getString(R.string.qc_text_358));
                                        return;
                                    }
                                    FragmentDayStepBinding fragmentDayStepBinding20 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding20 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding20 = null;
                                    }
                                    ViewKt.gone(fragmentDayStepBinding20.x);
                                    if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                        FragmentDayStepBinding fragmentDayStepBinding21 = ktxRunOnUi.binding;
                                        if (fragmentDayStepBinding21 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        } else {
                                            fragmentDayStepBinding2 = fragmentDayStepBinding21;
                                        }
                                        fragmentDayStepBinding2.x.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                        return;
                                    }
                                    FragmentDayStepBinding fragmentDayStepBinding22 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding22 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentDayStepBinding2 = fragmentDayStepBinding22;
                                    }
                                    fragmentDayStepBinding2.x.setText(ktxRunOnUi.getString(R.string.qc_text_358));
                                    return;
                                }
                                if (sportPlusDetailQuerySportByDate.getDuration() > 0) {
                                    FragmentDayStepBinding fragmentDayStepBinding23 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding23 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding23 = null;
                                    }
                                    fragmentDayStepBinding23.e.setText(DateUtil.secondToStr(sportPlusDetailQuerySportByDate.getDuration()));
                                } else {
                                    FragmentDayStepBinding fragmentDayStepBinding24 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding24 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding24 = null;
                                    }
                                    fragmentDayStepBinding24.e.setText("--:--:--");
                                }
                                if (sportPlusDetailQuerySportByDate.getCalories() > 0.0f) {
                                    FragmentDayStepBinding fragmentDayStepBinding25 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding25 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding25 = null;
                                    }
                                    fragmentDayStepBinding25.y.setText(String.valueOf((int) (sportPlusDetailQuerySportByDate.getCalories() / 1000)));
                                } else {
                                    FragmentDayStepBinding fragmentDayStepBinding26 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding26 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding26 = null;
                                    }
                                    fragmentDayStepBinding26.y.setText("--");
                                }
                                if (sportPlusDetailQuerySportByDate.getAvgRate() > 0) {
                                    FragmentDayStepBinding fragmentDayStepBinding27 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding27 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding27 = null;
                                    }
                                    fragmentDayStepBinding27.A.setText(String.valueOf(sportPlusDetailQuerySportByDate.getAvgRate()));
                                } else {
                                    FragmentDayStepBinding fragmentDayStepBinding28 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding28 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        fragmentDayStepBinding28 = null;
                                    }
                                    fragmentDayStepBinding28.A.setText("--");
                                }
                                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                    FragmentDayStepBinding fragmentDayStepBinding29 = ktxRunOnUi.binding;
                                    if (fragmentDayStepBinding29 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentDayStepBinding2 = fragmentDayStepBinding29;
                                    }
                                    fragmentDayStepBinding2.x.setText(ktxRunOnUi.getString(R.string.qc_text_88));
                                    return;
                                }
                                FragmentDayStepBinding fragmentDayStepBinding30 = ktxRunOnUi.binding;
                                if (fragmentDayStepBinding30 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    fragmentDayStepBinding2 = fragmentDayStepBinding30;
                                }
                                fragmentDayStepBinding2.x.setText(ktxRunOnUi.getString(R.string.qc_text_358));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.daySportPlusDetail.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DayStepFragment dayStepFragment) {
                            invoke2(dayStepFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DayStepFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDayStepBinding fragmentDayStepBinding = ktxRunOnUi.binding;
                            if (fragmentDayStepBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayStepBinding = null;
                            }
                            ViewKt.gone(fragmentDayStepBinding.q);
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
    public static final void loadDataOnce$lambda$2$lambda$0(DayStepFragment this$0, View view) {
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
    public static final void loadDataOnce$lambda$2$lambda$1(DayStepFragment this$0, FragmentDayStepBinding this_run, StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (stepDataBean != null) {
            FragmentDayStepBinding fragmentDayStepBinding = this$0.binding;
            if (fragmentDayStepBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayStepBinding = null;
            }
            fragmentDayStepBinding.N.setText(DateUtil.dayMinToStr((int) (stepDataBean.getTimeStamp() / ((long) 60))));
            this_run.E.setText(String.valueOf(stepDataBean.getSteps()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4(DayStepFragment this$0, View view) {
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
    public static final void loadDataOnce$lambda$5(DayStepFragment this$0, View view) {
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
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.queryTarget.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayStepFragment dayStepFragment) {
                invoke2(dayStepFragment);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [T, com.qcwireless.smart.ui.base.repository.entity.TargetEntity] */
            /* JADX WARN: Type inference failed for: r1v29, types: [T, com.qcwireless.smart.ui.base.repository.entity.TargetEntity] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final DayStepFragment ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? QueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                objectRef.element = QueryTarget;
                if (QueryTarget == 0) {
                    objectRef.element = TargetEntity.INSTANCE.getDeFault();
                }
                ktxRunOnBgSingle.target = (TargetEntity) objectRef.element;
                FragmentDayStepBinding fragmentDayStepBinding = ktxRunOnBgSingle.binding;
                if (fragmentDayStepBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayStepBinding = null;
                }
                FragmentDayStepBinding fragmentDayStepBinding2 = fragmentDayStepBinding;
                final String str = step;
                final float f = distanceSource;
                final int i = calorie;
                final String str2 = distance;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                final String string = companion.getInstance().getMetric() ? ktxRunOnBgSingle.getString(R.string.qc_text_88) : ktxRunOnBgSingle.getString(R.string.qc_text_358);
                Intrinsics.checkNotNull(string);
                ThreadExtKt.ktxRunOnUi(fragmentDayStepBinding2, new Function1<FragmentDayStepBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment$queryTarget$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepBinding fragmentDayStepBinding3) {
                        invoke2(fragmentDayStepBinding3);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FragmentDayStepBinding ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ktxRunOnUi.L.setText(str);
                        ktxRunOnUi.M.setText("/" + objectRef.element.getGoalSteps() + ktxRunOnBgSingle.getString(R.string.qc_text_82));
                        ktxRunOnUi.i.setProgress((Integer.parseInt(str) * 100) / objectRef.element.getGoalSteps());
                        if (UserConfig.INSTANCE.getInstance().getMetric()) {
                            ktxRunOnUi.h.setProgress((int) ((f * 100) / objectRef.element.getGoalDistance()));
                        } else {
                            ktxRunOnUi.h.setProgress((int) ((MetricUtilsKt.kmToIn(f) * 100) / objectRef.element.getGoalDistance()));
                        }
                        if (objectRef.element.getGoalCalorie() <= 1.0f) {
                            ktxRunOnUi.g.setProgress((i * 100) / 200);
                        } else {
                            ktxRunOnUi.g.setProgress((i * 100) / ((int) objectRef.element.getGoalCalorie()));
                        }
                    }
                });
                try {
                    if (companion.getInstance().getMetric()) {
                        final int goalDistance = (int) ((TargetEntity) objectRef.element).getGoalDistance();
                        ThreadExtKt.ktxRunOnUi(fragmentDayStepBinding2, new Function1<FragmentDayStepBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment$queryTarget$1$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepBinding fragmentDayStepBinding3) {
                                invoke2(fragmentDayStepBinding3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull FragmentDayStepBinding ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                ktxRunOnUi.H.setText(String.valueOf(str2));
                                ktxRunOnUi.I.setText("/" + goalDistance + string);
                            }
                        });
                    } else {
                        final int goalDistance2 = (int) ((TargetEntity) objectRef.element).getGoalDistance();
                        ThreadExtKt.ktxRunOnUi(fragmentDayStepBinding2, new Function1<FragmentDayStepBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment$queryTarget$1$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepBinding fragmentDayStepBinding3) {
                                invoke2(fragmentDayStepBinding3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull FragmentDayStepBinding ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                ktxRunOnUi.H.setText(String.valueOf(str2));
                                ktxRunOnUi.I.setText("/" + goalDistance2 + string);
                            }
                        });
                    }
                } catch (Exception unused) {
                }
                ThreadExtKt.ktxRunOnUi(fragmentDayStepBinding2, new Function1<FragmentDayStepBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment$queryTarget$1$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FragmentDayStepBinding fragmentDayStepBinding3) {
                        invoke2(fragmentDayStepBinding3);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FragmentDayStepBinding ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ktxRunOnUi.C.setText(String.valueOf(i));
                        ktxRunOnUi.D.setText("/" + ((int) objectRef.element.getGoalCalorie()) + ktxRunOnBgSingle.getString(R.string.qc_text_110));
                    }
                });
            }
        });
    }

    private final void syncTodayStep() {
        StepDetailRepository.Companion companion = StepDetailRepository.INSTANCE;
        companion.getGetInstance().syncTodayStep(new BaseDeviceResult<TodaySportDataRsp>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.syncTodayStep.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull TodaySportDataRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                XLog.i("-----1");
            }
        });
        companion.getGetInstance().syncTodayStepDetail(0, new BaseDeviceResult<ReadDetailSportDataRsp>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.syncTodayStep.2
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadDetailSportDataRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<C10272, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment$syncTodayStep$2$result$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DayStepFragment.C10272 c10272) {
                        invoke2(c10272);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull DayStepFragment.C10272 ktxRunOnBgSingleAnother) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                        StepDetailRepository getInstance = StepDetailRepository.INSTANCE.getGetInstance();
                        String y_m_d = new DateUtil().getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        getInstance.queryStepDetail(y_m_d);
                    }
                });
                DayStepFragmentViewModel viewModel = DayStepFragment.this.getViewModel();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                viewModel.queryStepDetailByDate(y_m_d);
            }
        });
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
        final FragmentDayStepBinding fragmentDayStepBinding = this.binding;
        FragmentDayStepBinding fragmentDayStepBinding2 = null;
        if (fragmentDayStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepBinding = null;
        }
        fragmentDayStepBinding.j.setDateUtil(new DateUtil());
        fragmentDayStepBinding.j.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                fragmentDayStepBinding.j.setDateUtil(dateUtil);
                DayStepFragmentViewModel viewModel2 = this.getViewModel();
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                viewModel2.queryStepDetailByDate(y_m_d2);
                this.date = dateUtil;
            }
        });
        fragmentDayStepBinding.j.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayStepFragment.loadDataOnce$lambda$2$lambda$0(this.a, view);
            }
        });
        fragmentDayStepBinding.k.setListener(new QStepBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.k7.b
            @Override // com.qcwireless.smart.ui.base.view.QStepBarChart.OnSelectedListener
            public final void onSelected(StepDataBean stepDataBean) {
                DayStepFragment.loadDataOnce$lambda$2$lambda$1(this.a, fragmentDayStepBinding, stepDataBean);
            }
        });
        LiveData<DayStepFragmentViewModel.DayStepUI> uiState = getViewModel().getUiState();
        final Function1<DayStepFragmentViewModel.DayStepUI, Unit> function1 = new Function1<DayStepFragmentViewModel.DayStepUI, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayStepFragmentViewModel.DayStepUI dayStepUI) {
                invoke2(dayStepUI);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0125  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0142  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x015f  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0163  */
            /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r10v1 */
            /* JADX WARN: Type inference failed for: r10v2 */
            /* JADX WARN: Type inference failed for: r4v10 */
            /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v15 */
            /* JADX WARN: Type inference failed for: r4v20 */
            /* JADX WARN: Type inference failed for: r4v21 */
            /* JADX WARN: Type inference failed for: r4v8, types: [boolean] */
            /* JADX WARN: Type inference failed for: r4v9 */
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
                    Method dump skipped, instruction units count: 374
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.step.day.DayStepFragment.AnonymousClass2.invoke2(com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel$DayStepUI):void");
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DayStepFragment.loadDataOnce$lambda$3(function1, obj);
            }
        });
        FragmentDayStepBinding fragmentDayStepBinding3 = this.binding;
        if (fragmentDayStepBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepBinding3 = null;
        }
        fragmentDayStepBinding3.q.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayStepFragment.loadDataOnce$lambda$4(this.a, view);
            }
        });
        FragmentDayStepBinding fragmentDayStepBinding4 = this.binding;
        if (fragmentDayStepBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayStepBinding2 = fragmentDayStepBinding4;
        }
        fragmentDayStepBinding2.J.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k7.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayStepFragment.loadDataOnce$lambda$5(this.a, view);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentDayStepBinding fragmentDayStepBindingInflate = FragmentDayStepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentDayStepBindingInflate, "inflate(...)");
        this.binding = fragmentDayStepBindingInflate;
        if (fragmentDayStepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayStepBindingInflate = null;
        }
        return fragmentDayStepBindingInflate.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof ManualRefreshEvent ? true : messageEvent instanceof HomeStepRefreshEvent) {
            ThreadExtKt.ktxRunOnUi(this, new Function1<DayStepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragment.onMessageEvent.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DayStepFragment dayStepFragment) {
                    invoke2(dayStepFragment);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DayStepFragment ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    FragmentDayStepBinding fragmentDayStepBinding = ktxRunOnUi.binding;
                    if (fragmentDayStepBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayStepBinding = null;
                    }
                    fragmentDayStepBinding.j.setDateUtil(ktxRunOnUi.date);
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
            daySportPlusDetail(this.date);
            return;
        }
        if (messageEvent instanceof CalendarNotifyEvent) {
            DateUtil date = ((CalendarNotifyEvent) messageEvent).getDate();
            this.date = date;
            FragmentDayStepBinding fragmentDayStepBinding = this.binding;
            if (fragmentDayStepBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayStepBinding = null;
            }
            fragmentDayStepBinding.j.setDateUtil(date);
            XLog.i(date.getY_M_D());
            DayStepFragmentViewModel viewModel2 = getViewModel();
            String y_m_d2 = date.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
            viewModel2.queryStepDetailByDate(y_m_d2);
        }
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
