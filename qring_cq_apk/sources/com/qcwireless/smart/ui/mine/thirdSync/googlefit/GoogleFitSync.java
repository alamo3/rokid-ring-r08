package com.qcwireless.smart.ui.mine.thirdSync.googlefit;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.Record;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.metadata.Device;
import androidx.health.connect.client.response.InsertRecordsResponse;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.bean.mine.GoogleFitDataBean;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.qcwireless.smart.ui.home.sleep.bean.SleepViewBean;
import com.squareup.moshi.JsonAdapter;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000eR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync;", "", "<init>", "()V", "", "uploadStepAndCalorie2Fit", "uploadSleep2Fit", "uploadHeart2Fit", "checkPermission", "checkPermissionAgain", "syncGoogleFit", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "", "isSupported", "(Landroid/content/Context;)Z", "installHealthConnect", "a", "Landroid/content/Context;", "Landroidx/health/connect/client/HealthConnectClient;", "b", "Landroidx/health/connect/client/HealthConnectClient;", "healthConnectClient", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "getPermissionLD", "()Landroidx/lifecycle/MutableLiveData;", "setPermissionLD", "(Landroidx/lifecycle/MutableLiveData;)V", "permissionLD", "d", "getPermissionAgainLD", "setPermissionAgainLD", "permissionAgainLD", "", "", "e", "Ljava/util/Set;", "getPermissions", "()Ljava/util/Set;", "permissions", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGoogleFitSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoogleFitSync.kt\ncom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,728:1\n99#2:729\n99#2:732\n33#3:730\n85#3:731\n33#3:733\n85#3:734\n*S KotlinDebug\n*F\n+ 1 GoogleFitSync.kt\ncom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync\n*L\n294#1:729\n307#1:732\n294#1:730\n294#1:731\n307#1:733\n307#1:734\n*E\n"})
public final class GoogleFitSync {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy g = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<GoogleFitSync>() { // from class: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final GoogleFitSync invoke() {
            return new GoogleFitSync();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public HealthConnectClient healthConnectClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MutableLiveData permissionLD = new MutableLiveData();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MutableLiveData permissionAgainLD = new MutableLiveData();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Set permissions;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync;", "getGetInstance", "()Lcom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GoogleFitSync getGetInstance() {
            return (GoogleFitSync) GoogleFitSync.g.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$checkPermission$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$checkPermission$1", f = "GoogleFitSync.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return GoogleFitSync.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HealthConnectClient healthConnectClient = GoogleFitSync.this.healthConnectClient;
                if (healthConnectClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthConnectClient");
                    healthConnectClient = null;
                }
                PermissionController permissionController = healthConnectClient.getPermissionController();
                this.label = 1;
                obj = permissionController.getGrantedPermissions(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GoogleFitSync.this.getPermissionLD().postValue(Boxing.boxBoolean(((Set) obj).containsAll(GoogleFitSync.this.getPermissions())));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$checkPermissionAgain$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$checkPermissionAgain$1", f = "GoogleFitSync.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10641(Continuation<? super C10641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return GoogleFitSync.this.new C10641(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HealthConnectClient healthConnectClient = GoogleFitSync.this.healthConnectClient;
                if (healthConnectClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthConnectClient");
                    healthConnectClient = null;
                }
                PermissionController permissionController = healthConnectClient.getPermissionController();
                this.label = 1;
                obj = permissionController.getGrantedPermissions(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GoogleFitSync.this.getPermissionAgainLD().postValue(Boxing.boxBoolean(((Set) obj).containsAll(GoogleFitSync.this.getPermissions())));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10641) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadHeart2Fit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadHeart2Fit$1", f = "GoogleFitSync.kt", i = {0}, l = {618, 657}, m = "invokeSuspend", n = {"date"}, s = {"L$0"})
    public static final class C10651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C10651(Continuation<? super C10651> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C10651 c10651 = GoogleFitSync.this.new C10651(continuation);
            c10651.L$0 = obj;
            return c10651;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            DateUtil dateUtil;
            Object objAwait;
            long zeroTime;
            long zeroTime2;
            Object objInsertRecords;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                e.printStackTrace();
                XLog.i("google Fit 心率插入异常--> ");
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                dateUtil = new DateUtil();
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new GoogleFitSync$uploadHeart2Fit$1$data$1(dateUtil, null), 3, null);
                this.L$0 = dateUtil;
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
                    objInsertRecords = obj;
                    XLog.i("插入成功：心率记录id，" + ((InsertRecordsResponse) objInsertRecords).getRecordIdsList());
                    return Unit.a;
                }
                dateUtil = (DateUtil) this.L$0;
                ResultKt.throwOnFailure(obj);
                objAwait = obj;
            }
            List<QHeartLineChartView.HeartDataBean> list = (List) objAwait;
            ArrayList arrayList = new ArrayList();
            for (QHeartLineChartView.HeartDataBean heartDataBean : list) {
                if (heartDataBean.getValue() > 0) {
                    Instant instantOfEpochSecond = Instant.ofEpochSecond(dateUtil.getZeroTime() + ((long) (heartDataBean.getMin() * 60)));
                    Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
                    arrayList.add(new HeartRateRecord.Sample(instantOfEpochSecond, heartDataBean.getValue()));
                }
            }
            if (list.isEmpty()) {
                zeroTime = 0;
                zeroTime2 = 0;
            } else {
                zeroTime = dateUtil.getZeroTime() + ((long) (((QHeartLineChartView.HeartDataBean) CollectionsKt.first(list)).getMin() * 60));
                zeroTime2 = dateUtil.getZeroTime() + ((long) (((QHeartLineChartView.HeartDataBean) CollectionsKt.last(list)).getMin() * 60));
            }
            if (arrayList.isEmpty()) {
                return Unit.a;
            }
            Instant instantOfEpochSecond2 = Instant.ofEpochSecond(zeroTime);
            Instant instantOfEpochSecond3 = Instant.ofEpochSecond(zeroTime2);
            ZoneOffset zoneOffset = ZoneOffset.UTC;
            androidx.health.connect.client.records.metadata.Metadata metadataAutoRecorded = androidx.health.connect.client.records.metadata.Metadata.INSTANCE.autoRecorded(new Device(2, null, null, 6, null));
            Intrinsics.checkNotNull(instantOfEpochSecond2);
            Intrinsics.checkNotNull(instantOfEpochSecond3);
            HeartRateRecord heartRateRecord = new HeartRateRecord(instantOfEpochSecond2, zoneOffset, instantOfEpochSecond3, zoneOffset, arrayList, metadataAutoRecorded);
            HealthConnectClient healthConnectClient = GoogleFitSync.this.healthConnectClient;
            if (healthConnectClient == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthConnectClient");
                healthConnectClient = null;
            }
            List<? extends Record> listListOf = CollectionsKt.listOf(heartRateRecord);
            this.L$0 = null;
            this.label = 2;
            objInsertRecords = healthConnectClient.insertRecords(listListOf, this);
            if (objInsertRecords == coroutine_suspended) {
                return coroutine_suspended;
            }
            XLog.i("插入成功：心率记录id，" + ((InsertRecordsResponse) objInsertRecords).getRecordIdsList());
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10651) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadSleep2Fit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadSleep2Fit$1", f = "GoogleFitSync.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {485, 487, 490, 558}, m = "invokeSuspend", n = {"sleepDate", "$this$launch", "sleepDate", "sleepBean", "sleepDate", "sleepBean", "today"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nGoogleFitSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoogleFitSync.kt\ncom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync$uploadSleep2Fit$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,728:1\n1863#2,2:729\n*S KotlinDebug\n*F\n+ 1 GoogleFitSync.kt\ncom/qcwireless/smart/ui/mine/thirdSync/googlefit/GoogleFitSync$uploadSleep2Fit$1\n*L\n510#1:729,2\n*E\n"})
    public static final class C10661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadSleep2Fit$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadSleep2Fit$1$1", f = "GoogleFitSync.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C03421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SleepViewBean>, Object> {
            int label;

            public C03421(Continuation<? super C03421> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C03421(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return SleepDetailRepository.INSTANCE.getGetInstance().querySleepNewProtocol(new DateUtil());
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super SleepViewBean> continuation) {
                return ((C03421) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        public C10661(Continuation<? super C10661> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C10661 c10661 = GoogleFitSync.this.new C10661(continuation);
            c10661.L$0 = obj;
            return c10661;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00fd A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0107 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:8:0x0017, B:67:0x0250, B:15:0x0035, B:38:0x0103, B:40:0x0107, B:42:0x012d, B:45:0x013b, B:47:0x0141, B:49:0x0144, B:50:0x0158, B:52:0x015e, B:58:0x0171, B:59:0x0190, B:60:0x01b0, B:61:0x01d0, B:63:0x0236, B:64:0x023c, B:18:0x0049, B:34:0x00d2, B:21:0x0056, B:29:0x00ac, B:24:0x0064, B:26:0x0093, B:30:0x00b0), top: B:72:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x012d A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:8:0x0017, B:67:0x0250, B:15:0x0035, B:38:0x0103, B:40:0x0107, B:42:0x012d, B:45:0x013b, B:47:0x0141, B:49:0x0144, B:50:0x0158, B:52:0x015e, B:58:0x0171, B:59:0x0190, B:60:0x01b0, B:61:0x01d0, B:63:0x0236, B:64:0x023c, B:18:0x0049, B:34:0x00d2, B:21:0x0056, B:29:0x00ac, B:24:0x0064, B:26:0x0093, B:30:0x00b0), top: B:72:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0141 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:8:0x0017, B:67:0x0250, B:15:0x0035, B:38:0x0103, B:40:0x0107, B:42:0x012d, B:45:0x013b, B:47:0x0141, B:49:0x0144, B:50:0x0158, B:52:0x015e, B:58:0x0171, B:59:0x0190, B:60:0x01b0, B:61:0x01d0, B:63:0x0236, B:64:0x023c, B:18:0x0049, B:34:0x00d2, B:21:0x0056, B:29:0x00ac, B:24:0x0064, B:26:0x0093, B:30:0x00b0), top: B:72:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0144 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:8:0x0017, B:67:0x0250, B:15:0x0035, B:38:0x0103, B:40:0x0107, B:42:0x012d, B:45:0x013b, B:47:0x0141, B:49:0x0144, B:50:0x0158, B:52:0x015e, B:58:0x0171, B:59:0x0190, B:60:0x01b0, B:61:0x01d0, B:63:0x0236, B:64:0x023c, B:18:0x0049, B:34:0x00d2, B:21:0x0056, B:29:0x00ac, B:24:0x0064, B:26:0x0093, B:30:0x00b0), top: B:72:0x000d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r32) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 621
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync.C10661.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10661) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadStepAndCalorie2Fit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadStepAndCalorie2Fit$1", f = "GoogleFitSync.kt", i = {0, 1, 1}, l = {320, 344, 371}, m = "invokeSuspend", n = {"endTime", "todayData", "endTime"}, s = {"J$0", "L$0", "J$0"})
    public static final class C10671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<GoogleFitDataBean> $last;
        final /* synthetic */ DateUtil $todayDate;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ GoogleFitSync this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10671(DateUtil dateUtil, Ref.ObjectRef<GoogleFitDataBean> objectRef, GoogleFitSync googleFitSync, Continuation<? super C10671> continuation) {
            super(2, continuation);
            this.$todayDate = dateUtil;
            this.$last = objectRef;
            this.this$0 = googleFitSync;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C10671 c10671 = new C10671(this.$todayDate, this.$last, this.this$0, continuation);
            c10671.L$0 = obj;
            return c10671;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x015b A[Catch: Exception -> 0x001d, TryCatch #0 {Exception -> 0x001d, blocks: (B:7:0x0016, B:48:0x024d, B:14:0x002e, B:37:0x013b, B:39:0x015b, B:40:0x0188, B:42:0x01da, B:44:0x023a, B:45:0x023e, B:22:0x0075, B:24:0x0085, B:26:0x0088, B:28:0x0094, B:29:0x00a4, B:31:0x00b5, B:33:0x0126, B:34:0x012a), top: B:53:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x01da A[Catch: Exception -> 0x001d, TryCatch #0 {Exception -> 0x001d, blocks: (B:7:0x0016, B:48:0x024d, B:14:0x002e, B:37:0x013b, B:39:0x015b, B:40:0x0188, B:42:0x01da, B:44:0x023a, B:45:0x023e, B:22:0x0075, B:24:0x0085, B:26:0x0088, B:28:0x0094, B:29:0x00a4, B:31:0x00b5, B:33:0x0126, B:34:0x012a), top: B:53:0x000e }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r28) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 618
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync.C10671.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10671) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public GoogleFitSync() {
        HealthPermission.Companion companion = HealthPermission.INSTANCE;
        this.permissions = SetsKt.setOf((Object[]) new String[]{companion.getWritePermission(Reflection.getOrCreateKotlinClass(StepsRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(HeartRateRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(TotalCaloriesBurnedRecord.class))});
    }

    private final void uploadHeart2Fit() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C10651(null), 3, null);
    }

    private final void uploadSleep2Fit() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C10661(null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, com.qcwireless.smart.ui.base.bean.mine.GoogleFitDataBean, java.lang.Object] */
    private final void uploadStepAndCalorie2Fit() throws IOException {
        DateUtil dateUtil = new DateUtil();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String googleFitLastInfo = companion.getInstance().getGoogleFitLastInfo();
        if (googleFitLastInfo.length() == 0) {
            GoogleFitDataBean googleFitDataBean = new GoogleFitDataBean();
            googleFitDataBean.setStep(0);
            googleFitDataBean.setCalorie(0);
            googleFitDataBean.setTime((int) dateUtil.getZeroTime());
            companion.getInstance().setGoogleFitLastInfo(MoshiUtilsKt.toJson(googleFitDataBean));
            companion.getInstance().save();
            googleFitLastInfo = MoshiUtilsKt.toJson(googleFitDataBean);
        } else {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<GoogleFitDataBean>() { // from class: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadStepAndCalorie2Fit$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            if (((GoogleFitDataBean) jsonAdapterAdapter.fromJson(googleFitLastInfo)) != null && !new DateUtil(r3.getTime(), true).isToday()) {
                GoogleFitDataBean googleFitDataBean2 = new GoogleFitDataBean();
                googleFitDataBean2.setStep(0);
                googleFitDataBean2.setCalorie(0);
                googleFitDataBean2.setTime((int) dateUtil.getZeroTime());
                companion.getInstance().setGoogleFitLastInfo(MoshiUtilsKt.toJson(googleFitDataBean2));
                companion.getInstance().save();
                googleFitLastInfo = MoshiUtilsKt.toJson(googleFitDataBean2);
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        JsonAdapter jsonAdapterAdapter2 = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<GoogleFitDataBean>() { // from class: com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadStepAndCalorie2Fit$$inlined$fromJson$2
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        ?? FromJson = jsonAdapterAdapter2.fromJson(googleFitLastInfo);
        objectRef.element = FromJson;
        XLog.i((Object) FromJson);
        if (objectRef.element == 0) {
            ?? googleFitDataBean3 = new GoogleFitDataBean();
            googleFitDataBean3.setStep(0);
            googleFitDataBean3.setCalorie(0);
            googleFitDataBean3.setTime((int) dateUtil.getZeroTime());
            companion.getInstance().setGoogleFitLastInfo(MoshiUtilsKt.toJson(googleFitDataBean3));
            companion.getInstance().save();
            objectRef.element = googleFitDataBean3;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C10671(dateUtil, objectRef, this, null), 3, null);
    }

    public final void checkPermission() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void checkPermissionAgain() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C10641(null), 3, null);
    }

    @NotNull
    public final MutableLiveData<Boolean> getPermissionAgainLD() {
        return this.permissionAgainLD;
    }

    @NotNull
    public final MutableLiveData<Boolean> getPermissionLD() {
        return this.permissionLD;
    }

    @NotNull
    public final Set<String> getPermissions() {
        return this.permissions;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.healthConnectClient = HealthConnectClient.Companion.getOrCreate$default(HealthConnectClient.INSTANCE, context, null, 2, null);
    }

    public final void installHealthConnect(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setPackage("com.android.vending");
            intent.setData(Uri.parse("market://details?id=com.google.android.apps.healthdata&url=healthconnect%3A%2F%2Fonboarding"));
            intent.putExtra("overlay", true);
            intent.putExtra("callerId", context.getPackageName());
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean isSupported(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int sdkStatus = HealthConnectClient.INSTANCE.getSdkStatus(context, "com.google.android.apps.healthdata");
        if (sdkStatus == 1) {
            return false;
        }
        if (sdkStatus != 2) {
            return true;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        intent.setData(Uri.parse("market://details?id=com.google.android.apps.healthdata&url=healthconnect%3A%2F%2Fonboarding"));
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", context.getPackageName());
        context.startActivity(intent);
        return false;
    }

    public final void setPermissionAgainLD(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.permissionAgainLD = mutableLiveData;
    }

    public final void setPermissionLD(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.permissionLD = mutableLiveData;
    }

    public final void syncGoogleFit() {
        try {
            uploadStepAndCalorie2Fit();
            uploadSleep2Fit();
            uploadHeart2Fit();
        } catch (Exception unused) {
        }
    }
}
