package com.qcwireless.smart.ui.friends.vm;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.friends.bean.InviteResult;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013J\"\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0018R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000b¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/friends/vm/PushViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "friendsRepository", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "loverRepository", "Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "(Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;)V", "agreeFriendLD", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/friends/bean/InviteResult;", "getAgreeFriendLD", "()Landroidx/lifecycle/MutableLiveData;", "agreeLoverLD", "getAgreeLoverLD", "getFriendsRepository", "()Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "getLoverRepository", "()Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "upPushCidLD", "", "getUpPushCidLD", "agreementOrRefuse", "", "friendUid", "", "agree", "agreementOrRefuseLover", "upPushCid", "cid", "enable", "", "uid", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PushViewModel extends BaseViewModel {

    @NotNull
    private final MutableLiveData<InviteResult> agreeFriendLD;

    @NotNull
    private final MutableLiveData<InviteResult> agreeLoverLD;

    @NotNull
    private final FriendsRepository friendsRepository;

    @NotNull
    private final LoverRepository loverRepository;

    @NotNull
    private final MutableLiveData<Boolean> upPushCidLD;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.PushViewModel$agreementOrRefuse$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.PushViewModel$agreementOrRefuse$1", f = "PushViewModel.kt", i = {}, l = {54, 54}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $agree;
        final /* synthetic */ String $friendUid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$friendUid = str;
            this.$agree = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PushViewModel.this.new AnonymousClass1(this.$friendUid, this.$agree, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository friendsRepository = PushViewModel.this.getFriendsRepository();
                String str = this.$friendUid;
                boolean z = this.$agree;
                this.label = 1;
                obj = friendsRepository.agreementOrRefuse(str, z, this);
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
            final PushViewModel pushViewModel = PushViewModel.this;
            final boolean z2 = this.$agree;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.PushViewModel.agreementOrRefuse.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    pushViewModel.getAgreeFriendLD().postValue(new InviteResult(z2, netState.getRetCode()));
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.PushViewModel$agreementOrRefuseLover$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.PushViewModel$agreementOrRefuseLover$1", f = "PushViewModel.kt", i = {}, l = {VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS, VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $agree;
        final /* synthetic */ String $friendUid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08701(String str, boolean z, Continuation<? super C08701> continuation) {
            super(2, continuation);
            this.$friendUid = str;
            this.$agree = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PushViewModel.this.new C08701(this.$friendUid, this.$agree, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = PushViewModel.this.getLoverRepository();
                String str = this.$friendUid;
                boolean z = this.$agree;
                this.label = 1;
                obj = loverRepository.agreementOrRefuseLover(str, z, this);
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
            final PushViewModel pushViewModel = PushViewModel.this;
            final boolean z2 = this.$agree;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.PushViewModel.agreementOrRefuseLover.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    pushViewModel.getAgreeLoverLD().postValue(new InviteResult(z2, netState.getRetCode()));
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
            return ((C08701) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.PushViewModel$upPushCid$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.PushViewModel$upPushCid$1", f = "PushViewModel.kt", i = {}, l = {24, 24}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cid;
        final /* synthetic */ int $enable;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08711(String str, int i, String str2, Continuation<? super C08711> continuation) {
            super(2, continuation);
            this.$cid = str;
            this.$enable = i;
            this.$uid = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PushViewModel.this.new C08711(this.$cid, this.$enable, this.$uid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository friendsRepository = PushViewModel.this.getFriendsRepository();
                String str = this.$cid;
                int i2 = this.$enable;
                String str2 = this.$uid;
                this.label = 1;
                obj = friendsRepository.upPushCid(str, i2, str2, this);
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
            final String str3 = this.$cid;
            final PushViewModel pushViewModel = PushViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.PushViewModel.upPushCid.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        XLog.tag("qcPushCid").i("FireBase upPushCid->cid:" + str3);
                        XLog.tag("qcPushCid").i("推送cid上报成功!:" + str3);
                        pushViewModel.getUpPushCidLD().postValue(Boxing.boxBoolean(true));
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
            return ((C08711) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public PushViewModel(@NotNull FriendsRepository friendsRepository, @NotNull LoverRepository loverRepository) {
        Intrinsics.checkNotNullParameter(friendsRepository, "friendsRepository");
        Intrinsics.checkNotNullParameter(loverRepository, "loverRepository");
        this.friendsRepository = friendsRepository;
        this.loverRepository = loverRepository;
        this.agreeFriendLD = new MutableLiveData<>();
        this.agreeLoverLD = new MutableLiveData<>();
        this.upPushCidLD = new MutableLiveData<>();
    }

    public static /* synthetic */ void upPushCid$default(PushViewModel pushViewModel, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        pushViewModel.upPushCid(str, i, str2);
    }

    public final void agreementOrRefuse(@NotNull String friendUid, boolean agree) {
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(friendUid, agree, null), 3, null);
    }

    public final void agreementOrRefuseLover(@NotNull String friendUid, boolean agree) {
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08701(friendUid, agree, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<InviteResult> getAgreeFriendLD() {
        return this.agreeFriendLD;
    }

    @NotNull
    public final MutableLiveData<InviteResult> getAgreeLoverLD() {
        return this.agreeLoverLD;
    }

    @NotNull
    public final FriendsRepository getFriendsRepository() {
        return this.friendsRepository;
    }

    @NotNull
    public final LoverRepository getLoverRepository() {
        return this.loverRepository;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUpPushCidLD() {
        return this.upPushCidLD;
    }

    public final void upPushCid(@NotNull String cid, int enable, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        XLog.i("FireBase upPushCid->uid:" + companion.getInstance().getUid() + ",enable:" + enable + ",cid" + cid);
        if (companion.getInstance().isLogin() || uid.length() > 0) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08711(cid, enable, uid, null), 3, null);
        } else {
            XLog.i("未登录，不用上报cid");
        }
    }
}
