package com.qcwireless.smart.ui.mine.goal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.king.logx.logger.Logger;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.SetTimeReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.SetTimeRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomWheelViewDialog;
import com.qcwireless.smart.base.event.DeviceNotifyTypeEvent;
import com.qcwireless.smart.base.event.FinishFirstSettingEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityGoalSettingBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.mine.MineFragment;
import com.qcwireless.smart.ui.mine.goal.GoalSettingActivity;
import com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/qcwireless/smart/ui/mine/goal/GoalSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "initData", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "showStepDialog", "showCalorieDialog", "showDistanceDialog", "showSportDialog", "showSleepDialog", "Lcom/qcwireless/smart/databinding/ActivityGoalSettingBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityGoalSettingBinding;", "binding", "", "", "b", "Ljava/util/List;", "stepsList", "c", "calorieList", "d", "distanceList", "e", "hList", "f", "hSleepList", "Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel;", "g", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "h", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "userEntity", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "i", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "target", "", "j", "I", "firstOrNot", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGoalSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoalSettingActivity.kt\ncom/qcwireless/smart/ui/mine/goal/GoalSettingActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n54#2,3:333\n16#3,9:336\n25#3,2:346\n86#3,38:348\n27#3:386\n1#4:345\n*S KotlinDebug\n*F\n+ 1 GoalSettingActivity.kt\ncom/qcwireless/smart/ui/mine/goal/GoalSettingActivity\n*L\n47#1:333,3\n118#1:336,9\n118#1:346,2\n118#1:348,38\n118#1:386\n118#1:345\n*E\n"})
public final class GoalSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityGoalSettingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List stepsList = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List calorieList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List distanceList = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List hList = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List hSleepList = new ArrayList();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public UserEntity userEntity;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public TargetEntity target;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int firstOrNot;

    public GoalSettingActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<GoalSettingViewModel>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GoalSettingViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(GoalSettingViewModel.class), qualifier, b);
            }
        });
        this.userEntity = UserEntity.INSTANCE.getDefaultUserEntity();
        this.target = TargetEntity.INSTANCE.getDeFault();
    }

    private final GoalSettingViewModel getViewModel() {
        return (GoalSettingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(SetTimeRsp setTimeRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$1(GoalSettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getViewModel().saveUserEntity(this$0.userEntity);
        this$0.getViewModel().saveUserEntityTarget(this$0.target);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setFirstUse(true);
        companion.getInstance().save();
        EventBus.getDefault().post(new FinishFirstSettingEvent());
        EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
        this$0.getViewModel().updateGoalSettingToServer(this$0.userEntity);
        this$0.getViewModel().sendToDevice(this$0.userEntity);
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) MainActivity.class);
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
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(GoalSettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getViewModel().saveUserEntity(this$0.userEntity);
        this$0.getViewModel().saveUserEntityTarget(this$0.target);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setFirstUse(true);
        companion.getInstance().save();
        EventBus.getDefault().post(new FinishFirstSettingEvent());
        EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
        this$0.getViewModel().updateGoalSettingToServer(this$0.userEntity);
        this$0.getViewModel().sendToDevice(this$0.userEntity);
        this$0.finish();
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
    public static final void showCalorieDialog$lambda$7(GoalSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.userEntity.setGoalCalorie(Float.parseFloat((String) this$0.calorieList.get(i)));
        this$0.target.setGoalCalorie(Float.parseFloat((String) this$0.calorieList.get(i)));
        ActivityGoalSettingBinding activityGoalSettingBinding = this$0.binding;
        if (activityGoalSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalSettingBinding = null;
        }
        activityGoalSettingBinding.c.setRightText(Integer.parseInt((String) this$0.calorieList.get(i)) + this$0.getString(R.string.qc_text_110));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDistanceDialog$lambda$8(GoalSettingActivity this$0, int i) {
        String string;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(Integer.valueOf(i));
        XLog.i(Integer.valueOf(Integer.parseInt((String) this$0.distanceList.get(i))));
        int i2 = Integer.parseInt((String) this$0.distanceList.get(i));
        float f = i2;
        this$0.userEntity.setGoalDistance(f);
        this$0.target.setGoalDistance(f);
        if (UserConfig.INSTANCE.getInstance().getMetric()) {
            string = this$0.getString(R.string.qc_text_88);
            Intrinsics.checkNotNull(string);
        } else {
            string = this$0.getString(R.string.qc_text_358);
            Intrinsics.checkNotNull(string);
        }
        ActivityGoalSettingBinding activityGoalSettingBinding = this$0.binding;
        if (activityGoalSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalSettingBinding = null;
        }
        activityGoalSettingBinding.d.setRightText(i2 + string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSleepDialog$lambda$10(GoalSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.userEntity.setGoalSleepTime(Float.parseFloat((String) this$0.hSleepList.get(i)));
        this$0.target.setGoalSleepTime(Float.parseFloat((String) this$0.hSleepList.get(i)));
        ActivityGoalSettingBinding activityGoalSettingBinding = this$0.binding;
        if (activityGoalSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalSettingBinding = null;
        }
        activityGoalSettingBinding.e.setRightText(Float.parseFloat((String) this$0.hSleepList.get(i)) + "h");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSportDialog$lambda$9(GoalSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.userEntity.setGoalSportTime(Float.parseFloat((String) this$0.hList.get(i)));
        this$0.target.setGoalSportTime(Float.parseFloat((String) this$0.hList.get(i)));
        ActivityGoalSettingBinding activityGoalSettingBinding = this$0.binding;
        if (activityGoalSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalSettingBinding = null;
        }
        activityGoalSettingBinding.f.setRightText(Float.parseFloat((String) this$0.hList.get(i)) + "h");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showStepDialog$lambda$6(GoalSettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(Integer.valueOf(i));
        this$0.userEntity.setGoalSteps(Integer.parseInt((String) this$0.stepsList.get(i)));
        this$0.target.setGoalSteps(Integer.parseInt((String) this$0.stepsList.get(i)));
        ActivityGoalSettingBinding activityGoalSettingBinding = this$0.binding;
        if (activityGoalSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalSettingBinding = null;
        }
        activityGoalSettingBinding.g.setRightText(Integer.parseInt((String) this$0.stepsList.get(i)) + this$0.getString(R.string.qc_text_82));
    }

    public final void initData() {
        int i = 1000;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(1000, 30000, 1000);
        if (1000 <= progressionLastElement) {
            while (true) {
                this.stepsList.add(String.valueOf(i));
                if (i == progressionLastElement) {
                    break;
                } else {
                    i += 1000;
                }
            }
        }
        int progressionLastElement2 = ProgressionUtilKt.getProgressionLastElement(100, Logger.MAX_LOG_BYTES, 100);
        if (100 <= progressionLastElement2) {
            int i2 = 100;
            while (true) {
                this.calorieList.add(String.valueOf(i2));
                if (i2 == progressionLastElement2) {
                    break;
                } else {
                    i2 += 100;
                }
            }
        }
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            this.distanceList.add(String.valueOf(i3));
            if (i4 > 100) {
                break;
            } else {
                i3 = i4;
            }
        }
        Iterator it = SequencesKt.takeWhile(SequencesKt.generateSequence(Double.valueOf(0.5d), new Function1<Double, Double>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity.initData.1
            @Nullable
            public final Double invoke(double d) {
                return Double.valueOf(d + 0.5d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Double invoke(Double d) {
                return invoke(d.doubleValue());
            }
        }), new Function1<Double, Boolean>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity.initData.2
            @NotNull
            public final Boolean invoke(double d) {
                return Boolean.valueOf(d < 12.0d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Double d) {
                return invoke(d.doubleValue());
            }
        }).iterator();
        while (it.hasNext()) {
            this.hList.add(String.valueOf(((Number) it.next()).doubleValue()));
        }
        int i5 = 5;
        while (true) {
            int i6 = i5 + 1;
            this.hSleepList.add(String.valueOf(i5));
            if (i6 > 12) {
                return;
            } else {
                i5 = i6;
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGoalSettingBinding activityGoalSettingBindingInflate = ActivityGoalSettingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityGoalSettingBindingInflate, "inflate(...)");
        this.binding = activityGoalSettingBindingInflate;
        if (activityGoalSettingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalSettingBindingInflate = null;
        }
        ConstraintLayout root = activityGoalSettingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (messageEvent instanceof DeviceNotifyTypeEvent) {
            getViewModel().queryUserByUid();
            getViewModel().queryTargetByMac();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        showLoadingDialog();
        ActivityGoalSettingBinding activityGoalSettingBinding = null;
        try {
            Bundle extras = getIntent().getExtras();
            Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("firstOrNot")) : null;
            Intrinsics.checkNotNull(numValueOf);
            this.firstOrNot = numValueOf.intValue();
        } catch (Exception unused) {
        }
        if (BleOperateManager.getInstance().isConnected()) {
            CommandHandle.getInstance().executeReqCmd(new SetTimeReq(0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x7.f
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    GoalSettingActivity.setupViews$lambda$0((SetTimeRsp) baseRspCmd);
                }
            });
        }
        getViewModel().queryUserByUid();
        getViewModel().queryTargetByMac();
        initData();
        ActivityGoalSettingBinding activityGoalSettingBinding2 = this.binding;
        if (activityGoalSettingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGoalSettingBinding = activityGoalSettingBinding2;
        }
        activityGoalSettingBinding.h.h.setText(getString(R.string.qc_text_101));
        if (this.firstOrNot > 0) {
            ViewKt.visible(activityGoalSettingBinding.b);
            ViewKt.gone(activityGoalSettingBinding.h.g);
        } else {
            ViewKt.gone(activityGoalSettingBinding.b);
            ViewKt.visible(activityGoalSettingBinding.h.g);
        }
        activityGoalSettingBinding.h.g.setText(getString(R.string.qc_text_79));
        activityGoalSettingBinding.g.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity$setupViews$2$1
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showStepDialog();
            }
        });
        activityGoalSettingBinding.d.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity$setupViews$2$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showDistanceDialog();
            }
        });
        activityGoalSettingBinding.c.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity$setupViews$2$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showCalorieDialog();
            }
        });
        activityGoalSettingBinding.f.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity$setupViews$2$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showSportDialog();
            }
        });
        activityGoalSettingBinding.e.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity$setupViews$2$5
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showSleepDialog();
            }
        });
        activityGoalSettingBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.x7.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoalSettingActivity.setupViews$lambda$3$lambda$1(this.a, view);
            }
        });
        activityGoalSettingBinding.h.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.x7.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoalSettingActivity.setupViews$lambda$3$lambda$2(this.a, view);
            }
        });
        LiveData<GoalSettingViewModel.GoalSettingMacUI> uiTargetState = getViewModel().getUiTargetState();
        final Function1<GoalSettingViewModel.GoalSettingMacUI, Unit> function1 = new Function1<GoalSettingViewModel.GoalSettingMacUI, Unit>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoalSettingViewModel.GoalSettingMacUI goalSettingMacUI) {
                invoke2(goalSettingMacUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GoalSettingViewModel.GoalSettingMacUI goalSettingMacUI) {
                String string;
                XLog.i(goalSettingMacUI.getTarget());
                GoalSettingActivity.this.target = goalSettingMacUI.getTarget();
                GoalSettingActivity.this.dismissLoadingDialog();
                ActivityGoalSettingBinding activityGoalSettingBinding3 = GoalSettingActivity.this.binding;
                if (activityGoalSettingBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGoalSettingBinding3 = null;
                }
                GoalSettingActivity goalSettingActivity = GoalSettingActivity.this;
                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                    string = goalSettingActivity.getString(R.string.qc_text_88);
                    Intrinsics.checkNotNull(string);
                } else {
                    string = goalSettingActivity.getString(R.string.qc_text_358);
                    Intrinsics.checkNotNull(string);
                }
                activityGoalSettingBinding3.g.setRightText(goalSettingMacUI.getTarget().getGoalSteps() + goalSettingActivity.getString(R.string.qc_text_82));
                activityGoalSettingBinding3.d.setRightText(((int) goalSettingActivity.target.getGoalDistance()) + string);
                activityGoalSettingBinding3.c.setRightText(((int) goalSettingActivity.target.getGoalCalorie()) + goalSettingActivity.getString(R.string.qc_text_110));
                activityGoalSettingBinding3.f.setRightText(goalSettingActivity.target.getGoalSportTime() + "h");
                activityGoalSettingBinding3.e.setRightText(goalSettingActivity.target.getGoalSleepTime() + "h");
            }
        };
        uiTargetState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.x7.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoalSettingActivity.setupViews$lambda$4(function1, obj);
            }
        });
        LiveData<GoalSettingViewModel.GoalSettingUI> uiState = getViewModel().getUiState();
        final Function1<GoalSettingViewModel.GoalSettingUI, Unit> function12 = new Function1<GoalSettingViewModel.GoalSettingUI, Unit>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoalSettingViewModel.GoalSettingUI goalSettingUI) {
                invoke2(goalSettingUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GoalSettingViewModel.GoalSettingUI goalSettingUI) {
                GoalSettingActivity.this.userEntity = goalSettingUI.getUserEntity();
                GoalSettingActivity.this.dismissLoadingDialog();
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.x7.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoalSettingActivity.setupViews$lambda$5(function12, obj);
            }
        });
    }

    public final void showCalorieDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, this.calorieList);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_137));
        bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_110));
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.x7.d
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                GoalSettingActivity.showCalorieDialog$lambda$7(this.a, i);
            }
        });
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf((int) this.target.getGoalCalorie()));
        bottomWheelViewDialogCreate.show();
    }

    public final void showDistanceDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, this.distanceList);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_138));
        if (UserConfig.INSTANCE.getInstance().getMetric()) {
            bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_88));
        } else {
            bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_358));
        }
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.x7.e
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                GoalSettingActivity.showDistanceDialog$lambda$8(this.a, i);
            }
        });
        XLog.i(Integer.valueOf((int) this.userEntity.getGoalDistance()));
        bottomWheelViewDialogCreate.setCurrItem(((int) this.target.getGoalDistance()) > 0 ? ((int) this.target.getGoalDistance()) - 1 : 5);
        bottomWheelViewDialogCreate.show();
    }

    public final void showSleepDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, this.hSleepList);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_139));
        bottomWheelViewDialogCreate.setUnitText("h");
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.x7.a
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                GoalSettingActivity.showSleepDialog$lambda$10(this.a, i);
            }
        });
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf((int) this.target.getGoalSleepTime()));
        bottomWheelViewDialogCreate.show();
    }

    public final void showSportDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, this.hList);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_134));
        bottomWheelViewDialogCreate.setUnitText("h");
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.x7.c
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                GoalSettingActivity.showSportDialog$lambda$9(this.a, i);
            }
        });
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(this.target.getGoalSportTime()));
        bottomWheelViewDialogCreate.show();
    }

    public final void showStepDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, this.stepsList);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.qc_text_136));
        bottomWheelViewDialogCreate.setUnitText(getString(R.string.qc_text_82));
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.x7.b
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                GoalSettingActivity.showStepDialog$lambda$6(this.a, i);
            }
        });
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(this.target.getGoalSteps()));
        bottomWheelViewDialogCreate.show();
    }
}
