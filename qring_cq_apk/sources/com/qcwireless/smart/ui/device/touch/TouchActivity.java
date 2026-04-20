package com.qcwireless.smart.ui.device.touch;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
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
import com.qcwireless.smart.databinding.ActivityTouchBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.device.touch.TouchActivity;
import com.qcwireless.smart.ui.device.touch.adapter.PoPItemClickAdapter;
import com.qcwireless.smart.ui.device.touch.adapter.RevisionAdapter;
import com.qcwireless.smart.ui.device.touch.bean.PopSelectBean;
import com.qcwireless.smart.ui.device.touch.bean.SoftwareInstall;
import com.squareup.moshi.JsonAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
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
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0003J\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108¨\u0006<"}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/TouchActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "initDeviceSetting", "Landroid/view/View;", "anchorView", "", "selectPosition", "showPopWindow", "(Landroid/view/View;I)V", "Landroid/widget/TextView;", "view", "textView", "(Landroid/widget/TextView;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "onDestroy", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "initData", "", "value", "startAnim", "(F)V", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "saveDeviceSetting", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "Lcom/qcwireless/smart/databinding/ActivityTouchBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityTouchBinding;", "binding", "Lcom/qcwireless/smart/ui/device/touch/adapter/RevisionAdapter;", "b", "Lcom/qcwireless/smart/ui/device/touch/adapter/RevisionAdapter;", "adapter", "", "Lcom/qcwireless/smart/ui/device/touch/bean/SoftwareInstall;", "c", "Ljava/util/List;", "softInstallList", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "support", "e", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "f", "I", "appType", "g", "sleepMin", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTouchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchActivity.kt\ncom/qcwireless/smart/ui/device/touch/TouchActivity\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,623:1\n99#2:624\n33#3:625\n85#3:626\n*S KotlinDebug\n*F\n+ 1 TouchActivity.kt\ncom/qcwireless/smart/ui/device/touch/TouchActivity\n*L\n220#1:624\n220#1:625\n220#1:626\n*E\n"})
public final class TouchActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityTouchBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public RevisionAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceFunctionSupport support;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int appType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List softInstallList = new ArrayList();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int sleepMin = 1;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.touch.TouchActivity$initDeviceSetting$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.touch.TouchActivity$initDeviceSetting$1", f = "TouchActivity.kt", i = {}, l = {83, 84}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TouchActivity.this.new AnonymousClass1(continuation);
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
            final TouchActivity touchActivity = TouchActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.touch.TouchActivity.initDeviceSetting.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        touchActivity.deviceSetting = deviceSetting;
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
    public static final void initData$lambda$5(TouchActivity this$0, TouchControlResp touchControlResp) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(touchControlResp));
        if (touchControlResp.isTouch()) {
            this$0.softInstallList.clear();
            this$0.appType = touchControlResp.getAppType();
            this$0.sleepMin = touchControlResp.getSleepTime();
            QJavaApplication.getInstance().setTouchSleepTime(touchControlResp.getSleepTime());
            int appType = touchControlResp.getAppType();
            if (appType == 0) {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = true;
            } else if (appType == 1) {
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z = true;
            } else if (appType == 2) {
                z = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z2 = true;
            } else if (appType == 3) {
                z = false;
                z2 = false;
                z3 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z4 = true;
            } else if (appType == 4) {
                z = false;
                z2 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z3 = true;
            } else if (appType == 5) {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z5 = true;
            } else if (appType == 8) {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z7 = false;
                z8 = false;
                z6 = true;
            } else if (appType != 10) {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
            } else {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z8 = false;
                z7 = true;
            }
            DeviceFunctionSupport deviceFunctionSupport = this$0.support;
            Intrinsics.checkNotNull(deviceFunctionSupport);
            if (deviceFunctionSupport.getSupportRingMusic()) {
                if (z) {
                    List list = this$0.softInstallList;
                    String string = this$0.getString(R.string.qc_text_801010);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = this$0.getString(R.string.ring_text_mine_15);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    list.add(new SoftwareInstall(string, string2, 1, true));
                } else {
                    List list2 = this$0.softInstallList;
                    String string3 = this$0.getString(R.string.qc_text_801010);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = this$0.getString(R.string.ring_text_mine_15);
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
                    String string6 = this$0.getString(R.string.ring_text_mine_16);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    list3.add(new SoftwareInstall(string5, string6, 2, true));
                } else {
                    List list4 = this$0.softInstallList;
                    String string7 = this$0.getString(R.string.qc_text_801011);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String string8 = this$0.getString(R.string.ring_text_mine_16);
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
                    String string10 = this$0.getString(R.string.ring_text_mine_17);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    list5.add(new SoftwareInstall(string9, string10, 4, true));
                } else {
                    List list6 = this$0.softInstallList;
                    String string11 = this$0.getString(R.string.qc_text_801021);
                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                    String string12 = this$0.getString(R.string.ring_text_mine_17);
                    Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                    list6.add(new SoftwareInstall(string11, string12, 4, false));
                }
            }
            DeviceFunctionSupport deviceFunctionSupport4 = this$0.support;
            Intrinsics.checkNotNull(deviceFunctionSupport4);
            if (deviceFunctionSupport4.getSupportMoslin()) {
                if (z4) {
                    List list7 = this$0.softInstallList;
                    String string13 = this$0.getString(R.string.qc_text_801012);
                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                    String string14 = this$0.getString(R.string.ring_text_mine_18);
                    Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                    list7.add(new SoftwareInstall(string13, string14, 3, true));
                } else {
                    List list8 = this$0.softInstallList;
                    String string15 = this$0.getString(R.string.qc_text_801012);
                    Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                    String string16 = this$0.getString(R.string.ring_text_mine_18);
                    Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                    list8.add(new SoftwareInstall(string15, string16, 3, false));
                }
            }
            DeviceFunctionSupport deviceFunctionSupport5 = this$0.support;
            Intrinsics.checkNotNull(deviceFunctionSupport5);
            if (deviceFunctionSupport5.getSupportCamera()) {
                if (z5) {
                    List list9 = this$0.softInstallList;
                    String string17 = this$0.getString(R.string.ring_text_heart_5);
                    Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                    String string18 = this$0.getString(R.string.ring_text_mine_19);
                    Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                    list9.add(new SoftwareInstall(string17, string18, 5, true));
                } else {
                    List list10 = this$0.softInstallList;
                    String string19 = this$0.getString(R.string.ring_text_heart_5);
                    Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                    String string20 = this$0.getString(R.string.ring_text_mine_162);
                    Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                    list10.add(new SoftwareInstall(string19, string20, 5, false));
                }
            }
            DeviceFunctionSupport deviceFunctionSupport6 = this$0.support;
            Intrinsics.checkNotNull(deviceFunctionSupport6);
            if (deviceFunctionSupport6.getSupportHeartMeasure()) {
                if (z6) {
                    List list11 = this$0.softInstallList;
                    String string21 = this$0.getString(R.string.ring_text_mine_13);
                    Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                    String string22 = this$0.getString(R.string.ring_text_mine_20);
                    Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                    list11.add(new SoftwareInstall(string21, string22, 8, true));
                } else {
                    List list12 = this$0.softInstallList;
                    String string23 = this$0.getString(R.string.ring_text_mine_13);
                    Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                    String string24 = this$0.getString(R.string.ring_text_mine_20);
                    Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                    list12.add(new SoftwareInstall(string23, string24, 8, false));
                }
            }
            DeviceFunctionSupport deviceFunctionSupport7 = this$0.support;
            Intrinsics.checkNotNull(deviceFunctionSupport7);
            if (deviceFunctionSupport7.getSupportLoverInteract()) {
                if (z7) {
                    List list13 = this$0.softInstallList;
                    String string25 = this$0.getString(R.string.ring_text_mine_200);
                    Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                    String string26 = this$0.getString(R.string.ring_text_mine_201);
                    Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                    list13.add(new SoftwareInstall(string25, string26, 10, true));
                } else {
                    List list14 = this$0.softInstallList;
                    String string27 = this$0.getString(R.string.ring_text_mine_200);
                    Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                    String string28 = this$0.getString(R.string.ring_text_mine_201);
                    Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                    list14.add(new SoftwareInstall(string27, string28, 10, false));
                }
            }
            if (z8) {
                List list15 = this$0.softInstallList;
                String string29 = this$0.getString(R.string.qc_text_801013);
                Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                list15.add(new SoftwareInstall(string29, "", 0, true));
            } else {
                List list16 = this$0.softInstallList;
                String string30 = this$0.getString(R.string.qc_text_801013);
                Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                list16.add(new SoftwareInstall(string30, "", 0, false));
            }
            ThreadExtKt.ktxRunOnUi(this$0, TouchActivity$initData$1$1.INSTANCE);
        }
    }

    private final void initDeviceSetting() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(TouchActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startAnim(180.0f);
        ActivityTouchBinding activityTouchBinding = this$0.binding;
        if (activityTouchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding = null;
        }
        View clickView = activityTouchBinding.b;
        Intrinsics.checkNotNullExpressionValue(clickView, "clickView");
        this$0.showPopWindow(clickView, this$0.sleepMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(TouchActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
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
        XLog.i(Integer.valueOf(softwareInstall2.getAppType()));
        this$0.appType = softwareInstall2.getAppType();
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setTouchSwitch(this$0.appType != 0);
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        this$0.saveDeviceSetting(deviceSetting3);
        RevisionAdapter revisionAdapter = this$0.adapter;
        if (revisionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            revisionAdapter = null;
        }
        revisionAdapter.notifyDataSetChanged();
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(this$0.appType, true, 0, this$0.sleepMin), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.o
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                TouchActivity.setupViews$lambda$4$lambda$2((TouchControlResp) baseRspCmd);
            }
        });
        if (this$0.appType != 0) {
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting2 = deviceSetting4;
            }
            deviceSetting2.setGestureSwitch(false);
            CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(0, false, 0, 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.p
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    TouchActivity.setupViews$lambda$4$lambda$3((TouchControlResp) baseRspCmd);
                }
            });
        }
        if (this$0.appType == 10) {
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(true);
        } else {
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(false);
        }
        UserConfig.INSTANCE.getInstance().save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$2(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$3(TouchControlResp touchControlResp) {
    }

    private final void showPopWindow(View anchorView, int selectPosition) {
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i < 6; i++) {
            if (selectPosition == i) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String string = getString(R.string.ring_text_mine_180);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList.add(new PopSelectBean(i - 1, str, true));
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                String string2 = getString(R.string.ring_text_mine_180);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                arrayList.add(new PopSelectBean(i - 1, str2, false));
            }
        }
        Object systemService = getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.pop_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.popup_recycler_view);
        PoPItemClickAdapter poPItemClickAdapter = new PoPItemClickAdapter(arrayList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(poPItemClickAdapter);
        final PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        poPItemClickAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.d6.m
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                TouchActivity.showPopWindow$lambda$7(this.a, popupWindow, baseQuickAdapter, view, i2);
            }
        });
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.realsil.sdk.bbpro.d6.n
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                TouchActivity.showPopWindow$lambda$8(this.a);
            }
        });
        int[] iArr = new int[2];
        anchorView.getLocationOnScreen(iArr);
        Context context = OkDownloadProvider.a;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        popupWindow.showAtLocation(anchorView, 0, iArr[0] - ((int) GlobalKt.dp2px(context, 20.0f)), iArr[1] + anchorView.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPopWindow$lambda$7(TouchActivity this$0, PopupWindow popupWindow, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        int i2 = i + 1;
        this$0.sleepMin = i2;
        XLog.i(Integer.valueOf(i2));
        ThreadExtKt.ktxRunOnUi(this$0, new Function1<TouchActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.touch.TouchActivity$showPopWindow$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TouchActivity touchActivity) {
                invoke2(touchActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TouchActivity ktxRunOnUi) {
                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                ActivityTouchBinding activityTouchBinding = ktxRunOnUi.binding;
                if (activityTouchBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityTouchBinding = null;
                }
                activityTouchBinding.f.setText(ktxRunOnUi.getString(R.string.ring_text_mine_180, String.valueOf(ktxRunOnUi.sleepMin)));
            }
        });
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteInstance(this$0.appType, true, 0, this$0.sleepMin), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.j
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                TouchActivity.showPopWindow$lambda$7$lambda$6((TouchControlResp) baseRspCmd);
            }
        });
        popupWindow.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPopWindow$lambda$7$lambda$6(TouchControlResp touchControlResp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPopWindow$lambda$8(TouchActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startAnim(360.0f);
    }

    private final void textView(TextView view) {
        view.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        view.setSingleLine();
        view.setSelected(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    public final void initData() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String deviceSupportList = companion.getInstance().getDeviceSupportList();
        if (companion.getInstance().getRingTouchOnly()) {
            deviceSupportList = companion.getInstance().getDeviceSupportListTouchOnly();
        }
        ActivityTouchBinding activityTouchBinding = null;
        if (companion.getInstance().getTpSleep()) {
            ActivityTouchBinding activityTouchBinding2 = this.binding;
            if (activityTouchBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityTouchBinding2 = null;
            }
            ViewKt.gone(activityTouchBinding2.d);
        } else {
            ActivityTouchBinding activityTouchBinding3 = this.binding;
            if (activityTouchBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityTouchBinding3 = null;
            }
            ViewKt.visible(activityTouchBinding3.d);
        }
        if (deviceSupportList.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.device.touch.TouchActivity$initData$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            this.support = (DeviceFunctionSupport) jsonAdapterAdapter.fromJson(deviceSupportList);
        }
        if (this.support == null) {
            this.support = new DeviceFunctionSupport(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 2097151, null);
        }
        ActivityTouchBinding activityTouchBinding4 = this.binding;
        if (activityTouchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTouchBinding = activityTouchBinding4;
        }
        TextView textName = activityTouchBinding.g;
        Intrinsics.checkNotNullExpressionValue(textName, "textName");
        textView(textName);
        this.softInstallList.clear();
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getReadInstance(true), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.q
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                TouchActivity.initData$lambda$5(this.a, (TouchControlResp) baseRspCmd);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTouchBinding activityTouchBindingInflate = ActivityTouchBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityTouchBindingInflate, "inflate(...)");
        this.binding = activityTouchBindingInflate;
        if (activityTouchBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBindingInflate = null;
        }
        ConstraintLayout root = activityTouchBindingInflate.getRoot();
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
            deviceSetting.setTouchSwitch(this.appType != 0);
            DeviceSetting deviceSetting3 = this.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            if (deviceSetting3.getTouchSwitch()) {
                DeviceSetting deviceSetting4 = this.deviceSetting;
                if (deviceSetting4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting4 = null;
                }
                deviceSetting4.setGestureSwitch(false);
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
        ActivityTouchBinding activityTouchBinding = this.binding;
        RevisionAdapter revisionAdapter = null;
        if (activityTouchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding = null;
        }
        ActivityTouchBinding activityTouchBinding2 = this.binding;
        if (activityTouchBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding2 = null;
        }
        activityTouchBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d6.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TouchActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        activityTouchBinding.f.setText(getString(R.string.ring_text_mine_180, String.valueOf(QJavaApplication.getInstance().getTouchSleepTime())));
        initDeviceSetting();
        ActivityTouchBinding activityTouchBinding3 = this.binding;
        if (activityTouchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding3 = null;
        }
        activityTouchBinding3.h.h.setText(getString(R.string.qc_text_80106));
        this.adapter = new RevisionAdapter(this.softInstallList);
        ActivityTouchBinding activityTouchBinding4 = this.binding;
        if (activityTouchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding4 = null;
        }
        activityTouchBinding4.e.setLayoutManager(new LinearLayoutManager(getActivity()));
        ActivityTouchBinding activityTouchBinding5 = this.binding;
        if (activityTouchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding5 = null;
        }
        RecyclerView recyclerView = activityTouchBinding5.e;
        RevisionAdapter revisionAdapter2 = this.adapter;
        if (revisionAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            revisionAdapter2 = null;
        }
        recyclerView.setAdapter(revisionAdapter2);
        initData();
        RevisionAdapter revisionAdapter3 = this.adapter;
        if (revisionAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            revisionAdapter = revisionAdapter3;
        }
        revisionAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.d6.l
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TouchActivity.setupViews$lambda$4(this.a, baseQuickAdapter, view, i);
            }
        });
    }

    public final void startAnim(float value) {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, value, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setDuration(1L);
        rotateAnimation.setFillAfter(true);
        ActivityTouchBinding activityTouchBinding = this.binding;
        if (activityTouchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchBinding = null;
        }
        activityTouchBinding.c.startAnimation(rotateAnimation);
    }
}
