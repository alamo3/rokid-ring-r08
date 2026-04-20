package com.qcwireless.smart.ui.home.bloodoxgen;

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
import com.qcwireless.smart.databinding.ActivityBloodOxygenBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartView;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity;
import com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel;
import com.qcwireless.smart.ui.home.bloodoxgen.adapter.ManualBloodOxygenDetailAdapter;
import com.qcwireless.smart.ui.home.bloodoxgen.bean.BloodOxyDetailBean;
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
import kotlin.math.MathKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002ghB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\u00060.R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R.\u00108\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010(R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010f\u001a\u00020_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e¨\u0006i"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualBloodOxygen", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "secondsDown", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onStop", "Lcom/qcwireless/smart/databinding/ActivityBloodOxygenBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBloodOxygenBinding;", "binding", "Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel;", "viewModel", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity$MyDeviceNotifyListener;", "e", "Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity$MyDeviceNotifyListener;", "deviceNotifyListener", "f", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "g", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "h", "selectDate", "Lcom/qcwireless/smart/ui/home/bloodoxgen/adapter/ManualBloodOxygenDetailAdapter;", "i", "Lcom/qcwireless/smart/ui/home/bloodoxgen/adapter/ManualBloodOxygenDetailAdapter;", "adapter", "", "j", "Z", "startMeasure", "", "k", "I", "getBloodOxygenValue", "()I", "setBloodOxygenValue", "(I)V", "bloodOxygenValue", "Landroid/view/animation/ScaleAnimation;", "l", "Landroid/view/animation/ScaleAnimation;", "animation", "Landroid/view/animation/AlphaAnimation;", "m", "Landroid/view/animation/AlphaAnimation;", "alphaAnimation", "Landroid/os/CountDownTimer;", "n", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "p", "Ljava/lang/Runnable;", "getHeartRunnable", "()Ljava/lang/Runnable;", "setHeartRunnable", "(Ljava/lang/Runnable;)V", "heartRunnable", "CalendarSelectListener", "MyDeviceNotifyListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenActivity.kt\ncom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,687:1\n54#2,3:688\n16#3,9:691\n25#3,2:701\n86#3,38:703\n27#3:741\n16#3,9:742\n25#3,2:752\n86#3,38:754\n27#3:792\n1#4:700\n1#4:751\n*S KotlinDebug\n*F\n+ 1 BloodOxygenActivity.kt\ncom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity\n*L\n62#1:688,3\n119#1:691,9\n119#1:701,2\n119#1:703,38\n119#1:741\n339#1:742,9\n339#1:752,2\n339#1:754,38\n339#1:792\n119#1:700\n339#1:751\n*E\n"})
public final class BloodOxygenActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBloodOxygenBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil dateUtil;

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
    public ManualBloodOxygenDetailAdapter adapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int bloodOxygenValue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ScaleAnimation animation;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AlphaAnimation alphaAnimation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Runnable heartRunnable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = BloodOxygenActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final BloodOxygenActivity bloodOxygenActivity = BloodOxygenActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodOxygenActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        ActivityBloodOxygenBinding activityBloodOxygenBinding = null;
                        if (dateUtil.futureDate()) {
                            String string = bloodOxygenActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            return;
                        }
                        bloodOxygenActivity.selectDate = dateUtil;
                        bloodOxygenActivity.dateUtil = dateUtil;
                        ActivityBloodOxygenBinding activityBloodOxygenBinding2 = bloodOxygenActivity.binding;
                        if (activityBloodOxygenBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodOxygenBinding2 = null;
                        }
                        activityBloodOxygenBinding2.o.setDateUtil(dateUtil);
                        bloodOxygenActivity.getViewModel().queryBloodOxygenByDate(dateUtil);
                        bloodOxygenActivity.queryManualBloodOxygen(dateUtil);
                        if (bloodOxygenActivity.dateUtil.isToday()) {
                            ActivityBloodOxygenBinding activityBloodOxygenBinding3 = bloodOxygenActivity.binding;
                            if (activityBloodOxygenBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding3 = null;
                            }
                            ViewKt.visible(activityBloodOxygenBinding3.e);
                            ActivityBloodOxygenBinding activityBloodOxygenBinding4 = bloodOxygenActivity.binding;
                            if (activityBloodOxygenBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityBloodOxygenBinding = activityBloodOxygenBinding4;
                            }
                            ViewKt.visible(activityBloodOxygenBinding.j);
                            return;
                        }
                        ActivityBloodOxygenBinding activityBloodOxygenBinding5 = bloodOxygenActivity.binding;
                        if (activityBloodOxygenBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodOxygenBinding5 = null;
                        }
                        ViewKt.gone(activityBloodOxygenBinding5.e);
                        ActivityBloodOxygenBinding activityBloodOxygenBinding6 = bloodOxygenActivity.binding;
                        if (activityBloodOxygenBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityBloodOxygenBinding = activityBloodOxygenBinding6;
                        }
                        ViewKt.gone(activityBloodOxygenBinding.j);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenActivity;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener extends DeviceNotifyListener {
        public MyDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0 && resultEntity.getDataType() == 3) {
                BloodOxygenActivity.this.getViewModel().syncTodayData();
            }
        }
    }

    public BloodOxygenActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<BloodOxygenViewModel>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BloodOxygenViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(BloodOxygenViewModel.class), qualifier, b);
            }
        });
        this.dateUtil = new DateUtil();
        this.map = new HashMap();
        this.selectDate = new DateUtil();
        this.bloodOxygenValue = 98;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.h6.c
            @Override // java.lang.Runnable
            public final void run() {
                BloodOxygenActivity.heartRunnable$lambda$13(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BloodOxygenViewModel getViewModel() {
        return (BloodOxygenViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$13(BloodOxygenActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        ActivityBloodOxygenBinding activityBloodOxygenBinding = this$0.binding;
        if (activityBloodOxygenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding = null;
        }
        activityBloodOxygenBinding.e.setText(this$0.getString(R.string.qc_text_76660010));
        ActivityBloodOxygenBinding activityBloodOxygenBinding2 = this$0.binding;
        if (activityBloodOxygenBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding2 = null;
        }
        activityBloodOxygenBinding2.l.clearAnimation();
        ActivityBloodOxygenBinding activityBloodOxygenBinding3 = this$0.binding;
        if (activityBloodOxygenBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding3 = null;
        }
        activityBloodOxygenBinding3.B.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        DateUtil dateUtil = new DateUtil();
        ActivityBloodOxygenBinding activityBloodOxygenBinding4 = this$0.binding;
        if (activityBloodOxygenBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding4 = null;
        }
        activityBloodOxygenBinding4.F.setText(dateUtil.getY_M_D_H_M_S());
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodOxygen((byte) this$0.bloodOxygenValue), null);
        BloodOxygenRepository.INSTANCE.getGetInstance().saveManualBloodOxygen((int) dateUtil.getUnixTimestamp(), this$0.bloodOxygenValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryManualBloodOxygen(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodOxygenActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.queryManualBloodOxygen.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity bloodOxygenActivity) {
                invoke2(bloodOxygenActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<BloodOxygenManualEntity> listQueryManualBloodOxygen = BloodOxygenRepository.INSTANCE.getGetInstance().queryManualBloodOxygen(date);
                ktxRunOnBgSingle.getViewModel().getManualList().clear();
                XLog.i(Integer.valueOf(listQueryManualBloodOxygen.size()));
                for (BloodOxygenManualEntity bloodOxygenManualEntity : listQueryManualBloodOxygen) {
                    ktxRunOnBgSingle.getViewModel().getManualList().add(new BloodOxyDetailBean(bloodOxygenManualEntity.getTimestamp(), bloodOxygenManualEntity.getBloodOxygen(), bloodOxygenManualEntity.getBloodOxygen()));
                }
                final DateUtil dateUtil = date;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<BloodOxygenActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.queryManualBloodOxygen.1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity bloodOxygenActivity) {
                        invoke2(bloodOxygenActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodOxygenActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualBloodOxygenDetailAdapter manualBloodOxygenDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() != 0) {
                            ActivityBloodOxygenBinding activityBloodOxygenBinding = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding = null;
                            }
                            ViewKt.visible(activityBloodOxygenBinding.q);
                            ActivityBloodOxygenBinding activityBloodOxygenBinding2 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding2 = null;
                            }
                            ViewKt.gone(activityBloodOxygenBinding2.L);
                            ActivityBloodOxygenBinding activityBloodOxygenBinding3 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding3 = null;
                            }
                            ViewKt.visible(activityBloodOxygenBinding3.r);
                        } else if (dateUtil.isToday()) {
                            ActivityBloodOxygenBinding activityBloodOxygenBinding4 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding4 = null;
                            }
                            ViewKt.visible(activityBloodOxygenBinding4.r);
                            ActivityBloodOxygenBinding activityBloodOxygenBinding5 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding5 = null;
                            }
                            ViewKt.gone(activityBloodOxygenBinding5.q);
                            ActivityBloodOxygenBinding activityBloodOxygenBinding6 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding6 = null;
                            }
                            ViewKt.visible(activityBloodOxygenBinding6.L);
                        } else {
                            XLog.i("--------");
                            ActivityBloodOxygenBinding activityBloodOxygenBinding7 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding7 = null;
                            }
                            ViewKt.visible(activityBloodOxygenBinding7.q);
                            ActivityBloodOxygenBinding activityBloodOxygenBinding8 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding8 = null;
                            }
                            ViewKt.gone(activityBloodOxygenBinding8.L);
                            ActivityBloodOxygenBinding activityBloodOxygenBinding9 = ktxRunOnUi.binding;
                            if (activityBloodOxygenBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding9 = null;
                            }
                            ViewKt.gone(activityBloodOxygenBinding9.r);
                        }
                        ManualBloodOxygenDetailAdapter manualBloodOxygenDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualBloodOxygenDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualBloodOxygenDetailAdapter = manualBloodOxygenDetailAdapter2;
                        }
                        manualBloodOxygenDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.secondsDown.1
            {
                super(25000L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                int i = ((int) (p0 / ((long) 500))) % 2;
                XLog.i(Integer.valueOf(i));
                if (i == 0) {
                    final BloodOxygenActivity bloodOxygenActivity = BloodOxygenActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08721, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$secondsDown$1$onTick$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity.CountDownTimerC08721 countDownTimerC08721) {
                            invoke2(countDownTimerC08721);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BloodOxygenActivity.CountDownTimerC08721 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBloodOxygenBinding activityBloodOxygenBinding = bloodOxygenActivity.binding;
                            if (activityBloodOxygenBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding = null;
                            }
                            activityBloodOxygenBinding.B.setText("--");
                        }
                    });
                } else {
                    final BloodOxygenActivity bloodOxygenActivity2 = BloodOxygenActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08721, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$secondsDown$1$onTick$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity.CountDownTimerC08721 countDownTimerC08721) {
                            invoke2(countDownTimerC08721);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BloodOxygenActivity.CountDownTimerC08721 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBloodOxygenBinding activityBloodOxygenBinding = bloodOxygenActivity2.binding;
                            if (activityBloodOxygenBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodOxygenBinding = null;
                            }
                            activityBloodOxygenBinding.B.setText("-");
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11(BloodOxygenActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this$0.dateUtil.getUnixTimestamp());
        bundle.putInt("type", 1);
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) BloodOxygenDataDetailActivity.class);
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
    public static final void setupViews$lambda$12(final BloodOxygenActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityBloodOxygenBinding activityBloodOxygenBinding = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityBloodOxygenBinding activityBloodOxygenBinding2 = this$0.binding;
        if (activityBloodOxygenBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding2 = null;
        }
        activityBloodOxygenBinding2.B.setText("--");
        ActivityBloodOxygenBinding activityBloodOxygenBinding3 = this$0.binding;
        if (activityBloodOxygenBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding3 = null;
        }
        activityBloodOxygenBinding3.F.setText("");
        ActivityBloodOxygenBinding activityBloodOxygenBinding4 = this$0.binding;
        if (activityBloodOxygenBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding4 = null;
        }
        ImageView imageView = activityBloodOxygenBinding4.l;
        ScaleAnimation scaleAnimation = this$0.animation;
        if (scaleAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation = null;
        }
        imageView.startAnimation(scaleAnimation);
        ActivityBloodOxygenBinding activityBloodOxygenBinding5 = this$0.binding;
        if (activityBloodOxygenBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding5 = null;
        }
        TextView textView = activityBloodOxygenBinding5.B;
        AlphaAnimation alphaAnimation = this$0.alphaAnimation;
        if (alphaAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
            alphaAnimation = null;
        }
        textView.startAnimation(alphaAnimation);
        if (!this$0.startMeasure) {
            this$0.secondsDown();
            this$0.startMeasure = true;
            ActivityBloodOxygenBinding activityBloodOxygenBinding6 = this$0.binding;
            if (activityBloodOxygenBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBloodOxygenBinding = activityBloodOxygenBinding6;
            }
            activityBloodOxygenBinding.e.setText(this$0.getString(R.string.qc_text_76660011));
            CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 3), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$setupViews$9$1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                    Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding7 = null;
                    if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 3) {
                        if (resultEntity.getValue() > 0) {
                            XLog.i(Integer.valueOf(resultEntity.getValue()));
                            this.a.setBloodOxygenValue(resultEntity.getValue());
                            if (this.a.startMeasure) {
                                ActivityBloodOxygenBinding activityBloodOxygenBinding8 = this.a.binding;
                                if (activityBloodOxygenBinding8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityBloodOxygenBinding8 = null;
                                }
                                activityBloodOxygenBinding8.B.setText(String.valueOf(this.a.getBloodOxygenValue()));
                                CountDownTimer countDownTimer = this.a.countDownTimer;
                                if (countDownTimer == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                                    countDownTimer = null;
                                }
                                countDownTimer.cancel();
                                ActivityBloodOxygenBinding activityBloodOxygenBinding9 = this.a.binding;
                                if (activityBloodOxygenBinding9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    activityBloodOxygenBinding7 = activityBloodOxygenBinding9;
                                }
                                activityBloodOxygenBinding7.B.clearAnimation();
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
                            final BloodOxygenActivity bloodOxygenActivity = this.a;
                            wearingDetectionDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$setupViews$9$1$onDataResponse$1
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
                                    BloodOxygenActivity bloodOxygenActivity2 = bloodOxygenActivity;
                                    ArrayList<Pair> arrayList = new ArrayList();
                                    Intent intent = new Intent(bloodOxygenActivity2, (Class<?>) RevisionActivity.class);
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
                                    bloodOxygenActivity2.startActivity(intent);
                                }
                            });
                        }
                    }
                    ActivityBloodOxygenBinding activityBloodOxygenBinding10 = this.a.binding;
                    if (activityBloodOxygenBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding10 = null;
                    }
                    activityBloodOxygenBinding10.l.clearAnimation();
                    ActivityBloodOxygenBinding activityBloodOxygenBinding11 = this.a.binding;
                    if (activityBloodOxygenBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding11 = null;
                    }
                    activityBloodOxygenBinding11.B.clearAnimation();
                    CountDownTimer countDownTimer2 = this.a.countDownTimer;
                    if (countDownTimer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                        countDownTimer2 = null;
                    }
                    countDownTimer2.cancel();
                    this.a.startMeasure = false;
                    ActivityBloodOxygenBinding activityBloodOxygenBinding12 = this.a.binding;
                    if (activityBloodOxygenBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding12 = null;
                    }
                    activityBloodOxygenBinding12.e.setText(this.a.getString(R.string.qc_text_76660010));
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                    if (resultEntity.getErrCode() != 0) {
                        this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                        ActivityBloodOxygenBinding activityBloodOxygenBinding13 = this.a.binding;
                        if (activityBloodOxygenBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodOxygenBinding13 = null;
                        }
                        activityBloodOxygenBinding13.B.setText("--");
                        ActivityBloodOxygenBinding activityBloodOxygenBinding14 = this.a.binding;
                        if (activityBloodOxygenBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityBloodOxygenBinding7 = activityBloodOxygenBinding14;
                        }
                        activityBloodOxygenBinding7.F.setText("");
                    }
                }
            });
            this$0.handler.removeCallbacks(this$0.heartRunnable);
            this$0.handler.postDelayed(this$0.heartRunnable, 30000L);
            return;
        }
        this$0.startMeasure = false;
        ActivityBloodOxygenBinding activityBloodOxygenBinding7 = this$0.binding;
        if (activityBloodOxygenBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding7 = null;
        }
        activityBloodOxygenBinding7.e.setText(this$0.getString(R.string.qc_text_76660010));
        ActivityBloodOxygenBinding activityBloodOxygenBinding8 = this$0.binding;
        if (activityBloodOxygenBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding8 = null;
        }
        activityBloodOxygenBinding8.l.clearAnimation();
        ActivityBloodOxygenBinding activityBloodOxygenBinding9 = this$0.binding;
        if (activityBloodOxygenBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding9 = null;
        }
        activityBloodOxygenBinding9.B.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        this$0.handler.removeCallbacks(this$0.heartRunnable);
        ActivityBloodOxygenBinding activityBloodOxygenBinding10 = this$0.binding;
        if (activityBloodOxygenBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding10 = null;
        }
        activityBloodOxygenBinding10.B.setText("--");
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodOxygen((byte) 0), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$0(BloodOxygenActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) BloodOxygenGuideActivity.class);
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
    public static final void setupViews$lambda$4$lambda$2(BloodOxygenActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCalendarDialog(this$0, this$0.map, this$0.selectDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$3(ActivityBloodOxygenBinding this_run, final QBloodOxygenLineChartView.DataBean dataBean) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        ThreadExtKt.ktxRunOnUi(this_run, new Function1<ActivityBloodOxygenBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$setupViews$1$4$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActivityBloodOxygenBinding activityBloodOxygenBinding) {
                invoke2(activityBloodOxygenBinding);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ActivityBloodOxygenBinding ktxRunOnUi) {
                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                if (dataBean.getMinValue() == 0) {
                    ktxRunOnUi.z.setText("--");
                } else {
                    ktxRunOnUi.z.setText(dataBean.getMinValue() + "-" + dataBean.getMaxValue());
                }
                ktxRunOnUi.D.setText(DateUtil.dayMinToStr(dataBean.getSeconds() / 60));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(BloodOxygenActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityBloodOxygenBinding activityBloodOxygenBinding = this$0.binding;
            if (activityBloodOxygenBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodOxygenBinding = null;
            }
            QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = activityBloodOxygenBinding.p;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemTitleSubTitleSystem.setChecked(deviceSetting2.getBo2Detection());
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
            deviceSetting3.setBo2Detection(z);
            BloodOxygenViewModel viewModel = this$0.getViewModel();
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
    public static final void setupViews$lambda$9(BloodOxygenActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityBloodOxygenBinding activityBloodOxygenBinding = this$0.binding;
        ActivityBloodOxygenBinding activityBloodOxygenBinding2 = null;
        if (activityBloodOxygenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding = null;
        }
        if (activityBloodOxygenBinding.p.getTextLines() == 2) {
            ActivityBloodOxygenBinding activityBloodOxygenBinding3 = this$0.binding;
            if (activityBloodOxygenBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodOxygenBinding3 = null;
            }
            activityBloodOxygenBinding3.p.startAnim(180.0f);
            ActivityBloodOxygenBinding activityBloodOxygenBinding4 = this$0.binding;
            if (activityBloodOxygenBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBloodOxygenBinding2 = activityBloodOxygenBinding4;
            }
            activityBloodOxygenBinding2.p.setTextLines(20);
            return;
        }
        ActivityBloodOxygenBinding activityBloodOxygenBinding5 = this$0.binding;
        if (activityBloodOxygenBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding5 = null;
        }
        activityBloodOxygenBinding5.p.startAnim(360.0f);
        ActivityBloodOxygenBinding activityBloodOxygenBinding6 = this$0.binding;
        if (activityBloodOxygenBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodOxygenBinding2 = activityBloodOxygenBinding6;
        }
        activityBloodOxygenBinding2.p.setTextLines(2);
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final BloodOxygenActivity bloodOxygenActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C08731, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity.C08731 c08731) {
                        invoke2(c08731);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodOxygenActivity.C08731 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        bloodOxygenActivity.setMap(BloodOxygenRepository.INSTANCE.getGetInstance().calendarBloodOxygen(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(bloodOxygenActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.h6.b
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                BloodOxygenActivity.showCalendarDialog$lambda$14(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$14(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, BloodOxygenActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodOxygenActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity bloodOxygenActivity) {
                invoke2(bloodOxygenActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(BloodOxygenRepository.INSTANCE.getGetInstance().calendarBloodOxygen(i, i2));
                calendarView.setSchemeDate(ktxRunOnBgSingle.getMap());
            }
        });
    }

    public final int getBloodOxygenValue() {
        return this.bloodOxygenValue;
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBloodOxygenBinding activityBloodOxygenBindingInflate = ActivityBloodOxygenBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBloodOxygenBindingInflate, "inflate(...)");
        this.binding = activityBloodOxygenBindingInflate;
        if (activityBloodOxygenBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBindingInflate = null;
        }
        ConstraintLayout root = activityBloodOxygenBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.dateUtil.isToday()) {
            getViewModel().queryBloodOxygenByDate(this.dateUtil);
            queryManualBloodOxygen(this.dateUtil);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityBloodOxygenBinding activityBloodOxygenBinding = this.binding;
        MyDeviceNotifyListener myDeviceNotifyListener = null;
        if (activityBloodOxygenBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding = null;
        }
        activityBloodOxygenBinding.e.setText(getString(R.string.qc_text_76660010));
        this.deviceNotifyListener = new MyDeviceNotifyListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyDeviceNotifyListener myDeviceNotifyListener2 = this.deviceNotifyListener;
        if (myDeviceNotifyListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceNotifyListener");
        } else {
            myDeviceNotifyListener = myDeviceNotifyListener2;
        }
        bleOperateManager.addOutDeviceListener(3, myDeviceNotifyListener);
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
                ActivityBloodOxygenBinding activityBloodOxygenBinding = this.binding;
                if (activityBloodOxygenBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding = null;
                }
                activityBloodOxygenBinding.B.setText("--");
                ActivityBloodOxygenBinding activityBloodOxygenBinding2 = this.binding;
                if (activityBloodOxygenBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding2 = null;
                }
                activityBloodOxygenBinding2.B.clearAnimation();
                ActivityBloodOxygenBinding activityBloodOxygenBinding3 = this.binding;
                if (activityBloodOxygenBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding3 = null;
                }
                activityBloodOxygenBinding3.l.clearAnimation();
                CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodOxygen((byte) 0), null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        BleOperateManager.getInstance().removeOutDeviceListener(3);
    }

    public final void setBloodOxygenValue(int i) {
        this.bloodOxygenValue = i;
    }

    public final void setHeartRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.heartRunnable = runnable;
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        this.adapter = new ManualBloodOxygenDetailAdapter(this, getViewModel().getManualList());
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, 1, 0.5f, 1, 0.5f);
        this.animation = scaleAnimation;
        scaleAnimation.setDuration(1500L);
        ScaleAnimation scaleAnimation2 = this.animation;
        ActivityBloodOxygenBinding activityBloodOxygenBinding = null;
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
        getViewModel().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        getViewModel().queryLastData();
        final ActivityBloodOxygenBinding activityBloodOxygenBinding2 = this.binding;
        if (activityBloodOxygenBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding2 = null;
        }
        setStatusBarBackground(R.color.blood_oxygen_bg);
        ViewKt.gone(activityBloodOxygenBinding2.s.b);
        activityBloodOxygenBinding2.s.h.setText(getString(R.string.qc_text_87));
        ViewKt.visible(activityBloodOxygenBinding2.s.g);
        activityBloodOxygenBinding2.s.g.setBackgroundResource(R.mipmap.app_desp);
        activityBloodOxygenBinding2.s.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodOxygenActivity.setupViews$lambda$4$lambda$0(this.a, view);
            }
        });
        final QDateSwitchView qDateSwitchView = activityBloodOxygenBinding2.o;
        qDateSwitchView.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity$setupViews$1$2$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil date) {
                Intrinsics.checkNotNullParameter(date, "date");
                this.a.dateUtil = date;
                this.a.selectDate = date;
                qDateSwitchView.setDateUtil(date);
                this.a.getViewModel().queryBloodOxygenByDate(date);
                BloodOxygenActivity bloodOxygenActivity = this.a;
                bloodOxygenActivity.queryManualBloodOxygen(bloodOxygenActivity.dateUtil);
                boolean zIsToday = date.isToday();
                ActivityBloodOxygenBinding activityBloodOxygenBinding3 = null;
                if (!zIsToday) {
                    ViewKt.gone(activityBloodOxygenBinding2.e);
                    ActivityBloodOxygenBinding activityBloodOxygenBinding4 = this.a.binding;
                    if (activityBloodOxygenBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodOxygenBinding3 = activityBloodOxygenBinding4;
                    }
                    ViewKt.gone(activityBloodOxygenBinding3.j);
                    return;
                }
                ActivityBloodOxygenBinding activityBloodOxygenBinding5 = this.a.binding;
                if (activityBloodOxygenBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding5 = null;
                }
                ViewKt.visible(activityBloodOxygenBinding5.e);
                ActivityBloodOxygenBinding activityBloodOxygenBinding6 = this.a.binding;
                if (activityBloodOxygenBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBloodOxygenBinding3 = activityBloodOxygenBinding6;
                }
                ViewKt.visible(activityBloodOxygenBinding3.j);
            }
        });
        activityBloodOxygenBinding2.o.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h6.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodOxygenActivity.setupViews$lambda$4$lambda$2(this.a, view);
            }
        });
        activityBloodOxygenBinding2.b.setSelectedListener(new QBloodOxygenLineChartView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.h6.e
            @Override // com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartView.OnSelectedListener
            public final void onSelected(QBloodOxygenLineChartView.DataBean dataBean) {
                BloodOxygenActivity.setupViews$lambda$4$lambda$3(activityBloodOxygenBinding2, dataBean);
            }
        });
        activityBloodOxygenBinding2.q.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityBloodOxygenBinding2.q;
        ManualBloodOxygenDetailAdapter manualBloodOxygenDetailAdapter = this.adapter;
        if (manualBloodOxygenDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            manualBloodOxygenDetailAdapter = null;
        }
        recyclerView.setAdapter(manualBloodOxygenDetailAdapter);
        LiveData<DeviceSetting> deviceSetting = getViewModel().getDeviceSetting();
        final Function1<DeviceSetting, Unit> function1 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.setupViews.2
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
                BloodOxygenActivity bloodOxygenActivity = BloodOxygenActivity.this;
                Intrinsics.checkNotNull(deviceSetting2);
                bloodOxygenActivity.deviceSetting = deviceSetting2;
                ActivityBloodOxygenBinding activityBloodOxygenBinding3 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding3 = null;
                }
                activityBloodOxygenBinding3.p.setChecked(deviceSetting2.getBo2Detection());
            }
        };
        deviceSetting.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.h6.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodOxygenActivity.setupViews$lambda$5(function1, obj);
            }
        });
        ActivityBloodOxygenBinding activityBloodOxygenBinding3 = this.binding;
        if (activityBloodOxygenBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding3 = null;
        }
        activityBloodOxygenBinding3.p.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.h6.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                BloodOxygenActivity.setupViews$lambda$6(this.a, compoundButton, z);
            }
        });
        LiveData<BloodOxygenViewModel.BloodOxygenUI> uiState = getViewModel().getUiState();
        final Function1<BloodOxygenViewModel.BloodOxygenUI, Unit> function12 = new Function1<BloodOxygenViewModel.BloodOxygenUI, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenViewModel.BloodOxygenUI bloodOxygenUI) {
                invoke2(bloodOxygenUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BloodOxygenViewModel.BloodOxygenUI bloodOxygenUI) {
                ActivityBloodOxygenBinding activityBloodOxygenBinding4;
                ActivityBloodOxygenBinding activityBloodOxygenBinding5;
                int i;
                ActivityBloodOxygenBinding activityBloodOxygenBinding6;
                if (bloodOxygenUI.getListData().isEmpty()) {
                    int[] iArr = {0, 0, 0, 0, 0};
                    ActivityBloodOxygenBinding activityBloodOxygenBinding7 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding7 = null;
                    }
                    activityBloodOxygenBinding7.c.dataInit(iArr);
                    ActivityBloodOxygenBinding activityBloodOxygenBinding8 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding8 = null;
                    }
                    activityBloodOxygenBinding8.b.setData(bloodOxygenUI.getListData(), bloodOxygenUI.getToday());
                    ActivityBloodOxygenBinding activityBloodOxygenBinding9 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding9 = null;
                    }
                    activityBloodOxygenBinding9.M.setText("0%");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding10 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding10 = null;
                    }
                    activityBloodOxygenBinding10.N.setText("0%");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding11 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding11 = null;
                    }
                    activityBloodOxygenBinding11.O.setText("0%");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding12 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding12 = null;
                    }
                    activityBloodOxygenBinding12.K.setText("--");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding13 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding13 = null;
                    }
                    activityBloodOxygenBinding13.I.setText("--");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding14 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding14 = null;
                    }
                    activityBloodOxygenBinding14.y.setText("--");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding15 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding4 = null;
                    } else {
                        activityBloodOxygenBinding4 = activityBloodOxygenBinding15;
                    }
                    activityBloodOxygenBinding4.d.setRightText("");
                    return;
                }
                ActivityBloodOxygenBinding activityBloodOxygenBinding16 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding16 = null;
                }
                activityBloodOxygenBinding16.b.setData(bloodOxygenUI.getListData(), bloodOxygenUI.getToday());
                int seconds = 0;
                for (QBloodOxygenLineChartView.DataBean dataBean : bloodOxygenUI.getListData()) {
                    if (dataBean.getMaxValue() > 0) {
                        seconds = dataBean.getSeconds();
                    }
                }
                String strDayMinToStr = DateUtil.dayMinToStr(seconds / 60);
                ActivityBloodOxygenBinding activityBloodOxygenBinding17 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding17 = null;
                }
                activityBloodOxygenBinding17.d.setRightText(strDayMinToStr);
                int minValue = 100;
                int maxValue = 0;
                int i2 = 0;
                int i3 = 0;
                int maxValue2 = 0;
                int i4 = 0;
                int i5 = 0;
                for (QBloodOxygenLineChartView.DataBean dataBean2 : bloodOxygenUI.getListData()) {
                    if (dataBean2.getMinValue() > 0) {
                        if (dataBean2.getMinValue() < minValue) {
                            minValue = dataBean2.getMinValue();
                        }
                        if (dataBean2.getMaxValue() > maxValue) {
                            maxValue = dataBean2.getMaxValue();
                        }
                        i2++;
                        maxValue2 += dataBean2.getMaxValue();
                    }
                    if (dataBean2.getMaxValue() >= 98) {
                        i3++;
                    } else {
                        int maxValue3 = dataBean2.getMaxValue();
                        if (95 > maxValue3 || maxValue3 >= 98) {
                            int maxValue4 = dataBean2.getMaxValue();
                            if (1 <= maxValue4 && maxValue4 < 95) {
                                i5++;
                            }
                        } else {
                            i4++;
                        }
                    }
                }
                ActivityBloodOxygenBinding activityBloodOxygenBinding18 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding18 = null;
                }
                activityBloodOxygenBinding18.K.setText(String.valueOf(minValue));
                ActivityBloodOxygenBinding activityBloodOxygenBinding19 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding19 = null;
                }
                activityBloodOxygenBinding19.I.setText(String.valueOf(maxValue));
                if (i2 > 0) {
                    ActivityBloodOxygenBinding activityBloodOxygenBinding20 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding20 = null;
                    }
                    activityBloodOxygenBinding20.y.setText(String.valueOf(MathKt.roundToInt((maxValue2 * 1.0f) / i2)));
                } else {
                    ActivityBloodOxygenBinding activityBloodOxygenBinding21 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding21 = null;
                    }
                    activityBloodOxygenBinding21.K.setText("--");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding22 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding22 = null;
                    }
                    activityBloodOxygenBinding22.I.setText("--");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding23 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding23 = null;
                    }
                    activityBloodOxygenBinding23.y.setText("--");
                }
                for (QBloodOxygenLineChartView.DataBean dataBean3 : bloodOxygenUI.getListData()) {
                    if (dataBean3.getMinValue() >= 98) {
                        i3++;
                    } else {
                        int minValue2 = dataBean3.getMinValue();
                        if (95 > minValue2 || minValue2 >= 98) {
                            int minValue3 = dataBean3.getMinValue();
                            if (1 <= minValue3 && minValue3 < 95) {
                                i5++;
                            }
                        } else {
                            i4++;
                        }
                    }
                }
                int[] iArr2 = {0, 0, 0, 0, 0};
                iArr2[0] = i5;
                iArr2[3] = i3;
                iArr2[4] = i4;
                int i6 = i3 + i5 + i4;
                if (i6 <= 0) {
                    int[] iArr3 = {0, 0, 0, 0, 0};
                    ActivityBloodOxygenBinding activityBloodOxygenBinding24 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding24 = null;
                    }
                    activityBloodOxygenBinding24.c.dataInit(iArr3);
                    ActivityBloodOxygenBinding activityBloodOxygenBinding25 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding25 = null;
                    }
                    activityBloodOxygenBinding25.b.setData(bloodOxygenUI.getListData(), bloodOxygenUI.getToday());
                    ActivityBloodOxygenBinding activityBloodOxygenBinding26 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding26 = null;
                    }
                    activityBloodOxygenBinding26.M.setText("0%");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding27 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding27 = null;
                    }
                    activityBloodOxygenBinding27.N.setText("0%");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding28 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding28 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding28 = null;
                    }
                    activityBloodOxygenBinding28.O.setText("0%");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding29 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding29 = null;
                    }
                    activityBloodOxygenBinding29.K.setText("--");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding30 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding30 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding30 = null;
                    }
                    activityBloodOxygenBinding30.I.setText("--");
                    ActivityBloodOxygenBinding activityBloodOxygenBinding31 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding31 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding5 = null;
                    } else {
                        activityBloodOxygenBinding5 = activityBloodOxygenBinding31;
                    }
                    activityBloodOxygenBinding5.y.setText("--");
                    return;
                }
                ActivityBloodOxygenBinding activityBloodOxygenBinding32 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding32 = null;
                }
                activityBloodOxygenBinding32.c.dataInit(iArr2);
                float f = i6;
                float f2 = 100;
                int i7 = (int) (((i3 * 1.0f) / f) * f2);
                int i8 = (int) (((i5 * 1.0f) / f) * f2);
                int i9 = (100 - i7) - i8;
                if (i9 < 0) {
                    if (i7 < i8 || i7 < i9) {
                        i8 += i9;
                    } else {
                        i7 += i9;
                    }
                    i = 0;
                } else {
                    i = i9;
                }
                ActivityBloodOxygenBinding activityBloodOxygenBinding33 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding33 = null;
                }
                activityBloodOxygenBinding33.M.setText(i7 + "%");
                ActivityBloodOxygenBinding activityBloodOxygenBinding34 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding34 = null;
                }
                activityBloodOxygenBinding34.N.setText(i8 + "%");
                ActivityBloodOxygenBinding activityBloodOxygenBinding35 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding35 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding6 = null;
                } else {
                    activityBloodOxygenBinding6 = activityBloodOxygenBinding35;
                }
                activityBloodOxygenBinding6.O.setText(i + "%");
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.h6.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodOxygenActivity.setupViews$lambda$7(function12, obj);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function13 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.setupViews.5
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
                BloodOxygenActivity bloodOxygenActivity = BloodOxygenActivity.this;
                Intrinsics.checkNotNull(dateUtil);
                bloodOxygenActivity.dateUtil = dateUtil;
                ActivityBloodOxygenBinding activityBloodOxygenBinding4 = BloodOxygenActivity.this.binding;
                ActivityBloodOxygenBinding activityBloodOxygenBinding5 = null;
                if (activityBloodOxygenBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding4 = null;
                }
                activityBloodOxygenBinding4.o.setDateUtil(dateUtil);
                BloodOxygenActivity.this.getViewModel().queryBloodOxygenByDate(dateUtil);
                BloodOxygenActivity bloodOxygenActivity2 = BloodOxygenActivity.this;
                bloodOxygenActivity2.queryManualBloodOxygen(bloodOxygenActivity2.dateUtil);
                if (BloodOxygenActivity.this.dateUtil.isToday()) {
                    ActivityBloodOxygenBinding activityBloodOxygenBinding6 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenBinding6 = null;
                    }
                    ViewKt.visible(activityBloodOxygenBinding6.e);
                    ActivityBloodOxygenBinding activityBloodOxygenBinding7 = BloodOxygenActivity.this.binding;
                    if (activityBloodOxygenBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodOxygenBinding5 = activityBloodOxygenBinding7;
                    }
                    ViewKt.visible(activityBloodOxygenBinding5.j);
                    return;
                }
                ActivityBloodOxygenBinding activityBloodOxygenBinding8 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodOxygenBinding8 = null;
                }
                ViewKt.gone(activityBloodOxygenBinding8.e);
                ActivityBloodOxygenBinding activityBloodOxygenBinding9 = BloodOxygenActivity.this.binding;
                if (activityBloodOxygenBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBloodOxygenBinding5 = activityBloodOxygenBinding9;
                }
                ViewKt.gone(activityBloodOxygenBinding5.j);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.h6.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodOxygenActivity.setupViews$lambda$8(function13, obj);
            }
        });
        ActivityBloodOxygenBinding activityBloodOxygenBinding4 = this.binding;
        if (activityBloodOxygenBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding4 = null;
        }
        activityBloodOxygenBinding4.d.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.setupViews.6
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) BloodOxygenActivity.this.dateUtil.getUnixTimestamp());
                BloodOxygenActivity bloodOxygenActivity = BloodOxygenActivity.this;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(bloodOxygenActivity, (Class<?>) BloodOxygenDataDetailActivity.class);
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
                bloodOxygenActivity.startActivity(intent);
            }
        });
        ActivityBloodOxygenBinding activityBloodOxygenBinding5 = this.binding;
        if (activityBloodOxygenBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding5 = null;
        }
        activityBloodOxygenBinding5.p.setSubTitleClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h6.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodOxygenActivity.setupViews$lambda$9(this.a, view);
            }
        });
        ActivityBloodOxygenBinding activityBloodOxygenBinding6 = this.binding;
        if (activityBloodOxygenBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenBinding6 = null;
        }
        activityBloodOxygenBinding6.G.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h6.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodOxygenActivity.setupViews$lambda$11(this.a, view);
            }
        });
        ActivityBloodOxygenBinding activityBloodOxygenBinding7 = this.binding;
        if (activityBloodOxygenBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodOxygenBinding = activityBloodOxygenBinding7;
        }
        activityBloodOxygenBinding.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodOxygenActivity.setupViews$lambda$12(this.a, view);
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodOxygenActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenActivity.setupViews.10
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenActivity bloodOxygenActivity) {
                invoke2(bloodOxygenActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(BloodOxygenRepository.INSTANCE.getGetInstance().calendarBloodOxygen(ktxRunOnBgSingle.dateUtil.getYear(), ktxRunOnBgSingle.dateUtil.getMonth()));
            }
        });
    }
}
