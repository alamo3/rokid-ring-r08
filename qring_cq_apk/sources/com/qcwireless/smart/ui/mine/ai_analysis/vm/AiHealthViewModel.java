package com.qcwireless.smart.ui.mine.ai_analysis.vm;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010#\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010'J\u0015\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020\u001e¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020!¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020!0H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0H8\u0006¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010LR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020N0H8\u0006¢\u0006\f\n\u0004\bR\u0010J\u001a\u0004\bS\u0010L¨\u0006U"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ai_analysis/vm/AiHealthViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;", "healthyRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "stepDetailRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "sleepDetailRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "heartDetailRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "sportPlusRepository", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "watchFaceRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "bloodPressureRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "bloodOxygenRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "temperatureRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "bloodSugarRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;", "pressureRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "hrvRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "muslimRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;)V", "", "steps", "avgHeart", "", "sleep", "resExampleJson", "(IILjava/lang/String;)Ljava/lang/String;", "", "getChatGptHealthDataCache", "()V", "getChatGptHealthData", "minute", "formatText", "(I)Ljava/lang/String;", "getLanguageBySimpleName", "()Ljava/lang/String;", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "c", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "d", "Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "e", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "f", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "g", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "h", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "i", "Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "j", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "k", "Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;", "l", "Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "m", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "Landroidx/lifecycle/MutableLiveData;", "n", "Landroidx/lifecycle/MutableLiveData;", "getAnalysisLD", "()Landroidx/lifecycle/MutableLiveData;", "analysisLD", "", "o", "getAnalysisFailLD", "analysisFailLD", "p", "getNoTargetDataLD", "noTargetDataLD", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AiHealthViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HealthyRepository healthyRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StepDetailRepository stepDetailRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SleepDetailRepository sleepDetailRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HeartRateDetailRepository heartDetailRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SportPlusRepository sportPlusRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final WatchFaceRepository watchFaceRepository;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final BloodPressureRepository bloodPressureRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final BloodOxygenRepository bloodOxygenRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final TemperatureRepository temperatureRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final BloodSugarRepository bloodSugarRepository;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final PressureRepository pressureRepository;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final HRVRepository hrvRepository;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final MuslimRepository muslimRepository;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final MutableLiveData analysisLD;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final MutableLiveData analysisFailLD;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final MutableLiveData noTargetDataLD;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel$getChatGptHealthData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel$getChatGptHealthData$1", f = "AiHealthViewModel.kt", i = {}, l = {107, 125, 125}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAiHealthViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiHealthViewModel.kt\ncom/qcwireless/smart/ui/mine/ai_analysis/vm/AiHealthViewModel$getChatGptHealthData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1863#2,2:280\n*S KotlinDebug\n*F\n+ 1 AiHealthViewModel.kt\ncom/qcwireless/smart/ui/mine/ai_analysis/vm/AiHealthViewModel$getChatGptHealthData$1\n*L\n75#1:280,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AiHealthViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x022c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 560
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel$getChatGptHealthDataCache$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel$getChatGptHealthDataCache$1", f = "AiHealthViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10501(Continuation<? super C10501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AiHealthViewModel.this.new C10501(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AiHealthViewModel.this.getAnalysisLD().postValue(UserConfig.INSTANCE.getInstance().getLastAnalyzeResultJson());
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public AiHealthViewModel(@NotNull HealthyRepository healthyRepository, @NotNull StepDetailRepository stepDetailRepository, @NotNull SleepDetailRepository sleepDetailRepository, @NotNull HeartRateDetailRepository heartDetailRepository, @NotNull SportPlusRepository sportPlusRepository, @NotNull WatchFaceRepository watchFaceRepository, @NotNull BloodPressureRepository bloodPressureRepository, @NotNull BloodOxygenRepository bloodOxygenRepository, @NotNull TemperatureRepository temperatureRepository, @NotNull BloodSugarRepository bloodSugarRepository, @NotNull PressureRepository pressureRepository, @NotNull HRVRepository hrvRepository, @NotNull MuslimRepository muslimRepository) {
        Intrinsics.checkNotNullParameter(healthyRepository, "healthyRepository");
        Intrinsics.checkNotNullParameter(stepDetailRepository, "stepDetailRepository");
        Intrinsics.checkNotNullParameter(sleepDetailRepository, "sleepDetailRepository");
        Intrinsics.checkNotNullParameter(heartDetailRepository, "heartDetailRepository");
        Intrinsics.checkNotNullParameter(sportPlusRepository, "sportPlusRepository");
        Intrinsics.checkNotNullParameter(watchFaceRepository, "watchFaceRepository");
        Intrinsics.checkNotNullParameter(bloodPressureRepository, "bloodPressureRepository");
        Intrinsics.checkNotNullParameter(bloodOxygenRepository, "bloodOxygenRepository");
        Intrinsics.checkNotNullParameter(temperatureRepository, "temperatureRepository");
        Intrinsics.checkNotNullParameter(bloodSugarRepository, "bloodSugarRepository");
        Intrinsics.checkNotNullParameter(pressureRepository, "pressureRepository");
        Intrinsics.checkNotNullParameter(hrvRepository, "hrvRepository");
        Intrinsics.checkNotNullParameter(muslimRepository, "muslimRepository");
        this.healthyRepository = healthyRepository;
        this.stepDetailRepository = stepDetailRepository;
        this.sleepDetailRepository = sleepDetailRepository;
        this.heartDetailRepository = heartDetailRepository;
        this.sportPlusRepository = sportPlusRepository;
        this.watchFaceRepository = watchFaceRepository;
        this.bloodPressureRepository = bloodPressureRepository;
        this.bloodOxygenRepository = bloodOxygenRepository;
        this.temperatureRepository = temperatureRepository;
        this.bloodSugarRepository = bloodSugarRepository;
        this.pressureRepository = pressureRepository;
        this.hrvRepository = hrvRepository;
        this.muslimRepository = muslimRepository;
        this.analysisLD = new MutableLiveData();
        this.analysisFailLD = new MutableLiveData();
        this.noTargetDataLD = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String resExampleJson(int steps, int avgHeart, String sleep) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(GlobalKt.getString(R.string.qc_ai_text_10), Arrays.copyOf(new Object[]{steps + GlobalKt.getString(R.string.qc_text_82)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format(GlobalKt.getString(R.string.qc_ai_text_11), Arrays.copyOf(new Object[]{avgHeart + GlobalKt.getString(R.string.qc_text_89)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = String.format(GlobalKt.getString(R.string.qc_ai_text_12), Arrays.copyOf(new Object[]{sleep}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return "{\n  \"score\": 0,\n  \"createTime\":\"\",\n  \"riskWarning\":\"\",\n  \"comprehensiveOptimization\":\"\",\n  \"summarize\":\"\",\n  \"data\": [\n    {\n      \"title\": \"🏃\u200d♂️ " + str + "\",\n      \"content\": \"\",\n      \"suggestion\":\"\"\n    },\n    {\n      \"title\": \"❤️ " + str2 + "\",\n      \"content\": \"\",\n      \"suggestion\":\"\"\n    },\n    {\n      \"title\": \"🌙 " + str3 + "\",\n      \"content\": \"\",\n      \"suggestion\":\"\"\n    }\n  ]\n}";
    }

    @NotNull
    public final String formatText(int minute) {
        String string;
        String string2;
        String string3;
        int i = minute / 60;
        int i2 = minute % 60;
        if (i == 0) {
            if (i2 < 10) {
                string3 = "0" + i2;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                string3 = sb.toString();
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format(GlobalKt.getString(R.string.qc_text_8053), Arrays.copyOf(new Object[]{string3}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i < 10) {
            string = "0" + i;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            string = sb2.toString();
        }
        if (i2 < 10) {
            string2 = "0" + i2;
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i2);
            string2 = sb3.toString();
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String str2 = String.format(GlobalKt.getString(R.string.qc_text_8052), Arrays.copyOf(new Object[]{string, string2}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    public final MutableLiveData<Boolean> getAnalysisFailLD() {
        return this.analysisFailLD;
    }

    @NotNull
    public final MutableLiveData<String> getAnalysisLD() {
        return this.analysisLD;
    }

    public final void getChatGptHealthData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void getChatGptHealthDataCache() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C10501(null), 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0199 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02fe A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getLanguageBySimpleName() {
        /*
            Method dump skipped, instruction units count: 992
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel.getLanguageBySimpleName():java.lang.String");
    }

    @NotNull
    public final MutableLiveData<Boolean> getNoTargetDataLD() {
        return this.noTargetDataLD;
    }
}
