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
import androidx.core.widget.NestedScrollView;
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
import com.qcwireless.smart.databinding.ActivityHrvBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.entity.HRVManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QHrvLineChartView;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.heart.HrvActivity;
import com.qcwireless.smart.ui.home.heart.HrvActivityViewModel;
import com.qcwireless.smart.ui.home.heart.adapter.ManualHrvDetailAdapter;
import com.qcwireless.smart.ui.home.heart.bean.HeartRateDetailBean;
import java.io.Serializable;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001jB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u00100\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010+R\u0016\u00102\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010+R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010@\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR.\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010(R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HrvActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "secondsDown", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onStop", "Lcom/qcwireless/smart/databinding/ActivityHrvBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityHrvBinding;", "binding", "Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel;", "viewModel", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "", "d", "I", "totalHrv", "e", "minHrv", "f", "maxHrv", "g", "totalIndex", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHrvDetailAdapter;", "h", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHrvDetailAdapter;", "adapter", "", "i", "Z", "startMeasure", "j", "getHrvValue", "()I", "setHrvValue", "(I)V", "hrvValue", "Landroid/view/animation/ScaleAnimation;", "k", "Landroid/view/animation/ScaleAnimation;", "animation", "Landroid/view/animation/AlphaAnimation;", "l", "Landroid/view/animation/AlphaAnimation;", "alphaAnimation", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "m", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Landroid/os/CountDownTimer;", "n", "Landroid/os/CountDownTimer;", "countDownTimer", "o", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "p", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "q", "clickDate", "Landroid/os/Handler;", "r", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "s", "Ljava/lang/Runnable;", "getHeartRunnable", "()Ljava/lang/Runnable;", "setHeartRunnable", "(Ljava/lang/Runnable;)V", "heartRunnable", "CalendarSelectListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvActivity.kt\ncom/qcwireless/smart/ui/home/heart/HrvActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,669:1\n54#2,3:670\n16#3,9:673\n25#3,2:683\n86#3,38:685\n27#3:723\n16#3,9:724\n25#3,2:734\n86#3,38:736\n27#3:774\n1#4:682\n1#4:733\n*S KotlinDebug\n*F\n+ 1 HrvActivity.kt\ncom/qcwireless/smart/ui/home/heart/HrvActivity\n*L\n65#1:670,3\n107#1:673,9\n107#1:683,2\n107#1:685,38\n107#1:723\n351#1:724,9\n351#1:734,2\n351#1:736,38\n351#1:774\n107#1:682\n351#1:733\n*E\n"})
public final class HrvActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityHrvBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int totalHrv;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int minHrv;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int maxHrv;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ManualHrvDetailAdapter adapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int hrvValue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ScaleAnimation animation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public AlphaAnimation alphaAnimation;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Map map;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public DateUtil clickDate;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Runnable heartRunnable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HrvActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/heart/HrvActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = HrvActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final HrvActivity hrvActivity = HrvActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HrvActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HrvActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        hrvActivity.clickDate = dateUtil;
                        ActivityHrvBinding activityHrvBinding = null;
                        if (dateUtil.futureDate()) {
                            String string = hrvActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            return;
                        }
                        hrvActivity.date = dateUtil;
                        hrvActivity.clickDate = dateUtil;
                        ActivityHrvBinding activityHrvBinding2 = hrvActivity.binding;
                        if (activityHrvBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHrvBinding2 = null;
                        }
                        activityHrvBinding2.o.setDateUtil(hrvActivity.clickDate);
                        hrvActivity.getViewModel().queryPressureByDate(hrvActivity.clickDate);
                        HrvActivity hrvActivity2 = hrvActivity;
                        hrvActivity2.queryManualPressure(hrvActivity2.clickDate);
                        if (hrvActivity.date.isToday()) {
                            ActivityHrvBinding activityHrvBinding3 = hrvActivity.binding;
                            if (activityHrvBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding3 = null;
                            }
                            ViewKt.visible(activityHrvBinding3.b);
                            ActivityHrvBinding activityHrvBinding4 = hrvActivity.binding;
                            if (activityHrvBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityHrvBinding = activityHrvBinding4;
                            }
                            ViewKt.visible(activityHrvBinding.g);
                            return;
                        }
                        ActivityHrvBinding activityHrvBinding5 = hrvActivity.binding;
                        if (activityHrvBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHrvBinding5 = null;
                        }
                        ViewKt.gone(activityHrvBinding5.b);
                        ActivityHrvBinding activityHrvBinding6 = hrvActivity.binding;
                        if (activityHrvBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityHrvBinding = activityHrvBinding6;
                        }
                        ViewKt.gone(activityHrvBinding.g);
                    }
                });
            }
        }
    }

    public HrvActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HrvActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.heart.HrvActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HrvActivityViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(HrvActivityViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
        this.minHrv = 200;
        this.hrvValue = 152;
        this.map = new HashMap();
        this.clickDate = new DateUtil();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.q6.w
            @Override // java.lang.Runnable
            public final void run() {
                HrvActivity.heartRunnable$lambda$13(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HrvActivityViewModel getViewModel() {
        return (HrvActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$13(HrvActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        ActivityHrvBinding activityHrvBinding = this$0.binding;
        if (activityHrvBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding = null;
        }
        activityHrvBinding.b.setText(this$0.getString(R.string.qc_text_76660010));
        ActivityHrvBinding activityHrvBinding2 = this$0.binding;
        if (activityHrvBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding2 = null;
        }
        activityHrvBinding2.l.clearAnimation();
        ActivityHrvBinding activityHrvBinding3 = this$0.binding;
        if (activityHrvBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding3 = null;
        }
        activityHrvBinding3.G.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        DateUtil dateUtil = new DateUtil();
        ActivityHrvBinding activityHrvBinding4 = this$0.binding;
        if (activityHrvBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding4 = null;
        }
        activityHrvBinding4.K.setText(dateUtil.getY_M_D_H_M_S());
        ActivityHrvBinding activityHrvBinding5 = this$0.binding;
        if (activityHrvBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding5 = null;
        }
        activityHrvBinding5.G.setText(String.valueOf(this$0.hrvValue));
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHrv((byte) this$0.hrvValue), null);
        HRVRepository.INSTANCE.getGetInstance().saveManualPressure(dateUtil.getUnixTimestamp(), this$0.hrvValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryManualPressure(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<HrvActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.queryManualPressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HrvActivity hrvActivity) {
                invoke2(hrvActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HrvActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<HRVManualEntity> listQueryManualPressure = HRVRepository.INSTANCE.getGetInstance().queryManualPressure(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                Iterator<T> it = listQueryManualPressure.iterator();
                while (it.hasNext()) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new HeartRateDetailBean(r1.getTimestamp(), ((HRVManualEntity) it.next()).getPressure()));
                }
                final DateUtil dateUtil = date;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<HrvActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.queryManualPressure.1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HrvActivity hrvActivity) {
                        invoke2(hrvActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HrvActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualHrvDetailAdapter manualHrvDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() != 0) {
                            ActivityHrvBinding activityHrvBinding = ktxRunOnUi.binding;
                            if (activityHrvBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding = null;
                            }
                            ViewKt.gone(activityHrvBinding.R);
                            ActivityHrvBinding activityHrvBinding2 = ktxRunOnUi.binding;
                            if (activityHrvBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding2 = null;
                            }
                            ViewKt.visible(activityHrvBinding2.r);
                            ActivityHrvBinding activityHrvBinding3 = ktxRunOnUi.binding;
                            if (activityHrvBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding3 = null;
                            }
                            ViewKt.visible(activityHrvBinding3.q);
                        } else if (dateUtil.isToday()) {
                            ActivityHrvBinding activityHrvBinding4 = ktxRunOnUi.binding;
                            if (activityHrvBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding4 = null;
                            }
                            ViewKt.visible(activityHrvBinding4.q);
                            ActivityHrvBinding activityHrvBinding5 = ktxRunOnUi.binding;
                            if (activityHrvBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding5 = null;
                            }
                            ViewKt.gone(activityHrvBinding5.r);
                            ActivityHrvBinding activityHrvBinding6 = ktxRunOnUi.binding;
                            if (activityHrvBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding6 = null;
                            }
                            ViewKt.visible(activityHrvBinding6.R);
                        } else {
                            ActivityHrvBinding activityHrvBinding7 = ktxRunOnUi.binding;
                            if (activityHrvBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding7 = null;
                            }
                            ViewKt.gone(activityHrvBinding7.r);
                            ActivityHrvBinding activityHrvBinding8 = ktxRunOnUi.binding;
                            if (activityHrvBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding8 = null;
                            }
                            ViewKt.gone(activityHrvBinding8.R);
                            ActivityHrvBinding activityHrvBinding9 = ktxRunOnUi.binding;
                            if (activityHrvBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding9 = null;
                            }
                            ViewKt.gone(activityHrvBinding9.q);
                        }
                        ManualHrvDetailAdapter manualHrvDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualHrvDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualHrvDetailAdapter = manualHrvDetailAdapter2;
                        }
                        manualHrvDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.secondsDown.1
            {
                super(75000L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                if (((int) (p0 / ((long) 500))) % 2 == 0) {
                    final HrvActivity hrvActivity = HrvActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC09761, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$secondsDown$1$onTick$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HrvActivity.CountDownTimerC09761 countDownTimerC09761) {
                            invoke2(countDownTimerC09761);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HrvActivity.CountDownTimerC09761 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityHrvBinding activityHrvBinding = hrvActivity.binding;
                            if (activityHrvBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding = null;
                            }
                            activityHrvBinding.G.setText("--");
                        }
                    });
                } else {
                    final HrvActivity hrvActivity2 = HrvActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC09761, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$secondsDown$1$onTick$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HrvActivity.CountDownTimerC09761 countDownTimerC09761) {
                            invoke2(countDownTimerC09761);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HrvActivity.CountDownTimerC09761 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityHrvBinding activityHrvBinding = hrvActivity2.binding;
                            if (activityHrvBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityHrvBinding = null;
                            }
                            activityHrvBinding.G.setText("-");
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(HrvActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) HrvGuideActivity.class);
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
    public static final void setupViews$lambda$11(HrvActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this$0.date.getUnixTimestamp());
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) HrvAPPDataDetailActivity.class);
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
    public static final void setupViews$lambda$12(final HrvActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityHrvBinding activityHrvBinding = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityHrvBinding activityHrvBinding2 = this$0.binding;
        if (activityHrvBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding2 = null;
        }
        activityHrvBinding2.G.setText("--");
        ActivityHrvBinding activityHrvBinding3 = this$0.binding;
        if (activityHrvBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding3 = null;
        }
        activityHrvBinding3.K.setText("");
        ActivityHrvBinding activityHrvBinding4 = this$0.binding;
        if (activityHrvBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding4 = null;
        }
        ImageView imageView = activityHrvBinding4.l;
        ScaleAnimation scaleAnimation = this$0.animation;
        if (scaleAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation = null;
        }
        imageView.startAnimation(scaleAnimation);
        ActivityHrvBinding activityHrvBinding5 = this$0.binding;
        if (activityHrvBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding5 = null;
        }
        TextView textView = activityHrvBinding5.G;
        AlphaAnimation alphaAnimation = this$0.alphaAnimation;
        if (alphaAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
            alphaAnimation = null;
        }
        textView.startAnimation(alphaAnimation);
        if (!this$0.startMeasure) {
            this$0.startMeasure = true;
            this$0.secondsDown();
            ActivityHrvBinding activityHrvBinding6 = this$0.binding;
            if (activityHrvBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityHrvBinding = activityHrvBinding6;
            }
            activityHrvBinding.b.setText(this$0.getString(R.string.qc_text_76660011));
            CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 10), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$setupViews$10$1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                    Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                    ActivityHrvBinding activityHrvBinding7 = null;
                    if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 10) {
                        if (resultEntity.getValue() > 0) {
                            this.a.setHrvValue(resultEntity.getValue());
                            if (this.a.startMeasure) {
                                ActivityHrvBinding activityHrvBinding8 = this.a.binding;
                                if (activityHrvBinding8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityHrvBinding8 = null;
                                }
                                activityHrvBinding8.G.setText(String.valueOf(this.a.getHrvValue()));
                                XLog.i(Integer.valueOf(resultEntity.getValue()));
                                CountDownTimer countDownTimer = this.a.countDownTimer;
                                if (countDownTimer == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                                    countDownTimer = null;
                                }
                                countDownTimer.cancel();
                                ActivityHrvBinding activityHrvBinding9 = this.a.binding;
                                if (activityHrvBinding9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    activityHrvBinding7 = activityHrvBinding9;
                                }
                                activityHrvBinding7.G.clearAnimation();
                                this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                                this.a.handler.postDelayed(this.a.getHeartRunnable(), 1000L);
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
                            final HrvActivity hrvActivity = this.a;
                            wearingDetectionDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$setupViews$10$1$onDataResponse$1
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
                                    HrvActivity hrvActivity2 = hrvActivity;
                                    ArrayList<Pair> arrayList = new ArrayList();
                                    Intent intent = new Intent(hrvActivity2, (Class<?>) RevisionActivity.class);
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
                                    hrvActivity2.startActivity(intent);
                                }
                            });
                        }
                    }
                    this.a.startMeasure = false;
                    ActivityHrvBinding activityHrvBinding10 = this.a.binding;
                    if (activityHrvBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding10 = null;
                    }
                    activityHrvBinding10.l.clearAnimation();
                    ActivityHrvBinding activityHrvBinding11 = this.a.binding;
                    if (activityHrvBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding11 = null;
                    }
                    activityHrvBinding11.G.clearAnimation();
                    CountDownTimer countDownTimer2 = this.a.countDownTimer;
                    if (countDownTimer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                        countDownTimer2 = null;
                    }
                    countDownTimer2.cancel();
                    ActivityHrvBinding activityHrvBinding12 = this.a.binding;
                    if (activityHrvBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding12 = null;
                    }
                    activityHrvBinding12.b.setText(this.a.getString(R.string.qc_text_76660010));
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                    if (resultEntity.getErrCode() != 0) {
                        this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                        ActivityHrvBinding activityHrvBinding13 = this.a.binding;
                        if (activityHrvBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHrvBinding13 = null;
                        }
                        activityHrvBinding13.G.setText("--");
                        ActivityHrvBinding activityHrvBinding14 = this.a.binding;
                        if (activityHrvBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityHrvBinding7 = activityHrvBinding14;
                        }
                        activityHrvBinding7.K.setText("");
                    }
                }
            });
            this$0.handler.removeCallbacks(this$0.heartRunnable);
            this$0.handler.postDelayed(this$0.heartRunnable, 80000L);
            return;
        }
        this$0.startMeasure = false;
        ActivityHrvBinding activityHrvBinding7 = this$0.binding;
        if (activityHrvBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding7 = null;
        }
        activityHrvBinding7.b.setText(this$0.getString(R.string.qc_text_76660010));
        this$0.handler.removeCallbacks(this$0.heartRunnable);
        ActivityHrvBinding activityHrvBinding8 = this$0.binding;
        if (activityHrvBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding8 = null;
        }
        activityHrvBinding8.l.clearAnimation();
        ActivityHrvBinding activityHrvBinding9 = this$0.binding;
        if (activityHrvBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding9 = null;
        }
        activityHrvBinding9.G.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHrv((byte) 0), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$3(HrvActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCalendarDialog(this$0, this$0.map, this$0.clickDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$4(HrvActivity this$0, QHrvLineChartView.HeartDataBean heartDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (heartDataBean == null) {
            XLog.i("-----");
            return;
        }
        ActivityHrvBinding activityHrvBinding = this$0.binding;
        ActivityHrvBinding activityHrvBinding2 = null;
        if (activityHrvBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding = null;
        }
        activityHrvBinding.I.setText(DateUtil.dayMinToStr(heartDataBean.getMin()));
        if (heartDataBean.getValue() > 0) {
            ActivityHrvBinding activityHrvBinding3 = this$0.binding;
            if (activityHrvBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityHrvBinding2 = activityHrvBinding3;
            }
            activityHrvBinding2.L.setText(String.valueOf(heartDataBean.getValue()));
            return;
        }
        ActivityHrvBinding activityHrvBinding4 = this$0.binding;
        if (activityHrvBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHrvBinding2 = activityHrvBinding4;
        }
        activityHrvBinding2.L.setText("--");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7(HrvActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityHrvBinding activityHrvBinding = this$0.binding;
        ActivityHrvBinding activityHrvBinding2 = null;
        if (activityHrvBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding = null;
        }
        if (activityHrvBinding.p.getTextLines() == 2) {
            ActivityHrvBinding activityHrvBinding3 = this$0.binding;
            if (activityHrvBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHrvBinding3 = null;
            }
            activityHrvBinding3.p.startAnim(180.0f);
            ActivityHrvBinding activityHrvBinding4 = this$0.binding;
            if (activityHrvBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityHrvBinding2 = activityHrvBinding4;
            }
            activityHrvBinding2.p.setTextLines(20);
            return;
        }
        ActivityHrvBinding activityHrvBinding5 = this$0.binding;
        if (activityHrvBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding5 = null;
        }
        activityHrvBinding5.p.startAnim(360.0f);
        ActivityHrvBinding activityHrvBinding6 = this$0.binding;
        if (activityHrvBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHrvBinding2 = activityHrvBinding6;
        }
        activityHrvBinding2.p.setTextLines(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$9(HrvActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityHrvBinding activityHrvBinding = this$0.binding;
            if (activityHrvBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHrvBinding = null;
            }
            QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = activityHrvBinding.p;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemTitleSubTitleSystem.setChecked(deviceSetting2.getHrvEnable());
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
            deviceSetting3.setHrvEnable(z);
            HrvActivityViewModel viewModel = this$0.getViewModel();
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final HrvActivity hrvActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C09771, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HrvActivity.C09771 c09771) {
                        invoke2(c09771);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HrvActivity.C09771 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        hrvActivity.setMap(HRVRepository.INSTANCE.getGetInstance().calendarPressure(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(hrvActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.q6.v
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                HrvActivity.showCalendarDialog$lambda$14(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$14(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, HrvActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<HrvActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HrvActivity hrvActivity) {
                invoke2(hrvActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HrvActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(HRVRepository.INSTANCE.getGetInstance().calendarPressure(i, i2));
                calendarView.setSchemeDate(ktxRunOnBgSingle.getMap());
            }
        });
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    public final int getHrvValue() {
        return this.hrvValue;
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityHrvBinding activityHrvBindingInflate = ActivityHrvBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityHrvBindingInflate, "inflate(...)");
        this.binding = activityHrvBindingInflate;
        if (activityHrvBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBindingInflate = null;
        }
        NestedScrollView root = activityHrvBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof ManualRefreshEvent) {
            queryManualPressure(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityHrvBinding activityHrvBinding = this.binding;
        if (activityHrvBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding = null;
        }
        activityHrvBinding.b.setText(getString(R.string.qc_text_76660010));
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
                ActivityHrvBinding activityHrvBinding = this.binding;
                if (activityHrvBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding = null;
                }
                activityHrvBinding.G.setText("--");
                ActivityHrvBinding activityHrvBinding2 = this.binding;
                if (activityHrvBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding2 = null;
                }
                activityHrvBinding2.G.clearAnimation();
                ActivityHrvBinding activityHrvBinding3 = this.binding;
                if (activityHrvBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding3 = null;
                }
                activityHrvBinding3.l.clearAnimation();
                CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHrv((byte) 0), null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setHeartRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.heartRunnable = runnable;
    }

    public final void setHrvValue(int i) {
        this.hrvValue = i;
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityHrvBinding activityHrvBinding = this.binding;
        ActivityHrvBinding activityHrvBinding2 = null;
        if (activityHrvBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding = null;
        }
        setStatusBarBackground(R.color.heart_bg);
        ViewKt.gone(activityHrvBinding.s.b);
        activityHrvBinding.s.h.setText(getString(R.string.qc_text_8060));
        ViewKt.visible(activityHrvBinding.s.g);
        activityHrvBinding.s.g.setBackgroundResource(R.mipmap.app_desp);
        activityHrvBinding.s.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvActivity.setupViews$lambda$1$lambda$0(this.a, view);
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
        getViewModel().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        this.adapter = new ManualHrvDetailAdapter(this, getViewModel().getManualList());
        ActivityHrvBinding activityHrvBinding3 = this.binding;
        if (activityHrvBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding3 = null;
        }
        activityHrvBinding3.r.setLayoutManager(new LinearLayoutManager(getActivity()));
        ActivityHrvBinding activityHrvBinding4 = this.binding;
        if (activityHrvBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding4 = null;
        }
        RecyclerView recyclerView = activityHrvBinding4.r;
        ManualHrvDetailAdapter manualHrvDetailAdapter = this.adapter;
        if (manualHrvDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            manualHrvDetailAdapter = null;
        }
        recyclerView.setAdapter(manualHrvDetailAdapter);
        LiveData<HrvActivityViewModel.HrvUI> uiState = getViewModel().getUiState();
        final Function1<HrvActivityViewModel.HrvUI, Unit> function1 = new Function1<HrvActivityViewModel.HrvUI, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HrvActivityViewModel.HrvUI hrvUI) {
                invoke2(hrvUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HrvActivityViewModel.HrvUI hrvUI) {
                ActivityHrvBinding activityHrvBinding5 = HrvActivity.this.binding;
                ActivityHrvBinding activityHrvBinding6 = null;
                if (activityHrvBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding5 = null;
                }
                activityHrvBinding5.i.setData(hrvUI.getData(), hrvUI.getToday());
                int i = 0;
                HrvActivity.this.totalIndex = 0;
                HrvActivity.this.totalHrv = 0;
                HrvActivity.this.minHrv = 200;
                HrvActivity.this.maxHrv = 0;
                List<QHrvLineChartView.HeartDataBean> data = hrvUI.getData();
                HrvActivity hrvActivity = HrvActivity.this;
                int min = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                for (QHrvLineChartView.HeartDataBean heartDataBean : data) {
                    if (heartDataBean.getValue() > 0) {
                        min = heartDataBean.getMin();
                    }
                    if (heartDataBean.getValue() < hrvActivity.minHrv) {
                        hrvActivity.minHrv = heartDataBean.getValue();
                    }
                    if (heartDataBean.getValue() > hrvActivity.maxHrv) {
                        hrvActivity.maxHrv = heartDataBean.getValue();
                    }
                    hrvActivity.totalHrv += heartDataBean.getValue();
                    if (heartDataBean.getValue() > 101) {
                        i2++;
                    } else {
                        int value = heartDataBean.getValue();
                        if (61 > value || value >= 102) {
                            int value2 = heartDataBean.getValue();
                            if (31 > value2 || value2 >= 61) {
                                int value3 = heartDataBean.getValue();
                                if (value3 >= 0 && value3 < 31) {
                                    i4++;
                                }
                            } else {
                                i5++;
                            }
                        } else {
                            i3++;
                        }
                    }
                    if (heartDataBean.getValue() > 0) {
                        hrvActivity.totalIndex++;
                    }
                }
                String strDayMinToStr = DateUtil.dayMinToStr(min);
                ActivityHrvBinding activityHrvBinding7 = HrvActivity.this.binding;
                if (activityHrvBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding7 = null;
                }
                activityHrvBinding7.k.setRightText(strDayMinToStr);
                if (hrvUI.getData().isEmpty()) {
                    int[] iArr = {0, 0, 0, 0, 0};
                    ActivityHrvBinding activityHrvBinding8 = HrvActivity.this.binding;
                    if (activityHrvBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding8 = null;
                    }
                    activityHrvBinding8.j.dataHrvInit(iArr);
                    ActivityHrvBinding activityHrvBinding9 = HrvActivity.this.binding;
                    if (activityHrvBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding9 = null;
                    }
                    activityHrvBinding9.i.setData(new ArrayList(), hrvUI.getToday());
                    ActivityHrvBinding activityHrvBinding10 = HrvActivity.this.binding;
                    if (activityHrvBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding10 = null;
                    }
                    activityHrvBinding10.k.setRightText("");
                    ActivityHrvBinding activityHrvBinding11 = HrvActivity.this.binding;
                    if (activityHrvBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding11 = null;
                    }
                    activityHrvBinding11.S.setText("0%");
                    ActivityHrvBinding activityHrvBinding12 = HrvActivity.this.binding;
                    if (activityHrvBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding12 = null;
                    }
                    activityHrvBinding12.T.setText("0%");
                    ActivityHrvBinding activityHrvBinding13 = HrvActivity.this.binding;
                    if (activityHrvBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding13 = null;
                    }
                    activityHrvBinding13.V.setText("0%");
                    ActivityHrvBinding activityHrvBinding14 = HrvActivity.this.binding;
                    if (activityHrvBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding14 = null;
                    }
                    activityHrvBinding14.W.setText("0%");
                    ActivityHrvBinding activityHrvBinding15 = HrvActivity.this.binding;
                    if (activityHrvBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding15 = null;
                    }
                    activityHrvBinding15.E.setText("--");
                    ActivityHrvBinding activityHrvBinding16 = HrvActivity.this.binding;
                    if (activityHrvBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding16 = null;
                    }
                    activityHrvBinding16.Q.setText("--");
                    ActivityHrvBinding activityHrvBinding17 = HrvActivity.this.binding;
                    if (activityHrvBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHrvBinding6 = activityHrvBinding17;
                    }
                    activityHrvBinding6.O.setText("--");
                    return;
                }
                if (HrvActivity.this.totalIndex > 0) {
                    ActivityHrvBinding activityHrvBinding18 = HrvActivity.this.binding;
                    if (activityHrvBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding18 = null;
                    }
                    activityHrvBinding18.E.setText(String.valueOf(HrvActivity.this.totalHrv / HrvActivity.this.totalIndex));
                    ActivityHrvBinding activityHrvBinding19 = HrvActivity.this.binding;
                    if (activityHrvBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding19 = null;
                    }
                    activityHrvBinding19.Q.setText(String.valueOf(HrvActivity.this.minHrv));
                    ActivityHrvBinding activityHrvBinding20 = HrvActivity.this.binding;
                    if (activityHrvBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding20 = null;
                    }
                    activityHrvBinding20.O.setText(String.valueOf(HrvActivity.this.maxHrv));
                } else {
                    ActivityHrvBinding activityHrvBinding21 = HrvActivity.this.binding;
                    if (activityHrvBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding21 = null;
                    }
                    activityHrvBinding21.E.setText("--");
                    ActivityHrvBinding activityHrvBinding22 = HrvActivity.this.binding;
                    if (activityHrvBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding22 = null;
                    }
                    activityHrvBinding22.Q.setText("--");
                    ActivityHrvBinding activityHrvBinding23 = HrvActivity.this.binding;
                    if (activityHrvBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding23 = null;
                    }
                    activityHrvBinding23.O.setText("--");
                }
                int[] iArr2 = {0, 0, 0, 0, 0};
                iArr2[0] = i4;
                iArr2[1] = i5;
                iArr2[2] = i3;
                iArr2[3] = i2;
                int i6 = i4 + i5 + i3 + i2;
                if (i6 > 0) {
                    float f = i6;
                    float f2 = (i4 * 1.0f) / f;
                    float f3 = (i5 * 1.0f) / f;
                    float f4 = (i3 * 1.0f) / f;
                    float f5 = 100;
                    int i7 = (int) (f2 * f5);
                    int i8 = (int) (f3 * f5);
                    int i9 = (int) (f4 * f5);
                    int i10 = ((100 - i7) - i8) - i9;
                    if (i10 >= 0) {
                        i = i10;
                    } else if (i7 >= i8 && i7 >= i9) {
                        i7 += i10;
                    } else if (i8 >= i9) {
                        i8 += i10;
                    } else {
                        i9 += i10;
                    }
                    ActivityHrvBinding activityHrvBinding24 = HrvActivity.this.binding;
                    if (activityHrvBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding24 = null;
                    }
                    activityHrvBinding24.j.dataHrvInit(iArr2);
                    ActivityHrvBinding activityHrvBinding25 = HrvActivity.this.binding;
                    if (activityHrvBinding25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding25 = null;
                    }
                    activityHrvBinding25.S.setText(i7 + "%");
                    ActivityHrvBinding activityHrvBinding26 = HrvActivity.this.binding;
                    if (activityHrvBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding26 = null;
                    }
                    activityHrvBinding26.T.setText(i8 + "%");
                    ActivityHrvBinding activityHrvBinding27 = HrvActivity.this.binding;
                    if (activityHrvBinding27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding27 = null;
                    }
                    activityHrvBinding27.V.setText(i9 + "%");
                    ActivityHrvBinding activityHrvBinding28 = HrvActivity.this.binding;
                    if (activityHrvBinding28 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHrvBinding6 = activityHrvBinding28;
                    }
                    activityHrvBinding6.W.setText(i + "%");
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HrvActivity.setupViews$lambda$2(function1, obj);
            }
        });
        getViewModel().queryLastData();
        final ActivityHrvBinding activityHrvBinding5 = this.binding;
        if (activityHrvBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding5 = null;
        }
        activityHrvBinding5.o.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity$setupViews$3$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                activityHrvBinding5.o.setDateUtil(dateUtil);
                this.getViewModel().queryPressureByDate(dateUtil);
                this.date = dateUtil;
                this.clickDate = dateUtil;
                this.queryManualPressure(dateUtil);
                ActivityHrvBinding activityHrvBinding6 = null;
                if (!this.date.isToday()) {
                    ViewKt.gone(activityHrvBinding5.b);
                    ActivityHrvBinding activityHrvBinding7 = this.binding;
                    if (activityHrvBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHrvBinding6 = activityHrvBinding7;
                    }
                    ViewKt.gone(activityHrvBinding6.g);
                    return;
                }
                ActivityHrvBinding activityHrvBinding8 = this.binding;
                if (activityHrvBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding8 = null;
                }
                ViewKt.visible(activityHrvBinding8.b);
                ActivityHrvBinding activityHrvBinding9 = this.binding;
                if (activityHrvBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHrvBinding6 = activityHrvBinding9;
                }
                ViewKt.visible(activityHrvBinding6.g);
            }
        });
        activityHrvBinding5.o.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvActivity.setupViews$lambda$5$lambda$3(this.a, view);
            }
        });
        ActivityHrvBinding activityHrvBinding6 = this.binding;
        if (activityHrvBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding6 = null;
        }
        activityHrvBinding6.i.setSelectedListener(new QHrvLineChartView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.q6.z
            @Override // com.qcwireless.smart.ui.base.view.QHrvLineChartView.OnSelectedListener
            public final void onSelected(QHrvLineChartView.HeartDataBean heartDataBean) {
                HrvActivity.setupViews$lambda$5$lambda$4(this.a, heartDataBean);
            }
        });
        LiveData<DeviceSetting> deviceSetting = getViewModel().getDeviceSetting();
        final Function1<DeviceSetting, Unit> function12 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.setupViews.4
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
                HrvActivity hrvActivity = HrvActivity.this;
                Intrinsics.checkNotNull(deviceSetting2);
                hrvActivity.deviceSetting = deviceSetting2;
                ActivityHrvBinding activityHrvBinding7 = HrvActivity.this.binding;
                if (activityHrvBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding7 = null;
                }
                activityHrvBinding7.p.setChecked(deviceSetting2.getHrvEnable());
            }
        };
        deviceSetting.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HrvActivity.setupViews$lambda$6(function12, obj);
            }
        });
        ActivityHrvBinding activityHrvBinding7 = this.binding;
        if (activityHrvBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding7 = null;
        }
        activityHrvBinding7.p.setSubTitleClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvActivity.setupViews$lambda$7(this.a, view);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function13 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.setupViews.6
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
                ActivityHrvBinding activityHrvBinding8 = HrvActivity.this.binding;
                ActivityHrvBinding activityHrvBinding9 = null;
                if (activityHrvBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding8 = null;
                }
                QDateSwitchView qDateSwitchView = activityHrvBinding8.o;
                Intrinsics.checkNotNull(dateUtil);
                qDateSwitchView.setDateUtil(dateUtil);
                XLog.i(dateUtil.getY_M_D());
                HrvActivity.this.getViewModel().queryPressureByDate(dateUtil);
                HrvActivity.this.queryManualPressure(dateUtil);
                HrvActivity.this.date = dateUtil;
                if (HrvActivity.this.date.isToday()) {
                    ActivityHrvBinding activityHrvBinding10 = HrvActivity.this.binding;
                    if (activityHrvBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHrvBinding10 = null;
                    }
                    ViewKt.visible(activityHrvBinding10.b);
                    ActivityHrvBinding activityHrvBinding11 = HrvActivity.this.binding;
                    if (activityHrvBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHrvBinding9 = activityHrvBinding11;
                    }
                    ViewKt.visible(activityHrvBinding9.g);
                    return;
                }
                ActivityHrvBinding activityHrvBinding12 = HrvActivity.this.binding;
                if (activityHrvBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHrvBinding12 = null;
                }
                ViewKt.gone(activityHrvBinding12.b);
                ActivityHrvBinding activityHrvBinding13 = HrvActivity.this.binding;
                if (activityHrvBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityHrvBinding9 = activityHrvBinding13;
                }
                ViewKt.gone(activityHrvBinding9.g);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HrvActivity.setupViews$lambda$8(function13, obj);
            }
        });
        ActivityHrvBinding activityHrvBinding8 = this.binding;
        if (activityHrvBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding8 = null;
        }
        activityHrvBinding8.p.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.q6.d0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HrvActivity.setupViews$lambda$9(this.a, compoundButton, z);
            }
        });
        ActivityHrvBinding activityHrvBinding9 = this.binding;
        if (activityHrvBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding9 = null;
        }
        activityHrvBinding9.k.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.setupViews.8
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) HrvActivity.this.date.getUnixTimestamp());
                HrvActivity hrvActivity = HrvActivity.this;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(hrvActivity, (Class<?>) HrvDataDetailActivity.class);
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
                hrvActivity.startActivity(intent);
            }
        });
        ActivityHrvBinding activityHrvBinding10 = this.binding;
        if (activityHrvBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHrvBinding10 = null;
        }
        activityHrvBinding10.M.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvActivity.setupViews$lambda$11(this.a, view);
            }
        });
        ActivityHrvBinding activityHrvBinding11 = this.binding;
        if (activityHrvBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHrvBinding2 = activityHrvBinding11;
        }
        activityHrvBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvActivity.setupViews$lambda$12(this.a, view);
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HrvActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivity.setupViews.11
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HrvActivity hrvActivity) {
                invoke2(hrvActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HrvActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(HRVRepository.INSTANCE.getGetInstance().calendarPressure(new DateUtil().getYear(), new DateUtil().getMonth()));
            }
        });
    }
}
