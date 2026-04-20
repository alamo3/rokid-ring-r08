package com.qcwireless.smart.ui.friends.vm;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.location.BDLocation;
import com.elvishew.xlog.Logger;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.Scopes;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.model.FriendUserModel;
import com.qcwireless.smart.ui.friends.model.InviteUserModel;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\"J\u0016\u0010F\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\"J\u000e\u0010G\u001a\u00020C2\u0006\u0010D\u001a\u00020\u0015J\u000e\u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020\u0015J\"\u0010J\u001a\u00020C2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00152\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u0018J\u0006\u0010M\u001a\u00020CJ\u000e\u0010N\u001a\u00020C2\u0006\u0010O\u001a\u00020\u0015J\u000e\u0010P\u001a\u00020C2\u0006\u0010O\u001a\u00020\u0015J\u0006\u0010Q\u001a\u00020CJ\u0006\u0010R\u001a\u00020CJ\u0016\u0010S\u001a\u00020C2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010T\u001a\u00020\u0015J\u0006\u0010U\u001a\u00020CJ\u0010\u0010V\u001a\u00020C2\b\u0010I\u001a\u0004\u0018\u00010\u0015J\u0006\u0010W\u001a\u00020CJ\u0006\u0010X\u001a\u00020CJ\u000e\u0010Y\u001a\u00020C2\u0006\u0010Z\u001a\u00020\u0015J\u0016\u0010[\u001a\u00020C2\u0006\u0010Z\u001a\u00020\\2\u0006\u0010]\u001a\u00020\tJ\u0016\u0010^\u001a\u00020C2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010T\u001a\u00020\u0015J\u000e\u0010_\u001a\u00020C2\u0006\u0010`\u001a\u00020aR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000eR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000eR\u001d\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0+8F¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\"0\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u000eR\u001d\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b03¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\"0\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u000eR\u0017\u00108\u001a\b\u0012\u0004\u0012\u0002090\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u000eR\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0010¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00150@X\u0082.¢\u0006\u0004\n\u0002\u0010A¨\u0006b"}, d2 = {"Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "repository", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "loverRepository", "Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "(Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;)V", "_tagState", "Landroidx/lifecycle/MutableLiveData;", "", "_uiState", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "agreeLD", "getAgreeLD", "()Landroidx/lifecycle/MutableLiveData;", "dataHistoryLD", "", "getDataHistoryLD", "deleteFriendLD", "getDeleteFriendLD", "failLD", "", "getFailLD", "familyUserInfLD", "Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;", "getFamilyUserInfLD", "healthDataLD", "inviteList", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "inviteListLD", "getInviteListLD", "inviteSuccessLD", "getInviteSuccessLD", "likeFriendLD", "", "getLikeFriendLD", "likeMeListLD", "getLikeMeListLD", "getLoverRepository", "()Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "getRepository", "()Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "tagState", "Landroidx/lifecycle/LiveData;", "getTagState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiState", "unLikeFriendLD", "getUnLikeFriendLD", "uploadDataModelMap", "", "getUploadDataModelMap", "()Ljava/util/Map;", "uploadImgLD", "getUploadImgLD", "userLD", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getUserLD", "weekTagList", "Lcom/qcwireless/smart/ui/home/step/bean/WeekDayTag;", "getWeekTagList", "()Ljava/util/List;", "weeks", "", "[Ljava/lang/String;", "agreementOrRefuse", "", "friendUid", "agree", "agreementOrRefuseLover", "deleteFriend", "familyDataHistory", "friendId", "familyUserInfo", "friendEmail", "friendUserModel", "getLocalUserInfo", "inviteFriend", Scopes.EMAIL, "inviteLover", "inviteMyList", "inviteMyListLover", "likeFriend", "timeStamp", "likeMeList", "loverDataHistory", "myInvitationList", "myInvitationListLover", "queryStepDetailByDate", "date", "queryTagData", "Lcom/oudmon/qc_utils/date/DateUtil;", "click", "unlikeFriend", "uploadBgImage", "file", "Ljava/io/File;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoverInviteVM extends BaseViewModel {

    @NotNull
    private final MutableLiveData<Integer> _tagState;

    @NotNull
    private final MutableLiveData<FriendStepModel> _uiState;

    @NotNull
    private final MutableLiveData<Integer> agreeLD;

    @NotNull
    private final MutableLiveData<List<FriendStepModel>> dataHistoryLD;

    @NotNull
    private final MutableLiveData<Integer> deleteFriendLD;

    @NotNull
    private final MutableLiveData<String> failLD;

    @NotNull
    private final MutableLiveData<FriendUserModel> familyUserInfLD;

    @NotNull
    private final MutableLiveData<FriendStepModel> healthDataLD;

    @NotNull
    private final List<InviteUserModel> inviteList;

    @NotNull
    private final MutableLiveData<List<InviteUserModel>> inviteListLD;

    @NotNull
    private final MutableLiveData<Integer> inviteSuccessLD;

    @NotNull
    private final MutableLiveData<Boolean> likeFriendLD;

    @NotNull
    private final MutableLiveData<List<FriendStepModel>> likeMeListLD;

    @NotNull
    private final LoverRepository loverRepository;

    @NotNull
    private final FriendsRepository repository;

    @NotNull
    private final MutableLiveData<Boolean> unLikeFriendLD;

    @NotNull
    private final Map<String, FriendStepModel> uploadDataModelMap;

    @NotNull
    private final MutableLiveData<Boolean> uploadImgLD;

    @NotNull
    private final MutableLiveData<UserEntity> userLD;

    @NotNull
    private final List<WeekDayTag> weekTagList;
    private String[] weeks;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$agreementOrRefuse$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$agreementOrRefuse$1", f = "LoverInviteVM.kt", i = {}, l = {249, 249}, m = "invokeSuspend", n = {}, s = {})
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
            return LoverInviteVM.this.new AnonymousClass1(this.$friendUid, this.$agree, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                String str = this.$friendUid;
                boolean z = this.$agree;
                this.label = 1;
                obj = repository.agreementOrRefuse(str, z, this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.agreementOrRefuse.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    loverInviteVM.getAgreeLD().postValue(Boxing.boxInt(netState.getRetCode()));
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$agreementOrRefuseLover$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$agreementOrRefuseLover$1", f = "LoverInviteVM.kt", i = {}, l = {260, 260}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $agree;
        final /* synthetic */ String $friendUid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08061(String str, boolean z, Continuation<? super C08061> continuation) {
            super(2, continuation);
            this.$friendUid = str;
            this.$agree = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08061(this.$friendUid, this.$agree, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverInviteVM.this.getLoverRepository();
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.agreementOrRefuseLover.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    loverInviteVM.getAgreeLD().postValue(Boxing.boxInt(netState.getRetCode()));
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
            return ((C08061) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$deleteFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$deleteFriend$1", f = "LoverInviteVM.kt", i = {}, l = {GattError.GATT_BUSY, GattError.GATT_BUSY}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendUid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08071(String str, Continuation<? super C08071> continuation) {
            super(2, continuation);
            this.$friendUid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08071(this.$friendUid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                String str = this.$friendUid;
                this.label = 1;
                obj = repository.deleteFriend(str, this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.deleteFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    loverInviteVM.getDeleteFriendLD().postValue(Boxing.boxInt(netState.getRetCode()));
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
            return ((C08071) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$familyDataHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$familyDataHistory$1", f = "LoverInviteVM.kt", i = {}, l = {170, 170}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08081(String str, Continuation<? super C08081> continuation) {
            super(2, continuation);
            this.$friendId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08081(this.$friendId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                String str = this.$friendId;
                this.label = 1;
                obj = repository.familyDataHistory(str, this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.familyDataHistory.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<FriendStepModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<FriendStepModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverInviteVM.getFailLD().postValue("");
                    } else if (netState.isSuccess() != null) {
                        List<FriendStepModel> mutableList = CollectionsKt.toMutableList((Collection) netState.isSuccess());
                        if (mutableList.size() > 1) {
                            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$familyDataHistory$1$1$emit$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return ComparisonsKt.compareValues(Long.valueOf(-((FriendStepModel) t).getDate()), Long.valueOf(-((FriendStepModel) t2).getDate()));
                                }
                            });
                        }
                        loverInviteVM.getDataHistoryLD().postValue(mutableList);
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
            return ((C08081) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$familyUserInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$familyUserInfo$1", f = "LoverInviteVM.kt", i = {}, l = {97, 97}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendEmail;
        final /* synthetic */ String $friendId;
        final /* synthetic */ FriendUserModel $friendUserModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08091(String str, String str2, FriendUserModel friendUserModel, Continuation<? super C08091> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.$friendEmail = str2;
            this.$friendUserModel = friendUserModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08091(this.$friendId, this.$friendEmail, this.$friendUserModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                String str = this.$friendId;
                String str2 = this.$friendEmail;
                this.label = 1;
                obj = repository.familyUserInfo(str, str2, this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            final FriendUserModel friendUserModel = this.$friendUserModel;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.familyUserInfo.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<FriendUserModel>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<FriendUserModel> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        FriendUserModel friendUserModel2 = friendUserModel;
                        if (friendUserModel2 != null) {
                            loverInviteVM.getFamilyUserInfLD().postValue(friendUserModel2);
                        }
                        loverInviteVM.getFailLD().postValue("");
                    } else if (netState.isSuccess() != null) {
                        MutableLiveData<FriendUserModel> familyUserInfLD = loverInviteVM.getFamilyUserInfLD();
                        FriendUserModel friendUserModelIsSuccess = netState.isSuccess();
                        Intrinsics.checkNotNull(friendUserModelIsSuccess);
                        familyUserInfLD.postValue(friendUserModelIsSuccess);
                    } else {
                        FriendUserModel friendUserModel3 = friendUserModel;
                        if (friendUserModel3 != null) {
                            loverInviteVM.getFamilyUserInfLD().postValue(friendUserModel3);
                        }
                        XLog.tag("bgUrlTest").i("isSuccess==null");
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
            return ((C08091) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$getLocalUserInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$getLocalUserInfo$1", f = "LoverInviteVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08101(Continuation<? super C08101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08101(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserEntity userEntityQueryUserByUid = UserProfileRepository.INSTANCE.getGetInstance().queryUserByUid(UserConfig.INSTANCE.getInstance().getUid());
            if (userEntityQueryUserByUid != null) {
                LoverInviteVM.this.getUserLD().postValue(userEntityQueryUserByUid);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08101) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteFriend$1", f = "LoverInviteVM.kt", i = {}, l = {GattError.GATT_DUP_REG, GattError.GATT_DUP_REG}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08111(String str, Continuation<? super C08111> continuation) {
            super(2, continuation);
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08111(this.$email, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.inviteFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverInviteVM.getInviteSuccessLD().postValue(Boxing.boxInt(0));
                    } else {
                        loverInviteVM.getInviteSuccessLD().postValue(Boxing.boxInt(netState.getRetCode()));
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
            return ((C08111) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteLover$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteLover$1", f = "LoverInviteVM.kt", i = {}, l = {158, 158}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;
        final /* synthetic */ LoverInviteVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08121(String str, LoverInviteVM loverInviteVM, Continuation<? super C08121> continuation) {
            super(2, continuation);
            this.$email = str;
            this.this$0 = loverInviteVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08121(this.$email, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                XLog.tag("FireBase").i("inviteLover:email:" + this.$email);
                Logger.Builder builderTag = XLog.tag("FireBase");
                UserConfig.Companion companion = UserConfig.INSTANCE;
                builderTag.i("inviteLover:uid:" + companion.getInstance().getUid());
                XLog.tag("FireBase").i("inviteLover:pushCid:" + companion.getInstance().getPushCid());
                LoverRepository loverRepository = this.this$0.getLoverRepository();
                String str = this.$email;
                this.label = 1;
                obj = loverRepository.inviteLover(str, this);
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
            final LoverInviteVM loverInviteVM = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.inviteLover.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverInviteVM.getInviteSuccessLD().postValue(Boxing.boxInt(0));
                    } else {
                        loverInviteVM.getInviteSuccessLD().postValue(Boxing.boxInt(netState.getRetCode()));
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
            return ((C08121) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteMyList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteMyList$1", f = "LoverInviteVM.kt", i = {}, l = {271, 271}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08131(Continuation<? super C08131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08131(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                this.label = 1;
                obj = repository.inviteMyList(this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.inviteMyList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<InviteUserModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<InviteUserModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverInviteVM.getInviteListLD().postValue(loverInviteVM.inviteList);
                    } else if (netState.isSuccess() != null) {
                        Iterator<T> it = netState.isSuccess().iterator();
                        while (it.hasNext()) {
                            ((InviteUserModel) it.next()).setInviteMe(true);
                        }
                        loverInviteVM.inviteList.addAll(netState.isSuccess());
                        loverInviteVM.getInviteListLD().postValue(loverInviteVM.inviteList);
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
            return ((C08131) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteMyListLover$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$inviteMyListLover$1", f = "LoverInviteVM.kt", i = {}, l = {292, 292}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08141(Continuation<? super C08141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08141(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverInviteVM.this.getLoverRepository();
                this.label = 1;
                obj = loverRepository.inviteMyListLover(this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.inviteMyListLover.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<InviteUserModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<InviteUserModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverInviteVM.getInviteListLD().postValue(loverInviteVM.inviteList);
                    } else if (netState.isSuccess() != null) {
                        Iterator<T> it = netState.isSuccess().iterator();
                        while (it.hasNext()) {
                            ((InviteUserModel) it.next()).setInviteMe(true);
                        }
                        loverInviteVM.inviteList.addAll(netState.isSuccess());
                        loverInviteVM.getInviteListLD().postValue(loverInviteVM.inviteList);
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
            return ((C08141) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$likeFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$likeFriend$1", f = "LoverInviteVM.kt", i = {}, l = {85, 85}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        final /* synthetic */ String $timeStamp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08151(String str, String str2, Continuation<? super C08151> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.$timeStamp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08151(this.$friendId, this.$timeStamp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                String str = this.$friendId;
                String str2 = this.$timeStamp;
                this.label = 1;
                obj = repository.likeFriend(str, str2, this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.likeFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverInviteVM.getLikeFriendLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        loverInviteVM.getLikeFriendLD().postValue(Boxing.boxBoolean(false));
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
            return ((C08151) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$likeMeList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$likeMeList$1", f = "LoverInviteVM.kt", i = {}, l = {186, 186}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08161(Continuation<? super C08161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08161(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.likeMeList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<FriendStepModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<FriendStepModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverInviteVM.getFailLD().postValue("");
                    } else if (netState.isSuccess() != null) {
                        loverInviteVM.getLikeMeListLD().postValue(CollectionsKt.toMutableList((Collection) netState.isSuccess()));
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
            return ((C08161) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$loverDataHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$loverDataHistory$1", f = "LoverInviteVM.kt", i = {}, l = {342, 342}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        int label;
        final /* synthetic */ LoverInviteVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08171(String str, LoverInviteVM loverInviteVM, Continuation<? super C08171> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.this$0 = loverInviteVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08171(this.$friendId, this.this$0, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[RETURN] */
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
                goto L5b
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L36
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.String r5 = r4.$friendId
                if (r5 == 0) goto L48
                com.qcwireless.smart.ui.friends.vm.LoverInviteVM r5 = r4.this$0
                com.qcwireless.smart.ui.friends.vm.LoverRepository r5 = r5.getLoverRepository()
                java.lang.String r1 = r4.$friendId
                r4.label = r3
                java.lang.Object r5 = r5.loverDataHistory(r1, r4)
                if (r5 != r0) goto L36
                return r0
            L36:
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                com.qcwireless.smart.ui.friends.vm.LoverInviteVM$loverDataHistory$1$1 r1 = new com.qcwireless.smart.ui.friends.vm.LoverInviteVM$loverDataHistory$1$1
                com.qcwireless.smart.ui.friends.vm.LoverInviteVM r3 = r4.this$0
                r1.<init>()
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto L5b
                return r0
            L48:
                com.qcwireless.smart.ui.friends.vm.LoverInviteVM r5 = r4.this$0
                com.oudmon.qc_utils.date.DateUtil r0 = new com.oudmon.qc_utils.date.DateUtil
                r0.<init>()
                java.lang.String r0 = r0.getY_M_D()
                java.lang.String r1 = "getY_M_D(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                r5.queryStepDetailByDate(r0)
            L5b:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.C08171.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08171) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$myInvitationList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$myInvitationList$1", f = "LoverInviteVM.kt", i = {}, l = {AudioEq.SEND_EQ_DATA_LENGTH, AudioEq.SEND_EQ_DATA_LENGTH}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08181(Continuation<? super C08181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08181(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                this.label = 1;
                obj = repository.myInvitationList(this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.myInvitationList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<InviteUserModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<InviteUserModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverInviteVM.inviteMyList();
                    } else if (netState.isSuccess() != null) {
                        Iterator<T> it = netState.isSuccess().iterator();
                        while (it.hasNext()) {
                            ((InviteUserModel) it.next()).setInviteMe(false);
                        }
                        loverInviteVM.inviteList.addAll(netState.isSuccess());
                        loverInviteVM.inviteMyList();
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
            return ((C08181) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$myInvitationListLover$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$myInvitationListLover$1", f = "LoverInviteVM.kt", i = {}, l = {227, 227}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08191(Continuation<? super C08191> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08191(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverInviteVM.this.getLoverRepository();
                this.label = 1;
                obj = loverRepository.myInvitationListLover(this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.myInvitationListLover.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<InviteUserModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<InviteUserModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverInviteVM.inviteMyListLover();
                    } else if (netState.isSuccess() != null) {
                        Iterator<T> it = netState.isSuccess().iterator();
                        while (it.hasNext()) {
                            ((InviteUserModel) it.next()).setInviteMe(false);
                        }
                        loverInviteVM.inviteList.addAll(netState.isSuccess());
                        loverInviteVM.inviteMyListLover();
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
            return ((C08191) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$unlikeFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$unlikeFriend$1", f = "LoverInviteVM.kt", i = {}, l = {120, 120}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        final /* synthetic */ String $timeStamp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08221(String str, String str2, Continuation<? super C08221> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.$timeStamp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08221(this.$friendId, this.$timeStamp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                String str = this.$friendId;
                String str2 = this.$timeStamp;
                this.label = 1;
                obj = repository.unlikeFriend(str, str2, this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.unlikeFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverInviteVM.getUnLikeFriendLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        loverInviteVM.getUnLikeFriendLD().postValue(Boxing.boxBoolean(false));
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
            return ((C08221) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverInviteVM$uploadBgImage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverInviteVM$uploadBgImage$1", f = "LoverInviteVM.kt", i = {}, l = {BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL, BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $file;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08231(File file, Continuation<? super C08231> continuation) {
            super(2, continuation);
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverInviteVM.this.new C08231(this.$file, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverInviteVM.this.getRepository();
                File file = this.$file;
                this.label = 1;
                obj = repository.uploadBgImage(file, this);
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
            final LoverInviteVM loverInviteVM = LoverInviteVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.uploadBgImage.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        XLog.i("图片上传成功：");
                        loverInviteVM.getUploadImgLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        XLog.i("图片上传失败");
                        loverInviteVM.getUploadImgLD().postValue(Boxing.boxBoolean(false));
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
            return ((C08231) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public LoverInviteVM(@NotNull FriendsRepository repository, @NotNull LoverRepository loverRepository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(loverRepository, "loverRepository");
        this.repository = repository;
        this.loverRepository = loverRepository;
        this.inviteListLD = new MutableLiveData<>();
        this.likeMeListLD = new MutableLiveData<>();
        this.dataHistoryLD = new MutableLiveData<>();
        this.likeFriendLD = new MutableLiveData<>();
        this.unLikeFriendLD = new MutableLiveData<>();
        this.deleteFriendLD = new MutableLiveData<>();
        this.userLD = new MutableLiveData<>();
        this.failLD = new MutableLiveData<>();
        this.uploadImgLD = new MutableLiveData<>();
        this.familyUserInfLD = new MutableLiveData<>();
        this.agreeLD = new MutableLiveData<>();
        this.weekTagList = new ArrayList();
        this.uploadDataModelMap = new LinkedHashMap();
        this._uiState = new MutableLiveData<>();
        this.healthDataLD = new MutableLiveData<>();
        this._tagState = new MutableLiveData<>();
        this.inviteSuccessLD = new MutableLiveData<>();
        this.inviteList = new ArrayList();
    }

    public static /* synthetic */ void familyUserInfo$default(LoverInviteVM loverInviteVM, String str, String str2, FriendUserModel friendUserModel, int i, Object obj) {
        if ((i & 4) != 0) {
            friendUserModel = null;
        }
        loverInviteVM.familyUserInfo(str, str2, friendUserModel);
    }

    public final void agreementOrRefuse(@NotNull String friendUid, boolean agree) {
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(friendUid, agree, null), 3, null);
    }

    public final void agreementOrRefuseLover(@NotNull String friendUid, boolean agree) {
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08061(friendUid, agree, null), 3, null);
    }

    public final void deleteFriend(@NotNull String friendUid) {
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08071(friendUid, null), 3, null);
    }

    public final void familyDataHistory(@NotNull String friendId) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08081(friendId, null), 3, null);
    }

    public final void familyUserInfo(@NotNull String friendId, @NotNull String friendEmail, @Nullable FriendUserModel friendUserModel) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        Intrinsics.checkNotNullParameter(friendEmail, "friendEmail");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08091(friendId, friendEmail, friendUserModel, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<Integer> getAgreeLD() {
        return this.agreeLD;
    }

    @NotNull
    public final MutableLiveData<List<FriendStepModel>> getDataHistoryLD() {
        return this.dataHistoryLD;
    }

    @NotNull
    public final MutableLiveData<Integer> getDeleteFriendLD() {
        return this.deleteFriendLD;
    }

    @NotNull
    public final MutableLiveData<String> getFailLD() {
        return this.failLD;
    }

    @NotNull
    public final MutableLiveData<FriendUserModel> getFamilyUserInfLD() {
        return this.familyUserInfLD;
    }

    @NotNull
    public final MutableLiveData<List<InviteUserModel>> getInviteListLD() {
        return this.inviteListLD;
    }

    @NotNull
    public final MutableLiveData<Integer> getInviteSuccessLD() {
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

    public final void getLocalUserInfo() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08101(null), 2, null);
    }

    @NotNull
    public final LoverRepository getLoverRepository() {
        return this.loverRepository;
    }

    @NotNull
    public final FriendsRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final LiveData<Integer> getTagState() {
        return this._tagState;
    }

    @NotNull
    public final LiveData<FriendStepModel> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUnLikeFriendLD() {
        return this.unLikeFriendLD;
    }

    @NotNull
    public final Map<String, FriendStepModel> getUploadDataModelMap() {
        return this.uploadDataModelMap;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUploadImgLD() {
        return this.uploadImgLD;
    }

    @NotNull
    public final MutableLiveData<UserEntity> getUserLD() {
        return this.userLD;
    }

    @NotNull
    public final List<WeekDayTag> getWeekTagList() {
        return this.weekTagList;
    }

    public final void inviteFriend(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08111(email, null), 3, null);
    }

    public final void inviteLover(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08121(email, this, null), 3, null);
    }

    public final void inviteMyList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08131(null), 3, null);
    }

    public final void inviteMyListLover() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08141(null), 3, null);
    }

    public final void likeFriend(@NotNull String friendId, @NotNull String timeStamp) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08151(friendId, timeStamp, null), 3, null);
    }

    public final void likeMeList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08161(null), 3, null);
    }

    public final void loverDataHistory(@Nullable String friendId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08171(friendId, this, null), 3, null);
    }

    public final void myInvitationList() {
        this.inviteList.clear();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08181(null), 3, null);
    }

    public final void myInvitationListLover() {
        this.inviteList.clear();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08191(null), 3, null);
    }

    public final void queryStepDetailByDate(@NotNull final String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<LoverInviteVM, Unit>() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.queryStepDetailByDate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoverInviteVM loverInviteVM) {
                invoke2(loverInviteVM);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LoverInviteVM ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                Log.d("LoveTest", "queryStepDetailByDate" + date);
                Log.d("LoveTest", "queryStepDetailByDate:uploadDataModelMap" + ktxRunOnBgSingle.getUploadDataModelMap().size());
                Log.d("LoveTest", "queryStepDetailByDate:date" + ktxRunOnBgSingle.getUploadDataModelMap().get(date));
                ktxRunOnBgSingle._uiState.postValue(ktxRunOnBgSingle.getUploadDataModelMap().get(date));
            }
        });
    }

    public final void queryTagData(@NotNull final DateUtil date, final int click) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<LoverInviteVM, Unit>() { // from class: com.qcwireless.smart.ui.friends.vm.LoverInviteVM.queryTagData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoverInviteVM loverInviteVM) {
                invoke2(loverInviteVM);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LoverInviteVM ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ktxRunOnBgSingleAnother.weeks = new String[]{GlobalKt.getString(R.string.qc_text_6202), GlobalKt.getString(R.string.qc_text_6203), GlobalKt.getString(R.string.qc_text_6204), GlobalKt.getString(R.string.qc_text_6205), GlobalKt.getString(R.string.qc_text_6206), GlobalKt.getString(R.string.qc_text_6207), GlobalKt.getString(R.string.qc_text_6208)};
                ktxRunOnBgSingleAnother.getWeekTagList().clear();
                DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp());
                int i = 0;
                while (i < 7) {
                    DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(date);
                    dateUtilFirstDayOfWeekRing.addDay(i);
                    WeekDayTag weekDayTag = new WeekDayTag();
                    weekDayTag.setTag(new DateUtil().fetchToDay(dateUtilFirstDayOfWeekRing.getDay()));
                    String[] strArr = ktxRunOnBgSingleAnother.weeks;
                    if (strArr == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("weeks");
                        strArr = null;
                    }
                    weekDayTag.setWeekStr(strArr[i]);
                    weekDayTag.setCheck(i == click);
                    weekDayTag.setDateUtil(new DateUtil(dateUtilFirstDayOfWeekRing.getZeroTime(), true));
                    ktxRunOnBgSingleAnother.getWeekTagList().add(weekDayTag);
                    i++;
                }
                ktxRunOnBgSingleAnother._tagState.postValue(1);
            }
        });
    }

    public final void unlikeFriend(@NotNull String friendId, @NotNull String timeStamp) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08221(friendId, timeStamp, null), 3, null);
    }

    public final void uploadBgImage(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08231(file, null), 2, null);
    }
}
