package com.qcwireless.smart.ui.friends.vm;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.common.Scopes;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.friends.bean.FriendsViewBean;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.model.InviteUserModel;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\"\u001a\u00020#J\u001e\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\r2\b\u0010&\u001a\u0004\u0018\u00010'J\u000e\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*J\u0018\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020*J\u0006\u0010.\u001a\u00020#J\u0018\u0010/\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020*R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000bR\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00160\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000bR\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00160\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000b¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/friends/vm/FriendsRankingVM;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "repository", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "stepRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "(Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;)V", "firstStepModelLD", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "getFirstStepModelLD", "()Landroidx/lifecycle/MutableLiveData;", "inviteListLD", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "getInviteListLD", "inviteSuccessLD", "", "getInviteSuccessLD", "likeFriendLD", "getLikeFriendLD", "likeMeListLD", "", "getLikeMeListLD", "mineStepModelLD", "getMineStepModelLD", "rankingListLD", "getRankingListLD", "getRepository", "()Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "getStepRepository", "()Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "unLikeFriendLD", "getUnLikeFriendLD", "familyDataList", "", "familyDataListByLocation", "resultList", "todayStep", "Lcom/qcwireless/smart/ui/friends/bean/FriendsViewBean;", "inviteFriend", Scopes.EMAIL, "", "likeFriend", "friendId", "timeStamp", "likeMeList", "unlikeFriend", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendsRankingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsRankingVM.kt\ncom/qcwireless/smart/ui/friends/vm/FriendsRankingVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1010#2,2:163\n1872#2,3:165\n*S KotlinDebug\n*F\n+ 1 FriendsRankingVM.kt\ncom/qcwireless/smart/ui/friends/vm/FriendsRankingVM\n*L\n140#1:163,2\n148#1:165,3\n*E\n"})
public final class FriendsRankingVM extends BaseViewModel {

    @NotNull
    private final MutableLiveData<FriendStepModel> firstStepModelLD;

    @NotNull
    private final MutableLiveData<List<InviteUserModel>> inviteListLD;

    @NotNull
    private final MutableLiveData<Boolean> inviteSuccessLD;

    @NotNull
    private final MutableLiveData<Boolean> likeFriendLD;

    @NotNull
    private final MutableLiveData<List<FriendStepModel>> likeMeListLD;

    @NotNull
    private final MutableLiveData<FriendStepModel> mineStepModelLD;

    @NotNull
    private final MutableLiveData<List<FriendStepModel>> rankingListLD;

    @NotNull
    private final FriendsRepository repository;

    @NotNull
    private final StepDetailRepository stepRepository;

    @NotNull
    private final MutableLiveData<Boolean> unLikeFriendLD;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$familyDataList$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$familyDataList$1", f = "FriendsRankingVM.kt", i = {0, 0, 1, 1, 1}, l = {94, 96, 96}, m = "invokeSuspend", n = {"resultList", "mineStepModel", "resultList", "mineStepModel", "todayStep"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = FriendsRankingVM.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00b3 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L3c
                if (r1 == r4) goto L30
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r14)
                goto Lb4
            L17:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L1f:
                java.lang.Object r1 = r13.L$2
                com.qcwireless.smart.ui.base.repository.entity.StepTotal r1 = (com.qcwireless.smart.ui.base.repository.entity.StepTotal) r1
                java.lang.Object r3 = r13.L$1
                kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
                java.lang.Object r4 = r13.L$0
                java.util.List r4 = (java.util.List) r4
                kotlin.ResultKt.throwOnFailure(r14)
                goto L9c
            L30:
                java.lang.Object r1 = r13.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r4 = r13.L$0
                java.util.List r4 = (java.util.List) r4
                kotlin.ResultKt.throwOnFailure(r14)
                goto L6d
            L3c:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                r6 = r14
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                java.util.ArrayList r14 = new java.util.ArrayList
                r14.<init>()
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$familyDataList$1$todayStep$1 r9 = new com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$familyDataList$1$todayStep$1
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM r7 = com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.this
                r9.<init>(r7, r5)
                r10 = 3
                r11 = 0
                r7 = 0
                r8 = 0
                kotlinx.coroutines.Deferred r6 = kotlinx.coroutines.BuildersKt.async$default(r6, r7, r8, r9, r10, r11)
                r13.L$0 = r14
                r13.L$1 = r1
                r13.label = r4
                java.lang.Object r4 = r6.await(r13)
                if (r4 != r0) goto L6a
                return r0
            L6a:
                r12 = r4
                r4 = r14
                r14 = r12
            L6d:
                com.qcwireless.smart.ui.base.repository.entity.StepTotal r14 = (com.qcwireless.smart.ui.base.repository.entity.StepTotal) r14
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r7 = "todayStep:"
                r6.append(r7)
                r6.append(r14)
                java.lang.String r6 = r6.toString()
                com.elvishew.xlog.XLog.i(r6)
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM r6 = com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.this
                com.qcwireless.smart.ui.friends.vm.FriendsRepository r6 = r6.getRepository()
                r13.L$0 = r4
                r13.L$1 = r1
                r13.L$2 = r14
                r13.label = r3
                java.lang.Object r3 = r6.familyDataList(r13)
                if (r3 != r0) goto L98
                return r0
            L98:
                r12 = r1
                r1 = r14
                r14 = r3
                r3 = r12
            L9c:
                kotlinx.coroutines.flow.Flow r14 = (kotlinx.coroutines.flow.Flow) r14
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$familyDataList$1$1 r6 = new com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$familyDataList$1$1
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM r7 = com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.this
                r6.<init>()
                r13.L$0 = r5
                r13.L$1 = r5
                r13.L$2 = r5
                r13.label = r2
                java.lang.Object r14 = r14.collect(r6, r13)
                if (r14 != r0) goto Lb4
                return r0
            Lb4:
                kotlin.Unit r14 = kotlin.Unit.a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$inviteFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$inviteFriend$1", f = "FriendsRankingVM.kt", i = {}, l = {38, 38}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07541(String str, Continuation<? super C07541> continuation) {
            super(2, continuation);
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FriendsRankingVM.this.new C07541(this.$email, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = FriendsRankingVM.this.getRepository();
                String str = this.$email;
                this.label = 1;
                obj = repository.inviteFriend(str, this);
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
            final FriendsRankingVM friendsRankingVM = FriendsRankingVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.inviteFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        friendsRankingVM.getInviteSuccessLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        friendsRankingVM.getInviteSuccessLD().postValue(Boxing.boxBoolean(false));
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
            return ((C07541) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$likeFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$likeFriend$1", f = "FriendsRankingVM.kt", i = {}, l = {51, 51}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        final /* synthetic */ String $timeStamp;
        int label;
        final /* synthetic */ FriendsRankingVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07551(String str, FriendsRankingVM friendsRankingVM, String str2, Continuation<? super C07551> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.this$0 = friendsRankingVM;
            this.$timeStamp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07551(this.$friendId, this.this$0, this.$timeStamp, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4a
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L38
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.String r6 = r5.$friendId
                if (r6 == 0) goto L4a
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM r6 = r5.this$0
                com.qcwireless.smart.ui.friends.vm.FriendsRepository r6 = r6.getRepository()
                java.lang.String r1 = r5.$friendId
                java.lang.String r4 = r5.$timeStamp
                r5.label = r3
                java.lang.Object r6 = r6.likeFriend(r1, r4, r5)
                if (r6 != r0) goto L38
                return r0
            L38:
                kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$likeFriend$1$1 r1 = new com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$likeFriend$1$1
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM r3 = r5.this$0
                r1.<init>()
                r5.label = r2
                java.lang.Object r6 = r6.collect(r1, r5)
                if (r6 != r0) goto L4a
                return r0
            L4a:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.C07551.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07551) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$likeMeList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$likeMeList$1", f = "FriendsRankingVM.kt", i = {}, l = {79, 79}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C07561(Continuation<? super C07561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FriendsRankingVM.this.new C07561(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = FriendsRankingVM.this.getRepository();
                this.label = 1;
                obj = repository.likeMeList(this);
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
            final FriendsRankingVM friendsRankingVM = FriendsRankingVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.likeMeList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<FriendStepModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<FriendStepModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0 && netState.isSuccess() != null) {
                        friendsRankingVM.getLikeMeListLD().postValue(CollectionsKt.toMutableList((Collection) netState.isSuccess()));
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
            return ((C07561) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$unlikeFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$unlikeFriend$1", f = "FriendsRankingVM.kt", i = {}, l = {66, 66}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        final /* synthetic */ String $timeStamp;
        int label;
        final /* synthetic */ FriendsRankingVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07571(String str, FriendsRankingVM friendsRankingVM, String str2, Continuation<? super C07571> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.this$0 = friendsRankingVM;
            this.$timeStamp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07571(this.$friendId, this.this$0, this.$timeStamp, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4a
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L38
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.String r6 = r5.$friendId
                if (r6 == 0) goto L4a
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM r6 = r5.this$0
                com.qcwireless.smart.ui.friends.vm.FriendsRepository r6 = r6.getRepository()
                java.lang.String r1 = r5.$friendId
                java.lang.String r4 = r5.$timeStamp
                r5.label = r3
                java.lang.Object r6 = r6.unlikeFriend(r1, r4, r5)
                if (r6 != r0) goto L38
                return r0
            L38:
                kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$unlikeFriend$1$1 r1 = new com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$unlikeFriend$1$1
                com.qcwireless.smart.ui.friends.vm.FriendsRankingVM r3 = r5.this$0
                r1.<init>()
                r5.label = r2
                java.lang.Object r6 = r6.collect(r1, r5)
                if (r6 != r0) goto L4a
                return r0
            L4a:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM.C07571.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07571) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public FriendsRankingVM(@NotNull FriendsRepository repository, @NotNull StepDetailRepository stepRepository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(stepRepository, "stepRepository");
        this.repository = repository;
        this.stepRepository = stepRepository;
        this.inviteListLD = new MutableLiveData<>();
        this.inviteSuccessLD = new MutableLiveData<>();
        this.mineStepModelLD = new MutableLiveData<>();
        this.firstStepModelLD = new MutableLiveData<>();
        this.likeFriendLD = new MutableLiveData<>();
        this.unLikeFriendLD = new MutableLiveData<>();
        this.likeMeListLD = new MutableLiveData<>();
        this.rankingListLD = new MutableLiveData<>();
    }

    public final void familyDataList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void familyDataListByLocation(@NotNull List<FriendStepModel> resultList, @Nullable FriendsViewBean todayStep) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        if (resultList.isEmpty()) {
            return;
        }
        if (resultList.size() > 1) {
            CollectionsKt.sortWith(resultList, new Comparator() { // from class: com.qcwireless.smart.ui.friends.vm.FriendsRankingVM$familyDataListByLocation$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(-((FriendStepModel) t).getStep()), Integer.valueOf(-((FriendStepModel) t2).getStep()));
                }
            });
        }
        int i = 0;
        if (!resultList.isEmpty()) {
            FriendStepModel friendStepModel = resultList.get(0);
            if (!Intrinsics.areEqual(this.firstStepModelLD.getValue(), friendStepModel)) {
                this.firstStepModelLD.postValue(friendStepModel);
            }
        }
        FriendStepModel friendStepModel2 = null;
        for (Object obj : resultList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FriendStepModel friendStepModel3 = (FriendStepModel) obj;
            friendStepModel3.setRanking(i2);
            if (Intrinsics.areEqual(friendStepModel3.getUid(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()))) {
                friendStepModel3.setStep(todayStep != null ? todayStep.getStep() : friendStepModel3.getStep());
                friendStepModel2 = friendStepModel3;
            }
            i = i2;
        }
        if (friendStepModel2 != null) {
            this.mineStepModelLD.postValue(friendStepModel2);
        }
        this.rankingListLD.postValue(resultList);
    }

    @NotNull
    public final MutableLiveData<FriendStepModel> getFirstStepModelLD() {
        return this.firstStepModelLD;
    }

    @NotNull
    public final MutableLiveData<List<InviteUserModel>> getInviteListLD() {
        return this.inviteListLD;
    }

    @NotNull
    public final MutableLiveData<Boolean> getInviteSuccessLD() {
        return this.inviteSuccessLD;
    }

    @NotNull
    public final MutableLiveData<Boolean> getLikeFriendLD() {
        return this.likeFriendLD;
    }

    @NotNull
    public final MutableLiveData<List<FriendStepModel>> getLikeMeListLD() {
        return this.likeMeListLD;
    }

    @NotNull
    public final MutableLiveData<FriendStepModel> getMineStepModelLD() {
        return this.mineStepModelLD;
    }

    @NotNull
    public final MutableLiveData<List<FriendStepModel>> getRankingListLD() {
        return this.rankingListLD;
    }

    @NotNull
    public final FriendsRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final StepDetailRepository getStepRepository() {
        return this.stepRepository;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUnLikeFriendLD() {
        return this.unLikeFriendLD;
    }

    public final void inviteFriend(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07541(email, null), 3, null);
    }

    public final void likeFriend(@Nullable String friendId, @NotNull String timeStamp) {
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07551(friendId, this, timeStamp, null), 3, null);
    }

    public final void likeMeList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07561(null), 3, null);
    }

    public final void unlikeFriend(@Nullable String friendId, @NotNull String timeStamp) {
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07571(friendId, this, timeStamp, null), 3, null);
    }
}
