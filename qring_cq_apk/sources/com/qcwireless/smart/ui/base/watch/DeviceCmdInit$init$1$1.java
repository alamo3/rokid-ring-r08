package com.qcwireless.smart.ui.base.watch;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.rsp.SetTimeRsp;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionList;
import com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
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
@DebugMetadata(c = "com.qcwireless.smart.ui.base.watch.DeviceCmdInit$init$1$1", f = "DeviceCmdInit.kt", i = {}, l = {GattError.GATT_ENCRYPED_NO_MITM, GattError.GATT_NOT_ENCRYPTED}, m = "invokeSuspend", n = {}, s = {})
public final class DeviceCmdInit$init$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SetTimeRsp $it;
    int label;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$init$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "map", "", "", "Lcom/qcwireless/smart/ui/home/drag/helper/ItemEntity;", "emit", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ SetTimeRsp a;

        public AnonymousClass1(SetTimeRsp setTimeRsp) {
            this.a = setTimeRsp;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((Map<Integer, ItemEntity>) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(@org.jetbrains.annotations.Nullable java.util.Map<java.lang.Integer, com.qcwireless.smart.ui.home.drag.helper.ItemEntity> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 583
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$init$1$1.AnonymousClass1.emit(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceCmdInit$init$1$1(SetTimeRsp setTimeRsp, Continuation<? super DeviceCmdInit$init$1$1> continuation) {
        super(2, continuation);
        this.$it = setTimeRsp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceCmdInit$init$1$1(this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$it.m > 0) {
                UserConfig.INSTANCE.getInstance().setMaxWatchFace(this.$it.m);
            } else {
                UserConfig.INSTANCE.getInstance().setMaxWatchFace(6);
            }
            XLog.i(this.$it);
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setMusicSupport(this.$it.s);
            companion.getInstance().setMaxContacts(this.$it.r);
            companion.getInstance().setSupportContact(this.$it.n);
            companion.getInstance().setNewSleepProtocol(this.$it.l);
            companion.getInstance().setDeviceFunctionList(MoshiUtilsKt.toJson(new DeviceFunctionList(this.$it.o)));
            companion.getInstance().setRtkMcuSupport(this.$it.t);
            companion.getInstance().setDeviceAvatarSupport(this.$it.w);
            companion.getInstance().setEbookSupport(this.$it.u);
            companion.getInstance().setWechatSupport(this.$it.v);
            companion.getInstance().setBloodSugarSupport(this.$it.x);
            companion.getInstance().setHrvSupport(this.$it.I);
            companion.getInstance().setBloodOxygenSupport(this.$it.g);
            companion.getInstance().setGpsSupport(this.$it.C);
            companion.getInstance().setLyricsSupport(this.$it.A);
            companion.getInstance().setAlbumSupport(this.$it.B);
            companion.getInstance().setJieLiMusic(this.$it.D);
            companion.getInstance().setSupportMenstruation(this.$it.e);
            companion.getInstance().save();
            BleOperateManager.getInstance().setRtkBindTag(Boxing.boxBoolean(true));
            DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
            String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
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
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it);
        this.label = 2;
        if (((Flow) obj).collect(anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((DeviceCmdInit$init$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
