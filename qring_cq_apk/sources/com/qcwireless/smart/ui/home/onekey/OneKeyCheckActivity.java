package com.qcwireless.smart.ui.home.onekey;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.rsp.StartHeartRateRsp;
import com.oudmon.ble.base.util.AppUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityOneKeyCheckBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.OneKeySupport;
import com.qcwireless.smart.ui.home.healthy.bean.LastOneKeyBean;
import com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity;
import com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel;
import com.squareup.moshi.JsonAdapter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u000605R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "startAnimator", "stopAnimator", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "createFatigueValue", "()I", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel;", "a", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel;", "viewModel", "Lcom/qcwireless/smart/databinding/ActivityOneKeyCheckBinding;", "b", "Lcom/qcwireless/smart/databinding/ActivityOneKeyCheckBinding;", "bindBinding", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "mHandler", "d", "I", "mCountDown", "Lcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;", "e", "Lcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;", "lastData", "Landroid/animation/AnimatorSet;", "f", "Landroid/animation/AnimatorSet;", "animatorSet", "", "g", "[I", "mOxygenArray", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;", "h", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;", "lastBean", "Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckActivity$CountDownRunnable;", "i", "Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckActivity$CountDownRunnable;", "runnable", "", "j", "Z", "startOneKey", "CountDownRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOneKeyCheckActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneKeyCheckActivity.kt\ncom/qcwireless/smart/ui/home/onekey/OneKeyCheckActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,305:1\n54#2,3:306\n99#3:309\n33#4:310\n85#4:311\n*S KotlinDebug\n*F\n+ 1 OneKeyCheckActivity.kt\ncom/qcwireless/smart/ui/home/onekey/OneKeyCheckActivity\n*L\n38#1:306,3\n63#1:309\n63#1:310\n63#1:311\n*E\n"})
public final class OneKeyCheckActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActivityOneKeyCheckBinding bindBinding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Handler mHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mCountDown;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public StartHeartRateRsp lastData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public AnimatorSet animatorSet;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int[] mOxygenArray;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public LastOneKeyBean lastBean;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CountDownRunnable runnable;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean startOneKey;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckActivity$CountDownRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CountDownRunnable implements Runnable {
        public CountDownRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityOneKeyCheckBinding activityOneKeyCheckBinding = null;
            if (OneKeyCheckActivity.this.mCountDown <= 0) {
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding2 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                } else {
                    activityOneKeyCheckBinding = activityOneKeyCheckBinding2;
                }
                final OneKeyCheckActivity oneKeyCheckActivity = OneKeyCheckActivity.this;
                ThreadExtKt.ktxRunOnUi(activityOneKeyCheckBinding, new Function1<ActivityOneKeyCheckBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity$CountDownRunnable$run$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActivityOneKeyCheckBinding activityOneKeyCheckBinding3) {
                        invoke2(activityOneKeyCheckBinding3);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ActivityOneKeyCheckBinding ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding3 = oneKeyCheckActivity.bindBinding;
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding4 = null;
                        if (activityOneKeyCheckBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding3 = null;
                        }
                        ViewKt.visible(activityOneKeyCheckBinding3.b);
                        oneKeyCheckActivity.mHandler.removeCallbacks(oneKeyCheckActivity.runnable);
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding5 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding5 = null;
                        }
                        ViewKt.invisible(activityOneKeyCheckBinding5.x);
                        oneKeyCheckActivity.stopAnimator();
                        oneKeyCheckActivity.mCountDown = 30;
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding6 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding6 = null;
                        }
                        ViewKt.gone(activityOneKeyCheckBinding6.i);
                        oneKeyCheckActivity.getViewModel().stopOnKey();
                        if (oneKeyCheckActivity.lastData.getValue() <= 0) {
                            ktxRunOnUi.v.setText("--");
                            ktxRunOnUi.p.setText("--");
                            ktxRunOnUi.m.setText("--");
                            ktxRunOnUi.s.setText("--");
                            return;
                        }
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding7 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding7 = null;
                        }
                        activityOneKeyCheckBinding7.x.setText("");
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding8 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding8 = null;
                        }
                        ViewKt.gone(activityOneKeyCheckBinding8.i);
                        int i = oneKeyCheckActivity.mOxygenArray[new Random().nextInt(4)];
                        int iCreateFatigueValue = oneKeyCheckActivity.createFatigueValue();
                        if (iCreateFatigueValue >= 80) {
                            ktxRunOnUi.s.setText(oneKeyCheckActivity.getString(R.string.qc_text_314));
                        } else {
                            ktxRunOnUi.s.setText(oneKeyCheckActivity.getString(R.string.qc_text_315));
                        }
                        ktxRunOnUi.m.setText(String.valueOf(i));
                        oneKeyCheckActivity.lastBean.setLastTime(new DateUtil().getUnixTimestamp());
                        oneKeyCheckActivity.lastBean.setHr(oneKeyCheckActivity.lastData.getValue());
                        oneKeyCheckActivity.lastBean.setSbp(Math.abs(oneKeyCheckActivity.lastData.getSbp()));
                        oneKeyCheckActivity.lastBean.setDbp(Math.abs(oneKeyCheckActivity.lastData.getDbp()));
                        oneKeyCheckActivity.lastBean.setBo(i);
                        oneKeyCheckActivity.lastBean.setFatigue(iCreateFatigueValue);
                        int iNextInt = new Random().nextInt(4) + 96;
                        oneKeyCheckActivity.lastBean.setScore(iNextInt);
                        oneKeyCheckActivity.getViewModel().saveLastOneKeyCheck(oneKeyCheckActivity.lastBean);
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding9 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding9 = null;
                        }
                        TextView textView = activityOneKeyCheckBinding9.x;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                        String string = oneKeyCheckActivity.getString(R.string.qc_text_335);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(iNextInt)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        textView.setText(str);
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding10 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding10 = null;
                        }
                        ViewKt.visible(activityOneKeyCheckBinding10.x);
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding11 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                        } else {
                            activityOneKeyCheckBinding4 = activityOneKeyCheckBinding11;
                        }
                        TextView textView2 = activityOneKeyCheckBinding4.x;
                        String string2 = oneKeyCheckActivity.getString(R.string.qc_text_335);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(iNextInt)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        textView2.setText(str2);
                        ktxRunOnUi.v.setText(String.valueOf(oneKeyCheckActivity.lastData.getValue()));
                        ktxRunOnUi.p.setText(oneKeyCheckActivity.lastData.getSbp() + "/" + oneKeyCheckActivity.lastData.getDbp());
                    }
                });
                return;
            }
            QCApplication.Companion companion = QCApplication.INSTANCE;
            if (!AppUtil.isBackground(companion.getCONTEXT()) && !AppUtil.isApplicationBroughtToBackground(companion.getCONTEXT())) {
                OneKeyCheckActivity.this.mHandler.postDelayed(this, 1000L);
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding3 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                } else {
                    activityOneKeyCheckBinding = activityOneKeyCheckBinding3;
                }
                TextView textView = activityOneKeyCheckBinding.x;
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String string = OneKeyCheckActivity.this.getString(R.string.qc_text_311);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{OneKeyCheckActivity.this.mCountDown + "s"}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                XLog.i(Integer.valueOf(OneKeyCheckActivity.this.mCountDown));
                OneKeyCheckActivity oneKeyCheckActivity2 = OneKeyCheckActivity.this;
                oneKeyCheckActivity2.mCountDown--;
                return;
            }
            ActivityOneKeyCheckBinding activityOneKeyCheckBinding4 = OneKeyCheckActivity.this.bindBinding;
            if (activityOneKeyCheckBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                activityOneKeyCheckBinding4 = null;
            }
            ViewKt.visible(activityOneKeyCheckBinding4.b);
            String string2 = OneKeyCheckActivity.this.getString(R.string.qc_text_312);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
            OneKeyCheckActivity.this.mHandler.removeCallbacks(OneKeyCheckActivity.this.runnable);
            ActivityOneKeyCheckBinding activityOneKeyCheckBinding5 = OneKeyCheckActivity.this.bindBinding;
            if (activityOneKeyCheckBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                activityOneKeyCheckBinding5 = null;
            }
            ViewKt.invisible(activityOneKeyCheckBinding5.x);
            OneKeyCheckActivity.this.stopAnimator();
            OneKeyCheckActivity.this.mCountDown = 30;
            ActivityOneKeyCheckBinding activityOneKeyCheckBinding6 = OneKeyCheckActivity.this.bindBinding;
            if (activityOneKeyCheckBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
            } else {
                activityOneKeyCheckBinding = activityOneKeyCheckBinding6;
            }
            ViewKt.gone(activityOneKeyCheckBinding.i);
            OneKeyCheckActivity.this.getViewModel().stopOnKey();
        }
    }

    public OneKeyCheckActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<OneKeyCheckViewModel>() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OneKeyCheckViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(OneKeyCheckViewModel.class), qualifier, b);
            }
        });
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mCountDown = 30;
        this.lastData = new StartHeartRateRsp();
        this.animatorSet = new AnimatorSet();
        this.mOxygenArray = new int[]{96, 97, 98, 99};
        this.lastBean = new LastOneKeyBean();
        this.runnable = new CountDownRunnable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneKeyCheckViewModel getViewModel() {
        return (OneKeyCheckViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAnimator() {
        try {
            stopAnimator();
            ActivityOneKeyCheckBinding activityOneKeyCheckBinding = this.bindBinding;
            if (activityOneKeyCheckBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                activityOneKeyCheckBinding = null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityOneKeyCheckBinding.i, "translationY", 0.0f, GlobalKt.dp2px(this, 140.0f), 0.0f);
            objectAnimatorOfFloat.setRepeatCount(10);
            this.animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat);
            this.animatorSet.setDuration(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            this.animatorSet.start();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopAnimator() {
        this.animatorSet.end();
    }

    public final int createFatigueValue() {
        int iNextInt;
        int i;
        int iNextInt2;
        int i2 = Calendar.getInstance().get(11);
        int fatigue = this.lastBean.getFatigue();
        if (new DateUtil().getUnixTimestamp() - this.lastBean.getLastTime() > 1800) {
            if (5 > i2 || i2 >= 11) {
                if (i2 >= 22 || i2 < 5) {
                    iNextInt = new Random().nextInt(20);
                } else {
                    if (12 > i2 || i2 >= 14) {
                        if (new Random().nextBoolean()) {
                            iNextInt = new Random().nextInt(20);
                        } else {
                            iNextInt2 = new Random().nextInt(20);
                        }
                    } else if (new Random().nextInt(10) < 7) {
                        iNextInt = new Random().nextInt(20);
                    } else {
                        iNextInt2 = new Random().nextInt(20);
                    }
                    fatigue = i;
                    this.lastBean.setLastTime(System.currentTimeMillis());
                    this.lastBean.setFatigue(fatigue);
                }
                i = iNextInt + 40;
                fatigue = i;
                this.lastBean.setLastTime(System.currentTimeMillis());
                this.lastBean.setFatigue(fatigue);
            } else {
                iNextInt2 = new Random().nextInt(20);
            }
            i = iNextInt2 + 80;
            fatigue = i;
            this.lastBean.setLastTime(System.currentTimeMillis());
            this.lastBean.setFatigue(fatigue);
        }
        return fatigue;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityOneKeyCheckBinding activityOneKeyCheckBindingInflate = ActivityOneKeyCheckBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityOneKeyCheckBindingInflate, "inflate(...)");
        this.bindBinding = activityOneKeyCheckBindingInflate;
        if (activityOneKeyCheckBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
            activityOneKeyCheckBindingInflate = null;
        }
        ConstraintLayout root = activityOneKeyCheckBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mHandler.removeCallbacks(this.runnable);
        if (this.startOneKey) {
            getViewModel().stopOnKey();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        this.startOneKey = false;
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.one_key_bg);
        ActivityOneKeyCheckBinding activityOneKeyCheckBinding = this.bindBinding;
        ActivityOneKeyCheckBinding activityOneKeyCheckBinding2 = null;
        if (activityOneKeyCheckBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
            activityOneKeyCheckBinding = null;
        }
        activityOneKeyCheckBinding.j.h.setText(getString(R.string.qc_text_309));
        ViewKt.gone(activityOneKeyCheckBinding.j.b);
        try {
            String oneKeySupport = UserConfig.INSTANCE.getInstance().getOneKeySupport();
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<OneKeySupport>() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity$setupViews$lambda$0$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            OneKeySupport oneKeySupport2 = (OneKeySupport) jsonAdapterAdapter.fromJson(oneKeySupport);
            if (oneKeySupport2 != null) {
                XLog.i(oneKeySupport2);
                if (oneKeySupport2.getSupportBloodOxygen()) {
                    ViewKt.visible(activityOneKeyCheckBinding.d);
                }
                if (oneKeySupport2.getSupportBloodPressure()) {
                    ViewKt.visible(activityOneKeyCheckBinding.f);
                }
                if (oneKeySupport2.getSupportFeature()) {
                    ViewKt.visible(activityOneKeyCheckBinding.e);
                }
            }
        } catch (Exception unused) {
        }
        getViewModel().getLastOneKeyCheck(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        ActivityOneKeyCheckBinding activityOneKeyCheckBinding3 = this.bindBinding;
        if (activityOneKeyCheckBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
        } else {
            activityOneKeyCheckBinding2 = activityOneKeyCheckBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityOneKeyCheckBinding2.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding4 = null;
                if (!BleOperateManager.getInstance().isConnected()) {
                    String string = OneKeyCheckActivity.this.getString(R.string.qc_text_75);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    ActivityOneKeyCheckBinding activityOneKeyCheckBinding5 = OneKeyCheckActivity.this.bindBinding;
                    if (activityOneKeyCheckBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                    } else {
                        activityOneKeyCheckBinding4 = activityOneKeyCheckBinding5;
                    }
                    ViewKt.visible(activityOneKeyCheckBinding4.b);
                    OneKeyCheckActivity.this.startOneKey = false;
                    return;
                }
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding6 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                    activityOneKeyCheckBinding6 = null;
                }
                ViewKt.visible(activityOneKeyCheckBinding6.x);
                OneKeyCheckActivity.this.mCountDown = 30;
                OneKeyCheckActivity.this.mHandler.removeCallbacks(OneKeyCheckActivity.this.runnable);
                OneKeyCheckActivity.this.mHandler.post(OneKeyCheckActivity.this.runnable);
                OneKeyCheckActivity.this.getViewModel().startOnKey();
                OneKeyCheckActivity.this.startOneKey = true;
                OneKeyCheckActivity.this.startAnimator();
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding7 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                    activityOneKeyCheckBinding7 = null;
                }
                ViewKt.visible(activityOneKeyCheckBinding7.i);
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding8 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                } else {
                    activityOneKeyCheckBinding4 = activityOneKeyCheckBinding8;
                }
                ViewKt.gone(activityOneKeyCheckBinding4.b);
            }
        });
        LiveData<OneKeyCheckViewModel.OneKeyUI> uiState = getViewModel().getUiState();
        final Function1<OneKeyCheckViewModel.OneKeyUI, Unit> function1 = new Function1<OneKeyCheckViewModel.OneKeyUI, Unit>() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneKeyCheckViewModel.OneKeyUI oneKeyUI) {
                invoke2(oneKeyUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OneKeyCheckViewModel.OneKeyUI oneKeyUI) {
                if (oneKeyUI.getError() <= 0) {
                    OneKeyCheckActivity.this.lastData = oneKeyUI.getResp();
                    return;
                }
                String string = OneKeyCheckActivity.this.getString(R.string.qc_text_312);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding4 = null;
                GlobalKt.showToast$default(string, 0, 1, null);
                OneKeyCheckActivity.this.mHandler.removeCallbacks(OneKeyCheckActivity.this.runnable);
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding5 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                    activityOneKeyCheckBinding5 = null;
                }
                activityOneKeyCheckBinding5.x.setText("");
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding6 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                    activityOneKeyCheckBinding6 = null;
                }
                ViewKt.invisible(activityOneKeyCheckBinding6.x);
                OneKeyCheckActivity.this.stopAnimator();
                OneKeyCheckActivity.this.mCountDown = 30;
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding7 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                    activityOneKeyCheckBinding7 = null;
                }
                ViewKt.gone(activityOneKeyCheckBinding7.i);
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding8 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                } else {
                    activityOneKeyCheckBinding4 = activityOneKeyCheckBinding8;
                }
                ViewKt.visible(activityOneKeyCheckBinding4.b);
                OneKeyCheckActivity.this.startOneKey = false;
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.w6.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OneKeyCheckActivity.setupViews$lambda$1(function1, obj);
            }
        });
        LiveData<OneKeyCheckViewModel.OneKeyLastBean> lastBean = getViewModel().getLastBean();
        final Function1<OneKeyCheckViewModel.OneKeyLastBean, Unit> function12 = new Function1<OneKeyCheckViewModel.OneKeyLastBean, Unit>() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneKeyCheckViewModel.OneKeyLastBean oneKeyLastBean) {
                invoke2(oneKeyLastBean);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final OneKeyCheckViewModel.OneKeyLastBean oneKeyLastBean) {
                OneKeyCheckActivity.this.lastBean = oneKeyLastBean.getLast();
                ActivityOneKeyCheckBinding activityOneKeyCheckBinding4 = OneKeyCheckActivity.this.bindBinding;
                if (activityOneKeyCheckBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                    activityOneKeyCheckBinding4 = null;
                }
                final OneKeyCheckActivity oneKeyCheckActivity = OneKeyCheckActivity.this;
                ThreadExtKt.ktxRunOnUi(activityOneKeyCheckBinding4, new Function1<ActivityOneKeyCheckBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckActivity$setupViews$4$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActivityOneKeyCheckBinding activityOneKeyCheckBinding5) {
                        invoke2(activityOneKeyCheckBinding5);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ActivityOneKeyCheckBinding ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        if (oneKeyLastBean.getLast().getHr() <= 0) {
                            ktxRunOnUi.v.setText("--");
                            ktxRunOnUi.p.setText("--");
                            ktxRunOnUi.m.setText("--");
                            ktxRunOnUi.s.setText("--");
                            return;
                        }
                        ktxRunOnUi.v.setText(String.valueOf(oneKeyLastBean.getLast().getHr()));
                        ktxRunOnUi.p.setText(Math.abs(oneKeyLastBean.getLast().getSbp()) + "/" + Math.abs(oneKeyLastBean.getLast().getDbp()));
                        ktxRunOnUi.m.setText(String.valueOf(oneKeyLastBean.getLast().getBo()));
                        if (oneKeyLastBean.getLast().getFatigue() >= 80) {
                            ktxRunOnUi.s.setText(oneKeyCheckActivity.getString(R.string.qc_text_314));
                        } else {
                            ktxRunOnUi.s.setText(oneKeyCheckActivity.getString(R.string.qc_text_315));
                        }
                        ActivityOneKeyCheckBinding activityOneKeyCheckBinding5 = oneKeyCheckActivity.bindBinding;
                        if (activityOneKeyCheckBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindBinding");
                            activityOneKeyCheckBinding5 = null;
                        }
                        TextView textView = activityOneKeyCheckBinding5.x;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                        String string = oneKeyCheckActivity.getString(R.string.qc_text_335);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(oneKeyLastBean.getLast().getScore())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        textView.setText(str);
                    }
                });
            }
        };
        lastBean.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.w6.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OneKeyCheckActivity.setupViews$lambda$2(function12, obj);
            }
        });
    }
}
