package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.ui.base.repository.entity.HRVManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.view.QHrvChartHomeView;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0013\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastHrvItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/base/view/QHrvChartHomeView$BpDataBean;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "dateStr", "", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "itemType", "", "getItemType", "()I", "value", "getValue", "setValue", "(I)V", "queryLastHrv", "Lkotlinx/coroutines/flow/Flow;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastHrvItem implements MultiItemEntity {

    @Nullable
    private List<QHrvChartHomeView.BpDataBean> data;

    @NotNull
    private String dateStr;
    private int value;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem$queryLastHrv$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastHrvItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem$queryLastHrv$1", f = "LastHrvItem.kt", i = {}, l = {VendorConstants.Operation.SET_LOW_LATENCY_LEVEL, 58, 68}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LastHrvItem>, Continuation<? super Unit>, Object> {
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
                HRVRepository.Companion companion = HRVRepository.INSTANCE;
                List<QHrvChartHomeView.BpDataBean> listQueryLastHrv = companion.getGetInstance().queryLastHrv();
                HRVManualEntity hRVManualEntityQueryAppPressure = companion.getGetInstance().queryAppPressure();
                if (listQueryLastHrv.isEmpty()) {
                    HRVManualEntity hRVManualEntityQueryAppPressure2 = companion.getGetInstance().queryAppPressure();
                    LastHrvItem lastHrvItem = new LastHrvItem();
                    if (hRVManualEntityQueryAppPressure2 != null) {
                        lastHrvItem.setData(new ArrayList());
                        lastHrvItem.setDateStr(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(hRVManualEntityQueryAppPressure2.getTimestamp(), true)));
                        lastHrvItem.setValue(hRVManualEntityQueryAppPressure2.getPressure());
                    }
                    this.label = 3;
                    if (flowCollector.emit(lastHrvItem, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (hRVManualEntityQueryAppPressure == null || hRVManualEntityQueryAppPressure.getTimestamp() <= listQueryLastHrv.get(0).getUnixTime()) {
                    LastHrvItem lastHrvItem2 = new LastHrvItem();
                    lastHrvItem2.setData(listQueryLastHrv);
                    lastHrvItem2.setDateStr(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(listQueryLastHrv.get(0).getUnixTime(), true)));
                    long unixTime = listQueryLastHrv.get(0).getUnixTime() + ((long) (listQueryLastHrv.get(listQueryLastHrv.size() - 1).getMin() * 60));
                    if (hRVManualEntityQueryAppPressure == null || hRVManualEntityQueryAppPressure.getTimestamp() <= unixTime) {
                        lastHrvItem2.setValue(listQueryLastHrv.get(listQueryLastHrv.size() - 1).getHrv());
                    } else {
                        lastHrvItem2.setValue(hRVManualEntityQueryAppPressure.getPressure());
                    }
                    this.label = 2;
                    if (flowCollector.emit(lastHrvItem2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    LastHrvItem lastHrvItem3 = new LastHrvItem();
                    if (Intrinsics.areEqual(hRVManualEntityQueryAppPressure.getDateStr(), new DateUtil(listQueryLastHrv.get(0).getUnixTime(), true).getY_M_D())) {
                        lastHrvItem3.setData(listQueryLastHrv);
                    } else {
                        lastHrvItem3.setData(new ArrayList());
                    }
                    lastHrvItem3.setDateStr(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(hRVManualEntityQueryAppPressure.getTimestamp(), true)));
                    if (hRVManualEntityQueryAppPressure.getTimestamp() > listQueryLastHrv.get(0).getUnixTime() + ((long) (listQueryLastHrv.get(listQueryLastHrv.size() - 1).getMin() * 60))) {
                        lastHrvItem3.setValue(hRVManualEntityQueryAppPressure.getPressure());
                    } else {
                        lastHrvItem3.setValue(listQueryLastHrv.get(listQueryLastHrv.size() - 1).getHrv());
                    }
                    this.label = 1;
                    if (flowCollector.emit(lastHrvItem3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super LastHrvItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem$queryLastHrv$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastHrvItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem$queryLastHrv$2", f = "LastHrvItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super LastHrvItem>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastHrvItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem$queryLastHrv$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastHrvItem;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem$queryLastHrv$3", f = "LastHrvItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super LastHrvItem>, Throwable, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastHrvItem> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    public LastHrvItem() {
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        this.dateStr = y_m_d;
    }

    @Nullable
    public final List<QHrvChartHomeView.BpDataBean> getData() {
        return this.data;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 3;
    }

    public final int getValue() {
        return this.value;
    }

    @NotNull
    public final Flow<LastHrvItem> queryLastHrv() {
        return FlowKt.flowOn(FlowKt.m1614catch(FlowKt.onStart(FlowKt.flow(new AnonymousClass1(null)), new AnonymousClass2(null)), new AnonymousClass3(null)), Dispatchers.getIO());
    }

    public final void setData(@Nullable List<QHrvChartHomeView.BpDataBean> list) {
        this.data = list;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
