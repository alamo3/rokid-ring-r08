package androidx.health.platform.client.impl.ipc.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.health.platform.client.impl.ipc.internal.ServiceConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class ConnectionManager implements Handler.Callback, ServiceConnection.Callback {
    public final Context a;
    public final Handler b;
    public final Map c = new HashMap();
    public boolean d;

    public static class ListenerHolder {
        public final ListenerKey a;
        public final QueueOperation b;

        public ListenerHolder(ListenerKey listenerKey, QueueOperation queueOperation) {
            this.a = listenerKey;
            this.b = queueOperation;
        }

        public ListenerKey getListenerKey() {
            return this.a;
        }

        public QueueOperation getListenerOperation() {
            return this.b;
        }
    }

    public ConnectionManager(Context context, Looper looper) {
        this.a = context;
        this.b = new Handler(looper, this);
    }

    public void delayIdleServiceUnbindCheck(ServiceConnection serviceConnection) {
        this.b.removeMessages(6, serviceConnection);
        Handler handler = this.b;
        handler.sendMessageDelayed(handler.obtainMessage(6, serviceConnection), 15000L);
    }

    @VisibleForTesting
    public ServiceConnection getConnection(ConnectionConfiguration connectionConfiguration) {
        String key = connectionConfiguration.getKey();
        ServiceConnection serviceConnection = (ServiceConnection) this.c.get(key);
        if (serviceConnection != null) {
            return serviceConnection;
        }
        ServiceConnection serviceConnection2 = new ServiceConnection(this.a, connectionConfiguration, new DefaultExecutionTracker(), this);
        this.c.put(key, serviceConnection2);
        return serviceConnection2;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                ServiceConnection serviceConnection = (ServiceConnection) message.obj;
                serviceConnection.reRegisterAllListeners();
                serviceConnection.refreshServiceVersion();
                serviceConnection.flushQueue();
                delayIdleServiceUnbindCheck(serviceConnection);
                return true;
            case 2:
                ((ServiceConnection) message.obj).maybeReconnect();
                return true;
            case 3:
                QueueOperation queueOperation = (QueueOperation) message.obj;
                ServiceConnection connection = getConnection(queueOperation.getConnectionConfiguration());
                connection.enqueue(queueOperation);
                delayIdleServiceUnbindCheck(connection);
                return true;
            case 4:
                ListenerHolder listenerHolder = (ListenerHolder) message.obj;
                ServiceConnection connection2 = getConnection(listenerHolder.getListenerOperation().getConnectionConfiguration());
                connection2.registerListener(listenerHolder.getListenerKey(), listenerHolder.getListenerOperation());
                delayIdleServiceUnbindCheck(connection2);
                return true;
            case 5:
                ListenerHolder listenerHolder2 = (ListenerHolder) message.obj;
                ServiceConnection connection3 = getConnection(listenerHolder2.getListenerOperation().getConnectionConfiguration());
                connection3.unregisterListener(listenerHolder2.getListenerKey(), listenerHolder2.getListenerOperation());
                delayIdleServiceUnbindCheck(connection3);
                return true;
            case 6:
                ServiceConnection serviceConnection2 = (ServiceConnection) message.obj;
                if (!this.b.hasMessages(3) && !this.b.hasMessages(4) && !this.b.hasMessages(5) && !serviceConnection2.clearConnectionIfIdle()) {
                    delayIdleServiceUnbindCheck(serviceConnection2);
                }
                return true;
            default:
                Log.e("ConnectionManager", "Received unknown message: " + message.what);
                return false;
        }
    }

    @Override // androidx.health.platform.client.impl.ipc.internal.ServiceConnection.Callback
    public boolean isBindToSelfEnabled() {
        return this.d;
    }

    @Override // androidx.health.platform.client.impl.ipc.internal.ServiceConnection.Callback
    public void onConnected(ServiceConnection serviceConnection) {
        Handler handler = this.b;
        handler.sendMessage(handler.obtainMessage(1, serviceConnection));
    }

    @Override // androidx.health.platform.client.impl.ipc.internal.ServiceConnection.Callback
    public void onDisconnected(ServiceConnection serviceConnection, long j) {
        Handler handler = this.b;
        handler.sendMessageDelayed(handler.obtainMessage(2, serviceConnection), j);
    }

    public void registerListener(ListenerKey listenerKey, QueueOperation queueOperation) {
        Handler handler = this.b;
        handler.sendMessage(handler.obtainMessage(4, new ListenerHolder(listenerKey, queueOperation)));
    }

    public void scheduleForExecution(QueueOperation queueOperation) {
        Handler handler = this.b;
        handler.sendMessage(handler.obtainMessage(3, queueOperation));
    }

    public void setBindToSelf(boolean z) {
        this.d = z;
    }

    public void unregisterListener(ListenerKey listenerKey, QueueOperation queueOperation) {
        Handler handler = this.b;
        handler.sendMessage(handler.obtainMessage(5, new ListenerHolder(listenerKey, queueOperation)));
    }
}
