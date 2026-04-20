package com.qcwireless.smart.ui.mine.ucenter;

import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.event.LoginOutEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.mine.MineFragment;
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
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$showLogOffDialog$2$1", f = "UserProfileActivity.kt", i = {0}, l = {537, 537}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
public final class UserProfileActivity$showLogOffDialog$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserProfileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileActivity$showLogOffDialog$2$1(UserProfileActivity userProfileActivity, Continuation<? super UserProfileActivity$showLogOffDialog$2$1> continuation) {
        super(2, continuation);
        this.this$0 = userProfileActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        UserProfileActivity$showLogOffDialog$2$1 userProfileActivity$showLogOffDialog$2$1 = new UserProfileActivity$showLogOffDialog$2$1(this.this$0, continuation);
        userProfileActivity$showLogOffDialog$2$1.L$0 = obj;
        return userProfileActivity$showLogOffDialog$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        final CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            String strValueOf = String.valueOf(UserConfig.INSTANCE.getInstance().getUid());
            XLog.i(strValueOf);
            UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = getInstance.logOff(strValueOf, this);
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
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        final UserProfileActivity userProfileActivity = this.this$0;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$showLogOffDialog$2$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                if (netState.getRetCode() == 0) {
                    CoroutineScope coroutineScope2 = coroutineScope;
                    final UserProfileActivity userProfileActivity2 = userProfileActivity;
                    ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity.showLogOffDialog.2.1.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                            invoke2(coroutineScope3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            userProfileActivity2.dismissLoadingDialog();
                        }
                    });
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setLoginStatus(false);
                    companion.getInstance().setUid(0L);
                    companion.getInstance().setUserPwd("");
                    companion.getInstance().setContactId("");
                    companion.getInstance().setUserEmail("");
                    companion.getInstance().save();
                    EventBus.getDefault().post(new LoginOutEvent());
                    EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
                    userProfileActivity.finish();
                }
                return Unit.a;
            }
        };
        this.L$0 = null;
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((UserProfileActivity$showLogOffDialog$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
