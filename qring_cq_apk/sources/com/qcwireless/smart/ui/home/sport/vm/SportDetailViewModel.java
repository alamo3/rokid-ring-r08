package com.qcwireless.smart.ui.home.sport.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.entity.SportPlusDetail;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.home.heart.HeartActivityViewModel;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u001f¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/vm/SportDetailViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "sportPlusRepository", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "userProfileRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;)V", "", "getAge", "()V", "", "type", "", "startTime", "querySportDetail", "(IJ)V", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/base/repository/entity/SportPlusDetail;", "c", "Landroidx/lifecycle/MutableLiveData;", "_ui", "Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$UserAge;", "d", "_age", "Landroidx/lifecycle/LiveData;", "getUi", "()Landroidx/lifecycle/LiveData;", "ui", "age", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SportDetailViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SportPlusRepository sportPlusRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UserProfileRepository userProfileRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _ui;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _age;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.sport.vm.SportDetailViewModel$getAge$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.sport.vm.SportDetailViewModel$getAge$1", f = "SportDetailViewModel.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SportDetailViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Integer> userAge = SportDetailViewModel.this.userProfileRepository.getUserAge();
                final SportDetailViewModel sportDetailViewModel = SportDetailViewModel.this;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.sport.vm.SportDetailViewModel.getAge.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(int i2, @NotNull Continuation<? super Unit> continuation) {
                        sportDetailViewModel._age.postValue(new HeartActivityViewModel.UserAge(i2));
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (userAge.collect(flowCollector, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public SportDetailViewModel(@NotNull SportPlusRepository sportPlusRepository, @NotNull UserProfileRepository userProfileRepository) {
        Intrinsics.checkNotNullParameter(sportPlusRepository, "sportPlusRepository");
        Intrinsics.checkNotNullParameter(userProfileRepository, "userProfileRepository");
        this.sportPlusRepository = sportPlusRepository;
        this.userProfileRepository = userProfileRepository;
        this._ui = new MutableLiveData();
        this._age = new MutableLiveData();
    }

    @NotNull
    public final LiveData<HeartActivityViewModel.UserAge> getAge() {
        return this._age;
    }

    @NotNull
    public final LiveData<SportPlusDetail> getUi() {
        return this._ui;
    }

    public final void querySportDetail(final int type, final long startTime) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<SportDetailViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.vm.SportDetailViewModel.querySportDetail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SportDetailViewModel sportDetailViewModel) {
                invoke2(sportDetailViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SportDetailViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SportPlusDetail sportPlusDetailQueryByTypeAndStartTime = ktxRunOnBgSingle.sportPlusRepository.queryByTypeAndStartTime(type, startTime);
                if (sportPlusDetailQueryByTypeAndStartTime != null) {
                    ktxRunOnBgSingle._ui.postValue(sportPlusDetailQueryByTypeAndStartTime);
                }
            }
        });
    }

    /* JADX INFO: renamed from: getAge, reason: collision with other method in class */
    public final void m66getAge() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }
}
