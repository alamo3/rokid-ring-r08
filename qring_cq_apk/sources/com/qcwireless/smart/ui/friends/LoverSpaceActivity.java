package com.qcwireless.smart.ui.friends;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.MuslimNotificationDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.DeviceToAppSyncEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverSpaceBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.friends.LoverSpaceActivity;
import com.qcwireless.smart.ui.friends.event.LifeEventBus;
import com.qcwireless.smart.ui.friends.event.RefreshLoverSpaceEvent;
import com.qcwireless.smart.ui.friends.ext.ViewExtKt;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.model.LoveLevelModel;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.friends.util.FriendUtilKt;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.qcwireless.smart.ui.friends.vm.PushViewModel;
import com.qcwireless.smart.ui.home.healthy.bean.SleepData;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020\bH\u0016J\b\u0010,\u001a\u00020*H\u0003J\u0012\u0010-\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\u0010\u00100\u001a\u00020*2\u0006\u00101\u001a\u000202H\u0017J\b\u00103\u001a\u00020*H\u0014J\b\u00104\u001a\u00020*H\u0002J\b\u00105\u001a\u00020*H\u0014J\u0016\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u0014J\u0010\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b$\u0010%R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverSpaceActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverSpaceBinding;", "deviceSetting", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "hasLover", "", "getHasLover", "()Z", "setHasLover", "(Z)V", "loverSpaceData", "Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "getLoverSpaceData", "()Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "setLoverSpaceData", "(Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;)V", "loverUid", "", "getLoverUid", "()Ljava/lang/String;", "setLoverUid", "(Ljava/lang/String;)V", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "mineName", "getMineName", "setMineName", "pushViewModel", "Lcom/qcwireless/smart/ui/friends/vm/PushViewModel;", "getPushViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/PushViewModel;", "pushViewModel$delegate", "support", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "initDeviceSetting", "", "isFullScreen", "observer", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onMessageEvent", "messageEvent", "Lcom/qcwireless/smart/base/event/MessageEvent;", "onResume", "openLoverHealthPage", "setupViews", "showCmdRemindDialog", "content", "title", "showLoverView", "hasLove", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoverSpaceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoverSpaceActivity.kt\ncom/qcwireless/smart/ui/friends/LoverSpaceActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 LifeEventBus.kt\ncom/qcwireless/smart/ui/friends/event/LifeEventBusKt\n+ 6 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,535:1\n54#2,3:536\n54#2,3:539\n99#3:542\n99#3:546\n33#4:543\n85#4:544\n33#4:547\n85#4:548\n18#5:545\n16#6,9:549\n25#6,2:559\n86#6,38:561\n27#6:599\n16#6,9:600\n25#6,2:610\n86#6,38:612\n27#6:650\n16#6,9:651\n25#6,2:661\n86#6,38:663\n27#6:701\n16#6,9:702\n25#6,2:712\n86#6,38:714\n27#6:752\n16#6,9:753\n25#6,2:763\n86#6,38:765\n27#6:803\n16#6,9:804\n25#6,2:814\n86#6,38:816\n27#6:854\n16#6,9:855\n25#6,2:865\n86#6,38:867\n27#6:905\n1#7:558\n1#7:609\n1#7:660\n1#7:711\n1#7:762\n1#7:813\n1#7:864\n*S KotlinDebug\n*F\n+ 1 LoverSpaceActivity.kt\ncom/qcwireless/smart/ui/friends/LoverSpaceActivity\n*L\n61#1:536,3\n62#1:539,3\n86#1:542\n146#1:546\n86#1:543\n86#1:544\n146#1:547\n146#1:548\n94#1:545\n324#1:549,9\n324#1:559,2\n324#1:561,38\n324#1:599\n131#1:600,9\n131#1:610,2\n131#1:612,38\n131#1:650\n142#1:651,9\n142#1:661,2\n142#1:663,38\n142#1:701\n267#1:702,9\n267#1:712,2\n267#1:714,38\n267#1:752\n295#1:753,9\n295#1:763,2\n295#1:765,38\n295#1:803\n454#1:804,9\n454#1:814,2\n454#1:816,38\n454#1:854\n480#1:855,9\n480#1:865,2\n480#1:867,38\n480#1:905\n324#1:558\n131#1:609\n142#1:660\n267#1:711\n295#1:762\n454#1:813\n480#1:864\n*E\n"})
public final class LoverSpaceActivity extends BaseActivity {
    private ActivityLoverSpaceBinding binding;
    private DeviceSetting deviceSetting;
    private boolean hasLover;

    @Nullable
    private LoverSpaceModel loverSpaceData;

    @NotNull
    private String loverUid;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @NotNull
    private String mineName;

    /* JADX INFO: renamed from: pushViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pushViewModel;

    @Nullable
    private DeviceFunctionSupport support;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.LoverSpaceActivity$initDeviceSetting$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.LoverSpaceActivity$initDeviceSetting$1", f = "LoverSpaceActivity.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH, 102}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final LoverSpaceActivity loverSpaceActivity = LoverSpaceActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity.initDeviceSetting.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        loverSpaceActivity.deviceSetting = deviceSetting;
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public LoverSpaceActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverSpaceVM>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.LoverSpaceVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoverSpaceVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoverSpaceVM.class), qualifier, b);
            }
        });
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.pushViewModel = LazyKt.lazy(new Function0<PushViewModel>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.PushViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PushViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(PushViewModel.class), b2, b3);
            }
        });
        this.mineName = "";
        this.loverUid = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoverSpaceVM getMViewModel() {
        return (LoverSpaceVM) this.mViewModel.getValue();
    }

    private final PushViewModel getPushViewModel() {
        return (PushViewModel) this.pushViewModel.getValue();
    }

    private final void initDeviceSetting() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    @SuppressLint({"StringFormatMatches"})
    private final void observer() {
        final LoverSpaceVM mViewModel = getMViewModel();
        MutableLiveData<FriendStepModel> loverTodayLD = mViewModel.getLoverTodayLD();
        final Function1<FriendStepModel, Unit> function1 = new Function1<FriendStepModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FriendStepModel friendStepModel) {
                invoke2(friendStepModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FriendStepModel friendStepModel) {
                SleepData sleepData;
                ActivityLoverSpaceBinding activityLoverSpaceBinding = this.this$0.binding;
                ActivityLoverSpaceBinding activityLoverSpaceBinding2 = null;
                if (activityLoverSpaceBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding = null;
                }
                ViewKt.visible(activityLoverSpaceBinding.b);
                String str = "--";
                if (friendStepModel == null) {
                    ActivityLoverSpaceBinding activityLoverSpaceBinding3 = this.this$0.binding;
                    if (activityLoverSpaceBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoverSpaceBinding3 = null;
                    }
                    activityLoverSpaceBinding3.O.setText("--");
                    ActivityLoverSpaceBinding activityLoverSpaceBinding4 = this.this$0.binding;
                    if (activityLoverSpaceBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoverSpaceBinding4 = null;
                    }
                    activityLoverSpaceBinding4.K.setText("--H--M");
                    ActivityLoverSpaceBinding activityLoverSpaceBinding5 = this.this$0.binding;
                    if (activityLoverSpaceBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoverSpaceBinding5 = null;
                    }
                    activityLoverSpaceBinding5.A.setText("--");
                    ActivityLoverSpaceBinding activityLoverSpaceBinding6 = this.this$0.binding;
                    if (activityLoverSpaceBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityLoverSpaceBinding2 = activityLoverSpaceBinding6;
                    }
                    activityLoverSpaceBinding2.x.setText("--%");
                    return;
                }
                ActivityLoverSpaceBinding activityLoverSpaceBinding7 = this.this$0.binding;
                if (activityLoverSpaceBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding7 = null;
                }
                activityLoverSpaceBinding7.O.setText(friendStepModel.getStep() == 0 ? "--" : String.valueOf(friendStepModel.getStep()));
                String sleep = friendStepModel.getSleep();
                if (sleep == null || sleep.length() == 0) {
                    sleepData = null;
                } else {
                    String sleep2 = friendStepModel.getSleep();
                    JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<SleepData>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$observer$1$1$invoke$$inlined$fromJson$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                    sleepData = (SleepData) jsonAdapterAdapter.fromJson(sleep2);
                }
                if (sleepData == null || sleepData.getMin() <= 0) {
                    ActivityLoverSpaceBinding activityLoverSpaceBinding8 = this.this$0.binding;
                    if (activityLoverSpaceBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoverSpaceBinding8 = null;
                    }
                    activityLoverSpaceBinding8.K.setText("--H--M");
                } else {
                    int min = sleepData.getMin() / 60;
                    int min2 = sleepData.getMin() % 60;
                    ActivityLoverSpaceBinding activityLoverSpaceBinding9 = this.this$0.binding;
                    if (activityLoverSpaceBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoverSpaceBinding9 = null;
                    }
                    activityLoverSpaceBinding9.K.setText(min + "H" + min2 + "M");
                }
                Log.d("FriendTest", "lastData.heartRate:" + friendStepModel.getHeartRate());
                ActivityLoverSpaceBinding activityLoverSpaceBinding10 = this.this$0.binding;
                if (activityLoverSpaceBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding10 = null;
                }
                activityLoverSpaceBinding10.A.setText(friendStepModel.getHeartRate() == 0 ? "--" : String.valueOf(friendStepModel.getHeartRate()));
                ActivityLoverSpaceBinding activityLoverSpaceBinding11 = this.this$0.binding;
                if (activityLoverSpaceBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLoverSpaceBinding2 = activityLoverSpaceBinding11;
                }
                TextView textView = activityLoverSpaceBinding2.x;
                if (friendStepModel.getBloodOxygen() != 0) {
                    str = friendStepModel.getBloodOxygen() + "%";
                }
                textView.setText(str);
            }
        };
        loverTodayLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.d2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverSpaceActivity.observer$lambda$17$lambda$12(function1, obj);
            }
        });
        MutableLiveData<LoverSpaceModel> loverSpaceLD = mViewModel.getLoverSpaceLD();
        final Function1<LoverSpaceModel, Unit> function12 = new Function1<LoverSpaceModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$observer$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoverSpaceModel loverSpaceModel) {
                invoke2(loverSpaceModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LoverSpaceModel loverSpaceModel) {
                String string;
                ActivityLoverSpaceBinding activityLoverSpaceBinding = null;
                String nick = loverSpaceModel != null ? loverSpaceModel.getNick() : null;
                String email = loverSpaceModel != null ? loverSpaceModel.getEmail() : null;
                ActivityLoverSpaceBinding activityLoverSpaceBinding2 = this.this$0.binding;
                if (activityLoverSpaceBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding2 = null;
                }
                TextView textView = activityLoverSpaceBinding2.H;
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String string2 = this.this$0.getString(R.string.lover_text_17);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (nick == null || nick.length() == 0) {
                    nick = StringExtKt.emailPreName(email);
                }
                FriendStepModel value = mViewModel.getLoverTodayLD().getValue();
                if (value == null || (string = value.toString()) == null) {
                    string = "0";
                }
                String str = String.format(string2, Arrays.copyOf(new Object[]{nick, string}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                LoveLevelModel startLoversLevelModel = FriendUtilKt.getStartLoversLevelModel(this.this$0.getMViewModel().getLoveStartTime());
                ActivityLoverSpaceBinding activityLoverSpaceBinding3 = this.this$0.binding;
                if (activityLoverSpaceBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding3 = null;
                }
                activityLoverSpaceBinding3.h.setImageResource(FriendUtilKt.getLoveLevelIcon(startLoversLevelModel.getLevel()));
                ActivityLoverSpaceBinding activityLoverSpaceBinding4 = this.this$0.binding;
                if (activityLoverSpaceBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding4 = null;
                }
                activityLoverSpaceBinding4.s.setProgress(RangesKt.coerceIn(startLoversLevelModel.getProgress(), 0, 100));
                ActivityLoverSpaceBinding activityLoverSpaceBinding5 = this.this$0.binding;
                if (activityLoverSpaceBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding5 = null;
                }
                activityLoverSpaceBinding5.i.setImageResource(FriendUtilKt.getLoveLevelIconUn(startLoversLevelModel.getLevel() + 1));
                int daysDifference = FriendUtilKt.getDaysDifference(loverSpaceModel.getTogetherDate());
                String string3 = this.this$0.getString(R.string.friends_text_27);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String str2 = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(daysDifference)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                SpannableString spannableString = new SpannableString(str2);
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, String.valueOf(daysDifference), 0, false, 6, (Object) null);
                int length = String.valueOf(daysDifference).length() + iIndexOf$default;
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.this$0, R.color.color_lovers_1)), iIndexOf$default, length, 33);
                spannableString.setSpan(new RelativeSizeSpan(1.44f), iIndexOf$default, length, 33);
                ActivityLoverSpaceBinding activityLoverSpaceBinding6 = this.this$0.binding;
                if (activityLoverSpaceBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding6 = null;
                }
                activityLoverSpaceBinding6.G.setText(spannableString);
                ActivityLoverSpaceBinding activityLoverSpaceBinding7 = this.this$0.binding;
                if (activityLoverSpaceBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding7 = null;
                }
                TextView textView2 = activityLoverSpaceBinding7.B;
                String nick2 = loverSpaceModel.getNick();
                textView2.setText((nick2 == null || nick2.length() == 0) ? StringExtKt.emailPreName(loverSpaceModel.getEmail()) : loverSpaceModel.getNick());
                ActivityLoverSpaceBinding activityLoverSpaceBinding8 = this.this$0.binding;
                if (activityLoverSpaceBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding8 = null;
                }
                TextView textView3 = activityLoverSpaceBinding8.E;
                String nick3 = loverSpaceModel.getNick();
                textView3.setText((nick3 == null || nick3.length() == 0) ? StringExtKt.emailPreName(loverSpaceModel.getEmail()) : loverSpaceModel.getNick());
                ActivityLoverSpaceBinding activityLoverSpaceBinding9 = this.this$0.binding;
                if (activityLoverSpaceBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLoverSpaceBinding = activityLoverSpaceBinding9;
                }
                TextView textView4 = activityLoverSpaceBinding.F;
                String string4 = this.this$0.getString(R.string.friends_text_28);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String str3 = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(loverSpaceModel.getCertificateNum())}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView4.setText(str3);
            }
        };
        loverSpaceLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.m2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverSpaceActivity.observer$lambda$17$lambda$13(function12, obj);
            }
        });
        MutableLiveData<UserEntity> userLD = mViewModel.getUserLD();
        final Function1<UserEntity, Unit> function13 = new Function1<UserEntity, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$observer$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserEntity userEntity) {
                invoke2(userEntity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UserEntity userEntity) {
                ActivityLoverSpaceBinding activityLoverSpaceBinding = this.this$0.binding;
                if (activityLoverSpaceBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding = null;
                }
                activityLoverSpaceBinding.I.setText(userEntity.getNickName().length() == 0 ? StringExtKt.emailPreName(UserConfig.INSTANCE.getInstance().getUserEmail()) : userEntity.getNickName());
            }
        };
        userLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.n2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverSpaceActivity.observer$lambda$17$lambda$14(function13, obj);
            }
        });
        MutableLiveData<Boolean> userEmptyLD = mViewModel.getUserEmptyLD();
        final Function1<Boolean, Unit> function14 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$observer$1$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                ActivityLoverSpaceBinding activityLoverSpaceBinding = this.this$0.binding;
                if (activityLoverSpaceBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverSpaceBinding = null;
                }
                activityLoverSpaceBinding.I.setText(StringExtKt.emailPreName(UserConfig.INSTANCE.getInstance().getUserEmail()));
            }
        };
        userEmptyLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.o2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverSpaceActivity.observer$lambda$17$lambda$15(function14, obj);
            }
        });
        MutableLiveData<Boolean> hasLoverLD = mViewModel.getHasLoverLD();
        final Function1<Boolean, Unit> function15 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$observer$1$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                XLog.tag("LoverSpaceTest").i("hasLoverLD.observe:" + bool);
                LoverSpaceActivity loverSpaceActivity = this.this$0;
                Intrinsics.checkNotNull(bool);
                loverSpaceActivity.showLoverView(bool.booleanValue());
            }
        };
        hasLoverLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.p2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverSpaceActivity.observer$lambda$17$lambda$16(function15, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$17$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$17$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$17$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$17$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$17$lambda$16(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046 A[PHI: r0
  0x0046: PHI (r0v17 java.lang.String) = (r0v12 java.lang.String), (r0v23 java.lang.String) binds: [B:14:0x005d, B:10:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void openLoverHealthPage() {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.LoverSpaceActivity.openLoverHealthPage():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(LoverSpaceActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Pair pair = new Pair(LoverCertificateListActivity.TOGETHER_DAYS, Integer.valueOf(FriendUtilKt.getDaysDifference(this$0.getMViewModel().getLoveStartTime())));
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(pair);
        Intent intent = new Intent(this$0, (Class<?>) LoverCertificateListActivity.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11$lambda$1(LoverSpaceActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) InviterUserActivity.class);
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
    public static final void setupViews$lambda$11$lambda$10(LoverSpaceActivity this$0, View view) {
        String strEmailPreName;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getMViewModel().getLoverSpaceLD().getValue() != null) {
            LoverSpaceModel value = this$0.getMViewModel().getLoverSpaceLD().getValue();
            Intrinsics.checkNotNull(value);
            String nick = value.getNick();
            if (nick == null || nick.length() == 0) {
                LoverSpaceModel value2 = this$0.getMViewModel().getLoverSpaceLD().getValue();
                Intrinsics.checkNotNull(value2);
                strEmailPreName = StringExtKt.emailPreName(value2.getEmail());
            } else {
                LoverSpaceModel value3 = this$0.getMViewModel().getLoverSpaceLD().getValue();
                Intrinsics.checkNotNull(value3);
                strEmailPreName = value3.getNick();
                if (strEmailPreName == null) {
                    strEmailPreName = "";
                }
            }
            LoverSpaceModel value4 = this$0.getMViewModel().getLoverSpaceLD().getValue();
            Intrinsics.checkNotNull(value4);
            List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("user_id", value4.getUid()), new Pair("nick_name", strEmailPreName)});
            ArrayList<Pair> arrayList = new ArrayList();
            if (listListOf != null) {
                arrayList.addAll(listListOf);
            }
            Intent intent = new Intent(this$0, (Class<?>) LoverStepListActivity.class);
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
    public static final void setupViews$lambda$11$lambda$8$lambda$2(ActivityLoverSpaceBinding this_run, DeviceFunctionSupport s, TouchControlResp touchControlResp) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(s, "$s");
        if (touchControlResp.getAppType() == 10) {
            this_run.t.setChecked(true);
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(true);
        } else {
            this_run.t.setChecked(false);
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(false);
        }
        UserConfig.INSTANCE.getInstance().save();
        XLog.i(new Gson().toJson(touchControlResp));
        QJavaApplication.getInstance().setTouchSleepTime(touchControlResp.getSleepTime());
        if (s.getSupportLoverInteract()) {
            ViewKt.visible(this_run.c);
            ViewKt.visible(this_run.J);
        } else {
            ViewKt.gone(this_run.c);
            ViewKt.gone(this_run.J);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11$lambda$8$lambda$7(LoverSpaceActivity this$0, ActivityLoverSpaceBinding this_run, DeviceFunctionSupport s, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(s, "$s");
        if (compoundButton.isPressed()) {
            DeviceSetting deviceSetting = null;
            if (!NetWorkUtils.INSTANCE.isNetworkAvailable(this$0)) {
                String string = this$0.getString(R.string.qc_text_223);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                this_run.t.isChecked();
                return;
            }
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setLoverRemindOpen(z);
            companion.getInstance().save();
            if (z) {
                PushViewModel.upPushCid$default(this$0.getPushViewModel(), companion.getInstance().getPushCid(), 1, null, 4, null);
            } else {
                PushViewModel.upPushCid$default(this$0.getPushViewModel(), companion.getInstance().getPushCid(), 0, null, 4, null);
            }
            int i = z ? 10 : 0;
            if (s.getSupportGesture()) {
                CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(i, false, 1, 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f6.q2
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        LoverSpaceActivity.setupViews$lambda$11$lambda$8$lambda$7$lambda$3((TouchControlResp) baseRspCmd);
                    }
                });
                DeviceSetting deviceSetting2 = this$0.deviceSetting;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting2 = null;
                }
                deviceSetting2.setGestureSwitch(z);
                if (i == 10) {
                    DeviceSetting deviceSetting3 = this$0.deviceSetting;
                    if (deviceSetting3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting3 = null;
                    }
                    deviceSetting3.setTouchSwitch(false);
                    CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(0, true, 0, QJavaApplication.getInstance().getTouchSleepTime()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f6.r2
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public final void onDataResponse(BaseRspCmd baseRspCmd) {
                            LoverSpaceActivity.setupViews$lambda$11$lambda$8$lambda$7$lambda$4((TouchControlResp) baseRspCmd);
                        }
                    });
                }
            } else if (s.getSupportTouch()) {
                CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(i, true, 1, QJavaApplication.getInstance().getTouchSleepTime()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f6.s2
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        LoverSpaceActivity.setupViews$lambda$11$lambda$8$lambda$7$lambda$5((TouchControlResp) baseRspCmd);
                    }
                });
                DeviceSetting deviceSetting4 = this$0.deviceSetting;
                if (deviceSetting4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting4 = null;
                }
                deviceSetting4.setTouchSwitch(z);
                if (i == 10) {
                    DeviceSetting deviceSetting5 = this$0.deviceSetting;
                    if (deviceSetting5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting5 = null;
                    }
                    deviceSetting5.setGestureSwitch(false);
                    CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(0, false, 1, QJavaApplication.getInstance().getTouchSleepTime()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f6.t2
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public final void onDataResponse(BaseRspCmd baseRspCmd) {
                            LoverSpaceActivity.setupViews$lambda$11$lambda$8$lambda$7$lambda$6((TouchControlResp) baseRspCmd);
                        }
                    });
                }
            }
            if (z) {
                String string2 = this$0.getString(R.string.qc_muslim_59);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = this$0.getString(R.string.qc_muslim_58);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                this$0.showCmdRemindDialog(string2, string3);
            }
            DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
            DeviceSetting deviceSetting6 = this$0.deviceSetting;
            if (deviceSetting6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting6;
            }
            getInstance.saveDeviceSetting(deviceSetting);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11$lambda$8$lambda$7$lambda$3(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11$lambda$8$lambda$7$lambda$4(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11$lambda$8$lambda$7$lambda$5(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11$lambda$8$lambda$7$lambda$6(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$11$lambda$9(LoverSpaceActivity this$0, View view) {
        String strEmailPreName;
        String uid;
        String json;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserEntity value = this$0.getMViewModel().getUserLD().getValue();
        String nickName = value != null ? value.getNickName() : null;
        String str = "";
        if (nickName == null || nickName.length() == 0) {
            strEmailPreName = StringExtKt.emailPreName(UserConfig.INSTANCE.getInstance().getUserEmail());
        } else {
            UserEntity value2 = this$0.getMViewModel().getUserLD().getValue();
            if (value2 == null || (strEmailPreName = value2.getNickName()) == null) {
                strEmailPreName = "";
            }
        }
        Pair pair = new Pair("mine_name", strEmailPreName);
        LoverSpaceModel value3 = this$0.getMViewModel().getLoverSpaceLD().getValue();
        if (value3 != null && (json = MoshiUtilsKt.toJson(value3)) != null) {
            str = json;
        }
        Pair pair2 = new Pair("lover_data", str);
        LoverSpaceModel value4 = this$0.getMViewModel().getLoverSpaceLD().getValue();
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, new Pair("lover_uid", Long.valueOf((value4 == null || (uid = value4.getUid()) == null) ? 0L : Long.parseLong(uid)))});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) LoverMemorialActivity.class);
        for (Pair pair3 : arrayList) {
            if (pair3 != null) {
                String str2 = (String) pair3.getFirst();
                Object second = pair3.getSecond();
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
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCmdRemindDialog$lambda$22(FragmentActivity activity, MuslimNotificationDialog dialog) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        if (activity.isFinishing() || activity.getSupportFragmentManager().isStateSaved()) {
            return;
        }
        dialog.show(activity.getSupportFragmentManager(), "cmd_remind_notification");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoverView(boolean hasLove) {
        XLog.tag("LoverSpaceTest").i("showLoverView:" + hasLove);
        ActivityLoverSpaceBinding activityLoverSpaceBinding = null;
        if (hasLove) {
            ActivityLoverSpaceBinding activityLoverSpaceBinding2 = this.binding;
            if (activityLoverSpaceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverSpaceBinding2 = null;
            }
            ImageView imageView = activityLoverSpaceBinding2.u.f;
            ViewKt.visible(imageView);
            imageView.setImageResource(R.mipmap.ic_lover_space_setting);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.j2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LoverSpaceActivity.showLoverView$lambda$19$lambda$18(this.a, view);
                }
            });
            ActivityLoverSpaceBinding activityLoverSpaceBinding3 = this.binding;
            if (activityLoverSpaceBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverSpaceBinding3 = null;
            }
            activityLoverSpaceBinding3.o.setImageResource(R.mipmap.ic_lover_space_main_bg);
            ActivityLoverSpaceBinding activityLoverSpaceBinding4 = this.binding;
            if (activityLoverSpaceBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverSpaceBinding4 = null;
            }
            ViewKt.gone(activityLoverSpaceBinding4.g);
            ActivityLoverSpaceBinding activityLoverSpaceBinding5 = this.binding;
            if (activityLoverSpaceBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLoverSpaceBinding = activityLoverSpaceBinding5;
            }
            ViewKt.visible(activityLoverSpaceBinding.r);
            return;
        }
        ActivityLoverSpaceBinding activityLoverSpaceBinding6 = this.binding;
        if (activityLoverSpaceBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding6 = null;
        }
        ImageView imageView2 = activityLoverSpaceBinding6.u.f;
        ViewKt.visible(imageView2);
        imageView2.setImageResource(R.mipmap.ic_lover_invite_list);
        ActivityLoverSpaceBinding activityLoverSpaceBinding7 = this.binding;
        if (activityLoverSpaceBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding7 = null;
        }
        activityLoverSpaceBinding7.o.setImageResource(R.mipmap.ic_lover_space_bg);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverSpaceActivity.showLoverView$lambda$21$lambda$20(this.a, view);
            }
        });
        ActivityLoverSpaceBinding activityLoverSpaceBinding8 = this.binding;
        if (activityLoverSpaceBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding8 = null;
        }
        ViewKt.gone(activityLoverSpaceBinding8.r);
        ActivityLoverSpaceBinding activityLoverSpaceBinding9 = this.binding;
        if (activityLoverSpaceBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoverSpaceBinding = activityLoverSpaceBinding9;
        }
        ViewKt.visible(activityLoverSpaceBinding.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoverView$lambda$19$lambda$18(LoverSpaceActivity this$0, View view) {
        String strEmailPreName;
        String json;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserEntity value = this$0.getMViewModel().getUserLD().getValue();
        String nickName = value != null ? value.getNickName() : null;
        String str = "";
        if (nickName == null || nickName.length() == 0) {
            strEmailPreName = StringExtKt.emailPreName(UserConfig.INSTANCE.getInstance().getUserEmail());
        } else {
            UserEntity value2 = this$0.getMViewModel().getUserLD().getValue();
            if (value2 == null || (strEmailPreName = value2.getNickName()) == null) {
                strEmailPreName = "";
            }
        }
        Pair pair = new Pair("mine_name", strEmailPreName);
        LoverSpaceModel value3 = this$0.getMViewModel().getLoverSpaceLD().getValue();
        if (value3 != null && (json = MoshiUtilsKt.toJson(value3)) != null) {
            str = json;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, new Pair("lover_data", str)});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) DeleteLoverActivity.class);
        for (Pair pair2 : arrayList) {
            if (pair2 != null) {
                String str2 = (String) pair2.getFirst();
                Object second = pair2.getSecond();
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
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoverView$lambda$21$lambda$20(LoverSpaceActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) LoverInviteListActivity.class);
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

    public final boolean getHasLover() {
        return this.hasLover;
    }

    @Nullable
    public final LoverSpaceModel getLoverSpaceData() {
        return this.loverSpaceData;
    }

    @NotNull
    public final String getLoverUid() {
        return this.loverUid;
    }

    @NotNull
    public final String getMineName() {
        return this.mineName;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLoverSpaceBinding activityLoverSpaceBindingInflate = ActivityLoverSpaceBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverSpaceBindingInflate, "inflate(...)");
        this.binding = activityLoverSpaceBindingInflate;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (!companion.getInstance().isLogin() || !companion.getInstance().getSupportLoverSpace()) {
            finish();
        }
        ActivityLoverSpaceBinding activityLoverSpaceBinding = this.binding;
        if (activityLoverSpaceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding = null;
        }
        ConstraintLayout root = activityLoverSpaceBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        String stringExtra = getIntent().getStringExtra("lover_data");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("mine_name");
        this.mineName = stringExtra2 != null ? stringExtra2 : "";
        this.hasLover = getIntent().getBooleanExtra(DeleteLoverActivity.HAS_LOVER, false);
        XLog.tag("LoverSpaceTest").i("mineName:" + this.mineName + ",hasLover:" + this.hasLover);
        if (stringExtra.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<LoverSpaceModel>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$onCreate$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            LoverSpaceModel loverSpaceModel = (LoverSpaceModel) jsonAdapterAdapter.fromJson(stringExtra);
            this.loverSpaceData = loverSpaceModel;
            if (loverSpaceModel != null) {
                LoverSpaceVM mViewModel = getMViewModel();
                LoverSpaceModel loverSpaceModel2 = this.loverSpaceData;
                Intrinsics.checkNotNull(loverSpaceModel2);
                mViewModel.setLoveStartTime(loverSpaceModel2.getTogetherDate());
            }
        }
        XLog.tag("LoverSpaceTest").i("setupViews hasLover:" + this.hasLover);
        showLoverView(this.hasLover);
        getMViewModel().getLoverSpaceInfo(this.loverSpaceData);
        new LifeEventBus(this, RefreshLoverSpaceEvent.class, new Function1<RefreshLoverSpaceEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity.onCreate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RefreshLoverSpaceEvent refreshLoverSpaceEvent) {
                invoke2(refreshLoverSpaceEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RefreshLoverSpaceEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LoverSpaceActivity.this.getMViewModel().getLoverSpaceInfo(null);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!(messageEvent instanceof BluetoothEvent)) {
            if ((messageEvent instanceof DeviceToAppSyncEvent) && ((DeviceToAppSyncEvent) messageEvent).getType() == 42) {
                initDeviceSetting();
                return;
            }
            return;
        }
        if (((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initDeviceSetting();
    }

    public final void setHasLover(boolean z) {
        this.hasLover = z;
    }

    public final void setLoverSpaceData(@Nullable LoverSpaceModel loverSpaceModel) {
        this.loverSpaceData = loverSpaceModel;
    }

    public final void setLoverUid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loverUid = str;
    }

    public final void setMineName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mineName = str;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        initDeviceSetting();
        observer();
        ActivityLoverSpaceBinding activityLoverSpaceBinding = this.binding;
        final ActivityLoverSpaceBinding activityLoverSpaceBinding2 = null;
        if (activityLoverSpaceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding = null;
        }
        activityLoverSpaceBinding.u.h.setText(getString(R.string.friends_text_1));
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String string = getString(companion.getInstance().getIsBindBand() ? R.string.lover_text_47 : R.string.lover_text_46);
        Intrinsics.checkNotNull(string);
        ActivityLoverSpaceBinding activityLoverSpaceBinding3 = this.binding;
        if (activityLoverSpaceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding3 = null;
        }
        TextView textView = activityLoverSpaceBinding3.J;
        String string2 = getString(R.string.friends_text_30);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string, string}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        ActivityLoverSpaceBinding activityLoverSpaceBinding4 = this.binding;
        if (activityLoverSpaceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding4 = null;
        }
        TextView textView2 = activityLoverSpaceBinding4.D;
        String string3 = getString(R.string.friends_text_13);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str2 = String.format(string3, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        getMViewModel().getLocalUserInfo();
        ActivityLoverSpaceBinding activityLoverSpaceBinding5 = this.binding;
        if (activityLoverSpaceBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverSpaceBinding5 = null;
        }
        activityLoverSpaceBinding5.F.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverSpaceActivity.setupViews$lambda$0(this.a, view);
            }
        });
        ActivityLoverSpaceBinding activityLoverSpaceBinding6 = this.binding;
        if (activityLoverSpaceBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoverSpaceBinding2 = activityLoverSpaceBinding6;
        }
        activityLoverSpaceBinding2.C.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.e2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverSpaceActivity.setupViews$lambda$11$lambda$1(this.a, view);
            }
        });
        String deviceSupportList = companion.getInstance().getDeviceSupportList();
        if (deviceSupportList.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$setupViews$lambda$11$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            this.support = (DeviceFunctionSupport) jsonAdapterAdapter.fromJson(deviceSupportList);
        }
        if (this.support == null) {
            this.support = new DeviceFunctionSupport(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 2097151, null);
        }
        final DeviceFunctionSupport deviceFunctionSupport = this.support;
        if (deviceFunctionSupport != null) {
            CommandHandle.getInstance().executeReqCmd(TouchControlReq.getReadInstance(!deviceFunctionSupport.getSupportGesture()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f6.f2
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    LoverSpaceActivity.setupViews$lambda$11$lambda$8$lambda$2(activityLoverSpaceBinding2, deviceFunctionSupport, (TouchControlResp) baseRspCmd);
                }
            });
            activityLoverSpaceBinding2.t.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.f6.g2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    LoverSpaceActivity.setupViews$lambda$11$lambda$8$lambda$7(this.a, activityLoverSpaceBinding2, deviceFunctionSupport, compoundButton, z);
                }
            });
        }
        activityLoverSpaceBinding2.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.h2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverSpaceActivity.setupViews$lambda$11$lambda$9(this.a, view);
            }
        });
        activityLoverSpaceBinding2.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.i2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverSpaceActivity.setupViews$lambda$11$lambda$10(this.a, view);
            }
        });
        LinearLayout llHealthMore = activityLoverSpaceBinding2.q;
        Intrinsics.checkNotNullExpressionValue(llHealthMore, "llHealthMore");
        ViewExtKt.setSingleClickListener$default(llHealthMore, 0L, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity$setupViews$2$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.openLoverHealthPage();
            }
        }, 1, null);
    }

    public final void showCmdRemindDialog(@NotNull String content, @NotNull String title) {
        View decorView;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        MuslimNotificationDialog.Builder builder = new MuslimNotificationDialog.Builder();
        String string = getString(R.string.qc_muslim_13);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final MuslimNotificationDialog muslimNotificationDialogBuild = builder.setConfirmMessage(string).setTitle(title).setContent(content).build();
        Activity activity = ActivityHelper.a.topActivity();
        final FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        if (fragmentActivity.getSupportFragmentManager().isStateSaved()) {
            Window window = fragmentActivity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.post(new Runnable() { // from class: com.realsil.sdk.bbpro.f6.l2
                    @Override // java.lang.Runnable
                    public final void run() {
                        LoverSpaceActivity.showCmdRemindDialog$lambda$22(fragmentActivity, muslimNotificationDialogBuild);
                    }
                });
            }
        } else {
            muslimNotificationDialogBuild.show(fragmentActivity.getSupportFragmentManager(), "cmd_remind_notification");
        }
        muslimNotificationDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverSpaceActivity.showCmdRemindDialog.2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }
        });
    }
}
