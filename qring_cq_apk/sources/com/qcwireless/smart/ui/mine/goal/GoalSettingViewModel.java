package com.qcwireless.smart.ui.mine.goal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.TargetSettingReq;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0010J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bJ\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8F¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "userProfileRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;)V", "", "queryUserByUid", "()V", "queryTargetByMac", "", "uid", "(J)V", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "entity", "saveUserEntity", "(Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)V", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "saveUserEntityTarget", "(Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;)V", "userEntity", "sendToDevice", "goalSettingFromServer", "updateGoalSettingToServer", "a", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel$GoalSettingUI;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel$GoalSettingMacUI;", "c", "_uiTargetState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiTargetState", "uiTargetState", "GoalSettingMacUI", "GoalSettingUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GoalSettingViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UserProfileRepository userProfileRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiTargetState;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel$GoalSettingMacUI;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "target", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;)V", "component1", "()Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "copy", "(Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;)Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel$GoalSettingMacUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "getTarget", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class GoalSettingMacUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final TargetEntity target;

        public GoalSettingMacUI(@NotNull TargetEntity target) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
        }

        public static /* synthetic */ GoalSettingMacUI copy$default(GoalSettingMacUI goalSettingMacUI, TargetEntity targetEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                targetEntity = goalSettingMacUI.target;
            }
            return goalSettingMacUI.copy(targetEntity);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TargetEntity getTarget() {
            return this.target;
        }

        @NotNull
        public final GoalSettingMacUI copy(@NotNull TargetEntity target) {
            Intrinsics.checkNotNullParameter(target, "target");
            return new GoalSettingMacUI(target);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoalSettingMacUI) && Intrinsics.areEqual(this.target, ((GoalSettingMacUI) other).target);
        }

        @NotNull
        public final TargetEntity getTarget() {
            return this.target;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        @NotNull
        public String toString() {
            return "GoalSettingMacUI(target=" + this.target + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel$GoalSettingUI;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "userEntity", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)V", "component1", "()Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "copy", "(Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)Lcom/qcwireless/smart/ui/mine/goal/GoalSettingViewModel$GoalSettingUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getUserEntity", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class GoalSettingUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final UserEntity userEntity;

        public GoalSettingUI(@NotNull UserEntity userEntity) {
            Intrinsics.checkNotNullParameter(userEntity, "userEntity");
            this.userEntity = userEntity;
        }

        public static /* synthetic */ GoalSettingUI copy$default(GoalSettingUI goalSettingUI, UserEntity userEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                userEntity = goalSettingUI.userEntity;
            }
            return goalSettingUI.copy(userEntity);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UserEntity getUserEntity() {
            return this.userEntity;
        }

        @NotNull
        public final GoalSettingUI copy(@NotNull UserEntity userEntity) {
            Intrinsics.checkNotNullParameter(userEntity, "userEntity");
            return new GoalSettingUI(userEntity);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoalSettingUI) && Intrinsics.areEqual(this.userEntity, ((GoalSettingUI) other).userEntity);
        }

        @NotNull
        public final UserEntity getUserEntity() {
            return this.userEntity;
        }

        public int hashCode() {
            return this.userEntity.hashCode();
        }

        @NotNull
        public String toString() {
            return "GoalSettingUI(userEntity=" + this.userEntity + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel$updateGoalSettingToServer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel$updateGoalSettingToServer$1", f = "GoalSettingViewModel.kt", i = {}, l = {95, 95}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserEntity $userEntity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10591(UserEntity userEntity, Continuation<? super C10591> continuation) {
            super(2, continuation);
            this.$userEntity = userEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return GoalSettingViewModel.this.new C10591(this.$userEntity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserProfileRepository userProfileRepository = GoalSettingViewModel.this.userProfileRepository;
                UserEntity userEntity = this.$userEntity;
                this.label = 1;
                obj = userProfileRepository.updateGoalSettingToServer(userEntity, this);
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
            C03341 c03341 = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel.updateGoalSettingToServer.1.1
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
            if (((Flow) obj).collect(c03341, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10591) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public GoalSettingViewModel(@NotNull UserProfileRepository userProfileRepository) {
        Intrinsics.checkNotNullParameter(userProfileRepository, "userProfileRepository");
        this.userProfileRepository = userProfileRepository;
        this._uiState = new MutableLiveData();
        this._uiTargetState = new MutableLiveData();
    }

    @NotNull
    public final LiveData<GoalSettingUI> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final LiveData<GoalSettingMacUI> getUiTargetState() {
        return this._uiTargetState;
    }

    public final void goalSettingFromServer() {
    }

    public final void queryTargetByMac() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<GoalSettingViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel.queryTargetByMac.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoalSettingViewModel goalSettingViewModel) {
                invoke2(goalSettingViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GoalSettingViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                TargetEntity targetEntityQueryTarget = ktxRunOnBgSingle.userProfileRepository.queryTarget();
                if (targetEntityQueryTarget != null) {
                    ktxRunOnBgSingle._uiTargetState.postValue(new GoalSettingMacUI(targetEntityQueryTarget));
                } else {
                    ktxRunOnBgSingle._uiTargetState.postValue(new GoalSettingMacUI(TargetEntity.INSTANCE.getDeFault()));
                }
            }
        });
    }

    public final void queryUserByUid() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<GoalSettingViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel.queryUserByUid.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoalSettingViewModel goalSettingViewModel) {
                invoke2(goalSettingViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GoalSettingViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserEntity userEntityQueryUserByUid = ktxRunOnBgSingle.userProfileRepository.queryUserByUid(UserConfig.INSTANCE.getInstance().getUid());
                if (userEntityQueryUserByUid != null) {
                    ktxRunOnBgSingle._uiState.postValue(new GoalSettingUI(userEntityQueryUserByUid));
                } else {
                    ktxRunOnBgSingle._uiState.postValue(new GoalSettingUI(UserEntity.INSTANCE.getDefaultUserEntity()));
                }
            }
        });
    }

    public final void saveUserEntity(@NotNull final UserEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<GoalSettingViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel.saveUserEntity.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoalSettingViewModel goalSettingViewModel) {
                invoke2(goalSettingViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GoalSettingViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.userProfileRepository.insertUser(entity);
            }
        });
    }

    public final void saveUserEntityTarget(@NotNull final TargetEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<GoalSettingViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel.saveUserEntityTarget.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoalSettingViewModel goalSettingViewModel) {
                invoke2(goalSettingViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GoalSettingViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.userProfileRepository.insertTarget(entity);
            }
        });
    }

    public final void sendToDevice(@NotNull UserEntity userEntity) {
        Intrinsics.checkNotNullParameter(userEntity, "userEntity");
        float f = 1000;
        float f2 = 60;
        CommandHandle.getInstance().executeReqCmdNoCallback(TargetSettingReq.getWriteInstance(userEntity.getGoalSteps(), (int) (userEntity.getGoalCalorie() * f), (int) (userEntity.getGoalDistance() * f), (int) (userEntity.getGoalSportTime() * f2), (int) (userEntity.getGoalSleepTime() * f2)));
    }

    public final void updateGoalSettingToServer(@NotNull UserEntity userEntity) {
        Intrinsics.checkNotNullParameter(userEntity, "userEntity");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10591(userEntity, null), 3, null);
    }

    public final void queryUserByUid(final long uid) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<GoalSettingViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel.queryUserByUid.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoalSettingViewModel goalSettingViewModel) {
                invoke2(goalSettingViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GoalSettingViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserEntity userEntityQueryUserByUid = ktxRunOnBgSingle.userProfileRepository.queryUserByUid(uid);
                if (userEntityQueryUserByUid != null) {
                    ktxRunOnBgSingle._uiState.postValue(new GoalSettingUI(userEntityQueryUserByUid));
                }
            }
        });
    }
}
