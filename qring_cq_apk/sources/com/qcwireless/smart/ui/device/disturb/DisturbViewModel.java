package com.qcwireless.smart.ui.device.disturb;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.req.DndReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.DndRsp;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.event.RefreshMineDeviceSettingEvent;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.device.DeviceFragment;
import com.qcwireless.smart.ui.device.disturb.DisturbViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", "mac", "", "getDisturbSwitch", "(Ljava/lang/String;)V", "Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel$DisturbUI;", "disturb", "saveDisturbSwitch", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel$DisturbUI;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "DisturbUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DisturbViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\"R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u000b\"\u0004\b(\u0010\u001d¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel$DisturbUI;", "", "", "switch", "", "start", "end", "manualSwitch", "<init>", "(ZIIZ)V", "component1", "()Z", "component2", "()I", "component3", "component4", "copy", "(ZIIZ)Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel$DisturbUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getSwitch", "setSwitch", "(Z)V", "b", "I", "getStart", "setStart", "(I)V", "c", "getEnd", "setEnd", "d", "getManualSwitch", "setManualSwitch", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DisturbUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean switch;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int start;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public int end;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public boolean manualSwitch;

        public DisturbUI(boolean z, int i, int i2, boolean z2) {
            this.switch = z;
            this.start = i;
            this.end = i2;
            this.manualSwitch = z2;
        }

        public static /* synthetic */ DisturbUI copy$default(DisturbUI disturbUI, boolean z, int i, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = disturbUI.switch;
            }
            if ((i3 & 2) != 0) {
                i = disturbUI.start;
            }
            if ((i3 & 4) != 0) {
                i2 = disturbUI.end;
            }
            if ((i3 & 8) != 0) {
                z2 = disturbUI.manualSwitch;
            }
            return disturbUI.copy(z, i, i2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSwitch() {
            return this.switch;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getManualSwitch() {
            return this.manualSwitch;
        }

        @NotNull
        public final DisturbUI copy(boolean z, int start, int end, boolean manualSwitch) {
            return new DisturbUI(z, start, end, manualSwitch);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisturbUI)) {
                return false;
            }
            DisturbUI disturbUI = (DisturbUI) other;
            return this.switch == disturbUI.switch && this.start == disturbUI.start && this.end == disturbUI.end && this.manualSwitch == disturbUI.manualSwitch;
        }

        public final int getEnd() {
            return this.end;
        }

        public final boolean getManualSwitch() {
            return this.manualSwitch;
        }

        public final int getStart() {
            return this.start;
        }

        public final boolean getSwitch() {
            return this.switch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean z = this.switch;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int iHashCode = ((((r0 * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end)) * 31;
            boolean z2 = this.manualSwitch;
            return iHashCode + (z2 ? 1 : z2);
        }

        public final void setEnd(int i) {
            this.end = i;
        }

        public final void setManualSwitch(boolean z) {
            this.manualSwitch = z;
        }

        public final void setStart(int i) {
            this.start = i;
        }

        public final void setSwitch(boolean z) {
            this.switch = z;
        }

        @NotNull
        public String toString() {
            return "DisturbUI(switch=" + this.switch + ", start=" + this.start + ", end=" + this.end + ", manualSwitch=" + this.manualSwitch + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.disturb.DisturbViewModel$getDisturbSwitch$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.disturb.DisturbViewModel$getDisturbSwitch$1", f = "DisturbViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.disturb.DisturbViewModel$getDisturbSwitch$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.device.disturb.DisturbViewModel$getDisturbSwitch$1$1", f = "DisturbViewModel.kt", i = {}, l = {38, 38}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $mac;
            int label;
            final /* synthetic */ DisturbViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01331(DisturbViewModel disturbViewModel, String str, Continuation<? super C01331> continuation) {
                super(2, continuation);
                this.this$0 = disturbViewModel;
                this.$mac = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C01331(this.this$0, this.$mac, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeviceSettingRepository deviceSettingRepository = this.this$0.deviceSettingRepository;
                    String str = this.$mac;
                    this.label = 1;
                    obj = deviceSettingRepository.getDeviceSetting(str, this);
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
                final DisturbViewModel disturbViewModel = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.disturb.DisturbViewModel.getDisturbSwitch.1.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                        if (deviceSetting != null) {
                            disturbViewModel._uiState.postValue(new DisturbUI(deviceSetting.getDisturbSwitch(), deviceSetting.getDisturbStart(), deviceSetting.getDisturbEnd(), deviceSetting.getDisturbManualSwitch()));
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
                return ((C01331) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DisturbViewModel.this.new AnonymousClass1(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DisturbViewModel disturbViewModel = DisturbViewModel.this;
            disturbViewModel.launchOnUI(new C01331(disturbViewModel, this.$mac, null));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.disturb.DisturbViewModel$saveDisturbSwitch$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.disturb.DisturbViewModel$saveDisturbSwitch$1", f = "DisturbViewModel.kt", i = {}, l = {55, 55}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DisturbUI $disturb;
        final /* synthetic */ String $mac;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.disturb.DisturbViewModel$saveDisturbSwitch$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "emit", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C01351<T> implements FlowCollector {
            public final /* synthetic */ DisturbViewModel a;
            public final /* synthetic */ String b;
            public final /* synthetic */ DisturbUI c;

            public C01351(DisturbViewModel disturbViewModel, String str, DisturbUI disturbUI) {
                this.a = disturbViewModel;
                this.b = str;
                this.c = disturbUI;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$1(DndRsp dndRsp) {
                EventBus.getDefault().post(new RefreshEvent(DeviceFragment.class));
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DeviceSetting) obj, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                if (deviceSetting != null) {
                    DisturbUI disturbUI = this.c;
                    deviceSetting.setDisturbSwitch(disturbUI.getSwitch());
                    deviceSetting.setDisturbStart(disturbUI.getStart());
                    deviceSetting.setDisturbEnd(disturbUI.getEnd());
                }
                if (deviceSetting != null) {
                    this.a.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(this.b, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(deviceSetting)));
                    EventBus.getDefault().post(new RefreshMineDeviceSettingEvent());
                    CommandHandle.getInstance().executeReqCmd(DndReq.getWriteInstance(deviceSetting.getDisturbSwitch(), new StartEndTimeEntity(deviceSetting.getDisturbStart() / 60, deviceSetting.getDisturbStart() % 60, deviceSetting.getDisturbEnd() / 60, deviceSetting.getDisturbEnd() % 60)), new ICommandResponse() { // from class: com.qcwireless.smart.ui.device.disturb.a
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public final void onDataResponse(BaseRspCmd baseRspCmd) {
                            DisturbViewModel.C06961.C01351.emit$lambda$1((DndRsp) baseRspCmd);
                        }
                    });
                    this.a._uiState.postValue(new DisturbUI(deviceSetting.getDisturbSwitch(), deviceSetting.getDisturbStart(), deviceSetting.getDisturbEnd(), deviceSetting.getDisturbManualSwitch()));
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06961(String str, DisturbUI disturbUI, Continuation<? super C06961> continuation) {
            super(2, continuation);
            this.$mac = str;
            this.$disturb = disturbUI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DisturbViewModel.this.new C06961(this.$mac, this.$disturb, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = DisturbViewModel.this.deviceSettingRepository;
                String str = this.$mac;
                this.label = 1;
                obj = deviceSettingRepository.getDeviceSetting(str, this);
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
            C01351 c01351 = new C01351(DisturbViewModel.this, this.$mac, this.$disturb);
            this.label = 2;
            if (((Flow) obj).collect(c01351, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06961) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public DisturbViewModel(@NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.deviceSettingRepository = deviceSettingRepository;
        this._uiState = new MutableLiveData();
    }

    public final void getDisturbSwitch(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        launchOnUI(new AnonymousClass1(mac, null));
    }

    @NotNull
    public final LiveData<DisturbUI> getUiState() {
        return this._uiState;
    }

    public final void saveDisturbSwitch(@NotNull String mac, @NotNull DisturbUI disturb) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(disturb, "disturb");
        launchOnUI(new C06961(mac, disturb, null));
    }
}
