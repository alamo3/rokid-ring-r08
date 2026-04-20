package com.qcwireless.smart.ui.base.repository.healthy;

import com.bumptech.glide.request.target.Target;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcDeviceSettingDao;
import com.qcwireless.smart.ui.base.repository.dao.QcMenstruationDao;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.MenstruationEntity;
import com.qcwireless.smart.ui.home.menstruation.bean.MenstruationBean;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import com.squareup.moshi.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001c\u001a\u00020\n2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u00172\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001f2\u0006\u0010\u001e\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J%\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b,\u0010-J-\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060.0\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\"\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006:"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository;", "", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "", "during", "", "check", "", "insertOne", "(Lcom/oudmon/qc_utils/date/DateUtil;IZ)V", "", "showData", "", "Lcom/qcwireless/smart/ui/base/repository/entity/MenstruationEntity;", "list", "addViewData", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "queryMenstruationSetting", "()Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "", "", "map", "lastAuntDate", "bean", "showCurrMonth", "(Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)V", "mac", "Lkotlinx/coroutines/flow/Flow;", "getMenstruationSetting", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addMenstruationData", "(Lcom/oudmon/qc_utils/date/DateUtil;ZLcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)Z", "addMenstruationFromLastTime", "(Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)V", "year", "month", "loadMonthData", "(II)Ljava/util/List;", "loadPreData", "()Ljava/util/List;", "queryMaxStartTime", "()Lcom/qcwireless/smart/ui/base/repository/entity/MenstruationEntity;", "", "(Lcom/oudmon/qc_utils/date/DateUtil;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "qcDeviceSettingDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMenstruationDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMenstruationDao;", "qcMenstruationDao", "c", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstruationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstruationRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 6 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,282:1\n49#2:283\n51#2:287\n46#3:284\n51#3:286\n105#4:285\n99#5:288\n33#6:289\n85#6:290\n*S KotlinDebug\n*F\n+ 1 MenstruationRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository\n*L\n38#1:283\n38#1:287\n38#1:284\n38#1:286\n38#1:285\n210#1:288\n210#1:289\n210#1:290\n*E\n"})
public final class MenstruationRepository {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<MenstruationRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MenstruationRepository invoke() {
            return new MenstruationRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcDeviceSettingDao qcDeviceSettingDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcMenstruationDao qcMenstruationDao;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MenstruationRepository getGetInstance() {
            return (MenstruationRepository) MenstruationRepository.d.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$addMenstruationData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$addMenstruationData$2", f = "MenstruationRepository.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Map<String, ? extends Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ DateUtil $d;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DateUtil dateUtil, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$d = dateUtil;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = MenstruationRepository.this.new AnonymousClass2(this.$d, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Map<String, ? extends Integer>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Map<String, Integer>>) flowCollector, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                MenstruationBean menstruationBeanQueryMenstruationSetting = MenstruationRepository.this.queryMenstruationSetting();
                List<DateUtil> listLoadMonthData = MenstruationRepository.this.loadMonthData(this.$d.getYear(), this.$d.getMonth());
                MenstruationEntity menstruationEntityQueryMaxStartTime = MenstruationRepository.this.queryMaxStartTime();
                if (menstruationEntityQueryMaxStartTime != null) {
                    MenstruationRepository.this.showCurrMonth(linkedHashMap, new DateUtil(menstruationEntityQueryMaxStartTime.getStartTime(), true), menstruationBeanQueryMenstruationSetting);
                }
                List<DateUtil> listLoadPreData = MenstruationRepository.this.loadPreData();
                if (listLoadPreData != null && !listLoadPreData.isEmpty()) {
                    int size = listLoadPreData.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        DateUtil dateUtil = listLoadPreData.get(i2);
                        String y_m_d = new DateUtil(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay()).getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        linkedHashMap.put(y_m_d, Boxing.boxInt(1));
                    }
                }
                if (listLoadMonthData != null && !listLoadMonthData.isEmpty()) {
                    int size2 = listLoadMonthData.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        DateUtil dateUtil2 = listLoadMonthData.get(i3);
                        String y_m_d2 = new DateUtil(dateUtil2.getYear(), dateUtil2.getMonth(), dateUtil2.getDay()).getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                        linkedHashMap.put(y_m_d2, Boxing.boxInt(3));
                    }
                }
                this.label = 1;
                if (flowCollector.emit(linkedHashMap, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super Map<String, Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$addMenstruationData$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$addMenstruationData$3", f = "MenstruationRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super Map<String, ? extends Integer>>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Map<String, ? extends Integer>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Map<String, Integer>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super Map<String, Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$addMenstruationData$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$addMenstruationData$4", f = "MenstruationRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Integer>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Map<String, ? extends Integer>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Map<String, Integer>>) flowCollector, th, continuation);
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
            Unit unit = Unit.a;
            XLog.i(unit);
            return unit;
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super Map<String, Integer>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$2", f = "MenstruationRepository.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05672 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05672(String str, Continuation<? super C05672> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05672 c05672 = MenstruationRepository.this.new C05672(this.$mac, continuation);
            c05672.L$0 = obj;
            return c05672;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = MenstruationRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.MenstruationSetting");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05672) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$4", f = "MenstruationRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05684 extends SuspendLambda implements Function2<FlowCollector<? super MenstruationBean>, Continuation<? super Unit>, Object> {
        int label;

        public C05684(Continuation<? super C05684> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05684(continuation);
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
        public final Object invoke(@NotNull FlowCollector<? super MenstruationBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05684) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$5", f = "MenstruationRepository.kt", i = {}, l = {VendorConstants.Operation.SET_APT_NR_ON_OFF}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<FlowCollector<? super MenstruationBean>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                final MenstruationRepository menstruationRepository = MenstruationRepository.this;
                final String str = this.$mac;
                ThreadExtKt.ktxRunOnBgSingle(flowCollector, new Function1<FlowCollector<? super MenstruationBean>, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository.getMenstruationSetting.5.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FlowCollector<? super MenstruationBean> flowCollector2) {
                        invoke2(flowCollector2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FlowCollector<? super MenstruationBean> ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        menstruationRepository.qcDeviceSettingDao.insert(new DeviceSettingEntity(str, "com.qcwxkjvip.MenstruationSetting", MoshiUtilsKt.toJson(new MenstruationBean(false, 0, 0, 0L, false, 0, 0, 0, 255, null))));
                    }
                });
                MenstruationBean menstruationBean = new MenstruationBean(false, 0, 0, 0L, false, 0, 0, 0, 255, null);
                this.label = 1;
                if (flowCollector.emit(menstruationBean, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super MenstruationBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = MenstruationRepository.this.new AnonymousClass5(this.$mac, continuation);
            anonymousClass5.L$0 = flowCollector;
            return anonymousClass5.invokeSuspend(Unit.a);
        }
    }

    public MenstruationRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.qcDeviceSettingDao = companion.getDatabase(companion2.getCONTEXT()).qcDeviceSettingDao();
        this.qcMenstruationDao = companion.getDatabase(companion2.getCONTEXT()).qcMenstruationDao();
    }

    private final void addViewData(List<DateUtil> showData, List<MenstruationEntity> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            MenstruationEntity menstruationEntity = list.get(i);
            long startTime = menstruationEntity.getStartTime();
            long endTime = menstruationEntity.getEndTime();
            if (startTime == endTime) {
                this.qcMenstruationDao.delete(menstruationEntity);
                return;
            }
            int iAbs = (int) Math.abs((endTime - startTime) / ((long) 86400));
            DateUtil dateUtil = new DateUtil(startTime, true);
            showData.add(new DateUtil(dateUtil.getZeroTime(), true));
            for (int i2 = 0; i2 < iAbs; i2++) {
                dateUtil.addDay(1);
                showData.add(new DateUtil(dateUtil.getZeroTime(), true));
            }
        }
    }

    private final void insertOne(DateUtil d2, int during, boolean check) {
        if (check) {
            DateUtil dateUtil = new DateUtil(d2.getUnixTimestamp(), true);
            dateUtil.addDay(during - 1);
            String yyyyMMDate = d2.getYyyyMMDate();
            Intrinsics.checkNotNullExpressionValue(yyyyMMDate, "getYyyyMMDate(...)");
            MenstruationEntity menstruationEntity = new MenstruationEntity(yyyyMMDate, d2.getYear(), d2.getMonth(), d2.getZeroTime(), dateUtil.getZeroTime(), during);
            this.qcMenstruationDao.insert(menstruationEntity);
            XLog.i(menstruationEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenstruationBean queryMenstruationSetting() {
        String content = this.qcDeviceSettingDao.queryByMacAndAction(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.MenstruationSetting").getContent();
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<MenstruationBean>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$queryMenstruationSetting$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        MenstruationBean menstruationBean = (MenstruationBean) jsonAdapterAdapter.fromJson(content);
        return menstruationBean == null ? new MenstruationBean(false, 0, 0, 0L, false, 0, 0, 0, 255, null) : menstruationBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCurrMonth(Map<String, Integer> map, DateUtil lastAuntDate, MenstruationBean bean) {
        int cycle = bean.getCycle();
        int during = bean.getDuring();
        for (int i = 0; i < 12; i++) {
            DateUtil dateUtil = new DateUtil(lastAuntDate.getTimestamp(), false);
            dateUtil.addDay(cycle * i);
            dateUtil.addDay(-19);
            for (int i2 = 0; i2 < 10; i2++) {
                String y_m_d = new DateUtil(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay()).getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                map.put(y_m_d, 1);
                dateUtil.addDay(1);
            }
        }
        int i3 = 0;
        while (i3 < 12) {
            DateUtil dateUtil2 = new DateUtil(lastAuntDate.getTimestamp(), false);
            i3++;
            dateUtil2.addDay(cycle * i3);
            for (int i4 = 0; i4 < during; i4++) {
                new DateUtil().setDay(1);
                String y_m_d2 = new DateUtil(dateUtil2.getYear(), dateUtil2.getMonth(), dateUtil2.getDay()).getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                map.put(y_m_d2, 2);
                dateUtil2.addDay(1);
            }
        }
    }

    public final boolean addMenstruationData(@NotNull DateUtil d2, boolean check, @NotNull MenstruationBean bean) {
        Intrinsics.checkNotNullParameter(d2, "d");
        Intrinsics.checkNotNullParameter(bean, "bean");
        int year = d2.getYear();
        int month = d2.getMonth();
        long zeroTime = d2.getZeroTime();
        List<MenstruationEntity> listQueryMenstruationByYearAndMonth = this.qcMenstruationDao.queryMenstruationByYearAndMonth(year, month);
        if (listQueryMenstruationByYearAndMonth.isEmpty()) {
            insertOne(d2, bean.getDuring(), check);
            return true;
        }
        for (MenstruationEntity menstruationEntity : listQueryMenstruationByYearAndMonth) {
            long endTime = menstruationEntity.getEndTime();
            long startTime = menstruationEntity.getStartTime();
            DateUtil dateUtil = new DateUtil(endTime, true);
            dateUtil.addDay(10);
            if (zeroTime < startTime) {
                if (check) {
                    menstruationEntity.setStartTime(zeroTime);
                    this.qcMenstruationDao.insert(menstruationEntity);
                }
                return true;
            }
            if (startTime <= zeroTime && zeroTime <= endTime) {
                if (check) {
                    menstruationEntity.setEndTime(zeroTime);
                    this.qcMenstruationDao.insert(menstruationEntity);
                    XLog.i(menstruationEntity);
                }
                return false;
            }
            if (zeroTime > endTime && zeroTime <= dateUtil.getZeroTime()) {
                if (check) {
                    menstruationEntity.setEndTime(zeroTime);
                    this.qcMenstruationDao.insert(menstruationEntity);
                }
                return false;
            }
            if (zeroTime <= dateUtil.getZeroTime()) {
                XLog.i("else");
            } else {
                if (listQueryMenstruationByYearAndMonth.size() <= 1) {
                    insertOne(d2, bean.getDuring(), check);
                    return true;
                }
                XLog.i("continue");
            }
        }
        return true;
    }

    public final void addMenstruationFromLastTime(@NotNull final MenstruationBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        DateUtil dateUtil = new DateUtil(bean.getLastTime(), true);
        DateUtil dateUtil2 = new DateUtil(bean.getLastTime(), true);
        dateUtil2.addDay(-(bean.getDuring() - 1));
        String yyyyMMDate = dateUtil2.getYyyyMMDate();
        Intrinsics.checkNotNullExpressionValue(yyyyMMDate, "getYyyyMMDate(...)");
        final MenstruationEntity menstruationEntity = new MenstruationEntity(yyyyMMDate, dateUtil2.getYear(), dateUtil2.getMonth(), dateUtil2.getZeroTime(), dateUtil.getZeroTime(), bean.getDuring());
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MenstruationRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository.addMenstruationFromLastTime.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MenstruationRepository menstruationRepository) {
                invoke2(menstruationRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MenstruationRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.MenstruationSetting", MoshiUtilsKt.toJson(bean)));
                XLog.i(Boolean.valueOf(bean.getMenstruationSwitch()));
                ktxRunOnBgSingle.qcMenstruationDao.deleteAll();
                ktxRunOnBgSingle.qcMenstruationDao.insert(menstruationEntity);
            }
        });
    }

    @Nullable
    public final Object getMenstruationSetting(@NotNull String str, @NotNull Continuation<? super Flow<MenstruationBean>> continuation) {
        final Flow flow = FlowKt.flow(new C05672(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<MenstruationBean>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MenstruationRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n39#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 MenstruationRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository\n*L\n39#1:52\n39#1:53\n39#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1$2", f = "MenstruationRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$lambda$0$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$lambda$0$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository$getMenstruationSetting$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super MenstruationBean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C05684(null)), Dispatchers.getIO()), new AnonymousClass5(str, null));
    }

    @Nullable
    public final List<DateUtil> loadMonthData(int year, int month) {
        DateUtil dateUtil = new DateUtil(year, month, 1);
        dateUtil.addMonth(1);
        DateUtil dateUtil2 = new DateUtil(year, month, 1);
        dateUtil2.addMonth(-1);
        DateUtil dateUtil3 = new DateUtil(dateUtil.getZeroTime(), true);
        DateUtil dateUtil4 = new DateUtil(dateUtil2.getZeroTime(), true);
        List<MenstruationEntity> listQueryMenstruationByYearAndMonth = this.qcMenstruationDao.queryMenstruationByYearAndMonth(year, month);
        List<MenstruationEntity> listQueryMenstruationByYearAndMonth2 = this.qcMenstruationDao.queryMenstruationByYearAndMonth(dateUtil3.getYear(), dateUtil3.getMonth());
        List<MenstruationEntity> listQueryMenstruationByYearAndMonth3 = this.qcMenstruationDao.queryMenstruationByYearAndMonth(dateUtil4.getYear(), dateUtil4.getMonth());
        ArrayList arrayList = new ArrayList();
        addViewData(arrayList, listQueryMenstruationByYearAndMonth);
        addViewData(arrayList, listQueryMenstruationByYearAndMonth2);
        addViewData(arrayList, listQueryMenstruationByYearAndMonth3);
        return arrayList;
    }

    @Nullable
    public final List<DateUtil> loadPreData() {
        ArrayList arrayList = new ArrayList();
        List<MenstruationEntity> listQueryAll = this.qcMenstruationDao.queryAll();
        if (!listQueryAll.isEmpty()) {
            int size = listQueryAll.size();
            for (int i = 0; i < size; i++) {
                DateUtil dateUtil = new DateUtil(listQueryAll.get(i).getStartTime(), true);
                dateUtil.addDay(-19);
                for (int i2 = 0; i2 < 10; i2++) {
                    arrayList.add(new DateUtil(dateUtil.getZeroTime(), true));
                    dateUtil.addDay(1);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final MenstruationEntity queryMaxStartTime() {
        return this.qcMenstruationDao.queryMaxByStartTime();
    }

    @Nullable
    public final Object addMenstruationData(@NotNull DateUtil dateUtil, @NotNull Continuation<? super Flow<? extends Map<String, Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(dateUtil, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null));
    }
}
