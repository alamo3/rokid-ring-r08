package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.elvishew.xlog.Logger;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartHomeView;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0013\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodOxygenItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/base/view/QBloodOxygenLineChartHomeView$DataBean;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "dateStr", "", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "itemType", "", "getItemType", "()I", "value", "getValue", "setValue", "(I)V", "queryLastBlood", "Lkotlinx/coroutines/flow/Flow;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastBloodOxygenItem implements MultiItemEntity {

    @Nullable
    private List<QBloodOxygenLineChartHomeView.DataBean> data;

    @NotNull
    private String dateStr;
    private int value;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem$queryLastBlood$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodOxygenItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem$queryLastBlood$1", f = "LastBloodOxygenItem.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LastBloodOxygenItem>, Continuation<? super Unit>, Object> {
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
                BloodOxygenRepository.Companion companion = BloodOxygenRepository.INSTANCE;
                List<QBloodOxygenLineChartHomeView.DataBean> listQueryLastBloodOxygen = companion.getGetInstance().queryLastBloodOxygen(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                LastBloodOxygenItem lastBloodOxygenItem = new LastBloodOxygenItem();
                lastBloodOxygenItem.setData(new ArrayList());
                BloodOxygenManualEntity bloodOxygenManualEntityQueryLastManualBloodOxygenDate = companion.getGetInstance().queryLastManualBloodOxygenDate();
                int i2 = 0;
                int timestamp = (bloodOxygenManualEntityQueryLastManualBloodOxygenDate == null || bloodOxygenManualEntityQueryLastManualBloodOxygenDate.getTimestamp() <= 0) ? 0 : bloodOxygenManualEntityQueryLastManualBloodOxygenDate.getTimestamp();
                if (listQueryLastBloodOxygen.isEmpty()) {
                    XLog.tag("OXYTest").d("OXY data empty");
                } else {
                    lastBloodOxygenItem.setData(listQueryLastBloodOxygen);
                    Logger.Builder builderTag = XLog.tag("OXYTest");
                    List<QBloodOxygenLineChartHomeView.DataBean> data = lastBloodOxygenItem.getData();
                    Intrinsics.checkNotNull(data);
                    builderTag.d("OXY data size:" + data.size());
                    DateUtil dateUtil = new DateUtil((long) listQueryLastBloodOxygen.get(listQueryLastBloodOxygen.size() - 1).getUnixTime(), true);
                    int unixTimestamp = (int) dateUtil.getUnixTimestamp();
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    lastBloodOxygenItem.setDateStr(y_m_d);
                    lastBloodOxygenItem.setValue(listQueryLastBloodOxygen.get(listQueryLastBloodOxygen.size() - 1).getMaxValue());
                    i2 = unixTimestamp;
                }
                if (timestamp > i2 && bloodOxygenManualEntityQueryLastManualBloodOxygenDate != null) {
                    lastBloodOxygenItem.setValue(bloodOxygenManualEntityQueryLastManualBloodOxygenDate.getBloodOxygen());
                    String y_m_d2 = new DateUtil(bloodOxygenManualEntityQueryLastManualBloodOxygenDate.getTimestamp(), true).getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                    lastBloodOxygenItem.setDateStr(y_m_d2);
                }
                this.label = 1;
                if (flowCollector.emit(lastBloodOxygenItem, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super LastBloodOxygenItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem$queryLastBlood$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodOxygenItem;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem$queryLastBlood$2", f = "LastBloodOxygenItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super LastBloodOxygenItem>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(@NotNull FlowCollector<? super LastBloodOxygenItem> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem$queryLastBlood$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodOxygenItem;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem$queryLastBlood$3", f = "LastBloodOxygenItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super LastBloodOxygenItem>, Throwable, Continuation<? super Unit>, Object> {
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
            Throwable th = (Throwable) this.L$0;
            Logger.Builder builderTag = XLog.tag("OXYTest");
            th.printStackTrace();
            Unit unit = Unit.a;
            builderTag.d("OXY data" + unit);
            th.printStackTrace();
            return unit;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super LastBloodOxygenItem> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    public LastBloodOxygenItem() {
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        this.dateStr = y_m_d;
    }

    @Nullable
    public final List<QBloodOxygenLineChartHomeView.DataBean> getData() {
        return this.data;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 4;
    }

    public final int getValue() {
        return this.value;
    }

    @NotNull
    public final Flow<LastBloodOxygenItem> queryLastBlood() {
        return FlowKt.flowOn(FlowKt.m1614catch(FlowKt.onStart(FlowKt.flow(new AnonymousClass1(null)), new AnonymousClass2(null)), new AnonymousClass3(null)), Dispatchers.getIO());
    }

    public final void setData(@Nullable List<QBloodOxygenLineChartHomeView.DataBean> list) {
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
