package com.qcwireless.smart.ui.mine.register;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.common.Scopes;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.response.mine.UserLoginResp;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.RegisterRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\f\u0010\u0014J%\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/mine/register/RegisterViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/mine/RegisterRepository;", "registerRepository", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "userProfileRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/mine/RegisterRepository;Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;)V", "", Scopes.EMAIL, "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;", "register", "", "insertOrUpdateProfile", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/mine/NetState;)V", "account", "password", "", "type", "(Ljava/lang/String;Ljava/lang/String;I)V", "registerChina", "a", "Lcom/qcwireless/smart/ui/base/repository/mine/RegisterRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getRegisterUI", "()Landroidx/lifecycle/LiveData;", "registerUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RegisterViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RegisterRepository registerRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UserProfileRepository userProfileRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.register.RegisterViewModel$register$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.register.RegisterViewModel$register$1", f = "RegisterViewModel.kt", i = {}, l = {VendorConstants.Operation.GET_INFO_REQ, VendorConstants.Operation.GET_INFO_REQ}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $account;
        final /* synthetic */ String $password;
        final /* synthetic */ int $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10621(String str, String str2, int i, Continuation<? super C10621> continuation) {
            super(2, continuation);
            this.$account = str;
            this.$password = str2;
            this.$type = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RegisterViewModel.this.new C10621(this.$account, this.$password, this.$type, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RegisterRepository registerRepository = RegisterViewModel.this.registerRepository;
                String str = this.$account;
                String str2 = this.$password;
                int i2 = this.$type;
                this.label = 1;
                obj = registerRepository.register(str, str2, i2, this);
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
            final RegisterViewModel registerViewModel = RegisterViewModel.this;
            final String str3 = this.$account;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.register.RegisterViewModel.register.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<UserLoginResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<UserLoginResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    registerViewModel.insertOrUpdateProfile(str3, netState);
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
            return ((C10621) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.register.RegisterViewModel$registerChina$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.register.RegisterViewModel$registerChina$1", f = "RegisterViewModel.kt", i = {}, l = {38, 38}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $account;
        final /* synthetic */ String $password;
        final /* synthetic */ int $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10631(String str, String str2, int i, Continuation<? super C10631> continuation) {
            super(2, continuation);
            this.$account = str;
            this.$password = str2;
            this.$type = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RegisterViewModel.this.new C10631(this.$account, this.$password, this.$type, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RegisterRepository registerRepository = RegisterViewModel.this.registerRepository;
                String str = this.$account;
                String str2 = this.$password;
                int i2 = this.$type;
                this.label = 1;
                obj = registerRepository.registerChina(str, str2, i2, this);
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
            final RegisterViewModel registerViewModel = RegisterViewModel.this;
            final String str3 = this.$account;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.register.RegisterViewModel.registerChina.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<UserLoginResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<UserLoginResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    registerViewModel.insertOrUpdateProfile(str3, netState);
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
            return ((C10631) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public RegisterViewModel(@NotNull RegisterRepository registerRepository, @NotNull UserProfileRepository userProfileRepository) {
        Intrinsics.checkNotNullParameter(registerRepository, "registerRepository");
        Intrinsics.checkNotNullParameter(userProfileRepository, "userProfileRepository");
        this.registerRepository = registerRepository;
        this.userProfileRepository = userProfileRepository;
        this._uiState = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void insertOrUpdateProfile(final String email, final NetState<UserLoginResp> register) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<RegisterViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.register.RegisterViewModel.insertOrUpdateProfile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RegisterViewModel registerViewModel) {
                invoke2(registerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RegisterViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserLoginResp userLoginRespIsSuccess = register.isSuccess();
                if (userLoginRespIsSuccess == null || userLoginRespIsSuccess.getRetCode() != 0) {
                    ktxRunOnBgSingle._uiState.postValue(register);
                    return;
                }
                if (ktxRunOnBgSingle.userProfileRepository.queryUserByUid(userLoginRespIsSuccess.getUid()) == null) {
                    UserEntity defaultUserEntity = UserEntity.INSTANCE.getDefaultUserEntity();
                    defaultUserEntity.setTitle(userLoginRespIsSuccess.getUid());
                    defaultUserEntity.setRegisterDate(userLoginRespIsSuccess.getRegisterDate());
                    defaultUserEntity.setEmail(email);
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setUserToken(userLoginRespIsSuccess.getToken());
                    companion.getInstance().setUserEmail(email);
                    companion.getInstance().setUid(userLoginRespIsSuccess.getUid());
                    companion.getInstance().save();
                    ktxRunOnBgSingle.userProfileRepository.insertUser(defaultUserEntity);
                    ktxRunOnBgSingle._uiState.postValue(register);
                }
            }
        });
    }

    @NotNull
    public final LiveData<NetState<UserLoginResp>> getRegisterUI() {
        return this._uiState;
    }

    public final void register(@NotNull String account, @NotNull String password, int type) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(password, "password");
        launchOnUI(new C10621(account, password, type, null));
    }

    public final void registerChina(@NotNull String account, @NotNull String password, int type) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(password, "password");
        launchOnUI(new C10631(account, password, type, null));
    }
}
