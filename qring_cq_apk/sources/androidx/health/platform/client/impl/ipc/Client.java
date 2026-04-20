package androidx.health.platform.client.impl.ipc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.health.platform.client.impl.ipc.Client;
import androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation;
import androidx.health.platform.client.impl.ipc.internal.ConnectionConfiguration;
import androidx.health.platform.client.impl.ipc.internal.ConnectionManager;
import androidx.health.platform.client.impl.ipc.internal.ExecutionTracker;
import androidx.health.platform.client.impl.ipc.internal.ListenerKey;
import androidx.health.platform.client.impl.ipc.internal.QueueOperation;
import com.google.common.base.Function;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class Client<S extends IInterface> {
    public final ConnectionConfiguration a;
    public final ConnectionManager b;
    public final ServiceGetter c;
    public final RemoteOperation d;
    public volatile int e = -1;

    public interface ServiceGetter<S> {
        S getService(IBinder iBinder);
    }

    public Client(ClientConfiguration clientConfiguration, ConnectionManager connectionManager, final ServiceGetter<S> serviceGetter, final RemoteOperation<S, Integer> remoteOperation) {
        this.a = new ConnectionConfiguration(clientConfiguration.getServicePackageName(), clientConfiguration.getApiClientName(), clientConfiguration.getBindAction(), new QueueOperation() { // from class: androidx.health.platform.client.impl.ipc.Client.1
            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void execute(IBinder iBinder) throws RemoteException {
                Client.this.e = ((Integer) remoteOperation.execute((IInterface) serviceGetter.getService(iBinder))).intValue();
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public ConnectionConfiguration getConnectionConfiguration() {
                return Client.this.a;
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void setException(Throwable th) {
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public QueueOperation trackExecution(ExecutionTracker executionTracker) {
                return this;
            }
        });
        this.b = connectionManager;
        this.c = serviceGetter;
        this.d = remoteOperation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$0(RemoteOperation remoteOperation, IInterface iInterface, SettableFuture settableFuture) throws RemoteException {
        settableFuture.set(remoteOperation.execute(iInterface));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$getCurrentRemoteVersion$1(Integer num) {
        this.e = num.intValue();
        return Integer.valueOf(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerListener$2(RemoteOperation remoteOperation, IInterface iInterface, SettableFuture settableFuture) throws RemoteException {
        settableFuture.set(remoteOperation.execute(iInterface));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$unregisterListener$3(RemoteOperation remoteOperation, IInterface iInterface, SettableFuture settableFuture) throws RemoteException {
        settableFuture.set(remoteOperation.execute(iInterface));
    }

    public <R> QueueOperation createQueueOperation(final RemoteFutureOperation<S, R> remoteFutureOperation, final SettableFuture<R> settableFuture) {
        return new BaseQueueOperation(this.a) { // from class: androidx.health.platform.client.impl.ipc.Client.3
            @Override // androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation, androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void execute(IBinder iBinder) throws RemoteException {
                remoteFutureOperation.execute(Client.this.getService(iBinder), settableFuture);
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation, androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void setException(Throwable th) {
                settableFuture.setException(th);
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation, androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public QueueOperation trackExecution(ExecutionTracker executionTracker) {
                executionTracker.track(settableFuture);
                return this;
            }
        };
    }

    public <R> ListenableFuture<R> execute(final RemoteOperation<S, R> remoteOperation) {
        return execute(new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.a2.c
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                Client.lambda$execute$0(remoteOperation, (IInterface) obj, settableFuture);
            }
        });
    }

    public <R> ListenableFuture<R> executeWithVersionCheck(final int i, final RemoteFutureOperation<S, R> remoteFutureOperation) {
        final SettableFuture settableFutureCreate = SettableFuture.create();
        Futures.addCallback(getCurrentRemoteVersion(false), new FutureCallback<Integer>() { // from class: androidx.health.platform.client.impl.ipc.Client.2
            @Override // com.google.common.util.concurrent.FutureCallback
            public void onFailure(Throwable th) {
                settableFutureCreate.setException(th);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public void onSuccess(Integer num) {
                if (num.intValue() >= i) {
                    Client client = Client.this;
                    client.b.scheduleForExecution(client.createQueueOperation(remoteFutureOperation, settableFutureCreate));
                } else {
                    Client client2 = Client.this;
                    client2.b.scheduleForExecution(new BaseQueueOperation(client2.a));
                    settableFutureCreate.setException(Client.this.getApiVersionCheckFailureException(num.intValue(), i));
                }
            }
        }, MoreExecutors.directExecutor());
        return settableFutureCreate;
    }

    public Exception getApiVersionCheckFailureException(int i, int i2) {
        return new ApiVersionException(i, i2);
    }

    public ConnectionConfiguration getConnectionConfiguration() {
        return this.a;
    }

    public ConnectionManager getConnectionManager() {
        return this.b;
    }

    public ListenableFuture<Integer> getCurrentRemoteVersion(boolean z) {
        return (this.e == -1 || z) ? Futures.transform(execute(this.d), new Function() { // from class: com.realsil.sdk.bbpro.a2.b
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.lambda$getCurrentRemoteVersion$1((Integer) obj);
            }
        }, MoreExecutors.directExecutor()) : Futures.immediateFuture(Integer.valueOf(this.e));
    }

    public S getService(IBinder iBinder) {
        return (S) this.c.getService(iBinder);
    }

    public <R> ListenableFuture<R> registerListener(ListenerKey listenerKey, final RemoteOperation<S, R> remoteOperation) {
        return registerListener(listenerKey, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.a2.a
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                Client.lambda$registerListener$2(remoteOperation, (IInterface) obj, settableFuture);
            }
        });
    }

    public <R> ListenableFuture<R> unregisterListener(ListenerKey listenerKey, final RemoteOperation<S, R> remoteOperation) {
        return unregisterListener(listenerKey, new RemoteFutureOperation() { // from class: com.realsil.sdk.bbpro.a2.d
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, SettableFuture settableFuture) throws RemoteException {
                Client.lambda$unregisterListener$3(remoteOperation, (IInterface) obj, settableFuture);
            }
        });
    }

    public <R> ListenableFuture<R> execute(RemoteFutureOperation<S, R> remoteFutureOperation) {
        SettableFuture<R> settableFutureCreate = SettableFuture.create();
        this.b.scheduleForExecution(createQueueOperation(remoteFutureOperation, settableFutureCreate));
        return settableFutureCreate;
    }

    public <R> ListenableFuture<R> registerListener(ListenerKey listenerKey, RemoteFutureOperation<S, R> remoteFutureOperation) {
        SettableFuture<R> settableFutureCreate = SettableFuture.create();
        this.b.registerListener(listenerKey, createQueueOperation(remoteFutureOperation, settableFutureCreate));
        return settableFutureCreate;
    }

    public <R> ListenableFuture<R> unregisterListener(ListenerKey listenerKey, RemoteFutureOperation<S, R> remoteFutureOperation) {
        SettableFuture<R> settableFutureCreate = SettableFuture.create();
        this.b.unregisterListener(listenerKey, createQueueOperation(remoteFutureOperation, settableFutureCreate));
        return settableFutureCreate;
    }
}
