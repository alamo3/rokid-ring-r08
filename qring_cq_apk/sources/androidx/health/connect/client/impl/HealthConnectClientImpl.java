package androidx.health.connect.client.impl;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import androidx.annotation.VisibleForTesting;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.HealthConnectFeatures;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.feature.HealthConnectFeaturesApkImpl;
import androidx.health.connect.client.feature.HealthConnectFeaturesUnavailableImpl;
import androidx.health.connect.client.records.Record;
import androidx.health.platform.client.HealthDataAsyncClient;
import androidx.health.platform.client.HealthDataService;
import com.baidu.location.LocationConst;
import com.bumptech.glide.request.target.Target;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\rJ$\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0015J\u001e\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0096@¢\u0006\u0004\b\u001e\u0010\u001dJ<\u0010#\u001a\u00020\u00162\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0096@¢\u0006\u0004\b#\u0010$J(\u0010#\u001a\u00020\u00162\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u001f2\u0006\u0010&\u001a\u00020%H\u0096@¢\u0006\u0004\b#\u0010'J6\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)\"\b\b\u0000\u0010\u000e*\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010(\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b*\u0010+J\u0018\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b.\u0010/J\u0018\u00102\u001a\u0002012\u0006\u00100\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b2\u00103J.\u00106\u001a\b\u0012\u0004\u0012\u00028\u000005\"\b\b\u0000\u0010\u000e*\u00020\u00192\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0096@¢\u0006\u0004\b6\u00107J\u0018\u0010:\u001a\u0002092\u0006\u0010-\u001a\u000208H\u0096@¢\u0006\u0004\b:\u0010;J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00182\u0006\u0010-\u001a\u00020<H\u0096@¢\u0006\u0004\b>\u0010?J\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00182\u0006\u0010-\u001a\u00020@H\u0096@¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Landroidx/health/connect/client/impl/HealthConnectClientImpl;", "Landroidx/health/connect/client/HealthConnectClient;", "Landroidx/health/connect/client/PermissionController;", "Landroidx/health/platform/client/HealthDataAsyncClient;", "delegate", "Landroidx/health/connect/client/HealthConnectFeatures;", "features", "<init>", "(Landroidx/health/platform/client/HealthDataAsyncClient;Landroidx/health/connect/client/HealthConnectFeatures;)V", "Landroid/content/Context;", "context", "", "providerPackageName", "(Landroid/content/Context;Ljava/lang/String;)V", "T", "Lkotlin/Function0;", "function", "wrapRemoteException", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "getGrantedPermissions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "revokeAllPermissions", "", "Landroidx/health/connect/client/records/Record;", "records", "Landroidx/health/connect/client/response/InsertRecordsResponse;", "insertRecords", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecords", "Lkotlin/reflect/KClass;", "recordType", "recordIdsList", "clientRecordIdsList", "deleteRecords", "(Lkotlin/reflect/KClass;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/time/TimeRangeFilter;", "timeRangeFilter", "(Lkotlin/reflect/KClass;Landroidx/health/connect/client/time/TimeRangeFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordId", "Landroidx/health/connect/client/response/ReadRecordResponse;", "readRecord", "(Lkotlin/reflect/KClass;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/ChangesTokenRequest;", "request", "getChangesToken", "(Landroidx/health/connect/client/request/ChangesTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changesToken", "Landroidx/health/connect/client/response/ChangesResponse;", "getChanges", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/ReadRecordsRequest;", "Landroidx/health/connect/client/response/ReadRecordsResponse;", "readRecords", "(Landroidx/health/connect/client/request/ReadRecordsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateRequest;", "Landroidx/health/connect/client/aggregate/AggregationResult;", "aggregate", "(Landroidx/health/connect/client/request/AggregateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "aggregateGroupByDuration", "(Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "aggregateGroupByPeriod", "(Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Landroidx/health/platform/client/HealthDataAsyncClient;", "d", "Landroidx/health/connect/client/HealthConnectFeatures;", "getFeatures", "()Landroidx/health/connect/client/HealthConnectFeatures;", "getPermissionController", "()Landroidx/health/connect/client/PermissionController;", "permissionController", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthConnectClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthConnectClientImpl.kt\nandroidx/health/connect/client/impl/HealthConnectClientImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n269#1,2:284\n271#1,9:294\n269#1,11:303\n269#1,2:314\n271#1,9:320\n269#1,2:329\n271#1,9:335\n269#1,11:344\n269#1,11:355\n269#1,11:366\n269#1,2:377\n271#1,9:387\n269#1,11:396\n269#1,11:407\n269#1,11:418\n269#1,11:429\n269#1,11:444\n1549#2:286\n1620#2,3:287\n1549#2:290\n1620#2,3:291\n1549#2:316\n1620#2,3:317\n1549#2:331\n1620#2,3:332\n1549#2:379\n1620#2,3:380\n1549#2:383\n1620#2,3:384\n1549#2:440\n1620#2,3:441\n1549#2:455\n1620#2,3:456\n*S KotlinDebug\n*F\n+ 1 HealthConnectClientImpl.kt\nandroidx/health/connect/client/impl/HealthConnectClientImpl\n*L\n93#1:284,2\n93#1:294,9\n113#1:303,11\n121#1:314,2\n121#1:320,9\n129#1:329,2\n129#1:335,9\n138#1:344,11\n156#1:355,11\n169#1:366,11\n178#1:377,2\n178#1:387,9\n200#1:396,11\n224#1:407,11\n233#1:418,11\n243#1:429,11\n255#1:444,11\n96#1:286\n96#1:287,3\n102#1:290\n102#1:291,3\n122#1:316\n122#1:317,3\n129#1:331\n129#1:332,3\n182#1:379\n182#1:380,3\n184#1:383\n184#1:384,3\n244#1:440\n244#1:441,3\n256#1:455\n256#1:456,3\n*E\n"})
public final class HealthConnectClientImpl implements HealthConnectClient, PermissionController {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HealthDataAsyncClient delegate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HealthConnectFeatures features;

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {233}, m = "aggregate", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.aggregate(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByDuration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {243}, m = "aggregateGroupByDuration", n = {}, s = {})
    public static final class C04021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C04021(Continuation<? super C04021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.aggregateGroupByDuration(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByPeriod$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {255}, m = "aggregateGroupByPeriod", n = {}, s = {})
    public static final class C04031 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C04031(Continuation<? super C04031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.aggregateGroupByPeriod(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0, 0}, l = {GattError.GATT_DUP_REG}, m = "deleteRecords", n = {"recordIdsList", "clientRecordIdsList"}, s = {"L$0", "L$1"})
    public static final class C04041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04041(Continuation<? super C04041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.deleteRecords(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {159}, m = "deleteRecords", n = {}, s = {})
    public static final class AnonymousClass3 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.deleteRecords(null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {207}, m = "getChanges", n = {"changesToken"}, s = {"L$0"})
    public static final class C04051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04051(Continuation<? super C04051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.getChanges(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getChangesToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {192}, m = "getChangesToken", n = {}, s = {})
    public static final class C04061 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C04061(Continuation<? super C04061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.getChangesToken(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getGrantedPermissions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH}, m = "getGrantedPermissions", n = {}, s = {})
    public static final class C04071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C04071(Continuation<? super C04071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.getGrantedPermissions(this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {122}, m = "insertRecords", n = {"records"}, s = {"L$0"})
    public static final class C04081 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04081(Continuation<? super C04081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.insertRecords(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {170}, m = "readRecord", n = {"recordId"}, s = {"L$0"})
    public static final class C04091<T extends Record> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04091(Continuation<? super C04091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.readRecord(null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {225}, m = "readRecords", n = {}, s = {})
    public static final class C04101<T extends Record> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C04101(Continuation<? super C04101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.readRecords(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED}, m = "revokeAllPermissions", n = {}, s = {})
    public static final class C04111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C04111(Continuation<? super C04111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.revokeAllPermissions(this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.HealthConnectClientImpl", f = "HealthConnectClientImpl.kt", i = {0}, l = {GattError.GATT_INTERNAL_ERROR}, m = "updateRecords", n = {"records"}, s = {"L$0"})
    public static final class C04121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04121(Continuation<? super C04121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientImpl.this.updateRecords(null, this);
        }
    }

    @VisibleForTesting
    public HealthConnectClientImpl(@NotNull HealthDataAsyncClient delegate, @NotNull HealthConnectFeatures features) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(features, "features");
        this.delegate = delegate;
        this.features = features;
    }

    private final <T> T wrapRemoteException(Function0<? extends T> function) throws Throwable {
        try {
            return function.invoke();
        } catch (RemoteException e) {
            Throwable transactionTooLargeException = !(e instanceof DeadObjectException) ? e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage()) : new DeadObjectException(e.getMessage());
            transactionTooLargeException.initCause(e);
            throw transactionTooLargeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aggregate(@org.jetbrains.annotations.NotNull androidx.health.connect.client.request.AggregateRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.health.connect.client.aggregate.AggregationResult> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.RemoteException -> L29
            goto L49
        L29:
            r5 = move-exception
            goto L90
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.health.platform.client.HealthDataAsyncClient r6 = r4.delegate     // Catch: android.os.RemoteException -> L29
            androidx.health.platform.client.proto.RequestProto$AggregateDataRequest r5 = androidx.health.connect.client.impl.converters.request.AggregateRequestToProtoKt.toProto(r5)     // Catch: android.os.RemoteException -> L29
            com.google.common.util.concurrent.ListenableFuture r5 = r6.aggregate(r5)     // Catch: android.os.RemoteException -> L29
            r0.label = r3     // Catch: android.os.RemoteException -> L29
            java.lang.Object r6 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L29
            if (r6 != r1) goto L49
            return r1
        L49:
            androidx.health.platform.client.proto.ResponseProto$AggregateDataResponse r6 = (androidx.health.platform.client.proto.ResponseProto.AggregateDataResponse) r6     // Catch: android.os.RemoteException -> L29
            java.util.List r5 = r6.getRowsList()
            java.lang.String r6 = "responseProto.rowsList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.lang.Object r5 = kotlin.collections.CollectionsKt.first(r5)
            java.lang.String r6 = "responseProto.rowsList.first()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            androidx.health.platform.client.proto.DataProto$AggregateDataRow r5 = (androidx.health.platform.client.proto.DataProto.AggregateDataRow) r5
            androidx.health.connect.client.aggregate.AggregationResult r5 = androidx.health.connect.client.impl.converters.aggregate.ProtoToAggregateDataRowKt.retrieveAggregateDataRow(r5)
            java.util.Map r6 = r5.getLongValues()
            int r6 = r6.size()
            java.util.Map r0 = r5.getDoubleValues()
            int r0 = r0.size()
            int r6 = r6 + r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Retrieved "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = " metrics."
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r0, r6)
            return r5
        L90:
            boolean r6 = r5 instanceof android.os.DeadObjectException
            if (r6 != 0) goto Lac
            boolean r6 = r5 instanceof android.os.TransactionTooLargeException
            if (r6 == 0) goto La2
            android.os.TransactionTooLargeException r6 = new android.os.TransactionTooLargeException
            java.lang.String r0 = r5.getMessage()
            r6.<init>(r0)
            goto Lb5
        La2:
            android.os.RemoteException r6 = new android.os.RemoteException
            java.lang.String r0 = r5.getMessage()
            r6.<init>(r0)
            goto Lb5
        Lac:
            android.os.DeadObjectException r6 = new android.os.DeadObjectException
            java.lang.String r0 = r5.getMessage()
            r6.<init>(r0)
        Lb5:
            r6.initCause(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.aggregate(androidx.health.connect.client.request.AggregateRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aggregateGroupByDuration(@org.jetbrains.annotations.NotNull androidx.health.connect.client.request.AggregateGroupByDurationRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration>> r6) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.aggregateGroupByDuration(androidx.health.connect.client.request.AggregateGroupByDurationRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aggregateGroupByPeriod(@org.jetbrains.annotations.NotNull androidx.health.connect.client.request.AggregateGroupByPeriodRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod>> r6) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.aggregateGroupByPeriod(androidx.health.connect.client.request.AggregateGroupByPeriodRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object deleteRecords(@org.jetbrains.annotations.NotNull kotlin.reflect.KClass<? extends androidx.health.connect.client.records.Record> r5, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r6, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r8 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C04041
            if (r0 == 0) goto L13
            r0 = r8
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C04041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$1
            r7 = r5
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: android.os.RemoteException -> L33
            goto L5b
        L33:
            r5 = move-exception
            goto L7d
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.health.platform.client.HealthDataAsyncClient r8 = r4.delegate     // Catch: android.os.RemoteException -> L33
            java.util.List r2 = androidx.health.connect.client.impl.converters.datatype.DataTypeIdPairConverterKt.toDataTypeIdPairProtoList(r5, r6)     // Catch: android.os.RemoteException -> L33
            java.util.List r5 = androidx.health.connect.client.impl.converters.datatype.DataTypeIdPairConverterKt.toDataTypeIdPairProtoList(r5, r7)     // Catch: android.os.RemoteException -> L33
            com.google.common.util.concurrent.ListenableFuture r5 = r8.deleteData(r2, r5)     // Catch: android.os.RemoteException -> L33
            r0.L$0 = r6     // Catch: android.os.RemoteException -> L33
            r0.L$1 = r7     // Catch: android.os.RemoteException -> L33
            r0.label = r3     // Catch: android.os.RemoteException -> L33
            java.lang.Object r5 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L33
            if (r5 != r1) goto L5b
            return r1
        L5b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r6.size()
            int r7 = r7.size()
            int r6 = r6 + r7
            r5.append(r6)
            java.lang.String r6 = " records deleted."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L7d:
            boolean r6 = r5 instanceof android.os.DeadObjectException
            if (r6 != 0) goto L99
            boolean r6 = r5 instanceof android.os.TransactionTooLargeException
            if (r6 == 0) goto L8f
            android.os.TransactionTooLargeException r6 = new android.os.TransactionTooLargeException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto La2
        L8f:
            android.os.RemoteException r6 = new android.os.RemoteException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto La2
        L99:
            android.os.DeadObjectException r6 = new android.os.DeadObjectException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
        La2:
            r6.initCause(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.deleteRecords(kotlin.reflect.KClass, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getChanges(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.ChangesResponse> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C04051
            if (r0 == 0) goto L13
            r0 = r7
            androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C04051) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L2d
            goto L5e
        L2d:
            r6 = move-exception
            goto L8c
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.health.platform.client.HealthDataAsyncClient r7 = r5.delegate     // Catch: android.os.RemoteException -> L2d
            androidx.health.platform.client.proto.RequestProto$GetChangesRequest$Builder r2 = androidx.health.platform.client.proto.RequestProto.GetChangesRequest.newBuilder()     // Catch: android.os.RemoteException -> L2d
            androidx.health.platform.client.proto.RequestProto$GetChangesRequest$Builder r2 = r2.setChangesToken(r6)     // Catch: android.os.RemoteException -> L2d
            androidx.health.platform.client.proto.GeneratedMessageLite r2 = r2.build()     // Catch: android.os.RemoteException -> L2d
            java.lang.String r4 = "newBuilder()\n           …                 .build()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)     // Catch: android.os.RemoteException -> L2d
            androidx.health.platform.client.proto.RequestProto$GetChangesRequest r2 = (androidx.health.platform.client.proto.RequestProto.GetChangesRequest) r2     // Catch: android.os.RemoteException -> L2d
            com.google.common.util.concurrent.ListenableFuture r7 = r7.getChanges(r2)     // Catch: android.os.RemoteException -> L2d
            r0.L$0 = r6     // Catch: android.os.RemoteException -> L2d
            r0.label = r3     // Catch: android.os.RemoteException -> L2d
            java.lang.Object r7 = kotlinx.coroutines.guava.ListenableFutureKt.await(r7, r0)     // Catch: android.os.RemoteException -> L2d
            if (r7 != r1) goto L5e
            return r1
        L5e:
            androidx.health.platform.client.proto.ResponseProto$GetChangesResponse r7 = (androidx.health.platform.client.proto.ResponseProto.GetChangesResponse) r7     // Catch: android.os.RemoteException -> L2d
            java.lang.String r0 = r7.getNextChangesToken()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Retrieved changes successful with "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r6 = ", next token "
            r1.append(r6)
            r1.append(r0)
            r6 = 46
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            java.lang.String r0 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r0, r6)
            androidx.health.connect.client.response.ChangesResponse r6 = androidx.health.connect.client.impl.converters.response.ProtoToChangesResponseKt.toChangesResponse(r7)
            return r6
        L8c:
            boolean r7 = r6 instanceof android.os.DeadObjectException
            if (r7 != 0) goto La8
            boolean r7 = r6 instanceof android.os.TransactionTooLargeException
            if (r7 == 0) goto L9e
            android.os.TransactionTooLargeException r7 = new android.os.TransactionTooLargeException
            java.lang.String r0 = r6.getMessage()
            r7.<init>(r0)
            goto Lb1
        L9e:
            android.os.RemoteException r7 = new android.os.RemoteException
            java.lang.String r0 = r6.getMessage()
            r7.<init>(r0)
            goto Lb1
        La8:
            android.os.DeadObjectException r7 = new android.os.DeadObjectException
            java.lang.String r0 = r6.getMessage()
            r7.<init>(r0)
        Lb1:
            r7.initCause(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.getChanges(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getChangesToken(@org.jetbrains.annotations.NotNull androidx.health.connect.client.request.ChangesTokenRequest r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.getChangesToken(androidx.health.connect.client.request.ChangesTokenRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.health.connect.client.HealthConnectClient
    @NotNull
    public HealthConnectFeatures getFeatures() {
        return this.features;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.PermissionController
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getGrantedPermissions(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.getGrantedPermissions(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.health.connect.client.HealthConnectClient
    @NotNull
    public PermissionController getPermissionController() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object insertRecords(@org.jetbrains.annotations.NotNull java.util.List<? extends androidx.health.connect.client.records.Record> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.InsertRecordsResponse> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C04081
            if (r0 == 0) goto L13
            r0 = r8
            androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C04081) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: android.os.RemoteException -> L2d
            goto L6e
        L2d:
            r7 = move-exception
            goto L90
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.health.platform.client.HealthDataAsyncClient r8 = r6.delegate     // Catch: android.os.RemoteException -> L2d
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: android.os.RemoteException -> L2d
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r4)     // Catch: android.os.RemoteException -> L2d
            r2.<init>(r4)     // Catch: android.os.RemoteException -> L2d
            java.util.Iterator r4 = r7.iterator()     // Catch: android.os.RemoteException -> L2d
        L4b:
            boolean r5 = r4.hasNext()     // Catch: android.os.RemoteException -> L2d
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r4.next()     // Catch: android.os.RemoteException -> L2d
            androidx.health.connect.client.records.Record r5 = (androidx.health.connect.client.records.Record) r5     // Catch: android.os.RemoteException -> L2d
            androidx.health.platform.client.proto.DataProto$DataPoint r5 = androidx.health.connect.client.impl.converters.records.RecordToProtoConvertersKt.toProto(r5)     // Catch: android.os.RemoteException -> L2d
            r2.add(r5)     // Catch: android.os.RemoteException -> L2d
            goto L4b
        L5f:
            com.google.common.util.concurrent.ListenableFuture r8 = r8.insertData(r2)     // Catch: android.os.RemoteException -> L2d
            r0.L$0 = r7     // Catch: android.os.RemoteException -> L2d
            r0.label = r3     // Catch: android.os.RemoteException -> L2d
            java.lang.Object r8 = kotlinx.coroutines.guava.ListenableFutureKt.await(r8, r0)     // Catch: android.os.RemoteException -> L2d
            if (r8 != r1) goto L6e
            return r1
        L6e:
            java.util.List r8 = (java.util.List) r8     // Catch: android.os.RemoteException -> L2d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r7 = r7.size()
            r0.append(r7)
            java.lang.String r7 = " records inserted."
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r0, r7)
            androidx.health.connect.client.response.InsertRecordsResponse r7 = new androidx.health.connect.client.response.InsertRecordsResponse
            r7.<init>(r8)
            return r7
        L90:
            boolean r8 = r7 instanceof android.os.DeadObjectException
            if (r8 != 0) goto Lac
            boolean r8 = r7 instanceof android.os.TransactionTooLargeException
            if (r8 == 0) goto La2
            android.os.TransactionTooLargeException r8 = new android.os.TransactionTooLargeException
            java.lang.String r0 = r7.getMessage()
            r8.<init>(r0)
            goto Lb5
        La2:
            android.os.RemoteException r8 = new android.os.RemoteException
            java.lang.String r0 = r7.getMessage()
            r8.<init>(r0)
            goto Lb5
        Lac:
            android.os.DeadObjectException r8 = new android.os.DeadObjectException
            java.lang.String r0 = r7.getMessage()
            r8.<init>(r0)
        Lb5:
            r8.initCause(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.insertRecords(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T extends androidx.health.connect.client.records.Record> java.lang.Object readRecord(@org.jetbrains.annotations.NotNull kotlin.reflect.KClass<T> r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.ReadRecordResponse<T>> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C04091
            if (r0 == 0) goto L13
            r0 = r7
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C04091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L2e
            goto L50
        L2e:
            r5 = move-exception
            goto L7c
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.health.platform.client.HealthDataAsyncClient r7 = r4.delegate     // Catch: android.os.RemoteException -> L2e
            androidx.health.platform.client.proto.RequestProto$ReadDataRequest r5 = androidx.health.connect.client.impl.converters.request.ReadDataRequestToProtoKt.toReadDataRequestProto(r5, r6)     // Catch: android.os.RemoteException -> L2e
            com.google.common.util.concurrent.ListenableFuture r5 = r7.readData(r5)     // Catch: android.os.RemoteException -> L2e
            r0.L$0 = r6     // Catch: android.os.RemoteException -> L2e
            r0.label = r3     // Catch: android.os.RemoteException -> L2e
            java.lang.Object r7 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L2e
            if (r7 != r1) goto L50
            return r1
        L50:
            androidx.health.platform.client.proto.DataProto$DataPoint r7 = (androidx.health.platform.client.proto.DataProto.DataPoint) r7     // Catch: android.os.RemoteException -> L2e
            androidx.health.connect.client.response.ReadRecordResponse r5 = new androidx.health.connect.client.response.ReadRecordResponse
            androidx.health.connect.client.records.Record r7 = androidx.health.connect.client.impl.converters.records.ProtoToRecordConvertersKt.toRecord(r7)
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.health.connect.client.impl.HealthConnectClientImpl.readRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            r5.<init>(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Reading record of "
            r7.append(r0)
            r7.append(r6)
            java.lang.String r6 = " successful."
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r7, r6)
            return r5
        L7c:
            boolean r6 = r5 instanceof android.os.DeadObjectException
            if (r6 != 0) goto L98
            boolean r6 = r5 instanceof android.os.TransactionTooLargeException
            if (r6 == 0) goto L8e
            android.os.TransactionTooLargeException r6 = new android.os.TransactionTooLargeException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto La1
        L8e:
            android.os.RemoteException r6 = new android.os.RemoteException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto La1
        L98:
            android.os.DeadObjectException r6 = new android.os.DeadObjectException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
        La1:
            r6.initCause(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.readRecord(kotlin.reflect.KClass, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T extends androidx.health.connect.client.records.Record> java.lang.Object readRecords(@org.jetbrains.annotations.NotNull androidx.health.connect.client.request.ReadRecordsRequest<T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.ReadRecordsResponse<T>> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C04101
            if (r0 == 0) goto L13
            r0 = r6
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C04101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.RemoteException -> L29
            goto L4f
        L29:
            r5 = move-exception
            goto L5d
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            int r6 = r5.getDeduplicateStrategy()
            if (r6 != 0) goto L86
            androidx.health.platform.client.HealthDataAsyncClient r6 = r4.delegate     // Catch: android.os.RemoteException -> L29
            androidx.health.platform.client.proto.RequestProto$ReadDataRangeRequest r5 = androidx.health.connect.client.impl.converters.request.ReadDataRangeRequestToProtoKt.toReadDataRangeRequestProto(r5)     // Catch: android.os.RemoteException -> L29
            com.google.common.util.concurrent.ListenableFuture r5 = r6.readDataRange(r5)     // Catch: android.os.RemoteException -> L29
            r0.label = r3     // Catch: android.os.RemoteException -> L29
            java.lang.Object r6 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L29
            if (r6 != r1) goto L4f
            return r1
        L4f:
            androidx.health.platform.client.proto.ResponseProto$ReadDataRangeResponse r6 = (androidx.health.platform.client.proto.ResponseProto.ReadDataRangeResponse) r6     // Catch: android.os.RemoteException -> L29
            androidx.health.connect.client.response.ReadRecordsResponse r5 = androidx.health.connect.client.impl.converters.response.ProtoToReadRecordsResponseKt.toReadRecordsResponse(r6)
            java.lang.String r6 = "HealthConnectClient"
            java.lang.String r0 = "Retrieve records successful."
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r0)
            return r5
        L5d:
            boolean r6 = r5 instanceof android.os.DeadObjectException
            if (r6 != 0) goto L79
            boolean r6 = r5 instanceof android.os.TransactionTooLargeException
            if (r6 == 0) goto L6f
            android.os.TransactionTooLargeException r6 = new android.os.TransactionTooLargeException
            java.lang.String r0 = r5.getMessage()
            r6.<init>(r0)
            goto L82
        L6f:
            android.os.RemoteException r6 = new android.os.RemoteException
            java.lang.String r0 = r5.getMessage()
            r6.<init>(r0)
            goto L82
        L79:
            android.os.DeadObjectException r6 = new android.os.DeadObjectException
            java.lang.String r0 = r5.getMessage()
            r6.<init>(r0)
        L82:
            r6.initCause(r5)
            throw r6
        L86:
            kotlin.NotImplementedError r5 = new kotlin.NotImplementedError
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "An operation is not implemented: "
            r6.append(r0)
            java.lang.String r0 = "Not yet implemented"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.readRecords(androidx.health.connect.client.request.ReadRecordsRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.PermissionController
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object revokeAllPermissions(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C04111
            if (r0 == 0) goto L13
            r0 = r5
            androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C04111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: android.os.RemoteException -> L29
            goto L45
        L29:
            r5 = move-exception
            goto L4f
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.health.platform.client.HealthDataAsyncClient r5 = r4.delegate     // Catch: android.os.RemoteException -> L29
            com.google.common.util.concurrent.ListenableFuture r5 = r5.revokeAllPermissions()     // Catch: android.os.RemoteException -> L29
            r0.label = r3     // Catch: android.os.RemoteException -> L29
            java.lang.Object r5 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L29
            if (r5 != r1) goto L45
            return r1
        L45:
            java.lang.String r5 = "HealthConnectClient"
            java.lang.String r0 = "Revoked all permissions."
            androidx.health.platform.client.impl.logger.Logger.debug(r5, r0)
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L4f:
            boolean r0 = r5 instanceof android.os.DeadObjectException
            if (r0 != 0) goto L6b
            boolean r0 = r5 instanceof android.os.TransactionTooLargeException
            if (r0 == 0) goto L61
            android.os.TransactionTooLargeException r0 = new android.os.TransactionTooLargeException
            java.lang.String r1 = r5.getMessage()
            r0.<init>(r1)
            goto L74
        L61:
            android.os.RemoteException r0 = new android.os.RemoteException
            java.lang.String r1 = r5.getMessage()
            r0.<init>(r1)
            goto L74
        L6b:
            android.os.DeadObjectException r0 = new android.os.DeadObjectException
            java.lang.String r1 = r5.getMessage()
            r0.<init>(r1)
        L74:
            r0.initCause(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.revokeAllPermissions(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object updateRecords(@org.jetbrains.annotations.NotNull java.util.List<? extends androidx.health.connect.client.records.Record> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C04121
            if (r0 == 0) goto L13
            r0 = r8
            androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C04121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: android.os.RemoteException -> L2d
            goto L6e
        L2d:
            r7 = move-exception
            goto L8b
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.health.platform.client.HealthDataAsyncClient r8 = r6.delegate     // Catch: android.os.RemoteException -> L2d
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: android.os.RemoteException -> L2d
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r4)     // Catch: android.os.RemoteException -> L2d
            r2.<init>(r4)     // Catch: android.os.RemoteException -> L2d
            java.util.Iterator r4 = r7.iterator()     // Catch: android.os.RemoteException -> L2d
        L4b:
            boolean r5 = r4.hasNext()     // Catch: android.os.RemoteException -> L2d
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r4.next()     // Catch: android.os.RemoteException -> L2d
            androidx.health.connect.client.records.Record r5 = (androidx.health.connect.client.records.Record) r5     // Catch: android.os.RemoteException -> L2d
            androidx.health.platform.client.proto.DataProto$DataPoint r5 = androidx.health.connect.client.impl.converters.records.RecordToProtoConvertersKt.toProto(r5)     // Catch: android.os.RemoteException -> L2d
            r2.add(r5)     // Catch: android.os.RemoteException -> L2d
            goto L4b
        L5f:
            com.google.common.util.concurrent.ListenableFuture r8 = r8.updateData(r2)     // Catch: android.os.RemoteException -> L2d
            r0.L$0 = r7     // Catch: android.os.RemoteException -> L2d
            r0.label = r3     // Catch: android.os.RemoteException -> L2d
            java.lang.Object r8 = kotlinx.coroutines.guava.ListenableFutureKt.await(r8, r0)     // Catch: android.os.RemoteException -> L2d
            if (r8 != r1) goto L6e
            return r1
        L6e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r7 = r7.size()
            r8.append(r7)
            java.lang.String r7 = " records updated."
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r8, r7)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L8b:
            boolean r8 = r7 instanceof android.os.DeadObjectException
            if (r8 != 0) goto La7
            boolean r8 = r7 instanceof android.os.TransactionTooLargeException
            if (r8 == 0) goto L9d
            android.os.TransactionTooLargeException r8 = new android.os.TransactionTooLargeException
            java.lang.String r0 = r7.getMessage()
            r8.<init>(r0)
            goto Lb0
        L9d:
            android.os.RemoteException r8 = new android.os.RemoteException
            java.lang.String r0 = r7.getMessage()
            r8.<init>(r0)
            goto Lb0
        La7:
            android.os.DeadObjectException r8 = new android.os.DeadObjectException
            java.lang.String r0 = r7.getMessage()
            r8.<init>(r0)
        Lb0:
            r8.initCause(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.updateRecords(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public HealthConnectClientImpl(@NotNull Context context, @NotNull String providerPackageName) {
        HealthConnectFeatures healthConnectFeaturesApkImpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providerPackageName, "providerPackageName");
        HealthDataAsyncClient client = HealthDataService.a.getClient(context, providerPackageName);
        if (Intrinsics.areEqual(providerPackageName, "com.google.android.apps.healthdata")) {
            healthConnectFeaturesApkImpl = new HealthConnectFeaturesApkImpl(context, providerPackageName);
        } else {
            healthConnectFeaturesApkImpl = HealthConnectFeaturesUnavailableImpl.b;
        }
        this(client, healthConnectFeaturesApkImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.health.connect.client.HealthConnectClient
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object deleteRecords(@org.jetbrains.annotations.NotNull kotlin.reflect.KClass<? extends androidx.health.connect.client.records.Record> r5, @org.jetbrains.annotations.NotNull androidx.health.connect.client.time.TimeRangeFilter r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r7
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L29
            goto L49
        L29:
            r5 = move-exception
            goto L53
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.health.platform.client.HealthDataAsyncClient r7 = r4.delegate     // Catch: android.os.RemoteException -> L29
            androidx.health.platform.client.proto.RequestProto$DeleteDataRangeRequest r5 = androidx.health.connect.client.impl.converters.request.DeleteDataRangeRequestToProtoKt.toDeleteDataRangeRequestProto(r5, r6)     // Catch: android.os.RemoteException -> L29
            com.google.common.util.concurrent.ListenableFuture r5 = r7.deleteDataRange(r5)     // Catch: android.os.RemoteException -> L29
            r0.label = r3     // Catch: android.os.RemoteException -> L29
            java.lang.Object r5 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L29
            if (r5 != r1) goto L49
            return r1
        L49:
            java.lang.String r5 = "HealthConnectClient"
            java.lang.String r6 = "Records deletion successful."
            androidx.health.platform.client.impl.logger.Logger.debug(r5, r6)
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L53:
            boolean r6 = r5 instanceof android.os.DeadObjectException
            if (r6 != 0) goto L6f
            boolean r6 = r5 instanceof android.os.TransactionTooLargeException
            if (r6 == 0) goto L65
            android.os.TransactionTooLargeException r6 = new android.os.TransactionTooLargeException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto L78
        L65:
            android.os.RemoteException r6 = new android.os.RemoteException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto L78
        L6f:
            android.os.DeadObjectException r6 = new android.os.DeadObjectException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
        L78:
            r6.initCause(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.deleteRecords(kotlin.reflect.KClass, androidx.health.connect.client.time.TimeRangeFilter, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
