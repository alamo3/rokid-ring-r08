package com.qcwireless.smart.ui.base.repository.device;

import com.bumptech.glide.request.target.Target;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.bean.event.HealthItemRefreshEvent;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcDeviceSettingDao;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository;", "", "<init>", "()V", "", "mac", "Lkotlinx/coroutines/flow/Flow;", "", "", "Lcom/qcwireless/smart/ui/home/drag/helper/ItemEntity;", "getDeviceSupport", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceSupport", "Lkotlin/Function1;", "", "", "callback", "saveDeviceSupport", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "saveDragSelectDeviceSupport", "(Ljava/util/Map;)V", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "qcDeviceSettingDao", "b", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceSupportRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceSupportRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,85:1\n49#2:86\n51#2:90\n46#3:87\n51#3:89\n105#4:88\n*S KotlinDebug\n*F\n+ 1 DeviceSupportRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository\n*L\n34#1:86\n34#1:90\n34#1:87\n34#1:89\n34#1:88\n*E\n"})
public final class DeviceSupportRepository {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<DeviceSupportRepository>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DeviceSupportRepository invoke() {
            return new DeviceSupportRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcDeviceSettingDao qcDeviceSettingDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcDeviceSettingDao();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceSupportRepository getGetInstance() {
            return (DeviceSupportRepository) DeviceSupportRepository.c.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$2", f = "DeviceSupportRepository.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DeviceSupportRepository.this.new AnonymousClass2(this.$mac, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSupportRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.DeviceSupport");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "Lcom/qcwireless/smart/ui/home/drag/helper/ItemEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$4", f = "DeviceSupportRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<FlowCollector<? super Map<Integer, ItemEntity>>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass4(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super Map<Integer, ItemEntity>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "Lcom/qcwireless/smart/ui/home/drag/helper/ItemEntity;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$5", f = "DeviceSupportRepository.kt", i = {0, 0}, l = {48}, m = "invokeSuspend", n = {"$this$catch", "map"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<FlowCollector<? super Map<Integer, ItemEntity>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            FlowCollector flowCollector;
            final HashMap map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                HashMap map2 = new HashMap();
                Integer numBoxInt = Boxing.boxInt(-1);
                QCApplication.Companion companion = QCApplication.INSTANCE;
                map2.put(numBoxInt, new ItemEntity(companion.getCONTEXT().getString(R.string.qc_text_6666066), true, -1, false, 8, null));
                map2.put(Boxing.boxInt(1), new ItemEntity(companion.getCONTEXT().getString(R.string.qc_text_84), true, 1, false, 8, null));
                map2.put(Boxing.boxInt(2), new ItemEntity(companion.getCONTEXT().getString(R.string.qc_text_85), true, 2, false, 8, null));
                map2.put(Boxing.boxInt(8), new ItemEntity(companion.getCONTEXT().getString(R.string.qc_text_83), true, 8, false, 8, null));
                this.L$0 = flowCollector;
                this.L$1 = map2;
                this.label = 1;
                if (flowCollector.emit(map2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map = map2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (HashMap) this.L$1;
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final DeviceSupportRepository deviceSupportRepository = DeviceSupportRepository.this;
            final String str = this.$mac;
            ThreadExtKt.ktxRunOnBgSingle(flowCollector, new Function1<FlowCollector<? super Map<Integer, ItemEntity>>, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository.getDeviceSupport.5.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(FlowCollector<? super Map<Integer, ItemEntity>> flowCollector2) {
                    invoke2(flowCollector2);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull FlowCollector<? super Map<Integer, ItemEntity>> ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    deviceSupportRepository.qcDeviceSettingDao.insert(new DeviceSettingEntity(str, "com.qcwxkjvip.DeviceSupport", MoshiUtilsKt.toJson(map)));
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super Map<Integer, ItemEntity>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = DeviceSupportRepository.this.new AnonymousClass5(this.$mac, continuation);
            anonymousClass5.L$0 = flowCollector;
            return anonymousClass5.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveDeviceSupport$default(DeviceSupportRepository deviceSupportRepository, Map map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        deviceSupportRepository.saveDeviceSupport(map, function1);
    }

    @Nullable
    public final Object getDeviceSupport(@NotNull String str, @NotNull Continuation<? super Flow<? extends Map<Integer, ItemEntity>>> continuation) {
        final Flow flow = FlowKt.flow(new AnonymousClass2(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<Map<Integer, ItemEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSupportRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n35#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSupportRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSupportRepository\n*L\n35#1:52\n35#1:53\n35#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1$2", f = "DeviceSupportRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$lambda$0$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$lambda$0$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository$getDeviceSupport$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Map<Integer, ItemEntity>> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new AnonymousClass4(null)), Dispatchers.getIO()), new AnonymousClass5(str, null));
    }

    public final void saveDeviceSupport(@NotNull final Map<Integer, ItemEntity> deviceSupport, @Nullable final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(deviceSupport, "deviceSupport");
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<DeviceSupportRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository.saveDeviceSupport.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSupportRepository deviceSupportRepository) {
                invoke2(deviceSupportRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSupportRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                try {
                    ktxRunOnBgSingleAnother.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.DeviceSupport", MoshiUtilsKt.toJson(deviceSupport)));
                    Function1<Boolean, Unit> function1 = callback;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Function1<Boolean, Unit> function12 = callback;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                }
            }
        });
    }

    public final void saveDragSelectDeviceSupport(@NotNull final Map<Integer, ItemEntity> deviceSupport) {
        Intrinsics.checkNotNullParameter(deviceSupport, "deviceSupport");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSupportRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository.saveDragSelectDeviceSupport.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSupportRepository deviceSupportRepository) {
                invoke2(deviceSupportRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSupportRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.DeviceSupport", MoshiUtilsKt.toJson(deviceSupport)));
                EventBus.getDefault().post(new HealthItemRefreshEvent());
            }
        });
    }
}
