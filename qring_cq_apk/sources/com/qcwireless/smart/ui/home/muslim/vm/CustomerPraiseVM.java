package com.qcwireless.smart.ui.home.muslim.vm;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimV2Repository;
import com.qcwireless.smart.ui.home.muslim.bean.DayCustomerPraiseModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\r0\u00178\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00178\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001c¨\u0006&"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM;", "Landroidx/lifecycle/ViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "repository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;)V", "", "getByDeviceAddressOrderedByTime", "()V", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;", "element", "insertPraise", "(Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;)V", "", "entities", "", "", "groupByDay", "(Ljava/util/List;)Ljava/util/Map;", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "getRepository", "()Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "Landroidx/lifecycle/MutableLiveData;", "", "b", "Landroidx/lifecycle/MutableLiveData;", "getSaveLd", "()Landroidx/lifecycle/MutableLiveData;", "saveLd", "Lcom/qcwireless/smart/ui/home/muslim/bean/DayCustomerPraiseModel;", "c", "getAllDataLd", "allDataLd", "", "d", "getTotalLD", "totalLD", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomerPraiseVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerPraiseVM.kt\ncom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,76:1\n1485#2:77\n1510#2,3:78\n1513#2,3:88\n381#3,7:81\n*S KotlinDebug\n*F\n+ 1 CustomerPraiseVM.kt\ncom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM\n*L\n69#1:77\n69#1:78,3\n69#1:88,3\n69#1:81,7\n*E\n"})
public final class CustomerPraiseVM extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MuslimV2Repository repository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData saveLd;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData allDataLd;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData totalLD;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM$getByDeviceAddressOrderedByTime$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM$getByDeviceAddressOrderedByTime$1", f = "CustomerPraiseVM.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCustomerPraiseVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerPraiseVM.kt\ncom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM$getByDeviceAddressOrderedByTime$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n216#2:77\n217#2:80\n1863#3,2:78\n*S KotlinDebug\n*F\n+ 1 CustomerPraiseVM.kt\ncom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM$getByDeviceAddressOrderedByTime$1\n*L\n29#1:77\n29#1:80\n32#1:78,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CustomerPraiseVM.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new CustomerPraiseVM$getByDeviceAddressOrderedByTime$1$result$1(CustomerPraiseVM.this, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<CustomerPraiseEntity> list = (List) obj;
            if (list.isEmpty()) {
                CustomerPraiseVM.this.getAllDataLd().postValue(new ArrayList());
            } else {
                Map<String, List<CustomerPraiseEntity>> mapGroupByDay = CustomerPraiseVM.this.groupByDay(list);
                ArrayList arrayList = new ArrayList();
                Ref.IntRef intRef = new Ref.IntRef();
                for (Map.Entry<String, List<CustomerPraiseEntity>> entry : mapGroupByDay.entrySet()) {
                    entry.getKey();
                    List<CustomerPraiseEntity> value = entry.getValue();
                    Iterator<T> it = value.iterator();
                    int praiseCount = 0;
                    while (it.hasNext()) {
                        praiseCount += ((CustomerPraiseEntity) it.next()).getPraiseCount();
                    }
                    intRef.element += praiseCount;
                    CustomerPraiseEntity customerPraiseEntity = (CustomerPraiseEntity) CollectionsKt.getOrNull(value, 0);
                    arrayList.add(new DayCustomerPraiseModel(praiseCount, customerPraiseEntity != null ? customerPraiseEntity.getStartTime() : 0L, value));
                }
                CustomerPraiseVM.this.getTotalLD().postValue(Boxing.boxInt(intRef.element));
                if (!arrayList.isEmpty()) {
                    CustomerPraiseVM.this.getAllDataLd().postValue(arrayList);
                }
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM$insertPraise$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM$insertPraise$1", f = "CustomerPraiseVM.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CustomerPraiseEntity $element;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09881(CustomerPraiseEntity customerPraiseEntity, Continuation<? super C09881> continuation) {
            super(2, continuation);
            this.$element = customerPraiseEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CustomerPraiseVM.this.new C09881(this.$element, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MuslimV2Repository repository = CustomerPraiseVM.this.getRepository();
                CustomerPraiseEntity customerPraiseEntity = this.$element;
                this.label = 1;
                if (repository.insertPraise(customerPraiseEntity, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CustomerPraiseVM.this.getSaveLd().postValue(Boxing.boxBoolean(true));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09881) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public CustomerPraiseVM(@NotNull MuslimV2Repository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.saveLd = new MutableLiveData();
        this.allDataLd = new MutableLiveData();
        this.totalLD = new MutableLiveData();
    }

    @NotNull
    public final MutableLiveData<List<DayCustomerPraiseModel>> getAllDataLd() {
        return this.allDataLd;
    }

    public final void getByDeviceAddressOrderedByTime() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    @NotNull
    public final MuslimV2Repository getRepository() {
        return this.repository;
    }

    @NotNull
    public final MutableLiveData<Boolean> getSaveLd() {
        return this.saveLd;
    }

    @NotNull
    public final MutableLiveData<Integer> getTotalLD() {
        return this.totalLD;
    }

    @NotNull
    public final Map<String, List<CustomerPraiseEntity>> groupByDay(@NotNull List<CustomerPraiseEntity> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : entities) {
            calendar.setTimeInMillis(((CustomerPraiseEntity) obj).getCreateTime());
            String str = simpleDateFormat.format(calendar.getTime());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    public final void insertPraise(@NotNull CustomerPraiseEntity element) {
        Intrinsics.checkNotNullParameter(element, "element");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09881(element, null), 2, null);
    }
}
