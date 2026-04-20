package com.qcwireless.smart.ui.home.bp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.StartHeartRateReq;
import com.oudmon.ble.base.communication.req.StopHeartRateReq;
import com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener;
import com.oudmon.ble.base.communication.rsp.DeviceNotifyRsp;
import com.oudmon.ble.base.communication.rsp.StartHeartRateRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.dialog.WearingDetectionDialog;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityBloodPressureBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.view.QBloodPressureChartView;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.bp.BloodPressureActivity;
import com.qcwireless.smart.ui.home.bp.BloodPressureViewModel;
import com.qcwireless.smart.ui.home.bp.adapter.ManualBloodPressureDetailAdapter;
import com.qcwireless.smart.ui.home.bp.bean.BpDetailBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002klB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u0003R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\u00060.R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R.\u00108\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010)R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010R\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/BloodPressureActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualBloodPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "secondsDown", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onStop", "onDestroy", "Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel;", "a", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel;", "viewModel", "Lcom/qcwireless/smart/databinding/ActivityBloodPressureBinding;", "b", "Lcom/qcwireless/smart/databinding/ActivityBloodPressureBinding;", "binding", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Lcom/qcwireless/smart/ui/home/bp/BloodPressureActivity$MyDeviceNotifyListener;", "e", "Lcom/qcwireless/smart/ui/home/bp/BloodPressureActivity$MyDeviceNotifyListener;", "deviceNotifyListener", "f", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "g", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "h", "selectDate", "Lcom/qcwireless/smart/ui/home/bp/adapter/ManualBloodPressureDetailAdapter;", "i", "Lcom/qcwireless/smart/ui/home/bp/adapter/ManualBloodPressureDetailAdapter;", "adapter", "", "j", "Z", "startMeasure", "", "k", "I", "getSbp", "()I", "setSbp", "(I)V", "sbp", "l", "getDbp", "setDbp", "dbp", "Landroid/view/animation/ScaleAnimation;", "m", "Landroid/view/animation/ScaleAnimation;", "animation", "Landroid/view/animation/AlphaAnimation;", "n", "Landroid/view/animation/AlphaAnimation;", "alphaAnimation", "Landroid/os/CountDownTimer;", "o", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/Handler;", "p", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "q", "Ljava/lang/Runnable;", "getHeartRunnable", "()Ljava/lang/Runnable;", "setHeartRunnable", "(Ljava/lang/Runnable;)V", "heartRunnable", "CalendarSelectListener", "MyDeviceNotifyListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodPressureActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodPressureActivity.kt\ncom/qcwireless/smart/ui/home/bp/BloodPressureActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,561:1\n54#2,3:562\n16#3,9:565\n25#3,2:575\n86#3,38:577\n27#3:615\n16#3,9:616\n25#3,2:626\n86#3,38:628\n27#3:666\n1#4:574\n1#4:625\n*S KotlinDebug\n*F\n+ 1 BloodPressureActivity.kt\ncom/qcwireless/smart/ui/home/bp/BloodPressureActivity\n*L\n59#1:562,3\n105#1:565,9\n105#1:575,2\n105#1:577,38\n105#1:615\n305#1:616,9\n305#1:626,2\n305#1:628,38\n305#1:666\n105#1:574\n305#1:625\n*E\n"})
public final class BloodPressureActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActivityBloodPressureBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MyDeviceNotifyListener deviceNotifyListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Map map;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DateUtil selectDate;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ManualBloodPressureDetailAdapter adapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int sbp;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int dbp;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ScaleAnimation animation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public AlphaAnimation alphaAnimation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Runnable heartRunnable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/BloodPressureActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/bp/BloodPressureActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = BloodPressureActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final BloodPressureActivity bloodPressureActivity = BloodPressureActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodPressureActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        ActivityBloodPressureBinding activityBloodPressureBinding = null;
                        if (dateUtil.futureDate()) {
                            String string = bloodPressureActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            return;
                        }
                        bloodPressureActivity.selectDate = dateUtil;
                        bloodPressureActivity.date = dateUtil;
                        ActivityBloodPressureBinding activityBloodPressureBinding2 = bloodPressureActivity.binding;
                        if (activityBloodPressureBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodPressureBinding2 = null;
                        }
                        activityBloodPressureBinding2.l.setDateUtil(dateUtil);
                        bloodPressureActivity.getViewModel().queryBloodPressureByDate(dateUtil);
                        bloodPressureActivity.queryManualBloodPressure(dateUtil);
                        if (dateUtil.isToday()) {
                            ActivityBloodPressureBinding activityBloodPressureBinding3 = bloodPressureActivity.binding;
                            if (activityBloodPressureBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodPressureBinding3 = null;
                            }
                            ViewKt.visible(activityBloodPressureBinding3.e);
                            ActivityBloodPressureBinding activityBloodPressureBinding4 = bloodPressureActivity.binding;
                            if (activityBloodPressureBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityBloodPressureBinding = activityBloodPressureBinding4;
                            }
                            ViewKt.visible(activityBloodPressureBinding.f);
                            return;
                        }
                        ActivityBloodPressureBinding activityBloodPressureBinding5 = bloodPressureActivity.binding;
                        if (activityBloodPressureBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodPressureBinding5 = null;
                        }
                        ViewKt.gone(activityBloodPressureBinding5.e);
                        ActivityBloodPressureBinding activityBloodPressureBinding6 = bloodPressureActivity.binding;
                        if (activityBloodPressureBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityBloodPressureBinding = activityBloodPressureBinding6;
                        }
                        ViewKt.gone(activityBloodPressureBinding.f);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/BloodPressureActivity$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/home/bp/BloodPressureActivity;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener extends DeviceNotifyListener {
        public MyDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0 && resultEntity.getDataType() == 2) {
                BloodPressureActivity.this.getViewModel().syncBp();
            }
        }
    }

    public BloodPressureActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<BloodPressureViewModel>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.bp.BloodPressureViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BloodPressureViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(BloodPressureViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
        this.map = new HashMap();
        this.selectDate = new DateUtil();
        this.sbp = 120;
        this.dbp = 80;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.j6.b
            @Override // java.lang.Runnable
            public final void run() {
                BloodPressureActivity.heartRunnable$lambda$13(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BloodPressureViewModel getViewModel() {
        return (BloodPressureViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$13(BloodPressureActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        ActivityBloodPressureBinding activityBloodPressureBinding = this$0.binding;
        if (activityBloodPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding = null;
        }
        activityBloodPressureBinding.e.setText(this$0.getString(R.string.qc_text_76660010));
        ActivityBloodPressureBinding activityBloodPressureBinding2 = this$0.binding;
        if (activityBloodPressureBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding2 = null;
        }
        activityBloodPressureBinding2.i.clearAnimation();
        ActivityBloodPressureBinding activityBloodPressureBinding3 = this$0.binding;
        if (activityBloodPressureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding3 = null;
        }
        activityBloodPressureBinding3.s.clearAnimation();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodPressure((byte) this$0.sbp, (byte) this$0.dbp), null);
        BloodPressureRepository.INSTANCE.getGetInstance().saveManualBloodPressure((int) new DateUtil().getUnixTimestamp(), (byte) this$0.sbp, (byte) this$0.dbp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryManualBloodPressure(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.queryManualBloodPressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity bloodPressureActivity) {
                invoke2(bloodPressureActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodPressureActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                BloodPressureRepository getInstance = BloodPressureRepository.INSTANCE.getGetInstance();
                String y_m_d = date.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<BloodPressureManualEntity> listQueryManualBloodPressure = getInstance.queryManualBloodPressure(y_m_d);
                ktxRunOnBgSingle.getViewModel().getManualList().clear();
                XLog.i(Integer.valueOf(listQueryManualBloodPressure.size()));
                for (BloodPressureManualEntity bloodPressureManualEntity : listQueryManualBloodPressure) {
                    ktxRunOnBgSingle.getViewModel().getManualList().add(new BpDetailBean(new DateUtil(bloodPressureManualEntity.getTimestamp(), true).getTodayMinNoPlus(), bloodPressureManualEntity.getSbp(), bloodPressureManualEntity.getDbp(), bloodPressureManualEntity.getTimestamp()));
                }
                final DateUtil dateUtil = date;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<BloodPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.queryManualBloodPressure.1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity bloodPressureActivity) {
                        invoke2(bloodPressureActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodPressureActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualBloodPressureDetailAdapter manualBloodPressureDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() == 0) {
                            XLog.i(dateUtil.getY_M_D());
                            if (dateUtil.isToday()) {
                                ActivityBloodPressureBinding activityBloodPressureBinding = ktxRunOnUi.binding;
                                if (activityBloodPressureBinding == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityBloodPressureBinding = null;
                                }
                                ViewKt.visible(activityBloodPressureBinding.o);
                                ActivityBloodPressureBinding activityBloodPressureBinding2 = ktxRunOnUi.binding;
                                if (activityBloodPressureBinding2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityBloodPressureBinding2 = null;
                                }
                                ViewKt.gone(activityBloodPressureBinding2.n);
                                ActivityBloodPressureBinding activityBloodPressureBinding3 = ktxRunOnUi.binding;
                                if (activityBloodPressureBinding3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityBloodPressureBinding3 = null;
                                }
                                ViewKt.visible(activityBloodPressureBinding3.z);
                            } else {
                                ActivityBloodPressureBinding activityBloodPressureBinding4 = ktxRunOnUi.binding;
                                if (activityBloodPressureBinding4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityBloodPressureBinding4 = null;
                                }
                                ViewKt.visible(activityBloodPressureBinding4.n);
                                ActivityBloodPressureBinding activityBloodPressureBinding5 = ktxRunOnUi.binding;
                                if (activityBloodPressureBinding5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityBloodPressureBinding5 = null;
                                }
                                ViewKt.gone(activityBloodPressureBinding5.z);
                                ActivityBloodPressureBinding activityBloodPressureBinding6 = ktxRunOnUi.binding;
                                if (activityBloodPressureBinding6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityBloodPressureBinding6 = null;
                                }
                                ViewKt.gone(activityBloodPressureBinding6.o);
                            }
                        } else {
                            ActivityBloodPressureBinding activityBloodPressureBinding7 = ktxRunOnUi.binding;
                            if (activityBloodPressureBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodPressureBinding7 = null;
                            }
                            ViewKt.visible(activityBloodPressureBinding7.n);
                            ActivityBloodPressureBinding activityBloodPressureBinding8 = ktxRunOnUi.binding;
                            if (activityBloodPressureBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodPressureBinding8 = null;
                            }
                            ViewKt.gone(activityBloodPressureBinding8.z);
                            ActivityBloodPressureBinding activityBloodPressureBinding9 = ktxRunOnUi.binding;
                            if (activityBloodPressureBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodPressureBinding9 = null;
                            }
                            ViewKt.visible(activityBloodPressureBinding9.o);
                        }
                        ManualBloodPressureDetailAdapter manualBloodPressureDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualBloodPressureDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualBloodPressureDetailAdapter = manualBloodPressureDetailAdapter2;
                        }
                        manualBloodPressureDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.secondsDown.1
            {
                super(25000L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                if (((int) (p0 / ((long) 500))) % 2 == 0) {
                    final BloodPressureActivity bloodPressureActivity = BloodPressureActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08821, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$secondsDown$1$onTick$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity.CountDownTimerC08821 countDownTimerC08821) {
                            invoke2(countDownTimerC08821);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BloodPressureActivity.CountDownTimerC08821 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBloodPressureBinding activityBloodPressureBinding = bloodPressureActivity.binding;
                            if (activityBloodPressureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodPressureBinding = null;
                            }
                            activityBloodPressureBinding.s.setText("--");
                        }
                    });
                } else {
                    final BloodPressureActivity bloodPressureActivity2 = BloodPressureActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08821, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$secondsDown$1$onTick$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity.CountDownTimerC08821 countDownTimerC08821) {
                            invoke2(countDownTimerC08821);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BloodPressureActivity.CountDownTimerC08821 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBloodPressureBinding activityBloodPressureBinding = bloodPressureActivity2.binding;
                            if (activityBloodPressureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodPressureBinding = null;
                            }
                            activityBloodPressureBinding.s.setText("-");
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$10(final BloodPressureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlphaAnimation alphaAnimation = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        if (this$0.startMeasure) {
            this$0.startMeasure = false;
            ActivityBloodPressureBinding activityBloodPressureBinding = this$0.binding;
            if (activityBloodPressureBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodPressureBinding = null;
            }
            activityBloodPressureBinding.i.clearAnimation();
            ActivityBloodPressureBinding activityBloodPressureBinding2 = this$0.binding;
            if (activityBloodPressureBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodPressureBinding2 = null;
            }
            activityBloodPressureBinding2.s.clearAnimation();
            CountDownTimer countDownTimer = this$0.countDownTimer;
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
            ActivityBloodPressureBinding activityBloodPressureBinding3 = this$0.binding;
            if (activityBloodPressureBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodPressureBinding3 = null;
            }
            activityBloodPressureBinding3.e.setText(this$0.getString(R.string.qc_text_76660010));
            this$0.handler.removeCallbacks(this$0.heartRunnable);
            ActivityBloodPressureBinding activityBloodPressureBinding4 = this$0.binding;
            if (activityBloodPressureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodPressureBinding4 = null;
            }
            activityBloodPressureBinding4.s.setText("--");
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodPressure((byte) 0, (byte) 0), null);
            return;
        }
        this$0.startMeasure = true;
        this$0.secondsDown();
        ActivityBloodPressureBinding activityBloodPressureBinding5 = this$0.binding;
        if (activityBloodPressureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding5 = null;
        }
        activityBloodPressureBinding5.e.setText(this$0.getString(R.string.qc_text_76660011));
        ActivityBloodPressureBinding activityBloodPressureBinding6 = this$0.binding;
        if (activityBloodPressureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding6 = null;
        }
        ImageView imageView = activityBloodPressureBinding6.i;
        ScaleAnimation scaleAnimation = this$0.animation;
        if (scaleAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation = null;
        }
        imageView.startAnimation(scaleAnimation);
        ActivityBloodPressureBinding activityBloodPressureBinding7 = this$0.binding;
        if (activityBloodPressureBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding7 = null;
        }
        TextView textView = activityBloodPressureBinding7.s;
        AlphaAnimation alphaAnimation2 = this$0.alphaAnimation;
        if (alphaAnimation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
        } else {
            alphaAnimation = alphaAnimation2;
        }
        textView.startAnimation(alphaAnimation);
        CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 2), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$setupViews$10$1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                ActivityBloodPressureBinding activityBloodPressureBinding8 = null;
                if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 2) {
                    XLog.i(Integer.valueOf(resultEntity.getSbp()));
                    XLog.i(Integer.valueOf(resultEntity.getDbp()));
                    if (resultEntity.getSbp() > 0) {
                        this.a.setSbp(resultEntity.getSbp());
                        this.a.setDbp(resultEntity.getDbp());
                        if (this.a.startMeasure) {
                            ActivityBloodPressureBinding activityBloodPressureBinding9 = this.a.binding;
                            if (activityBloodPressureBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodPressureBinding9 = null;
                            }
                            activityBloodPressureBinding9.s.setText(this.a.getSbp() + "/" + this.a.getDbp());
                            CountDownTimer countDownTimer2 = this.a.countDownTimer;
                            if (countDownTimer2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                                countDownTimer2 = null;
                            }
                            countDownTimer2.cancel();
                            ActivityBloodPressureBinding activityBloodPressureBinding10 = this.a.binding;
                            if (activityBloodPressureBinding10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityBloodPressureBinding8 = activityBloodPressureBinding10;
                            }
                            activityBloodPressureBinding8.s.clearAnimation();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (resultEntity.getErrCode() == 1) {
                    if (UserConfig.INSTANCE.getInstance().getIsBindBand()) {
                        String string2 = this.a.getString(R.string.qc_text_6666064);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                    } else {
                        WearingDetectionDialog.Builder builder = new WearingDetectionDialog.Builder();
                        String string3 = this.a.getString(R.string.qc_text_46);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        WearingDetectionDialog.Builder confirmMessage = builder.setConfirmMessage(string3);
                        String string4 = this.a.getString(R.string.qc_text_47);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        WearingDetectionDialog.Builder cancelMessage = confirmMessage.setCancelMessage(string4);
                        String string5 = this.a.getString(R.string.qc_muslim_52);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        WearingDetectionDialog wearingDetectionDialogBuild = cancelMessage.setContent(string5).build();
                        wearingDetectionDialogBuild.show(this.a.getSupportFragmentManager(), "wearing_detection");
                        final BloodPressureActivity bloodPressureActivity = this.a;
                        wearingDetectionDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$setupViews$10$1$onDataResponse$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                                invoke2(view2);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull View it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                BloodPressureActivity bloodPressureActivity2 = bloodPressureActivity;
                                ArrayList<Pair> arrayList = new ArrayList();
                                Intent intent = new Intent(bloodPressureActivity2, (Class<?>) RevisionActivity.class);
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
                                bloodPressureActivity2.startActivity(intent);
                            }
                        });
                    }
                }
                ActivityBloodPressureBinding activityBloodPressureBinding11 = this.a.binding;
                if (activityBloodPressureBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding11 = null;
                }
                activityBloodPressureBinding11.i.clearAnimation();
                ActivityBloodPressureBinding activityBloodPressureBinding12 = this.a.binding;
                if (activityBloodPressureBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding12 = null;
                }
                activityBloodPressureBinding12.s.clearAnimation();
                this.a.startMeasure = false;
                ActivityBloodPressureBinding activityBloodPressureBinding13 = this.a.binding;
                if (activityBloodPressureBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBloodPressureBinding8 = activityBloodPressureBinding13;
                }
                activityBloodPressureBinding8.e.setText(this.a.getString(R.string.qc_text_76660010));
                this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                if (resultEntity.getErrCode() != 0) {
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                }
            }
        });
        this$0.handler.removeCallbacks(this$0.heartRunnable);
        this$0.handler.postDelayed(this$0.heartRunnable, 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$12(BloodPressureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this$0.date.getUnixTimestamp());
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) ManualBloodPressureDetailActivity.class);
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
    public static final void setupViews$lambda$3$lambda$0(BloodPressureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) BloodPressureGuideActivity.class);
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
    public static final void setupViews$lambda$3$lambda$2(BloodPressureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCalendarDialog(this$0, this$0.map, this$0.selectDate);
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
    public static final void setupViews$lambda$6(BloodPressureActivity this$0, final QBloodPressureChartView.BpDataBean bpDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bpDataBean != null) {
            if (bpDataBean.getSbp() == 0) {
                ThreadExtKt.ktxRunOnUi(this$0, new Function1<BloodPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$setupViews$4$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity bloodPressureActivity) {
                        invoke2(bloodPressureActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodPressureActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ActivityBloodPressureBinding activityBloodPressureBinding = ktxRunOnUi.binding;
                        if (activityBloodPressureBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodPressureBinding = null;
                        }
                        activityBloodPressureBinding.c.setText("--/--");
                    }
                });
            } else {
                ThreadExtKt.ktxRunOnUi(this$0, new Function1<BloodPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$setupViews$4$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity bloodPressureActivity) {
                        invoke2(bloodPressureActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodPressureActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        String str = bpDataBean.getSbp() + "/" + bpDataBean.getDbp();
                        ActivityBloodPressureBinding activityBloodPressureBinding = ktxRunOnUi.binding;
                        if (activityBloodPressureBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodPressureBinding = null;
                        }
                        activityBloodPressureBinding.c.setText(str);
                    }
                });
            }
            ActivityBloodPressureBinding activityBloodPressureBinding = this$0.binding;
            if (activityBloodPressureBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodPressureBinding = null;
            }
            activityBloodPressureBinding.u.setText(DateUtil.dayMinToStr(bpDataBean.getMin()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8(BloodPressureActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityBloodPressureBinding activityBloodPressureBinding = this$0.binding;
            if (activityBloodPressureBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodPressureBinding = null;
            }
            QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = activityBloodPressureBinding.m;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemTitleSubTitleSystem.setChecked(deviceSetting2.getBpSwitch());
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 != null) {
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setBpSwitch(z);
            BloodPressureViewModel viewModel = this$0.getViewModel();
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting4;
            }
            viewModel.saveDeviceSetting(deviceAddressNoClear, deviceSetting);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$9(BloodPressureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityBloodPressureBinding activityBloodPressureBinding = this$0.binding;
        ActivityBloodPressureBinding activityBloodPressureBinding2 = null;
        if (activityBloodPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding = null;
        }
        if (activityBloodPressureBinding.m.getTextLines() == 2) {
            ActivityBloodPressureBinding activityBloodPressureBinding3 = this$0.binding;
            if (activityBloodPressureBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodPressureBinding3 = null;
            }
            activityBloodPressureBinding3.m.startAnim(180.0f);
            ActivityBloodPressureBinding activityBloodPressureBinding4 = this$0.binding;
            if (activityBloodPressureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBloodPressureBinding2 = activityBloodPressureBinding4;
            }
            activityBloodPressureBinding2.m.setTextLines(20);
            return;
        }
        ActivityBloodPressureBinding activityBloodPressureBinding5 = this$0.binding;
        if (activityBloodPressureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding5 = null;
        }
        activityBloodPressureBinding5.m.startAnim(360.0f);
        ActivityBloodPressureBinding activityBloodPressureBinding6 = this$0.binding;
        if (activityBloodPressureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodPressureBinding2 = activityBloodPressureBinding6;
        }
        activityBloodPressureBinding2.m.setTextLines(2);
    }

    private final void showCalendarDialog(Activity activity, Map<String, Calendar> mSchemeDates, final DateUtil date) {
        CenterDialog.Builder builder = new CenterDialog.Builder(activity);
        builder.setContentView(R.layout.layout_dialog_calendar);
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final BloodPressureActivity bloodPressureActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C08831, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity.C08831 c08831) {
                        invoke2(c08831);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodPressureActivity.C08831 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        bloodPressureActivity.setMap(BloodPressureRepository.INSTANCE.getGetInstance().calendarBloodPressure(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(bloodPressureActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.j6.c
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                BloodPressureActivity.showCalendarDialog$lambda$14(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$14(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, BloodPressureActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity bloodPressureActivity) {
                invoke2(bloodPressureActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodPressureActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(BloodPressureRepository.INSTANCE.getGetInstance().calendarBloodPressure(i, i2));
                calendarView.setSchemeDate(ktxRunOnBgSingle.getMap());
            }
        });
    }

    public final int getDbp() {
        return this.dbp;
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    public final int getSbp() {
        return this.sbp;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBloodPressureBinding activityBloodPressureBindingInflate = ActivityBloodPressureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBloodPressureBindingInflate, "inflate(...)");
        this.binding = activityBloodPressureBindingInflate;
        if (activityBloodPressureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBindingInflate = null;
        }
        ConstraintLayout root = activityBloodPressureBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BleOperateManager.getInstance().removeOutDeviceListener(2);
        if (this.startMeasure) {
            this.handler.removeCallbacks(this.heartRunnable);
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodPressure((byte) 0, (byte) 0), null);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.date.isToday()) {
            getViewModel().queryBloodPressureByDate(this.date);
            queryManualBloodPressure(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityBloodPressureBinding activityBloodPressureBinding = this.binding;
        MyDeviceNotifyListener myDeviceNotifyListener = null;
        if (activityBloodPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding = null;
        }
        activityBloodPressureBinding.e.setText(getString(R.string.qc_text_76660010));
        this.deviceNotifyListener = new MyDeviceNotifyListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyDeviceNotifyListener myDeviceNotifyListener2 = this.deviceNotifyListener;
        if (myDeviceNotifyListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceNotifyListener");
        } else {
            myDeviceNotifyListener = myDeviceNotifyListener2;
        }
        bleOperateManager.addOutDeviceListener(2, myDeviceNotifyListener);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            if (this.startMeasure) {
                this.startMeasure = false;
                this.handler.removeCallbacks(this.heartRunnable);
                CountDownTimer countDownTimer = this.countDownTimer;
                if (countDownTimer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                    countDownTimer = null;
                }
                countDownTimer.cancel();
                ActivityBloodPressureBinding activityBloodPressureBinding = this.binding;
                if (activityBloodPressureBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding = null;
                }
                activityBloodPressureBinding.s.setText("--");
                ActivityBloodPressureBinding activityBloodPressureBinding2 = this.binding;
                if (activityBloodPressureBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding2 = null;
                }
                activityBloodPressureBinding2.s.clearAnimation();
                ActivityBloodPressureBinding activityBloodPressureBinding3 = this.binding;
                if (activityBloodPressureBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding3 = null;
                }
                activityBloodPressureBinding3.i.clearAnimation();
                CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodOxygen((byte) 0), null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        BleOperateManager.getInstance().removeOutDeviceListener(2);
    }

    public final void setDbp(int i) {
        this.dbp = i;
    }

    public final void setHeartRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.heartRunnable = runnable;
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    public final void setSbp(int i) {
        this.sbp = i;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"SetTextI18n"})
    public void setupViews() {
        super.setupViews();
        getViewModel().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        getViewModel().queryLastData();
        this.adapter = new ManualBloodPressureDetailAdapter(this, getViewModel().getManualList());
        final ActivityBloodPressureBinding activityBloodPressureBinding = this.binding;
        ActivityBloodPressureBinding activityBloodPressureBinding2 = null;
        if (activityBloodPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding = null;
        }
        setStatusBarBackground(R.color.blood_pressure_bg);
        ViewKt.gone(activityBloodPressureBinding.p.b);
        activityBloodPressureBinding.p.h.setText(getString(R.string.qc_text_86));
        ViewKt.visible(activityBloodPressureBinding.p.g);
        activityBloodPressureBinding.p.g.setBackgroundResource(R.mipmap.app_desp);
        activityBloodPressureBinding.p.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodPressureActivity.setupViews$lambda$3$lambda$0(this.a, view);
            }
        });
        final QDateSwitchView qDateSwitchView = activityBloodPressureBinding.l;
        qDateSwitchView.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity$setupViews$1$2$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                this.a.date = dateUtil;
                this.a.selectDate = dateUtil;
                qDateSwitchView.setDateUtil(dateUtil);
                this.a.getViewModel().queryBloodPressureByDate(dateUtil);
                this.a.queryManualBloodPressure(dateUtil);
                ActivityBloodPressureBinding activityBloodPressureBinding3 = null;
                if (!this.a.date.isToday()) {
                    ViewKt.gone(activityBloodPressureBinding.e);
                    ActivityBloodPressureBinding activityBloodPressureBinding4 = this.a.binding;
                    if (activityBloodPressureBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodPressureBinding3 = activityBloodPressureBinding4;
                    }
                    ViewKt.gone(activityBloodPressureBinding3.f);
                    return;
                }
                ActivityBloodPressureBinding activityBloodPressureBinding5 = this.a.binding;
                if (activityBloodPressureBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding5 = null;
                }
                ViewKt.visible(activityBloodPressureBinding5.e);
                ActivityBloodPressureBinding activityBloodPressureBinding6 = this.a.binding;
                if (activityBloodPressureBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBloodPressureBinding3 = activityBloodPressureBinding6;
                }
                ViewKt.visible(activityBloodPressureBinding3.f);
            }
        });
        activityBloodPressureBinding.l.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j6.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodPressureActivity.setupViews$lambda$3$lambda$2(this.a, view);
            }
        });
        activityBloodPressureBinding.n.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityBloodPressureBinding.n;
        ManualBloodPressureDetailAdapter manualBloodPressureDetailAdapter = this.adapter;
        if (manualBloodPressureDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            manualBloodPressureDetailAdapter = null;
        }
        recyclerView.setAdapter(manualBloodPressureDetailAdapter);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, 1, 0.5f, 1, 0.5f);
        this.animation = scaleAnimation;
        scaleAnimation.setDuration(1500L);
        ScaleAnimation scaleAnimation2 = this.animation;
        if (scaleAnimation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation2 = null;
        }
        scaleAnimation2.setRepeatCount(-1);
        ScaleAnimation scaleAnimation3 = this.animation;
        if (scaleAnimation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation3 = null;
        }
        scaleAnimation3.setFillAfter(true);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.alphaAnimation = alphaAnimation;
        alphaAnimation.setDuration(500L);
        AlphaAnimation alphaAnimation2 = this.alphaAnimation;
        if (alphaAnimation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
            alphaAnimation2 = null;
        }
        alphaAnimation2.setRepeatMode(2);
        AlphaAnimation alphaAnimation3 = this.alphaAnimation;
        if (alphaAnimation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
            alphaAnimation3 = null;
        }
        alphaAnimation3.setRepeatCount(60);
        LiveData<BloodPressureViewModel.BloodPressureUI> uiState = getViewModel().getUiState();
        final Function1<BloodPressureViewModel.BloodPressureUI, Unit> function1 = new Function1<BloodPressureViewModel.BloodPressureUI, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureViewModel.BloodPressureUI bloodPressureUI) {
                invoke2(bloodPressureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BloodPressureViewModel.BloodPressureUI bloodPressureUI) {
                if (bloodPressureUI != null) {
                    ActivityBloodPressureBinding activityBloodPressureBinding3 = BloodPressureActivity.this.binding;
                    ActivityBloodPressureBinding activityBloodPressureBinding4 = null;
                    if (activityBloodPressureBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodPressureBinding3 = null;
                    }
                    activityBloodPressureBinding3.b.setData(bloodPressureUI.getListData(), bloodPressureUI.getToday());
                    if (bloodPressureUI.getListData().isEmpty()) {
                        ActivityBloodPressureBinding activityBloodPressureBinding5 = BloodPressureActivity.this.binding;
                        if (activityBloodPressureBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityBloodPressureBinding4 = activityBloodPressureBinding5;
                        }
                        activityBloodPressureBinding4.d.setRightText("");
                        return;
                    }
                    int min = bloodPressureUI.getListData().get(0).getMin();
                    ActivityBloodPressureBinding activityBloodPressureBinding6 = BloodPressureActivity.this.binding;
                    if (activityBloodPressureBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodPressureBinding4 = activityBloodPressureBinding6;
                    }
                    activityBloodPressureBinding4.d.setRightText(DateUtil.dayMinToStr(min));
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.j6.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodPressureActivity.setupViews$lambda$4(function1, obj);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function12 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateUtil dateUtil) {
                invoke2(dateUtil);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateUtil dateUtil) {
                BloodPressureActivity bloodPressureActivity = BloodPressureActivity.this;
                Intrinsics.checkNotNull(dateUtil);
                bloodPressureActivity.date = dateUtil;
                ActivityBloodPressureBinding activityBloodPressureBinding3 = BloodPressureActivity.this.binding;
                ActivityBloodPressureBinding activityBloodPressureBinding4 = null;
                if (activityBloodPressureBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding3 = null;
                }
                activityBloodPressureBinding3.l.setDateUtil(dateUtil);
                BloodPressureActivity.this.getViewModel().queryBloodPressureByDate(dateUtil);
                BloodPressureActivity.this.queryManualBloodPressure(dateUtil);
                if (BloodPressureActivity.this.date.isToday()) {
                    ActivityBloodPressureBinding activityBloodPressureBinding5 = BloodPressureActivity.this.binding;
                    if (activityBloodPressureBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodPressureBinding4 = activityBloodPressureBinding5;
                    }
                    ViewKt.visible(activityBloodPressureBinding4.e);
                    return;
                }
                ActivityBloodPressureBinding activityBloodPressureBinding6 = BloodPressureActivity.this.binding;
                if (activityBloodPressureBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBloodPressureBinding4 = activityBloodPressureBinding6;
                }
                ViewKt.gone(activityBloodPressureBinding4.e);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.j6.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodPressureActivity.setupViews$lambda$5(function12, obj);
            }
        });
        ActivityBloodPressureBinding activityBloodPressureBinding3 = this.binding;
        if (activityBloodPressureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding3 = null;
        }
        activityBloodPressureBinding3.b.setSelectedListener(new QBloodPressureChartView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.j6.g
            @Override // com.qcwireless.smart.ui.base.view.QBloodPressureChartView.OnSelectedListener
            public final void onSelected(QBloodPressureChartView.BpDataBean bpDataBean) {
                BloodPressureActivity.setupViews$lambda$6(this.a, bpDataBean);
            }
        });
        LiveData<DeviceSetting> deviceSetting = getViewModel().getDeviceSetting();
        final Function1<DeviceSetting, Unit> function13 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.setupViews.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSetting deviceSetting2) {
                invoke2(deviceSetting2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceSetting deviceSetting2) {
                BloodPressureActivity bloodPressureActivity = BloodPressureActivity.this;
                Intrinsics.checkNotNull(deviceSetting2);
                bloodPressureActivity.deviceSetting = deviceSetting2;
                ActivityBloodPressureBinding activityBloodPressureBinding4 = BloodPressureActivity.this.binding;
                if (activityBloodPressureBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodPressureBinding4 = null;
                }
                activityBloodPressureBinding4.m.setChecked(deviceSetting2.getBpSwitch());
            }
        };
        deviceSetting.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.j6.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodPressureActivity.setupViews$lambda$7(function13, obj);
            }
        });
        ActivityBloodPressureBinding activityBloodPressureBinding4 = this.binding;
        if (activityBloodPressureBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding4 = null;
        }
        activityBloodPressureBinding4.m.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.j6.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                BloodPressureActivity.setupViews$lambda$8(this.a, compoundButton, z);
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.setupViews.7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureActivity bloodPressureActivity) {
                invoke2(bloodPressureActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodPressureActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(BloodPressureRepository.INSTANCE.getGetInstance().calendarBloodPressure(ktxRunOnBgSingle.date.getYear(), ktxRunOnBgSingle.date.getMonth()));
            }
        });
        ActivityBloodPressureBinding activityBloodPressureBinding5 = this.binding;
        if (activityBloodPressureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding5 = null;
        }
        activityBloodPressureBinding5.d.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureActivity.setupViews.8
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) BloodPressureActivity.this.date.getUnixTimestamp());
                BloodPressureActivity bloodPressureActivity = BloodPressureActivity.this;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(bloodPressureActivity, (Class<?>) BloodPressureDataDetailActivity.class);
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
                bloodPressureActivity.startActivity(intent);
            }
        });
        ActivityBloodPressureBinding activityBloodPressureBinding6 = this.binding;
        if (activityBloodPressureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding6 = null;
        }
        activityBloodPressureBinding6.m.setSubTitleClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j6.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodPressureActivity.setupViews$lambda$9(this.a, view);
            }
        });
        ActivityBloodPressureBinding activityBloodPressureBinding7 = this.binding;
        if (activityBloodPressureBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBinding7 = null;
        }
        activityBloodPressureBinding7.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j6.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodPressureActivity.setupViews$lambda$10(this.a, view);
            }
        });
        ActivityBloodPressureBinding activityBloodPressureBinding8 = this.binding;
        if (activityBloodPressureBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodPressureBinding2 = activityBloodPressureBinding8;
        }
        activityBloodPressureBinding2.y.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodPressureActivity.setupViews$lambda$12(this.a, view);
            }
        });
    }
}
