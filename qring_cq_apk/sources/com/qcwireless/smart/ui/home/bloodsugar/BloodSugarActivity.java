package com.qcwireless.smart.ui.home.bloodsugar;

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
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityBloodSugarBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.view.QBloodSugarLineChartView;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity;
import com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel;
import com.qcwireless.smart.ui.home.bloodsugar.adapter.ManualSugarDetailAdapter;
import com.qcwireless.smart.ui.home.bloodsugar.bean.AppSugarDetailBean;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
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
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR.\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010'R\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualSugar", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "secondsDown", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onStop", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityBloodSugarBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBloodSugarBinding;", "binding", "Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel;", "viewModel", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "Lcom/qcwireless/smart/ui/home/bloodsugar/adapter/ManualSugarDetailAdapter;", "d", "Lcom/qcwireless/smart/ui/home/bloodsugar/adapter/ManualSugarDetailAdapter;", "adapter", "", "e", "Z", "startMeasure", "", "f", "I", "getSugarValue", "()I", "setSugarValue", "(I)V", "sugarValue", "Landroid/view/animation/ScaleAnimation;", "g", "Landroid/view/animation/ScaleAnimation;", "animation", "Landroid/os/CountDownTimer;", "h", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/view/animation/AlphaAnimation;", "i", "Landroid/view/animation/AlphaAnimation;", "alphaAnimation", "j", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "k", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "l", "selectDate", "Landroid/os/Handler;", "m", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "getSugarRunnable", "()Ljava/lang/Runnable;", "setSugarRunnable", "(Ljava/lang/Runnable;)V", "sugarRunnable", "CalendarSelectListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodSugarActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodSugarActivity.kt\ncom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,548:1\n54#2,3:549\n16#3,9:552\n25#3,2:562\n86#3,38:564\n27#3:602\n16#3,9:603\n25#3,2:613\n86#3,38:615\n27#3:653\n1#4:561\n1#4:612\n*S KotlinDebug\n*F\n+ 1 BloodSugarActivity.kt\ncom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivity\n*L\n66#1:549,3\n127#1:552,9\n127#1:562,2\n127#1:564,38\n127#1:602\n240#1:603,9\n240#1:613,2\n240#1:615,38\n240#1:653\n127#1:561\n240#1:612\n*E\n"})
public final class BloodSugarActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBloodSugarBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil dateUtil;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ManualSugarDetailAdapter adapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int sugarValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ScaleAnimation animation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public AlphaAnimation alphaAnimation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Map map;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public DateUtil selectDate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Runnable sugarRunnable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = BloodSugarActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final BloodSugarActivity bloodSugarActivity = BloodSugarActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodSugarActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        ActivityBloodSugarBinding activityBloodSugarBinding = null;
                        if (dateUtil.futureDate()) {
                            String string = bloodSugarActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            return;
                        }
                        bloodSugarActivity.selectDate = dateUtil;
                        bloodSugarActivity.dateUtil = dateUtil;
                        ActivityBloodSugarBinding activityBloodSugarBinding2 = bloodSugarActivity.binding;
                        if (activityBloodSugarBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodSugarBinding2 = null;
                        }
                        activityBloodSugarBinding2.l.setDateUtil(dateUtil);
                        bloodSugarActivity.getViewModel().queryBloodSugarByDate(dateUtil);
                        bloodSugarActivity.queryManualSugar(dateUtil);
                        if (dateUtil.isToday()) {
                            ActivityBloodSugarBinding activityBloodSugarBinding3 = bloodSugarActivity.binding;
                            if (activityBloodSugarBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding3 = null;
                            }
                            ViewKt.visible(activityBloodSugarBinding3.d);
                            ActivityBloodSugarBinding activityBloodSugarBinding4 = bloodSugarActivity.binding;
                            if (activityBloodSugarBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityBloodSugarBinding = activityBloodSugarBinding4;
                            }
                            ViewKt.visible(activityBloodSugarBinding.h);
                            return;
                        }
                        ActivityBloodSugarBinding activityBloodSugarBinding5 = bloodSugarActivity.binding;
                        if (activityBloodSugarBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodSugarBinding5 = null;
                        }
                        ViewKt.gone(activityBloodSugarBinding5.d);
                        ActivityBloodSugarBinding activityBloodSugarBinding6 = bloodSugarActivity.binding;
                        if (activityBloodSugarBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityBloodSugarBinding = activityBloodSugarBinding6;
                        }
                        ViewKt.gone(activityBloodSugarBinding.h);
                    }
                });
            }
        }
    }

    public BloodSugarActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<BloodSugarActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BloodSugarActivityViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(BloodSugarActivityViewModel.class), qualifier, b);
            }
        });
        this.dateUtil = new DateUtil();
        this.sugarValue = 42;
        this.map = new HashMap();
        this.selectDate = new DateUtil();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.sugarRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.i6.a
            @Override // java.lang.Runnable
            public final void run() {
                BloodSugarActivity.sugarRunnable$lambda$10(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BloodSugarActivityViewModel getViewModel() {
        return (BloodSugarActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryManualSugar(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<BloodSugarActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.queryManualSugar.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity bloodSugarActivity) {
                invoke2(bloodSugarActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<AppBloodSugarEntity> listQueryManualAppSugar = BloodSugarRepository.INSTANCE.getGetInstance().queryManualAppSugar(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                XLog.i(Integer.valueOf(listQueryManualAppSugar.size()));
                Iterator<T> it = listQueryManualAppSugar.iterator();
                while (it.hasNext()) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new AppSugarDetailBean(r1.getTimestamp(), ((AppBloodSugarEntity) it.next()).getSugar()));
                }
                final DateUtil dateUtil = date;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<BloodSugarActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.queryManualSugar.1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity bloodSugarActivity) {
                        invoke2(bloodSugarActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodSugarActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualSugarDetailAdapter manualSugarDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() != 0) {
                            ActivityBloodSugarBinding activityBloodSugarBinding = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding = null;
                            }
                            ViewKt.visible(activityBloodSugarBinding.n);
                            ActivityBloodSugarBinding activityBloodSugarBinding2 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding2 = null;
                            }
                            ViewKt.gone(activityBloodSugarBinding2.E);
                            ActivityBloodSugarBinding activityBloodSugarBinding3 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding3 = null;
                            }
                            ViewKt.visible(activityBloodSugarBinding3.m);
                        } else if (dateUtil.isToday()) {
                            ActivityBloodSugarBinding activityBloodSugarBinding4 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding4 = null;
                            }
                            ViewKt.visible(activityBloodSugarBinding4.m);
                            ActivityBloodSugarBinding activityBloodSugarBinding5 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding5 = null;
                            }
                            ViewKt.gone(activityBloodSugarBinding5.n);
                            ActivityBloodSugarBinding activityBloodSugarBinding6 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding6 = null;
                            }
                            ViewKt.visible(activityBloodSugarBinding6.E);
                        } else {
                            ActivityBloodSugarBinding activityBloodSugarBinding7 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding7 = null;
                            }
                            ViewKt.visible(activityBloodSugarBinding7.n);
                            ActivityBloodSugarBinding activityBloodSugarBinding8 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding8 = null;
                            }
                            ViewKt.gone(activityBloodSugarBinding8.E);
                            ActivityBloodSugarBinding activityBloodSugarBinding9 = ktxRunOnUi.binding;
                            if (activityBloodSugarBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding9 = null;
                            }
                            ViewKt.gone(activityBloodSugarBinding9.m);
                        }
                        ManualSugarDetailAdapter manualSugarDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualSugarDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualSugarDetailAdapter = manualSugarDetailAdapter2;
                        }
                        manualSugarDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.secondsDown.1
            {
                super(25000L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                if (((int) (p0 / ((long) 500))) % 2 == 0) {
                    final BloodSugarActivity bloodSugarActivity = BloodSugarActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08771, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$secondsDown$1$onTick$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity.CountDownTimerC08771 countDownTimerC08771) {
                            invoke2(countDownTimerC08771);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BloodSugarActivity.CountDownTimerC08771 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBloodSugarBinding activityBloodSugarBinding = bloodSugarActivity.binding;
                            if (activityBloodSugarBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding = null;
                            }
                            activityBloodSugarBinding.t.setText("--");
                        }
                    });
                } else {
                    final BloodSugarActivity bloodSugarActivity2 = BloodSugarActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08771, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$secondsDown$1$onTick$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity.CountDownTimerC08771 countDownTimerC08771) {
                            invoke2(countDownTimerC08771);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BloodSugarActivity.CountDownTimerC08771 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivityBloodSugarBinding activityBloodSugarBinding = bloodSugarActivity2.binding;
                            if (activityBloodSugarBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityBloodSugarBinding = null;
                            }
                            activityBloodSugarBinding.t.setText("-");
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$0(BloodSugarActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) BloodSugarGuideActivity.class);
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
    public static final void setupViews$lambda$4$lambda$2(BloodSugarActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCalendarDialog(this$0, this$0.map, this$0.selectDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$3(ActivityBloodSugarBinding this_run, final QBloodSugarLineChartView.DataBean dataBean) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        ThreadExtKt.ktxRunOnUi(this_run, new Function1<ActivityBloodSugarBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$setupViews$1$4$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActivityBloodSugarBinding activityBloodSugarBinding) {
                invoke2(activityBloodSugarBinding);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ActivityBloodSugarBinding ktxRunOnUi) {
                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                if (dataBean.getMinValue() == 0.0f) {
                    ktxRunOnUi.F.setText("--");
                } else {
                    ktxRunOnUi.F.setText(dataBean.getMinValue() + "-" + dataBean.getMaxValue());
                }
                ktxRunOnUi.v.setText(DateUtil.dayMinToStr(dataBean.getSeconds() / 60));
            }
        });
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
    public static final void setupViews$lambda$8(BloodSugarActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this$0.dateUtil.getUnixTimestamp());
        bundle.putInt("type", 1);
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) BloodSugarDataDetailActivity.class);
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
    public static final void setupViews$lambda$9(final BloodSugarActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityBloodSugarBinding activityBloodSugarBinding = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityBloodSugarBinding activityBloodSugarBinding2 = this$0.binding;
        if (activityBloodSugarBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding2 = null;
        }
        activityBloodSugarBinding2.t.setText("--");
        ActivityBloodSugarBinding activityBloodSugarBinding3 = this$0.binding;
        if (activityBloodSugarBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding3 = null;
        }
        activityBloodSugarBinding3.x.setText("");
        ActivityBloodSugarBinding activityBloodSugarBinding4 = this$0.binding;
        if (activityBloodSugarBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding4 = null;
        }
        ImageView imageView = activityBloodSugarBinding4.j;
        ScaleAnimation scaleAnimation = this$0.animation;
        if (scaleAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation = null;
        }
        imageView.startAnimation(scaleAnimation);
        if (!this$0.startMeasure) {
            this$0.startMeasure = true;
            ActivityBloodSugarBinding activityBloodSugarBinding5 = this$0.binding;
            if (activityBloodSugarBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodSugarBinding5 = null;
            }
            TextView textView = activityBloodSugarBinding5.t;
            AlphaAnimation alphaAnimation = this$0.alphaAnimation;
            if (alphaAnimation == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
                alphaAnimation = null;
            }
            textView.startAnimation(alphaAnimation);
            this$0.secondsDown();
            ActivityBloodSugarBinding activityBloodSugarBinding6 = this$0.binding;
            if (activityBloodSugarBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBloodSugarBinding = activityBloodSugarBinding6;
            }
            activityBloodSugarBinding.d.setText(this$0.getString(R.string.qc_text_76660011));
            CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 9), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$setupViews$6$1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                    Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                    ActivityBloodSugarBinding activityBloodSugarBinding7 = null;
                    if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 9) {
                        if (resultEntity.getValue() <= 0 || !this.a.startMeasure) {
                            return;
                        }
                        this.a.setSugarValue(resultEntity.getValue());
                        XLog.i(Integer.valueOf(this.a.getSugarValue()));
                        ActivityBloodSugarBinding activityBloodSugarBinding8 = this.a.binding;
                        if (activityBloodSugarBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityBloodSugarBinding8 = null;
                        }
                        activityBloodSugarBinding8.t.setText(String.valueOf((this.a.getSugarValue() * 1.0f) / 10));
                        CountDownTimer countDownTimer = this.a.countDownTimer;
                        if (countDownTimer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                            countDownTimer = null;
                        }
                        countDownTimer.cancel();
                        ActivityBloodSugarBinding activityBloodSugarBinding9 = this.a.binding;
                        if (activityBloodSugarBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityBloodSugarBinding7 = activityBloodSugarBinding9;
                        }
                        activityBloodSugarBinding7.t.clearAnimation();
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
                            final BloodSugarActivity bloodSugarActivity = this.a;
                            wearingDetectionDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$setupViews$6$1$onDataResponse$1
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
                                    BloodSugarActivity bloodSugarActivity2 = bloodSugarActivity;
                                    ArrayList<Pair> arrayList = new ArrayList();
                                    Intent intent = new Intent(bloodSugarActivity2, (Class<?>) RevisionActivity.class);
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
                                    bloodSugarActivity2.startActivity(intent);
                                }
                            });
                        }
                    }
                    this.a.startMeasure = false;
                    ActivityBloodSugarBinding activityBloodSugarBinding10 = this.a.binding;
                    if (activityBloodSugarBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding10 = null;
                    }
                    activityBloodSugarBinding10.j.clearAnimation();
                    ActivityBloodSugarBinding activityBloodSugarBinding11 = this.a.binding;
                    if (activityBloodSugarBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding11 = null;
                    }
                    activityBloodSugarBinding11.t.clearAnimation();
                    CountDownTimer countDownTimer2 = this.a.countDownTimer;
                    if (countDownTimer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                        countDownTimer2 = null;
                    }
                    countDownTimer2.cancel();
                    ActivityBloodSugarBinding activityBloodSugarBinding12 = this.a.binding;
                    if (activityBloodSugarBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding12 = null;
                    }
                    activityBloodSugarBinding12.d.setText(this.a.getString(R.string.qc_text_76660010));
                    this.a.handler.removeCallbacks(this.a.getSugarRunnable());
                    if (resultEntity.getErrCode() == 0 || resultEntity.getErrCode() == 2) {
                        return;
                    }
                    this.a.handler.removeCallbacks(this.a.getSugarRunnable());
                    ActivityBloodSugarBinding activityBloodSugarBinding13 = this.a.binding;
                    if (activityBloodSugarBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding13 = null;
                    }
                    activityBloodSugarBinding13.t.setText("--");
                    ActivityBloodSugarBinding activityBloodSugarBinding14 = this.a.binding;
                    if (activityBloodSugarBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodSugarBinding7 = activityBloodSugarBinding14;
                    }
                    activityBloodSugarBinding7.x.setText("");
                }
            });
            this$0.handler.removeCallbacks(this$0.sugarRunnable);
            this$0.handler.postDelayed(this$0.sugarRunnable, 30000L);
            return;
        }
        this$0.startMeasure = false;
        ActivityBloodSugarBinding activityBloodSugarBinding7 = this$0.binding;
        if (activityBloodSugarBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding7 = null;
        }
        activityBloodSugarBinding7.j.clearAnimation();
        ActivityBloodSugarBinding activityBloodSugarBinding8 = this$0.binding;
        if (activityBloodSugarBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding8 = null;
        }
        activityBloodSugarBinding8.t.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        ActivityBloodSugarBinding activityBloodSugarBinding9 = this$0.binding;
        if (activityBloodSugarBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding9 = null;
        }
        activityBloodSugarBinding9.d.setText(this$0.getString(R.string.qc_text_76660010));
        this$0.handler.removeCallbacks(this$0.sugarRunnable);
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHeartRate((byte) 0), null);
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final BloodSugarActivity bloodSugarActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C08781, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity.C08781 c08781) {
                        invoke2(c08781);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodSugarActivity.C08781 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        bloodSugarActivity.setMap(BloodSugarRepository.INSTANCE.getGetInstance().calendarBloodSugar(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(bloodSugarActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.i6.i
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                BloodSugarActivity.showCalendarDialog$lambda$11(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$11(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, BloodSugarActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodSugarActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity bloodSugarActivity) {
                invoke2(bloodSugarActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(BloodOxygenRepository.INSTANCE.getGetInstance().calendarBloodOxygen(i, i2));
                calendarView.setSchemeDate(ktxRunOnBgSingle.getMap());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sugarRunnable$lambda$10(BloodSugarActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        ActivityBloodSugarBinding activityBloodSugarBinding = this$0.binding;
        if (activityBloodSugarBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding = null;
        }
        activityBloodSugarBinding.d.setText(this$0.getString(R.string.qc_text_76660010));
        ActivityBloodSugarBinding activityBloodSugarBinding2 = this$0.binding;
        if (activityBloodSugarBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding2 = null;
        }
        activityBloodSugarBinding2.j.clearAnimation();
        ActivityBloodSugarBinding activityBloodSugarBinding3 = this$0.binding;
        if (activityBloodSugarBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding3 = null;
        }
        activityBloodSugarBinding3.t.clearAnimation();
        DateUtil dateUtil = new DateUtil();
        ActivityBloodSugarBinding activityBloodSugarBinding4 = this$0.binding;
        if (activityBloodSugarBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding4 = null;
        }
        activityBloodSugarBinding4.t.setText(String.valueOf((this$0.sugarValue * 1.0f) / 10));
        ActivityBloodSugarBinding activityBloodSugarBinding5 = this$0.binding;
        if (activityBloodSugarBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding5 = null;
        }
        activityBloodSugarBinding5.x.setText(dateUtil.getY_M_D_H_M_S());
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodSugar((byte) this$0.sugarValue), null);
        BloodSugarRepository.INSTANCE.getGetInstance().saveManualSugar(dateUtil.getUnixTimestamp(), this$0.sugarValue);
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    @NotNull
    public final Runnable getSugarRunnable() {
        return this.sugarRunnable;
    }

    public final int getSugarValue() {
        return this.sugarValue;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBloodSugarBinding activityBloodSugarBindingInflate = ActivityBloodSugarBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBloodSugarBindingInflate, "inflate(...)");
        this.binding = activityBloodSugarBindingInflate;
        if (activityBloodSugarBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBindingInflate = null;
        }
        NestedScrollView root = activityBloodSugarBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof ManualRefreshEvent)) {
            if (messageEvent instanceof BluetoothEvent) {
                ((BluetoothEvent) messageEvent).getConnect();
            }
        } else if (this.dateUtil.isToday()) {
            getViewModel().queryBloodSugarByDate(this.dateUtil);
            queryManualSugar(this.dateUtil);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.startMeasure) {
            this.startMeasure = false;
            this.handler.removeCallbacks(this.sugarRunnable);
            CountDownTimer countDownTimer = this.countDownTimer;
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
            ActivityBloodSugarBinding activityBloodSugarBinding = this.binding;
            if (activityBloodSugarBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodSugarBinding = null;
            }
            activityBloodSugarBinding.t.setText("--");
            ActivityBloodSugarBinding activityBloodSugarBinding2 = this.binding;
            if (activityBloodSugarBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodSugarBinding2 = null;
            }
            activityBloodSugarBinding2.d.setText(getString(R.string.qc_text_76660010));
            ActivityBloodSugarBinding activityBloodSugarBinding3 = this.binding;
            if (activityBloodSugarBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodSugarBinding3 = null;
            }
            activityBloodSugarBinding3.t.clearAnimation();
            ActivityBloodSugarBinding activityBloodSugarBinding4 = this.binding;
            if (activityBloodSugarBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBloodSugarBinding4 = null;
            }
            activityBloodSugarBinding4.j.clearAnimation();
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodSugar((byte) 0), null);
        }
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    public final void setSugarRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.sugarRunnable = runnable;
    }

    public final void setSugarValue(int i) {
        this.sugarValue = i;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.heart_bg);
        this.adapter = new ManualSugarDetailAdapter(this, getViewModel().getManualList());
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, 1, 0.5f, 1, 0.5f);
        this.animation = scaleAnimation;
        scaleAnimation.setDuration(1500L);
        ScaleAnimation scaleAnimation2 = this.animation;
        ActivityBloodSugarBinding activityBloodSugarBinding = null;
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
        ActivityBloodSugarBinding activityBloodSugarBinding2 = this.binding;
        if (activityBloodSugarBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding2 = null;
        }
        activityBloodSugarBinding2.n.setLayoutManager(new LinearLayoutManager(this));
        ActivityBloodSugarBinding activityBloodSugarBinding3 = this.binding;
        if (activityBloodSugarBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding3 = null;
        }
        RecyclerView recyclerView = activityBloodSugarBinding3.n;
        ManualSugarDetailAdapter manualSugarDetailAdapter = this.adapter;
        if (manualSugarDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            manualSugarDetailAdapter = null;
        }
        recyclerView.setAdapter(manualSugarDetailAdapter);
        getViewModel().queryLastData();
        final ActivityBloodSugarBinding activityBloodSugarBinding4 = this.binding;
        if (activityBloodSugarBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding4 = null;
        }
        activityBloodSugarBinding4.o.h.setText(getString(R.string.qc_text_569));
        ViewKt.visible(activityBloodSugarBinding4.o.g);
        activityBloodSugarBinding4.o.g.setBackgroundResource(R.mipmap.app_desp);
        activityBloodSugarBinding4.o.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.i6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodSugarActivity.setupViews$lambda$4$lambda$0(this.a, view);
            }
        });
        final QDateSwitchView qDateSwitchView = activityBloodSugarBinding4.l;
        qDateSwitchView.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity$setupViews$1$2$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil date) {
                Intrinsics.checkNotNullParameter(date, "date");
                qDateSwitchView.setDateUtil(date);
                this.dateUtil = date;
                this.selectDate = date;
                ActivityBloodSugarBinding activityBloodSugarBinding5 = null;
                if (this.dateUtil.isToday()) {
                    ActivityBloodSugarBinding activityBloodSugarBinding6 = this.binding;
                    if (activityBloodSugarBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding6 = null;
                    }
                    ViewKt.visible(activityBloodSugarBinding6.d);
                    ActivityBloodSugarBinding activityBloodSugarBinding7 = this.binding;
                    if (activityBloodSugarBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodSugarBinding5 = activityBloodSugarBinding7;
                    }
                    ViewKt.visible(activityBloodSugarBinding5.h);
                } else {
                    ActivityBloodSugarBinding activityBloodSugarBinding8 = this.binding;
                    if (activityBloodSugarBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding8 = null;
                    }
                    ViewKt.gone(activityBloodSugarBinding8.d);
                    ActivityBloodSugarBinding activityBloodSugarBinding9 = this.binding;
                    if (activityBloodSugarBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodSugarBinding5 = activityBloodSugarBinding9;
                    }
                    ViewKt.gone(activityBloodSugarBinding5.h);
                }
                this.getViewModel().queryBloodSugarByDate(date);
                this.queryManualSugar(date);
            }
        });
        activityBloodSugarBinding4.l.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.i6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodSugarActivity.setupViews$lambda$4$lambda$2(this.a, view);
            }
        });
        activityBloodSugarBinding4.c.setSelectedListener(new QBloodSugarLineChartView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.i6.d
            @Override // com.qcwireless.smart.ui.base.view.QBloodSugarLineChartView.OnSelectedListener
            public final void onSelected(QBloodSugarLineChartView.DataBean dataBean) {
                BloodSugarActivity.setupViews$lambda$4$lambda$3(activityBloodSugarBinding4, dataBean);
            }
        });
        LiveData<BloodSugarActivityViewModel.BloodSugarUI> uiState = getViewModel().getUiState();
        final Function1<BloodSugarActivityViewModel.BloodSugarUI, Unit> function1 = new Function1<BloodSugarActivityViewModel.BloodSugarUI, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivityViewModel.BloodSugarUI bloodSugarUI) {
                invoke2(bloodSugarUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BloodSugarActivityViewModel.BloodSugarUI bloodSugarUI) {
                ActivityBloodSugarBinding activityBloodSugarBinding5 = null;
                if (bloodSugarUI.getListData().isEmpty()) {
                    ActivityBloodSugarBinding activityBloodSugarBinding6 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding6 = null;
                    }
                    activityBloodSugarBinding6.c.setData(bloodSugarUI.getListData(), bloodSugarUI.getToday());
                    ActivityBloodSugarBinding activityBloodSugarBinding7 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding7 = null;
                    }
                    activityBloodSugarBinding7.b.setRightText("");
                    ActivityBloodSugarBinding activityBloodSugarBinding8 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding8 = null;
                    }
                    activityBloodSugarBinding8.r.setText("--");
                    ActivityBloodSugarBinding activityBloodSugarBinding9 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding9 = null;
                    }
                    activityBloodSugarBinding9.D.setText("--");
                    ActivityBloodSugarBinding activityBloodSugarBinding10 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodSugarBinding5 = activityBloodSugarBinding10;
                    }
                    activityBloodSugarBinding5.B.setText("--");
                    return;
                }
                ActivityBloodSugarBinding activityBloodSugarBinding11 = BloodSugarActivity.this.binding;
                if (activityBloodSugarBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodSugarBinding11 = null;
                }
                activityBloodSugarBinding11.c.setData(bloodSugarUI.getListData(), bloodSugarUI.getToday());
                float minValue = 100.0f;
                int i = 0;
                int seconds = -1;
                float maxValue = 0.0f;
                float maxValue2 = 0.0f;
                for (QBloodSugarLineChartView.DataBean dataBean : bloodSugarUI.getListData()) {
                    if (dataBean.getMaxValue() > 0.0f) {
                        seconds = dataBean.getSeconds();
                        maxValue = maxValue + (dataBean.getMaxValue() * 10.0f) + (dataBean.getMinValue() * 10.0f);
                        i += 2;
                        if (dataBean.getMinValue() < minValue) {
                            minValue = dataBean.getMinValue();
                        }
                        if (dataBean.getMaxValue() > maxValue2) {
                            maxValue2 = dataBean.getMaxValue();
                        }
                    }
                }
                if (maxValue > 0.0f) {
                    String strValueOf = String.valueOf(new BigDecimal(String.valueOf(((maxValue * 1.0f) / i) / 10)).setScale(1, RoundingMode.HALF_UP));
                    ActivityBloodSugarBinding activityBloodSugarBinding12 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding12 = null;
                    }
                    activityBloodSugarBinding12.r.setText(strValueOf);
                    ActivityBloodSugarBinding activityBloodSugarBinding13 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding13 = null;
                    }
                    activityBloodSugarBinding13.D.setText(String.valueOf(minValue));
                    ActivityBloodSugarBinding activityBloodSugarBinding14 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding14 = null;
                    }
                    activityBloodSugarBinding14.B.setText(String.valueOf(maxValue2));
                } else {
                    ActivityBloodSugarBinding activityBloodSugarBinding15 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding15 = null;
                    }
                    activityBloodSugarBinding15.r.setText("--");
                    ActivityBloodSugarBinding activityBloodSugarBinding16 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding16 = null;
                    }
                    activityBloodSugarBinding16.D.setText("--");
                    ActivityBloodSugarBinding activityBloodSugarBinding17 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarBinding17 = null;
                    }
                    activityBloodSugarBinding17.B.setText("--");
                }
                String strDayMinToStr = DateUtil.dayMinToStr(seconds / 60);
                if (seconds == -1) {
                    ActivityBloodSugarBinding activityBloodSugarBinding18 = BloodSugarActivity.this.binding;
                    if (activityBloodSugarBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityBloodSugarBinding5 = activityBloodSugarBinding18;
                    }
                    activityBloodSugarBinding5.b.setRightText("");
                    return;
                }
                ActivityBloodSugarBinding activityBloodSugarBinding19 = BloodSugarActivity.this.binding;
                if (activityBloodSugarBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBloodSugarBinding5 = activityBloodSugarBinding19;
                }
                activityBloodSugarBinding5.b.setRightText(strDayMinToStr);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.i6.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodSugarActivity.setupViews$lambda$5(function1, obj);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function12 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.setupViews.3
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
                BloodSugarActivity bloodSugarActivity = BloodSugarActivity.this;
                Intrinsics.checkNotNull(dateUtil);
                bloodSugarActivity.dateUtil = dateUtil;
                ActivityBloodSugarBinding activityBloodSugarBinding5 = BloodSugarActivity.this.binding;
                if (activityBloodSugarBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBloodSugarBinding5 = null;
                }
                activityBloodSugarBinding5.l.setDateUtil(dateUtil);
                BloodSugarActivity.this.getViewModel().queryBloodSugarByDate(dateUtil);
                BloodSugarActivity.this.queryManualSugar(dateUtil);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.i6.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodSugarActivity.setupViews$lambda$6(function12, obj);
            }
        });
        ActivityBloodSugarBinding activityBloodSugarBinding5 = this.binding;
        if (activityBloodSugarBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding5 = null;
        }
        activityBloodSugarBinding5.b.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.setupViews.4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) BloodSugarActivity.this.dateUtil.getUnixTimestamp());
                BloodSugarActivity bloodSugarActivity = BloodSugarActivity.this;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(bloodSugarActivity, (Class<?>) BloodSugarDataDetailActivity.class);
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
                bloodSugarActivity.startActivity(intent);
            }
        });
        ActivityBloodSugarBinding activityBloodSugarBinding6 = this.binding;
        if (activityBloodSugarBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarBinding6 = null;
        }
        activityBloodSugarBinding6.z.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.i6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodSugarActivity.setupViews$lambda$8(this.a, view);
            }
        });
        ActivityBloodSugarBinding activityBloodSugarBinding7 = this.binding;
        if (activityBloodSugarBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodSugarBinding = activityBloodSugarBinding7;
        }
        activityBloodSugarBinding.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.i6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodSugarActivity.setupViews$lambda$9(this.a, view);
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodSugarActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivity.setupViews.7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivity bloodSugarActivity) {
                invoke2(bloodSugarActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(BloodSugarRepository.INSTANCE.getGetInstance().calendarBloodSugar(ktxRunOnBgSingle.dateUtil.getYear(), ktxRunOnBgSingle.dateUtil.getMonth()));
            }
        });
    }
}
