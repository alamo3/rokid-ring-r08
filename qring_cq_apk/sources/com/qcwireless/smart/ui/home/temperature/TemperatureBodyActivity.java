package com.qcwireless.smart.ui.home.temperature;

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
import com.google.gson.Gson;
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
import com.qcwireless.smart.databinding.ActivityBodyTemperatureBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.entity.AppTemperatureEntity;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import com.qcwireless.smart.ui.base.view.QTemperatureLineChartView;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity;
import com.qcwireless.smart.ui.home.temperature.adapter.ManualTemperatureDetailAdapter;
import com.qcwireless.smart.ui.home.temperature.bean.AppTemperatureDetailBean;
import com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002pqB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010.\u001a\u00060+R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010:\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010H\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00105\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR.\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010n¨\u0006r"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "secondsDown", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "queryManualTemperature", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "onStop", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityBodyTemperatureBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBodyTemperatureBinding;", "binding", "Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel;", "viewModel", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "clickDate", "Lcom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity$MyDeviceNotifyListener;", "d", "Lcom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity$MyDeviceNotifyListener;", "deviceNotifyListener", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "e", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "", "f", "F", "min", "g", "max", "h", "totalTemp", "", "i", "I", "totalIndex", "Landroid/view/animation/ScaleAnimation;", "j", "Landroid/view/animation/ScaleAnimation;", "animation", "k", "getTempValue", "()F", "setTempValue", "(F)V", "tempValue", "Landroid/os/CountDownTimer;", "l", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/view/animation/AlphaAnimation;", "m", "Landroid/view/animation/AlphaAnimation;", "alphaAnimation", "", "n", "Z", "startMeasure", "Lcom/qcwireless/smart/ui/home/temperature/adapter/ManualTemperatureDetailAdapter;", "o", "Lcom/qcwireless/smart/ui/home/temperature/adapter/ManualTemperatureDetailAdapter;", "adapter", "p", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "q", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "Landroid/os/Handler;", "r", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "s", "Ljava/lang/Runnable;", "getHeartRunnable", "()Ljava/lang/Runnable;", "setHeartRunnable", "(Ljava/lang/Runnable;)V", "heartRunnable", "CalendarSelectListener", "MyDeviceNotifyListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemperatureBodyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemperatureBodyActivity.kt\ncom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,713:1\n54#2,3:714\n16#3,9:717\n25#3,2:727\n86#3,38:729\n27#3:767\n16#3,9:768\n25#3,2:778\n86#3,38:780\n27#3:818\n16#3,9:819\n25#3,2:829\n86#3,38:831\n27#3:869\n1#4:726\n1#4:777\n1#4:828\n*S KotlinDebug\n*F\n+ 1 TemperatureBodyActivity.kt\ncom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity\n*L\n73#1:714,3\n119#1:717,9\n119#1:727,2\n119#1:729,38\n119#1:767\n121#1:768,9\n121#1:778,2\n121#1:780,38\n121#1:818\n196#1:819,9\n196#1:829,2\n196#1:831,38\n196#1:869\n119#1:726\n121#1:777\n196#1:828\n*E\n"})
public final class TemperatureBodyActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBodyTemperatureBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil clickDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MyDeviceNotifyListener deviceNotifyListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float min;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float max;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float totalTemp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ScaleAnimation animation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float tempValue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AlphaAnimation alphaAnimation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ManualTemperatureDetailAdapter adapter;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Map map;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Runnable heartRunnable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = TemperatureBodyActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final TemperatureBodyActivity temperatureBodyActivity = TemperatureBodyActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull TemperatureBodyActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding = null;
                        if (dateUtil.futureDate()) {
                            String string = temperatureBodyActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            return;
                        }
                        temperatureBodyActivity.clickDate = dateUtil;
                        XLog.i(temperatureBodyActivity.clickDate.getY_M_D());
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding2 = temperatureBodyActivity.binding;
                        if (activityBodyTemperatureBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding2 = null;
                        }
                        activityBodyTemperatureBinding2.l.setDateUtil(temperatureBodyActivity.clickDate);
                        temperatureBodyActivity.getViewModel().getTemperatureByDate(temperatureBodyActivity.clickDate);
                        if (dateUtil.isToday()) {
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding3 = temperatureBodyActivity.binding;
                            if (activityBodyTemperatureBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding3 = null;
                            }
                            ViewKt.visible(activityBodyTemperatureBinding3.b);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding4 = temperatureBodyActivity.binding;
                            if (activityBodyTemperatureBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityBodyTemperatureBinding = activityBodyTemperatureBinding4;
                            }
                            ViewKt.visible(activityBodyTemperatureBinding.g);
                        } else {
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding5 = temperatureBodyActivity.binding;
                            if (activityBodyTemperatureBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding5 = null;
                            }
                            ViewKt.gone(activityBodyTemperatureBinding5.b);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = temperatureBodyActivity.binding;
                            if (activityBodyTemperatureBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityBodyTemperatureBinding = activityBodyTemperatureBinding6;
                            }
                            ViewKt.gone(activityBodyTemperatureBinding.g);
                        }
                        temperatureBodyActivity.queryManualTemperature(dateUtil);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/home/temperature/TemperatureBodyActivity;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener extends DeviceNotifyListener {
        public MyDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0 && resultEntity.getDataType() == 5) {
                TemperatureBodyActivity.this.getViewModel().syncTemperatureSingleCheck();
            }
        }
    }

    public TemperatureBodyActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<TemperatureViewModel>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TemperatureViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(TemperatureViewModel.class), qualifier, b);
            }
        });
        this.clickDate = new DateUtil();
        this.min = 100.0f;
        this.tempValue = 36.5f;
        this.map = new HashMap();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.n7.n
            @Override // java.lang.Runnable
            public final void run() {
                TemperatureBodyActivity.heartRunnable$lambda$13(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemperatureViewModel getViewModel() {
        return (TemperatureViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$13(TemperatureBodyActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding = this$0.binding;
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding2 = null;
        if (activityBodyTemperatureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding = null;
        }
        activityBodyTemperatureBinding.b.setText(this$0.getString(R.string.qc_text_76660010));
        if (UserConfig.INSTANCE.getInstance().getTemperature()) {
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding3 = this$0.binding;
            if (activityBodyTemperatureBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding3 = null;
            }
            TextView textView = activityBodyTemperatureBinding3.A;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((this$0.tempValue * 1.8f) + 32)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        } else {
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding4 = this$0.binding;
            if (activityBodyTemperatureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding4 = null;
            }
            activityBodyTemperatureBinding4.A.setText(String.valueOf(this$0.tempValue));
        }
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding5 = this$0.binding;
        if (activityBodyTemperatureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding5 = null;
        }
        activityBodyTemperatureBinding5.A.clearAnimation();
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = this$0.binding;
        if (activityBodyTemperatureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding6 = null;
        }
        activityBodyTemperatureBinding6.i.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopTemperatureCheck(), null);
        DateUtil dateUtil = new DateUtil();
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding7 = this$0.binding;
        if (activityBodyTemperatureBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBodyTemperatureBinding2 = activityBodyTemperatureBinding7;
        }
        activityBodyTemperatureBinding2.E.setText(dateUtil.getY_M_D_H_M_S());
        TemperatureRepository.INSTANCE.getGetInstance().saveManualTemperature(dateUtil.getUnixTimestamp(), this$0.tempValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryManualTemperature(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<TemperatureBodyActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.queryManualTemperature.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity temperatureBodyActivity) {
                invoke2(temperatureBodyActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TemperatureBodyActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<AppTemperatureEntity> listQueryManualAppTemperature = TemperatureRepository.INSTANCE.getGetInstance().queryManualAppTemperature(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                Iterator<T> it = listQueryManualAppTemperature.iterator();
                while (it.hasNext()) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new AppTemperatureDetailBean(r1.getTimestamp(), ((AppTemperatureEntity) it.next()).getTemperature()));
                }
                final DateUtil dateUtil = date;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<TemperatureBodyActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.queryManualTemperature.1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity temperatureBodyActivity) {
                        invoke2(temperatureBodyActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull TemperatureBodyActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() != 0) {
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding = null;
                            }
                            ViewKt.gone(activityBodyTemperatureBinding.K);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding2 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding2 = null;
                            }
                            ViewKt.visible(activityBodyTemperatureBinding2.n);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding3 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding3 = null;
                            }
                            ViewKt.visible(activityBodyTemperatureBinding3.o);
                        } else if (dateUtil.isToday()) {
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding4 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding4 = null;
                            }
                            ViewKt.visible(activityBodyTemperatureBinding4.o);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding5 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding5 = null;
                            }
                            ViewKt.gone(activityBodyTemperatureBinding5.n);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding6 = null;
                            }
                            ViewKt.visible(activityBodyTemperatureBinding6.K);
                        } else {
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding7 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding7 = null;
                            }
                            ViewKt.visible(activityBodyTemperatureBinding7.n);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding8 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding8 = null;
                            }
                            ViewKt.gone(activityBodyTemperatureBinding8.K);
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding9 = ktxRunOnUi.binding;
                            if (activityBodyTemperatureBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding9 = null;
                            }
                            ViewKt.gone(activityBodyTemperatureBinding9.o);
                        }
                        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualTemperatureDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualTemperatureDetailAdapter = manualTemperatureDetailAdapter2;
                        }
                        manualTemperatureDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.secondsDown.1
            {
                super(25000L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                if (((int) (p0 / ((long) 500))) % 2 == 0) {
                    final TemperatureBodyActivity temperatureBodyActivity = TemperatureBodyActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC10371, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$secondsDown$1$onTick$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity.CountDownTimerC10371 countDownTimerC10371) {
                            invoke2(countDownTimerC10371);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull TemperatureBodyActivity.CountDownTimerC10371 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding = temperatureBodyActivity.binding;
                            if (activityBodyTemperatureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding = null;
                            }
                            activityBodyTemperatureBinding.A.setText("--");
                        }
                    });
                } else {
                    final TemperatureBodyActivity temperatureBodyActivity2 = TemperatureBodyActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC10371, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$secondsDown$1$onTick$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity.CountDownTimerC10371 countDownTimerC10371) {
                            invoke2(countDownTimerC10371);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull TemperatureBodyActivity.CountDownTimerC10371 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding = temperatureBodyActivity2.binding;
                            if (activityBodyTemperatureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding = null;
                            }
                            activityBodyTemperatureBinding.A.setText("-");
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$12(final TemperatureBodyActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlphaAnimation alphaAnimation = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding = this$0.binding;
        if (activityBodyTemperatureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding = null;
        }
        activityBodyTemperatureBinding.A.setText("--");
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding2 = this$0.binding;
        if (activityBodyTemperatureBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding2 = null;
        }
        activityBodyTemperatureBinding2.E.setText("");
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding3 = this$0.binding;
        if (activityBodyTemperatureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding3 = null;
        }
        ImageView imageView = activityBodyTemperatureBinding3.i;
        ScaleAnimation scaleAnimation = this$0.animation;
        if (scaleAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation = null;
        }
        imageView.startAnimation(scaleAnimation);
        if (!this$0.startMeasure) {
            this$0.startMeasure = true;
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding4 = this$0.binding;
            if (activityBodyTemperatureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding4 = null;
            }
            activityBodyTemperatureBinding4.b.setText(this$0.getString(R.string.qc_text_76660011));
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding5 = this$0.binding;
            if (activityBodyTemperatureBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding5 = null;
            }
            TextView textView = activityBodyTemperatureBinding5.A;
            AlphaAnimation alphaAnimation2 = this$0.alphaAnimation;
            if (alphaAnimation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
            } else {
                alphaAnimation = alphaAnimation2;
            }
            textView.startAnimation(alphaAnimation);
            this$0.secondsDown();
            CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 11), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$setupViews$8$1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                    Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                    XLog.i(new Gson().toJson(resultEntity));
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = null;
                    if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 11) {
                        if (resultEntity.getValue() <= 0 || !this.a.startMeasure || this.a.getTempValue() <= 0.0f) {
                            return;
                        }
                        this.a.setTempValue(((resultEntity.getValue() * 1.0f) / 10) + 20);
                        XLog.i(Float.valueOf(this.a.getTempValue()));
                        if (UserConfig.INSTANCE.getInstance().getTemperature()) {
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding7 = this.a.binding;
                            if (activityBodyTemperatureBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding7 = null;
                            }
                            TextView textView2 = activityBodyTemperatureBinding7.A;
                            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((this.a.getTempValue() * 1.8f) + 32)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            textView2.setText(str);
                        } else {
                            ActivityBodyTemperatureBinding activityBodyTemperatureBinding8 = this.a.binding;
                            if (activityBodyTemperatureBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBodyTemperatureBinding8 = null;
                            }
                            activityBodyTemperatureBinding8.A.setText(String.valueOf(this.a.getTempValue()));
                        }
                        CountDownTimer countDownTimer = this.a.countDownTimer;
                        if (countDownTimer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                            countDownTimer = null;
                        }
                        countDownTimer.cancel();
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding9 = this.a.binding;
                        if (activityBodyTemperatureBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityBodyTemperatureBinding6 = activityBodyTemperatureBinding9;
                        }
                        activityBodyTemperatureBinding6.A.clearAnimation();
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
                            final TemperatureBodyActivity temperatureBodyActivity = this.a;
                            wearingDetectionDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$setupViews$8$1$onDataResponse$1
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
                                    TemperatureBodyActivity temperatureBodyActivity2 = temperatureBodyActivity;
                                    ArrayList<Pair> arrayList = new ArrayList();
                                    Intent intent = new Intent(temperatureBodyActivity2, (Class<?>) RevisionActivity.class);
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
                                    temperatureBodyActivity2.startActivity(intent);
                                }
                            });
                        }
                    }
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding10 = this.a.binding;
                    if (activityBodyTemperatureBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding10 = null;
                    }
                    activityBodyTemperatureBinding10.i.clearAnimation();
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding11 = this.a.binding;
                    if (activityBodyTemperatureBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding11 = null;
                    }
                    activityBodyTemperatureBinding11.A.clearAnimation();
                    CountDownTimer countDownTimer2 = this.a.countDownTimer;
                    if (countDownTimer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                        countDownTimer2 = null;
                    }
                    countDownTimer2.cancel();
                    this.a.startMeasure = false;
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding12 = this.a.binding;
                    if (activityBodyTemperatureBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding12 = null;
                    }
                    activityBodyTemperatureBinding12.b.setText(this.a.getString(R.string.qc_text_76660010));
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                    if (resultEntity.getErrCode() == 0 || resultEntity.getErrCode() == 2) {
                        return;
                    }
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding13 = this.a.binding;
                    if (activityBodyTemperatureBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding13 = null;
                    }
                    activityBodyTemperatureBinding13.A.setText("--");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding14 = this.a.binding;
                    if (activityBodyTemperatureBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBodyTemperatureBinding6 = activityBodyTemperatureBinding14;
                    }
                    activityBodyTemperatureBinding6.E.setText("");
                }
            });
            this$0.handler.removeCallbacks(this$0.heartRunnable);
            this$0.handler.postDelayed(this$0.heartRunnable, 30000L);
            return;
        }
        this$0.startMeasure = false;
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = this$0.binding;
        if (activityBodyTemperatureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding6 = null;
        }
        activityBodyTemperatureBinding6.b.setText(this$0.getString(R.string.qc_text_76660010));
        this$0.handler.removeCallbacks(this$0.heartRunnable);
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding7 = this$0.binding;
        if (activityBodyTemperatureBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding7 = null;
        }
        activityBodyTemperatureBinding7.i.clearAnimation();
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding8 = this$0.binding;
        if (activityBodyTemperatureBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding8 = null;
        }
        activityBodyTemperatureBinding8.A.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopTemperatureCheck(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$0(TemperatureBodyActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (UserConfig.INSTANCE.getInstance().getSupportSkinTemperature()) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(this$0, (Class<?>) TemperatureDescActivity.class);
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
        ArrayList<Pair> arrayList2 = new ArrayList();
        Intent intent2 = new Intent(this$0, (Class<?>) BodyTemperatureDescActivity.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$2(ActivityBodyTemperatureBinding this_run, TemperatureBodyActivity this$0, final QTemperatureLineChartView.TemperatureDataBean temperatureDataBean) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (temperatureDataBean.getValue() > 0.0f) {
            ThreadExtKt.ktxRunOnUi(this_run, new Function1<ActivityBodyTemperatureBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$setupViews$1$3$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActivityBodyTemperatureBinding activityBodyTemperatureBinding) {
                    invoke2(activityBodyTemperatureBinding);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ActivityBodyTemperatureBinding ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    if (UserConfig.INSTANCE.getInstance().getTemperature()) {
                        TextView textView = ktxRunOnUi.M;
                        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((temperatureDataBean.getValue() * 1.8f) + 32)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        textView.setText(str);
                    } else {
                        ktxRunOnUi.M.setText(String.valueOf(temperatureDataBean.getValue()));
                    }
                    ktxRunOnUi.C.setText(DateUtil.dayMinToStr(temperatureDataBean.getMin()));
                }
            });
        } else {
            this_run.M.setText("--");
            this_run.C.setText(DateUtil.dayMinToStr(temperatureDataBean.getMin()));
        }
        if (UserConfig.INSTANCE.getInstance().getTemperature()) {
            this_run.L.setText(this$0.getString(R.string.qc_text_28));
            this_run.B.setText(this$0.getString(R.string.qc_text_28));
        } else {
            this_run.L.setText(this$0.getString(R.string.qc_text_27));
            this_run.B.setText(this$0.getString(R.string.qc_text_27));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$4(TemperatureBodyActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this$0.clickDate.getUnixTimestamp());
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) AppTemperatureDetailActivity.class);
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
    public static final void setupViews$lambda$6(TemperatureBodyActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding = this$0.binding;
            if (activityBodyTemperatureBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding = null;
            }
            QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = activityBodyTemperatureBinding.m;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemTitleSubTitleSystem.setChecked(deviceSetting2.getTempDetection());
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
            deviceSetting3.setTempDetection(z);
            TemperatureViewModel viewModel = this$0.getViewModel();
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
    public static final void setupViews$lambda$7(TemperatureBodyActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding = this$0.binding;
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding2 = null;
        if (activityBodyTemperatureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding = null;
        }
        if (activityBodyTemperatureBinding.m.getTextLines() == 2) {
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding3 = this$0.binding;
            if (activityBodyTemperatureBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding3 = null;
            }
            activityBodyTemperatureBinding3.m.startAnim(180.0f);
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding4 = this$0.binding;
            if (activityBodyTemperatureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBodyTemperatureBinding2 = activityBodyTemperatureBinding4;
            }
            activityBodyTemperatureBinding2.m.setTextLines(20);
            return;
        }
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding5 = this$0.binding;
        if (activityBodyTemperatureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding5 = null;
        }
        activityBodyTemperatureBinding5.m.startAnim(360.0f);
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = this$0.binding;
        if (activityBodyTemperatureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBodyTemperatureBinding2 = activityBodyTemperatureBinding6;
        }
        activityBodyTemperatureBinding2.m.setTextLines(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8(TemperatureBodyActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCalendarDialog(this$0, this$0.map, this$0.clickDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void showCalendarDialog(Activity activity, Map<String, Calendar> mSchemeDates, final DateUtil date) {
        XLog.i(date.getY_M_D());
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final TemperatureBodyActivity temperatureBodyActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C10381, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity.C10381 c10381) {
                        invoke2(c10381);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull TemperatureBodyActivity.C10381 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        temperatureBodyActivity.setMap(TemperatureRepository.INSTANCE.getGetInstance().calendarTempDetail(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(temperatureBodyActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.n7.o
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                TemperatureBodyActivity.showCalendarDialog$lambda$14(date, qDateMonthSwitchPubuView, this, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$14(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, TemperatureBodyActivity this$0, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, new DateUtil(i, i2, date.getDay()).getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<TemperatureBodyActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity temperatureBodyActivity) {
                invoke2(temperatureBodyActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TemperatureBodyActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(TemperatureRepository.INSTANCE.getGetInstance().calendarTempDetail(i, i2));
            }
        });
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    public final float getTempValue() {
        return this.tempValue;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBodyTemperatureBinding activityBodyTemperatureBindingInflate = ActivityBodyTemperatureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBodyTemperatureBindingInflate, "inflate(...)");
        this.binding = activityBodyTemperatureBindingInflate;
        if (activityBodyTemperatureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBindingInflate = null;
        }
        ConstraintLayout root = activityBodyTemperatureBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BleOperateManager.getInstance().removeNotifyListener(5);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.clickDate.isToday()) {
            getViewModel().queryLastDate();
            queryManualTemperature(this.clickDate);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding = this.binding;
        MyDeviceNotifyListener myDeviceNotifyListener = null;
        if (activityBodyTemperatureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding = null;
        }
        activityBodyTemperatureBinding.b.setText(getString(R.string.qc_text_76660010));
        this.deviceNotifyListener = new MyDeviceNotifyListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyDeviceNotifyListener myDeviceNotifyListener2 = this.deviceNotifyListener;
        if (myDeviceNotifyListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceNotifyListener");
        } else {
            myDeviceNotifyListener = myDeviceNotifyListener2;
        }
        bleOperateManager.addOutDeviceListener(5, myDeviceNotifyListener);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        BleOperateManager.getInstance().removeOutDeviceListener(5);
        if (this.startMeasure) {
            this.startMeasure = false;
            CountDownTimer countDownTimer = this.countDownTimer;
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding = null;
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding2 = this.binding;
            if (activityBodyTemperatureBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding2 = null;
            }
            activityBodyTemperatureBinding2.A.setText("--");
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding3 = this.binding;
            if (activityBodyTemperatureBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureBinding3 = null;
            }
            activityBodyTemperatureBinding3.A.clearAnimation();
            ActivityBodyTemperatureBinding activityBodyTemperatureBinding4 = this.binding;
            if (activityBodyTemperatureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBodyTemperatureBinding = activityBodyTemperatureBinding4;
            }
            activityBodyTemperatureBinding.i.clearAnimation();
            this.handler.removeCallbacks(this.heartRunnable);
            CommandHandle.getInstance().executeReqCmdNoCallback(StopHeartRateReq.stopTemperatureCheck());
        }
    }

    public final void setHeartRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.heartRunnable = runnable;
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    public final void setTempValue(float f) {
        this.tempValue = f;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.temperature_bg);
        this.adapter = new ManualTemperatureDetailAdapter(this, getViewModel().getManualList());
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding = this.binding;
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding2 = null;
        if (activityBodyTemperatureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding = null;
        }
        activityBodyTemperatureBinding.n.setLayoutManager(new LinearLayoutManager(this));
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding3 = this.binding;
        if (activityBodyTemperatureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding3 = null;
        }
        RecyclerView recyclerView = activityBodyTemperatureBinding3.n;
        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter = this.adapter;
        if (manualTemperatureDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            manualTemperatureDetailAdapter = null;
        }
        recyclerView.setAdapter(manualTemperatureDetailAdapter);
        getViewModel().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        final ActivityBodyTemperatureBinding activityBodyTemperatureBinding4 = this.binding;
        if (activityBodyTemperatureBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding4 = null;
        }
        activityBodyTemperatureBinding4.s.h.setText(getString(R.string.qc_text_93));
        ViewKt.visible(activityBodyTemperatureBinding4.s.g);
        activityBodyTemperatureBinding4.s.g.setBackgroundResource(R.mipmap.app_desp);
        activityBodyTemperatureBinding4.s.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n7.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemperatureBodyActivity.setupViews$lambda$5$lambda$0(this.a, view);
            }
        });
        final QDateSwitchView qDateSwitchView = activityBodyTemperatureBinding4.l;
        qDateSwitchView.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$setupViews$1$2$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                qDateSwitchView.setDateUtil(dateUtil);
                this.clickDate = dateUtil;
                this.getViewModel().getTemperatureByDate(dateUtil);
                this.queryManualTemperature(dateUtil);
                boolean zIsToday = dateUtil.isToday();
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding5 = null;
                if (zIsToday) {
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = this.binding;
                    if (activityBodyTemperatureBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding6 = null;
                    }
                    ViewKt.visible(activityBodyTemperatureBinding6.b);
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding7 = this.binding;
                    if (activityBodyTemperatureBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBodyTemperatureBinding5 = activityBodyTemperatureBinding7;
                    }
                    ViewKt.visible(activityBodyTemperatureBinding5.g);
                    return;
                }
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding8 = this.binding;
                if (activityBodyTemperatureBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBodyTemperatureBinding8 = null;
                }
                ViewKt.gone(activityBodyTemperatureBinding8.b);
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding9 = this.binding;
                if (activityBodyTemperatureBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBodyTemperatureBinding5 = activityBodyTemperatureBinding9;
                }
                ViewKt.gone(activityBodyTemperatureBinding5.g);
            }
        });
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
        getViewModel().queryLastDate();
        activityBodyTemperatureBinding4.p.setSelectedListener(new QTemperatureLineChartView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.n7.p
            @Override // com.qcwireless.smart.ui.base.view.QTemperatureLineChartView.OnSelectedListener
            public final void onSelected(QTemperatureLineChartView.TemperatureDataBean temperatureDataBean) {
                TemperatureBodyActivity.setupViews$lambda$5$lambda$2(activityBodyTemperatureBinding4, this, temperatureDataBean);
            }
        });
        activityBodyTemperatureBinding4.r.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity$setupViews$1$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this.a.clickDate.getUnixTimestamp());
                TemperatureBodyActivity temperatureBodyActivity = this.a;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(temperatureBodyActivity, (Class<?>) TemperatureDataDetailActivity.class);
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
                temperatureBodyActivity.startActivity(intent);
            }
        });
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding5 = this.binding;
        if (activityBodyTemperatureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding5 = null;
        }
        activityBodyTemperatureBinding5.F.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n7.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemperatureBodyActivity.setupViews$lambda$5$lambda$4(this.a, view);
            }
        });
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding6 = this.binding;
        if (activityBodyTemperatureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding6 = null;
        }
        activityBodyTemperatureBinding6.m.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.n7.r
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                TemperatureBodyActivity.setupViews$lambda$6(this.a, compoundButton, z);
            }
        });
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding7 = this.binding;
        if (activityBodyTemperatureBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding7 = null;
        }
        activityBodyTemperatureBinding7.m.setSubTitleClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n7.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemperatureBodyActivity.setupViews$lambda$7(this.a, view);
            }
        });
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding8 = this.binding;
        if (activityBodyTemperatureBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureBinding8 = null;
        }
        activityBodyTemperatureBinding8.l.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n7.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemperatureBodyActivity.setupViews$lambda$8(this.a, view);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function1 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.setupViews.5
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
                TemperatureBodyActivity temperatureBodyActivity = TemperatureBodyActivity.this;
                Intrinsics.checkNotNull(dateUtil);
                temperatureBodyActivity.clickDate = dateUtil;
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding9 = TemperatureBodyActivity.this.binding;
                if (activityBodyTemperatureBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBodyTemperatureBinding9 = null;
                }
                activityBodyTemperatureBinding9.l.setDateUtil(dateUtil);
                TemperatureBodyActivity.this.getViewModel().getTemperatureByDate(dateUtil);
                TemperatureBodyActivity.this.queryManualTemperature(dateUtil);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n7.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TemperatureBodyActivity.setupViews$lambda$9(function1, obj);
            }
        });
        LiveData<DeviceSetting> deviceSetting = getViewModel().getDeviceSetting();
        final Function1<DeviceSetting, Unit> function12 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.setupViews.6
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
                TemperatureBodyActivity temperatureBodyActivity = TemperatureBodyActivity.this;
                Intrinsics.checkNotNull(deviceSetting2);
                temperatureBodyActivity.deviceSetting = deviceSetting2;
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding9 = TemperatureBodyActivity.this.binding;
                if (activityBodyTemperatureBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBodyTemperatureBinding9 = null;
                }
                activityBodyTemperatureBinding9.m.setChecked(deviceSetting2.getTempDetection());
            }
        };
        deviceSetting.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n7.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TemperatureBodyActivity.setupViews$lambda$10(function12, obj);
            }
        });
        LiveData<TemperatureViewModel.TemperatureUI> uiState = getViewModel().getUiState();
        final Function1<TemperatureViewModel.TemperatureUI, Unit> function13 = new Function1<TemperatureViewModel.TemperatureUI, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.setupViews.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureViewModel.TemperatureUI temperatureUI) {
                invoke2(temperatureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TemperatureViewModel.TemperatureUI temperatureUI) {
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding9 = TemperatureBodyActivity.this.binding;
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding10 = null;
                if (activityBodyTemperatureBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBodyTemperatureBinding9 = null;
                }
                activityBodyTemperatureBinding9.p.setData(temperatureUI.getData(), TemperatureBodyActivity.this.clickDate.isToday(), UserConfig.INSTANCE.getInstance().getTemperature());
                int i = 0;
                if (temperatureUI.getData().isEmpty()) {
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding11 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding11 = null;
                    }
                    activityBodyTemperatureBinding11.r.setRightText("");
                    int[] iArr = {0, 0, 0, 0, 0};
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding12 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding12 = null;
                    }
                    activityBodyTemperatureBinding12.q.dataInit(iArr);
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding13 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding13 = null;
                    }
                    activityBodyTemperatureBinding13.N.setText("--");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding14 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding14 = null;
                    }
                    activityBodyTemperatureBinding14.O.setText("--");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding15 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding15 = null;
                    }
                    activityBodyTemperatureBinding15.P.setText("--");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding16 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding16 = null;
                    }
                    activityBodyTemperatureBinding16.M.setText("--");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding17 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding17 = null;
                    }
                    activityBodyTemperatureBinding17.y.setText("--");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding18 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding18 = null;
                    }
                    activityBodyTemperatureBinding18.J.setText("--");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding19 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding19 = null;
                    }
                    activityBodyTemperatureBinding19.H.setText("--");
                } else {
                    int min = 0;
                    for (QTemperatureLineChartView.TemperatureDataBean temperatureDataBean : temperatureUI.getData()) {
                        if (temperatureDataBean.getValue() > 0.0f) {
                            min = temperatureDataBean.getMin();
                        }
                    }
                    String strDayMinToStr = DateUtil.dayMinToStr(min);
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding20 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding20 = null;
                    }
                    activityBodyTemperatureBinding20.r.setRightText(strDayMinToStr);
                    TemperatureBodyActivity.this.min = 300.0f;
                    TemperatureBodyActivity.this.max = 0.0f;
                    TemperatureBodyActivity.this.totalTemp = 0.0f;
                    TemperatureBodyActivity.this.totalIndex = 0;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    for (QTemperatureLineChartView.TemperatureDataBean temperatureDataBean2 : temperatureUI.getData()) {
                        if (temperatureDataBean2.getValue() < TemperatureBodyActivity.this.min) {
                            TemperatureBodyActivity.this.min = temperatureDataBean2.getValue();
                        }
                        if (temperatureDataBean2.getValue() > TemperatureBodyActivity.this.max) {
                            TemperatureBodyActivity.this.max = temperatureDataBean2.getValue();
                        }
                        if (temperatureDataBean2.getValue() > 20.0f) {
                            TemperatureBodyActivity.this.totalIndex++;
                            TemperatureBodyActivity.this.totalTemp += temperatureDataBean2.getValue();
                        }
                        if (temperatureDataBean2.getValue() >= 37.3d) {
                            i2++;
                        } else {
                            double value = temperatureDataBean2.getValue();
                            if (36.00001d <= value && value <= 37.2999d) {
                                i4++;
                            } else if (temperatureDataBean2.getValue() <= 35.9d) {
                                i3++;
                            }
                        }
                    }
                    if (TemperatureBodyActivity.this.totalIndex <= 0) {
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding21 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding21 = null;
                        }
                        activityBodyTemperatureBinding21.y.setText("--");
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding22 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding22 = null;
                        }
                        activityBodyTemperatureBinding22.J.setText("--");
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding23 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding23 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding23 = null;
                        }
                        activityBodyTemperatureBinding23.H.setText("--");
                    } else if (UserConfig.INSTANCE.getInstance().getTemperature()) {
                        float f = 32;
                        String strValueOf = String.valueOf(new BigDecimal(String.valueOf(((TemperatureBodyActivity.this.totalTemp / TemperatureBodyActivity.this.totalIndex) * 1.8f) + f)).setScale(1, RoundingMode.HALF_UP));
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding24 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding24 = null;
                        }
                        activityBodyTemperatureBinding24.y.setText(strValueOf + TemperatureBodyActivity.this.getString(R.string.qc_text_28));
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding25 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding25 = null;
                        }
                        TextView textView = activityBodyTemperatureBinding25.J;
                        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((TemperatureBodyActivity.this.min * 1.8f) + f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        textView.setText(str + TemperatureBodyActivity.this.getString(R.string.qc_text_28));
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding26 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding26 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding26 = null;
                        }
                        TextView textView2 = activityBodyTemperatureBinding26.H;
                        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((TemperatureBodyActivity.this.max * 1.8f) + f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        textView2.setText(str2 + TemperatureBodyActivity.this.getString(R.string.qc_text_28));
                    } else {
                        String strValueOf2 = String.valueOf(new BigDecimal(String.valueOf(TemperatureBodyActivity.this.totalTemp / TemperatureBodyActivity.this.totalIndex)).setScale(1, RoundingMode.HALF_UP));
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding27 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding27 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding27 = null;
                        }
                        activityBodyTemperatureBinding27.y.setText(strValueOf2 + TemperatureBodyActivity.this.getString(R.string.qc_text_27));
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding28 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding28 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding28 = null;
                        }
                        activityBodyTemperatureBinding28.J.setText(TemperatureBodyActivity.this.min + TemperatureBodyActivity.this.getString(R.string.qc_text_27));
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding29 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding29 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding29 = null;
                        }
                        activityBodyTemperatureBinding29.H.setText(TemperatureBodyActivity.this.max + TemperatureBodyActivity.this.getString(R.string.qc_text_27));
                    }
                    int[] iArr2 = {0, 0, 0, 0, 0};
                    iArr2[0] = i2;
                    iArr2[3] = i4;
                    iArr2[4] = i3;
                    int i5 = i2 + i3 + i4;
                    if (i5 > 0) {
                        float f2 = i5;
                        float f3 = (i2 * 1.0f) / f2;
                        float f4 = (i3 * 1.0f) / f2;
                        float f5 = 100;
                        int i6 = (int) (f3 * f5);
                        int i7 = (int) (f4 * f5);
                        int i8 = (100 - i6) - i7;
                        if (i8 >= 0) {
                            i = i8;
                        } else if (i6 < i7 || i6 < i8) {
                            i7 += i8;
                        } else {
                            i6 += i8;
                        }
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding30 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding30 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding30 = null;
                        }
                        activityBodyTemperatureBinding30.N.setText(i6 + "%");
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding31 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding31 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding31 = null;
                        }
                        activityBodyTemperatureBinding31.O.setText(i7 + "%");
                        ActivityBodyTemperatureBinding activityBodyTemperatureBinding32 = TemperatureBodyActivity.this.binding;
                        if (activityBodyTemperatureBinding32 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBodyTemperatureBinding32 = null;
                        }
                        activityBodyTemperatureBinding32.P.setText(i + "%");
                    }
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding33 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding33 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding33 = null;
                    }
                    activityBodyTemperatureBinding33.q.dataInit(iArr2);
                }
                if (UserConfig.INSTANCE.getInstance().getTemperature()) {
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding34 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding34 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding34 = null;
                    }
                    activityBodyTemperatureBinding34.u.setText(">=99.1°F");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding35 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding35 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBodyTemperatureBinding35 = null;
                    }
                    activityBodyTemperatureBinding35.v.setText("96.8~99.0°F");
                    ActivityBodyTemperatureBinding activityBodyTemperatureBinding36 = TemperatureBodyActivity.this.binding;
                    if (activityBodyTemperatureBinding36 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBodyTemperatureBinding10 = activityBodyTemperatureBinding36;
                    }
                    activityBodyTemperatureBinding10.w.setText("≤96.6°F");
                    return;
                }
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding37 = TemperatureBodyActivity.this.binding;
                if (activityBodyTemperatureBinding37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBodyTemperatureBinding37 = null;
                }
                activityBodyTemperatureBinding37.u.setText(">=37.3℃");
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding38 = TemperatureBodyActivity.this.binding;
                if (activityBodyTemperatureBinding38 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBodyTemperatureBinding38 = null;
                }
                activityBodyTemperatureBinding38.v.setText("36~37.2℃");
                ActivityBodyTemperatureBinding activityBodyTemperatureBinding39 = TemperatureBodyActivity.this.binding;
                if (activityBodyTemperatureBinding39 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBodyTemperatureBinding10 = activityBodyTemperatureBinding39;
                }
                activityBodyTemperatureBinding10.w.setText("≤35.9℃");
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n7.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TemperatureBodyActivity.setupViews$lambda$11(function13, obj);
            }
        });
        ActivityBodyTemperatureBinding activityBodyTemperatureBinding9 = this.binding;
        if (activityBodyTemperatureBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBodyTemperatureBinding2 = activityBodyTemperatureBinding9;
        }
        activityBodyTemperatureBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n7.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemperatureBodyActivity.setupViews$lambda$12(this.a, view);
            }
        });
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<TemperatureBodyActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureBodyActivity.setupViews.9
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureBodyActivity temperatureBodyActivity) {
                invoke2(temperatureBodyActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TemperatureBodyActivity ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ktxRunOnBgSingleAnother.setMap(TemperatureRepository.INSTANCE.getGetInstance().calendarTempDetail(new DateUtil().getYear(), new DateUtil().getMonth()));
                XLog.i(new Gson().toJson(ktxRunOnBgSingleAnother.getMap()));
            }
        });
    }
}
