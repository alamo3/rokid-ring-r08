package com.qcwireless.smart.ui.base.watch;

import com.oudmon.ble.base.communication.rsp.DeviceSupportFunctionRsp;
import com.oudmon.qc_utils.date.LanguageUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.base.watch.DeviceCmdInit$init$2$1", f = "DeviceCmdInit.kt", i = {}, l = {397, 398}, m = "invokeSuspend", n = {}, s = {})
public final class DeviceCmdInit$init$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DeviceSupportFunctionRsp $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceCmdInit$init$2$1(DeviceSupportFunctionRsp deviceSupportFunctionRsp, Continuation<? super DeviceCmdInit$init$2$1> continuation) {
        super(2, continuation);
        this.$it = deviceSupportFunctionRsp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceCmdInit$init$2$1(this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            this.label = 1;
            obj = getInstance.getDeviceSupport(deviceAddressNoClear, this);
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
        final DeviceSupportFunctionRsp deviceSupportFunctionRsp = this.$it;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$init$2$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((Map<Integer, ItemEntity>) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable Map<Integer, ItemEntity> map, @NotNull Continuation<? super Unit> continuation) {
                if (map != null) {
                    if (deviceSupportFunctionRsp.d && map.get(Boxing.boxInt(14)) == null) {
                        map.put(Boxing.boxInt(14), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.qc_text_801024), true, 14, false, 8, null));
                    }
                    if (deviceSupportFunctionRsp.M && map.get(Boxing.boxInt(17)) == null) {
                        map.put(Boxing.boxInt(17), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.friends_text_1), true, 17, false, 8, null));
                    }
                    if (deviceSupportFunctionRsp.N && map.get(Boxing.boxInt(19)) == null) {
                        map.put(Boxing.boxInt(19), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.friends_text_2), true, 19, false, 8, null));
                    }
                    if (deviceSupportFunctionRsp.G) {
                        if (map.get(Boxing.boxInt(18)) == null) {
                            map.put(Boxing.boxInt(18), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.qc_muslim_6), true, 18, false, 8, null));
                        }
                        if (map.get(Boxing.boxInt(20)) == null) {
                            map.put(Boxing.boxInt(20), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.qc_muslim_1), true, 20, false, 8, null));
                        }
                    }
                    if (UserConfig.INSTANCE.getInstance().getIsSupportEcg() && map.get(Boxing.boxInt(15)) == null) {
                        map.put(Boxing.boxInt(15), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.ecg_text_6), true, 15, false, 8, null));
                    }
                    if (deviceSupportFunctionRsp.F && LanguageUtil.isSimplifiedChinese() && map.get(Boxing.boxInt(16)) == null) {
                        map.put(Boxing.boxInt(16), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.rescue_1), true, 16, false, 8, null));
                    }
                    DeviceSupportRepository.saveDeviceSupport$default(DeviceSupportRepository.INSTANCE.getGetInstance(), map, null, 2, null);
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
        return ((DeviceCmdInit$init$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
