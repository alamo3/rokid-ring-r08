package com.qcwireless.smart.ui.home.onekey;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.StartHeartRateReq;
import com.oudmon.ble.base.communication.req.StopHeartRateReq;
import com.oudmon.ble.base.communication.rsp.StartHeartRateRsp;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.healthy.OneKeyCheckRepository;
import com.qcwireless.smart.ui.home.healthy.bean.LastOneKeyBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003+,-B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0018\u0010$\u001a\u00060!R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001e0%8F¢\u0006\u0006\u001a\u0004\b)\u0010'¨\u0006."}, d2 = {"Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/OneKeyCheckRepository;", "oneKeyCheckRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/OneKeyCheckRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", "startOnKey", "()V", "stopOnKey", "", "mac", "getLastOneKeyCheck", "(Ljava/lang/String;)V", "querySupportItems", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;", "oneKey", "saveLastOneKeyCheck", "(Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/OneKeyCheckRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyUI;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyLastBean;", "d", "_lastState", "Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyResp;", "e", "Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyResp;", "oneKeyCallback", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastBean", "lastBean", "OneKeyLastBean", "OneKeyResp", "OneKeyUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OneKeyCheckViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final OneKeyCheckRepository oneKeyCheckRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _lastState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OneKeyResp oneKeyCallback;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyLastBean;", "", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;", "last", "<init>", "(Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;)V", "component1", "()Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;", "copy", "(Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;)Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyLastBean;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyBean;", "getLast", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class OneKeyLastBean {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final LastOneKeyBean last;

        public OneKeyLastBean(@NotNull LastOneKeyBean last) {
            Intrinsics.checkNotNullParameter(last, "last");
            this.last = last;
        }

        public static /* synthetic */ OneKeyLastBean copy$default(OneKeyLastBean oneKeyLastBean, LastOneKeyBean lastOneKeyBean, int i, Object obj) {
            if ((i & 1) != 0) {
                lastOneKeyBean = oneKeyLastBean.last;
            }
            return oneKeyLastBean.copy(lastOneKeyBean);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LastOneKeyBean getLast() {
            return this.last;
        }

        @NotNull
        public final OneKeyLastBean copy(@NotNull LastOneKeyBean last) {
            Intrinsics.checkNotNullParameter(last, "last");
            return new OneKeyLastBean(last);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OneKeyLastBean) && Intrinsics.areEqual(this.last, ((OneKeyLastBean) other).last);
        }

        @NotNull
        public final LastOneKeyBean getLast() {
            return this.last;
        }

        public int hashCode() {
            return this.last.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyLastBean(last=" + this.last + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyResp;", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "Lcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;", "(Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel;)V", "onDataResponse", "", "resultEntity", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class OneKeyResp implements ICommandResponse<StartHeartRateRsp> {
        public OneKeyResp() {
        }

        @Override // com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable StartHeartRateRsp resultEntity) {
            if (resultEntity != null) {
                XLog.i(resultEntity);
                OneKeyCheckViewModel.this._uiState.postValue(new OneKeyUI(resultEntity.getErrCode(), resultEntity));
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyUI;", "", "", "error", "Lcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;", "resp", "<init>", "(ILcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;)V", "component1", "()I", "component2", "()Lcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;", "copy", "(ILcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;)Lcom/qcwireless/smart/ui/home/onekey/OneKeyCheckViewModel$OneKeyUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getError", "b", "Lcom/oudmon/ble/base/communication/rsp/StartHeartRateRsp;", "getResp", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class OneKeyUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int error;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final StartHeartRateRsp resp;

        public OneKeyUI(int i, @NotNull StartHeartRateRsp resp) {
            Intrinsics.checkNotNullParameter(resp, "resp");
            this.error = i;
            this.resp = resp;
        }

        public static /* synthetic */ OneKeyUI copy$default(OneKeyUI oneKeyUI, int i, StartHeartRateRsp startHeartRateRsp, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = oneKeyUI.error;
            }
            if ((i2 & 2) != 0) {
                startHeartRateRsp = oneKeyUI.resp;
            }
            return oneKeyUI.copy(i, startHeartRateRsp);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getError() {
            return this.error;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StartHeartRateRsp getResp() {
            return this.resp;
        }

        @NotNull
        public final OneKeyUI copy(int error, @NotNull StartHeartRateRsp resp) {
            Intrinsics.checkNotNullParameter(resp, "resp");
            return new OneKeyUI(error, resp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneKeyUI)) {
                return false;
            }
            OneKeyUI oneKeyUI = (OneKeyUI) other;
            return this.error == oneKeyUI.error && Intrinsics.areEqual(this.resp, oneKeyUI.resp);
        }

        public final int getError() {
            return this.error;
        }

        @NotNull
        public final StartHeartRateRsp getResp() {
            return this.resp;
        }

        public int hashCode() {
            return (Integer.hashCode(this.error) * 31) + this.resp.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyUI(error=" + this.error + ", resp=" + this.resp + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel$getLastOneKeyCheck$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel$getLastOneKeyCheck$1", f = "OneKeyCheckViewModel.kt", i = {}, l = {68, 68}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return OneKeyCheckViewModel.this.new AnonymousClass1(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OneKeyCheckRepository oneKeyCheckRepository = OneKeyCheckViewModel.this.oneKeyCheckRepository;
                String str = this.$mac;
                this.label = 1;
                obj = oneKeyCheckRepository.getLastOneKeyCheck(str, this);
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
            final OneKeyCheckViewModel oneKeyCheckViewModel = OneKeyCheckViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel.getLastOneKeyCheck.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((LastOneKeyBean) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable LastOneKeyBean lastOneKeyBean, @NotNull Continuation<? super Unit> continuation) {
                    oneKeyCheckViewModel._lastState.postValue(lastOneKeyBean != null ? new OneKeyLastBean(lastOneKeyBean) : null);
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel$querySupportItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel$querySupportItems$1", f = "OneKeyCheckViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10081(Continuation<? super C10081> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C10081(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10081) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public OneKeyCheckViewModel(@NotNull OneKeyCheckRepository oneKeyCheckRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(oneKeyCheckRepository, "oneKeyCheckRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.oneKeyCheckRepository = oneKeyCheckRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this._uiState = new MutableLiveData();
        this._lastState = new MutableLiveData();
        this.oneKeyCallback = new OneKeyResp();
    }

    @NotNull
    public final LiveData<OneKeyLastBean> getLastBean() {
        return this._lastState;
    }

    public final void getLastOneKeyCheck(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        launchOnUI(new AnonymousClass1(mac, null));
    }

    @NotNull
    public final LiveData<OneKeyUI> getUiState() {
        return this._uiState;
    }

    public final void querySupportItems() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10081(null), 3, null);
    }

    public final void saveLastOneKeyCheck(@NotNull LastOneKeyBean oneKey) {
        Intrinsics.checkNotNullParameter(oneKey, "oneKey");
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.lastOneKeyCheck", MoshiUtilsKt.toJson(oneKey)));
    }

    public final void startOnKey() {
        CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 5), this.oneKeyCallback);
        BleOperateManager.getInstance().addNotifyListener(105, this.oneKeyCallback);
    }

    public final void stopOnKey() {
        CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHealthCheck(), this.oneKeyCallback);
        BleOperateManager.getInstance().removeNotifyListener(105);
    }
}
