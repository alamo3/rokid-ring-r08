package com.qcwireless.smart.ui.friends.vm;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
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
import com.qcwireless.smart.ui.friends.model.InviteUserModel;
import com.qcwireless.smart.ui.friends.model.LoveLevelModel;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.friends.model.MemorialModel;
import com.qcwireless.smart.ui.friends.util.FriendUtilKt;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import com.realsil.sdk.bbpro.internal.BaseConnectionManager;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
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
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u000209J\u0016\u0010X\u001a\u00020V2\u0006\u0010Y\u001a\u00020\u001c2\u0006\u0010Z\u001a\u00020\rJ\u000e\u0010[\u001a\u00020V2\u0006\u0010\\\u001a\u00020\u001cJ\u000e\u0010]\u001a\u00020V2\u0006\u0010\\\u001a\u00020\u001cJ\u000e\u0010^\u001a\u00020V2\u0006\u0010_\u001a\u00020\u001cJ\u000e\u0010`\u001a\u00020V2\u0006\u0010a\u001a\u00020\u001cJ\u0006\u0010b\u001a\u00020VJ\u0006\u0010c\u001a\u00020VJ\u0010\u0010c\u001a\u00020V2\b\u0010d\u001a\u0004\u0018\u000104J\u000e\u0010e\u001a\u00020V2\u0006\u0010f\u001a\u00020\u001cJ\u0006\u0010g\u001a\u00020VJ\u0006\u0010h\u001a\u00020VJ\u000e\u0010i\u001a\u00020V2\u0006\u0010a\u001a\u00020\u001cJ\u0010\u0010j\u001a\u00020V2\b\u0010a\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010k\u001a\u00020V2\u0006\u0010l\u001a\u00020\u001cJ\u0006\u0010m\u001a\u00020VJ\u000e\u0010n\u001a\u00020V2\u0006\u0010o\u001a\u00020\u001cJ\u0016\u0010p\u001a\u00020V2\u0006\u0010o\u001a\u00020q2\u0006\u0010r\u001a\u00020\tJ\u0016\u0010s\u001a\u00020V2\u0006\u0010a\u001a\u00020\u001c2\u0006\u0010t\u001a\u00020\u001cR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00130\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000fR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000fR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000fR\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u000fR\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000fR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u000fR\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u00130\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0>8F¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0>8F¢\u0006\u0006\u001a\u0004\bB\u0010@R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u000fR\u001d\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0F¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u000fR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\b¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u000fR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u0013¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001c0SX\u0082.¢\u0006\u0004\n\u0002\u0010T¨\u0006u"}, d2 = {"Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "repository", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "loverRepository", "Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "(Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;)V", "_tagState", "Landroidx/lifecycle/MutableLiveData;", "", "_uiState", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "addMemorialLD", "", "getAddMemorialLD", "()Landroidx/lifecycle/MutableLiveData;", "agreeLD", "getAgreeLD", "dataHistoryLD", "", "getDataHistoryLD", "deleteFriendLD", "getDeleteFriendLD", "deleteLoverLD", "getDeleteLoverLD", "deleteMemorialLD", "getDeleteMemorialLD", "failLD", "", "getFailLD", "hasLoverLD", "getHasLoverLD", "healthDataLD", "inviteList", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "inviteListLD", "getInviteListLD", "inviteSuccessLD", "getInviteSuccessLD", "likeFriendLD", "getLikeFriendLD", "likeMeListLD", "getLikeMeListLD", "loveStartTime", "", "getLoveStartTime", "()J", "setLoveStartTime", "(J)V", "getLoverRepository", "()Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "loverSpaceLD", "Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "getLoverSpaceLD", "loverTodayLD", "getLoverTodayLD", "memorialListLD", "Lcom/qcwireless/smart/ui/friends/model/MemorialModel;", "getMemorialListLD", "getRepository", "()Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "tagState", "Landroidx/lifecycle/LiveData;", "getTagState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiState", "unLikeFriendLD", "getUnLikeFriendLD", "uploadDataModelMap", "", "getUploadDataModelMap", "()Ljava/util/Map;", "userEmptyLD", "getUserEmptyLD", "userLD", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getUserLD", "weekTagList", "Lcom/qcwireless/smart/ui/home/step/bean/WeekDayTag;", "getWeekTagList", "()Ljava/util/List;", "weeks", "", "[Ljava/lang/String;", "addOrUpdateLoverEvent", "", "req", "agreementOrRefuse", "friendUid", "agree", "deleteFriend", "uid", "deleteLover", "deleteMemorialDayEvent", "eventId", "familyDataHistory", "friendId", "getLocalUserInfo", "getLoverSpaceInfo", "loverSpaceData", "inviteFriend", Scopes.EMAIL, "inviteMyList", "likeMeList", "loadLoverTodayData", "loverDataHistory", "loverEventList", "uniqueId", "myInvitationList", "queryStepDetailByDate", "date", "queryTagData", "Lcom/oudmon/qc_utils/date/DateUtil;", "click", "unlikeFriend", "timeStamp", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoverSpaceVM extends BaseViewModel {

    @NotNull
    private final MutableLiveData<Integer> _tagState;

    @NotNull
    private final MutableLiveData<FriendStepModel> _uiState;

    @NotNull
    private final MutableLiveData<Boolean> addMemorialLD;

    @NotNull
    private final MutableLiveData<Boolean> agreeLD;

    @NotNull
    private final MutableLiveData<List<FriendStepModel>> dataHistoryLD;

    @NotNull
    private final MutableLiveData<Integer> deleteFriendLD;

    @NotNull
    private final MutableLiveData<Integer> deleteLoverLD;

    @NotNull
    private final MutableLiveData<Boolean> deleteMemorialLD;

    @NotNull
    private final MutableLiveData<String> failLD;

    @NotNull
    private final MutableLiveData<Boolean> hasLoverLD;

    @NotNull
    private final MutableLiveData<FriendStepModel> healthDataLD;

    @NotNull
    private final List<InviteUserModel> inviteList;

    @NotNull
    private final MutableLiveData<List<InviteUserModel>> inviteListLD;

    @NotNull
    private final MutableLiveData<Boolean> inviteSuccessLD;

    @NotNull
    private final MutableLiveData<Boolean> likeFriendLD;

    @NotNull
    private final MutableLiveData<List<FriendStepModel>> likeMeListLD;
    private long loveStartTime;

    @NotNull
    private final LoverRepository loverRepository;

    @NotNull
    private final MutableLiveData<LoverSpaceModel> loverSpaceLD;

    @NotNull
    private final MutableLiveData<FriendStepModel> loverTodayLD;

    @NotNull
    private final MutableLiveData<List<MemorialModel>> memorialListLD;

    @NotNull
    private final FriendsRepository repository;

    @NotNull
    private final MutableLiveData<Boolean> unLikeFriendLD;

    @NotNull
    private final Map<String, FriendStepModel> uploadDataModelMap;

    @NotNull
    private final MutableLiveData<Boolean> userEmptyLD;

    @NotNull
    private final MutableLiveData<UserEntity> userLD;

    @NotNull
    private final List<WeekDayTag> weekTagList;
    private String[] weeks;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$addOrUpdateLoverEvent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$addOrUpdateLoverEvent$1", f = "LoverSpaceVM.kt", i = {}, l = {74, 74}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MemorialModel $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MemorialModel memorialModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$req = memorialModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new AnonymousClass1(this.$req, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverSpaceVM.this.getLoverRepository();
                MemorialModel memorialModel = this.$req;
                this.label = 1;
                obj = loverRepository.addOrUpdateLoverEvent(memorialModel, this);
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.addOrUpdateLoverEvent.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverSpaceVM.getAddMemorialLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        loverSpaceVM.getAddMemorialLD().postValue(Boxing.boxBoolean(false));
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$agreementOrRefuse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$agreementOrRefuse$1", f = "LoverSpaceVM.kt", i = {}, l = {287, 287}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $agree;
        final /* synthetic */ String $friendUid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08541(String str, boolean z, Continuation<? super C08541> continuation) {
            super(2, continuation);
            this.$friendUid = str;
            this.$agree = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08541(this.$friendUid, this.$agree, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.agreementOrRefuse.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0 && netState.isSuccess() != null) {
                        loverSpaceVM.getAgreeLD().postValue(Boxing.boxBoolean(true));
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
            return ((C08541) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$deleteFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$deleteFriend$1", f = "LoverSpaceVM.kt", i = {}, l = {201, 201}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08551(String str, Continuation<? super C08551> continuation) {
            super(2, continuation);
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08551(this.$uid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
                String str = this.$uid;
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.deleteFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    loverSpaceVM.getDeleteFriendLD().postValue(Boxing.boxInt(netState.getRetCode()));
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
            return ((C08551) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$deleteLover$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$deleteLover$1", f = "LoverSpaceVM.kt", i = {}, l = {209, 209}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08561(String str, Continuation<? super C08561> continuation) {
            super(2, continuation);
            this.$uid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08561(this.$uid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
                String str = this.$uid;
                this.label = 1;
                obj = repository.deleteLover(str, this);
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.deleteLover.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    loverSpaceVM.getDeleteLoverLD().postValue(Boxing.boxInt(netState.getRetCode()));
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
            return ((C08561) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$deleteMemorialDayEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$deleteMemorialDayEvent$1", f = "LoverSpaceVM.kt", i = {}, l = {86, 86}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $eventId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08571(String str, Continuation<? super C08571> continuation) {
            super(2, continuation);
            this.$eventId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08571(this.$eventId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverSpaceVM.this.getLoverRepository();
                String str = this.$eventId;
                this.label = 1;
                obj = loverRepository.deleteMemorialDayEvent(str, this);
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.deleteMemorialDayEvent.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverSpaceVM.getDeleteMemorialLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        loverSpaceVM.getDeleteMemorialLD().postValue(Boxing.boxBoolean(false));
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
            return ((C08571) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$familyDataHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$familyDataHistory$1", f = "LoverSpaceVM.kt", i = {}, l = {233, 233}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08581(String str, Continuation<? super C08581> continuation) {
            super(2, continuation);
            this.$friendId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08581(this.$friendId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.familyDataHistory.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<FriendStepModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<FriendStepModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverSpaceVM.getFailLD().postValue("");
                    } else if (netState.isSuccess() != null) {
                        loverSpaceVM.getDataHistoryLD().postValue(CollectionsKt.toMutableList((Collection) netState.isSuccess()));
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
            return ((C08581) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$getLocalUserInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$getLocalUserInfo$1", f = "LoverSpaceVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08591(Continuation<? super C08591> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08591(continuation);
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
                LoverSpaceVM.this.getUserLD().postValue(userEntityQueryUserByUid);
            } else {
                LoverSpaceVM.this.getUserEmptyLD().postValue(Boxing.boxBoolean(true));
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08591) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$getLoverSpaceInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$getLoverSpaceInfo$2", f = "LoverSpaceVM.kt", i = {}, l = {119, 119}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverSpaceVM.this.getLoverRepository();
                this.label = 1;
                obj = loverRepository.loverSpace(this);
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.getLoverSpaceInfo.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<LoverSpaceModel>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<LoverSpaceModel> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverSpaceVM.getHasLoverLD().postValue(Boxing.boxBoolean(true));
                        if (netState.isSuccess() != null) {
                            loverSpaceVM.setLoveStartTime(netState.isSuccess().getTogetherDate());
                            LoveLevelModel startLoversLevelModel = FriendUtilKt.getStartLoversLevelModel(loverSpaceVM.getLoveStartTime());
                            MutableLiveData<LoverSpaceModel> loverSpaceLD = loverSpaceVM.getLoverSpaceLD();
                            LoverSpaceModel loverSpaceModelIsSuccess = netState.isSuccess();
                            loverSpaceModelIsSuccess.setCertificateNum(startLoversLevelModel.getLevel());
                            loverSpaceLD.postValue(loverSpaceModelIsSuccess);
                            loverSpaceVM.loadLoverTodayData(netState.isSuccess().getUid());
                        }
                    } else if (netState.getRetCode() == 10404) {
                        XLog.tag("LoverSpaceTest").i("hasLoverLD.observe:ServerError_10404");
                        loverSpaceVM.getHasLoverLD().postValue(Boxing.boxBoolean(false));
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$getLoverSpaceInfo$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$getLoverSpaceInfo$3", f = "LoverSpaceVM.kt", i = {}, l = {321, 321}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverSpaceVM.this.getLoverRepository();
                this.label = 1;
                obj = loverRepository.loverSpace(this);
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.getLoverSpaceInfo.3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<LoverSpaceModel>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<LoverSpaceModel> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverSpaceVM.getHasLoverLD().postValue(Boxing.boxBoolean(true));
                        if (netState.isSuccess() != null) {
                            loverSpaceVM.setLoveStartTime(netState.isSuccess().getTogetherDate());
                            LoveLevelModel startLoversLevelModel = FriendUtilKt.getStartLoversLevelModel(loverSpaceVM.getLoveStartTime());
                            MutableLiveData<LoverSpaceModel> loverSpaceLD = loverSpaceVM.getLoverSpaceLD();
                            LoverSpaceModel loverSpaceModelIsSuccess = netState.isSuccess();
                            loverSpaceModelIsSuccess.setCertificateNum(startLoversLevelModel.getLevel());
                            loverSpaceLD.postValue(loverSpaceModelIsSuccess);
                            loverSpaceVM.loadLoverTodayData(netState.isSuccess().getUid());
                        }
                    } else if (netState.getRetCode() == 10404) {
                        loverSpaceVM.getHasLoverLD().postValue(Boxing.boxBoolean(false));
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
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$inviteFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$inviteFriend$1", f = "LoverSpaceVM.kt", i = {}, l = {221, 221}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08601(String str, Continuation<? super C08601> continuation) {
            super(2, continuation);
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08601(this.$email, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.inviteFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverSpaceVM.getInviteSuccessLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        loverSpaceVM.getInviteSuccessLD().postValue(Boxing.boxBoolean(false));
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
            return ((C08601) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$inviteMyList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$inviteMyList$1", f = "LoverSpaceVM.kt", i = {}, l = {304, 304}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08611(Continuation<? super C08611> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08611(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.inviteMyList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<InviteUserModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<InviteUserModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverSpaceVM.getInviteListLD().postValue(loverSpaceVM.inviteList);
                    } else if (netState.isSuccess() != null) {
                        Iterator<T> it = netState.isSuccess().iterator();
                        while (it.hasNext()) {
                            ((InviteUserModel) it.next()).setInviteMe(true);
                        }
                        loverSpaceVM.inviteList.addAll(netState.isSuccess());
                        loverSpaceVM.getInviteListLD().postValue(loverSpaceVM.inviteList);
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
            return ((C08611) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$likeMeList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$likeMeList$1", f = "LoverSpaceVM.kt", i = {}, l = {247, 247}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08621(Continuation<? super C08621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08621(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.likeMeList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<FriendStepModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<FriendStepModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverSpaceVM.getFailLD().postValue("");
                    } else if (netState.isSuccess() != null) {
                        loverSpaceVM.getLikeMeListLD().postValue(CollectionsKt.toMutableList((Collection) netState.isSuccess()));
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
            return ((C08621) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loadLoverTodayData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loadLoverTodayData$1", f = "LoverSpaceVM.kt", i = {}, l = {GattError.GATT_CONGESTED, GattError.GATT_CONGESTED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08631(String str, Continuation<? super C08631> continuation) {
            super(2, continuation);
            this.$friendId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08631(this.$friendId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverSpaceVM.this.getLoverRepository();
                String str = this.$friendId;
                this.label = 1;
                obj = loverRepository.loverDataHistory(str, this);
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.loadLoverTodayData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<FriendStepModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<FriendStepModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverSpaceVM.getFailLD().postValue("");
                    } else if (netState.isSuccess() != null) {
                        List mutableList = CollectionsKt.toMutableList((Collection) netState.isSuccess());
                        if (!mutableList.isEmpty()) {
                            if (mutableList.size() > 1) {
                                CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loadLoverTodayData$1$1$emit$$inlined$sortBy$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        return ComparisonsKt.compareValues(Long.valueOf(-((FriendStepModel) t).getDate()), Long.valueOf(-((FriendStepModel) t2).getDate()));
                                    }
                                });
                            }
                            FriendStepModel friendStepModel = (FriendStepModel) mutableList.get(0);
                            Log.d("FriendTest", "todayStep.heartRate:" + friendStepModel.getHeartRate());
                            loverSpaceVM.getLoverTodayLD().postValue(friendStepModel);
                        }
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
            return ((C08631) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverDataHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverDataHistory$1", f = "LoverSpaceVM.kt", i = {}, l = {378, 378}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        int label;
        final /* synthetic */ LoverSpaceVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08641(String str, LoverSpaceVM loverSpaceVM, Continuation<? super C08641> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.this$0 = loverSpaceVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08641(this.$friendId, this.this$0, continuation);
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
                com.qcwireless.smart.ui.friends.vm.LoverSpaceVM r5 = r4.this$0
                com.qcwireless.smart.ui.friends.vm.LoverRepository r5 = r5.getLoverRepository()
                java.lang.String r1 = r4.$friendId
                r4.label = r3
                java.lang.Object r5 = r5.loverDataHistory(r1, r4)
                if (r5 != r0) goto L36
                return r0
            L36:
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverDataHistory$1$1 r1 = new com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverDataHistory$1$1
                com.qcwireless.smart.ui.friends.vm.LoverSpaceVM r3 = r4.this$0
                r1.<init>()
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto L5b
                return r0
            L48:
                com.qcwireless.smart.ui.friends.vm.LoverSpaceVM r5 = r4.this$0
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.C08641.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08641) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverEventList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverEventList$1", f = "LoverSpaceVM.kt", i = {}, l = {163, 163}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uniqueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08651(String str, Continuation<? super C08651> continuation) {
            super(2, continuation);
            this.$uniqueId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08651(this.$uniqueId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = LoverSpaceVM.this.getLoverRepository();
                String str = this.$uniqueId;
                this.label = 1;
                obj = loverRepository.loverEventList(str, this);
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.loverEventList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<MemorialModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<MemorialModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        if (netState.isSuccess() != null) {
                            List<MemorialModel> listIsSuccess = netState.isSuccess();
                            Intrinsics.checkNotNull(listIsSuccess);
                            List mutableList = CollectionsKt.toMutableList((Collection) listIsSuccess);
                            final Comparator comparator = new Comparator() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverEventList$1$1$emit$$inlined$compareByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return ComparisonsKt.compareValues(Boolean.valueOf(((MemorialModel) t2).getPinToTop()), Boolean.valueOf(((MemorialModel) t).getPinToTop()));
                                }
                            };
                            loverSpaceVM.getMemorialListLD().postValue(CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$loverEventList$1$1$emit$$inlined$thenBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    int iCompare = comparator.compare(t, t2);
                                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((MemorialModel) t).getEventDate()), Long.valueOf(((MemorialModel) t2).getEventDate()));
                                }
                            })));
                        }
                    } else if (netState.getRetCode() == 10404) {
                        loverSpaceVM.getMemorialListLD().postValue(new ArrayList());
                    } else {
                        loverSpaceVM.getFailLD().postValue("");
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
            return ((C08651) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$myInvitationList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$myInvitationList$1", f = "LoverSpaceVM.kt", i = {}, l = {BaseConnectionManager.STATE_DATA_SYNC_FAILED, BaseConnectionManager.STATE_DATA_SYNC_FAILED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08661(Continuation<? super C08661> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08661(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.myInvitationList.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<InviteUserModel>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<List<InviteUserModel>> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() != 0) {
                        loverSpaceVM.inviteMyList();
                    } else if (netState.isSuccess() != null) {
                        Iterator<T> it = netState.isSuccess().iterator();
                        while (it.hasNext()) {
                            ((InviteUserModel) it.next()).setInviteMe(false);
                        }
                        loverSpaceVM.inviteList.addAll(netState.isSuccess());
                        loverSpaceVM.inviteMyList();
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
            return ((C08661) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$unlikeFriend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.vm.LoverSpaceVM$unlikeFriend$1", f = "LoverSpaceVM.kt", i = {}, l = {189, 189}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        final /* synthetic */ String $timeStamp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08691(String str, String str2, Continuation<? super C08691> continuation) {
            super(2, continuation);
            this.$friendId = str;
            this.$timeStamp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LoverSpaceVM.this.new C08691(this.$friendId, this.$timeStamp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FriendsRepository repository = LoverSpaceVM.this.getRepository();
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
            final LoverSpaceVM loverSpaceVM = LoverSpaceVM.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.unlikeFriend.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        loverSpaceVM.getUnLikeFriendLD().postValue(Boxing.boxBoolean(true));
                    } else {
                        loverSpaceVM.getUnLikeFriendLD().postValue(Boxing.boxBoolean(false));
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
            return ((C08691) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public LoverSpaceVM(@NotNull FriendsRepository repository, @NotNull LoverRepository loverRepository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(loverRepository, "loverRepository");
        this.repository = repository;
        this.loverRepository = loverRepository;
        this.inviteListLD = new MutableLiveData<>();
        this.likeMeListLD = new MutableLiveData<>();
        this.dataHistoryLD = new MutableLiveData<>();
        this.memorialListLD = new MutableLiveData<>();
        this.likeFriendLD = new MutableLiveData<>();
        this.unLikeFriendLD = new MutableLiveData<>();
        this.deleteFriendLD = new MutableLiveData<>();
        this.deleteLoverLD = new MutableLiveData<>();
        this.hasLoverLD = new MutableLiveData<>();
        this.addMemorialLD = new MutableLiveData<>();
        this.deleteMemorialLD = new MutableLiveData<>();
        this.loverTodayLD = new MutableLiveData<>();
        this.failLD = new MutableLiveData<>();
        this.loverSpaceLD = new MutableLiveData<>();
        this.userLD = new MutableLiveData<>();
        this.userEmptyLD = new MutableLiveData<>();
        this.agreeLD = new MutableLiveData<>();
        this._uiState = new MutableLiveData<>();
        this.healthDataLD = new MutableLiveData<>();
        this._tagState = new MutableLiveData<>();
        this.weekTagList = new ArrayList();
        this.uploadDataModelMap = new LinkedHashMap();
        this.inviteSuccessLD = new MutableLiveData<>();
        this.inviteList = new ArrayList();
    }

    public final void addOrUpdateLoverEvent(@NotNull MemorialModel req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(req, null), 3, null);
    }

    public final void agreementOrRefuse(@NotNull String friendUid, boolean agree) {
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08541(friendUid, agree, null), 3, null);
    }

    public final void deleteFriend(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08551(uid, null), 3, null);
    }

    public final void deleteLover(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08561(uid, null), 3, null);
    }

    public final void deleteMemorialDayEvent(@NotNull String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08571(eventId, null), 3, null);
    }

    public final void familyDataHistory(@NotNull String friendId) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08581(friendId, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<Boolean> getAddMemorialLD() {
        return this.addMemorialLD;
    }

    @NotNull
    public final MutableLiveData<Boolean> getAgreeLD() {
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
    public final MutableLiveData<Integer> getDeleteLoverLD() {
        return this.deleteLoverLD;
    }

    @NotNull
    public final MutableLiveData<Boolean> getDeleteMemorialLD() {
        return this.deleteMemorialLD;
    }

    @NotNull
    public final MutableLiveData<String> getFailLD() {
        return this.failLD;
    }

    @NotNull
    public final MutableLiveData<Boolean> getHasLoverLD() {
        return this.hasLoverLD;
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

    public final void getLocalUserInfo() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08591(null), 2, null);
    }

    public final long getLoveStartTime() {
        return this.loveStartTime;
    }

    @NotNull
    public final LoverRepository getLoverRepository() {
        return this.loverRepository;
    }

    public final void getLoverSpaceInfo(@Nullable LoverSpaceModel loverSpaceData) {
        if (loverSpaceData == null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass2(null), 2, null);
            return;
        }
        LoveLevelModel startLoversLevelModel = FriendUtilKt.getStartLoversLevelModel(this.loveStartTime);
        MutableLiveData<LoverSpaceModel> mutableLiveData = this.loverSpaceLD;
        loverSpaceData.setCertificateNum(startLoversLevelModel.getLevel());
        mutableLiveData.postValue(loverSpaceData);
        loadLoverTodayData(loverSpaceData.getUid());
    }

    @NotNull
    public final MutableLiveData<LoverSpaceModel> getLoverSpaceLD() {
        return this.loverSpaceLD;
    }

    @NotNull
    public final MutableLiveData<FriendStepModel> getLoverTodayLD() {
        return this.loverTodayLD;
    }

    @NotNull
    public final MutableLiveData<List<MemorialModel>> getMemorialListLD() {
        return this.memorialListLD;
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
    public final MutableLiveData<Boolean> getUserEmptyLD() {
        return this.userEmptyLD;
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08601(email, null), 3, null);
    }

    public final void inviteMyList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08611(null), 3, null);
    }

    public final void likeMeList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08621(null), 3, null);
    }

    public final void loadLoverTodayData(@NotNull String friendId) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08631(friendId, null), 3, null);
    }

    public final void loverDataHistory(@Nullable String friendId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08641(friendId, this, null), 3, null);
    }

    public final void loverEventList(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08651(uniqueId, null), 3, null);
    }

    public final void myInvitationList() {
        this.inviteList.clear();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08661(null), 3, null);
    }

    public final void queryStepDetailByDate(@NotNull final String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<LoverSpaceVM, Unit>() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.queryStepDetailByDate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoverSpaceVM loverSpaceVM) {
                invoke2(loverSpaceVM);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LoverSpaceVM ktxRunOnBgSingle) {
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
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<LoverSpaceVM, Unit>() { // from class: com.qcwireless.smart.ui.friends.vm.LoverSpaceVM.queryTagData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoverSpaceVM loverSpaceVM) {
                invoke2(loverSpaceVM);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LoverSpaceVM ktxRunOnBgSingleAnother) {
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

    public final void setLoveStartTime(long j) {
        this.loveStartTime = j;
    }

    public final void unlikeFriend(@NotNull String friendId, @NotNull String timeStamp) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08691(friendId, timeStamp, null), 3, null);
    }

    public final void getLoverSpaceInfo() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass3(null), 2, null);
    }
}
