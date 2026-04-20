package com.qcwireless.smart.ui.home.pressure.day;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.StartHeartRateReq;
import com.oudmon.ble.base.communication.req.StopHeartRateReq;
import com.oudmon.ble.base.communication.rsp.StartHeartRateRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.WearingDetectionDialog;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentDayPressureBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.entity.PressureManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QPressureBarChart;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import com.qcwireless.smart.ui.base.view.QStepComponentView;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.pressure.RingPressureActivity;
import com.qcwireless.smart.ui.home.pressure.RingPressureDetailActivity;
import com.qcwireless.smart.ui.home.pressure.adapter.ManualPressureDetailAdapter;
import com.qcwireless.smart.ui.home.pressure.bean.PressureDetailBean;
import com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment;
import com.qcwireless.smart.ui.home.pressure.day.DayPressureFragmentViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 [2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010.\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R\u0016\u00100\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010>\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010)\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006]"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "secondsDown", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onStop", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentDayPressureBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentDayPressureBinding;", "binding", "Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragmentViewModel;", "viewModel", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "", "d", "I", "totalPressure", "e", "minPressure", "f", "maxPressure", "g", "totalIndex", "Lcom/qcwireless/smart/ui/home/pressure/adapter/ManualPressureDetailAdapter;", "h", "Lcom/qcwireless/smart/ui/home/pressure/adapter/ManualPressureDetailAdapter;", "adapter", "", "i", "Z", "startMeasure", "j", "getPressureValue", "()I", "setPressureValue", "(I)V", "pressureValue", "Landroid/view/animation/ScaleAnimation;", "k", "Landroid/view/animation/ScaleAnimation;", "animation", "Landroid/view/animation/AlphaAnimation;", "l", "Landroid/view/animation/AlphaAnimation;", "alphaAnimation", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "m", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Landroid/os/CountDownTimer;", "n", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "p", "Ljava/lang/Runnable;", "getHeartRunnable", "()Ljava/lang/Runnable;", "setHeartRunnable", "(Ljava/lang/Runnable;)V", "heartRunnable", "q", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDayPressureFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayPressureFragment.kt\ncom/qcwireless/smart/ui/home/pressure/day/DayPressureFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,566:1\n54#2,3:567\n29#3,9:570\n38#3,2:580\n86#3,38:582\n40#3:620\n1#4:579\n*S KotlinDebug\n*F\n+ 1 DayPressureFragment.kt\ncom/qcwireless/smart/ui/home/pressure/day/DayPressureFragment\n*L\n57#1:567,3\n345#1:570,9\n345#1:580,2\n345#1:582,38\n345#1:620\n345#1:579\n*E\n"})
public final class DayPressureFragment extends BaseFragment {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentDayPressureBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int totalPressure;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int minPressure;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int maxPressure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ManualPressureDetailAdapter adapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int pressureValue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ScaleAnimation animation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public AlphaAnimation alphaAnimation;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Runnable heartRunnable;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DayPressureFragment newInstance() {
            return new DayPressureFragment();
        }

        private Companion() {
        }
    }

    public DayPressureFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DayPressureFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.pressure.day.DayPressureFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DayPressureFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DayPressureFragmentViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
        this.minPressure = 100;
        this.pressureValue = 42;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.y6.j
            @Override // java.lang.Runnable
            public final void run() {
                DayPressureFragment.heartRunnable$lambda$11(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DayPressureFragmentViewModel getViewModel() {
        return (DayPressureFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$11(DayPressureFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        FragmentDayPressureBinding fragmentDayPressureBinding = this$0.binding;
        if (fragmentDayPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding = null;
        }
        fragmentDayPressureBinding.b.setText(this$0.getString(R.string.qc_text_76660010));
        FragmentDayPressureBinding fragmentDayPressureBinding2 = this$0.binding;
        if (fragmentDayPressureBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding2 = null;
        }
        fragmentDayPressureBinding2.k.clearAnimation();
        FragmentDayPressureBinding fragmentDayPressureBinding3 = this$0.binding;
        if (fragmentDayPressureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding3 = null;
        }
        fragmentDayPressureBinding3.H.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        DateUtil dateUtil = new DateUtil();
        FragmentDayPressureBinding fragmentDayPressureBinding4 = this$0.binding;
        if (fragmentDayPressureBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding4 = null;
        }
        fragmentDayPressureBinding4.L.setText(dateUtil.getY_M_D_H_M_S());
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopPressure((byte) this$0.pressureValue), null);
        PressureRepository.INSTANCE.getGetInstance().saveManualPressure(dateUtil.getUnixTimestamp(), this$0.pressureValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$10(final DayPressureFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentDayPressureBinding fragmentDayPressureBinding = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        FragmentDayPressureBinding fragmentDayPressureBinding2 = this$0.binding;
        if (fragmentDayPressureBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding2 = null;
        }
        fragmentDayPressureBinding2.H.setText("--");
        FragmentDayPressureBinding fragmentDayPressureBinding3 = this$0.binding;
        if (fragmentDayPressureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding3 = null;
        }
        fragmentDayPressureBinding3.L.setText("");
        FragmentDayPressureBinding fragmentDayPressureBinding4 = this$0.binding;
        if (fragmentDayPressureBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding4 = null;
        }
        ImageView imageView = fragmentDayPressureBinding4.k;
        ScaleAnimation scaleAnimation = this$0.animation;
        if (scaleAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            scaleAnimation = null;
        }
        imageView.startAnimation(scaleAnimation);
        FragmentDayPressureBinding fragmentDayPressureBinding5 = this$0.binding;
        if (fragmentDayPressureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding5 = null;
        }
        TextView textView = fragmentDayPressureBinding5.H;
        AlphaAnimation alphaAnimation = this$0.alphaAnimation;
        if (alphaAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alphaAnimation");
            alphaAnimation = null;
        }
        textView.startAnimation(alphaAnimation);
        if (!this$0.startMeasure) {
            this$0.startMeasure = true;
            this$0.secondsDown();
            FragmentDayPressureBinding fragmentDayPressureBinding6 = this$0.binding;
            if (fragmentDayPressureBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayPressureBinding = fragmentDayPressureBinding6;
            }
            fragmentDayPressureBinding.b.setText(this$0.getString(R.string.qc_text_76660011));
            CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 8), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment$loadDataOnce$9$1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                    Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                    FragmentDayPressureBinding fragmentDayPressureBinding7 = null;
                    if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 8) {
                        if (resultEntity.getValue() > 0) {
                            this.a.setPressureValue(resultEntity.getValue() > 50 ? new Random().nextInt(20) + 30 : resultEntity.getValue());
                            if (this.a.startMeasure) {
                                FragmentDayPressureBinding fragmentDayPressureBinding8 = this.a.binding;
                                if (fragmentDayPressureBinding8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    fragmentDayPressureBinding8 = null;
                                }
                                fragmentDayPressureBinding8.H.setText(String.valueOf(this.a.getPressureValue()));
                                XLog.i(Integer.valueOf(resultEntity.getValue()));
                                CountDownTimer countDownTimer = this.a.countDownTimer;
                                if (countDownTimer == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                                    countDownTimer = null;
                                }
                                countDownTimer.cancel();
                                FragmentDayPressureBinding fragmentDayPressureBinding9 = this.a.binding;
                                if (fragmentDayPressureBinding9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    fragmentDayPressureBinding7 = fragmentDayPressureBinding9;
                                }
                                fragmentDayPressureBinding7.H.clearAnimation();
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
                            wearingDetectionDialogBuild.show(this.a.getChildFragmentManager(), "wearing_detection");
                            final DayPressureFragment dayPressureFragment = this.a;
                            wearingDetectionDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment$loadDataOnce$9$1$onDataResponse$1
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
                                    DayPressureFragment dayPressureFragment2 = dayPressureFragment;
                                    FragmentActivity activity = dayPressureFragment2.getActivity();
                                    if (activity != null) {
                                        ArrayList<Pair> arrayList = new ArrayList();
                                        Intent intent = new Intent(activity, (Class<?>) RevisionActivity.class);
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
                                        dayPressureFragment2.startActivity(intent);
                                    }
                                }
                            });
                        }
                    }
                    this.a.startMeasure = false;
                    FragmentDayPressureBinding fragmentDayPressureBinding10 = this.a.binding;
                    if (fragmentDayPressureBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding10 = null;
                    }
                    fragmentDayPressureBinding10.k.clearAnimation();
                    FragmentDayPressureBinding fragmentDayPressureBinding11 = this.a.binding;
                    if (fragmentDayPressureBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding11 = null;
                    }
                    fragmentDayPressureBinding11.H.clearAnimation();
                    CountDownTimer countDownTimer2 = this.a.countDownTimer;
                    if (countDownTimer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
                        countDownTimer2 = null;
                    }
                    countDownTimer2.cancel();
                    FragmentDayPressureBinding fragmentDayPressureBinding12 = this.a.binding;
                    if (fragmentDayPressureBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding12 = null;
                    }
                    fragmentDayPressureBinding12.b.setText(this.a.getString(R.string.qc_text_76660010));
                    this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                    if (resultEntity.getErrCode() != 0) {
                        this.a.handler.removeCallbacks(this.a.getHeartRunnable());
                        FragmentDayPressureBinding fragmentDayPressureBinding13 = this.a.binding;
                        if (fragmentDayPressureBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentDayPressureBinding13 = null;
                        }
                        fragmentDayPressureBinding13.H.setText("--");
                        FragmentDayPressureBinding fragmentDayPressureBinding14 = this.a.binding;
                        if (fragmentDayPressureBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentDayPressureBinding7 = fragmentDayPressureBinding14;
                        }
                        fragmentDayPressureBinding7.L.setText("");
                    }
                }
            });
            this$0.handler.removeCallbacks(this$0.heartRunnable);
            this$0.handler.postDelayed(this$0.heartRunnable, 30000L);
            return;
        }
        this$0.startMeasure = false;
        FragmentDayPressureBinding fragmentDayPressureBinding7 = this$0.binding;
        if (fragmentDayPressureBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding7 = null;
        }
        fragmentDayPressureBinding7.b.setText(this$0.getString(R.string.qc_text_76660010));
        this$0.handler.removeCallbacks(this$0.heartRunnable);
        FragmentDayPressureBinding fragmentDayPressureBinding8 = this$0.binding;
        if (fragmentDayPressureBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding8 = null;
        }
        fragmentDayPressureBinding8.k.clearAnimation();
        FragmentDayPressureBinding fragmentDayPressureBinding9 = this$0.binding;
        if (fragmentDayPressureBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding9 = null;
        }
        fragmentDayPressureBinding9.H.clearAnimation();
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopPressure((byte) 0), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$1(DayPressureFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.pressure.RingPressureActivity");
        ((RingPressureActivity) activity).doCalendar(this$0.date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$2(DayPressureFragment this$0, QPressureBarChart.PressureDataBean pressureDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (pressureDataBean == null) {
            XLog.i("-----");
            return;
        }
        FragmentDayPressureBinding fragmentDayPressureBinding = null;
        if (pressureDataBean.getSteps() <= 0) {
            FragmentDayPressureBinding fragmentDayPressureBinding2 = this$0.binding;
            if (fragmentDayPressureBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayPressureBinding2 = null;
            }
            fragmentDayPressureBinding2.I.setText("--");
            FragmentDayPressureBinding fragmentDayPressureBinding3 = this$0.binding;
            if (fragmentDayPressureBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayPressureBinding3 = null;
            }
            fragmentDayPressureBinding3.J.setText("");
            FragmentDayPressureBinding fragmentDayPressureBinding4 = this$0.binding;
            if (fragmentDayPressureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayPressureBinding = fragmentDayPressureBinding4;
            }
            fragmentDayPressureBinding.S.setText(DateUtil.dayMinToStr((int) (pressureDataBean.getTimeStamp() / ((long) 60))));
            return;
        }
        FragmentDayPressureBinding fragmentDayPressureBinding5 = this$0.binding;
        if (fragmentDayPressureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding5 = null;
        }
        fragmentDayPressureBinding5.S.setText(DateUtil.dayMinToStr((int) (pressureDataBean.getTimeStamp() / ((long) 60))));
        FragmentDayPressureBinding fragmentDayPressureBinding6 = this$0.binding;
        if (fragmentDayPressureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding6 = null;
        }
        fragmentDayPressureBinding6.I.setText(String.valueOf(pressureDataBean.getSteps()));
        if (pressureDataBean.getSteps() <= 29) {
            FragmentDayPressureBinding fragmentDayPressureBinding7 = this$0.binding;
            if (fragmentDayPressureBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayPressureBinding = fragmentDayPressureBinding7;
            }
            fragmentDayPressureBinding.J.setText(this$0.getString(R.string.qc_text_6666563));
            return;
        }
        int steps = pressureDataBean.getSteps();
        if (30 <= steps && steps < 60) {
            FragmentDayPressureBinding fragmentDayPressureBinding8 = this$0.binding;
            if (fragmentDayPressureBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayPressureBinding = fragmentDayPressureBinding8;
            }
            fragmentDayPressureBinding.J.setText(this$0.getString(R.string.qc_text_6666562));
            return;
        }
        int steps2 = pressureDataBean.getSteps();
        if (60 > steps2 || steps2 >= 80) {
            FragmentDayPressureBinding fragmentDayPressureBinding9 = this$0.binding;
            if (fragmentDayPressureBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayPressureBinding = fragmentDayPressureBinding9;
            }
            fragmentDayPressureBinding.J.setText(this$0.getString(R.string.qc_text_6666565));
            return;
        }
        FragmentDayPressureBinding fragmentDayPressureBinding10 = this$0.binding;
        if (fragmentDayPressureBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayPressureBinding = fragmentDayPressureBinding10;
        }
        fragmentDayPressureBinding.J.setText(this$0.getString(R.string.qc_text_6666564));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5(DayPressureFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentDayPressureBinding fragmentDayPressureBinding = this$0.binding;
        FragmentDayPressureBinding fragmentDayPressureBinding2 = null;
        if (fragmentDayPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding = null;
        }
        if (fragmentDayPressureBinding.r.getTextLines() == 2) {
            FragmentDayPressureBinding fragmentDayPressureBinding3 = this$0.binding;
            if (fragmentDayPressureBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayPressureBinding3 = null;
            }
            fragmentDayPressureBinding3.r.startAnim(180.0f);
            FragmentDayPressureBinding fragmentDayPressureBinding4 = this$0.binding;
            if (fragmentDayPressureBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayPressureBinding2 = fragmentDayPressureBinding4;
            }
            fragmentDayPressureBinding2.r.setTextLines(20);
            return;
        }
        FragmentDayPressureBinding fragmentDayPressureBinding5 = this$0.binding;
        if (fragmentDayPressureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding5 = null;
        }
        fragmentDayPressureBinding5.r.startAnim(360.0f);
        FragmentDayPressureBinding fragmentDayPressureBinding6 = this$0.binding;
        if (fragmentDayPressureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayPressureBinding2 = fragmentDayPressureBinding6;
        }
        fragmentDayPressureBinding2.r.setTextLines(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$7(DayPressureFragment this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            FragmentDayPressureBinding fragmentDayPressureBinding = this$0.binding;
            if (fragmentDayPressureBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayPressureBinding = null;
            }
            QSettingItemTitleSubTitleSystem qSettingItemTitleSubTitleSystem = fragmentDayPressureBinding.r;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemTitleSubTitleSystem.setChecked(deviceSetting2.getPressureDetection());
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
            deviceSetting3.setPressureDetection(z);
            DayPressureFragmentViewModel viewModel = this$0.getViewModel();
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
    public static final void loadDataOnce$lambda$9(DayPressureFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) this$0.date.getUnixTimestamp());
        bundle.putInt("type", 2);
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) RingPressureDetailActivity.class);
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
    public final void queryManualPressure(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<DayPressureFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment.queryManualPressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayPressureFragment dayPressureFragment) {
                invoke2(dayPressureFragment);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DayPressureFragment ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<PressureManualEntity> listQueryManualPressure = PressureRepository.INSTANCE.getGetInstance().queryManualPressure(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                XLog.i(Integer.valueOf(listQueryManualPressure.size()));
                for (PressureManualEntity pressureManualEntity : listQueryManualPressure) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new PressureDetailBean(pressureManualEntity.getTimestamp(), pressureManualEntity.getPressure()));
                }
                final DateUtil dateUtil = date;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<DayPressureFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment.queryManualPressure.1.2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DayPressureFragment dayPressureFragment) {
                        invoke2(dayPressureFragment);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull DayPressureFragment ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualPressureDetailAdapter manualPressureDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() != 0) {
                            FragmentDayPressureBinding fragmentDayPressureBinding = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding = null;
                            }
                            ViewKt.visible(fragmentDayPressureBinding.t);
                            FragmentDayPressureBinding fragmentDayPressureBinding2 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding2 = null;
                            }
                            ViewKt.gone(fragmentDayPressureBinding2.R);
                            FragmentDayPressureBinding fragmentDayPressureBinding3 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding3 = null;
                            }
                            ViewKt.visible(fragmentDayPressureBinding3.s);
                        } else if (dateUtil.isToday()) {
                            FragmentDayPressureBinding fragmentDayPressureBinding4 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding4 = null;
                            }
                            ViewKt.visible(fragmentDayPressureBinding4.s);
                            FragmentDayPressureBinding fragmentDayPressureBinding5 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding5 = null;
                            }
                            ViewKt.gone(fragmentDayPressureBinding5.t);
                            FragmentDayPressureBinding fragmentDayPressureBinding6 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding6 = null;
                            }
                            ViewKt.visible(fragmentDayPressureBinding6.R);
                        } else {
                            FragmentDayPressureBinding fragmentDayPressureBinding7 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding7 = null;
                            }
                            ViewKt.visible(fragmentDayPressureBinding7.t);
                            FragmentDayPressureBinding fragmentDayPressureBinding8 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding8 = null;
                            }
                            ViewKt.gone(fragmentDayPressureBinding8.R);
                            FragmentDayPressureBinding fragmentDayPressureBinding9 = ktxRunOnUi.binding;
                            if (fragmentDayPressureBinding9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding9 = null;
                            }
                            ViewKt.gone(fragmentDayPressureBinding9.s);
                        }
                        ManualPressureDetailAdapter manualPressureDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualPressureDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualPressureDetailAdapter = manualPressureDetailAdapter2;
                        }
                        manualPressureDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment.secondsDown.1
            {
                super(25000L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                if (((int) (p0 / ((long) 500))) % 2 == 0) {
                    final DayPressureFragment dayPressureFragment = DayPressureFragment.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC10101, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment$secondsDown$1$onTick$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DayPressureFragment.CountDownTimerC10101 countDownTimerC10101) {
                            invoke2(countDownTimerC10101);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DayPressureFragment.CountDownTimerC10101 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDayPressureBinding fragmentDayPressureBinding = dayPressureFragment.binding;
                            if (fragmentDayPressureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding = null;
                            }
                            fragmentDayPressureBinding.H.setText("--");
                        }
                    });
                } else {
                    final DayPressureFragment dayPressureFragment2 = DayPressureFragment.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC10101, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment$secondsDown$1$onTick$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DayPressureFragment.CountDownTimerC10101 countDownTimerC10101) {
                            invoke2(countDownTimerC10101);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DayPressureFragment.CountDownTimerC10101 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDayPressureBinding fragmentDayPressureBinding = dayPressureFragment2.binding;
                            if (fragmentDayPressureBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDayPressureBinding = null;
                            }
                            fragmentDayPressureBinding.H.setText("-");
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    public final int getPressureValue() {
        return this.pressureValue;
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        EventBus.getDefault().register(this);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, 1, 0.5f, 1, 0.5f);
        this.animation = scaleAnimation;
        scaleAnimation.setDuration(1500L);
        ScaleAnimation scaleAnimation2 = this.animation;
        FragmentDayPressureBinding fragmentDayPressureBinding = null;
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
        this.adapter = new ManualPressureDetailAdapter(getActivity(), getViewModel().getManualList());
        FragmentDayPressureBinding fragmentDayPressureBinding2 = this.binding;
        if (fragmentDayPressureBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding2 = null;
        }
        fragmentDayPressureBinding2.t.setLayoutManager(new LinearLayoutManager(getActivity()));
        FragmentDayPressureBinding fragmentDayPressureBinding3 = this.binding;
        if (fragmentDayPressureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding3 = null;
        }
        RecyclerView recyclerView = fragmentDayPressureBinding3.t;
        ManualPressureDetailAdapter manualPressureDetailAdapter = this.adapter;
        if (manualPressureDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            manualPressureDetailAdapter = null;
        }
        recyclerView.setAdapter(manualPressureDetailAdapter);
        LiveData<DayPressureFragmentViewModel.DayPressureUI> uiState = getViewModel().getUiState();
        final Function1<DayPressureFragmentViewModel.DayPressureUI, Unit> function1 = new Function1<DayPressureFragmentViewModel.DayPressureUI, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment.loadDataOnce.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayPressureFragmentViewModel.DayPressureUI dayPressureUI) {
                invoke2(dayPressureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DayPressureFragmentViewModel.DayPressureUI dayPressureUI) {
                int i;
                FragmentDayPressureBinding fragmentDayPressureBinding4 = DayPressureFragment.this.binding;
                FragmentDayPressureBinding fragmentDayPressureBinding5 = null;
                if (fragmentDayPressureBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding4 = null;
                }
                fragmentDayPressureBinding4.q.setData(dayPressureUI.getData());
                DayPressureFragment.this.totalIndex = 0;
                DayPressureFragment.this.totalPressure = 0;
                DayPressureFragment.this.minPressure = 100;
                DayPressureFragment.this.maxPressure = 0;
                List<QPressureBarChart.PressureDataBean> data = dayPressureUI.getData();
                DayPressureFragment dayPressureFragment = DayPressureFragment.this;
                int timeStamp = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                for (QPressureBarChart.PressureDataBean pressureDataBean : data) {
                    if (pressureDataBean.getSteps() > 0) {
                        timeStamp = (int) pressureDataBean.getTimeStamp();
                    }
                    if (pressureDataBean.getSteps() < dayPressureFragment.minPressure) {
                        dayPressureFragment.minPressure = pressureDataBean.getSteps();
                    }
                    if (pressureDataBean.getSteps() > dayPressureFragment.maxPressure) {
                        dayPressureFragment.maxPressure = pressureDataBean.getSteps();
                    }
                    dayPressureFragment.totalPressure += pressureDataBean.getSteps();
                    if (pressureDataBean.getSteps() >= 80) {
                        i2++;
                    } else {
                        int steps = pressureDataBean.getSteps();
                        if (60 > steps || steps >= 80) {
                            int steps2 = pressureDataBean.getSteps();
                            if (30 > steps2 || steps2 >= 60) {
                                int steps3 = pressureDataBean.getSteps();
                                if (steps3 >= 0 && steps3 < 30) {
                                    i5++;
                                }
                            } else {
                                i4++;
                            }
                        } else {
                            i3++;
                        }
                    }
                    if (pressureDataBean.getSteps() > 0) {
                        dayPressureFragment.totalIndex++;
                    }
                }
                if (timeStamp > 0) {
                    String strDayMinToStr = DateUtil.dayMinToStr(timeStamp / 60);
                    FragmentDayPressureBinding fragmentDayPressureBinding6 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding6 = null;
                    }
                    fragmentDayPressureBinding6.j.setRightText(strDayMinToStr);
                } else {
                    FragmentDayPressureBinding fragmentDayPressureBinding7 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding7 = null;
                    }
                    fragmentDayPressureBinding7.j.setRightText("--:--");
                }
                if (dayPressureUI.getData().isEmpty()) {
                    int[] iArr = {0, 0, 0, 0, 0};
                    FragmentDayPressureBinding fragmentDayPressureBinding8 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding8 = null;
                    }
                    fragmentDayPressureBinding8.i.dataPressureInit(iArr);
                    ArrayList arrayList = new ArrayList();
                    for (int i6 = 0; i6 < 48; i6++) {
                        arrayList.add(new QPressureBarChart.PressureDataBean(i6 * 1800, 0));
                    }
                    FragmentDayPressureBinding fragmentDayPressureBinding9 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding9 = null;
                    }
                    fragmentDayPressureBinding9.q.setData(arrayList);
                    FragmentDayPressureBinding fragmentDayPressureBinding10 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding10 = null;
                    }
                    fragmentDayPressureBinding10.T.setText("0%");
                    FragmentDayPressureBinding fragmentDayPressureBinding11 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding11 = null;
                    }
                    fragmentDayPressureBinding11.U.setText("0%");
                    FragmentDayPressureBinding fragmentDayPressureBinding12 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding12 = null;
                    }
                    fragmentDayPressureBinding12.W.setText("0%");
                    FragmentDayPressureBinding fragmentDayPressureBinding13 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding13 = null;
                    }
                    fragmentDayPressureBinding13.X.setText("0%");
                    FragmentDayPressureBinding fragmentDayPressureBinding14 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding14 = null;
                    }
                    fragmentDayPressureBinding14.o.setTitleValue("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding15 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding15 = null;
                    }
                    fragmentDayPressureBinding15.o.setTitleUnit("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding16 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding16 = null;
                    }
                    fragmentDayPressureBinding16.n.setTitleValue("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding17 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding17 = null;
                    }
                    fragmentDayPressureBinding17.n.setTitleUnit("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding18 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding18 = null;
                    }
                    fragmentDayPressureBinding18.F.setText("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding19 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding19 = null;
                    }
                    fragmentDayPressureBinding19.Q.setText("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding20 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDayPressureBinding5 = fragmentDayPressureBinding20;
                    }
                    fragmentDayPressureBinding5.O.setText("--");
                    return;
                }
                if (DayPressureFragment.this.totalIndex > 0) {
                    XLog.i(DayPressureFragment.this.totalPressure + "----" + DayPressureFragment.this.totalIndex);
                    FragmentDayPressureBinding fragmentDayPressureBinding21 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding21 = null;
                    }
                    fragmentDayPressureBinding21.F.setText(String.valueOf(MathKt.roundToInt((DayPressureFragment.this.totalPressure * 1.0f) / DayPressureFragment.this.totalIndex)));
                    FragmentDayPressureBinding fragmentDayPressureBinding22 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding22 = null;
                    }
                    fragmentDayPressureBinding22.Q.setText(String.valueOf(DayPressureFragment.this.minPressure));
                    FragmentDayPressureBinding fragmentDayPressureBinding23 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding23 = null;
                    }
                    fragmentDayPressureBinding23.O.setText(String.valueOf(DayPressureFragment.this.maxPressure));
                } else {
                    FragmentDayPressureBinding fragmentDayPressureBinding24 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding24 = null;
                    }
                    fragmentDayPressureBinding24.F.setText("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding25 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding25 = null;
                    }
                    fragmentDayPressureBinding25.Q.setText("--");
                    FragmentDayPressureBinding fragmentDayPressureBinding26 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding26 = null;
                    }
                    fragmentDayPressureBinding26.O.setText("--");
                }
                FragmentDayPressureBinding fragmentDayPressureBinding27 = DayPressureFragment.this.binding;
                if (fragmentDayPressureBinding27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding27 = null;
                }
                QStepComponentView qStepComponentView = fragmentDayPressureBinding27.o;
                String string = DayPressureFragment.this.getString(R.string.qc_text_6666562);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                qStepComponentView.setTitleUnit(string);
                FragmentDayPressureBinding fragmentDayPressureBinding28 = DayPressureFragment.this.binding;
                if (fragmentDayPressureBinding28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding28 = null;
                }
                QStepComponentView qStepComponentView2 = fragmentDayPressureBinding28.n;
                String string2 = DayPressureFragment.this.getString(R.string.qc_text_6666562);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                qStepComponentView2.setTitleUnit(string2);
                int[] iArr2 = {0, 0, 0, 0, 0};
                iArr2[0] = i5;
                iArr2[1] = i4;
                iArr2[2] = i3;
                iArr2[3] = i2;
                int i7 = i5 + i4 + i3 + i2;
                if (i7 > 0) {
                    FragmentDayPressureBinding fragmentDayPressureBinding29 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding29 = null;
                    }
                    fragmentDayPressureBinding29.i.dataPressureInit(iArr2);
                    float f = i7;
                    float f2 = (i5 * 1.0f) / f;
                    float f3 = (i4 * 1.0f) / f;
                    float f4 = (i3 * 1.0f) / f;
                    float f5 = 100;
                    int i8 = (int) (f2 * f5);
                    int i9 = (int) (f3 * f5);
                    int i10 = (int) (f4 * f5);
                    int i11 = ((100 - i8) - i9) - i10;
                    if (i11 < 0) {
                        if (i8 >= i9 && i8 >= i10) {
                            i8 += i11;
                        } else if (i9 >= i10) {
                            i9 += i11;
                        } else {
                            i10 += i11;
                        }
                        i = 0;
                    } else {
                        i = i11;
                    }
                    FragmentDayPressureBinding fragmentDayPressureBinding30 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding30 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding30 = null;
                    }
                    fragmentDayPressureBinding30.T.setText(i8 + "%");
                    FragmentDayPressureBinding fragmentDayPressureBinding31 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding31 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding31 = null;
                    }
                    fragmentDayPressureBinding31.U.setText(i9 + "%");
                    FragmentDayPressureBinding fragmentDayPressureBinding32 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding32 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding32 = null;
                    }
                    fragmentDayPressureBinding32.W.setText(i10 + "%");
                    FragmentDayPressureBinding fragmentDayPressureBinding33 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding33 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDayPressureBinding5 = fragmentDayPressureBinding33;
                    }
                    fragmentDayPressureBinding5.X.setText(i + "%");
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.y6.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DayPressureFragment.loadDataOnce$lambda$0(function1, obj);
            }
        });
        getViewModel().queryLastData();
        final FragmentDayPressureBinding fragmentDayPressureBinding4 = this.binding;
        if (fragmentDayPressureBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding4 = null;
        }
        fragmentDayPressureBinding4.p.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment$loadDataOnce$2$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                fragmentDayPressureBinding4.p.setDateUtil(dateUtil);
                this.getViewModel().queryPressureByDate(dateUtil);
                this.date = dateUtil;
                this.queryManualPressure(dateUtil);
                FragmentDayPressureBinding fragmentDayPressureBinding5 = null;
                if (!this.date.isToday()) {
                    ViewKt.gone(fragmentDayPressureBinding4.b);
                    FragmentDayPressureBinding fragmentDayPressureBinding6 = this.binding;
                    if (fragmentDayPressureBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDayPressureBinding5 = fragmentDayPressureBinding6;
                    }
                    ViewKt.gone(fragmentDayPressureBinding5.g);
                    return;
                }
                FragmentDayPressureBinding fragmentDayPressureBinding7 = this.binding;
                if (fragmentDayPressureBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding7 = null;
                }
                ViewKt.visible(fragmentDayPressureBinding7.b);
                FragmentDayPressureBinding fragmentDayPressureBinding8 = this.binding;
                if (fragmentDayPressureBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayPressureBinding5 = fragmentDayPressureBinding8;
                }
                ViewKt.visible(fragmentDayPressureBinding5.g);
            }
        });
        fragmentDayPressureBinding4.p.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.y6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayPressureFragment.loadDataOnce$lambda$3$lambda$1(this.a, view);
            }
        });
        FragmentDayPressureBinding fragmentDayPressureBinding5 = this.binding;
        if (fragmentDayPressureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding5 = null;
        }
        fragmentDayPressureBinding5.q.setListener(new QPressureBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.y6.c
            @Override // com.qcwireless.smart.ui.base.view.QPressureBarChart.OnSelectedListener
            public final void onSelected(QPressureBarChart.PressureDataBean pressureDataBean) {
                DayPressureFragment.loadDataOnce$lambda$3$lambda$2(this.a, pressureDataBean);
            }
        });
        LiveData<DeviceSetting> deviceSetting = getViewModel().getDeviceSetting();
        final Function1<DeviceSetting, Unit> function12 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment.loadDataOnce.3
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
                DayPressureFragment dayPressureFragment = DayPressureFragment.this;
                Intrinsics.checkNotNull(deviceSetting2);
                dayPressureFragment.deviceSetting = deviceSetting2;
                FragmentDayPressureBinding fragmentDayPressureBinding6 = DayPressureFragment.this.binding;
                if (fragmentDayPressureBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding6 = null;
                }
                fragmentDayPressureBinding6.r.setChecked(deviceSetting2.getPressureDetection());
            }
        };
        deviceSetting.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.y6.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DayPressureFragment.loadDataOnce$lambda$4(function12, obj);
            }
        });
        FragmentDayPressureBinding fragmentDayPressureBinding6 = this.binding;
        if (fragmentDayPressureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding6 = null;
        }
        fragmentDayPressureBinding6.r.setSubTitleClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.y6.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayPressureFragment.loadDataOnce$lambda$5(this.a, view);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function13 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment.loadDataOnce.5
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
                FragmentDayPressureBinding fragmentDayPressureBinding7 = DayPressureFragment.this.binding;
                FragmentDayPressureBinding fragmentDayPressureBinding8 = null;
                if (fragmentDayPressureBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding7 = null;
                }
                QDateSwitchView qDateSwitchView = fragmentDayPressureBinding7.p;
                Intrinsics.checkNotNull(dateUtil);
                qDateSwitchView.setDateUtil(dateUtil);
                XLog.i(dateUtil.getY_M_D());
                DayPressureFragment.this.getViewModel().queryPressureByDate(dateUtil);
                DayPressureFragment.this.queryManualPressure(dateUtil);
                DayPressureFragment.this.date = dateUtil;
                if (DayPressureFragment.this.date.isToday()) {
                    FragmentDayPressureBinding fragmentDayPressureBinding9 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayPressureBinding9 = null;
                    }
                    ViewKt.visible(fragmentDayPressureBinding9.b);
                    FragmentDayPressureBinding fragmentDayPressureBinding10 = DayPressureFragment.this.binding;
                    if (fragmentDayPressureBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDayPressureBinding8 = fragmentDayPressureBinding10;
                    }
                    ViewKt.visible(fragmentDayPressureBinding8.g);
                    return;
                }
                FragmentDayPressureBinding fragmentDayPressureBinding11 = DayPressureFragment.this.binding;
                if (fragmentDayPressureBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding11 = null;
                }
                ViewKt.gone(fragmentDayPressureBinding11.b);
                FragmentDayPressureBinding fragmentDayPressureBinding12 = DayPressureFragment.this.binding;
                if (fragmentDayPressureBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayPressureBinding8 = fragmentDayPressureBinding12;
                }
                ViewKt.gone(fragmentDayPressureBinding8.g);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.y6.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DayPressureFragment.loadDataOnce$lambda$6(function13, obj);
            }
        });
        FragmentDayPressureBinding fragmentDayPressureBinding7 = this.binding;
        if (fragmentDayPressureBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding7 = null;
        }
        fragmentDayPressureBinding7.r.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.y6.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DayPressureFragment.loadDataOnce$lambda$7(this.a, compoundButton, z);
            }
        });
        FragmentDayPressureBinding fragmentDayPressureBinding8 = this.binding;
        if (fragmentDayPressureBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding8 = null;
        }
        fragmentDayPressureBinding8.M.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.y6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayPressureFragment.loadDataOnce$lambda$9(this.a, view);
            }
        });
        FragmentDayPressureBinding fragmentDayPressureBinding9 = this.binding;
        if (fragmentDayPressureBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding9 = null;
        }
        fragmentDayPressureBinding9.j.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment.loadDataOnce.8
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, (int) DayPressureFragment.this.date.getUnixTimestamp());
                bundle.putInt("type", 1);
                DayPressureFragment dayPressureFragment = DayPressureFragment.this;
                FragmentActivity activity = dayPressureFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) RingPressureDetailActivity.class);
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
                    dayPressureFragment.startActivity(intent);
                }
            }
        });
        FragmentDayPressureBinding fragmentDayPressureBinding10 = this.binding;
        if (fragmentDayPressureBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayPressureBinding = fragmentDayPressureBinding10;
        }
        fragmentDayPressureBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.y6.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayPressureFragment.loadDataOnce$lambda$10(this.a, view);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentDayPressureBinding fragmentDayPressureBindingInflate = FragmentDayPressureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentDayPressureBindingInflate, "inflate(...)");
        this.binding = fragmentDayPressureBindingInflate;
        if (fragmentDayPressureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBindingInflate = null;
        }
        return fragmentDayPressureBindingInflate.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof ManualRefreshEvent) {
            queryManualPressure(this.date);
            return;
        }
        if (messageEvent instanceof CalendarNotifyEvent) {
            DateUtil date = ((CalendarNotifyEvent) messageEvent).getDate();
            this.date = date;
            FragmentDayPressureBinding fragmentDayPressureBinding = this.binding;
            FragmentDayPressureBinding fragmentDayPressureBinding2 = null;
            if (fragmentDayPressureBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayPressureBinding = null;
            }
            fragmentDayPressureBinding.p.setDateUtil(date);
            XLog.i(this.date.getY_M_D());
            getViewModel().queryPressureByDate(this.date);
            queryManualPressure(this.date);
            if (this.date.isToday()) {
                FragmentDayPressureBinding fragmentDayPressureBinding3 = this.binding;
                if (fragmentDayPressureBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding3 = null;
                }
                ViewKt.visible(fragmentDayPressureBinding3.b);
                FragmentDayPressureBinding fragmentDayPressureBinding4 = this.binding;
                if (fragmentDayPressureBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayPressureBinding2 = fragmentDayPressureBinding4;
                }
                ViewKt.visible(fragmentDayPressureBinding2.g);
                return;
            }
            FragmentDayPressureBinding fragmentDayPressureBinding5 = this.binding;
            if (fragmentDayPressureBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayPressureBinding5 = null;
            }
            ViewKt.gone(fragmentDayPressureBinding5.b);
            FragmentDayPressureBinding fragmentDayPressureBinding6 = this.binding;
            if (fragmentDayPressureBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayPressureBinding2 = fragmentDayPressureBinding6;
            }
            ViewKt.gone(fragmentDayPressureBinding2.g);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentDayPressureBinding fragmentDayPressureBinding = this.binding;
        if (fragmentDayPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayPressureBinding = null;
        }
        fragmentDayPressureBinding.b.setText(getString(R.string.qc_text_76660010));
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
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
                FragmentDayPressureBinding fragmentDayPressureBinding = this.binding;
                if (fragmentDayPressureBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding = null;
                }
                fragmentDayPressureBinding.H.setText("--");
                FragmentDayPressureBinding fragmentDayPressureBinding2 = this.binding;
                if (fragmentDayPressureBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding2 = null;
                }
                fragmentDayPressureBinding2.H.clearAnimation();
                FragmentDayPressureBinding fragmentDayPressureBinding3 = this.binding;
                if (fragmentDayPressureBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayPressureBinding3 = null;
                }
                fragmentDayPressureBinding3.k.clearAnimation();
                CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopPressure((byte) 0), null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setHeartRunnable(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.heartRunnable = runnable;
    }

    public final void setPressureValue(int i) {
        this.pressureValue = i;
    }
}
