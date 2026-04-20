package androidx.health.connect.client.impl.platform.aggregate;

import androidx.annotation.RequiresApi;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.records.BloodPressureRecord;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.NutritionRecord;
import androidx.health.connect.client.records.Record;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.request.AggregateGroupByDurationRequest;
import androidx.health.connect.client.request.AggregateGroupByPeriodRequest;
import androidx.health.connect.client.request.AggregateRequest;
import androidx.health.connect.client.request.ReadRecordsRequest;
import com.baidu.location.BDLocation;
import com.bumptech.glide.request.target.Target;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 34)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\u0004\u0010\t\u001a\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0004\u0010\f\u001aF\u0010\u0014\u001a\u00028\u0001\"\b\b\u0000\u0010\u000e*\u00020\r\"\u0004\b\u0001\u0010\u000f*\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015\u001a7\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0016\"\b\b\u0000\u0010\u000e*\u00020\r*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/health/connect/client/HealthConnectClient;", "Landroidx/health/connect/client/request/AggregateRequest;", "request", "Landroidx/health/connect/client/aggregate/AggregationResult;", "aggregateFallback", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/records/Record;", "T", "R", "Landroidx/health/connect/client/request/ReadRecordsRequest;", "readRecordsRequest", "Landroidx/health/connect/client/impl/platform/aggregate/Aggregator;", "aggregator", "aggregate", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/ReadRecordsRequest;Landroidx/health/connect/client/impl/platform/aggregate/Aggregator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "readRecordsFlow", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/ReadRecordsRequest;)Lkotlinx/coroutines/flow/Flow;", "", "Lkotlin/reflect/KClass;", "a", "Ljava/util/Set;", "AGGREGATION_FALLBACK_RECORD_TYPES", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthConnectClientAggregationExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthConnectClientAggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/HealthConnectClientAggregationExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 SeriesRecordAggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/SeriesRecordAggregationExtensionsKt\n+ 6 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n1#1,179:1\n1271#2,2:180\n1285#2,4:182\n2730#2,7:227\n1271#2,2:234\n1285#2,4:236\n1536#2:280\n1045#2:290\n1271#2,2:291\n1285#2,4:293\n1536#2:337\n1045#2:351\n483#3,7:186\n483#3,7:240\n483#3,7:297\n125#4:193\n152#4,2:194\n154#4:226\n76#4:247\n96#4,2:248\n98#4,3:277\n76#4:304\n96#4,2:305\n98#4,3:334\n125#4:347\n152#4,3:348\n68#5,10:196\n68#5,10:206\n68#5,10:216\n85#5,9:250\n85#5,9:259\n85#5,9:268\n103#5,9:307\n103#5,9:316\n103#5,9:325\n211#6:281\n53#6:282\n80#6,4:283\n213#6:287\n85#6:288\n214#6:289\n211#6:338\n53#6:339\n80#6,4:340\n213#6:344\n85#6:345\n214#6:346\n*S KotlinDebug\n*F\n+ 1 HealthConnectClientAggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/HealthConnectClientAggregationExtensionsKt\n*L\n53#1:180,2\n53#1:182,4\n74#1:227,7\n81#1:234,2\n81#1:236,4\n99#1:280\n108#1:290\n114#1:291,2\n114#1:293,4\n132#1:337\n153#1:351\n59#1:186,7\n87#1:240,7\n120#1:297,7\n60#1:193\n60#1:194,2\n60#1:226\n88#1:247\n88#1:248,2\n88#1:277,3\n121#1:304\n121#1:305,2\n121#1:334,3\n152#1:347\n152#1:348,3\n66#1:196,10\n68#1:206,10\n70#1:216,10\n92#1:250,9\n94#1:259,9\n95#1:268,9\n125#1:307,9\n127#1:316,9\n128#1:325,9\n100#1:281\n100#1:282\n100#1:283,4\n100#1:287\n100#1:288\n100#1:289\n135#1:338\n135#1:339\n135#1:340,4\n135#1:344\n135#1:345\n135#1:346\n*E\n"})
public final class HealthConnectClientAggregationExtensionsKt {
    public static final Set a = SetsKt.setOf((Object[]) new KClass[]{Reflection.getOrCreateKotlinClass(BloodPressureRecord.class), Reflection.getOrCreateKotlinClass(CyclingPedalingCadenceRecord.class), Reflection.getOrCreateKotlinClass(NutritionRecord.class), Reflection.getOrCreateKotlinClass(SpeedRecord.class), Reflection.getOrCreateKotlinClass(StepsCadenceRecord.class)});

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt", f = "HealthConnectClientAggregationExtensions.kt", i = {0}, l = {BDLocation.TypeCoarseLocation}, m = "aggregate", n = {"aggregator"}, s = {"L$0"})
    public static final class AnonymousClass1<T extends Record, R> extends ContinuationImpl {
        Object L$0;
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
            return HealthConnectClientAggregationExtensionsKt.aggregate(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregateFallback$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt", f = "HealthConnectClientAggregationExtensions.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {64, 197, 67, 207, 217}, m = "aggregateFallback", n = {"$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class C04241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04241(Continuation<? super C04241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientAggregationExtensionsKt.aggregateFallback((HealthConnectClient) null, (AggregateRequest) null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregateFallback$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt", f = "HealthConnectClientAggregationExtensions.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {90, 196, 93, 205, 214}, m = "aggregateFallback", n = {"$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class C04252 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04252(Continuation<? super C04252> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientAggregationExtensionsKt.aggregateFallback((HealthConnectClient) null, (AggregateGroupByPeriodRequest) null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregateFallback$9, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt", f = "HealthConnectClientAggregationExtensions.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {123, 196, 126, 205, 214}, m = "aggregateFallback", n = {"$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv", "$this$aggregateFallback", "destination$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class AnonymousClass9 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass9(Continuation<? super AnonymousClass9> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return HealthConnectClientAggregationExtensionsKt.aggregateFallback((HealthConnectClient) null, (AggregateGroupByDurationRequest) null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$readRecordsFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/health/connect/client/records/Record;", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$readRecordsFlow$1", f = "HealthConnectClientAggregationExtensions.kt", i = {0, 0, 1, 1, 1}, l = {173, 174}, m = "invokeSuspend", n = {"$this$flow", "currentRequest", "$this$flow", "currentRequest", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C04261<T> extends SuspendLambda implements Function2<FlowCollector<? super List<? extends T>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ReadRecordsRequest<T> $request;
        final /* synthetic */ HealthConnectClient $this_readRecordsFlow;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04261(ReadRecordsRequest<T> readRecordsRequest, HealthConnectClient healthConnectClient, Continuation<? super C04261> continuation) {
            super(2, continuation);
            this.$request = readRecordsRequest;
            this.$this_readRecordsFlow = healthConnectClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04261 c04261 = new C04261(this.$request, this.$this_readRecordsFlow, continuation);
            c04261.L$0 = obj;
            return c04261;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0068 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0066 -> B:7:0x001d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L35
                if (r1 == r3) goto L27
                if (r1 != r2) goto L1f
                java.lang.Object r1 = r6.L$2
                androidx.health.connect.client.response.ReadRecordsResponse r1 = (androidx.health.connect.client.response.ReadRecordsResponse) r1
                java.lang.Object r4 = r6.L$1
                androidx.health.connect.client.request.ReadRecordsRequest r4 = (androidx.health.connect.client.request.ReadRecordsRequest) r4
                java.lang.Object r5 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                kotlin.ResultKt.throwOnFailure(r7)
            L1d:
                r7 = r5
                goto L69
            L1f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L27:
                java.lang.Object r1 = r6.L$1
                androidx.health.connect.client.request.ReadRecordsRequest r1 = (androidx.health.connect.client.request.ReadRecordsRequest) r1
                java.lang.Object r4 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r7)
                r5 = r4
            L33:
                r4 = r1
                goto L53
            L35:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                androidx.health.connect.client.request.ReadRecordsRequest<T> r1 = r6.$request
            L3e:
                androidx.health.connect.client.HealthConnectClient r4 = r6.$this_readRecordsFlow
                r6.L$0 = r7
                r6.L$1 = r1
                r5 = 0
                r6.L$2 = r5
                r6.label = r3
                java.lang.Object r4 = r4.readRecords(r1, r6)
                if (r4 != r0) goto L50
                return r0
            L50:
                r5 = r7
                r7 = r4
                goto L33
            L53:
                r1 = r7
                androidx.health.connect.client.response.ReadRecordsResponse r1 = (androidx.health.connect.client.response.ReadRecordsResponse) r1
                java.util.List r7 = r1.getRecords()
                r6.L$0 = r5
                r6.L$1 = r4
                r6.L$2 = r1
                r6.label = r2
                java.lang.Object r7 = r5.emit(r7, r6)
                if (r7 != r0) goto L1d
                return r0
            L69:
                java.lang.String r1 = r1.getPageToken()
                androidx.health.connect.client.request.ReadRecordsRequest r1 = r4.withPageToken$connect_client_release(r1)
                java.lang.String r4 = r1.getPageToken()
                if (r4 != 0) goto L3e
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt.C04261.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super List<? extends T>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04261) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T extends androidx.health.connect.client.records.Record, R> java.lang.Object aggregate(@org.jetbrains.annotations.NotNull androidx.health.connect.client.HealthConnectClient r4, @org.jetbrains.annotations.NotNull androidx.health.connect.client.request.ReadRecordsRequest<T> r5, @org.jetbrains.annotations.NotNull final androidx.health.connect.client.impl.platform.aggregate.Aggregator<T, R> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super R> r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregate$1 r0 = (androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregate$1 r0 = new androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregate$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r6 = r4
            androidx.health.connect.client.impl.platform.aggregate.Aggregator r6 = (androidx.health.connect.client.impl.platform.aggregate.Aggregator) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.Flow r4 = readRecordsFlow(r4, r5)
            androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregate$2 r5 = new androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt$aggregate$2
            r5.<init>()
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r4 = r4.collect(r5, r0)
            if (r4 != r1) goto L4d
            return r1
        L4d:
            java.lang.Object r4 = r6.getResult()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt.aggregate(androidx.health.connect.client.HealthConnectClient, androidx.health.connect.client.request.ReadRecordsRequest, androidx.health.connect.client.impl.platform.aggregate.Aggregator, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x02b4 -> B:69:0x02b7). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object aggregateFallback(@org.jetbrains.annotations.NotNull androidx.health.connect.client.HealthConnectClient r23, @org.jetbrains.annotations.NotNull androidx.health.connect.client.request.AggregateRequest r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.health.connect.client.aggregate.AggregationResult> r25) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt.aggregateFallback(androidx.health.connect.client.HealthConnectClient, androidx.health.connect.client.request.AggregateRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public static final <T extends Record> Flow<List<T>> readRecordsFlow(@NotNull HealthConnectClient healthConnectClient, @NotNull ReadRecordsRequest<T> request) {
        Intrinsics.checkNotNullParameter(healthConnectClient, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        return FlowKt.flow(new C04261(request, healthConnectClient, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0274 -> B:69:0x0279). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object aggregateFallback(@org.jetbrains.annotations.NotNull androidx.health.connect.client.HealthConnectClient r24, @org.jetbrains.annotations.NotNull androidx.health.connect.client.request.AggregateGroupByPeriodRequest r25, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod>> r26) {
        /*
            Method dump skipped, instruction units count: 767
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt.aggregateFallback(androidx.health.connect.client.HealthConnectClient, androidx.health.connect.client.request.AggregateGroupByPeriodRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0274 -> B:69:0x0279). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object aggregateFallback(@org.jetbrains.annotations.NotNull androidx.health.connect.client.HealthConnectClient r24, @org.jetbrains.annotations.NotNull androidx.health.connect.client.request.AggregateGroupByDurationRequest r25, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration>> r26) {
        /*
            Method dump skipped, instruction units count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.platform.aggregate.HealthConnectClientAggregationExtensionsKt.aggregateFallback(androidx.health.connect.client.HealthConnectClient, androidx.health.connect.client.request.AggregateGroupByDurationRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
