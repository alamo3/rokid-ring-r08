package com.qcwireless.smart.ui.home.healthy.bean;

import com.baidu.location.LocationConst;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.ui.base.repository.entity.AppTemperatureEntity;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.view.QTemperatureLineHomeChartView;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00000!R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/base/view/QTemperatureLineHomeChartView$TemperatureDataBean;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "dateStr", "", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "itemType", "", "getItemType", "()I", "maxTemp", "", "getMaxTemp", "()F", "setMaxTemp", "(F)V", "minTemp", "getMinTemp", "setMinTemp", "value", "getValue", "setValue", "lastTemperature", "Lkotlinx/coroutines/flow/Flow;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastBodyTemperatureItem implements MultiItemEntity {

    @Nullable
    private List<? extends QTemperatureLineHomeChartView.TemperatureDataBean> data;

    @NotNull
    private String dateStr;
    private float maxTemp;
    private float minTemp;
    private float value;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem$lastTemperature$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem$lastTemperature$1", f = "LastBodyTemperatureItem.kt", i = {}, l = {75, 102, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nLastBodyTemperatureItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LastBodyTemperatureItem.kt\ncom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem$lastTemperature$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1863#2,2:120\n*S KotlinDebug\n*F\n+ 1 LastBodyTemperatureItem.kt\ncom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem$lastTemperature$1\n*L\n35#1:120,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LastBodyTemperatureItem>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LastBodyTemperatureItem.this.new AnonymousClass1(continuation);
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
                List<QTemperatureLineHomeChartView.TemperatureDataBean> listQueryTemperatureLast = TemperatureRepository.INSTANCE.getGetInstance().queryTemperatureLast();
                LastBodyTemperatureItem lastBodyTemperatureItem = LastBodyTemperatureItem.this;
                for (QTemperatureLineHomeChartView.TemperatureDataBean temperatureDataBean : listQueryTemperatureLast) {
                    if (temperatureDataBean.getValue() < lastBodyTemperatureItem.getMinTemp()) {
                        lastBodyTemperatureItem.setMinTemp(temperatureDataBean.getValue());
                    }
                    if (temperatureDataBean.getValue() > lastBodyTemperatureItem.getMaxTemp()) {
                        lastBodyTemperatureItem.setMaxTemp(temperatureDataBean.getValue());
                    }
                }
                if (listQueryTemperatureLast.isEmpty()) {
                    LastBodyTemperatureItem lastBodyTemperatureItem2 = new LastBodyTemperatureItem();
                    this.label = 3;
                    if (flowCollector.emit(lastBodyTemperatureItem2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    TemperatureRepository.Companion companion = TemperatureRepository.INSTANCE;
                    AppTemperatureEntity appTemperatureEntityQueryLastData = companion.getGetInstance().queryLastData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                    if (appTemperatureEntityQueryLastData == null || appTemperatureEntityQueryLastData.getTimestamp() <= listQueryTemperatureLast.get(0).getUnixTime()) {
                        AppTemperatureEntity appTemperatureEntityQueryAppTemperatureLast = companion.getGetInstance().queryAppTemperatureLast(new DateUtil(listQueryTemperatureLast.get(0).getUnixTime(), true));
                        LastBodyTemperatureItem lastBodyTemperatureItem3 = new LastBodyTemperatureItem();
                        lastBodyTemperatureItem3.setData(listQueryTemperatureLast);
                        lastBodyTemperatureItem3.setDateStr(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(listQueryTemperatureLast.get(0).getUnixTime(), true)));
                        long unixTime = listQueryTemperatureLast.get(0).getUnixTime() + ((long) (listQueryTemperatureLast.get(listQueryTemperatureLast.size() - 1).getMin() * 60));
                        if (appTemperatureEntityQueryAppTemperatureLast == null || appTemperatureEntityQueryAppTemperatureLast.getTimestamp() <= unixTime) {
                            lastBodyTemperatureItem3.setValue(listQueryTemperatureLast.get(listQueryTemperatureLast.size() - 1).getValue());
                        } else {
                            lastBodyTemperatureItem3.setValue(appTemperatureEntityQueryAppTemperatureLast.getTemperature());
                        }
                        if (lastBodyTemperatureItem3.getValue() < LastBodyTemperatureItem.this.getMinTemp()) {
                            LastBodyTemperatureItem.this.setMinTemp(lastBodyTemperatureItem3.getValue());
                        }
                        if (lastBodyTemperatureItem3.getValue() > LastBodyTemperatureItem.this.getMaxTemp()) {
                            LastBodyTemperatureItem.this.setMaxTemp(lastBodyTemperatureItem3.getValue());
                        }
                        lastBodyTemperatureItem3.setMinTemp(LastBodyTemperatureItem.this.getMinTemp());
                        lastBodyTemperatureItem3.setMaxTemp(LastBodyTemperatureItem.this.getMaxTemp());
                        this.label = 2;
                        if (flowCollector.emit(lastBodyTemperatureItem3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        LastBodyTemperatureItem lastBodyTemperatureItem4 = new LastBodyTemperatureItem();
                        if (Intrinsics.areEqual(appTemperatureEntityQueryLastData.getDateStr(), new DateUtil(listQueryTemperatureLast.get(0).getUnixTime(), true).getY_M_D())) {
                            lastBodyTemperatureItem4.setData(listQueryTemperatureLast);
                        } else {
                            lastBodyTemperatureItem4.setData(new ArrayList());
                        }
                        lastBodyTemperatureItem4.setDateStr(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(appTemperatureEntityQueryLastData.getTimestamp(), true)));
                        if (appTemperatureEntityQueryLastData.getTimestamp() > listQueryTemperatureLast.get(0).getUnixTime() + ((long) (listQueryTemperatureLast.get(listQueryTemperatureLast.size() - 1).getMin() * 60))) {
                            lastBodyTemperatureItem4.setValue(appTemperatureEntityQueryLastData.getTemperature());
                        } else {
                            lastBodyTemperatureItem4.setValue(listQueryTemperatureLast.get(listQueryTemperatureLast.size() - 1).getValue());
                        }
                        if (lastBodyTemperatureItem4.getValue() < LastBodyTemperatureItem.this.getMinTemp()) {
                            LastBodyTemperatureItem.this.setMinTemp(lastBodyTemperatureItem4.getValue());
                        }
                        if (lastBodyTemperatureItem4.getValue() > LastBodyTemperatureItem.this.getMaxTemp()) {
                            LastBodyTemperatureItem.this.setMaxTemp(lastBodyTemperatureItem4.getValue());
                        }
                        lastBodyTemperatureItem4.setMinTemp(LastBodyTemperatureItem.this.getMinTemp());
                        lastBodyTemperatureItem4.setMaxTemp(LastBodyTemperatureItem.this.getMaxTemp());
                        this.label = 1;
                        if (flowCollector.emit(lastBodyTemperatureItem4, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
        public final Object invoke(@NotNull FlowCollector<? super LastBodyTemperatureItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem$lastTemperature$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem$lastTemperature$2", f = "LastBodyTemperatureItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super LastBodyTemperatureItem>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastBodyTemperatureItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem$lastTemperature$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem$lastTemperature$3", f = "LastBodyTemperatureItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super LastBodyTemperatureItem>, Throwable, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastBodyTemperatureItem> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    public LastBodyTemperatureItem() {
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        this.dateStr = y_m_d;
        this.minTemp = 100.0f;
    }

    @Nullable
    public final List<QTemperatureLineHomeChartView.TemperatureDataBean> getData() {
        return this.data;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 13;
    }

    public final float getMaxTemp() {
        return this.maxTemp;
    }

    public final float getMinTemp() {
        return this.minTemp;
    }

    public final float getValue() {
        return this.value;
    }

    @NotNull
    public final Flow<LastBodyTemperatureItem> lastTemperature() {
        return FlowKt.flowOn(FlowKt.m1614catch(FlowKt.onStart(FlowKt.flow(new AnonymousClass1(null)), new AnonymousClass2(null)), new AnonymousClass3(null)), Dispatchers.getIO());
    }

    public final void setData(@Nullable List<? extends QTemperatureLineHomeChartView.TemperatureDataBean> list) {
        this.data = list;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setMaxTemp(float f) {
        this.maxTemp = f;
    }

    public final void setMinTemp(float f) {
        this.minTemp = f;
    }

    public final void setValue(float f) {
        this.value = f;
    }
}
