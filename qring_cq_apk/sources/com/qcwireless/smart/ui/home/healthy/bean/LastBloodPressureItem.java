package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.view.QBloodPressureChartHomeView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\u001cR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodPressureItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/base/view/QBloodPressureChartHomeView$BpDataBean;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "date", "Lcom/oudmon/qc_utils/date/DateUtil;", "getDate", "()Lcom/oudmon/qc_utils/date/DateUtil;", "setDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "dbp", "", "getDbp", "()I", "setDbp", "(I)V", "itemType", "getItemType", "sbp", "getSbp", "setSbp", "queryLastBloodPressure", "Lkotlinx/coroutines/flow/Flow;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastBloodPressureItem implements MultiItemEntity {
    private int dbp;
    private int sbp;

    @NotNull
    private DateUtil date = new DateUtil();

    @NotNull
    private List<QBloodPressureChartHomeView.BpDataBean> data = new ArrayList();

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem$queryLastBloodPressure$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodPressureItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem$queryLastBloodPressure$1", f = "LastBloodPressureItem.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LastBloodPressureItem>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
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
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                BloodPressureRepository.Companion companion = BloodPressureRepository.INSTANCE;
                List<QBloodPressureChartHomeView.BpDataBean> listQueryLastBpValue = companion.getGetInstance().queryLastBpValue(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                LastBloodPressureItem lastBloodPressureItem = new LastBloodPressureItem();
                BloodPressureManualEntity bloodPressureManualEntityQueryLastManualBloodPressureDate = companion.getGetInstance().queryLastManualBloodPressureDate();
                int unixTimestamp = 0;
                int timestamp = (bloodPressureManualEntityQueryLastManualBloodPressureDate == null || bloodPressureManualEntityQueryLastManualBloodPressureDate.getTimestamp() <= 0) ? 0 : bloodPressureManualEntityQueryLastManualBloodPressureDate.getTimestamp();
                if (!listQueryLastBpValue.isEmpty()) {
                    lastBloodPressureItem.setData(listQueryLastBpValue);
                    DateUtil dateUtil = new DateUtil(listQueryLastBpValue.get(listQueryLastBpValue.size() - 1).getUnixTime(), true);
                    lastBloodPressureItem.setSbp(listQueryLastBpValue.get(listQueryLastBpValue.size() - 1).getSbp());
                    lastBloodPressureItem.setDbp(listQueryLastBpValue.get(listQueryLastBpValue.size() - 1).getDbp());
                    lastBloodPressureItem.setDate(dateUtil);
                    unixTimestamp = (int) dateUtil.getUnixTimestamp();
                }
                if (timestamp > unixTimestamp && bloodPressureManualEntityQueryLastManualBloodPressureDate != null) {
                    lastBloodPressureItem.setSbp(bloodPressureManualEntityQueryLastManualBloodPressureDate.getSbp());
                    lastBloodPressureItem.setDbp(bloodPressureManualEntityQueryLastManualBloodPressureDate.getDbp());
                    lastBloodPressureItem.setDate(new DateUtil(bloodPressureManualEntityQueryLastManualBloodPressureDate.getTimestamp(), true));
                }
                this.label = 1;
                if (flowCollector.emit(lastBloodPressureItem, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super LastBloodPressureItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem$queryLastBloodPressure$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodPressureItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem$queryLastBloodPressure$2", f = "LastBloodPressureItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super LastBloodPressureItem>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastBloodPressureItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem$queryLastBloodPressure$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodPressureItem;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem$queryLastBloodPressure$3", f = "LastBloodPressureItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super LastBloodPressureItem>, Throwable, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastBloodPressureItem> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    @NotNull
    public final List<QBloodPressureChartHomeView.BpDataBean> getData() {
        return this.data;
    }

    @NotNull
    public final DateUtil getDate() {
        return this.date;
    }

    public final int getDbp() {
        return this.dbp;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 6;
    }

    public final int getSbp() {
        return this.sbp;
    }

    @NotNull
    public final Flow<LastBloodPressureItem> queryLastBloodPressure() {
        return FlowKt.flowOn(FlowKt.m1614catch(FlowKt.onStart(FlowKt.flow(new AnonymousClass1(null)), new AnonymousClass2(null)), new AnonymousClass3(null)), Dispatchers.getIO());
    }

    public final void setData(@NotNull List<QBloodPressureChartHomeView.BpDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public final void setDate(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "<set-?>");
        this.date = dateUtil;
    }

    public final void setDbp(int i) {
        this.dbp = i;
    }

    public final void setSbp(int i) {
        this.sbp = i;
    }
}
