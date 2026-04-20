package com.qcwireless.smart.ui.base.service;

import android.os.Build;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.api.QcRetrofitClient;
import com.qcwireless.smart.ui.base.api.QcService;
import com.qcwireless.smart.ui.base.bean.request.collection.CollectionRequest;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcSyncDao;
import com.qcwireless.smart.ui.base.repository.entity.SyncDataEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/base/service/NetService;", "", "<init>", "()V", "", "upStepsDetail", "upBpList", "upBoList", "upTemperatureList", "upSleepDetail", "upHeartRateDetail", "upSportDetailDetail", "", "lastId", "downStepDetail", "(J)V", "downBpList", "downTemperature", "downBoList", "downSleepDetail", "downHeartRateDetail", "downSportDetail", "upAll", "downAll", "downUserProfile", "downGoalSetting", "upCollectionData", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSyncDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSyncDao;", "syncDao", "b", "Companion", "SyncAction", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NetService {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NetService>() { // from class: com.qcwireless.smart.ui.base.service.NetService$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final NetService invoke() {
            return new NetService();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcSyncDao syncDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcSyncDao();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/NetService$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/service/NetService;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/service/NetService;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NetService getGetInstance() {
            return (NetService) NetService.c.getValue();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qcwireless/smart/ui/base/service/NetService$SyncAction;", "", "<init>", "()V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class SyncAction {
        public static final SyncAction a = new SyncAction();

        private SyncAction() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downBoList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downBoList$1", f = "NetService.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06651(long j, Continuation<? super C06651> continuation) {
            super(2, continuation);
            this.$lastId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06651(this.$lastId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BloodOxygenRepository getInstance = BloodOxygenRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                long j = this.$lastId;
                this.label = 1;
                if (getInstance.downBoFromServer(uid, j, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06651) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downBpList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downBpList$1", f = "NetService.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06661(long j, Continuation<? super C06661> continuation) {
            super(2, continuation);
            this.$lastId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06661(this.$lastId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BloodPressureRepository getInstance = BloodPressureRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                long j = this.$lastId;
                this.label = 1;
                if (getInstance.downBpFromServer(uid, j, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06661) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downGoalSetting$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downGoalSetting$1", f = "NetService.kt", i = {}, l = {206}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06671(Continuation<? super C06671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06671(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                this.label = 1;
                if (getInstance.downGoalSettingFromServer(uid, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06671) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downHeartRateDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downHeartRateDetail$1", f = "NetService.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06681(long j, Continuation<? super C06681> continuation) {
            super(2, continuation);
            this.$lastId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06681(this.$lastId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HeartRateDetailRepository getInstance = HeartRateDetailRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                long j = this.$lastId;
                this.label = 1;
                if (getInstance.downHeartRateDetailFromServer(uid, j, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06681) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downSleepDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downSleepDetail$1", f = "NetService.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06691(long j, Continuation<? super C06691> continuation) {
            super(2, continuation);
            this.$lastId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06691(this.$lastId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SleepDetailRepository getInstance = SleepDetailRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                long j = this.$lastId;
                this.label = 1;
                if (getInstance.downSleepDetailNewProtocolFromServer(uid, j, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06691) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downSportDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downSportDetail$1", f = "NetService.kt", i = {}, l = {327}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06701(long j, Continuation<? super C06701> continuation) {
            super(2, continuation);
            this.$lastId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06701(this.$lastId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SportPlusRepository getInstance = SportPlusRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                long j = this.$lastId;
                this.label = 1;
                if (getInstance.downSportDetailFromServer(uid, j, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06701) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downStepDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downStepDetail$1", f = "NetService.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06711(long j, Continuation<? super C06711> continuation) {
            super(2, continuation);
            this.$lastId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06711(this.$lastId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StepDetailRepository getInstance = StepDetailRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                long j = this.$lastId;
                this.label = 1;
                if (getInstance.downStepDetailFromServer(uid, j, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06711) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$downUserProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$downUserProfile$1", f = "NetService.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06721(Continuation<? super C06721> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06721(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
                long uid = UserConfig.INSTANCE.getInstance().getUid();
                this.label = 1;
                if (getInstance.downUserProfileFromServer(uid, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06721) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$upBoList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$upBoList$1", f = "NetService.kt", i = {}, l = {228, 228}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06741(Continuation<? super C06741> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06741(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BloodOxygenRepository getInstance = BloodOxygenRepository.INSTANCE.getGetInstance();
                this.label = 1;
                obj = getInstance.updateBloodOxygenDetailToServer(this);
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
            C01181 c01181 = new FlowCollector() { // from class: com.qcwireless.smart.ui.base.service.NetService.upBoList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c01181, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06741) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$upBpList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$upBpList$1", f = "NetService.kt", i = {}, l = {220, 220}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06751(Continuation<? super C06751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06751(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BloodPressureRepository getInstance = BloodPressureRepository.INSTANCE.getGetInstance();
                this.label = 1;
                obj = getInstance.updateBpDetailToServer(this);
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
            C01191 c01191 = new FlowCollector() { // from class: com.qcwireless.smart.ui.base.service.NetService.upBpList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c01191, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06751) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$upCollectionData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$upCollectionData$1", f = "NetService.kt", i = {}, l = {356}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06761(Continuation<? super C06761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06761(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String country = Locale.getDefault().getCountry();
                    String str = Build.BRAND;
                    String str2 = Build.MODEL;
                    String str3 = Build.VERSION.RELEASE;
                    QCApplication.Companion companion = QCApplication.INSTANCE;
                    String str4 = GlobalKt.getAppName(companion.getCONTEXT()) + "-" + GlobalKt.getVersionName(companion.getCONTEXT());
                    UserConfig.Companion companion2 = UserConfig.INSTANCE;
                    String deviceNameNoClear = companion2.getInstance().getDeviceNameNoClear();
                    String deviceAddressNoClear = companion2.getInstance().getDeviceAddressNoClear();
                    Intrinsics.checkNotNull(country);
                    Intrinsics.checkNotNull(str2);
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNull(str3);
                    CollectionRequest collectionRequest = new CollectionRequest(deviceNameNoClear, deviceAddressNoClear, country, str2, str, str3, str4, companion2.getInstance().getHwVersion(), companion2.getInstance().getFmVersion(), companion2.getInstance().getUserEmail(), companion2.getInstance().getUid());
                    QcService qcServiceService$default = QcRetrofitClient.service$default(QcRetrofitClient.b, false, 1, null);
                    this.label = 1;
                    if (qcServiceService$default.collectionData(collectionRequest, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            UserConfig.Companion companion3 = UserConfig.INSTANCE;
            if (companion3.getInstance().getFmVersion().length() > 0) {
                companion3.getInstance().setLastCollectionTime(new DateUtil().getUnixTimestamp() + ((long) 21600));
                companion3.getInstance().save();
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06761) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$upHeartRateDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$upHeartRateDetail$1", f = "NetService.kt", i = {}, l = {257, 257}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06771(Continuation<? super C06771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06771(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HeartRateDetailRepository getInstance = HeartRateDetailRepository.INSTANCE.getGetInstance();
                this.label = 1;
                obj = getInstance.updateHeartRateDetailToServer(this);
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
            C01201 c01201 = new FlowCollector() { // from class: com.qcwireless.smart.ui.base.service.NetService.upHeartRateDetail.1.1
                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    return Unit.a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c01201, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06771) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$upSleepDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$upSleepDetail$1", f = "NetService.kt", i = {}, l = {248, 248}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06781(Continuation<? super C06781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06781(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L49
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3c
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.qcwireless.smart.base.pref.UserConfig$Companion r5 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                com.qcwireless.smart.base.pref.UserConfig r5 = r5.getInstance()
                boolean r5 = r5.getNewSleepProtocol()
                if (r5 == 0) goto L49
                com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$Companion r5 = com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.INSTANCE
                com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository r5 = r5.getGetInstance()
                r4.label = r3
                java.lang.Object r5 = r5.updateSleepDetailToServerNewProtocol(r4)
                if (r5 != r0) goto L3c
                return r0
            L3c:
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                com.qcwireless.smart.ui.base.service.NetService$upSleepDetail$1$1 r1 = new kotlinx.coroutines.flow.FlowCollector() { // from class: com.qcwireless.smart.ui.base.service.NetService.upSleepDetail.1.1
                    static {
                        /*
                            com.qcwireless.smart.ui.base.service.NetService$upSleepDetail$1$1 r0 = new com.qcwireless.smart.ui.base.service.NetService$upSleepDetail$1$1
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:com.qcwireless.smart.ui.base.service.NetService$upSleepDetail$1$1) com.qcwireless.smart.ui.base.service.NetService.upSleepDetail.1.1.a com.qcwireless.smart.ui.base.service.NetService$upSleepDetail$1$1
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.service.NetService.C06781.C01211.<clinit>():void");
                    }

                    {
                        /*
                            r0 = this;
                            r0.<init>()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.service.NetService.C06781.C01211.<init>():void");
                    }

                    @org.jetbrains.annotations.Nullable
                    public final java.lang.Object emit(@org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.base.repository.mine.NetState<java.lang.Integer> r1, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        /*
                            r0 = this;
                            kotlin.Unit r1 = kotlin.Unit.a
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.service.NetService.C06781.C01211.emit(com.qcwireless.smart.ui.base.repository.mine.NetState, kotlin.coroutines.Continuation):java.lang.Object");
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        /*
                            r0 = this;
                            com.qcwireless.smart.ui.base.repository.mine.NetState r1 = (com.qcwireless.smart.ui.base.repository.mine.NetState) r1
                            java.lang.Object r1 = r0.emit(r1, r2)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.service.NetService.C06781.C01211.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto L49
                return r0
            L49:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.service.NetService.C06781.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06781) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$upSportDetailDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$upSportDetailDetail$1", f = "NetService.kt", i = {}, l = {263, 263}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06791(Continuation<? super C06791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06791(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SportPlusRepository getInstance = SportPlusRepository.INSTANCE.getGetInstance();
                this.label = 1;
                obj = getInstance.updateSportDetailToServer(this);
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
            C01221 c01221 = new FlowCollector() { // from class: com.qcwireless.smart.ui.base.service.NetService.upSportDetailDetail.1.1
                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    return Unit.a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c01221, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06791) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.service.NetService$upStepsDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.service.NetService$upStepsDetail$1", f = "NetService.kt", i = {}, l = {AudioEq.PARSE_EQ_DATA_LENGTH, AudioEq.PARSE_EQ_DATA_LENGTH}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06801(Continuation<? super C06801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06801(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StepDetailRepository getInstance = StepDetailRepository.INSTANCE.getGetInstance();
                this.label = 1;
                obj = getInstance.updateStepDetailToServer(this);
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
            C01231 c01231 = new FlowCollector() { // from class: com.qcwireless.smart.ui.base.service.NetService.upStepsDetail.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c01231, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06801) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downBoList(long lastId) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06651(lastId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downBpList(long lastId) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06661(lastId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downHeartRateDetail(long lastId) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06681(lastId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downSleepDetail(long lastId) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06691(lastId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downSportDetail(long lastId) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06701(lastId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downStepDetail(long lastId) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06711(lastId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downTemperature(long lastId) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upBoList() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06741(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upBpList() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06751(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upHeartRateDetail() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06771(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upSleepDetail() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06781(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upSportDetailDetail() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06791(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upStepsDetail() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06801(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upTemperatureList() {
    }

    public final void downAll() {
        if (UserConfig.INSTANCE.getInstance().getLoginStatus()) {
            ThreadExtKt.ktxRunOnBgFix(this, new Function1<NetService, Unit>() { // from class: com.qcwireless.smart.ui.base.service.NetService.downAll.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(NetService netService) {
                    invoke2(netService);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull NetService ktxRunOnBgFix) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                    QcSyncDao qcSyncDao = ktxRunOnBgFix.syncDao;
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    SyncDataEntity syncDataEntityQueryByUidAndAction = qcSyncDao.queryByUidAndAction(companion.getInstance().getUid(), "Step_Action");
                    if (syncDataEntityQueryByUidAndAction != null) {
                        ktxRunOnBgFix.downStepDetail(syncDataEntityQueryByUidAndAction.getLastSyncTime());
                    } else {
                        DateUtil dateUtil = new DateUtil();
                        dateUtil.addDay(-30);
                        ktxRunOnBgFix.downStepDetail(dateUtil.getTimestamp());
                        ktxRunOnBgFix.syncDao.insert(new SyncDataEntity(companion.getInstance().getUid(), "Step_Action", dateUtil.getTimestamp()));
                    }
                    SyncDataEntity syncDataEntityQueryByUidAndAction2 = ktxRunOnBgFix.syncDao.queryByUidAndAction(companion.getInstance().getUid(), "Sleep_Action");
                    if (syncDataEntityQueryByUidAndAction2 != null) {
                        ktxRunOnBgFix.downSleepDetail(syncDataEntityQueryByUidAndAction2.getLastSyncTime());
                    } else {
                        DateUtil dateUtil2 = new DateUtil();
                        dateUtil2.addDay(-30);
                        ktxRunOnBgFix.downSleepDetail(dateUtil2.getTimestamp());
                        ktxRunOnBgFix.syncDao.insert(new SyncDataEntity(companion.getInstance().getUid(), "Sleep_Action", dateUtil2.getTimestamp()));
                    }
                    SyncDataEntity syncDataEntityQueryByUidAndAction3 = ktxRunOnBgFix.syncDao.queryByUidAndAction(companion.getInstance().getUid(), "Heart_Rate_Action");
                    if (syncDataEntityQueryByUidAndAction3 != null) {
                        ktxRunOnBgFix.downSleepDetail(syncDataEntityQueryByUidAndAction3.getLastSyncTime());
                    } else {
                        DateUtil dateUtil3 = new DateUtil();
                        dateUtil3.addDay(-30);
                        ktxRunOnBgFix.downHeartRateDetail(dateUtil3.getTimestamp());
                        ktxRunOnBgFix.syncDao.insert(new SyncDataEntity(companion.getInstance().getUid(), "Heart_Rate_Action", dateUtil3.getTimestamp()));
                    }
                    SyncDataEntity syncDataEntityQueryByUidAndAction4 = ktxRunOnBgFix.syncDao.queryByUidAndAction(companion.getInstance().getUid(), "Sport_Plus_Action");
                    if (syncDataEntityQueryByUidAndAction4 != null) {
                        ktxRunOnBgFix.downSportDetail(syncDataEntityQueryByUidAndAction4.getLastSyncTime() / ((long) 1000));
                    } else {
                        DateUtil dateUtil4 = new DateUtil();
                        dateUtil4.addDay(-30);
                        ktxRunOnBgFix.downSportDetail(dateUtil4.getTimestamp() / ((long) 1000));
                        ktxRunOnBgFix.syncDao.insert(new SyncDataEntity(companion.getInstance().getUid(), "Sport_Plus_Action", dateUtil4.getTimestamp()));
                    }
                    SyncDataEntity syncDataEntityQueryByUidAndAction5 = ktxRunOnBgFix.syncDao.queryByUidAndAction(companion.getInstance().getUid(), "BloodPressure_Action");
                    if (syncDataEntityQueryByUidAndAction5 != null) {
                        ktxRunOnBgFix.downBpList(syncDataEntityQueryByUidAndAction5.getLastSyncTime());
                    } else {
                        DateUtil dateUtil5 = new DateUtil();
                        dateUtil5.addDay(-30);
                        ktxRunOnBgFix.downBpList(dateUtil5.getTimestamp());
                        ktxRunOnBgFix.syncDao.insert(new SyncDataEntity(companion.getInstance().getUid(), "BloodPressure_Action", dateUtil5.getTimestamp()));
                    }
                    SyncDataEntity syncDataEntityQueryByUidAndAction6 = ktxRunOnBgFix.syncDao.queryByUidAndAction(companion.getInstance().getUid(), "BloodOxygen_Action");
                    if (syncDataEntityQueryByUidAndAction6 != null) {
                        ktxRunOnBgFix.downBoList(syncDataEntityQueryByUidAndAction6.getLastSyncTime());
                    } else {
                        DateUtil dateUtil6 = new DateUtil();
                        dateUtil6.addDay(-30);
                        ktxRunOnBgFix.downBoList(dateUtil6.getTimestamp());
                        ktxRunOnBgFix.syncDao.insert(new SyncDataEntity(companion.getInstance().getUid(), "BloodOxygen_Action", dateUtil6.getTimestamp()));
                    }
                    SyncDataEntity syncDataEntityQueryByUidAndAction7 = ktxRunOnBgFix.syncDao.queryByUidAndAction(companion.getInstance().getUid(), "Temperature_Action");
                    if (syncDataEntityQueryByUidAndAction7 != null) {
                        ktxRunOnBgFix.downTemperature(syncDataEntityQueryByUidAndAction7.getLastSyncTime());
                        return;
                    }
                    DateUtil dateUtil7 = new DateUtil();
                    dateUtil7.addDay(-30);
                    ktxRunOnBgFix.downTemperature(dateUtil7.getTimestamp());
                    ktxRunOnBgFix.syncDao.insert(new SyncDataEntity(companion.getInstance().getUid(), "Temperature_Action", dateUtil7.getTimestamp()));
                }
            });
        }
    }

    public final void downGoalSetting() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06671(null), 3, null);
    }

    public final void downUserProfile() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06721(null), 3, null);
    }

    public final void upAll() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        XLog.i(Boolean.valueOf(companion.getInstance().getLoginStatus()));
        if (companion.getInstance().getLoginStatus()) {
            ThreadExtKt.ktxRunOnBgFix(this, new Function1<NetService, Unit>() { // from class: com.qcwireless.smart.ui.base.service.NetService.upAll.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(NetService netService) {
                    invoke2(netService);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull NetService ktxRunOnBgFix) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                    ktxRunOnBgFix.upHeartRateDetail();
                    ktxRunOnBgFix.upSleepDetail();
                    ktxRunOnBgFix.upSportDetailDetail();
                    ktxRunOnBgFix.upStepsDetail();
                    ktxRunOnBgFix.upBpList();
                    ktxRunOnBgFix.upBoList();
                    ktxRunOnBgFix.upTemperatureList();
                }
            });
        }
    }

    public final void upCollectionData() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06761(null), 3, null);
    }
}
