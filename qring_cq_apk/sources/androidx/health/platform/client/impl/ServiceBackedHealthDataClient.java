package androidx.health.platform.client.impl;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.health.platform.client.HealthDataAsyncClient;
import androidx.health.platform.client.impl.ServiceBackedHealthDataClient;
import androidx.health.platform.client.impl.internal.ProviderConnectionManager;
import androidx.health.platform.client.impl.ipc.Client;
import androidx.health.platform.client.impl.ipc.ClientConfiguration;
import androidx.health.platform.client.impl.ipc.RemoteFutureOperation;
import androidx.health.platform.client.impl.ipc.RemoteOperation;
import androidx.health.platform.client.impl.ipc.internal.ConnectionManager;
import androidx.health.platform.client.impl.permission.foregroundstate.ForegroundStateChecker;
import androidx.health.platform.client.impl.permission.token.PermissionTokenManager;
import androidx.health.platform.client.permission.Permission;
import androidx.health.platform.client.proto.DataProto;
import androidx.health.platform.client.proto.PermissionProto;
import androidx.health.platform.client.proto.RequestProto;
import androidx.health.platform.client.proto.ResponseProto;
import androidx.health.platform.client.request.AggregateDataRequest;
import androidx.health.platform.client.request.DeleteDataRangeRequest;
import androidx.health.platform.client.request.DeleteDataRequest;
import androidx.health.platform.client.request.GetChangesRequest;
import androidx.health.platform.client.request.GetChangesTokenRequest;
import androidx.health.platform.client.request.ReadDataRangeRequest;
import androidx.health.platform.client.request.ReadDataRequest;
import androidx.health.platform.client.request.RegisterForDataNotificationsRequest;
import androidx.health.platform.client.request.RequestContext;
import androidx.health.platform.client.request.UnregisterFromDataNotificationsRequest;
import androidx.health.platform.client.request.UpsertDataRequest;
import androidx.health.platform.client.service.IHealthDataService;
import com.baidu.location.LocationConst;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001a0\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b \u0010\u001fJ1\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u001aH\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\u0006\u0010\u001c\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00132\u0006\u0010\u001c\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00132\u0006\u0010\u001c\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00132\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b3\u00104J\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00132\u0006\u00101\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00132\u0006\u00101\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u00132\u0006\u00101\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020>0\u00132\u0006\u00101\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010I\u001a\n F*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006J"}, d2 = {"Landroidx/health/platform/client/impl/ServiceBackedHealthDataClient;", "Landroidx/health/platform/client/impl/ipc/Client;", "Landroidx/health/platform/client/service/IHealthDataService;", "Landroidx/health/platform/client/HealthDataAsyncClient;", "Landroid/content/Context;", "context", "Landroidx/health/platform/client/impl/ipc/ClientConfiguration;", "clientConfiguration", "Landroidx/health/platform/client/impl/ipc/internal/ConnectionManager;", "connectionManager", "<init>", "(Landroid/content/Context;Landroidx/health/platform/client/impl/ipc/ClientConfiguration;Landroidx/health/platform/client/impl/ipc/internal/ConnectionManager;)V", "(Landroid/content/Context;Landroidx/health/platform/client/impl/ipc/ClientConfiguration;)V", "Landroidx/health/platform/client/request/RequestContext;", "getRequestContext", "()Landroidx/health/platform/client/request/RequestContext;", "", "Landroidx/health/platform/client/proto/PermissionProto$Permission;", "permissions", "Lcom/google/common/util/concurrent/ListenableFuture;", "getGrantedPermissions", "(Ljava/util/Set;)Lcom/google/common/util/concurrent/ListenableFuture;", "filterGrantedPermissions", "", "revokeAllPermissions", "()Lcom/google/common/util/concurrent/ListenableFuture;", "", "Landroidx/health/platform/client/proto/DataProto$DataPoint;", "dataCollection", "", "insertData", "(Ljava/util/List;)Lcom/google/common/util/concurrent/ListenableFuture;", "updateData", "Landroidx/health/platform/client/proto/RequestProto$DataTypeIdPair;", "uidsCollection", "clientIdsCollection", "deleteData", "(Ljava/util/List;Ljava/util/List;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$DeleteDataRangeRequest;", "deleteDataRange", "(Landroidx/health/platform/client/proto/RequestProto$DeleteDataRangeRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$ReadDataRequest;", "readData", "(Landroidx/health/platform/client/proto/RequestProto$ReadDataRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$ReadDataRangeRequest;", "Landroidx/health/platform/client/proto/ResponseProto$ReadDataRangeResponse;", "readDataRange", "(Landroidx/health/platform/client/proto/RequestProto$ReadDataRangeRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$AggregateDataRequest;", "request", "Landroidx/health/platform/client/proto/ResponseProto$AggregateDataResponse;", "aggregate", "(Landroidx/health/platform/client/proto/RequestProto$AggregateDataRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$GetChangesTokenRequest;", "Landroidx/health/platform/client/proto/ResponseProto$GetChangesTokenResponse;", "getChangesToken", "(Landroidx/health/platform/client/proto/RequestProto$GetChangesTokenRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$GetChangesRequest;", "Landroidx/health/platform/client/proto/ResponseProto$GetChangesResponse;", "getChanges", "(Landroidx/health/platform/client/proto/RequestProto$GetChangesRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$RegisterForDataNotificationsRequest;", "Ljava/lang/Void;", "registerForDataNotifications", "(Landroidx/health/platform/client/proto/RequestProto$RegisterForDataNotificationsRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/health/platform/client/proto/RequestProto$UnregisterFromDataNotificationsRequest;", "unregisterFromDataNotifications", "(Landroidx/health/platform/client/proto/RequestProto$UnregisterFromDataNotificationsRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "f", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "g", "Ljava/lang/String;", "callingPackageName", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
@SourceDebugExtension({"SMAP\nServiceBackedHealthDataClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceBackedHealthDataClient.kt\nandroidx/health/platform/client/impl/ServiceBackedHealthDataClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1549#2:229\n1620#2,3:230\n1549#2:233\n1620#2,3:234\n*S KotlinDebug\n*F\n+ 1 ServiceBackedHealthDataClient.kt\nandroidx/health/platform/client/impl/ServiceBackedHealthDataClient\n*L\n86#1:229\n86#1:230,3\n98#1:233\n98#1:234,3\n*E\n"})
public final class ServiceBackedHealthDataClient extends Client<IHealthDataService> implements HealthDataAsyncClient {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String callingPackageName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceBackedHealthDataClient(@NotNull Context context, @NotNull ClientConfiguration clientConfiguration, @NotNull ConnectionManager connectionManager) {
        super(clientConfiguration, connectionManager, new Client.ServiceGetter() { // from class: com.realsil.sdk.bbpro.y1.a
            @Override // androidx.health.platform.client.impl.ipc.Client.ServiceGetter
            public final Object getService(IBinder iBinder) {
                return IHealthDataService.Stub.asInterface(iBinder);
            }
        }, new RemoteOperation() { // from class: com.realsil.sdk.bbpro.y1.h
            @Override // androidx.health.platform.client.impl.ipc.RemoteOperation
            public final Object execute(Object obj) {
                return Integer.valueOf(((IHealthDataService) obj).getApiVersion());
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientConfiguration, "clientConfiguration");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        this.context = context;
        this.callingPackageName = context.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aggregate$lambda$11(ServiceBackedHealthDataClient serviceBackedHealthDataClient, RequestProto.AggregateDataRequest aggregateDataRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        AggregateDataRequest aggregateDataRequest2 = new AggregateDataRequest(aggregateDataRequest);
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.aggregate(requestContext, aggregateDataRequest2, new AggregateDataCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteData$lambda$7(ServiceBackedHealthDataClient serviceBackedHealthDataClient, DeleteDataRequest deleteDataRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.deleteData(requestContext, deleteDataRequest, new DeleteDataCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteDataRange$lambda$8(ServiceBackedHealthDataClient serviceBackedHealthDataClient, DeleteDataRangeRequest deleteDataRangeRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.deleteDataRange(requestContext, deleteDataRangeRequest, new DeleteDataRangeCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void filterGrantedPermissions$lambda$3(ServiceBackedHealthDataClient serviceBackedHealthDataClient, Set set, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new Permission((PermissionProto.Permission) it.next()));
        }
        List<Permission> list = CollectionsKt.toList(arrayList);
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.filterGrantedPermissions(requestContext, list, new FilterGrantedPermissionsCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getChanges$lambda$13(ServiceBackedHealthDataClient serviceBackedHealthDataClient, RequestProto.GetChangesRequest getChangesRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        GetChangesRequest getChangesRequest2 = new GetChangesRequest(getChangesRequest);
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.getChanges(requestContext, getChangesRequest2, new GetChangesCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getChangesToken$lambda$12(ServiceBackedHealthDataClient serviceBackedHealthDataClient, RequestProto.GetChangesTokenRequest getChangesTokenRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        GetChangesTokenRequest getChangesTokenRequest2 = new GetChangesTokenRequest(getChangesTokenRequest);
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.getChangesToken(requestContext, getChangesTokenRequest2, new GetChangesTokenCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGrantedPermissions$lambda$1(ServiceBackedHealthDataClient serviceBackedHealthDataClient, Set set, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new Permission((PermissionProto.Permission) it.next()));
        }
        List<Permission> list = CollectionsKt.toList(arrayList);
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.getGrantedPermissions(requestContext, list, new GetGrantedPermissionsCallback(resultFuture));
    }

    private final RequestContext getRequestContext() {
        String callingPackageName = this.callingPackageName;
        Intrinsics.checkNotNullExpressionValue(callingPackageName, "callingPackageName");
        return new RequestContext(callingPackageName, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, PermissionTokenManager.getCurrentToken(this.context), ForegroundStateChecker.isInForeground());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void insertData$lambda$5(ServiceBackedHealthDataClient serviceBackedHealthDataClient, UpsertDataRequest upsertDataRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.insertData(requestContext, upsertDataRequest, new InsertDataCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readData$lambda$9(ServiceBackedHealthDataClient serviceBackedHealthDataClient, ReadDataRequest readDataRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.readData(requestContext, readDataRequest, new ReadDataCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readDataRange$lambda$10(ServiceBackedHealthDataClient serviceBackedHealthDataClient, ReadDataRangeRequest readDataRangeRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.readDataRange(requestContext, readDataRangeRequest, new ReadDataRangeCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerForDataNotifications$lambda$14(ServiceBackedHealthDataClient serviceBackedHealthDataClient, RequestProto.RegisterForDataNotificationsRequest registerForDataNotificationsRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        RegisterForDataNotificationsRequest registerForDataNotificationsRequest2 = new RegisterForDataNotificationsRequest(registerForDataNotificationsRequest);
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.registerForDataNotifications(requestContext, registerForDataNotificationsRequest2, new RegisterForDataNotificationsCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void revokeAllPermissions$lambda$4(ServiceBackedHealthDataClient serviceBackedHealthDataClient, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.revokeAllPermissions(requestContext, new RevokeAllPermissionsCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterFromDataNotifications$lambda$15(ServiceBackedHealthDataClient serviceBackedHealthDataClient, RequestProto.UnregisterFromDataNotificationsRequest unregisterFromDataNotificationsRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        UnregisterFromDataNotificationsRequest unregisterFromDataNotificationsRequest2 = new UnregisterFromDataNotificationsRequest(unregisterFromDataNotificationsRequest);
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.unregisterFromDataNotifications(requestContext, unregisterFromDataNotificationsRequest2, new UnregisterFromDataNotificationsCallback(resultFuture));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateData$lambda$6(ServiceBackedHealthDataClient serviceBackedHealthDataClient, UpsertDataRequest upsertDataRequest, IHealthDataService iHealthDataService, SettableFuture resultFuture) throws RemoteException {
        RequestContext requestContext = serviceBackedHealthDataClient.getRequestContext();
        Intrinsics.checkNotNullExpressionValue(resultFuture, "resultFuture");
        iHealthDataService.updateData(requestContext, upsertDataRequest, new UpdateDataCallback(resultFuture));
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<ResponseProto.AggregateDataResponse> aggregate(@NotNull final RequestProto.AggregateDataRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.d
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.aggregate$lambda$11(this.a, request, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…)\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Unit> deleteData(@NotNull List<RequestProto.DataTypeIdPair> uidsCollection, @NotNull List<RequestProto.DataTypeIdPair> clientIdsCollection) {
        Intrinsics.checkNotNullParameter(uidsCollection, "uidsCollection");
        Intrinsics.checkNotNullParameter(clientIdsCollection, "clientIdsCollection");
        final DeleteDataRequest deleteDataRequest = new DeleteDataRequest(uidsCollection, clientIdsCollection);
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.g
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.deleteData$lambda$7(this.a, deleteDataRequest, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…(resultFuture))\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Unit> deleteDataRange(@NotNull RequestProto.DeleteDataRangeRequest dataCollection) {
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        final DeleteDataRangeRequest deleteDataRangeRequest = new DeleteDataRangeRequest(dataCollection);
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.i
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.deleteDataRange$lambda$8(this.a, deleteDataRangeRequest, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…)\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Set<PermissionProto.Permission>> filterGrantedPermissions(@NotNull final Set<PermissionProto.Permission> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(Math.min(1, 5), new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.j
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.filterGrantedPermissions$lambda$3(this.a, permissions, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…)\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<ResponseProto.GetChangesResponse> getChanges(@NotNull final RequestProto.GetChangesRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.b
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.getChanges$lambda$13(this.a, request, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…)\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<ResponseProto.GetChangesTokenResponse> getChangesToken(@NotNull final RequestProto.GetChangesTokenRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.c
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.getChangesToken$lambda$12(this.a, request, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…)\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Set<PermissionProto.Permission>> getGrantedPermissions(@NotNull final Set<PermissionProto.Permission> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.e
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.getGrantedPermissions$lambda$1(this.a, permissions, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…)\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<List<String>> insertData(@NotNull List<DataProto.DataPoint> dataCollection) {
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        final UpsertDataRequest upsertDataRequest = new UpsertDataRequest(dataCollection);
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.n
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.insertData$lambda$5(this.a, upsertDataRequest, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…(resultFuture))\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<DataProto.DataPoint> readData(@NotNull RequestProto.ReadDataRequest dataCollection) {
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        final ReadDataRequest readDataRequest = new ReadDataRequest(dataCollection);
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.p
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.readData$lambda$9(this.a, readDataRequest, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…(resultFuture))\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<ResponseProto.ReadDataRangeResponse> readDataRange(@NotNull RequestProto.ReadDataRangeRequest dataCollection) {
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        final ReadDataRangeRequest readDataRangeRequest = new ReadDataRangeRequest(dataCollection);
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.m
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.readDataRange$lambda$10(this.a, readDataRangeRequest, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…(resultFuture))\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Void> registerForDataNotifications(@NotNull final RequestProto.RegisterForDataNotificationsRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(Math.min(1, 2), new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.l
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.registerForDataNotifications$lambda$14(this.a, request, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…,\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Unit> revokeAllPermissions() {
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.k
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.revokeAllPermissions$lambda$4(this.a, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…)\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Void> unregisterFromDataNotifications(@NotNull final RequestProto.UnregisterFromDataNotificationsRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(Math.min(1, 2), new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.o
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.unregisterFromDataNotifications$lambda$15(this.a, request, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…,\n            )\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    @Override // androidx.health.platform.client.HealthDataAsyncClient
    @NotNull
    public ListenableFuture<Unit> updateData(@NotNull List<DataProto.DataPoint> dataCollection) {
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        final UpsertDataRequest upsertDataRequest = new UpsertDataRequest(dataCollection);
        ListenableFuture listenableFutureExecuteWithVersionCheck = executeWithVersionCheck(1, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.y1.f
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                ServiceBackedHealthDataClient.updateData$lambda$6(this.a, upsertDataRequest, (IHealthDataService) obj, settableFuture);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenableFutureExecuteWithVersionCheck, "executeWithVersionCheck(…(resultFuture))\n        }");
        return listenableFutureExecuteWithVersionCheck;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceBackedHealthDataClient(@NotNull Context context, @NotNull ClientConfiguration clientConfiguration) {
        this(context, clientConfiguration, ProviderConnectionManager.a.getInstance(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientConfiguration, "clientConfiguration");
    }
}
