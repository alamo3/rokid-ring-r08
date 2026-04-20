package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.friends.bean.LoverSpaceViewBean;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.friends.util.FriendUtilKt;
import com.qcwireless.smart.ui.friends.vm.LoverRepository;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastLoverSpaceItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", "itemType", "", "getItemType", "()I", "getDataBean", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/friends/bean/LoverSpaceViewBean;", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastLoverSpaceItem implements MultiItemEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static LoverSpaceModel loverSpace;

    @Nullable
    private static UserEntity userEntity;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastLoverSpaceItem$Companion;", "", "()V", "loverSpace", "Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "getLoverSpace", "()Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "setLoverSpace", "(Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;)V", "userEntity", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getUserEntity", "()Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "setUserEntity", "(Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final LoverSpaceModel getLoverSpace() {
            return LastLoverSpaceItem.loverSpace;
        }

        @Nullable
        public final UserEntity getUserEntity() {
            return LastLoverSpaceItem.userEntity;
        }

        public final void setLoverSpace(@Nullable LoverSpaceModel loverSpaceModel) {
            LastLoverSpaceItem.loverSpace = loverSpaceModel;
        }

        public final void setUserEntity(@Nullable UserEntity userEntity) {
            LastLoverSpaceItem.userEntity = userEntity;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem$getDataBean$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/friends/bean/LoverSpaceViewBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem$getDataBean$1", f = "LastLoverSpaceItem.kt", i = {0, 0}, l = {VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS, VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS}, m = "invokeSuspend", n = {"$this$flow", "bean"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nLastLoverSpaceItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LastLoverSpaceItem.kt\ncom/qcwireless/smart/ui/home/healthy/bean/LastLoverSpaceItem$getDataBean$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LoverSpaceViewBean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final LoverSpaceViewBean loverSpaceViewBean;
            final FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                loverSpaceViewBean = new LoverSpaceViewBean(0, null, null, null, null, 31, null);
                UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
                UserConfig.Companion companion = UserConfig.INSTANCE;
                UserEntity userEntityQueryUserByUid = getInstance.queryUserByUid(companion.getInstance().getUid());
                LastLoverSpaceItem.INSTANCE.setUserEntity(userEntityQueryUserByUid);
                if (userEntityQueryUserByUid != null) {
                    XLog.tag("nickNameTest").i("nickNameTest:" + userEntityQueryUserByUid.getNickName());
                    String nickName = userEntityQueryUserByUid.getNickName();
                    if (nickName.length() == 0) {
                        nickName = StringExtKt.emailPreName(companion.getInstance().getUserEmail());
                    }
                    loverSpaceViewBean.setName(nickName);
                } else {
                    loverSpaceViewBean.setName(StringExtKt.emailPreName(companion.getInstance().getUserEmail()));
                }
                LoverRepository getInstance2 = LoverRepository.INSTANCE.getGetInstance();
                this.L$0 = flowCollector2;
                this.L$1 = loverSpaceViewBean;
                this.label = 1;
                Object objLoverSpace = getInstance2.loverSpace(this);
                if (objLoverSpace == coroutine_suspended) {
                    return coroutine_suspended;
                }
                flowCollector = flowCollector2;
                obj = objLoverSpace;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                loverSpaceViewBean = (LoverSpaceViewBean) this.L$1;
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector3 = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem.getDataBean.1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<LoverSpaceModel>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<LoverSpaceModel> netState, @NotNull Continuation<? super Unit> continuation) {
                    String strEmailPreName;
                    if (netState.getRetCode() != 0 || netState.isSuccess() == null) {
                        LastLoverSpaceItem.INSTANCE.setLoverSpace(null);
                    } else {
                        LoverSpaceModel loverSpaceModelIsSuccess = netState.isSuccess();
                        LastLoverSpaceItem.INSTANCE.setLoverSpace(loverSpaceModelIsSuccess);
                        LoverSpaceViewBean loverSpaceViewBean2 = loverSpaceViewBean;
                        String nick = loverSpaceModelIsSuccess.getNick();
                        if (nick == null || nick.length() == 0) {
                            String email = loverSpaceModelIsSuccess.getEmail();
                            strEmailPreName = (email == null || email.length() == 0) ? "" : StringExtKt.emailPreName(loverSpaceModelIsSuccess.getEmail());
                        } else {
                            strEmailPreName = loverSpaceModelIsSuccess.getNick();
                        }
                        loverSpaceViewBean2.setLoverName(strEmailPreName);
                        long togetherDate = netState.isSuccess().getTogetherDate();
                        loverSpaceViewBean.setLevelModel(FriendUtilKt.getStartLoversLevelModel(togetherDate));
                        loverSpaceViewBean.setDay(FriendUtilKt.getDaysDifference(loverSpaceModelIsSuccess.getTogetherDate()));
                        loverSpaceViewBean.setDate(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(togetherDate, false)));
                    }
                    Object objEmit = flowCollector.emit(loverSpaceViewBean, continuation);
                    return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.a;
                }
            };
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super LoverSpaceViewBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem$getDataBean$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/friends/bean/LoverSpaceViewBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem$getDataBean$2", f = "LastLoverSpaceItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super LoverSpaceViewBean>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super LoverSpaceViewBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem$getDataBean$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/friends/bean/LoverSpaceViewBean;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem$getDataBean$3", f = "LastLoverSpaceItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super LoverSpaceViewBean>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Throwable) this.L$0).printStackTrace();
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super LoverSpaceViewBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    @NotNull
    public final Flow<LoverSpaceViewBean> getDataBean() {
        return FlowKt.flowOn(FlowKt.m1614catch(FlowKt.onStart(FlowKt.flow(new AnonymousClass1(null)), new AnonymousClass2(null)), new AnonymousClass3(null)), Dispatchers.getIO());
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 17;
    }
}
