package com.qcwireless.smart.ui.home.menstruation;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.MenstruationReq;
import com.oudmon.ble.base.util.ThreadUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.entity.MenstruationEntity;
import com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository;
import com.qcwireless.smart.ui.home.menstruation.bean.MenstruationBean;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002FGB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001cJ\u0015\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010!J-\u0010%\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\f2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R(\u00100\u001a\b\u0012\u0004\u0012\u00020\t0)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00104\u001a\b\u0012\u0004\u0012\u00020\t0)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R(\u00107\u001a\b\u0012\u0004\u0012\u00020\t0)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010+\u001a\u0004\b5\u0010-\"\u0004\b6\u0010/R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020=088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u0002090@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020=0@8F¢\u0006\u0006\u001a\u0004\bD\u0010B¨\u0006H"}, d2 = {"Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository;", "repository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository;)V", "Landroid/content/Context;", "context", "", "", "Lcom/haibin/calendarview/Calendar;", "map", "Lcom/oudmon/qc_utils/date/DateUtil;", "lastAuntDate", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "bean", "", "showCurrMonth", "(Landroid/content/Context;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)V", "", "year", "month", "day", "color", "text", "getSchemeCalendar", "(IIIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "initData", "()V", "queryMenstruationSetting", "execToDevice", "menstruationBean", "saveMenstruationSetting", "(Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)V", "d", "", "check", "addMenstruationData", "(Landroid/content/Context;Lcom/oudmon/qc_utils/date/DateUtil;ZLcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/MenstruationRepository;", "", "b", "Ljava/util/List;", "getDuringList", "()Ljava/util/List;", "setDuringList", "(Ljava/util/List;)V", "duringList", "c", "getCycleList", "setCycleList", "cycleList", "getAlarmList", "setAlarmList", "alarmList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel$MenstruationSettingUI;", "e", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel$MenstruationShowUI;", "f", "_uiShowState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiShowState", "uiShowState", "MenstruationSettingUI", "MenstruationShowUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MenstruationViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MenstruationRepository repository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List duringList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List cycleList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List alarmList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData _uiShowState;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel$MenstruationSettingUI;", "", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "entity", "<init>", "(Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)V", "component1", "()Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "copy", "(Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;)Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel$MenstruationSettingUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "getEntity", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MenstruationSettingUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final MenstruationBean entity;

        public MenstruationSettingUI(@NotNull MenstruationBean entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            this.entity = entity;
        }

        public static /* synthetic */ MenstruationSettingUI copy$default(MenstruationSettingUI menstruationSettingUI, MenstruationBean menstruationBean, int i, Object obj) {
            if ((i & 1) != 0) {
                menstruationBean = menstruationSettingUI.entity;
            }
            return menstruationSettingUI.copy(menstruationBean);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MenstruationBean getEntity() {
            return this.entity;
        }

        @NotNull
        public final MenstruationSettingUI copy(@NotNull MenstruationBean entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            return new MenstruationSettingUI(entity);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MenstruationSettingUI) && Intrinsics.areEqual(this.entity, ((MenstruationSettingUI) other).entity);
        }

        @NotNull
        public final MenstruationBean getEntity() {
            return this.entity;
        }

        public int hashCode() {
            return this.entity.hashCode();
        }

        @NotNull
        public String toString() {
            return "MenstruationSettingUI(entity=" + this.entity + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel$MenstruationShowUI;", "", "", "comeOrGo", "", "", "Lcom/haibin/calendarview/Calendar;", "map", "<init>", "(ZLjava/util/Map;)V", "component1", "()Z", "component2", "()Ljava/util/Map;", "copy", "(ZLjava/util/Map;)Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel$MenstruationShowUI;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getComeOrGo", "b", "Ljava/util/Map;", "getMap", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MenstruationShowUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean comeOrGo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Map map;

        public MenstruationShowUI(boolean z, @NotNull Map<String, Calendar> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.comeOrGo = z;
            this.map = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MenstruationShowUI copy$default(MenstruationShowUI menstruationShowUI, boolean z, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                z = menstruationShowUI.comeOrGo;
            }
            if ((i & 2) != 0) {
                map = menstruationShowUI.map;
            }
            return menstruationShowUI.copy(z, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getComeOrGo() {
            return this.comeOrGo;
        }

        @NotNull
        public final Map<String, Calendar> component2() {
            return this.map;
        }

        @NotNull
        public final MenstruationShowUI copy(boolean comeOrGo, @NotNull Map<String, Calendar> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            return new MenstruationShowUI(comeOrGo, map);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MenstruationShowUI)) {
                return false;
            }
            MenstruationShowUI menstruationShowUI = (MenstruationShowUI) other;
            return this.comeOrGo == menstruationShowUI.comeOrGo && Intrinsics.areEqual(this.map, menstruationShowUI.map);
        }

        public final boolean getComeOrGo() {
            return this.comeOrGo;
        }

        @NotNull
        public final Map<String, Calendar> getMap() {
            return this.map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.comeOrGo;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + this.map.hashCode();
        }

        @NotNull
        public String toString() {
            return "MenstruationShowUI(comeOrGo=" + this.comeOrGo + ", map=" + this.map + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel$execToDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel$execToDevice$1", f = "MenstruationViewModel.kt", i = {}, l = {68, 69}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09791(Continuation<? super C09791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MenstruationViewModel.this.new C09791(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MenstruationRepository menstruationRepository = MenstruationViewModel.this.repository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = menstruationRepository.getMenstruationSetting(deviceAddressNoClear, this);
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
            final MenstruationViewModel menstruationViewModel = MenstruationViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel.execToDevice.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((MenstruationBean) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable MenstruationBean menstruationBean, @NotNull Continuation<? super Unit> continuation) {
                    MenstruationEntity menstruationEntityQueryMaxStartTime;
                    if (menstruationBean != null && (menstruationEntityQueryMaxStartTime = menstruationViewModel.repository.queryMaxStartTime()) != null) {
                        DateUtil dateUtil = new DateUtil(menstruationEntityQueryMaxStartTime.getStartTime(), true);
                        DateUtil dateUtil2 = new DateUtil(menstruationEntityQueryMaxStartTime.getEndTime(), true);
                        int iDaysBetweenMe = new DateUtil().daysBetweenMe(dateUtil);
                        int iDaysBetweenMe2 = new DateUtil().daysBetweenMe(dateUtil2);
                        XLog.i("-----" + menstruationBean.getMenstruationAlarm());
                        CommandHandle.getInstance().executeReqCmdNoCallback(new MenstruationReq(true, menstruationBean.getDuring(), menstruationBean.getCycle(), iDaysBetweenMe, iDaysBetweenMe2, menstruationBean.getMenstruationAlarm(), menstruationBean.getAlarm1(), menstruationBean.getAlarm2(), menstruationBean.getAlarmMin() / 60, menstruationBean.getAlarmMin() % 60));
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
            return ((C09791) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel$queryMenstruationSetting$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel$queryMenstruationSetting$1", f = "MenstruationViewModel.kt", i = {}, l = {58, 59}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09801(Continuation<? super C09801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MenstruationViewModel.this.new C09801(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MenstruationRepository menstruationRepository = MenstruationViewModel.this.repository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = menstruationRepository.getMenstruationSetting(deviceAddressNoClear, this);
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
            final MenstruationViewModel menstruationViewModel = MenstruationViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel.queryMenstruationSetting.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((MenstruationBean) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable MenstruationBean menstruationBean, @NotNull Continuation<? super Unit> continuation) {
                    menstruationViewModel._uiState.postValue(menstruationBean != null ? new MenstruationSettingUI(menstruationBean) : null);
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
            return ((C09801) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public MenstruationViewModel(@NotNull MenstruationRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.duringList = new ArrayList();
        this.cycleList = new ArrayList();
        this.alarmList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._uiShowState = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Calendar getSchemeCalendar(int year, int month, int day, int color, String text) {
        Calendar calendar = new Calendar();
        calendar.setYear(year);
        calendar.setMonth(month);
        calendar.setDay(day);
        calendar.setSchemeColor(color);
        calendar.setScheme(text);
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCurrMonth(Context context, Map<String, Calendar> map, DateUtil lastAuntDate, MenstruationBean bean) {
        int cycle = bean.getCycle();
        int during = bean.getDuring();
        int i = 0;
        while (i < 36) {
            int i2 = i + 1;
            new DateUtil(lastAuntDate.getTimestamp(), false).addDay(cycle * i2);
            new DateUtil().setDay(1);
            DateUtil dateUtil = new DateUtil(lastAuntDate.getTimestamp(), false);
            dateUtil.addDay(i * cycle);
            dateUtil.addDay(-19);
            for (int i3 = 0; i3 < 10; i3++) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_1), "1").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                map.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_1), "1"));
                dateUtil.addDay(1);
            }
            i = i2;
        }
        int i4 = 0;
        while (i4 < 36) {
            DateUtil dateUtil2 = new DateUtil(lastAuntDate.getTimestamp(), false);
            i4++;
            dateUtil2.addDay(cycle * i4);
            for (int i5 = 0; i5 < during; i5++) {
                String string2 = getSchemeCalendar(dateUtil2.getYear(), dateUtil2.getMonth(), dateUtil2.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_2), "3").toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                map.put(string2, getSchemeCalendar(dateUtil2.getYear(), dateUtil2.getMonth(), dateUtil2.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_2), "3"));
                dateUtil2.addDay(1);
            }
        }
    }

    public final void addMenstruationData(@NotNull final Context context, @NotNull final DateUtil d, final boolean check, @NotNull final MenstruationBean bean) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(bean, "bean");
        ThreadUtils.postDelay(new ThreadUtils.TimeTask() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel.addMenstruationData.1
            @Override // com.oudmon.ble.base.util.ThreadUtils.TimeTask
            public void task() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean zAddMenstruationData = MenstruationViewModel.this.repository.addMenstruationData(d, check, bean);
                List<DateUtil> listLoadMonthData = MenstruationViewModel.this.repository.loadMonthData(d.getYear(), d.getMonth());
                MenstruationEntity menstruationEntityQueryMaxStartTime = MenstruationViewModel.this.repository.queryMaxStartTime();
                if (menstruationEntityQueryMaxStartTime != null) {
                    MenstruationViewModel.this.showCurrMonth(context, linkedHashMap, new DateUtil(menstruationEntityQueryMaxStartTime.getStartTime(), true), bean);
                }
                List<DateUtil> listLoadPreData = MenstruationViewModel.this.repository.loadPreData();
                if (listLoadPreData != null && !listLoadPreData.isEmpty()) {
                    int size = listLoadPreData.size();
                    for (int i = 0; i < size; i++) {
                        DateUtil dateUtil = listLoadPreData.get(i);
                        String string = MenstruationViewModel.this.getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_1), "1").toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        linkedHashMap.put(string, MenstruationViewModel.this.getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_1), "1"));
                    }
                }
                if (listLoadMonthData != null && !listLoadMonthData.isEmpty()) {
                    int size2 = listLoadMonthData.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        DateUtil dateUtil2 = listLoadMonthData.get(i2);
                        String string2 = MenstruationViewModel.this.getSchemeCalendar(dateUtil2.getYear(), dateUtil2.getMonth(), dateUtil2.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_2), "3").toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        linkedHashMap.put(string2, MenstruationViewModel.this.getSchemeCalendar(dateUtil2.getYear(), dateUtil2.getMonth(), dateUtil2.getDay(), SkinCompatResources.getColor(context, R.color.menstruation_show_2), "3"));
                    }
                }
                MenstruationViewModel.this._uiShowState.postValue(new MenstruationShowUI(zAddMenstruationData, linkedHashMap));
            }
        }, 100L);
    }

    public final void execToDevice() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09791(null), 3, null);
    }

    @NotNull
    public final List<String> getAlarmList() {
        return this.alarmList;
    }

    @NotNull
    public final List<String> getCycleList() {
        return this.cycleList;
    }

    @NotNull
    public final List<String> getDuringList() {
        return this.duringList;
    }

    @NotNull
    public final LiveData<MenstruationShowUI> getUiShowState() {
        return this._uiShowState;
    }

    @NotNull
    public final LiveData<MenstruationSettingUI> getUiState() {
        return this._uiState;
    }

    public final void initData() {
        this.alarmList.clear();
        for (int i = 1; i < 4; i++) {
            this.alarmList.add(String.valueOf(i));
        }
        for (int i2 = 2; i2 < 11; i2++) {
            this.duringList.add(String.valueOf(i2));
        }
        for (int i3 = 20; i3 < 91; i3++) {
            this.cycleList.add(String.valueOf(i3));
        }
    }

    public final void queryMenstruationSetting() {
        launchOnUI(new C09801(null));
    }

    public final void saveMenstruationSetting(@NotNull MenstruationBean menstruationBean) {
        Intrinsics.checkNotNullParameter(menstruationBean, "menstruationBean");
        this.repository.addMenstruationFromLastTime(menstruationBean);
    }

    public final void setAlarmList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.alarmList = list;
    }

    public final void setCycleList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cycleList = list;
    }

    public final void setDuringList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.duringList = list;
    }
}
