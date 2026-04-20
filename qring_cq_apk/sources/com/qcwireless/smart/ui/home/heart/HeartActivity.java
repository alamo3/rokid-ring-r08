package com.qcwireless.smart.ui.home.heart;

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
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.RealTimeHeartRate;
import com.oudmon.ble.base.communication.req.StartHeartRateReq;
import com.oudmon.ble.base.communication.req.StopHeartRateReq;
import com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener;
import com.oudmon.ble.base.communication.rsp.DeviceNotifyRsp;
import com.oudmon.ble.base.communication.rsp.StartHeartRateRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.dialog.WearingDetectionDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.DeviceHeartChangeEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityHeartBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.entity.AppHeartEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupModel;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.heart.HeartActivity;
import com.qcwireless.smart.ui.home.heart.HeartActivityViewModel;
import com.qcwireless.smart.ui.home.heart.adapter.ManualHeartRateDetailAdapter;
import com.qcwireless.smart.ui.home.heart.bean.HeartRateDetailBean;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0005\u007f\u0080\u0001\u0081\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J3\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b \u0010\u0003J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0006H\u0014¢\u0006\u0004\b&\u0010\u0003R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00109\u001a\u000606R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010D\u001a\u00060AR\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\"\u0010U\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u00102\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u001eR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R.\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010;R\u0016\u0010l\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u00102R\u0016\u0010n\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u00102R\u0016\u0010p\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u00102R\u0016\u0010r\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u00102R\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\"\u0010~\u001a\u00020w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}¨\u0006\u0082\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/view/View;", "view", "", "showPopWindow", "(Landroid/view/View;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "queryManualHeart", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "secondsDown", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "heart", "saveOneTestHeartToDB", "(I)V", "onResume", "onPause", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "onStop", "Lcom/qcwireless/smart/databinding/ActivityHeartBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityHeartBinding;", "binding", "Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel;", "viewModel", "c", "I", "userAge", "d", "maxHeart", "Lcom/qcwireless/smart/ui/home/heart/HeartActivity$MyRunnable;", "e", "Lcom/qcwireless/smart/ui/home/heart/HeartActivity$MyRunnable;", "callback", "f", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "g", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Lcom/qcwireless/smart/ui/home/heart/HeartActivity$MyDeviceNotifyListener;", "h", "Lcom/qcwireless/smart/ui/home/heart/HeartActivity$MyDeviceNotifyListener;", "deviceNotifyListener", "Landroid/view/animation/ScaleAnimation;", "i", "Landroid/view/animation/ScaleAnimation;", "animation", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHeartRateDetailAdapter;", "j", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHeartRateDetailAdapter;", "adapter", "", "k", "Z", "startMeasure", "l", "getHeartValue", "()I", "setHeartValue", "heartValue", "Landroid/os/CountDownTimer;", "m", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/view/animation/AlphaAnimation;", "n", "Landroid/view/animation/AlphaAnimation;", "alphaAnimation", "o", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "p", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "q", "clickDate", "r", "totalHeart", "s", "min", "t", "max", "u", "totalIndex", "Landroid/os/Handler;", "v", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "w", "Ljava/lang/Runnable;", "getHeartRunnable", "()Ljava/lang/Runnable;", "setHeartRunnable", "(Ljava/lang/Runnable;)V", "heartRunnable", "CalendarSelectListener", "MyDeviceNotifyListener", "MyRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartActivity.kt\ncom/qcwireless/smart/ui/home/heart/HeartActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,826:1\n54#2,3:827\n99#3:830\n33#4:831\n85#4:832\n16#5,9:833\n25#5,2:843\n86#5,38:845\n27#5:883\n16#5,9:884\n25#5,2:894\n86#5,38:896\n27#5:934\n16#5,9:935\n25#5,2:945\n86#5,38:947\n27#5:985\n1#6:842\n1#6:893\n1#6:944\n*S KotlinDebug\n*F\n+ 1 HeartActivity.kt\ncom/qcwireless/smart/ui/home/heart/HeartActivity\n*L\n77#1:827,3\n135#1:830\n135#1:831\n135#1:832\n137#1:833,9\n137#1:843,2\n137#1:845,38\n137#1:883\n188#1:884,9\n188#1:894,2\n188#1:896,38\n188#1:934\n401#1:935,9\n401#1:945,2\n401#1:947,38\n401#1:985\n137#1:842\n188#1:893\n401#1:944\n*E\n"})
public final class HeartActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityHeartBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int userAge;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int maxHeart;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MyRunnable callback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DateUtil dateUtil;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public MyDeviceNotifyListener deviceNotifyListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ScaleAnimation animation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ManualHeartRateDetailAdapter adapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int heartValue;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public AlphaAnimation alphaAnimation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Map map;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public DateUtil clickDate;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int totalHeart;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int min;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int max;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Runnable heartRunnable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/heart/HeartActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = HeartActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final HeartActivity heartActivity = HeartActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HeartActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HeartActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        ActivityHeartBinding activityHeartBinding = null;
                        if (dateUtil.futureDate()) {
                            String string = heartActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            return;
                        }
                        heartActivity.clickDate = dateUtil;
                        heartActivity.dateUtil = dateUtil;
                        XLog.i(heartActivity.clickDate.getY_M_D());
                        ActivityHeartBinding activityHeartBinding2 = heartActivity.binding;
                        if (activityHeartBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHeartBinding2 = null;
                        }
                        activityHeartBinding2.o.setDateUtil(heartActivity.clickDate);
                        heartActivity.getViewModel().showHeartRateDetail(heartActivity.dateUtil);
                        if (dateUtil.isToday()) {
                            ActivityHeartBinding activityHeartBinding3 = heartActivity.binding;
                            if (activityHeartBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding3 = null;
                            }
                            ViewKt.visible(activityHeartBinding3.b);
                            ActivityHeartBinding activityHeartBinding4 = heartActivity.binding;
                            if (activityHeartBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityHeartBinding = activityHeartBinding4;
                            }
                            ViewKt.visible(activityHeartBinding.g);
                        } else {
                            ActivityHeartBinding activityHeartBinding5 = heartActivity.binding;
                            if (activityHeartBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding5 = null;
                            }
                            ViewKt.gone(activityHeartBinding5.b);
                            ActivityHeartBinding activityHeartBinding6 = heartActivity.binding;
                            if (activityHeartBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityHeartBinding = activityHeartBinding6;
                            }
                            ViewKt.gone(activityHeartBinding.g);
                        }
                        heartActivity.queryManualHeart(dateUtil);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivity$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/home/heart/HeartActivity;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener extends DeviceNotifyListener {
        public MyDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            super.onDataResponse(resultEntity);
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0 && resultEntity.getDataType() == 1) {
                HeartActivity.this.getViewModel().syncTodayData();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivity$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/heart/HeartActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            final HeartActivity heartActivity = HeartActivity.this;
            ThreadExtKt.ktxRunOnUi(this, new Function1<MyRunnable, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$MyRunnable$run$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(HeartActivity.MyRunnable myRunnable) {
                    invoke2(myRunnable);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull HeartActivity.MyRunnable ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    CommandHandle.getInstance().executeReqCmdNoCallback(new RealTimeHeartRate(3));
                    heartActivity.handler.postDelayed(heartActivity.callback, DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT);
                }
            });
        }
    }

    public HeartActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HeartActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.heart.HeartActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HeartActivityViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(HeartActivityViewModel.class), qualifier, b);
            }
        });
        this.userAge = 27;
        this.maxHeart = 200;
        this.callback = new MyRunnable();
        this.dateUtil = new DateUtil();
        this.heartValue = 85;
        this.map = new HashMap();
        this.clickDate = new DateUtil();
        this.min = 300;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.q6.f
            @Override // java.lang.Runnable
            public final void run() {
                HeartActivity.heartRunnable$lambda$15(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HeartActivityViewModel getViewModel() {
        return (HeartActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$15(HeartActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        ActivityHeartBinding activityHeartBinding = this$0.binding;
        ActivityHeartBinding activityHeartBinding2 = null;
        if (activityHeartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding = null;
        }
        activityHeartBinding.b.setText(this$0.getString(R.string.qc_text_76660010));
        ActivityHeartBinding activityHeartBinding3 = this$0.binding;
        if (activityHeartBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding3 = null;
        }
        activityHeartBinding3.C.setText(String.valueOf(this$0.heartValue));
        ActivityHeartBinding activityHeartBinding4 = this$0.binding;
        if (activityHeartBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding4 = null;
        }
        activityHeartBinding4.C.clearAnimation();
        ActivityHeartBinding activityHeartBinding5 = this$0.binding;
        if (activityHeartBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding5 = null;
        }
        activityHeartBinding5.l.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHeartRate((byte) this$0.heartValue), null);
        DateUtil dateUtil = new DateUtil();
        ActivityHeartBinding activityHeartBinding6 = this$0.binding;
        if (activityHeartBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHeartBinding2 = activityHeartBinding6;
        }
        activityHeartBinding2.H.setText(dateUtil.getY_M_D_H_M_S());
        HeartRateDetailRepository.INSTANCE.getGetInstance().saveManualHeartRate(dateUtil.getUnixTimestamp(), this$0.heartValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryManualHeart(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<HeartActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.queryManualHeart.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivity heartActivity) {
                invoke2(heartActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<AppHeartEntity> listQueryManualAppHeart = HeartRateDetailRepository.INSTANCE.getGetInstance().queryManualAppHeart(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                Iterator<T> it = listQueryManualAppHeart.iterator();
                while (it.hasNext()) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new HeartRateDetailBean(r1.getTimestamp(), ((AppHeartEntity) it.next()).getHeart()));
                }
                final DateUtil dateUtil = date;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<HeartActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.queryManualHeart.1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HeartActivity heartActivity) {
                        invoke2(heartActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HeartActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualHeartRateDetailAdapter manualHeartRateDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() != 0) {
                            ActivityHeartBinding activityHeartBinding = ktxRunOnUi.binding;
                            if (activityHeartBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding = null;
                            }
                            ViewKt.gone(activityHeartBinding.O);
                            ActivityHeartBinding activityHeartBinding2 = ktxRunOnUi.binding;
                            if (activityHeartBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding2 = null;
                            }
                            ViewKt.visible(activityHeartBinding2.q);
                            ActivityHeartBinding activityHeartBinding3 = ktxRunOnUi.binding;
                            if (activityHeartBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding3 = null;
                            }
                            ViewKt.visible(activityHeartBinding3.r);
                        } else if (dateUtil.isToday()) {
                            ActivityHeartBinding activityHeartBinding4 = ktxRunOnUi.binding;
                            if (activityHeartBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding4 = null;
                            }
                            ViewKt.visible(activityHeartBinding4.r);
                            ActivityHeartBinding activityHeartBinding5 = ktxRunOnUi.binding;
                            if (activityHeartBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding5 = null;
                            }
                            ViewKt.gone(activityHeartBinding5.q);
                            ActivityHeartBinding activityHeartBinding6 = ktxRunOnUi.binding;
                            if (activityHeartBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding6 = null;
                            }
                            ViewKt.visible(activityHeartBinding6.O);
                        } else {
                            ActivityHeartBinding activityHeartBinding7 = ktxRunOnUi.binding;
                            if (activityHeartBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding7 = null;
                            }
                            ViewKt.visible(activityHeartBinding7.q);
                            ActivityHeartBinding activityHeartBinding8 = ktxRunOnUi.binding;
                            if (activityHeartBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding8 = null;
                            }
                            ViewKt.gone(activityHeartBinding8.O);
                            ActivityHeartBinding activityHeartBinding9 = ktxRunOnUi.binding;
                            if (activityHeartBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding9 = null;
                            }
                            ViewKt.gone(activityHeartBinding9.r);
                        }
                        ManualHeartRateDetailAdapter manualHeartRateDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualHeartRateDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualHeartRateDetailAdapter = manualHeartRateDetailAdapter2;
                        }
                        manualHeartRateDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.secondsDown.1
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
                    final HeartActivity heartActivity = HeartActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC09701, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$secondsDown$1$onTick$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HeartActivity.CountDownTimerC09701 countDownTimerC09701) {
                            invoke2(countDownTimerC09701);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HeartActivity.CountDownTimerC09701 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityHeartBinding activityHeartBinding = heartActivity.binding;
                            if (activityHeartBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding = null;
                            }
                            activityHeartBinding.C.setText("--");
                        }
                    });
                } else {
                    final HeartActivity heartActivity2 = HeartActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC09701, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$secondsDown$1$onTick$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HeartActivity.CountDownTimerC09701 countDownTimerC09701) {
                            invoke2(countDownTimerC09701);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HeartActivity.CountDownTimerC09701 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityHeartBinding activityHeartBinding = heartActivity2.binding;
                            if (activityHeartBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHeartBinding = null;
                            }
                            activityHeartBinding.C.setText("-");
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$10(HeartActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityHeartBinding activityHeartBinding = this$0.binding;
            if (activityHeartBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHeartBinding = null;
            }
            QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = activityHeartBinding.p;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemTitleSubTitleSystem.setChecked(deviceSetting2.getHrDetection());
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
            deviceSetting3.setHrDetection(z);
            HeartActivityViewModel viewModel = this$0.getViewModel();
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
    public static final void setupViews$lambda$11(HeartActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityHeartBinding activityHeartBinding = this$0.binding;
        ActivityHeartBinding activityHeartBinding2 = null;
        if (activityHeartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding = null;
        }
        if (activityHeartBinding.p.getTextLines() == 2) {
            ActivityHeartBinding activityHeartBinding3 = this$0.binding;
            if (activityHeartBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHeartBinding3 = null;
            }
            activityHeartBinding3.p.startAnim(180.0f);
            ActivityHeartBinding activityHeartBinding4 = this$0.binding;
            if (activityHeartBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityHeartBinding2 = activityHeartBinding4;
            }
            activityHeartBinding2.p.setTextLines(20);
            return;
        }
        ActivityHeartBinding activityHeartBinding5 = this$0.binding;
        if (activityHeartBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding5 = null;
        }
        activityHeartBinding5.p.startAnim(360.0f);
        ActivityHeartBinding activityHeartBinding6 = this$0.binding;
        if (activityHeartBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHeartBinding2 = activityHeartBinding6;
        }
        activityHeartBinding2.p.setTextLines(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$13(HeartActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this$0.dateUtil.getUnixTimestamp());
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) AppHeartDetailActivity.class);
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
    public static final void setupViews$lambda$14(final HeartActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlphaAnimation alphaAnimation = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityHeartBinding activityHeartBinding = this$0.binding;
        if (activityHeartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding = null;
        }
        activityHeartBinding.C.setText("--");
        ActivityHeartBinding activityHeartBinding2 = this$0.binding;
        if (activityHeartBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding2 = null;
        }
        activityHeartBinding2.H.setText("");
        ActivityHeartBinding activityHeartBinding3 = this$0.binding;
        if (activityHeartBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding3 = null;
        }
        ImageView imageView = activityHeartBinding3.l;
        ScaleAnimation scaleAnimation = this$0.animation;
        if (scaleAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation = null;
        }
        imageView.startAnimation(scaleAnimation);
        if (!this$0.startMeasure) {
            this$0.startMeasure = true;
            ActivityHeartBinding activityHeartBinding4 = this$0.binding;
            if (activityHeartBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHeartBinding4 = null;
            }
            activityHeartBinding4.b.setText(this$0.getString(R.string.qc_text_76660011));
            ActivityHeartBinding activityHeartBinding5 = this$0.binding;
            if (activityHeartBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHeartBinding5 = null;
            }
            TextView textView = activityHeartBinding5.C;
            AlphaAnimation alphaAnimation2 = this$0.alphaAnimation;
            if (alphaAnimation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
            } else {
                alphaAnimation = alphaAnimation2;
            }
            textView.startAnimation(alphaAnimation);
            this$0.secondsDown();
            CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 1), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$setupViews$10$1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                    Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                    XLog.i(resultEntity);
                    ActivityHeartBinding activityHeartBinding6 = null;
                    if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 1) {
                        if (resultEntity.getValue() <= 0 || !this.a.startMeasure || this.a.getHeartValue() <= 0) {
                            return;
                        }
                        this.a.setHeartValue(resultEntity.getValue());
                        XLog.i(Integer.valueOf(this.a.getHeartValue()));
                        ActivityHeartBinding activityHeartBinding7 = this.a.binding;
                        if (activityHeartBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHeartBinding7 = null;
                        }
                        activityHeartBinding7.C.setText(String.valueOf(this.a.getHeartValue()));
                        CountDownTimer countDownTimer = this.a.countDownTimer;
                        if (countDownTimer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                            countDownTimer = null;
                        }
                        countDownTimer.cancel();
                        ActivityHeartBinding activityHeartBinding8 = this.a.binding;
                        if (activityHeartBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityHeartBinding6 = activityHeartBinding8;
                        }
                        activityHeartBinding6.C.clearAnimation();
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
                            final HeartActivity heartActivity = this.a;
                            wearingDetectionDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$setupViews$10$1$onDataResponse$1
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
                                    HeartActivity heartActivity2 = heartActivity;
                                    ArrayList<Pair> arrayList = new ArrayList();
                                    Intent intent = new Intent(heartActivity2, (Class<?>) RevisionActivity.class);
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
                                    heartActivity2.startActivity(intent);
                                }
                            });
                        }
                    }
                    ActivityHeartBinding activityHeartBinding9 = this.a.binding;
                    if (activityHeartBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding9 = null;
                    }
                    activityHeartBinding9.l.clearAnimation();
                    ActivityHeartBinding activityHeartBinding10 = this.a.binding;
                    if (activityHeartBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding10 = null;
                    }
                    activityHeartBinding10.C.clearAnimation();
                    CountDownTimer countDownTimer2 = this.a.countDownTimer;
                    if (countDownTimer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                        countDownTimer2 = null;
                    }
                    countDownTimer2.cancel();
                    this.a.startMeasure = false;
                    ActivityHeartBinding activityHeartBinding11 = this.a.binding;
                    if (activityHeartBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding11 = null;
                    }
                    activityHeartBinding11.b.setText(this.a.getString(R.string.qc_text_76660010));
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                    if (resultEntity.getErrCode() == 0 || resultEntity.getErrCode() == 2) {
                        return;
                    }
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                    ActivityHeartBinding activityHeartBinding12 = this.a.binding;
                    if (activityHeartBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding12 = null;
                    }
                    activityHeartBinding12.C.setText("--");
                    ActivityHeartBinding activityHeartBinding13 = this.a.binding;
                    if (activityHeartBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHeartBinding6 = activityHeartBinding13;
                    }
                    activityHeartBinding6.H.setText("");
                }
            });
            this$0.handler.removeCallbacks(this$0.heartRunnable);
            this$0.handler.postDelayed(this$0.heartRunnable, 30000L);
            return;
        }
        this$0.startMeasure = false;
        ActivityHeartBinding activityHeartBinding6 = this$0.binding;
        if (activityHeartBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding6 = null;
        }
        activityHeartBinding6.b.setText(this$0.getString(R.string.qc_text_76660010));
        this$0.handler.removeCallbacks(this$0.heartRunnable);
        ActivityHeartBinding activityHeartBinding7 = this$0.binding;
        if (activityHeartBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding7 = null;
        }
        activityHeartBinding7.l.clearAnimation();
        ActivityHeartBinding activityHeartBinding8 = this$0.binding;
        if (activityHeartBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding8 = null;
        }
        activityHeartBinding8.C.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHeartRate((byte) 0), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$0(HeartActivity this$0, ActivityHeartBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        String deviceSupportList = UserConfig.INSTANCE.getInstance().getDeviceSupportList();
        if (deviceSupportList.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$setupViews$lambda$5$lambda$0$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            DeviceFunctionSupport deviceFunctionSupport = (DeviceFunctionSupport) jsonAdapterAdapter.fromJson(deviceSupportList);
            Intrinsics.checkNotNull(deviceFunctionSupport);
            if (deviceFunctionSupport.getSupportAPPRevision()) {
                TextView tvRightText = this_run.s.g;
                Intrinsics.checkNotNullExpressionValue(tvRightText, "tvRightText");
                this$0.showPopWindow(tvRightText);
                return;
            }
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(this$0, (Class<?>) ExerciseHeartGuideActivity.class);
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
    public static final void setupViews$lambda$5$lambda$2(HeartActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCalendarDialog(this$0, this$0.map, this$0.clickDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$3(ActivityHeartBinding this_run, final QHeartLineChartView.HeartDataBean heartDataBean) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (heartDataBean != null) {
            ThreadExtKt.ktxRunOnUi(this_run, new Function1<ActivityHeartBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$setupViews$1$4$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActivityHeartBinding activityHeartBinding) {
                    invoke2(activityHeartBinding);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ActivityHeartBinding ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    if (heartDataBean.getValue() > 0) {
                        ktxRunOnUi.I.setText(String.valueOf(heartDataBean.getValue()));
                    } else {
                        ktxRunOnUi.I.setText("--");
                    }
                    ktxRunOnUi.F.setText(DateUtil.dayMinToStr(heartDataBean.getMin()));
                }
            });
        } else {
            this_run.I.setText("--");
            this_run.F.setText("12:00");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$4(HeartActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) ExerciseHeartGuideActivity.class);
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final HeartActivity heartActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C09711, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HeartActivity.C09711 c09711) {
                        invoke2(c09711);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HeartActivity.C09711 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        heartActivity.setMap(HeartRateDetailRepository.INSTANCE.getGetInstance().calendarHeartDetail(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(heartActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.q6.g
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                HeartActivity.showCalendarDialog$lambda$16(date, qDateMonthSwitchPubuView, this, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$16(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, HeartActivity this$0, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, new DateUtil(i, i2, date.getDay()).getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<HeartActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivity heartActivity) {
                invoke2(heartActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(HeartRateDetailRepository.INSTANCE.getGetInstance().calendarHeartDetail(i, i2));
            }
        });
    }

    private final void showPopWindow(View view) {
        String string = getString(R.string.ring_text_heart_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WPopupModel wPopupModel = new WPopupModel(string, 0, 2, null);
        String string2 = getString(R.string.ring_text_heart_2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new WPopup.Builder(this).setData(CollectionsKt.mutableListOf(wPopupModel, new WPopupModel(string2, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(SkinCompatResources.getColor(this, R.color.heart_common_1)).setPopupBgColor(ContextCompat.getColor(this, R.color.heart_pup_bg)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$showPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                Intrinsics.checkNotNullParameter(view2, "view");
                if (position == 0) {
                    HeartActivity heartActivity = this.a;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(heartActivity, (Class<?>) ExerciseHeartGuideActivity.class);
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
                    heartActivity.startActivity(intent);
                    return;
                }
                if (position != 1) {
                    return;
                }
                HeartActivity heartActivity2 = this.a;
                ArrayList<Pair> arrayList2 = new ArrayList();
                Intent intent2 = new Intent(heartActivity2, (Class<?>) RevisionActivity.class);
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
                heartActivity2.startActivity(intent2);
            }
        }).create().showAtView(view);
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    public final int getHeartValue() {
        return this.heartValue;
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityHeartBinding activityHeartBindingInflate = ActivityHeartBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityHeartBindingInflate, "inflate(...)");
        this.binding = activityHeartBindingInflate;
        if (activityHeartBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBindingInflate = null;
        }
        NestedScrollView root = activityHeartBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (messageEvent instanceof ManualRefreshEvent) {
            if (this.dateUtil.isToday()) {
                getViewModel().showHeartRateDetail(this.dateUtil);
                queryManualHeart(this.dateUtil);
                return;
            }
            return;
        }
        if (!(messageEvent instanceof DeviceHeartChangeEvent)) {
            if (messageEvent instanceof BluetoothEvent) {
                ((BluetoothEvent) messageEvent).getConnect();
                return;
            }
            return;
        }
        ActivityHeartBinding activityHeartBinding = this.binding;
        if (activityHeartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding = null;
        }
        DeviceHeartChangeEvent deviceHeartChangeEvent = (DeviceHeartChangeEvent) messageEvent;
        activityHeartBinding.C.setText(String.valueOf(deviceHeartChangeEvent.getHeart()));
        saveOneTestHeartToDB(deviceHeartChangeEvent.getHeart());
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityHeartBinding activityHeartBinding = this.binding;
        MyDeviceNotifyListener myDeviceNotifyListener = null;
        if (activityHeartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding = null;
        }
        activityHeartBinding.b.setText(getString(R.string.qc_text_76660010));
        this.deviceNotifyListener = new MyDeviceNotifyListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyDeviceNotifyListener myDeviceNotifyListener2 = this.deviceNotifyListener;
        if (myDeviceNotifyListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceNotifyListener");
        } else {
            myDeviceNotifyListener = myDeviceNotifyListener2;
        }
        bleOperateManager.addOutDeviceListener(1, myDeviceNotifyListener);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        BleOperateManager.getInstance().removeOutDeviceListener(1);
        if (this.startMeasure) {
            this.startMeasure = false;
            CountDownTimer countDownTimer = this.countDownTimer;
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
            ActivityHeartBinding activityHeartBinding = this.binding;
            if (activityHeartBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHeartBinding = null;
            }
            activityHeartBinding.C.setText("--");
            ActivityHeartBinding activityHeartBinding2 = this.binding;
            if (activityHeartBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHeartBinding2 = null;
            }
            activityHeartBinding2.C.clearAnimation();
            ActivityHeartBinding activityHeartBinding3 = this.binding;
            if (activityHeartBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHeartBinding3 = null;
            }
            activityHeartBinding3.l.clearAnimation();
            this.handler.removeCallbacks(this.heartRunnable);
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHeartRate((byte) 0), null);
        }
    }

    public final void saveOneTestHeartToDB(int heart) {
        HeartRateDetailRepository.INSTANCE.getGetInstance().saveManualHeartRate(new DateUtil().getUnixTimestamp(), heart);
    }

    public final void setHeartRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.heartRunnable = runnable;
    }

    public final void setHeartValue(int i) {
        this.heartValue = i;
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        this.adapter = new ManualHeartRateDetailAdapter(this, getViewModel().getManualList());
        ActivityHeartBinding activityHeartBinding = this.binding;
        ActivityHeartBinding activityHeartBinding2 = null;
        if (activityHeartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding = null;
        }
        activityHeartBinding.q.setLayoutManager(new LinearLayoutManager(this));
        ActivityHeartBinding activityHeartBinding3 = this.binding;
        if (activityHeartBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding3 = null;
        }
        RecyclerView recyclerView = activityHeartBinding3.q;
        ManualHeartRateDetailAdapter manualHeartRateDetailAdapter = this.adapter;
        if (manualHeartRateDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            manualHeartRateDetailAdapter = null;
        }
        recyclerView.setAdapter(manualHeartRateDetailAdapter);
        getViewModel().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        getViewModel().m65getAge();
        final ActivityHeartBinding activityHeartBinding4 = this.binding;
        if (activityHeartBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding4 = null;
        }
        setStatusBarBackground(R.color.heart_bg);
        ViewKt.gone(activityHeartBinding4.s.b);
        activityHeartBinding4.s.h.setText(getString(R.string.qc_text_85));
        ViewKt.visible(activityHeartBinding4.s.g);
        activityHeartBinding4.s.g.setBackgroundResource(R.mipmap.title_bar_more);
        activityHeartBinding4.s.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartActivity.setupViews$lambda$5$lambda$0(this.a, activityHeartBinding4, view);
            }
        });
        final QDateSwitchView qDateSwitchView = activityHeartBinding4.o;
        qDateSwitchView.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity$setupViews$1$2$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil date) {
                Intrinsics.checkNotNullParameter(date, "date");
                qDateSwitchView.setDateUtil(date);
                this.dateUtil = date;
                this.clickDate = date;
                ActivityHeartBinding activityHeartBinding5 = null;
                if (this.dateUtil.isToday()) {
                    ActivityHeartBinding activityHeartBinding6 = this.binding;
                    if (activityHeartBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding6 = null;
                    }
                    ViewKt.visible(activityHeartBinding6.b);
                    ActivityHeartBinding activityHeartBinding7 = this.binding;
                    if (activityHeartBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHeartBinding5 = activityHeartBinding7;
                    }
                    ViewKt.visible(activityHeartBinding5.g);
                } else {
                    ActivityHeartBinding activityHeartBinding8 = this.binding;
                    if (activityHeartBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding8 = null;
                    }
                    ViewKt.gone(activityHeartBinding8.b);
                    ActivityHeartBinding activityHeartBinding9 = this.binding;
                    if (activityHeartBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHeartBinding5 = activityHeartBinding9;
                    }
                    ViewKt.gone(activityHeartBinding5.g);
                }
                this.getViewModel().showHeartRateDetail(date);
                this.queryManualHeart(date);
            }
        });
        activityHeartBinding4.o.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartActivity.setupViews$lambda$5$lambda$2(this.a, view);
            }
        });
        activityHeartBinding4.i.setSelectedListener(new QHeartLineChartView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.q6.k
            @Override // com.qcwireless.smart.ui.base.view.QHeartLineChartView.OnSelectedListener
            public final void onSelected(QHeartLineChartView.HeartDataBean heartDataBean) {
                HeartActivity.setupViews$lambda$5$lambda$3(activityHeartBinding4, heartDataBean);
            }
        });
        TextView textView = activityHeartBinding4.P;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = getString(R.string.qc_text_100);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"0"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        TextView textView2 = activityHeartBinding4.Q;
        String string2 = getString(R.string.qc_text_100);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{"0"}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        TextView textView3 = activityHeartBinding4.R;
        String string3 = getString(R.string.qc_text_100);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{"0"}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView3.setText(str3);
        TextView textView4 = activityHeartBinding4.S;
        String string4 = getString(R.string.qc_text_100);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str4 = String.format(string4, Arrays.copyOf(new Object[]{"0"}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        textView4.setText(str4);
        TextView textView5 = activityHeartBinding4.T;
        String string5 = getString(R.string.qc_text_100);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String str5 = String.format(string5, Arrays.copyOf(new Object[]{"0"}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        textView5.setText(str5);
        activityHeartBinding4.E.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartActivity.setupViews$lambda$5$lambda$4(this.a, view);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function1 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.setupViews.2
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
                HeartActivity heartActivity = HeartActivity.this;
                Intrinsics.checkNotNull(dateUtil);
                heartActivity.dateUtil = dateUtil;
                ActivityHeartBinding activityHeartBinding5 = null;
                if (HeartActivity.this.dateUtil.isToday()) {
                    ActivityHeartBinding activityHeartBinding6 = HeartActivity.this.binding;
                    if (activityHeartBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding6 = null;
                    }
                    ViewKt.visible(activityHeartBinding6.b);
                    ActivityHeartBinding activityHeartBinding7 = HeartActivity.this.binding;
                    if (activityHeartBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding7 = null;
                    }
                    ViewKt.visible(activityHeartBinding7.g);
                } else {
                    ActivityHeartBinding activityHeartBinding8 = HeartActivity.this.binding;
                    if (activityHeartBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding8 = null;
                    }
                    ViewKt.gone(activityHeartBinding8.b);
                    ActivityHeartBinding activityHeartBinding9 = HeartActivity.this.binding;
                    if (activityHeartBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding9 = null;
                    }
                    ViewKt.gone(activityHeartBinding9.g);
                }
                ActivityHeartBinding activityHeartBinding10 = HeartActivity.this.binding;
                if (activityHeartBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHeartBinding5 = activityHeartBinding10;
                }
                activityHeartBinding5.o.setDateUtil(dateUtil);
                HeartActivity.this.getViewModel().showHeartRateDetail(dateUtil);
                HeartActivity.this.queryManualHeart(dateUtil);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HeartActivity.setupViews$lambda$6(function1, obj);
            }
        });
        LiveData<HeartActivityViewModel.HeartDetailUI> uiState = getViewModel().getUiState();
        final Function1<HeartActivityViewModel.HeartDetailUI, Unit> function12 = new Function1<HeartActivityViewModel.HeartDetailUI, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel.HeartDetailUI heartDetailUI) {
                invoke2(heartDetailUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HeartActivityViewModel.HeartDetailUI heartDetailUI) {
                ActivityHeartBinding activityHeartBinding5;
                ActivityHeartBinding activityHeartBinding6;
                ActivityHeartBinding activityHeartBinding7;
                ActivityHeartBinding activityHeartBinding8 = HeartActivity.this.binding;
                if (activityHeartBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHeartBinding8 = null;
                }
                HeartActivity heartActivity = HeartActivity.this;
                heartActivity.totalHeart = 0;
                heartActivity.totalIndex = 0;
                heartActivity.min = 300;
                heartActivity.max = 0;
                if (heartDetailUI.getListData().isEmpty()) {
                    activityHeartBinding8.j.dataInit(new int[]{0, 0, 0, 0, 0});
                    activityHeartBinding8.i.setData(new ArrayList(), heartDetailUI.getToday());
                    TextView textView6 = activityHeartBinding8.P;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String string6 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String str6 = String.format(string6, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    textView6.setText(str6);
                    TextView textView7 = activityHeartBinding8.Q;
                    String string7 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String str7 = String.format(string7, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    textView7.setText(str7);
                    TextView textView8 = activityHeartBinding8.R;
                    String string8 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    String str8 = String.format(string8, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    textView8.setText(str8);
                    TextView textView9 = activityHeartBinding8.S;
                    String string9 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    String str9 = String.format(string9, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    textView9.setText(str9);
                    TextView textView10 = activityHeartBinding8.T;
                    String string10 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    String str10 = String.format(string10, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                    textView10.setText(str10);
                    activityHeartBinding8.I.setText("--");
                    ActivityHeartBinding activityHeartBinding9 = heartActivity.binding;
                    if (activityHeartBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding9 = null;
                    }
                    activityHeartBinding9.k.setRightText("");
                    ActivityHeartBinding activityHeartBinding10 = heartActivity.binding;
                    if (activityHeartBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding10 = null;
                    }
                    activityHeartBinding10.A.setText("--");
                    ActivityHeartBinding activityHeartBinding11 = heartActivity.binding;
                    if (activityHeartBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding11 = null;
                    }
                    activityHeartBinding11.N.setText("--");
                    ActivityHeartBinding activityHeartBinding12 = heartActivity.binding;
                    if (activityHeartBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding5 = null;
                    } else {
                        activityHeartBinding5 = activityHeartBinding12;
                    }
                    activityHeartBinding5.L.setText("--");
                    return;
                }
                activityHeartBinding8.i.setData(heartDetailUI.getListData(), heartDetailUI.getToday());
                int min = 0;
                for (QHeartLineChartView.HeartDataBean heartDataBean : heartDetailUI.getListData()) {
                    if (heartDataBean.getValue() > 0) {
                        min = heartDataBean.getMin();
                    }
                }
                String strDayMinToStr = DateUtil.dayMinToStr(min);
                ActivityHeartBinding activityHeartBinding13 = heartActivity.binding;
                if (activityHeartBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHeartBinding13 = null;
                }
                activityHeartBinding13.k.setRightText(strDayMinToStr);
                int[] iArr = {0, 0, 0, 0, 0};
                for (QHeartLineChartView.HeartDataBean heartDataBean2 : heartDetailUI.getListData()) {
                    int value = heartDataBean2.getValue();
                    if (value < heartActivity.min) {
                        heartActivity.min = value;
                    }
                    if (value > heartActivity.max) {
                        heartActivity.max = value;
                    }
                    if (value > 0) {
                        heartActivity.totalIndex++;
                        heartActivity.totalHeart += value;
                    }
                    float f = value;
                    if (f >= heartActivity.maxHeart * 0.9f) {
                        iArr[0] = iArr[0] + heartDataBean2.getRange();
                    } else if (f >= heartActivity.maxHeart * 0.8f) {
                        iArr[1] = iArr[1] + heartDataBean2.getRange();
                    } else if (f >= heartActivity.maxHeart * 0.7f) {
                        iArr[2] = iArr[2] + heartDataBean2.getRange();
                    } else if (f >= heartActivity.maxHeart * 0.6f) {
                        iArr[3] = iArr[3] + heartDataBean2.getRange();
                    } else if (f >= heartActivity.maxHeart * 0.5f) {
                        iArr[4] = iArr[4] + heartDataBean2.getRange();
                    }
                }
                activityHeartBinding8.j.dataInit(iArr);
                if (iArr[0] > 0) {
                    TextView textView11 = activityHeartBinding8.P;
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.a;
                    String string11 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                    String str11 = String.format(string11, Arrays.copyOf(new Object[]{String.valueOf(iArr[0])}, 1));
                    Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                    textView11.setText(str11);
                } else {
                    TextView textView12 = activityHeartBinding8.P;
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.a;
                    String string12 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                    String str12 = String.format(string12, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                    textView12.setText(str12);
                }
                if (iArr[1] > 0) {
                    TextView textView13 = activityHeartBinding8.Q;
                    String string13 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                    String str13 = String.format(string13, Arrays.copyOf(new Object[]{String.valueOf(iArr[1])}, 1));
                    Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                    textView13.setText(str13);
                } else {
                    TextView textView14 = activityHeartBinding8.Q;
                    String string14 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                    String str14 = String.format(string14, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                    textView14.setText(str14);
                }
                if (iArr[2] > 0) {
                    TextView textView15 = activityHeartBinding8.R;
                    String string15 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                    String str15 = String.format(string15, Arrays.copyOf(new Object[]{String.valueOf(iArr[2])}, 1));
                    Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                    textView15.setText(str15);
                } else {
                    TextView textView16 = activityHeartBinding8.R;
                    String string16 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                    String str16 = String.format(string16, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
                    textView16.setText(str16);
                }
                if (iArr[3] > 0) {
                    TextView textView17 = activityHeartBinding8.S;
                    String string17 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                    String str17 = String.format(string17, Arrays.copyOf(new Object[]{String.valueOf(iArr[3])}, 1));
                    Intrinsics.checkNotNullExpressionValue(str17, "format(...)");
                    textView17.setText(str17);
                } else {
                    TextView textView18 = activityHeartBinding8.S;
                    String string18 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                    String str18 = String.format(string18, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str18, "format(...)");
                    textView18.setText(str18);
                }
                if (iArr[4] > 0) {
                    TextView textView19 = activityHeartBinding8.T;
                    String string19 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                    String str19 = String.format(string19, Arrays.copyOf(new Object[]{String.valueOf(iArr[4])}, 1));
                    Intrinsics.checkNotNullExpressionValue(str19, "format(...)");
                    textView19.setText(str19);
                } else {
                    TextView textView20 = activityHeartBinding8.T;
                    String string20 = heartActivity.getString(R.string.qc_text_100);
                    Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                    String str20 = String.format(string20, Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str20, "format(...)");
                    textView20.setText(str20);
                }
                if (heartActivity.totalIndex > 0) {
                    ActivityHeartBinding activityHeartBinding14 = heartActivity.binding;
                    if (activityHeartBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding14 = null;
                    }
                    activityHeartBinding14.A.setText(String.valueOf(MathKt.roundToInt((heartActivity.totalHeart * 1.0f) / heartActivity.totalIndex)));
                    ActivityHeartBinding activityHeartBinding15 = heartActivity.binding;
                    if (activityHeartBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding15 = null;
                    }
                    activityHeartBinding15.N.setText(String.valueOf(heartActivity.min));
                    ActivityHeartBinding activityHeartBinding16 = heartActivity.binding;
                    if (activityHeartBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHeartBinding7 = null;
                    } else {
                        activityHeartBinding7 = activityHeartBinding16;
                    }
                    activityHeartBinding7.L.setText(String.valueOf(heartActivity.max));
                    return;
                }
                ActivityHeartBinding activityHeartBinding17 = heartActivity.binding;
                if (activityHeartBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHeartBinding17 = null;
                }
                activityHeartBinding17.A.setText("--");
                ActivityHeartBinding activityHeartBinding18 = heartActivity.binding;
                if (activityHeartBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHeartBinding18 = null;
                }
                activityHeartBinding18.N.setText("--");
                ActivityHeartBinding activityHeartBinding19 = heartActivity.binding;
                if (activityHeartBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHeartBinding6 = null;
                } else {
                    activityHeartBinding6 = activityHeartBinding19;
                }
                activityHeartBinding6.L.setText("--");
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HeartActivity.setupViews$lambda$7(function12, obj);
            }
        });
        LiveData<HeartActivityViewModel.UserAge> age = getViewModel().getAge();
        final Function1<HeartActivityViewModel.UserAge, Unit> function13 = new Function1<HeartActivityViewModel.UserAge, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel.UserAge userAge) {
                invoke2(userAge);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HeartActivityViewModel.UserAge userAge) {
                HeartActivity.this.userAge = userAge.getAge();
                HeartActivity heartActivity = HeartActivity.this;
                heartActivity.maxHeart = 220 - heartActivity.userAge;
                HeartActivity.this.getViewModel().queryLastData();
            }
        };
        age.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HeartActivity.setupViews$lambda$8(function13, obj);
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
        ActivityHeartBinding activityHeartBinding5 = this.binding;
        if (activityHeartBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding5 = null;
        }
        activityHeartBinding5.k.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.setupViews.5
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) HeartActivity.this.dateUtil.getUnixTimestamp());
                HeartActivity heartActivity = HeartActivity.this;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(heartActivity, (Class<?>) HeartRateDataDetailActivity.class);
                intent.setFlags(1);
                intent.putExtras(bundle);
                for (Pair pair : arrayList) {
                    if (pair != null) {
                        String str6 = (String) pair.getFirst();
                        Object second = pair.getSecond();
                        if (second instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Number) second).intValue()), "putExtra(...)");
                        } else if (second instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Number) second).byteValue()), "putExtra(...)");
                        } else if (second instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Character) second).charValue()), "putExtra(...)");
                        } else if (second instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Number) second).shortValue()), "putExtra(...)");
                        } else if (second instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Boolean) second).booleanValue()), "putExtra(...)");
                        } else if (second instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Number) second).longValue()), "putExtra(...)");
                        } else if (second instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Number) second).floatValue()), "putExtra(...)");
                        } else if (second instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, ((Number) second).doubleValue()), "putExtra(...)");
                        } else if (second instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (String) second), "putExtra(...)");
                        } else if (second instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (CharSequence) second), "putExtra(...)");
                        } else if (second instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (Parcelable) second), "putExtra(...)");
                        } else if (second instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (boolean[]) second), "putExtra(...)");
                        } else if (second instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (byte[]) second), "putExtra(...)");
                        } else if (second instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (short[]) second), "putExtra(...)");
                        } else if (second instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (char[]) second), "putExtra(...)");
                        } else if (second instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (int[]) second), "putExtra(...)");
                        } else if (second instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (long[]) second), "putExtra(...)");
                        } else if (second instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (float[]) second), "putExtra(...)");
                        } else if (second instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (double[]) second), "putExtra(...)");
                        } else if (second instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (Bundle) second), "putExtra(...)");
                        } else if (second instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str6, (Parcelable) second), "putExtra(...)");
                        } else {
                            Unit unit = Unit.a;
                        }
                    }
                }
                heartActivity.startActivity(intent);
            }
        });
        LiveData<DeviceSetting> deviceSetting = getViewModel().getDeviceSetting();
        final Function1<DeviceSetting, Unit> function14 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.setupViews.6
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
                HeartActivity heartActivity = HeartActivity.this;
                Intrinsics.checkNotNull(deviceSetting2);
                heartActivity.deviceSetting = deviceSetting2;
                ActivityHeartBinding activityHeartBinding6 = HeartActivity.this.binding;
                ActivityHeartBinding activityHeartBinding7 = null;
                if (activityHeartBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHeartBinding6 = null;
                }
                activityHeartBinding6.p.setChecked(deviceSetting2.getHrDetection());
                int hrInterval = deviceSetting2.getHrInterval();
                ActivityHeartBinding activityHeartBinding8 = HeartActivity.this.binding;
                if (activityHeartBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHeartBinding7 = activityHeartBinding8;
                }
                QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = activityHeartBinding7.p;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                String string6 = HeartActivity.this.getString(R.string.qc_text_6666056);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String str6 = String.format(string6, Arrays.copyOf(new Object[]{Integer.valueOf(hrInterval)}, 1));
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                qSettingItemTitleSubTitleSystem.setLeftSubText(str6);
            }
        };
        deviceSetting.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HeartActivity.setupViews$lambda$9(function14, obj);
            }
        });
        ActivityHeartBinding activityHeartBinding6 = this.binding;
        if (activityHeartBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding6 = null;
        }
        activityHeartBinding6.p.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.q6.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HeartActivity.setupViews$lambda$10(this.a, compoundButton, z);
            }
        });
        ActivityHeartBinding activityHeartBinding7 = this.binding;
        if (activityHeartBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding7 = null;
        }
        activityHeartBinding7.p.setSubTitleClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartActivity.setupViews$lambda$11(this.a, view);
            }
        });
        ActivityHeartBinding activityHeartBinding8 = this.binding;
        if (activityHeartBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHeartBinding8 = null;
        }
        activityHeartBinding8.J.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartActivity.setupViews$lambda$13(this.a, view);
            }
        });
        ActivityHeartBinding activityHeartBinding9 = this.binding;
        if (activityHeartBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHeartBinding2 = activityHeartBinding9;
        }
        activityHeartBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartActivity.setupViews$lambda$14(this.a, view);
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivity.setupViews.11
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivity heartActivity) {
                invoke2(heartActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(HeartRateDetailRepository.INSTANCE.getGetInstance().calendarHeartDetail(new DateUtil().getYear(), new DateUtil().getMonth()));
            }
        });
    }
}
