package androidx.health.platform.client.impl.ipc.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.health.platform.client.impl.logger.Logger;
import com.google.common.base.Preconditions;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes2.dex */
@NotThreadSafe
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ServiceConnection implements android.content.ServiceConnection {
    public final Context a;
    public final ConnectionConfiguration c;
    public final ExecutionTracker d;
    public final Callback f;
    public IBinder g;
    public volatile boolean h;
    public int i;
    public final Queue b = new ConcurrentLinkedQueue();
    public final Map e = new HashMap();
    public final IBinder.DeathRecipient j = new IBinder.DeathRecipient() { // from class: com.realsil.sdk.bbpro.b2.b
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            this.a.lambda$new$0();
        }
    };

    public interface Callback {
        boolean isBindToSelfEnabled();

        void onConnected(ServiceConnection serviceConnection);

        void onDisconnected(ServiceConnection serviceConnection, long j);
    }

    public ServiceConnection(Context context, ConnectionConfiguration connectionConfiguration, ExecutionTracker executionTracker, Callback callback) {
        this.a = (Context) Preconditions.checkNotNull(context);
        this.c = (ConnectionConfiguration) Preconditions.checkNotNull(connectionConfiguration);
        this.d = (ExecutionTracker) Preconditions.checkNotNull(executionTracker);
        this.f = (Callback) Preconditions.checkNotNull(callback);
    }

    private void cancelAllOperationsInQueue(Throwable th) {
        for (QueueOperation queueOperation : new ArrayList(this.b)) {
            if (this.b.remove(queueOperation)) {
                queueOperation.setException(th);
            }
        }
    }

    private void cleanOnDeath(IBinder iBinder) {
        try {
            iBinder.linkToDeath(this.j, 0);
        } catch (RemoteException e) {
            Logger.warning("ServiceConnection", "Cannot link to death, binder already died. Cleaning operations.", e);
            handleRetriableDisconnection(e);
        }
    }

    private String getBindPackageName() {
        return this.f.isBindToSelfEnabled() ? this.a.getPackageName() : this.c.getPackageName();
    }

    private static int getRetryDelayMs(int i) {
        return 200 << i;
    }

    private void handleNonRetriableDisconnection(Throwable th) {
        this.i = 10;
        handleRetriableDisconnection(th);
    }

    private synchronized void handleRetriableDisconnection(Throwable th) {
        if (isConnected()) {
            Logger.warning("ServiceConnection", "Connection is already re-established. No need to reconnect again");
            return;
        }
        clearConnection(th);
        if (this.i < 10) {
            Logger.warning("ServiceConnection", "WCS SDK Client '" + this.c.getClientName() + "' disconnected, retrying connection. Retry attempt: " + this.i, th);
            this.f.onDisconnected(this, (long) getRetryDelayMs(this.i));
        } else {
            Logger.error("ServiceConnection", "Connection disconnected and maximum number of retries reached.", th);
        }
    }

    private boolean isConnected() {
        IBinder iBinder = this.g;
        return iBinder != null && iBinder.isBinderAlive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        Logger.warning("ServiceConnection", "Binder died for client:" + this.c.getClientName());
        handleRetriableDisconnection(new RemoteException("Binder died"));
    }

    private void tryClearConnection() {
        if (this.h) {
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Logger.error("ServiceConnection", "Failed to unbind the service. Ignoring and continuing", e);
            }
            this.h = false;
        }
        IBinder iBinder = this.g;
        if (iBinder != null) {
            try {
                iBinder.unlinkToDeath(this.j, 0);
            } catch (NoSuchElementException e2) {
                Logger.error("ServiceConnection", "mDeathRecipient not linked", e2);
            }
            this.g = null;
        }
        Logger.debug("ServiceConnection", "unbindService called");
    }

    @VisibleForTesting
    public void clearConnection(Throwable th) {
        tryClearConnection();
        this.d.cancelPendingFutures(th);
        cancelAllOperationsInQueue(th);
    }

    public boolean clearConnectionIfIdle() {
        if (!this.b.isEmpty() || !this.e.isEmpty()) {
            return false;
        }
        tryClearConnection();
        return true;
    }

    public void connect() {
        if (this.h) {
            return;
        }
        try {
            this.h = this.a.bindService(new Intent().setPackage(getBindPackageName()).setAction(this.c.getBindAction()), this, GattError.GATT_INTERNAL_ERROR);
            if (this.h) {
                return;
            }
            Logger.error("ServiceConnection", "Connection to service is not available for package '" + this.c.getPackageName() + "' and action '" + this.c.getBindAction() + "'.");
            handleNonRetriableDisconnection(new RemoteException("Binding to service failed"));
        } catch (SecurityException e) {
            Logger.warning("ServiceConnection", "Failed to bind connection '" + this.c.getKey() + "', no permission or service not found.", e);
            this.h = false;
            this.g = null;
            throw e;
        }
    }

    public void enqueue(QueueOperation queueOperation) {
        if (isConnected()) {
            execute(queueOperation);
        } else {
            this.b.add(queueOperation);
            connect();
        }
    }

    @VisibleForTesting
    public void execute(QueueOperation queueOperation) {
        try {
            queueOperation.trackExecution(this.d);
            queueOperation.execute((IBinder) Preconditions.checkNotNull(this.g));
        } catch (DeadObjectException e) {
            handleRetriableDisconnection(e);
        } catch (RemoteException e2) {
            e = e2;
            queueOperation.setException(e);
        } catch (RuntimeException e3) {
            e = e3;
            queueOperation.setException(e);
        }
    }

    public void flushQueue() {
        for (QueueOperation queueOperation : new ArrayList(this.b)) {
            if (this.b.remove(queueOperation)) {
                execute(queueOperation);
            }
        }
    }

    public void maybeReconnect() {
        if (this.e.isEmpty()) {
            Logger.debug("ServiceConnection", "No listeners registered, service " + this.c.getClientName() + " is not automatically reconnected.");
            return;
        }
        this.i++;
        Logger.debug("ServiceConnection", "Listeners for service " + this.c.getClientName() + " are registered, reconnecting.");
        connect();
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        Logger.error("ServiceConnection", "Binding died for client '" + this.c.getClientName() + "'.");
        handleRetriableDisconnection(new RemoteException("Binding died"));
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        Logger.error("ServiceConnection", "Cannot bind client '" + this.c.getClientName() + "', binder is null");
        handleRetriableDisconnection(new RemoteException("Null binding"));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Logger.debug("ServiceConnection", "onServiceConnected(), componentName = " + componentName);
        if (iBinder == null) {
            Logger.error("ServiceConnection", "Service connected but binder is null.");
            return;
        }
        this.i = 0;
        cleanOnDeath(iBinder);
        this.g = iBinder;
        this.f.onConnected(this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Logger.debug("ServiceConnection", "onServiceDisconnected(), componentName = " + componentName);
    }

    public void reRegisterAllListeners() {
        for (Map.Entry entry : this.e.entrySet()) {
            Logger.debug("ServiceConnection", "Re-registering listener: " + entry.getKey());
            execute((QueueOperation) entry.getValue());
        }
    }

    public void refreshServiceVersion() {
        this.b.add(this.c.getRefreshVersionOperation());
    }

    public void registerListener(ListenerKey listenerKey, QueueOperation queueOperation) {
        this.e.put(listenerKey, queueOperation);
        if (isConnected()) {
            enqueue(queueOperation);
        } else {
            connect();
        }
    }

    public void unregisterListener(ListenerKey listenerKey, QueueOperation queueOperation) {
        this.e.remove(listenerKey);
        enqueue(queueOperation);
    }
}
