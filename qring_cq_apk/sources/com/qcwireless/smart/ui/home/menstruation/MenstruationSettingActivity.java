package com.qcwireless.smart.ui.home.menstruation;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.MenstruationReq;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomTimeDialog;
import com.qcwireless.smart.base.dialog.BottomWheelViewDialog;
import com.qcwireless.smart.base.dialog.BottomYMDDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMenstruationSettingBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity;
import com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel;
import com.qcwireless.smart.ui.home.menstruation.bean.MenstruationBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/home/menstruation/MenstruationSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "showDuringDialog", "showCycleDialog", "showDateDialog", "showAlert1Dialog", "showAlert2Dialog", "showTimeDialog", "Lcom/qcwireless/smart/databinding/ActivityMenstruationSettingBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMenstruationSettingBinding;", "binding", "Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "c", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "menstruationSettings", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstruationSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstruationSettingActivity.kt\ncom/qcwireless/smart/ui/home/menstruation/MenstruationSettingActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n54#2,3:314\n262#3,2:317\n16#4,9:319\n25#4,2:329\n86#4,38:331\n27#4:369\n1#5:328\n*S KotlinDebug\n*F\n+ 1 MenstruationSettingActivity.kt\ncom/qcwireless/smart/ui/home/menstruation/MenstruationSettingActivity\n*L\n34#1:314,3\n84#1:317,2\n79#1:319,9\n79#1:329,2\n79#1:331,38\n79#1:369\n79#1:328\n*E\n"})
public final class MenstruationSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMenstruationSettingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MenstruationBean menstruationSettings;

    public MenstruationSettingActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MenstruationViewModel>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MenstruationViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MenstruationViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenstruationViewModel getViewModel() {
        return (MenstruationViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$0(MenstruationSettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MenstruationBean menstruationBean = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            this$0.finish();
            return;
        }
        if (this$0.menstruationSettings != null) {
            MenstruationViewModel viewModel = this$0.getViewModel();
            MenstruationBean menstruationBean2 = this$0.menstruationSettings;
            if (menstruationBean2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean2 = null;
            }
            viewModel.saveMenstruationSetting(menstruationBean2);
            MenstruationBean menstruationBean3 = this$0.menstruationSettings;
            if (menstruationBean3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean3 = null;
            }
            DateUtil dateUtil = new DateUtil(menstruationBean3.getLastTime(), true);
            DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
            MenstruationBean menstruationBean4 = this$0.menstruationSettings;
            if (menstruationBean4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean4 = null;
            }
            dateUtil2.addDay(-(menstruationBean4.getDuring() - 1));
            int iDaysBetweenMe = new DateUtil().daysBetweenMe(dateUtil2);
            int iDaysBetweenMe2 = new DateUtil().daysBetweenMe(dateUtil);
            CommandHandle commandHandle = CommandHandle.getInstance();
            MenstruationBean menstruationBean5 = this$0.menstruationSettings;
            if (menstruationBean5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean5 = null;
            }
            int during = menstruationBean5.getDuring();
            MenstruationBean menstruationBean6 = this$0.menstruationSettings;
            if (menstruationBean6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean6 = null;
            }
            int cycle = menstruationBean6.getCycle();
            MenstruationBean menstruationBean7 = this$0.menstruationSettings;
            if (menstruationBean7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean7 = null;
            }
            boolean menstruationAlarm = menstruationBean7.getMenstruationAlarm();
            MenstruationBean menstruationBean8 = this$0.menstruationSettings;
            if (menstruationBean8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean8 = null;
            }
            int alarm1 = menstruationBean8.getAlarm1();
            MenstruationBean menstruationBean9 = this$0.menstruationSettings;
            if (menstruationBean9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean9 = null;
            }
            int alarm2 = menstruationBean9.getAlarm2();
            MenstruationBean menstruationBean10 = this$0.menstruationSettings;
            if (menstruationBean10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
                menstruationBean10 = null;
            }
            int alarmMin = menstruationBean10.getAlarmMin() / 60;
            MenstruationBean menstruationBean11 = this$0.menstruationSettings;
            if (menstruationBean11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            } else {
                menstruationBean = menstruationBean11;
            }
            commandHandle.executeReqCmdNoCallback(new MenstruationReq(true, during, cycle, iDaysBetweenMe, iDaysBetweenMe2, menstruationAlarm, alarm1, alarm2, alarmMin, menstruationBean.getAlarmMin() % 60));
            this$0.finish();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            if (companion.getInstance().getMenstruationSetting()) {
                return;
            }
            companion.getInstance().setMenstruationSetting(true);
            companion.getInstance().save();
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(this$0, (Class<?>) MenstruationActivity.class);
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
    public static final void setupViews$lambda$3$lambda$1(ActivityMenstruationSettingBinding this_run, MenstruationSettingActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            ViewKt.visible(this_run.e);
        } else {
            ViewKt.visible(this_run.e);
        }
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setMenstruationSwitch(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(ActivityMenstruationSettingBinding this_run, MenstruationSettingActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            ViewKt.visible(this_run.b);
        } else {
            ViewKt.gone(this_run.b);
        }
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setMenstruationAlarm(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlert1Dialog$lambda$8(MenstruationSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        MenstruationBean menstruationBean2 = null;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setAlarm1(Integer.parseInt(this$0.getViewModel().getAlarmList().get(i)));
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding = this$0.binding;
        if (activityMenstruationSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationSettingBinding = null;
        }
        QSettingItem qSettingItem = activityMenstruationSettingBinding.f;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.qc_text_246);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MenstruationBean menstruationBean3 = this$0.menstruationSettings;
        if (menstruationBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
        } else {
            menstruationBean2 = menstruationBean3;
        }
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(menstruationBean2.getAlarm1())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        qSettingItem.setRightText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlert2Dialog$lambda$9(MenstruationSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        MenstruationBean menstruationBean2 = null;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setAlarm2(Integer.parseInt(this$0.getViewModel().getAlarmList().get(i)));
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding = this$0.binding;
        if (activityMenstruationSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationSettingBinding = null;
        }
        QSettingItem qSettingItem = activityMenstruationSettingBinding.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.qc_text_246);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MenstruationBean menstruationBean3 = this$0.menstruationSettings;
        if (menstruationBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
        } else {
            menstruationBean2 = menstruationBean3;
        }
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(menstruationBean2.getAlarm2())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        qSettingItem.setRightText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCycleDialog$lambda$6(MenstruationSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        MenstruationBean menstruationBean2 = null;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setCycle(Integer.parseInt(this$0.getViewModel().getCycleList().get(i)));
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding = this$0.binding;
        if (activityMenstruationSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationSettingBinding = null;
        }
        QSettingItem qSettingItem = activityMenstruationSettingBinding.j;
        MenstruationBean menstruationBean3 = this$0.menstruationSettings;
        if (menstruationBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
        } else {
            menstruationBean2 = menstruationBean3;
        }
        qSettingItem.setRightText(menstruationBean2.getCycle() + this$0.getString(R.string.qc_text_228));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDateDialog$lambda$7(MenstruationSettingActivity this$0, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, i3);
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding = null;
        if (new DateUtil().daysBetweenMe(dateUtil) > 90) {
            String string = this$0.getString(R.string.qc_text_296);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            String string2 = this$0.getString(R.string.qc_text_229);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
            return;
        }
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setLastTime(dateUtil.getUnixTimestamp());
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding2 = this$0.binding;
        if (activityMenstruationSettingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMenstruationSettingBinding = activityMenstruationSettingBinding2;
        }
        activityMenstruationSettingBinding.l.setRightText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(dateUtil));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDuringDialog$lambda$5(MenstruationSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        MenstruationBean menstruationBean2 = null;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setDuring(Integer.parseInt(this$0.getViewModel().getDuringList().get(i)));
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding = this$0.binding;
        if (activityMenstruationSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationSettingBinding = null;
        }
        QSettingItem qSettingItem = activityMenstruationSettingBinding.k;
        MenstruationBean menstruationBean3 = this$0.menstruationSettings;
        if (menstruationBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
        } else {
            menstruationBean2 = menstruationBean3;
        }
        qSettingItem.setRightText(menstruationBean2.getDuring() + this$0.getString(R.string.qc_text_228));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeDialog$lambda$10(MenstruationSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MenstruationBean menstruationBean = this$0.menstruationSettings;
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding = null;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        menstruationBean.setAlarmMin(i);
        ActivityMenstruationSettingBinding activityMenstruationSettingBinding2 = this$0.binding;
        if (activityMenstruationSettingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMenstruationSettingBinding = activityMenstruationSettingBinding2;
        }
        activityMenstruationSettingBinding.h.setRightText(DateUtil.dayMinToStr(i));
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMenstruationSettingBinding activityMenstruationSettingBindingInflate = ActivityMenstruationSettingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMenstruationSettingBindingInflate, "inflate(...)");
        this.binding = activityMenstruationSettingBindingInflate;
        if (activityMenstruationSettingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationSettingBindingInflate = null;
        }
        ConstraintLayout root = activityMenstruationSettingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        getViewModel().initData();
        final ActivityMenstruationSettingBinding activityMenstruationSettingBinding = this.binding;
        if (activityMenstruationSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationSettingBinding = null;
        }
        activityMenstruationSettingBinding.n.h.setText(getString(R.string.qc_text_191));
        ViewKt.visible(activityMenstruationSettingBinding.n.g);
        activityMenstruationSettingBinding.n.g.setText(getString(R.string.qc_text_79));
        activityMenstruationSettingBinding.n.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.setupViews$lambda$3$lambda$0(this.a, view);
            }
        });
        QSettingItemWithClickSystem qcMsAlarmSwitch = activityMenstruationSettingBinding.i;
        Intrinsics.checkNotNullExpressionValue(qcMsAlarmSwitch, "qcMsAlarmSwitch");
        qcMsAlarmSwitch.setVisibility(UserConfig.INSTANCE.getInstance().getSupportMenstruation() ? 0 : 8);
        activityMenstruationSettingBinding.m.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r6.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MenstruationSettingActivity.setupViews$lambda$3$lambda$1(activityMenstruationSettingBinding, this, compoundButton, z);
            }
        });
        activityMenstruationSettingBinding.k.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showDuringDialog();
            }
        });
        activityMenstruationSettingBinding.j.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity$setupViews$1$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showCycleDialog();
            }
        });
        activityMenstruationSettingBinding.l.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity$setupViews$1$5
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showDateDialog();
            }
        });
        activityMenstruationSettingBinding.i.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r6.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MenstruationSettingActivity.setupViews$lambda$3$lambda$2(activityMenstruationSettingBinding, this, compoundButton, z);
            }
        });
        activityMenstruationSettingBinding.f.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity$setupViews$1$7
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showAlert1Dialog();
            }
        });
        activityMenstruationSettingBinding.g.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity$setupViews$1$8
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showAlert2Dialog();
            }
        });
        activityMenstruationSettingBinding.h.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity$setupViews$1$9
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showTimeDialog();
            }
        });
        LiveData<MenstruationViewModel.MenstruationSettingUI> uiState = getViewModel().getUiState();
        final Function1<MenstruationViewModel.MenstruationSettingUI, Unit> function1 = new Function1<MenstruationViewModel.MenstruationSettingUI, Unit>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationSettingActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MenstruationViewModel.MenstruationSettingUI menstruationSettingUI) {
                invoke2(menstruationSettingUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MenstruationViewModel.MenstruationSettingUI menstruationSettingUI) {
                if (menstruationSettingUI == null) {
                    MenstruationSettingActivity.this.getViewModel().queryMenstruationSetting();
                    return;
                }
                MenstruationSettingActivity.this.menstruationSettings = menstruationSettingUI.getEntity();
                ActivityMenstruationSettingBinding activityMenstruationSettingBinding2 = MenstruationSettingActivity.this.binding;
                if (activityMenstruationSettingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMenstruationSettingBinding2 = null;
                }
                MenstruationSettingActivity menstruationSettingActivity = MenstruationSettingActivity.this;
                boolean menstruationSwitch = menstruationSettingUI.getEntity().getMenstruationSwitch();
                activityMenstruationSettingBinding2.m.setChecked(menstruationSwitch);
                activityMenstruationSettingBinding2.k.setRightText(menstruationSettingUI.getEntity().getDuring() + menstruationSettingActivity.getString(R.string.qc_text_228));
                activityMenstruationSettingBinding2.j.setRightText(menstruationSettingUI.getEntity().getCycle() + menstruationSettingActivity.getString(R.string.qc_text_228));
                activityMenstruationSettingBinding2.l.setRightText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(menstruationSettingUI.getEntity().getLastTime(), true)));
                if (UserConfig.INSTANCE.getInstance().getSupportMenstruation()) {
                    activityMenstruationSettingBinding2.i.setChecked(menstruationSettingUI.getEntity().getMenstruationAlarm());
                }
                QSettingItem qSettingItem = activityMenstruationSettingBinding2.f;
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String string = menstruationSettingActivity.getString(R.string.qc_text_246);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(menstruationSettingUI.getEntity().getAlarm1())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                qSettingItem.setRightText(str);
                QSettingItem qSettingItem2 = activityMenstruationSettingBinding2.g;
                String string2 = menstruationSettingActivity.getString(R.string.qc_text_246);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(menstruationSettingUI.getEntity().getAlarm2())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                qSettingItem2.setRightText(str2);
                activityMenstruationSettingBinding2.h.setRightText(DateUtil.dayMinToStr(menstruationSettingUI.getEntity().getAlarmMin()));
                if (menstruationSwitch) {
                    ViewKt.visible(activityMenstruationSettingBinding2.e);
                } else {
                    ViewKt.visible(activityMenstruationSettingBinding2.e);
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r6.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MenstruationSettingActivity.setupViews$lambda$4(function1, obj);
            }
        });
        getViewModel().queryMenstruationSetting();
    }

    public final void showAlert1Dialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, getViewModel().getAlarmList());
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_199));
        bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_228));
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.r6.l
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                MenstruationSettingActivity.showAlert1Dialog$lambda$8(this.a, i);
            }
        });
        MenstruationBean menstruationBean = this.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(menstruationBean.getAlarm1()));
        bottomWheelViewDialogCreate.show();
    }

    public final void showAlert2Dialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, getViewModel().getAlarmList());
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_200));
        bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_228));
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.r6.m
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                MenstruationSettingActivity.showAlert2Dialog$lambda$9(this.a, i);
            }
        });
        MenstruationBean menstruationBean = this.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(menstruationBean.getAlarm2()));
        bottomWheelViewDialogCreate.show();
    }

    public final void showCycleDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, getViewModel().getCycleList());
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_196));
        bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_228));
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.r6.e
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                MenstruationSettingActivity.showCycleDialog$lambda$6(this.a, i);
            }
        });
        MenstruationBean menstruationBean = this.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(menstruationBean.getCycle()));
        bottomWheelViewDialogCreate.show();
    }

    public final void showDateDialog() {
        MenstruationBean menstruationBean = this.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        DateUtil dateUtil = new DateUtil(menstruationBean.getLastTime(), true);
        BottomYMDDialog bottomYMDDialogCreate = new BottomYMDDialog.Builder(getActivity()).create();
        bottomYMDDialogCreate.initData(this);
        bottomYMDDialogCreate.setDialogTitle(getString(R.string.qc_text_197));
        bottomYMDDialogCreate.setListener(new BottomYMDDialog.DialogSaveClickListener() { // from class: com.realsil.sdk.bbpro.r6.n
            @Override // com.qcwireless.smart.base.dialog.BottomYMDDialog.DialogSaveClickListener
            public final void itemClick(int i, int i2, int i3) {
                MenstruationSettingActivity.showDateDialog$lambda$7(this.a, i, i2, i3);
            }
        });
        bottomYMDDialogCreate.setCurrItem(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
        bottomYMDDialogCreate.show();
    }

    public final void showDuringDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, getViewModel().getDuringList());
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_195));
        bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_228));
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.r6.f
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                MenstruationSettingActivity.showDuringDialog$lambda$5(this.a, i);
            }
        });
        MenstruationBean menstruationBean = this.menstruationSettings;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(menstruationBean.getDuring()));
        bottomWheelViewDialogCreate.show();
    }

    public final void showTimeDialog() {
        BottomTimeDialog.Builder builder = new BottomTimeDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_time_selector);
        BottomTimeDialog bottomTimeDialogCreate = builder.create();
        bottomTimeDialogCreate.setListener(new BottomTimeDialog.TimeListener() { // from class: com.realsil.sdk.bbpro.r6.g
            @Override // com.qcwireless.smart.base.dialog.BottomTimeDialog.TimeListener
            public final void min(int i) {
                MenstruationSettingActivity.showTimeDialog$lambda$10(this.a, i);
            }
        });
        bottomTimeDialogCreate.initData(this);
        bottomTimeDialogCreate.setTitle(getString(R.string.qc_text_201));
        MenstruationBean menstruationBean = this.menstruationSettings;
        MenstruationBean menstruationBean2 = null;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
            menstruationBean = null;
        }
        int alarmMin = menstruationBean.getAlarmMin() / 60;
        MenstruationBean menstruationBean3 = this.menstruationSettings;
        if (menstruationBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menstruationSettings");
        } else {
            menstruationBean2 = menstruationBean3;
        }
        bottomTimeDialogCreate.setCurrTime(alarmMin, menstruationBean2.getAlarmMin() % 60);
        bottomTimeDialogCreate.show();
    }
}
