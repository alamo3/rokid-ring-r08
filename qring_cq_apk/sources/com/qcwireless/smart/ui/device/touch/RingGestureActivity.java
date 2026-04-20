package com.qcwireless.smart.ui.device.touch;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomWheelViewDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.DeviceFunctionEvent;
import com.qcwireless.smart.base.event.DeviceToAppSyncEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityGestureBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.device.touch.RingGestureActivity;
import com.qcwireless.smart.ui.device.touch.adapter.RevisionAdapter;
import com.qcwireless.smart.ui.device.touch.bean.SoftwareInstall;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\"R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/RingGestureActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "initDeviceSetting", "showStrengthSelectionDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "initData", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "saveDeviceSetting", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "Lcom/qcwireless/smart/databinding/ActivityGestureBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityGestureBinding;", "binding", "Lcom/qcwireless/smart/ui/device/touch/adapter/RevisionAdapter;", "b", "Lcom/qcwireless/smart/ui/device/touch/adapter/RevisionAdapter;", "adapter", "", "Lcom/qcwireless/smart/ui/device/touch/bean/SoftwareInstall;", "c", "Ljava/util/List;", "softInstallList", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "support", "", "e", "strength", "", "f", "I", "currStrength", "g", "appType", "h", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "", "i", "Z", "showCamera", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRingGestureActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RingGestureActivity.kt\ncom/qcwireless/smart/ui/device/touch/RingGestureActivity\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 4 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n99#2:514\n99#2:517\n33#3:515\n85#3:516\n33#3:518\n85#3:519\n16#4,9:520\n25#4,2:530\n86#4,38:532\n27#4:570\n1#5:529\n*S KotlinDebug\n*F\n+ 1 RingGestureActivity.kt\ncom/qcwireless/smart/ui/device/touch/RingGestureActivity\n*L\n78#1:514\n221#1:517\n78#1:515\n78#1:516\n221#1:518\n221#1:519\n93#1:520,9\n93#1:530,2\n93#1:532,38\n93#1:570\n93#1:529\n*E\n"})
public final class RingGestureActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityGestureBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public RevisionAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceFunctionSupport support;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int appType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List softInstallList = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List strength = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int currStrength = 1;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean showCamera = true;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.touch.RingGestureActivity$initDeviceSetting$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.touch.RingGestureActivity$initDeviceSetting$1", f = "RingGestureActivity.kt", i = {}, l = {57, 58}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RingGestureActivity.this.new AnonymousClass1(continuation);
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
            final RingGestureActivity ringGestureActivity = RingGestureActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.touch.RingGestureActivity.initDeviceSetting.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        ringGestureActivity.deviceSetting = deviceSetting;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initData$lambda$7(RingGestureActivity this$0, TouchControlResp touchControlResp) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(touchControlResp));
        if (touchControlResp.isTouch()) {
            return;
        }
        this$0.softInstallList.clear();
        this$0.appType = touchControlResp.getAppType();
        int appType = touchControlResp.getAppType();
        if (appType == 0) {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = true;
        } else if (appType == 1) {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z = true;
        } else if (appType == 2) {
            z = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z2 = true;
        } else if (appType == 4) {
            z = false;
            z2 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z3 = true;
        } else if (appType == 5) {
            z = false;
            z2 = false;
            z3 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z4 = true;
        } else if (appType == 8) {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z6 = false;
            z7 = false;
            z5 = true;
        } else if (appType != 10) {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z7 = false;
            z6 = true;
        }
        DeviceFunctionSupport deviceFunctionSupport = this$0.support;
        Intrinsics.checkNotNull(deviceFunctionSupport);
        if (deviceFunctionSupport.getSupportRingMusic()) {
            if (z) {
                List list = this$0.softInstallList;
                String string = this$0.getString(R.string.qc_text_801010);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = this$0.getString(R.string.ring_text_mine_9);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                list.add(new SoftwareInstall(string, string2, 1, true));
            } else {
                List list2 = this$0.softInstallList;
                String string3 = this$0.getString(R.string.qc_text_801010);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = this$0.getString(R.string.ring_text_mine_9);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                list2.add(new SoftwareInstall(string3, string4, 1, false));
            }
        }
        DeviceFunctionSupport deviceFunctionSupport2 = this$0.support;
        Intrinsics.checkNotNull(deviceFunctionSupport2);
        if (deviceFunctionSupport2.getSupportRingVideo()) {
            if (z2) {
                List list3 = this$0.softInstallList;
                String string5 = this$0.getString(R.string.qc_text_801011);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = this$0.getString(R.string.ring_text_mine_10);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                list3.add(new SoftwareInstall(string5, string6, 2, true));
            } else {
                List list4 = this$0.softInstallList;
                String string7 = this$0.getString(R.string.qc_text_801011);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = this$0.getString(R.string.ring_text_mine_10);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                list4.add(new SoftwareInstall(string7, string8, 2, false));
            }
        }
        DeviceFunctionSupport deviceFunctionSupport3 = this$0.support;
        Intrinsics.checkNotNull(deviceFunctionSupport3);
        if (deviceFunctionSupport3.getSupportRingEbook()) {
            if (z3) {
                List list5 = this$0.softInstallList;
                String string9 = this$0.getString(R.string.qc_text_801021);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                String string10 = this$0.getString(R.string.ring_text_mine_11);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                list5.add(new SoftwareInstall(string9, string10, 4, true));
            } else {
                List list6 = this$0.softInstallList;
                String string11 = this$0.getString(R.string.qc_text_801021);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                String string12 = this$0.getString(R.string.ring_text_mine_11);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                list6.add(new SoftwareInstall(string11, string12, 4, false));
            }
        }
        DeviceFunctionSupport deviceFunctionSupport4 = this$0.support;
        Intrinsics.checkNotNull(deviceFunctionSupport4);
        if (deviceFunctionSupport4.getSupportCamera() && this$0.showCamera) {
            if (z4) {
                List list7 = this$0.softInstallList;
                String string13 = this$0.getString(R.string.ring_text_heart_5);
                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                String string14 = this$0.getString(R.string.ring_text_mine_35);
                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                list7.add(new SoftwareInstall(string13, string14, 5, true));
            } else {
                List list8 = this$0.softInstallList;
                String string15 = this$0.getString(R.string.ring_text_heart_5);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                String string16 = this$0.getString(R.string.ring_text_mine_35);
                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                list8.add(new SoftwareInstall(string15, string16, 5, false));
            }
        }
        DeviceFunctionSupport deviceFunctionSupport5 = this$0.support;
        Intrinsics.checkNotNull(deviceFunctionSupport5);
        if (deviceFunctionSupport5.getSupportHeartMeasure()) {
            if (z5) {
                List list9 = this$0.softInstallList;
                String string17 = this$0.getString(R.string.ring_text_mine_13);
                Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                String string18 = this$0.getString(R.string.ring_text_mine_12);
                Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                list9.add(new SoftwareInstall(string17, string18, 8, true));
            } else {
                List list10 = this$0.softInstallList;
                String string19 = this$0.getString(R.string.ring_text_mine_13);
                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                String string20 = this$0.getString(R.string.ring_text_mine_12);
                Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                list10.add(new SoftwareInstall(string19, string20, 8, false));
            }
        }
        DeviceFunctionSupport deviceFunctionSupport6 = this$0.support;
        Intrinsics.checkNotNull(deviceFunctionSupport6);
        if (deviceFunctionSupport6.getSupportLoverInteract()) {
            if (z6) {
                List list11 = this$0.softInstallList;
                String string21 = this$0.getString(R.string.ring_text_mine_200);
                Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                String string22 = this$0.getString(R.string.ring_text_mine_201);
                Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                list11.add(new SoftwareInstall(string21, string22, 10, true));
            } else {
                List list12 = this$0.softInstallList;
                String string23 = this$0.getString(R.string.ring_text_mine_200);
                Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                String string24 = this$0.getString(R.string.ring_text_mine_201);
                Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                list12.add(new SoftwareInstall(string23, string24, 10, false));
            }
        }
        if (z7) {
            List list13 = this$0.softInstallList;
            String string25 = this$0.getString(R.string.qc_text_801013);
            Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
            list13.add(new SoftwareInstall(string25, "", 0, true));
        } else {
            List list14 = this$0.softInstallList;
            String string26 = this$0.getString(R.string.qc_text_801013);
            Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
            list14.add(new SoftwareInstall(string26, "", 0, false));
        }
        ThreadExtKt.ktxRunOnUi(this$0, new RingGestureActivity$initData$1$1(touchControlResp));
    }

    private final void initDeviceSetting() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(RingGestureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) RingGestureGuideActivity.class);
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
    public static final void setupViews$lambda$4(RingGestureActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        Iterator it = this$0.softInstallList.iterator();
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            int i3 = i2 + 1;
            SoftwareInstall softwareInstall = (SoftwareInstall) it.next();
            if (i2 != i) {
                z = false;
            }
            softwareInstall.setCheck(z);
            i2 = i3;
        }
        SoftwareInstall softwareInstall2 = (SoftwareInstall) this$0.softInstallList.get(i);
        this$0.appType = softwareInstall2.getAppType();
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setGestureSwitch(this$0.appType != 0);
        XLog.i(new Gson().toJson(softwareInstall2));
        RevisionAdapter revisionAdapter = this$0.adapter;
        if (revisionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            revisionAdapter = null;
        }
        revisionAdapter.notifyDataSetChanged();
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(softwareInstall2.getAppType(), false, this$0.currStrength, 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.c
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                RingGestureActivity.setupViews$lambda$4$lambda$2((TouchControlResp) baseRspCmd);
            }
        });
        if (this$0.appType != 0) {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setTouchSwitch(false);
            CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(0, true, 0, QJavaApplication.getInstance().getTouchSleepTime()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.d
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    RingGestureActivity.setupViews$lambda$4$lambda$3((TouchControlResp) baseRspCmd);
                }
            });
        }
        if (this$0.appType == 10) {
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(true);
        } else {
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(false);
        }
        UserConfig.INSTANCE.getInstance().save();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting4;
        }
        this$0.saveDeviceSetting(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$2(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$3(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(RingGestureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showStrengthSelectionDialog();
    }

    private final void showStrengthSelectionDialog() {
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, this.strength);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.ring_text_mine_1));
        bottomWheelViewDialogCreate.setUnitText(getString(R.string.ring_text_mine_3));
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.d6.i
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                RingGestureActivity.showStrengthSelectionDialog$lambda$6(this.a, i);
            }
        });
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(this.currStrength));
        bottomWheelViewDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showStrengthSelectionDialog$lambda$6(RingGestureActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(Integer.valueOf(i));
        this$0.currStrength = Integer.parseInt((String) this$0.strength.get(i));
        ActivityGestureBinding activityGestureBinding = this$0.binding;
        if (activityGestureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGestureBinding = null;
        }
        TextView textView = activityGestureBinding.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.ring_text_mine_2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this$0.strength.get(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        CommandHandle.getInstance().executeReqCmdNoCallback(TouchControlReq.getWriteInstance(this$0.appType, false, this$0.currStrength, 0));
    }

    public final void initData() {
        String deviceSupportList = UserConfig.INSTANCE.getInstance().getDeviceSupportList();
        if (deviceSupportList.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.device.touch.RingGestureActivity$initData$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            this.support = (DeviceFunctionSupport) jsonAdapterAdapter.fromJson(deviceSupportList);
        }
        if (this.support == null) {
            this.support = new DeviceFunctionSupport(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 2097151, null);
        }
        this.softInstallList.clear();
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getReadInstance(false), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.h
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                RingGestureActivity.initData$lambda$7(this.a, (TouchControlResp) baseRspCmd);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGestureBinding activityGestureBindingInflate = ActivityGestureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityGestureBindingInflate, "inflate(...)");
        this.binding = activityGestureBindingInflate;
        if (activityGestureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGestureBindingInflate = null;
        }
        ConstraintLayout root = activityGestureBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            DeviceSetting deviceSetting = this.deviceSetting;
            DeviceSetting deviceSetting2 = null;
            if (deviceSetting == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting = null;
            }
            deviceSetting.setGestureSwitch(this.appType != 0);
            DeviceSetting deviceSetting3 = this.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            if (deviceSetting3.getGestureSwitch()) {
                DeviceSetting deviceSetting4 = this.deviceSetting;
                if (deviceSetting4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting4 = null;
                }
                deviceSetting4.setTouchSwitch(false);
            }
            DeviceSetting deviceSetting5 = this.deviceSetting;
            if (deviceSetting5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting2 = deviceSetting5;
            }
            saveDeviceSetting(deviceSetting2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        EventBus.getDefault().post(new DeviceFunctionEvent(1));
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
        try {
            if (!BleOperateManager.getInstance().isConnected()) {
                String string = getString(R.string.qc_text_75);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                finish();
            }
            if (this.softInstallList.isEmpty()) {
                initDeviceSetting();
                initData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void saveDeviceSetting(@NotNull DeviceSetting deviceSetting) {
        Intrinsics.checkNotNullParameter(deviceSetting, "deviceSetting");
        DeviceSettingRepository.INSTANCE.getGetInstance().saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(deviceSetting)));
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        showLoadingDialogTimeoutNotCancel(1000);
        String deviceSupportList = UserConfig.INSTANCE.getInstance().getDeviceSupportList();
        XLog.i(deviceSupportList);
        if (deviceSupportList.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.device.touch.RingGestureActivity$setupViews$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            DeviceFunctionSupport deviceFunctionSupport = (DeviceFunctionSupport) jsonAdapterAdapter.fromJson(deviceSupportList);
            Intrinsics.checkNotNull(deviceFunctionSupport);
            if (deviceFunctionSupport.getSupportGesture() && deviceFunctionSupport.getSupportTouch()) {
                this.showCamera = false;
            }
        }
        initDeviceSetting();
        int i = 1;
        while (true) {
            int i2 = i + 1;
            this.strength.add(String.valueOf(i));
            if (i2 > 10) {
                break;
            } else {
                i = i2;
            }
        }
        ActivityGestureBinding activityGestureBinding = this.binding;
        ActivityGestureBinding activityGestureBinding2 = null;
        if (activityGestureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGestureBinding = null;
        }
        ViewKt.visible(activityGestureBinding.e.g);
        activityGestureBinding.e.g.setBackgroundResource(R.mipmap.app_desp);
        activityGestureBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d6.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingGestureActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        ActivityGestureBinding activityGestureBinding3 = this.binding;
        if (activityGestureBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGestureBinding3 = null;
        }
        activityGestureBinding3.e.h.setText(getString(R.string.ring_text_temp_8));
        this.adapter = new RevisionAdapter(this.softInstallList);
        ActivityGestureBinding activityGestureBinding4 = this.binding;
        if (activityGestureBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGestureBinding4 = null;
        }
        activityGestureBinding4.c.setLayoutManager(new LinearLayoutManager(getActivity()));
        ActivityGestureBinding activityGestureBinding5 = this.binding;
        if (activityGestureBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGestureBinding5 = null;
        }
        RecyclerView recyclerView = activityGestureBinding5.c;
        RevisionAdapter revisionAdapter = this.adapter;
        if (revisionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            revisionAdapter = null;
        }
        recyclerView.setAdapter(revisionAdapter);
        initData();
        RevisionAdapter revisionAdapter2 = this.adapter;
        if (revisionAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            revisionAdapter2 = null;
        }
        revisionAdapter2.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.d6.f
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                RingGestureActivity.setupViews$lambda$4(this.a, baseQuickAdapter, view, i3);
            }
        });
        ActivityGestureBinding activityGestureBinding6 = this.binding;
        if (activityGestureBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGestureBinding2 = activityGestureBinding6;
        }
        activityGestureBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingGestureActivity.setupViews$lambda$5(this.a, view);
            }
        });
    }
}
