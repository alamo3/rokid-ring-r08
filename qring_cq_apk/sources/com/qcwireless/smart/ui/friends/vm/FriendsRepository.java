package com.qcwireless.smart.ui.friends.vm;

import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.ui.base.bean.response.cs.WsChatMessage;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.model.FriendUserModel;
import com.qcwireless.smart.ui.friends.model.InviteUserModel;
import com.qcwireless.smart.ui.friends.model.UploadDataModel;
import com.realsil.sdk.bbpro.core.protocol.Contract;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.io.File;
import java.util.List;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nJ%\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ%\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ+\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J-\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J+\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000f0\u00050\u00042\u0006\u0010\u001a\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ%\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ#\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000f0\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J-\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J#\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J#\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000f0\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J%\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ-\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J9\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010%\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010)J%\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010+\u001a\u00020,H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010-J+\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "", "()V", "agreementOrRefuse", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "friendUid", "agree", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFriend", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteLover", "familyDataHistory", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "friendId", "familyDataList", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "familyUserInfo", "Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;", "friendEmail", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChatList", "Lcom/qcwireless/smart/ui/base/bean/response/cs/WsChatMessage;", "contactId", "inviteFriend", "inviteMyList", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "likeFriend", "timeStamp", "likeMeList", "myInvitationList", "reminderOfLover", "unlikeFriend", "upPushCid", "cid", "enable", "", "uid", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadBgImage", "file", "Ljava/io/File;", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadHealthData", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/qcwireless/smart/ui/friends/model/UploadDataModel;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FriendsRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<FriendsRepository> getInstance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<FriendsRepository>() { // from class: com.qcwireless.smart.ui.friends.vm.FriendsRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FriendsRepository invoke() {
            return new FriendsRepository();
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FriendsRepository getGetInstance() {
            return (FriendsRepository) FriendsRepository.getInstance$delegate.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2", f = "FriendsRepository.kt", i = {0, 1}, l = {292, 296, 298}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $agree;
        final /* synthetic */ String $friendUid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$1", f = "FriendsRepository.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$2", f = "FriendsRepository.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01732 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01732(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01732> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01732 c01732 = new C01732(this.$$this$flow, continuation);
                c01732.I$0 = i;
                return c01732.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$friendUid = str;
            this.$agree = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$friendUid, this.$agree, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x008a A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L32
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L8e
            L17:
                r11 = move-exception
                goto L8b
            L1a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L22:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L79
            L2a:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L67
            L32:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L17
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L17
                java.lang.String r6 = r10.$friendUid     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig$Companion r7 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r7 = r7.getInstance()     // Catch: java.lang.Exception -> L17
                long r7 = r7.getUid()     // Catch: java.lang.Exception -> L17
                java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Exception -> L17
                boolean r8 = r10.$agree     // Catch: java.lang.Exception -> L17
                if (r8 == 0) goto L57
                java.lang.String r8 = "1"
                goto L59
            L57:
                java.lang.String r8 = "3"
            L59:
                r10.L$0 = r11     // Catch: java.lang.Exception -> L17
                r10.label = r4     // Catch: java.lang.Exception -> L17
                java.lang.Object r1 = r1.agreementOrRefuse(r6, r7, r8, r10)     // Catch: java.lang.Exception -> L17
                if (r1 != r0) goto L64
                return r0
            L64:
                r9 = r1
                r1 = r11
                r11 = r9
            L67:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$1     // Catch: java.lang.Exception -> L17
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r1     // Catch: java.lang.Exception -> L17
                r10.label = r3     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r11, r4, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto L79
                return r0
            L79:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$2$2     // Catch: java.lang.Exception -> L17
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r5     // Catch: java.lang.Exception -> L17
                r10.label = r2     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r11, r3, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto L8e
                return r0
            L8b:
                r11.printStackTrace()
            L8e:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$agreementOrRefuse$4", f = "FriendsRepository.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2", f = "FriendsRepository.kt", i = {0, 1}, l = {201, 202, AudioEq.SEND_EQ_DATA_LENGTH}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07582 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendUid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$1", f = "FriendsRepository.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$2", f = "FriendsRepository.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01742 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01742(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01742> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01742 c01742 = new C01742(this.$$this$flow, continuation);
                c01742.I$0 = i;
                return c01742.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07582(String str, Continuation<? super C07582> continuation) {
            super(2, continuation);
            this.$friendUid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07582 c07582 = new C07582(this.$friendUid, continuation);
            c07582.L$0 = obj;
            return c07582;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L83
            L16:
                r10 = move-exception
                goto L80
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6e
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5c
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                java.lang.String r7 = r9.$friendUid     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.deleteFriend(r6, r7, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L59
                return r0
            L59:
                r8 = r1
                r1 = r10
                r10 = r8
            L5c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6e
                return r0
            L6e:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L83
                return r0
            L80:
                r10.printStackTrace()
            L83:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07582.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07582) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07593 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C07593(Continuation<? super C07593> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07593(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07593) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteFriend$4", f = "FriendsRepository.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07604 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07604(Continuation<? super C07604> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07604 c07604 = new C07604(continuation);
            c07604.L$0 = flowCollector;
            return c07604.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2", f = "FriendsRepository.kt", i = {0, 1}, l = {219, 220, 222}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07612 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deleteLover;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$1", f = "FriendsRepository.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$2", f = "FriendsRepository.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01752 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01752(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01752> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01752 c01752 = new C01752(this.$$this$flow, continuation);
                c01752.I$0 = i;
                return c01752.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07612(String str, Continuation<? super C07612> continuation) {
            super(2, continuation);
            this.$deleteLover = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07612 c07612 = new C07612(this.$deleteLover, continuation);
            c07612.L$0 = obj;
            return c07612;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L75
            L16:
                r9 = move-exception
                goto L72
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L20:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L60
            L28:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L4e
            L30:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = r8.$deleteLover     // Catch: java.lang.Exception -> L16
                r8.L$0 = r9     // Catch: java.lang.Exception -> L16
                r8.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.deleteLover(r6, r8)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L4b
                return r0
            L4b:
                r7 = r1
                r1 = r9
                r9 = r7
            L4e:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r1     // Catch: java.lang.Exception -> L16
                r8.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r9, r4, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L60
                return r0
            L60:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r5     // Catch: java.lang.Exception -> L16
                r8.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r9, r3, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L75
                return r0
            L72:
                r9.printStackTrace()
            L75:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07612.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07612) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07623 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C07623(Continuation<? super C07623> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07623(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07623) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$deleteLover$4", f = "FriendsRepository.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07634 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07634(Continuation<? super C07634> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07634 c07634 = new C07634(continuation);
            c07634.L$0 = flowCollector;
            return c07634.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2", f = "FriendsRepository.kt", i = {0, 1}, l = {126, 127, GattError.GATT_INTERNAL_ERROR}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07642 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$1", f = "FriendsRepository.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends FriendStepModel>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<FriendStepModel>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends FriendStepModel> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<FriendStepModel>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<FriendStepModel>>> flowCollector = this.$$this$flow;
                    NetState<List<FriendStepModel>> netState = new NetState<>(false, list, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<FriendStepModel> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$2", f = "FriendsRepository.kt", i = {}, l = {GattError.GATT_WRONG_STATE}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01762 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<FriendStepModel>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01762(FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, Continuation<? super C01762> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<List<FriendStepModel>>> flowCollector = this.$$this$flow;
                    NetState<List<FriendStepModel>> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01762 c01762 = new C01762(this.$$this$flow, continuation);
                c01762.I$0 = i;
                return c01762.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07642(String str, Continuation<? super C07642> continuation) {
            super(2, continuation);
            this.$friendId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07642 c07642 = new C07642(this.$friendId, continuation);
            c07642.L$0 = obj;
            return c07642;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L83
            L16:
                r10 = move-exception
                goto L80
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6e
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5c
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                java.lang.String r7 = r9.$friendId     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.familyDataHistory(r6, r7, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L59
                return r0
            L59:
                r8 = r1
                r1 = r10
                r10 = r8
            L5c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6e
                return r0
            L6e:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L83
                return r0
            L80:
                r10.printStackTrace()
            L83:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07642.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07642) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07653 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Continuation<? super Unit>, Object> {
        int label;

        public C07653(Continuation<? super C07653> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07653(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07653) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataHistory$4", f = "FriendsRepository.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07664 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07664(Continuation<? super C07664> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07664 c07664 = new C07664(continuation);
            c07664.L$0 = flowCollector;
            return c07664.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2", f = "FriendsRepository.kt", i = {0, 1}, l = {108, 109, 111}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07672 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$1", f = "FriendsRepository.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends FriendStepModel>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<FriendStepModel>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends FriendStepModel> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<FriendStepModel>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<FriendStepModel>>> flowCollector = this.$$this$flow;
                    NetState<List<FriendStepModel>> netState = new NetState<>(false, list, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<FriendStepModel> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$2", f = "FriendsRepository.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01772 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<FriendStepModel>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01772(FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, Continuation<? super C01772> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<List<FriendStepModel>>> flowCollector = this.$$this$flow;
                    NetState<List<FriendStepModel>> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01772 c01772 = new C01772(this.$$this$flow, continuation);
                c01772.I$0 = i;
                return c01772.invokeSuspend(Unit.a);
            }
        }

        public C07672(Continuation<? super C07672> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07672 c07672 = new C07672(continuation);
            c07672.L$0 = obj;
            return c07672;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L81
            L16:
                r10 = move-exception
                goto L7e
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6c
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5a
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.familyDataList(r6, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L57
                return r0
            L57:
                r8 = r1
                r1 = r10
                r10 = r8
            L5a:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6c
                return r0
            L6c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L81
                return r0
            L7e:
                r10.printStackTrace()
            L81:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07672.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07672) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07683 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Continuation<? super Unit>, Object> {
        int label;

        public C07683(Continuation<? super C07683> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07683(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07683) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyDataList$4", f = "FriendsRepository.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07694 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07694(Continuation<? super C07694> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07694 c07694 = new C07694(continuation);
            c07694.L$0 = flowCollector;
            return c07694.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2", f = "FriendsRepository.kt", i = {0, 1}, l = {165, 166, 168}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07702 extends SuspendLambda implements Function2<FlowCollector<? super NetState<FriendUserModel>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendEmail;
        final /* synthetic */ String $friendId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$1", f = "FriendsRepository.kt", i = {}, l = {BDLocation.TypeServerError}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, FriendUserModel, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<FriendUserModel>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<FriendUserModel>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FriendUserModel friendUserModel = (FriendUserModel) this.L$0;
                    FlowCollector<NetState<FriendUserModel>> flowCollector = this.$$this$flow;
                    NetState<FriendUserModel> netState = new NetState<>(false, friendUserModel, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull FriendUserModel friendUserModel, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = friendUserModel;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$2", f = "FriendsRepository.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01782 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<FriendUserModel>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01782(FlowCollector<? super NetState<FriendUserModel>> flowCollector, Continuation<? super C01782> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<FriendUserModel>> flowCollector = this.$$this$flow;
                    NetState<FriendUserModel> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01782 c01782 = new C01782(this.$$this$flow, continuation);
                c01782.I$0 = i;
                return c01782.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07702(String str, String str2, Continuation<? super C07702> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.$friendEmail = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07702 c07702 = new C07702(this.$friendId, this.$friendEmail, continuation);
            c07702.L$0 = obj;
            return c07702;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0073 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L77
            L16:
                r10 = move-exception
                goto L74
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L62
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L50
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = r9.$friendId     // Catch: java.lang.Exception -> L16
                java.lang.String r7 = r9.$friendEmail     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.familyUserInfo(r6, r7, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L4d
                return r0
            L4d:
                r8 = r1
                r1 = r10
                r10 = r8
            L50:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L62
                return r0
            L62:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L77
                return r0
            L74:
                r10.printStackTrace()
            L77:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07702.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<FriendUserModel>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07702) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07713 extends SuspendLambda implements Function2<FlowCollector<? super NetState<FriendUserModel>>, Continuation<? super Unit>, Object> {
        int label;

        public C07713(Continuation<? super C07713> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07713(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<FriendUserModel>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07713) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$familyUserInfo$4", f = "FriendsRepository.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07724 extends SuspendLambda implements Function3<FlowCollector<? super NetState<FriendUserModel>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07724(Continuation<? super C07724> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<FriendUserModel>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07724 c07724 = new C07724(continuation);
            c07724.L$0 = flowCollector;
            return c07724.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/cs/WsChatMessage;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2", f = "FriendsRepository.kt", i = {0, 1}, l = {333, 333, 336}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07732 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends WsChatMessage>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $contactId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/cs/WsChatMessage;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$1", f = "FriendsRepository.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends WsChatMessage>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<? extends WsChatMessage>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<WsChatMessage>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<? extends WsChatMessage>>> flowCollector = this.$$this$flow;
                    NetState<List<? extends WsChatMessage>> netState = new NetState<>(false, list, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull List<? extends WsChatMessage> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$2", f = "FriendsRepository.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01792 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<? extends WsChatMessage>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01792(FlowCollector<? super NetState<List<WsChatMessage>>> flowCollector, Continuation<? super C01792> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<List<? extends WsChatMessage>>> flowCollector = this.$$this$flow;
                    NetState<List<? extends WsChatMessage>> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01792 c01792 = new C01792(this.$$this$flow, continuation);
                c01792.I$0 = i;
                return c01792.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07732(String str, Continuation<? super C07732> continuation) {
            super(2, continuation);
            this.$contactId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07732 c07732 = new C07732(this.$contactId, continuation);
            c07732.L$0 = obj;
            return c07732;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends WsChatMessage>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<WsChatMessage>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L75
            L16:
                r9 = move-exception
                goto L72
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L20:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L60
            L28:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L4e
            L30:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = r8.$contactId     // Catch: java.lang.Exception -> L16
                r8.L$0 = r9     // Catch: java.lang.Exception -> L16
                r8.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.messageList(r6, r8)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L4b
                return r0
            L4b:
                r7 = r1
                r1 = r9
                r9 = r7
            L4e:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r1     // Catch: java.lang.Exception -> L16
                r8.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r9, r4, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L60
                return r0
            L60:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r5     // Catch: java.lang.Exception -> L16
                r8.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r9, r3, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L75
                return r0
            L72:
                r9.printStackTrace()
            L75:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07732.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<WsChatMessage>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07732) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/cs/WsChatMessage;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07743 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends WsChatMessage>>>, Continuation<? super Unit>, Object> {
        int label;

        public C07743(Continuation<? super C07743> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07743(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends WsChatMessage>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<WsChatMessage>>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<WsChatMessage>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07743) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/cs/WsChatMessage;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$getChatList$4", f = "FriendsRepository.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07754 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends WsChatMessage>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07754(Continuation<? super C07754> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends WsChatMessage>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<WsChatMessage>>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<WsChatMessage>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07754 c07754 = new C07754(continuation);
            c07754.L$0 = flowCollector;
            return c07754.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2", f = "FriendsRepository.kt", i = {0, 1}, l = {34, 35, 37}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07762 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendEmail;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$1", f = "FriendsRepository.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$2", f = "FriendsRepository.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01802 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01802(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01802> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01802 c01802 = new C01802(this.$$this$flow, continuation);
                c01802.I$0 = i;
                return c01802.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07762(String str, Continuation<? super C07762> continuation) {
            super(2, continuation);
            this.$friendEmail = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07762 c07762 = new C07762(this.$friendEmail, continuation);
            c07762.L$0 = obj;
            return c07762;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L83
            L16:
                r10 = move-exception
                goto L80
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6e
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5c
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                java.lang.String r7 = r9.$friendEmail     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.inviteFriend(r6, r7, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L59
                return r0
            L59:
                r8 = r1
                r1 = r10
                r10 = r8
            L5c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6e
                return r0
            L6e:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L83
                return r0
            L80:
                r10.printStackTrace()
            L83:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07762.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07762) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07773 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C07773(Continuation<? super C07773> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07773(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07773) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteFriend$4", f = "FriendsRepository.kt", i = {}, l = {VendorConstants.Operation.SET_LOW_LATENCY_LEVEL}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07784 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07784(Continuation<? super C07784> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07784 c07784 = new C07784(continuation);
            c07784.L$0 = flowCollector;
            return c07784.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2", f = "FriendsRepository.kt", i = {0, 1}, l = {274, 275, 277}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07792 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends InviteUserModel>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$1", f = "FriendsRepository.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends InviteUserModel>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<InviteUserModel>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends InviteUserModel> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<InviteUserModel>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<InviteUserModel>>> flowCollector = this.$$this$flow;
                    NetState<List<InviteUserModel>> netState = new NetState<>(false, list, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<InviteUserModel> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$2", f = "FriendsRepository.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01812 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<InviteUserModel>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01812(FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, Continuation<? super C01812> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<List<InviteUserModel>>> flowCollector = this.$$this$flow;
                    NetState<List<InviteUserModel>> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01812 c01812 = new C01812(this.$$this$flow, continuation);
                c01812.I$0 = i;
                return c01812.invokeSuspend(Unit.a);
            }
        }

        public C07792(Continuation<? super C07792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07792 c07792 = new C07792(continuation);
            c07792.L$0 = obj;
            return c07792;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends InviteUserModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<InviteUserModel>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L81
            L16:
                r10 = move-exception
                goto L7e
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6c
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5a
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.inviteMyList(r6, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L57
                return r0
            L57:
                r8 = r1
                r1 = r10
                r10 = r8
            L5a:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6c
                return r0
            L6c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L81
                return r0
            L7e:
                r10.printStackTrace()
            L81:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07792.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07792) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07803 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends InviteUserModel>>>, Continuation<? super Unit>, Object> {
        int label;

        public C07803(Continuation<? super C07803> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07803(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends InviteUserModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<InviteUserModel>>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07803) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$inviteMyList$4", f = "FriendsRepository.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07814 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends InviteUserModel>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07814(Continuation<? super C07814> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends InviteUserModel>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<InviteUserModel>>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07814 c07814 = new C07814(continuation);
            c07814.L$0 = flowCollector;
            return c07814.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2", f = "FriendsRepository.kt", i = {0, 1}, l = {GattError.GATT_ALREADY_OPEN, GattError.GATT_CANCEL, 148}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07822 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        final /* synthetic */ String $timeStamp;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$1", f = "FriendsRepository.kt", i = {}, l = {GattError.GATT_CONNECTION_TIMEOUT}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$2", f = "FriendsRepository.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01822 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01822(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01822> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01822 c01822 = new C01822(this.$$this$flow, continuation);
                c01822.I$0 = i;
                return c01822.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07822(String str, String str2, Continuation<? super C07822> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.$timeStamp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07822 c07822 = new C07822(this.$friendId, this.$timeStamp, continuation);
            c07822.L$0 = obj;
            return c07822;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0082 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L31
                if (r1 == r4) goto L29
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L86
            L17:
                r11 = move-exception
                goto L83
            L19:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L21:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L71
            L29:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L5f
            L31:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L17
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L17
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L17
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L17
                java.lang.String r7 = r10.$friendId     // Catch: java.lang.Exception -> L17
                java.lang.String r8 = r10.$timeStamp     // Catch: java.lang.Exception -> L17
                r10.L$0 = r11     // Catch: java.lang.Exception -> L17
                r10.label = r4     // Catch: java.lang.Exception -> L17
                java.lang.Object r1 = r1.likeFriend(r6, r7, r8, r10)     // Catch: java.lang.Exception -> L17
                if (r1 != r0) goto L5c
                return r0
            L5c:
                r9 = r1
                r1 = r11
                r11 = r9
            L5f:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$1     // Catch: java.lang.Exception -> L17
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r1     // Catch: java.lang.Exception -> L17
                r10.label = r3     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r11, r4, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto L71
                return r0
            L71:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$2$2     // Catch: java.lang.Exception -> L17
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r5     // Catch: java.lang.Exception -> L17
                r10.label = r2     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r11, r3, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto L86
                return r0
            L83:
                r11.printStackTrace()
            L86:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07822.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07822) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07833 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C07833(Continuation<? super C07833> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07833(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07833) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeFriend$4", f = "FriendsRepository.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07844 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07844(Continuation<? super C07844> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07844 c07844 = new C07844(continuation);
            c07844.L$0 = flowCollector;
            return c07844.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2", f = "FriendsRepository.kt", i = {0, 1}, l = {90, 91, 93}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07852 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$1", f = "FriendsRepository.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends FriendStepModel>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<FriendStepModel>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends FriendStepModel> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<FriendStepModel>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<FriendStepModel>>> flowCollector = this.$$this$flow;
                    NetState<List<FriendStepModel>> netState = new NetState<>(false, list, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<FriendStepModel> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$2", f = "FriendsRepository.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01832 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<FriendStepModel>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01832(FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, Continuation<? super C01832> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<List<FriendStepModel>>> flowCollector = this.$$this$flow;
                    NetState<List<FriendStepModel>> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01832 c01832 = new C01832(this.$$this$flow, continuation);
                c01832.I$0 = i;
                return c01832.invokeSuspend(Unit.a);
            }
        }

        public C07852(Continuation<? super C07852> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07852 c07852 = new C07852(continuation);
            c07852.L$0 = obj;
            return c07852;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L81
            L16:
                r10 = move-exception
                goto L7e
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6c
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5a
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.likeMeList(r6, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L57
                return r0
            L57:
                r8 = r1
                r1 = r10
                r10 = r8
            L5a:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6c
                return r0
            L6c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L81
                return r0
            L7e:
                r10.printStackTrace()
            L81:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07852.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07852) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07863 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Continuation<? super Unit>, Object> {
        int label;

        public C07863(Continuation<? super C07863> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07863(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07863) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$likeMeList$4", f = "FriendsRepository.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07874 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends FriendStepModel>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07874(Continuation<? super C07874> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends FriendStepModel>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<FriendStepModel>>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<FriendStepModel>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07874 c07874 = new C07874(continuation);
            c07874.L$0 = flowCollector;
            return c07874.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2", f = "FriendsRepository.kt", i = {0, 1}, l = {257, Contract.CMD_SET_VERSION.V1_2, 260}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07882 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends InviteUserModel>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$1", f = "FriendsRepository.kt", i = {}, l = {Contract.CMD_SET_VERSION.V1_3}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends InviteUserModel>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<InviteUserModel>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends InviteUserModel> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<InviteUserModel>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<InviteUserModel>>> flowCollector = this.$$this$flow;
                    NetState<List<InviteUserModel>> netState = new NetState<>(false, list, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<InviteUserModel> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$2", f = "FriendsRepository.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01842 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<InviteUserModel>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01842(FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, Continuation<? super C01842> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<List<InviteUserModel>>> flowCollector = this.$$this$flow;
                    NetState<List<InviteUserModel>> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01842 c01842 = new C01842(this.$$this$flow, continuation);
                c01842.I$0 = i;
                return c01842.invokeSuspend(Unit.a);
            }
        }

        public C07882(Continuation<? super C07882> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07882 c07882 = new C07882(continuation);
            c07882.L$0 = obj;
            return c07882;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends InviteUserModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<InviteUserModel>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L81
            L16:
                r10 = move-exception
                goto L7e
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6c
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5a
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.myInvitationList(r6, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L57
                return r0
            L57:
                r8 = r1
                r1 = r10
                r10 = r8
            L5a:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6c
                return r0
            L6c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L81
                return r0
            L7e:
                r10.printStackTrace()
            L81:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07882.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07882) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07893 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends InviteUserModel>>>, Continuation<? super Unit>, Object> {
        int label;

        public C07893(Continuation<? super C07893> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07893(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends InviteUserModel>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<InviteUserModel>>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07893) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$myInvitationList$4", f = "FriendsRepository.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07904 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends InviteUserModel>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07904(Continuation<? super C07904> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends InviteUserModel>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<InviteUserModel>>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<InviteUserModel>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07904 c07904 = new C07904(continuation);
            c07904.L$0 = flowCollector;
            return c07904.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2", f = "FriendsRepository.kt", i = {0, 1}, l = {52, 55, 57}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07912 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendUid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$1", f = "FriendsRepository.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$2", f = "FriendsRepository.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01852 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01852(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01852> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01852 c01852 = new C01852(this.$$this$flow, continuation);
                c01852.I$0 = i;
                return c01852.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07912(String str, Continuation<? super C07912> continuation) {
            super(2, continuation);
            this.$friendUid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07912 c07912 = new C07912(this.$friendUid, continuation);
            c07912.L$0 = obj;
            return c07912;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L83
            L16:
                r10 = move-exception
                goto L80
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L6e
            L28:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L16
                goto L5c
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L16
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L16
                java.lang.String r7 = r9.$friendUid     // Catch: java.lang.Exception -> L16
                r9.L$0 = r10     // Catch: java.lang.Exception -> L16
                r9.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.reminderOfLover(r6, r7, r9)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L59
                return r0
            L59:
                r8 = r1
                r1 = r10
                r10 = r8
            L5c:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r1     // Catch: java.lang.Exception -> L16
                r9.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L6e
                return r0
            L6e:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r9.L$0 = r5     // Catch: java.lang.Exception -> L16
                r9.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L16
                if (r10 != r0) goto L83
                return r0
            L80:
                r10.printStackTrace()
            L83:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07912.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07912) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07923 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C07923(Continuation<? super C07923> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07923(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07923) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$reminderOfLover$4", f = "FriendsRepository.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07934 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07934(Continuation<? super C07934> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07934 c07934 = new C07934(continuation);
            c07934.L$0 = flowCollector;
            return c07934.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2", f = "FriendsRepository.kt", i = {0, 1}, l = {183, 184, 186}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C07942 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        final /* synthetic */ String $timeStamp;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$1", f = "FriendsRepository.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$2", f = "FriendsRepository.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01862 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01862(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01862> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01862 c01862 = new C01862(this.$$this$flow, continuation);
                c01862.I$0 = i;
                return c01862.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07942(String str, String str2, Continuation<? super C07942> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.$timeStamp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07942 c07942 = new C07942(this.$friendId, this.$timeStamp, continuation);
            c07942.L$0 = obj;
            return c07942;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0082 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L31
                if (r1 == r4) goto L29
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L86
            L17:
                r11 = move-exception
                goto L83
            L19:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L21:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L71
            L29:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L5f
            L31:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L17
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig$Companion r6 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r6 = r6.getInstance()     // Catch: java.lang.Exception -> L17
                long r6 = r6.getUid()     // Catch: java.lang.Exception -> L17
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L17
                java.lang.String r7 = r10.$friendId     // Catch: java.lang.Exception -> L17
                java.lang.String r8 = r10.$timeStamp     // Catch: java.lang.Exception -> L17
                r10.L$0 = r11     // Catch: java.lang.Exception -> L17
                r10.label = r4     // Catch: java.lang.Exception -> L17
                java.lang.Object r1 = r1.unlikeFriend(r6, r7, r8, r10)     // Catch: java.lang.Exception -> L17
                if (r1 != r0) goto L5c
                return r0
            L5c:
                r9 = r1
                r1 = r11
                r11 = r9
            L5f:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$1     // Catch: java.lang.Exception -> L17
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r1     // Catch: java.lang.Exception -> L17
                r10.label = r3     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r11, r4, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto L71
                return r0
            L71:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$2$2     // Catch: java.lang.Exception -> L17
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r5     // Catch: java.lang.Exception -> L17
                r10.label = r2     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r11, r3, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto L86
                return r0
            L83:
                r11.printStackTrace()
            L86:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07942.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07942) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07953 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C07953(Continuation<? super C07953> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07953(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07953) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$unlikeFriend$4", f = "FriendsRepository.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07964 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07964(Continuation<? super C07964> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07964 c07964 = new C07964(continuation);
            c07964.L$0 = flowCollector;
            return c07964.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2", f = "FriendsRepository.kt", i = {0, 1}, l = {313, 317, 319}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nFriendsRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsRepository.kt\ncom/qcwireless/smart/ui/friends/vm/FriendsRepository$upPushCid$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
    public static final class C07972 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cid;
        final /* synthetic */ int $enable;
        final /* synthetic */ String $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$2", f = "FriendsRepository.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01872 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01872(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01872> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                C01872 c01872 = new C01872(this.$$this$flow, continuation);
                c01872.L$0 = str;
                return c01872.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$3", f = "FriendsRepository.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass3(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$$this$flow, continuation);
                anonymousClass3.I$0 = i;
                return anonymousClass3.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07972(String str, String str2, int i, Continuation<? super C07972> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$cid = str2;
            this.$enable = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07972 c07972 = new C07972(this.$uid, this.$cid, this.$enable, continuation);
            c07972.L$0 = obj;
            return c07972;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x009a A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r16) throws java.lang.Throwable {
            /*
                r15 = this;
                r10 = r15
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r11 = 3
                r12 = 2
                r2 = 1
                r13 = 0
                if (r1 == 0) goto L39
                if (r1 == r2) goto L2e
                if (r1 == r12) goto L23
                if (r1 != r11) goto L1b
                kotlin.ResultKt.throwOnFailure(r16)     // Catch: java.lang.Exception -> L18
                goto L9e
            L18:
                r0 = move-exception
                goto L9b
            L1b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L23:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r16)     // Catch: java.lang.Exception -> L18
                r14 = r1
                r1 = r16
                goto L89
            L2e:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r16)     // Catch: java.lang.Exception -> L18
                r14 = r1
                r1 = r16
                goto L77
            L39:
                kotlin.ResultKt.throwOnFailure(r16)
                java.lang.Object r1 = r10.L$0
                r14 = r1
                kotlinx.coroutines.flow.FlowCollector r14 = (kotlinx.coroutines.flow.FlowCollector) r14
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L18
                r3 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r3, r2, r13)     // Catch: java.lang.Exception -> L18
                java.lang.String r3 = r10.$uid     // Catch: java.lang.Exception -> L18
                int r4 = r3.length()     // Catch: java.lang.Exception -> L18
                if (r4 != 0) goto L5e
                com.qcwireless.smart.base.pref.UserConfig$Companion r3 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L18
                com.qcwireless.smart.base.pref.UserConfig r3 = r3.getInstance()     // Catch: java.lang.Exception -> L18
                long r3 = r3.getUid()     // Catch: java.lang.Exception -> L18
                java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L18
            L5e:
                java.lang.String r4 = r10.$cid     // Catch: java.lang.Exception -> L18
                int r6 = r10.$enable     // Catch: java.lang.Exception -> L18
                r10.L$0 = r14     // Catch: java.lang.Exception -> L18
                r10.label = r2     // Catch: java.lang.Exception -> L18
                r5 = 0
                r7 = 0
                r8 = 12
                r9 = 0
                r2 = r3
                r3 = r4
                r4 = r5
                r5 = r7
                r7 = r15
                java.lang.Object r1 = com.qcwireless.smart.ui.base.api.QcService.DefaultImpls.upPushCid$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L18
                if (r1 != r0) goto L77
                return r0
            L77:
                com.qcwireless.smart.ui.base.api.QcResponse r1 = (com.qcwireless.smart.ui.base.api.QcResponse) r1     // Catch: java.lang.Exception -> L18
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$2 r2 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$2     // Catch: java.lang.Exception -> L18
                r2.<init>(r14, r13)     // Catch: java.lang.Exception -> L18
                r10.L$0 = r14     // Catch: java.lang.Exception -> L18
                r10.label = r12     // Catch: java.lang.Exception -> L18
                java.lang.Object r1 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r1, r2, r15)     // Catch: java.lang.Exception -> L18
                if (r1 != r0) goto L89
                return r0
            L89:
                com.qcwireless.smart.ui.base.api.QcResponse r1 = (com.qcwireless.smart.ui.base.api.QcResponse) r1     // Catch: java.lang.Exception -> L18
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$3 r2 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$2$3     // Catch: java.lang.Exception -> L18
                r2.<init>(r14, r13)     // Catch: java.lang.Exception -> L18
                r10.L$0 = r13     // Catch: java.lang.Exception -> L18
                r10.label = r11     // Catch: java.lang.Exception -> L18
                java.lang.Object r1 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r1, r2, r15)     // Catch: java.lang.Exception -> L18
                if (r1 != r0) goto L9e
                return r0
            L9b:
                r0.printStackTrace()
            L9e:
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C07972.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07972) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07983 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C07983(Continuation<? super C07983> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07983(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07983) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$upPushCid$4", f = "FriendsRepository.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07994 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07994(Continuation<? super C07994> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C07994 c07994 = new C07994(continuation);
            c07994.L$0 = flowCollector;
            return c07994.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2", f = "FriendsRepository.kt", i = {0, 1}, l = {74, 75, 77}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C08002 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $file;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$1", f = "FriendsRepository.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 12, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$2", f = "FriendsRepository.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01882 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01882(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01882> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, true, 3, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01882 c01882 = new C01882(this.$$this$flow, continuation);
                c01882.I$0 = i;
                return c01882.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08002(File file, Continuation<? super C08002> continuation) {
            super(2, continuation);
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08002 c08002 = new C08002(this.$file, continuation);
            c08002.L$0 = obj;
            return c08002;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0095 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L2f
                if (r1 == r5) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r11)
                goto L96
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1f:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)
                goto L84
            L27:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)
                goto L72
            L2f:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                okhttp3.RequestBody$Companion r1 = okhttp3.RequestBody.INSTANCE
                java.io.File r6 = r10.$file
                okhttp3.MediaType$Companion r7 = okhttp3.MediaType.INSTANCE
                java.lang.String r8 = "multipart/form-data"
                okhttp3.MediaType r7 = r7.parse(r8)
                okhttp3.RequestBody r1 = r1.create(r6, r7)
                okhttp3.MultipartBody$Part$Companion r6 = okhttp3.MultipartBody.Part.INSTANCE
                java.io.File r7 = r10.$file
                java.lang.String r7 = r7.getName()
                java.lang.String r8 = "file"
                okhttp3.MultipartBody$Part r1 = r6.createFormData(r8, r7, r1)
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r6 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b
                com.qcwireless.smart.ui.base.api.QcService r6 = r6.service(r5)
                com.qcwireless.smart.base.pref.UserConfig$Companion r7 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                com.qcwireless.smart.base.pref.UserConfig r7 = r7.getInstance()
                long r7 = r7.getUid()
                r10.L$0 = r11
                r10.label = r5
                java.lang.Object r1 = r6.uploadBgImage(r7, r1, r10)
                if (r1 != r0) goto L6f
                return r0
            L6f:
                r9 = r1
                r1 = r11
                r11 = r9
            L72:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$1 r5 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$1
                r5.<init>(r1, r4)
                r10.L$0 = r1
                r10.label = r3
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r11, r5, r10)
                if (r11 != r0) goto L84
                return r0
            L84:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$2$2
                r3.<init>(r1, r4)
                r10.L$0 = r4
                r10.label = r2
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r11, r3, r10)
                if (r11 != r0) goto L96
                return r0
            L96:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C08002.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C08002) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$3", f = "FriendsRepository.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08013 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C08013(Continuation<? super C08013> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08013 c08013 = new C08013(continuation);
            c08013.L$0 = obj;
            return c08013;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(true, null, -10002, false, 10, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C08013) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadBgImage$4", f = "FriendsRepository.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08024 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C08024(Continuation<? super C08024> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                ((Throwable) this.L$1).printStackTrace();
                NetState netState = new NetState(false, null, -11111, true, 3, null);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C08024 c08024 = new C08024(continuation);
            c08024.L$0 = flowCollector;
            c08024.L$1 = th;
            return c08024.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2", f = "FriendsRepository.kt", i = {0, 1}, l = {240, 241, 243}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C08032 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<UploadDataModel> $data;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$1", f = "FriendsRepository.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$2", f = "FriendsRepository.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01892 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01892(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C01892> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01892 c01892 = new C01892(this.$$this$flow, continuation);
                c01892.I$0 = i;
                return c01892.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08032(List<UploadDataModel> list, Continuation<? super C08032> continuation) {
            super(2, continuation);
            this.$data = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C08032 c08032 = new C08032(this.$data, continuation);
            c08032.L$0 = obj;
            return c08032;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0081 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L31
                if (r1 == r4) goto L29
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L17
                goto L85
            L17:
                r12 = move-exception
                goto L82
            L19:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L21:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L17
                goto L70
            L29:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L17
                goto L5e
            L31:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L17
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.model.UploadDataReq r6 = new com.qcwireless.smart.ui.friends.model.UploadDataReq     // Catch: java.lang.Exception -> L17
                java.util.List<com.qcwireless.smart.ui.friends.model.UploadDataModel> r7 = r11.$data     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig$Companion r8 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r8 = r8.getInstance()     // Catch: java.lang.Exception -> L17
                long r8 = r8.getUid()     // Catch: java.lang.Exception -> L17
                r6.<init>(r7, r8)     // Catch: java.lang.Exception -> L17
                r11.L$0 = r12     // Catch: java.lang.Exception -> L17
                r11.label = r4     // Catch: java.lang.Exception -> L17
                java.lang.Object r1 = r1.uploadHealthData(r6, r11)     // Catch: java.lang.Exception -> L17
                if (r1 != r0) goto L5b
                return r0
            L5b:
                r10 = r1
                r1 = r12
                r12 = r10
            L5e:
                com.qcwireless.smart.ui.base.api.QcResponse r12 = (com.qcwireless.smart.ui.base.api.QcResponse) r12     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$1 r4 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$1     // Catch: java.lang.Exception -> L17
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r11.L$0 = r1     // Catch: java.lang.Exception -> L17
                r11.label = r3     // Catch: java.lang.Exception -> L17
                java.lang.Object r12 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r12, r4, r11)     // Catch: java.lang.Exception -> L17
                if (r12 != r0) goto L70
                return r0
            L70:
                com.qcwireless.smart.ui.base.api.QcResponse r12 = (com.qcwireless.smart.ui.base.api.QcResponse) r12     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$2 r3 = new com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$2$2     // Catch: java.lang.Exception -> L17
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r11.L$0 = r5     // Catch: java.lang.Exception -> L17
                r11.label = r2     // Catch: java.lang.Exception -> L17
                java.lang.Object r12 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r12, r3, r11)     // Catch: java.lang.Exception -> L17
                if (r12 != r0) goto L85
                return r0
            L82:
                r12.printStackTrace()
            L85:
                kotlin.Unit r12 = kotlin.Unit.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.FriendsRepository.C08032.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C08032) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$3", f = "FriendsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08043 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C08043(Continuation<? super C08043> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08043(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C08043) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.FriendsRepository$uploadHealthData$4", f = "FriendsRepository.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08054 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C08054(Continuation<? super C08054> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, false, 11, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C08054 c08054 = new C08054(continuation);
            c08054.L$0 = flowCollector;
            return c08054.invokeSuspend(Unit.a);
        }
    }

    public static /* synthetic */ Object upPushCid$default(FriendsRepository friendsRepository, String str, int i, String str2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return friendsRepository.upPushCid(str, i, str2, continuation);
    }

    @Nullable
    public final Object agreementOrRefuse(@NotNull String str, boolean z, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(str, z, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null));
    }

    @Nullable
    public final Object deleteFriend(@NotNull String str, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07582(str, null)), new C07593(null)), Dispatchers.getIO()), new C07604(null));
    }

    @Nullable
    public final Object deleteLover(@NotNull String str, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07612(str, null)), new C07623(null)), Dispatchers.getIO()), new C07634(null));
    }

    @Nullable
    public final Object familyDataHistory(@NotNull String str, @NotNull Continuation<? super Flow<NetState<List<FriendStepModel>>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07642(str, null)), new C07653(null)), Dispatchers.getIO()), new C07664(null));
    }

    @Nullable
    public final Object familyDataList(@NotNull Continuation<? super Flow<NetState<List<FriendStepModel>>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07672(null)), new C07683(null)), Dispatchers.getIO()), new C07694(null));
    }

    @Nullable
    public final Object familyUserInfo(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Flow<NetState<FriendUserModel>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07702(str, str2, null)), new C07713(null)), Dispatchers.getIO()), new C07724(null));
    }

    @Nullable
    public final Object getChatList(@NotNull String str, @NotNull Continuation<? super Flow<NetState<List<WsChatMessage>>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07732(str, null)), new C07743(null)), Dispatchers.getIO()), new C07754(null));
    }

    @Nullable
    public final Object inviteFriend(@NotNull String str, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07762(str, null)), new C07773(null)), Dispatchers.getIO()), new C07784(null));
    }

    @Nullable
    public final Object inviteMyList(@NotNull Continuation<? super Flow<NetState<List<InviteUserModel>>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07792(null)), new C07803(null)), Dispatchers.getIO()), new C07814(null));
    }

    @Nullable
    public final Object likeFriend(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07822(str, str2, null)), new C07833(null)), Dispatchers.getIO()), new C07844(null));
    }

    @Nullable
    public final Object likeMeList(@NotNull Continuation<? super Flow<NetState<List<FriendStepModel>>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07852(null)), new C07863(null)), Dispatchers.getIO()), new C07874(null));
    }

    @Nullable
    public final Object myInvitationList(@NotNull Continuation<? super Flow<NetState<List<InviteUserModel>>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07882(null)), new C07893(null)), Dispatchers.getIO()), new C07904(null));
    }

    @Nullable
    public final Object reminderOfLover(@NotNull String str, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07912(str, null)), new C07923(null)), Dispatchers.getIO()), new C07934(null));
    }

    @Nullable
    public final Object unlikeFriend(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07942(str, str2, null)), new C07953(null)), Dispatchers.getIO()), new C07964(null));
    }

    @Nullable
    public final Object upPushCid(@NotNull String str, int i, @NotNull String str2, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C07972(str2, str, i, null)), new C07983(null)), Dispatchers.getIO()), new C07994(null));
    }

    @Nullable
    public final Object uploadBgImage(@NotNull File file, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C08002(file, null)), new C08013(null)), Dispatchers.getIO()), new C08024(null));
    }

    @Nullable
    public final Object uploadHealthData(@NotNull List<UploadDataModel> list, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C08032(list, null)), new C08043(null)), Dispatchers.getIO()), new C08054(null));
    }
}
