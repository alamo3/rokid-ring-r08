package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.view.QMuslimHomeBarChart;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001fR\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0017\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u001a¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/base/view/QMuslimHomeBarChart$DataBean;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "dateStr", "", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "itemType", "", "getItemType", "()I", "timeStr", "getTimeStr", "setTimeStr", "total", "getTotal", "setTotal", "(I)V", "value", "getValue", "setValue", "queryLastPressure", "Lkotlinx/coroutines/flow/Flow;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastMuslimItem implements MultiItemEntity {

    @Nullable
    private List<? extends QMuslimHomeBarChart.DataBean> data;

    @NotNull
    private String dateStr;

    @NotNull
    private String timeStr;
    private int total;
    private int value;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem$queryLastPressure$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem$queryLastPressure$1", f = "LastMuslimItem.kt", i = {}, l = {36, 39}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nLastMuslimItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LastMuslimItem.kt\ncom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem$queryLastPressure$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1863#2,2:50\n*S KotlinDebug\n*F\n+ 1 LastMuslimItem.kt\ncom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem$queryLastPressure$1\n*L\n31#1:50,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LastMuslimItem>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LastMuslimItem.this.new AnonymousClass1(continuation);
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
                LastMuslimItem lastMuslimItem = new LastMuslimItem();
                LastMuslimItem.this.setTotal(0);
                List<QMuslimHomeBarChart.DataBean> listQueryLastPressure = MuslimRepository.INSTANCE.getGetInstance().queryLastPressure();
                if (listQueryLastPressure.isEmpty()) {
                    LastMuslimItem lastMuslimItem2 = new LastMuslimItem();
                    this.label = 2;
                    if (flowCollector.emit(lastMuslimItem2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    lastMuslimItem.setData(listQueryLastPressure);
                    lastMuslimItem.setValue(listQueryLastPressure.get(listQueryLastPressure.size() - 1).getValue());
                    String hHmmDate = new DateUtil(listQueryLastPressure.get(listQueryLastPressure.size() - 1).getUnixTime(), true).getHHmmDate();
                    Intrinsics.checkNotNullExpressionValue(hHmmDate, "getHHmmDate(...)");
                    lastMuslimItem.setTimeStr(hHmmDate);
                    LastMuslimItem lastMuslimItem3 = LastMuslimItem.this;
                    Iterator<T> it = listQueryLastPressure.iterator();
                    while (it.hasNext()) {
                        lastMuslimItem3.setTotal(lastMuslimItem3.getTotal() + ((QMuslimHomeBarChart.DataBean) it.next()).getValue());
                    }
                    String y_m_d = new DateUtil(listQueryLastPressure.get(listQueryLastPressure.size() - 1).getUnixTime(), true).getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    lastMuslimItem.setDateStr(y_m_d);
                    lastMuslimItem.setTotal(LastMuslimItem.this.getTotal());
                    this.label = 1;
                    if (flowCollector.emit(lastMuslimItem, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super LastMuslimItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem$queryLastPressure$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem$queryLastPressure$2", f = "LastMuslimItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super LastMuslimItem>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastMuslimItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem$queryLastPressure$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem$queryLastPressure$3", f = "LastMuslimItem.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super LastMuslimItem>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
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
                LastMuslimItem lastMuslimItem = new LastMuslimItem();
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(lastMuslimItem, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super LastMuslimItem> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = flowCollector;
            anonymousClass3.L$1 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    public LastMuslimItem() {
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        this.dateStr = y_m_d;
        this.timeStr = "";
    }

    @Nullable
    public final List<QMuslimHomeBarChart.DataBean> getData() {
        return this.data;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 14;
    }

    @NotNull
    public final String getTimeStr() {
        return this.timeStr;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getValue() {
        return this.value;
    }

    @NotNull
    public final Flow<LastMuslimItem> queryLastPressure() {
        return FlowKt.flowOn(FlowKt.m1614catch(FlowKt.onStart(FlowKt.flow(new AnonymousClass1(null)), new AnonymousClass2(null)), new AnonymousClass3(null)), Dispatchers.getIO());
    }

    public final void setData(@Nullable List<? extends QMuslimHomeBarChart.DataBean> list) {
        this.data = list;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setTimeStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeStr = str;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
