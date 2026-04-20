package com.qcwireless.smart.ui.home.ecg;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.StartHeartRateReq;
import com.oudmon.ble.base.communication.req.StopHeartRateReq;
import com.oudmon.ble.base.communication.rsp.StartHeartRateRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.EcgConnectEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.time.Interval;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityEcgBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.home.ecg.EcgActivity;
import com.qcwireless.smart.ui.home.ecg.EcgViewModel;
import com.qcwireless.smart.ui.home.ecg.utils.ECGGenerator;
import com.squareup.moshi.Types;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00101\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010*R\u0016\u0010=\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010*R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/EcgActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "startECGSimulation", "startTime", "showMeasureResult", "secondsDown", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onDestroy", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onStop", "Lcom/qcwireless/smart/databinding/ActivityEcgBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEcgBinding;", "binding", "Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel;", "viewModel", "", "c", "I", "delayTime", "Lcom/qcwireless/smart/ui/home/ecg/utils/ECGGenerator;", "d", "getEcgGenerator", "()Lcom/qcwireless/smart/ui/home/ecg/utils/ECGGenerator;", "ecgGenerator", "", "e", "Z", "startMeasure", "f", "getBloodOxygenValue", "()I", "setBloodOxygenValue", "(I)V", "bloodOxygenValue", "Landroid/os/CountDownTimer;", "g", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "handler", "i", "isConnectEcg", "j", "hasNoData", "Lcom/qcwireless/smart/base/utils/time/Interval;", "k", "Lcom/qcwireless/smart/base/utils/time/Interval;", "interval", "l", "timeInterval", "Ljava/lang/Runnable;", "m", "Ljava/lang/Runnable;", "getHeartRunnable", "()Ljava/lang/Runnable;", "setHeartRunnable", "(Ljava/lang/Runnable;)V", "heartRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgActivity.kt\ncom/qcwireless/smart/ui/home/ecg/EcgActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,451:1\n54#2,3:452\n1863#3,2:455\n16#4,9:457\n25#4,2:467\n86#4,38:469\n27#4:507\n16#4,9:508\n25#4,2:518\n86#4,38:520\n27#4:558\n16#4,9:559\n25#4,2:569\n86#4,38:571\n27#4:609\n16#4,9:610\n25#4,2:620\n86#4,38:622\n27#4:660\n1#5:466\n1#5:517\n1#5:568\n1#5:619\n*S KotlinDebug\n*F\n+ 1 EcgActivity.kt\ncom/qcwireless/smart/ui/home/ecg/EcgActivity\n*L\n55#1:452,3\n160#1:455,2\n234#1:457,9\n234#1:467,2\n234#1:469,38\n234#1:507\n238#1:508,9\n238#1:518,2\n238#1:520,38\n238#1:558\n242#1:559,9\n242#1:569,2\n242#1:571,38\n242#1:609\n248#1:610,9\n248#1:620,2\n248#1:622,38\n248#1:660\n234#1:466\n238#1:517\n242#1:568\n248#1:619\n*E\n"})
public final class EcgActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEcgBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int delayTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy ecgGenerator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean startMeasure;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int bloodOxygenValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isConnectEcg;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean hasNoData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Interval interval;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Interval timeInterval;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Runnable heartRunnable;

    public EcgActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<EcgViewModel>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.ecg.EcgViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EcgViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(EcgViewModel.class), qualifier, b);
            }
        });
        this.delayTime = 1;
        this.ecgGenerator = LazyKt.lazy(new Function0<ECGGenerator>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$ecgGenerator$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ECGGenerator invoke() {
                return new ECGGenerator();
            }
        });
        this.bloodOxygenValue = 98;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.l6.a
            @Override // java.lang.Runnable
            public final void run() {
                EcgActivity.heartRunnable$lambda$10(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ECGGenerator getEcgGenerator() {
        return (ECGGenerator) this.ecgGenerator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EcgViewModel getViewModel() {
        return (EcgViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$10(EcgActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMeasure = false;
        ActivityEcgBinding activityEcgBinding = this$0.binding;
        if (activityEcgBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding = null;
        }
        activityEcgBinding.b.setText(this$0.getString(R.string.qc_text_76660010));
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        DateUtil dateUtil = new DateUtil();
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodOxygen((byte) this$0.bloodOxygenValue), null);
        BloodOxygenRepository.INSTANCE.getGetInstance().saveManualBloodOxygen((int) dateUtil.getUnixTimestamp(), this$0.bloodOxygenValue);
    }

    private final void secondsDown() {
        CountDownTimer countDownTimerStart = new CountDownTimer() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity.secondsDown.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                int i = ((int) (p0 / ((long) 500))) % 2;
                XLog.i(Integer.valueOf(i));
                if (i == 0) {
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08871, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$secondsDown$1$onTick$1
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EcgActivity.CountDownTimerC08871 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EcgActivity.CountDownTimerC08871 countDownTimerC08871) {
                            invoke2(countDownTimerC08871);
                            return Unit.a;
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(this, new Function1<CountDownTimerC08871, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$secondsDown$1$onTick$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EcgActivity.CountDownTimerC08871 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EcgActivity.CountDownTimerC08871 countDownTimerC08871) {
                            invoke2(countDownTimerC08871);
                            return Unit.a;
                        }
                    });
                }
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(countDownTimerStart, "start(...)");
        this.countDownTimer = countDownTimerStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$3(EcgActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) EcgGuideActivity.class);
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
    public static final void setupViews$lambda$7$lambda$4(EcgActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) EcgGuideMeasureActivity.class);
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
    public static final void setupViews$lambda$7$lambda$5(EcgActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) EcgListActivity.class);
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
    public static final void setupViews$lambda$7$lambda$6(EcgActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getViewModel().getUiState().getValue() != null) {
            EcgViewModel.EcgUI value = this$0.getViewModel().getUiState().getValue();
            Intrinsics.checkNotNull(value);
            if (value.getHasData()) {
                EcgViewModel.EcgUI value2 = this$0.getViewModel().getUiState().getValue();
                Intrinsics.checkNotNull(value2);
                QcEcgEntity model = value2.getModel();
                Pair pair = new Pair("data_unix_time", Long.valueOf(model != null ? model.getUnixTime() : 0L));
                ArrayList<Pair> arrayList = new ArrayList();
                arrayList.add(pair);
                Intent intent = new Intent(this$0, (Class<?>) EcgDetailActivity.class);
                for (Pair pair2 : arrayList) {
                    if (pair2 != null) {
                        String str = (String) pair2.getFirst();
                        Object second = pair2.getSecond();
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
    public static final void setupViews$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$9(EcgActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityEcgBinding activityEcgBinding = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityEcgBinding activityEcgBinding2 = this$0.binding;
        if (activityEcgBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding2 = null;
        }
        activityEcgBinding2.n.setText("");
        ActivityEcgBinding activityEcgBinding3 = this$0.binding;
        if (activityEcgBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding3 = null;
        }
        activityEcgBinding3.i.setText("");
        if (!this$0.startMeasure) {
            ActivityEcgBinding activityEcgBinding4 = this$0.binding;
            if (activityEcgBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEcgBinding4 = null;
            }
            activityEcgBinding4.f.clear();
            ActivityEcgBinding activityEcgBinding5 = this$0.binding;
            if (activityEcgBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEcgBinding5 = null;
            }
            activityEcgBinding5.r.setTextColor(ContextCompat.getColor(this$0, R.color.blood_oxygen_common_1));
            this$0.secondsDown();
            this$0.startMeasure = true;
            ActivityEcgBinding activityEcgBinding6 = this$0.binding;
            if (activityEcgBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityEcgBinding = activityEcgBinding6;
            }
            activityEcgBinding.b.setText(this$0.getString(R.string.qc_text_76660011));
            this$0.startECGSimulation();
            this$0.startTime();
            CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getEcgReqStartAndStop(true), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$setupViews$3$1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                    Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                }
            });
            return;
        }
        this$0.startMeasure = false;
        ActivityEcgBinding activityEcgBinding7 = this$0.binding;
        if (activityEcgBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding7 = null;
        }
        activityEcgBinding7.f.clear();
        ActivityEcgBinding activityEcgBinding8 = this$0.binding;
        if (activityEcgBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding8 = null;
        }
        activityEcgBinding8.b.setText(this$0.getString(R.string.qc_text_76660010));
        Interval interval = this$0.interval;
        if (interval != null) {
            interval.cancel();
        }
        Interval interval2 = this$0.timeInterval;
        if (interval2 != null) {
            interval2.cancel();
        }
        ActivityEcgBinding activityEcgBinding9 = this$0.binding;
        if (activityEcgBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEcgBinding = activityEcgBinding9;
        }
        activityEcgBinding.r.setText("30s");
        CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getEcgReqStartAndStop(false), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$setupViews$3$2
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMeasureResult() {
        CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getEcgReqStartAndStop(false), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity.showMeasureResult.1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
            }
        });
        this.startMeasure = false;
        ActivityEcgBinding activityEcgBinding = this.binding;
        ActivityEcgBinding activityEcgBinding2 = null;
        if (activityEcgBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding = null;
        }
        activityEcgBinding.r.setText("0s");
        Interval interval = this.interval;
        if (interval != null) {
            interval.cancel();
        }
        ActivityEcgBinding activityEcgBinding3 = this.binding;
        if (activityEcgBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding3 = null;
        }
        activityEcgBinding3.b.setText(getString(R.string.qc_text_76660010));
        ActivityEcgBinding activityEcgBinding4 = this.binding;
        if (activityEcgBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding4 = null;
        }
        ViewKt.visible(activityEcgBinding4.n);
        ActivityEcgBinding activityEcgBinding5 = this.binding;
        if (activityEcgBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding5 = null;
        }
        ViewKt.visible(activityEcgBinding5.i);
        ActivityEcgBinding activityEcgBinding6 = this.binding;
        if (activityEcgBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding6 = null;
        }
        ViewKt.visible(activityEcgBinding6.j);
        ActivityEcgBinding activityEcgBinding7 = this.binding;
        if (activityEcgBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding7 = null;
        }
        ViewKt.visible(activityEcgBinding7.h);
        ActivityEcgBinding activityEcgBinding8 = this.binding;
        if (activityEcgBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding8 = null;
        }
        ViewKt.visible(activityEcgBinding8.e);
        ActivityEcgBinding activityEcgBinding9 = this.binding;
        if (activityEcgBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding9 = null;
        }
        ViewKt.gone(activityEcgBinding9.q);
        Iterator<T> it = getViewModel().getResultPoints().iterator();
        boolean z = true;
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            if (fFloatValue > 0.0f || fFloatValue < 0.0f) {
                z = false;
            }
        }
        if (z) {
            this.startMeasure = false;
            ActivityEcgBinding activityEcgBinding10 = this.binding;
            if (activityEcgBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEcgBinding10 = null;
            }
            activityEcgBinding10.f.clear();
            ActivityEcgBinding activityEcgBinding11 = this.binding;
            if (activityEcgBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEcgBinding11 = null;
            }
            activityEcgBinding11.b.setText(getString(R.string.qc_text_76660010));
            Interval interval2 = this.interval;
            if (interval2 != null) {
                interval2.cancel();
            }
            Interval interval3 = this.timeInterval;
            if (interval3 != null) {
                interval3.cancel();
            }
            ActivityEcgBinding activityEcgBinding12 = this.binding;
            if (activityEcgBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityEcgBinding2 = activityEcgBinding12;
            }
            activityEcgBinding2.r.setText("30s");
            return;
        }
        Random.Companion companion = Random.INSTANCE;
        int iNextInt = companion.nextInt(80, 100);
        int iNextInt2 = companion.nextInt(0, 4);
        DateUtil dateUtil = new DateUtil();
        String ecgTypeStr = getViewModel().getEcgTypeStr(iNextInt2);
        ActivityEcgBinding activityEcgBinding13 = this.binding;
        if (activityEcgBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding13 = null;
        }
        activityEcgBinding13.h.setText(getString(R.string.qc_text_379) + " " + iNextInt + " " + getString(R.string.qc_text_89));
        ActivityEcgBinding activityEcgBinding14 = this.binding;
        if (activityEcgBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding14 = null;
        }
        activityEcgBinding14.i.setText(getString(R.string.qc_text_379) + " " + iNextInt + " " + getString(R.string.qc_text_89));
        ActivityEcgBinding activityEcgBinding15 = this.binding;
        if (activityEcgBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding15 = null;
        }
        activityEcgBinding15.p.setText(dateUtil.getY_M_D_H_M());
        ActivityEcgBinding activityEcgBinding16 = this.binding;
        if (activityEcgBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding16 = null;
        }
        activityEcgBinding16.n.setText(dateUtil.getY_M_D_H_M());
        ActivityEcgBinding activityEcgBinding17 = this.binding;
        if (activityEcgBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding17 = null;
        }
        activityEcgBinding17.e.setDataPointList(getViewModel().getResultPoints());
        ActivityEcgBinding activityEcgBinding18 = this.binding;
        if (activityEcgBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding18 = null;
        }
        activityEcgBinding18.j.setText(ecgTypeStr);
        ActivityEcgBinding activityEcgBinding19 = this.binding;
        if (activityEcgBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding19 = null;
        }
        activityEcgBinding19.r.setText(ecgTypeStr);
        ActivityEcgBinding activityEcgBinding20 = this.binding;
        if (activityEcgBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEcgBinding2 = activityEcgBinding20;
        }
        activityEcgBinding2.r.setTextColor(iNextInt2 == 0 ? ContextCompat.getColor(this, R.color.sport_detail_heart) : ContextCompat.getColor(this, R.color.blood_oxygen_common_1));
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d_h_m = dateUtil.getY_M_D_H_M();
        String json = MoshiUtilsKt.toJson(getViewModel().getResultPoints());
        long unixTimestamp = dateUtil.getUnixTimestamp();
        Intrinsics.checkNotNull(y_m_d_h_m);
        getViewModel().insertEcgModel(new QcEcgEntity(deviceAddressNoClear, y_m_d_h_m, iNextInt2, json, iNextInt, unixTimestamp, false, 0L));
    }

    private final void startECGSimulation() {
        Interval intervalFinish;
        this.isConnectEcg = false;
        this.hasNoData = false;
        Interval interval = this.interval;
        if (interval != null) {
            interval.cancel();
        }
        getViewModel().getPoints().clear();
        getViewModel().getPoints().addAll(ArraysKt.toList(getEcgGenerator().getEcgData()));
        getViewModel().getResultPoints().clear();
        getEcgGenerator().randomStartValue();
        Interval intervalLife$default = Interval.life$default(new Interval(-1L, 10L, TimeUnit.MILLISECONDS, 0L, ((long) this.delayTime) * 1000, 8, null), this, (Lifecycle.Event) null, 2, (Object) null);
        this.interval = intervalLife$default;
        if (intervalLife$default == null || (intervalFinish = intervalLife$default.subscribe(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$startECGSimulation$1$1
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
                float fNextValue = this.this$0.getEcgGenerator().nextValue();
                ActivityEcgBinding activityEcgBinding = null;
                if (this.this$0.isConnectEcg) {
                    ActivityEcgBinding activityEcgBinding2 = this.this$0.binding;
                    if (activityEcgBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityEcgBinding = activityEcgBinding2;
                    }
                    activityEcgBinding.f.addDataPoint(fNextValue);
                    this.this$0.getViewModel().getResultPoints().add(Float.valueOf(fNextValue));
                    return;
                }
                this.this$0.hasNoData = true;
                ActivityEcgBinding activityEcgBinding3 = this.this$0.binding;
                if (activityEcgBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityEcgBinding = activityEcgBinding3;
                }
                activityEcgBinding.f.addDataPoint(0.0f);
                this.this$0.getViewModel().getResultPoints().add(Float.valueOf(0.0f));
            }
        }).finish(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$startECGSimulation$1$2
            public final void invoke(@NotNull Interval finish, long j) {
                Intrinsics.checkNotNullParameter(finish, "$this$finish");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval2, Long l) {
                invoke(interval2, l.longValue());
                return Unit.a;
            }
        })) == null) {
            return;
        }
        intervalFinish.start();
    }

    private final void startTime() {
        Interval intervalFinish;
        Interval interval = this.timeInterval;
        if (interval != null) {
            interval.cancel();
        }
        Interval intervalLife$default = Interval.life$default(new Interval(0L, 1L, TimeUnit.SECONDS, 30L, this.delayTime), this, (Lifecycle.Event) null, 2, (Object) null);
        this.timeInterval = intervalLife$default;
        if (intervalLife$default == null || (intervalFinish = intervalLife$default.subscribe(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$startTime$1$1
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
                ActivityEcgBinding activityEcgBinding = this.this$0.binding;
                if (activityEcgBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEcgBinding = null;
                }
                activityEcgBinding.r.setText(j + "s");
            }
        }).finish(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity$startTime$1$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval2, Long l) {
                invoke(interval2, l.longValue());
                return Unit.a;
            }

            public final void invoke(@NotNull Interval finish, long j) {
                Intrinsics.checkNotNullParameter(finish, "$this$finish");
                this.this$0.showMeasureResult();
            }
        })) == null) {
            return;
        }
        intervalFinish.start();
    }

    public final int getBloodOxygenValue() {
        return this.bloodOxygenValue;
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEcgBinding activityEcgBindingInflate = ActivityEcgBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEcgBindingInflate, "inflate(...)");
        this.binding = activityEcgBindingInflate;
        if (activityEcgBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBindingInflate = null;
        }
        ConstraintLayout root = activityEcgBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getEcgReqStartAndStop(false), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity.onDestroy.1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (messageEvent instanceof EcgConnectEvent) {
            this.isConnectEcg = ((EcgConnectEvent) messageEvent).getType() == 1;
            return;
        }
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        this.startMeasure = false;
        ActivityEcgBinding activityEcgBinding = this.binding;
        ActivityEcgBinding activityEcgBinding2 = null;
        if (activityEcgBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding = null;
        }
        activityEcgBinding.f.clear();
        ActivityEcgBinding activityEcgBinding3 = this.binding;
        if (activityEcgBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding3 = null;
        }
        activityEcgBinding3.b.setText(getString(R.string.qc_text_76660010));
        Interval interval = this.interval;
        if (interval != null) {
            interval.cancel();
        }
        Interval interval2 = this.timeInterval;
        if (interval2 != null) {
            interval2.cancel();
        }
        ActivityEcgBinding activityEcgBinding4 = this.binding;
        if (activityEcgBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEcgBinding2 = activityEcgBinding4;
        }
        activityEcgBinding2.r.setText("30s");
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityEcgBinding activityEcgBinding = this.binding;
        if (activityEcgBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding = null;
        }
        activityEcgBinding.b.setText(getString(R.string.qc_text_76660010));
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

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        getViewModel().queryEcgData();
        ActivityEcgBinding activityEcgBinding = this.binding;
        ActivityEcgBinding activityEcgBinding2 = null;
        if (activityEcgBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgBinding = null;
        }
        setStatusBarBackground(R.color.blood_oxygen_bg);
        ViewKt.gone(activityEcgBinding.g.b);
        activityEcgBinding.g.h.setText(getString(R.string.ecg_text_6));
        ViewKt.visible(activityEcgBinding.g.g);
        activityEcgBinding.g.g.setBackgroundResource(R.mipmap.app_desp);
        activityEcgBinding.g.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgActivity.setupViews$lambda$7$lambda$3(this.a, view);
            }
        });
        activityEcgBinding.k.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgActivity.setupViews$lambda$7$lambda$4(this.a, view);
            }
        });
        activityEcgBinding.m.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgActivity.setupViews$lambda$7$lambda$5(this.a, view);
            }
        });
        activityEcgBinding.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgActivity.setupViews$lambda$7$lambda$6(this.a, view);
            }
        });
        LiveData<EcgViewModel.EcgUI> uiState = getViewModel().getUiState();
        final Function1<EcgViewModel.EcgUI, Unit> function1 = new Function1<EcgViewModel.EcgUI, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EcgViewModel.EcgUI ecgUI) {
                invoke2(ecgUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EcgViewModel.EcgUI ecgUI) {
                ActivityEcgBinding activityEcgBinding3 = null;
                if (!ecgUI.getHasData()) {
                    ActivityEcgBinding activityEcgBinding4 = EcgActivity.this.binding;
                    if (activityEcgBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityEcgBinding3 = activityEcgBinding4;
                    }
                    ViewKt.gone(activityEcgBinding3.n);
                    ViewKt.gone(activityEcgBinding3.i);
                    ViewKt.gone(activityEcgBinding3.j);
                    ViewKt.gone(activityEcgBinding3.h);
                    ViewKt.gone(activityEcgBinding3.e);
                    ViewKt.visible(activityEcgBinding3.q);
                    return;
                }
                ActivityEcgBinding activityEcgBinding5 = EcgActivity.this.binding;
                if (activityEcgBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEcgBinding5 = null;
                }
                EcgActivity ecgActivity = EcgActivity.this;
                ViewKt.gone(activityEcgBinding5.n);
                ViewKt.gone(activityEcgBinding5.i);
                ViewKt.visible(activityEcgBinding5.j);
                ViewKt.visible(activityEcgBinding5.h);
                ViewKt.visible(activityEcgBinding5.e);
                ViewKt.gone(activityEcgBinding5.q);
                if (ecgUI.getModel() != null) {
                    String ecgTypeStr = ecgActivity.getViewModel().getEcgTypeStr(ecgUI.getModel().getType());
                    ActivityEcgBinding activityEcgBinding6 = ecgActivity.binding;
                    if (activityEcgBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityEcgBinding6 = null;
                    }
                    activityEcgBinding6.h.setText(ecgActivity.getString(R.string.qc_text_379) + " " + ecgUI.getModel().getAvgHeart() + " " + ecgActivity.getString(R.string.qc_text_89));
                    ActivityEcgBinding activityEcgBinding7 = ecgActivity.binding;
                    if (activityEcgBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityEcgBinding7 = null;
                    }
                    activityEcgBinding7.i.setText(ecgActivity.getString(R.string.qc_text_379) + " " + ecgUI.getModel().getAvgHeart() + " " + ecgActivity.getString(R.string.qc_text_89));
                    ActivityEcgBinding activityEcgBinding8 = ecgActivity.binding;
                    if (activityEcgBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityEcgBinding8 = null;
                    }
                    activityEcgBinding8.p.setText(ecgUI.getModel().getDateStr());
                    ActivityEcgBinding activityEcgBinding9 = ecgActivity.binding;
                    if (activityEcgBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityEcgBinding9 = null;
                    }
                    activityEcgBinding9.n.setText(ecgUI.getModel().getDateStr());
                    MoshiUtils moshiUtils = MoshiUtils.a;
                    String dataList = ecgUI.getModel().getDataList();
                    ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, Float.class);
                    Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
                    List<Float> arrayList = (List) moshiUtils.fromJson(dataList, parameterizedTypeNewParameterizedType);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ActivityEcgBinding activityEcgBinding10 = ecgActivity.binding;
                    if (activityEcgBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityEcgBinding10 = null;
                    }
                    activityEcgBinding10.e.setDataPointList(arrayList);
                    ActivityEcgBinding activityEcgBinding11 = ecgActivity.binding;
                    if (activityEcgBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityEcgBinding3 = activityEcgBinding11;
                    }
                    activityEcgBinding3.j.setText(ecgTypeStr);
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l6.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EcgActivity.setupViews$lambda$8(function1, obj);
            }
        });
        ActivityEcgBinding activityEcgBinding3 = this.binding;
        if (activityEcgBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEcgBinding2 = activityEcgBinding3;
        }
        activityEcgBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgActivity.setupViews$lambda$9(this.a, view);
            }
        });
    }
}
