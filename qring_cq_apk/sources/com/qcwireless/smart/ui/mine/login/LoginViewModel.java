package com.qcwireless.smart.ui.mine.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.common.Scopes;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.response.mine.UserLoginResp;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.LoginRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.service.NetService;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/mine/login/LoginViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/mine/LoginRepository;", "repository", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "userProfileRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/mine/LoginRepository;Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;)V", "", Scopes.EMAIL, "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;", "register", "", "insertOrUpdateProfile", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/mine/NetState;)V", "account", "password", "", "type", "login", "(Ljava/lang/String;Ljava/lang/String;I)V", "loginChina", "a", "Lcom/qcwireless/smart/ui/base/repository/mine/LoginRepository;", "getRepository", "()Lcom/qcwireless/smart/ui/base/repository/mine/LoginRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "d", "I", "notLoginId", "Landroidx/lifecycle/LiveData;", "getLoginUI", "()Landroidx/lifecycle/LiveData;", "loginUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoginViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LoginRepository repository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UserProfileRepository userProfileRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int notLoginId;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.login.LoginViewModel$login$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.login.LoginViewModel$login$1", f = "LoginViewModel.kt", i = {}, l = {VendorConstants.Operation.SET_MMI, VendorConstants.Operation.SET_MMI}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $account;
        final /* synthetic */ String $password;
        final /* synthetic */ int $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10601(String str, String str2, int i, Continuation<? super C10601> continuation) {
            super(2, continuation);
            this.$account = str;
            this.$password = str2;
            this.$type = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoginViewModel.this.new C10601(this.$account, this.$password, this.$type, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception unused) {
                LoginViewModel.this._uiState.postValue(new NetState(false, null, -11111, true, 3, null));
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoginRepository repository = LoginViewModel.this.getRepository();
                String str = this.$account;
                String str2 = this.$password;
                int i2 = this.$type;
                this.label = 1;
                obj = repository.login(str, str2, i2, this);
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
            final String str3 = this.$password;
            final LoginViewModel loginViewModel = LoginViewModel.this;
            final String str4 = this.$account;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.login.LoginViewModel.login.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<UserLoginResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<UserLoginResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setUserPwd(str3);
                    companion.getInstance().save();
                    loginViewModel.insertOrUpdateProfile(str4, netState);
                    loginViewModel._uiState.postValue(netState);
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
            return ((C10601) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.login.LoginViewModel$loginChina$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.login.LoginViewModel$loginChina$1", f = "LoginViewModel.kt", i = {}, l = {45, 45}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $account;
        final /* synthetic */ String $password;
        final /* synthetic */ int $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10611(String str, String str2, int i, Continuation<? super C10611> continuation) {
            super(2, continuation);
            this.$account = str;
            this.$password = str2;
            this.$type = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoginViewModel.this.new C10611(this.$account, this.$password, this.$type, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception unused) {
                LoginViewModel.this._uiState.postValue(new NetState(false, null, -11111, true, 3, null));
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoginRepository repository = LoginViewModel.this.getRepository();
                String str = this.$account;
                String str2 = this.$password;
                int i2 = this.$type;
                this.label = 1;
                obj = repository.loginChina(str, str2, i2, this);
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
            final String str3 = this.$password;
            final LoginViewModel loginViewModel = LoginViewModel.this;
            final String str4 = this.$account;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.login.LoginViewModel.loginChina.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<UserLoginResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<UserLoginResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setUserPwd(str3);
                    companion.getInstance().save();
                    loginViewModel.insertOrUpdateProfile(str4, netState);
                    loginViewModel._uiState.postValue(netState);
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
            return ((C10611) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public LoginViewModel(@NotNull LoginRepository repository, @NotNull UserProfileRepository userProfileRepository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(userProfileRepository, "userProfileRepository");
        this.repository = repository;
        this.userProfileRepository = userProfileRepository;
        this._uiState = new MutableLiveData();
        this.notLoginId = 968888;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void insertOrUpdateProfile(final String email, final NetState<UserLoginResp> register) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<LoginViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.login.LoginViewModel.insertOrUpdateProfile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoginViewModel loginViewModel) {
                invoke2(loginViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LoginViewModel ktxRunOnBgSingle) {
                UserEntity userEntityQueryUserByUid;
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserLoginResp userLoginRespIsSuccess = register.isSuccess();
                if (userLoginRespIsSuccess == null || userLoginRespIsSuccess.getRetCode() != 0) {
                    return;
                }
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setUserToken(userLoginRespIsSuccess.getToken());
                companion.getInstance().setUserEmail(email);
                companion.getInstance().setUid(userLoginRespIsSuccess.getUid());
                companion.getInstance().save();
                NetService.INSTANCE.getGetInstance().downUserProfile();
                if (ktxRunOnBgSingle.userProfileRepository.queryUserByUid(userLoginRespIsSuccess.getUid()) != null || (userEntityQueryUserByUid = ktxRunOnBgSingle.userProfileRepository.queryUserByUid(ktxRunOnBgSingle.notLoginId)) == null) {
                    return;
                }
                ktxRunOnBgSingle.userProfileRepository.insertUser(new UserEntity(userLoginRespIsSuccess.getUid(), email, userEntityQueryUserByUid.getNickName(), userEntityQueryUserByUid.getGender(), userEntityQueryUserByUid.getWeight(), userEntityQueryUserByUid.getWeightLbs(), userEntityQueryUserByUid.getHeight(), userEntityQueryUserByUid.getBirthday(), userEntityQueryUserByUid.getAvatarUrl(), userEntityQueryUserByUid.getAvatarUrl(), userEntityQueryUserByUid.getGoalSteps(), userEntityQueryUserByUid.getGoalCalorie(), userEntityQueryUserByUid.getGoalDistance(), userEntityQueryUserByUid.getGoalSportTime(), userEntityQueryUserByUid.getGoalSleepTime(), userLoginRespIsSuccess.getRegisterDate(), 0));
            }
        });
    }

    @NotNull
    public final LiveData<NetState<UserLoginResp>> getLoginUI() {
        return this._uiState;
    }

    @NotNull
    public final LoginRepository getRepository() {
        return this.repository;
    }

    public final void login(@NotNull String account, @NotNull String password, int type) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(password, "password");
        launchOnUI(new C10601(account, password, type, null));
    }

    public final void loginChina(@NotNull String account, @NotNull String password, int type) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(password, "password");
        launchOnUI(new C10611(account, password, type, null));
    }
}
