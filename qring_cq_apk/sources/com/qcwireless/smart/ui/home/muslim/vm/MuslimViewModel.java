package com.qcwireless.smart.ui.home.muslim.vm;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.batoulapps.adhan2.CalculationMethod;
import com.batoulapps.adhan2.CalculationParameters;
import com.batoulapps.adhan2.Coordinates;
import com.batoulapps.adhan2.Madhab;
import com.batoulapps.adhan2.PrayerTimes;
import com.batoulapps.adhan2.data.DateComponents;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.req.MuslimRemindReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimRemindRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.dialog.bean.WeekRepeat;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimV2Repository;
import com.qcwireless.smart.ui.home.muslim.bean.QuranChapter;
import com.qcwireless.smart.ui.home.muslim.bean.QuranChapterModel;
import com.qcwireless.smart.ui.home.muslim.bean.TimerCmdBean;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
import com.realsil.sdk.bbpro.internal.BaseConnectionManager;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import com.squareup.moshi.JsonAdapter;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.datetime.Instant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\r¢\u0006\u0004\b&\u0010\u0017J\r\u0010'\u001a\u00020\u0015¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0015¢\u0006\u0004\b)\u0010(J\u0015\u0010+\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\b¢\u0006\u0004\b+\u0010 J\u001d\u0010.\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b022\u0006\u00101\u001a\u000200¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u00152\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00152\u0006\u00106\u001a\u000205¢\u0006\u0004\b9\u00108J\r\u0010:\u001a\u00020\u0015¢\u0006\u0004\b:\u0010(J\r\u0010;\u001a\u00020\u0015¢\u0006\u0004\b;\u0010(J\u0015\u0010<\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0015¢\u0006\u0004\b>\u0010(J\u001d\u0010A\u001a\u00020\u00152\u0006\u0010@\u001a\u00020?2\u0006\u0010%\u001a\u00020\r¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0015¢\u0006\u0004\bC\u0010(J\u0015\u0010E\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u0012¢\u0006\u0004\bE\u0010=J\u001d\u0010H\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u00122\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u00122\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bJ\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020F0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR#\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0Q0X8\u0006¢\u0006\f\n\u0004\b\\\u0010Z\u001a\u0004\b]\u0010^R#\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0Q0X8\u0006¢\u0006\f\n\u0004\b`\u0010Z\u001a\u0004\ba\u0010^R#\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0Q0X8\u0006¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010^R#\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0Q0X8\u0006¢\u0006\f\n\u0004\bg\u0010Z\u001a\u0004\bh\u0010^R\u001f\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0X8\u0006¢\u0006\f\n\u0004\bj\u0010Z\u001a\u0004\bk\u0010^R\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020\r0X8\u0006¢\u0006\f\n\u0004\bm\u0010Z\u001a\u0004\bn\u0010^R#\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0p0X8\u0006¢\u0006\f\n\u0004\bq\u0010Z\u001a\u0004\br\u0010^R\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020\r0X8\u0006¢\u0006\f\n\u0004\bt\u0010Z\u001a\u0004\bu\u0010^R(\u0010{\u001a\b\u0012\u0004\u0012\u00020\r0X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010Z\u001a\u0004\bx\u0010^\"\u0004\by\u0010zR*\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010Z\u001a\u0004\b}\u0010^\"\u0004\b~\u0010zR \u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\r0X8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010Z\u001a\u0005\b\u0081\u0001\u0010^R\u0018\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0084\u0001R!\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010Q8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010T\u001a\u0005\b\u0088\u0001\u0010VR\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020F0\u008e\u00018F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "muslimV2Repository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;)V", "", "start", "end", "gap", "week", "", "isOpen", "Lcom/oudmon/ble/base/communication/req/MuslimRemindReq;", "getSedentaryInput", "(IIIIZ)Lcom/oudmon/ble/base/communication/req/MuslimRemindReq;", "", "uuid", "isRemind", "", "updateRemindStatus", "(Ljava/lang/String;Z)V", "", "latitude", "longitude", "isForceReset", "calculateWorshipTime", "(DDZ)V", "index", "queryTodayWorshipTimeByIndex", "(I)V", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "item", "updateWorshipTime", "(Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;)V", "isCollection", "updateQuranCollectionStatus", "queryAllWorshipTimesHasData", "()V", "queryAllWorshipTimesAndInsert", "tempIndex", "readTimerFromCmd", "algorithmIndex", "arsAlgorithmIndex", "realCalculateWorshipTime", "(II)V", "", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "Lkotlin/Pair;", "timeMillisecondsToHourAndMinute", "(J)Lkotlin/Pair;", "Landroid/content/Context;", "context", "insertAssetsAnlaNameToDb", "(Landroid/content/Context;)V", "insertAssetsQuranToDb", "queryAllQuranByType", "getCollectionsByTimeDesc", "queryQuranByUuid", "(Ljava/lang/String;)V", "queryAllAnlaName", "Lcom/qcwireless/smart/ui/base/repository/entity/AnlaNameEntity;", "model", "updateCollectionStatus", "(Lcom/qcwireless/smart/ui/base/repository/entity/AnlaNameEntity;Z)V", "queryAllAnlaNameCollection", "mac", "getMuslimRemindSetting", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "saveMuslimRemind", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "saveMuslimRemindNoCmd", "a", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "getMuslimV2Repository", "()Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "", "Lcom/qcwireless/smart/base/dialog/bean/WeekRepeat;", "c", "Ljava/util/List;", "getWeekList", "()Ljava/util/List;", "weekList", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "e", "getAnlaNaleListLD", "()Landroidx/lifecycle/MutableLiveData;", "anlaNaleListLD", "f", "getAnlaNaleCollectionListLD", "anlaNaleCollectionListLD", "Lcom/qcwireless/smart/ui/base/repository/entity/QuranEntity;", "g", "getChapterListLD", "chapterListLD", "h", "getChapterCollectionListLD", "chapterCollectionListLD", "i", "getChapterDetailLD", "chapterDetailLD", "j", "getQuranCollectionLD", "quranCollectionLD", "", "k", "getWorshipTimesLD", "worshipTimesLD", "l", "getNoWorshipTimesLD", "noWorshipTimesLD", "m", "getWorshipTimeCalculateSuccessLD", "setWorshipTimeCalculateSuccessLD", "(Landroidx/lifecycle/MutableLiveData;)V", "worshipTimeCalculateSuccessLD", "n", "getOneWorshipTimeLD", "setOneWorshipTimeLD", "oneWorshipTimeLD", "o", "getUpdateWorshipTimeLD", "updateWorshipTimeLD", "p", "D", "q", "Lcom/qcwireless/smart/ui/home/muslim/bean/TimerCmdBean;", "r", "getTimerCmdList", "timerCmdList", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "s", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "readTimerQueue", "Landroidx/lifecycle/LiveData;", "getUiStatue", "()Landroidx/lifecycle/LiveData;", "uiStatue", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MuslimViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MuslimV2Repository muslimV2Repository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List weekList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData anlaNaleListLD;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData anlaNaleCollectionListLD;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableLiveData chapterListLD;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData chapterCollectionListLD;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MutableLiveData chapterDetailLD;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MutableLiveData quranCollectionLD;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final MutableLiveData worshipTimesLD;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final MutableLiveData noWorshipTimesLD;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public MutableLiveData worshipTimeCalculateSuccessLD;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public MutableLiveData oneWorshipTimeLD;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final MutableLiveData updateWorshipTimeLD;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public double latitude;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public double longitude;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final List timerCmdList;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final ConcurrentLinkedQueue readTimerQueue;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$calculateWorshipTime$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$calculateWorshipTime$1", f = "MuslimViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentDay;
        final /* synthetic */ boolean $isForceReset;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MuslimViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, MuslimViewModel muslimViewModel, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isForceReset = z;
            this.this$0 = muslimViewModel;
            this.$currentDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isForceReset, this.this$0, this.$currentDay, continuation);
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
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new MuslimViewModel$calculateWorshipTime$1$list$1(this.this$0, this.$currentDay, null), 3, null);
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
            if (((List) obj).isEmpty() || this.$isForceReset) {
                this.this$0.readTimerQueue.clear();
                for (int i2 = 0; i2 < 6; i2++) {
                    this.this$0.readTimerQueue.add(Boxing.boxInt(i2));
                }
                Integer num = (Integer) this.this$0.readTimerQueue.poll();
                if (num != null) {
                    this.this$0.readTimerFromCmd(num.intValue());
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$getCollectionsByTimeDesc$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$getCollectionsByTimeDesc$1", f = "MuslimViewModel.kt", i = {}, l = {478}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C09891(Continuation<? super C09891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C09891(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            MutableLiveData<List<QuranEntity>> mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableLiveData<List<QuranEntity>> chapterCollectionListLD = MuslimViewModel.this.getChapterCollectionListLD();
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                this.L$0 = chapterCollectionListLD;
                this.label = 1;
                Object collectionsByTimeDesc = muslimV2Repository.getCollectionsByTimeDesc(this);
                if (collectionsByTimeDesc == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = chapterCollectionListLD;
                obj = collectionsByTimeDesc;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableLiveData.postValue(CollectionsKt.toMutableList((Collection) obj));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09891) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$getMuslimRemindSetting$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$getMuslimRemindSetting$1", f = "MuslimViewModel.kt", i = {}, l = {BaseConnectionManager.STATE_DATA_SYNC_PROCESSING, BaseConnectionManager.STATE_DATA_SYNC_PROCESSING}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$getMuslimRemindSetting$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "device", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "emit", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C03091<T> implements FlowCollector {
            public final /* synthetic */ MuslimViewModel a;

            public C03091(MuslimViewModel muslimViewModel) {
                this.a = muslimViewModel;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$1$lambda$0(DeviceSetting deviceSetting, MutableLiveData this_run, MuslimRemindRsp muslimRemindRsp) {
                Intrinsics.checkNotNullParameter(this_run, "$this_run");
                XLog.i("设备返回：" + muslimRemindRsp);
                if (deviceSetting != null) {
                    deviceSetting.setPrayRemindSwitch(muslimRemindRsp.isSwitchOpen());
                    deviceSetting.setPrayStart((muslimRemindRsp.getStartHour() * 60) + muslimRemindRsp.getStartMinute());
                    deviceSetting.setPrayEnd((muslimRemindRsp.getEndHour() * 60) + muslimRemindRsp.getEndMinute());
                    deviceSetting.setPrayDuring(muslimRemindRsp.getCycleTime());
                    deviceSetting.setPrayWeek(muslimRemindRsp.getWeekDay());
                    this_run.postValue(deviceSetting);
                    return;
                }
                DeviceSetting deviceSetting2 = new DeviceSetting(false, false, false, false, 0, 0, 0, false, false, 0, 0, 0, 0, false, false, false, false, 0, 0, 0, 0, false, false, 0, 0, null, 0, false, 0, 0, 0, 0, false, 0, 0, 0, 0, false, 0, null, null, 0, 0, 0, false, false, false, false, false, false, false, 0, 0, 0, 0, 0, 0, -1, 33554431, null);
                deviceSetting2.setPrayRemindSwitch(muslimRemindRsp.isSwitchOpen());
                deviceSetting2.setPrayStart((muslimRemindRsp.getStartHour() * 60) + muslimRemindRsp.getStartMinute());
                deviceSetting2.setPrayEnd((muslimRemindRsp.getEndHour() * 60) + muslimRemindRsp.getEndMinute());
                deviceSetting2.setPrayDuring(muslimRemindRsp.getCycleTime());
                deviceSetting2.setPrayWeek(muslimRemindRsp.getWeekDay());
                this_run.postValue(deviceSetting);
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DeviceSetting) obj, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable final DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                final MutableLiveData mutableLiveData = this.a._uiState;
                CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(true), new ICommandResponse() { // from class: com.qcwireless.smart.ui.home.muslim.vm.a
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        MuslimViewModel.C09901.C03091.emit$lambda$1$lambda$0(deviceSetting, mutableLiveData, (MuslimRemindRsp) baseRspCmd);
                    }
                });
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09901(String str, Continuation<? super C09901> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C09901(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = MuslimViewModel.this.deviceSettingRepository;
                String str = this.$mac;
                this.label = 1;
                obj = deviceSettingRepository.getDeviceSetting(str, this);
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
            C03091 c03091 = new C03091(MuslimViewModel.this);
            this.label = 2;
            if (((Flow) obj).collect(c03091, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09901) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$insertAssetsAnlaNameToDb$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$insertAssetsAnlaNameToDb$1", f = "MuslimViewModel.kt", i = {}, l = {402, 405, 424}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMuslimViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$insertAssetsAnlaNameToDb$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,596:1\n1#2:597\n42#3,2:598\n1863#4,2:600\n*S KotlinDebug\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$insertAssetsAnlaNameToDb$1\n*L\n410#1:598,2\n412#1:600,2\n*E\n"})
    public static final class C09911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09911(Context context, Continuation<? super C09911> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09911 c09911 = MuslimViewModel.this.new C09911(this.$context, continuation);
            c09911.L$0 = obj;
            return c09911;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[LOOP:0: B:30:0x00c2->B:32:0x00c8, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0103  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 286
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel.C09911.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09911) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$insertAssetsQuranToDb$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$insertAssetsQuranToDb$1", f = "MuslimViewModel.kt", i = {}, l = {437, 461}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMuslimViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$insertAssetsQuranToDb$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,596:1\n1#2:597\n99#3:598\n33#4:599\n85#4:600\n1863#5,2:601\n*S KotlinDebug\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$insertAssetsQuranToDb$1\n*L\n445#1:598\n445#1:599\n445#1:600\n448#1:601,2\n*E\n"})
    public static final class C09921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MuslimViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09921(Context context, MuslimViewModel muslimViewModel, Continuation<? super C09921> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = muslimViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09921 c09921 = new C09921(this.$context, this.this$0, continuation);
            c09921.L$0 = obj;
            return c09921;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objAwait;
            List<QuranChapter> quran;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new MuslimViewModel$insertAssetsQuranToDb$1$result$1(this.this$0, null), 3, null);
                this.label = 1;
                objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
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
                objAwait = obj;
            }
            if (((List) objAwait).isEmpty()) {
                InputStream inputStreamOpen = this.$context.getAssets().open("quran.json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<QuranChapterModel>() { // from class: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$insertAssetsQuranToDb$1$invokeSuspend$$inlined$fromJson$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                    QuranChapterModel quranChapterModel = (QuranChapterModel) jsonAdapterAdapter.fromJson(text);
                    ArrayList arrayList = new ArrayList();
                    if (quranChapterModel != null && (quran = quranChapterModel.getQuran()) != null) {
                        for (QuranChapter quranChapter : quran) {
                            String string = UUID.randomUUID().toString();
                            String json = MoshiUtilsKt.toJson(quranChapter.getChapterTitle());
                            String json2 = MoshiUtilsKt.toJson(quranChapter.getChapterListChinese());
                            String json3 = MoshiUtilsKt.toJson(quranChapter.getChapterListArabic());
                            String json4 = MoshiUtilsKt.toJson(quranChapter.getChapterListEnglish());
                            Intrinsics.checkNotNull(string);
                            arrayList.add(new QuranEntity(string, json, 0, json2, json4, json3, false, 0L, 192, null));
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        MuslimV2Repository muslimV2Repository = this.this$0.getMuslimV2Repository();
                        this.label = 2;
                        if (muslimV2Repository.insertQuranList(arrayList, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } finally {
                }
            } else {
                XLog.i("已存在，无需新建");
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09921) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllAnlaName$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllAnlaName$1", f = "MuslimViewModel.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMuslimViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$queryAllAnlaName$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,596:1\n1010#2,2:597\n*S KotlinDebug\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$queryAllAnlaName$1\n*L\n492#1:597,2\n*E\n"})
    public static final class C09931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09931(Continuation<? super C09931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C09931(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                this.label = 1;
                obj = muslimV2Repository.queryAllAnlaName(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<AnlaNameEntity> mutableList = CollectionsKt.toMutableList((Collection) obj);
            if (mutableList.size() > 1) {
                CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllAnlaName$1$invokeSuspend$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(Integer.parseInt(((AnlaNameEntity) t).getIndex())), Integer.valueOf(Integer.parseInt(((AnlaNameEntity) t2).getIndex())));
                    }
                });
            }
            MuslimViewModel.this.getAnlaNaleListLD().postValue(mutableList);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09931) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllAnlaNameCollection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllAnlaNameCollection$1", f = "MuslimViewModel.kt", i = {}, l = {BDLocation.TypeServerCheckKeyError}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMuslimViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$queryAllAnlaNameCollection$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,596:1\n1010#2,2:597\n*S KotlinDebug\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$queryAllAnlaNameCollection$1\n*L\n506#1:597,2\n*E\n"})
    public static final class C09941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09941(Continuation<? super C09941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C09941(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                this.label = 1;
                obj = muslimV2Repository.queryAllCollectionAnla(true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<AnlaNameEntity> mutableList = CollectionsKt.toMutableList((Collection) obj);
            if (mutableList.size() > 1) {
                CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllAnlaNameCollection$1$invokeSuspend$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(Integer.parseInt(((AnlaNameEntity) t).getIndex())), Integer.valueOf(Integer.parseInt(((AnlaNameEntity) t2).getIndex())));
                    }
                });
            }
            MuslimViewModel.this.getAnlaNaleCollectionListLD().postValue(mutableList);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09941) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllQuranByType$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllQuranByType$1", f = "MuslimViewModel.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C09951(Continuation<? super C09951> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C09951(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            MutableLiveData<List<QuranEntity>> mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableLiveData<List<QuranEntity>> chapterListLD = MuslimViewModel.this.getChapterListLD();
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                this.L$0 = chapterListLD;
                this.label = 1;
                Object objQueryAllQuranByType = muslimV2Repository.queryAllQuranByType(0, this);
                if (objQueryAllQuranByType == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = chapterListLD;
                obj = objQueryAllQuranByType;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableLiveData.postValue(CollectionsKt.toMutableList((Collection) obj));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09951) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllWorshipTimesAndInsert$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllWorshipTimesAndInsert$1", f = "MuslimViewModel.kt", i = {}, l = {GattError.GATT_SERVICE_STARTED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C09961(Continuation<? super C09961> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09961 c09961 = MuslimViewModel.this.new C09961(continuation);
            c09961.L$0 = obj;
            return c09961;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new MuslimViewModel$queryAllWorshipTimesAndInsert$1$allTimes$1(MuslimViewModel.this, new DateUtil().getY_M_D(), null), 3, null);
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
            List<WorshipTimeEntity> list = (List) obj;
            if (list.isEmpty()) {
                MuslimViewModel.this.getNoWorshipTimesLD().postValue(Boxing.boxBoolean(true));
            } else {
                MuslimViewModel.this.getWorshipTimesLD().postValue(list);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09961) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllWorshipTimesHasData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllWorshipTimesHasData$1", f = "MuslimViewModel.kt", i = {}, l = {GattError.GATT_DB_FULL}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C09971(Continuation<? super C09971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09971 c09971 = MuslimViewModel.this.new C09971(continuation);
            c09971.L$0 = obj;
            return c09971;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new MuslimViewModel$queryAllWorshipTimesHasData$1$allTimes$1(MuslimViewModel.this, new DateUtil().getY_M_D(), null), 3, null);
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
            MuslimViewModel.this.getWorshipTimesLD().postValue((List) obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09971) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryQuranByUuid$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryQuranByUuid$1", f = "MuslimViewModel.kt", i = {}, l = {485}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uuid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09981(String str, Continuation<? super C09981> continuation) {
            super(2, continuation);
            this.$uuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C09981(this.$uuid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            MutableLiveData mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableLiveData<QuranEntity> chapterDetailLD = MuslimViewModel.this.getChapterDetailLD();
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                String str = this.$uuid;
                this.L$0 = chapterDetailLD;
                this.label = 1;
                Object objQueryQuranByUuid = muslimV2Repository.queryQuranByUuid(str, this);
                if (objQueryQuranByUuid == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = chapterDetailLD;
                obj = objQueryQuranByUuid;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableLiveData.postValue(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09981) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryTodayWorshipTimeByIndex$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryTodayWorshipTimeByIndex$1", f = "MuslimViewModel.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentDay;
        final /* synthetic */ int $index;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09991(int i, String str, Continuation<? super C09991> continuation) {
            super(2, continuation);
            this.$index = i;
            this.$currentDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09991 c09991 = MuslimViewModel.this.new C09991(this.$index, this.$currentDay, continuation);
            c09991.L$0 = obj;
            return c09991;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new MuslimViewModel$queryTodayWorshipTimeByIndex$1$list$1(MuslimViewModel.this, this.$currentDay, null), 3, null);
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
            MuslimViewModel.this.getOneWorshipTimeLD().postValue(CollectionsKt.getOrNull((List) obj, this.$index));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09991) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$readTimerFromCmd$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$readTimerFromCmd$1", f = "MuslimViewModel.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $tempIndex;
        int label;
        final /* synthetic */ MuslimViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10001(int i, MuslimViewModel muslimViewModel, Continuation<? super C10001> continuation) {
            super(2, continuation);
            this.$tempIndex = i;
            this.this$0 = muslimViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(final MuslimViewModel muslimViewModel, MuslimRemindRsp muslimRemindRsp) {
            XLog.i("开关状态：" + muslimRemindRsp.getTimerIndex() + "," + muslimRemindRsp.getTimerEnable());
            muslimViewModel.getTimerCmdList().add(new TimerCmdBean(muslimRemindRsp.getTimerEnable() != 0, muslimRemindRsp.getOffsetTime(), muslimRemindRsp.getAdvanceTime()));
            if (muslimViewModel.readTimerQueue.isEmpty()) {
                CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(), new ICommandResponse() { // from class: com.qcwireless.smart.ui.home.muslim.vm.c
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        MuslimViewModel.C10001.invokeSuspend$lambda$2$lambda$1(muslimViewModel, (MuslimRemindRsp) baseRspCmd);
                    }
                });
                return;
            }
            Integer num = (Integer) muslimViewModel.readTimerQueue.poll();
            if (num != null) {
                muslimViewModel.readTimerFromCmd(num.intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2$lambda$1(MuslimViewModel muslimViewModel, MuslimRemindRsp muslimRemindRsp) {
            muslimViewModel.realCalculateWorshipTime(muslimRemindRsp.getAlgorithmIndex(), muslimRemindRsp.getAsrAlgorithmIndex());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C10001(this.$tempIndex, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CommandHandle commandHandle = CommandHandle.getInstance();
            MuslimRemindReq muslimRemindReq = new MuslimRemindReq(true, this.$tempIndex);
            final MuslimViewModel muslimViewModel = this.this$0;
            commandHandle.executeReqCmd(muslimRemindReq, new ICommandResponse() { // from class: com.qcwireless.smart.ui.home.muslim.vm.b
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    MuslimViewModel.C10001.invokeSuspend$lambda$2(muslimViewModel, (MuslimRemindRsp) baseRspCmd);
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10001) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$realCalculateWorshipTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$realCalculateWorshipTime$1", f = "MuslimViewModel.kt", i = {0, 0, 1}, l = {361, 363}, m = "invokeSuspend", n = {"$this$launch", "listTime", "listTime"}, s = {"L$0", "L$1", "L$0"})
    @SourceDebugExtension({"SMAP\nMuslimViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$realCalculateWorshipTime$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,596:1\n1872#2,3:597\n*S KotlinDebug\n*F\n+ 1 MuslimViewModel.kt\ncom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel$realCalculateWorshipTime$1\n*L\n366#1:597,3\n*E\n"})
    public static final class C10011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Instant $asr;
        final /* synthetic */ Instant $dhuhr;
        final /* synthetic */ Instant $fajr;
        final /* synthetic */ SimpleDateFormat $formatter;
        final /* synthetic */ Instant $isha;
        final /* synthetic */ Instant $maghrib;
        final /* synthetic */ Instant $sunrise;
        final /* synthetic */ DateUtil $today;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$realCalculateWorshipTime$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$realCalculateWorshipTime$1$1", f = "MuslimViewModel.kt", i = {}, l = {361}, m = "invokeSuspend", n = {}, s = {})
        public static final class C03101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
            int label;

            public C03101(Continuation<? super C03101> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C03101(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MuslimV2Repository getInstance = MuslimV2Repository.INSTANCE.getGetInstance();
                    this.label = 1;
                    obj = getInstance.deleteAllWorshipTime(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Integer> continuation) {
                return ((C03101) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$realCalculateWorshipTime$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$realCalculateWorshipTime$1$2", f = "MuslimViewModel.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<WorshipTimeEntity> $listTime;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(List<WorshipTimeEntity> list, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$listTime = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.$listTime, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MuslimV2Repository getInstance = MuslimV2Repository.INSTANCE.getGetInstance();
                    List<WorshipTimeEntity> list = this.$listTime;
                    this.label = 1;
                    if (getInstance.insertWorshipList(list, this) == coroutine_suspended) {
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
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10011(Instant instant, DateUtil dateUtil, SimpleDateFormat simpleDateFormat, Instant instant2, Instant instant3, Instant instant4, Instant instant5, Instant instant6, Continuation<? super C10011> continuation) {
            super(2, continuation);
            this.$fajr = instant;
            this.$today = dateUtil;
            this.$formatter = simpleDateFormat;
            this.$sunrise = instant2;
            this.$dhuhr = instant3;
            this.$asr = instant4;
            this.$maghrib = instant5;
            this.$isha = instant6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C10011 c10011 = MuslimViewModel.this.new C10011(this.$fajr, this.$today, this.$formatter, this.$sunrise, this.$dhuhr, this.$asr, this.$maghrib, this.$isha, continuation);
            c10011.L$0 = obj;
            return c10011;
        }

        /* JADX WARN: Removed duplicated region for block: B:105:0x0603  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x063b A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r24) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1616
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel.C10011.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10011) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$saveMuslimRemind$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$saveMuslimRemind$1", f = "MuslimViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        final /* synthetic */ DeviceSetting $setting;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10021(String str, DeviceSetting deviceSetting, Continuation<? super C10021> continuation) {
            super(2, continuation);
            this.$mac = str;
            this.$setting = deviceSetting;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(MuslimRemindRsp muslimRemindRsp) {
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C10021(this.$mac, this.$setting, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MuslimViewModel.this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(this.$mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(this.$setting)));
            CommandHandle.getInstance().executeReqCmd(MuslimViewModel.this.getSedentaryInput(this.$setting.getPrayStart(), this.$setting.getPrayEnd(), this.$setting.getPrayDuring(), this.$setting.getPrayWeek(), this.$setting.getPrayRemindSwitch()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.home.muslim.vm.e
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    MuslimViewModel.C10021.invokeSuspend$lambda$0((MuslimRemindRsp) baseRspCmd);
                }
            });
            MuslimViewModel.this._uiState.postValue(this.$setting);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10021) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$saveMuslimRemindNoCmd$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$saveMuslimRemindNoCmd$1", f = "MuslimViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DeviceSetting $setting;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10031(DeviceSetting deviceSetting, Continuation<? super C10031> continuation) {
            super(2, continuation);
            this.$setting = deviceSetting;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C10031(this.$setting, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MuslimViewModel.this._uiState.postValue(this.$setting);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10031) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateCollectionStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateCollectionStatus$1", f = "MuslimViewModel.kt", i = {}, l = {499}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCollection;
        final /* synthetic */ AnlaNameEntity $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10041(AnlaNameEntity anlaNameEntity, boolean z, Continuation<? super C10041> continuation) {
            super(2, continuation);
            this.$model = anlaNameEntity;
            this.$isCollection = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C10041(this.$model, this.$isCollection, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                long createTime = this.$model.getCreateTime();
                boolean z = this.$isCollection;
                this.label = 1;
                if (muslimV2Repository.updateAnlaCollectionStatus(createTime, z, this) == coroutine_suspended) {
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
            return ((C10041) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateQuranCollectionStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateQuranCollectionStatus$1", f = "MuslimViewModel.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCollection;
        final /* synthetic */ String $uuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10051(String str, boolean z, Continuation<? super C10051> continuation) {
            super(2, continuation);
            this.$uuid = str;
            this.$isCollection = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C10051(this.$uuid, this.$isCollection, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                String str = this.$uuid;
                boolean z = this.$isCollection;
                this.label = 1;
                obj = muslimV2Repository.updateQuranCollectionStatus(str, z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Number) obj).intValue() != 0) {
                MuslimViewModel.this.getQuranCollectionLD().postValue(Boxing.boxBoolean(this.$isCollection));
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10051) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateRemindStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateRemindStatus$1", f = "MuslimViewModel.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRemind;
        final /* synthetic */ String $uuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10061(String str, boolean z, Continuation<? super C10061> continuation) {
            super(2, continuation);
            this.$uuid = str;
            this.$isRemind = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MuslimViewModel.this.new C10061(this.$uuid, this.$isRemind, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MuslimV2Repository muslimV2Repository = MuslimViewModel.this.getMuslimV2Repository();
                String str = this.$uuid;
                boolean z = this.$isRemind;
                this.label = 1;
                if (muslimV2Repository.updateRemindStatus(str, z, this) == coroutine_suspended) {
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
            return ((C10061) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateWorshipTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateWorshipTime$1", f = "MuslimViewModel.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorshipTimeEntity $item;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateWorshipTime$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$updateWorshipTime$1$1", f = "MuslimViewModel.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
        public static final class C03111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ WorshipTimeEntity $item;
            int label;
            final /* synthetic */ MuslimViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03111(MuslimViewModel muslimViewModel, WorshipTimeEntity worshipTimeEntity, Continuation<? super C03111> continuation) {
                super(2, continuation);
                this.this$0 = muslimViewModel;
                this.$item = worshipTimeEntity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C03111(this.this$0, this.$item, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MuslimV2Repository muslimV2Repository = this.this$0.getMuslimV2Repository();
                    WorshipTimeEntity worshipTimeEntity = this.$item;
                    this.label = 1;
                    if (muslimV2Repository.updateWorshipTime(worshipTimeEntity, this) == coroutine_suspended) {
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
                return ((C03111) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10071(WorshipTimeEntity worshipTimeEntity, Continuation<? super C10071> continuation) {
            super(2, continuation);
            this.$item = worshipTimeEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C10071 c10071 = MuslimViewModel.this.new C10071(this.$item, continuation);
            c10071.L$0 = obj;
            return c10071;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new C03111(MuslimViewModel.this, this.$item, null), 3, null);
                this.label = 1;
                if (deferredAsync$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MuslimViewModel.this.getUpdateWorshipTimeLD().postValue(Boxing.boxBoolean(true));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10071) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public MuslimViewModel(@NotNull DeviceSettingRepository deviceSettingRepository, @NotNull MuslimV2Repository muslimV2Repository) {
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        Intrinsics.checkNotNullParameter(muslimV2Repository, "muslimV2Repository");
        this.deviceSettingRepository = deviceSettingRepository;
        this.muslimV2Repository = muslimV2Repository;
        this.weekList = new ArrayList();
        this._uiState = new MutableLiveData();
        this.anlaNaleListLD = new MutableLiveData();
        this.anlaNaleCollectionListLD = new MutableLiveData();
        this.chapterListLD = new MutableLiveData();
        this.chapterCollectionListLD = new MutableLiveData();
        this.chapterDetailLD = new MutableLiveData();
        this.quranCollectionLD = new MutableLiveData();
        this.worshipTimesLD = new MutableLiveData();
        this.noWorshipTimesLD = new MutableLiveData();
        this.worshipTimeCalculateSuccessLD = new MutableLiveData();
        this.oneWorshipTimeLD = new MutableLiveData();
        this.updateWorshipTimeLD = new MutableLiveData();
        this.timerCmdList = new ArrayList();
        this.readTimerQueue = new ConcurrentLinkedQueue();
    }

    public static /* synthetic */ void calculateWorshipTime$default(MuslimViewModel muslimViewModel, double d, double d2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        muslimViewModel.calculateWorshipTime(d, d2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MuslimRemindReq getSedentaryInput(int start, int end, int gap, int week, boolean isOpen) {
        return new MuslimRemindReq(new StartEndTimeEntity(start / 60, start % 60, end / 60, end % 60), isOpen, (byte) week, gap);
    }

    public final void calculateWorshipTime(double latitude, double longitude, boolean isForceReset) {
        this.latitude = latitude;
        this.longitude = longitude;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(isForceReset, this, new DateUtil().getY_M_D(), null), 2, null);
    }

    @NotNull
    public final MutableLiveData<List<AnlaNameEntity>> getAnlaNaleCollectionListLD() {
        return this.anlaNaleCollectionListLD;
    }

    @NotNull
    public final MutableLiveData<List<AnlaNameEntity>> getAnlaNaleListLD() {
        return this.anlaNaleListLD;
    }

    @NotNull
    public final MutableLiveData<List<QuranEntity>> getChapterCollectionListLD() {
        return this.chapterCollectionListLD;
    }

    @NotNull
    public final MutableLiveData<QuranEntity> getChapterDetailLD() {
        return this.chapterDetailLD;
    }

    @NotNull
    public final MutableLiveData<List<QuranEntity>> getChapterListLD() {
        return this.chapterListLD;
    }

    public final void getCollectionsByTimeDesc() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09891(null), 2, null);
    }

    public final void getMuslimRemindSetting(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        launchOnUI(new C09901(mac, null));
    }

    @NotNull
    public final MuslimV2Repository getMuslimV2Repository() {
        return this.muslimV2Repository;
    }

    @NotNull
    public final MutableLiveData<Boolean> getNoWorshipTimesLD() {
        return this.noWorshipTimesLD;
    }

    @NotNull
    public final MutableLiveData<WorshipTimeEntity> getOneWorshipTimeLD() {
        return this.oneWorshipTimeLD;
    }

    @NotNull
    public final MutableLiveData<Boolean> getQuranCollectionLD() {
        return this.quranCollectionLD;
    }

    @NotNull
    public final List<TimerCmdBean> getTimerCmdList() {
        return this.timerCmdList;
    }

    @NotNull
    public final LiveData<DeviceSetting> getUiStatue() {
        return this._uiState;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUpdateWorshipTimeLD() {
        return this.updateWorshipTimeLD;
    }

    @NotNull
    public final List<WeekRepeat> getWeekList() {
        return this.weekList;
    }

    @NotNull
    public final MutableLiveData<Boolean> getWorshipTimeCalculateSuccessLD() {
        return this.worshipTimeCalculateSuccessLD;
    }

    @NotNull
    public final MutableLiveData<List<WorshipTimeEntity>> getWorshipTimesLD() {
        return this.worshipTimesLD;
    }

    public final void insertAssetsAnlaNameToDb(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09911(context, null), 2, null);
    }

    public final void insertAssetsQuranToDb(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09921(context, this, null), 2, null);
    }

    public final void queryAllAnlaName() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09931(null), 2, null);
    }

    public final void queryAllAnlaNameCollection() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09941(null), 2, null);
    }

    public final void queryAllQuranByType() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09951(null), 2, null);
    }

    public final void queryAllWorshipTimesAndInsert() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09961(null), 2, null);
    }

    public final void queryAllWorshipTimesHasData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09971(null), 2, null);
    }

    public final void queryQuranByUuid(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09981(uuid, null), 2, null);
    }

    public final void queryTodayWorshipTimeByIndex(int index) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09991(index, new DateUtil().getY_M_D(), null), 2, null);
    }

    public final void readTimerFromCmd(int tempIndex) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C10001(tempIndex, this, null), 2, null);
    }

    public final void realCalculateWorshipTime(int algorithmIndex, int arsAlgorithmIndex) {
        XLog.i("算法index：" + algorithmIndex + "," + arsAlgorithmIndex);
        DateUtil dateUtil = new DateUtil();
        Coordinates coordinates = new Coordinates(this.latitude, this.longitude);
        CalculationMethod calculationMethod = CalculationMethod.MUSLIM_WORLD_LEAGUE;
        CalculationParameters parameters = calculationMethod.getParameters();
        CalculationParameters calculationParametersCopy = parameters.copy((1007 & 1) != 0 ? parameters.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters.ishaInterval : 0, (1007 & 8) != 0 ? parameters.method : null, (1007 & 16) != 0 ? parameters.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters.highLatitudeRule : null, (1007 & 64) != 0 ? parameters.prayerAdjustments : null, (1007 & 128) != 0 ? parameters.methodAdjustments : null, (1007 & 256) != 0 ? parameters.rounding : null, (1007 & 512) != 0 ? parameters.shafaq : null);
        if (algorithmIndex == 1) {
            CalculationParameters parameters2 = CalculationMethod.OTHER.getParameters();
            parameters2.copy((1007 & 1) != 0 ? parameters2.fajrAngle : 16.0d, (1007 & 2) != 0 ? parameters2.ishaAngle : 14.0d, (1007 & 4) != 0 ? parameters2.ishaInterval : 0, (1007 & 8) != 0 ? parameters2.method : null, (1007 & 16) != 0 ? parameters2.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters2.highLatitudeRule : null, (1007 & 64) != 0 ? parameters2.prayerAdjustments : null, (1007 & 128) != 0 ? parameters2.methodAdjustments : null, (1007 & 256) != 0 ? parameters2.rounding : null, (1007 & 512) != 0 ? parameters2.shafaq : null);
        } else if (algorithmIndex == 2) {
            CalculationParameters parameters3 = CalculationMethod.KARACHI.getParameters();
            parameters3.copy((1007 & 1) != 0 ? parameters3.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters3.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters3.ishaInterval : 0, (1007 & 8) != 0 ? parameters3.method : null, (1007 & 16) != 0 ? parameters3.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters3.highLatitudeRule : null, (1007 & 64) != 0 ? parameters3.prayerAdjustments : null, (1007 & 128) != 0 ? parameters3.methodAdjustments : null, (1007 & 256) != 0 ? parameters3.rounding : null, (1007 & 512) != 0 ? parameters3.shafaq : null);
        } else if (algorithmIndex == 3) {
            CalculationParameters parameters4 = CalculationMethod.NORTH_AMERICA.getParameters();
            parameters4.copy((1007 & 1) != 0 ? parameters4.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters4.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters4.ishaInterval : 0, (1007 & 8) != 0 ? parameters4.method : null, (1007 & 16) != 0 ? parameters4.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters4.highLatitudeRule : null, (1007 & 64) != 0 ? parameters4.prayerAdjustments : null, (1007 & 128) != 0 ? parameters4.methodAdjustments : null, (1007 & 256) != 0 ? parameters4.rounding : null, (1007 & 512) != 0 ? parameters4.shafaq : null);
        } else if (algorithmIndex == 4) {
            CalculationParameters parameters5 = CalculationMethod.UMM_AL_QURA.getParameters();
            parameters5.copy((1007 & 1) != 0 ? parameters5.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters5.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters5.ishaInterval : 0, (1007 & 8) != 0 ? parameters5.method : null, (1007 & 16) != 0 ? parameters5.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters5.highLatitudeRule : null, (1007 & 64) != 0 ? parameters5.prayerAdjustments : null, (1007 & 128) != 0 ? parameters5.methodAdjustments : null, (1007 & 256) != 0 ? parameters5.rounding : null, (1007 & 512) != 0 ? parameters5.shafaq : null);
        } else if (algorithmIndex != 5) {
            CalculationParameters parameters6 = calculationMethod.getParameters();
            parameters6.copy((1007 & 1) != 0 ? parameters6.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters6.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters6.ishaInterval : 0, (1007 & 8) != 0 ? parameters6.method : null, (1007 & 16) != 0 ? parameters6.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters6.highLatitudeRule : null, (1007 & 64) != 0 ? parameters6.prayerAdjustments : null, (1007 & 128) != 0 ? parameters6.methodAdjustments : null, (1007 & 256) != 0 ? parameters6.rounding : null, (1007 & 512) != 0 ? parameters6.shafaq : null);
        } else {
            CalculationParameters parameters7 = CalculationMethod.EGYPTIAN.getParameters();
            parameters7.copy((1007 & 1) != 0 ? parameters7.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters7.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters7.ishaInterval : 0, (1007 & 8) != 0 ? parameters7.method : null, (1007 & 16) != 0 ? parameters7.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters7.highLatitudeRule : null, (1007 & 64) != 0 ? parameters7.prayerAdjustments : null, (1007 & 128) != 0 ? parameters7.methodAdjustments : null, (1007 & 256) != 0 ? parameters7.rounding : null, (1007 & 512) != 0 ? parameters7.shafaq : null);
        }
        PrayerTimes prayerTimes = new PrayerTimes(coordinates, new DateComponents(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay()), calculationParametersCopy);
        Instant fajr = prayerTimes.getFajr();
        Instant sunrise = prayerTimes.getSunrise();
        Instant dhuhr = prayerTimes.getDhuhr();
        Instant asr = prayerTimes.getAsr();
        Instant maghrib = prayerTimes.getMaghrib();
        Instant isha = prayerTimes.getIsha();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C10011(fajr, dateUtil, simpleDateFormat, sunrise, dhuhr, asr, maghrib, isha, null), 2, null);
    }

    public final void saveMuslimRemind(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        launchOnUI(new C10021(mac, setting, null));
    }

    public final void saveMuslimRemindNoCmd(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        launchOnUI(new C10031(setting, null));
    }

    public final void setOneWorshipTimeLD(@NotNull MutableLiveData<WorshipTimeEntity> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.oneWorshipTimeLD = mutableLiveData;
    }

    public final void setWorshipTimeCalculateSuccessLD(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.worshipTimeCalculateSuccessLD = mutableLiveData;
    }

    @NotNull
    public final Pair<Integer, Integer> timeMillisecondsToHourAndMinute(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        return new Pair<>(Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)));
    }

    public final void updateCollectionStatus(@NotNull AnlaNameEntity model, boolean isCollection) {
        Intrinsics.checkNotNullParameter(model, "model");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C10041(model, isCollection, null), 2, null);
    }

    public final void updateQuranCollectionStatus(@NotNull String uuid, boolean isCollection) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C10051(uuid, isCollection, null), 2, null);
    }

    public final void updateRemindStatus(@NotNull String uuid, boolean isRemind) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C10061(uuid, isRemind, null), 2, null);
    }

    public final void updateWorshipTime(@NotNull WorshipTimeEntity item) {
        Intrinsics.checkNotNullParameter(item, "item");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C10071(item, null), 2, null);
    }
}
