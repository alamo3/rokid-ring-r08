package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class MessageThreadUtil<T> implements ThreadUtil<T> {

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1, reason: invalid class name */
    public class AnonymousClass1 implements ThreadUtil.MainThreadCallback<T> {
        public final MessageQueue a = new MessageQueue();
        public final Handler b = new Handler(Looper.getMainLooper());
        public Runnable c = new Runnable() { // from class: androidx.recyclerview.widget.MessageThreadUtil.1.1
            @Override // java.lang.Runnable
            public void run() {
                SyncQueueItem next = AnonymousClass1.this.a.next();
                while (next != null) {
                    int i = next.b;
                    if (i == 1) {
                        AnonymousClass1.this.d.updateItemCount(next.c, next.d);
                    } else if (i == 2) {
                        AnonymousClass1.this.d.addTile(next.c, (TileList.Tile) next.h);
                    } else if (i != 3) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + next.b);
                    } else {
                        AnonymousClass1.this.d.removeTile(next.c, next.d);
                    }
                    next = AnonymousClass1.this.a.next();
                }
            }
        };
        public final /* synthetic */ ThreadUtil.MainThreadCallback d;

        public AnonymousClass1(ThreadUtil.MainThreadCallback mainThreadCallback) {
            this.d = mainThreadCallback;
        }

        private void sendMessage(SyncQueueItem syncQueueItem) {
            this.a.sendMessage(syncQueueItem);
            this.b.post(this.c);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public void addTile(int i, TileList.Tile<T> tile) {
            sendMessage(SyncQueueItem.obtainMessage(2, i, tile));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public void removeTile(int i, int i2) {
            sendMessage(SyncQueueItem.obtainMessage(3, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public void updateItemCount(int i, int i2) {
            sendMessage(SyncQueueItem.obtainMessage(1, i, i2));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2, reason: invalid class name */
    public class AnonymousClass2 implements ThreadUtil.BackgroundCallback<T> {
        public final MessageQueue a = new MessageQueue();
        public final Executor b = AsyncTask.THREAD_POOL_EXECUTOR;
        public AtomicBoolean c = new AtomicBoolean(false);
        public Runnable d = new Runnable() { // from class: androidx.recyclerview.widget.MessageThreadUtil.2.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    SyncQueueItem next = AnonymousClass2.this.a.next();
                    if (next == null) {
                        AnonymousClass2.this.c.set(false);
                        return;
                    }
                    int i = next.b;
                    if (i == 1) {
                        AnonymousClass2.this.a.removeMessages(1);
                        AnonymousClass2.this.e.refresh(next.c);
                    } else if (i == 2) {
                        AnonymousClass2.this.a.removeMessages(2);
                        AnonymousClass2.this.a.removeMessages(3);
                        AnonymousClass2.this.e.updateRange(next.c, next.d, next.e, next.f, next.g);
                    } else if (i == 3) {
                        AnonymousClass2.this.e.loadTile(next.c, next.d);
                    } else if (i != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + next.b);
                    } else {
                        AnonymousClass2.this.e.recycleTile((TileList.Tile) next.h);
                    }
                }
            }
        };
        public final /* synthetic */ ThreadUtil.BackgroundCallback e;

        public AnonymousClass2(ThreadUtil.BackgroundCallback backgroundCallback) {
            this.e = backgroundCallback;
        }

        private void maybeExecuteBackgroundRunnable() {
            if (this.c.compareAndSet(false, true)) {
                this.b.execute(this.d);
            }
        }

        private void sendMessage(SyncQueueItem syncQueueItem) {
            this.a.sendMessage(syncQueueItem);
            maybeExecuteBackgroundRunnable();
        }

        private void sendMessageAtFrontOfQueue(SyncQueueItem syncQueueItem) {
            this.a.sendMessageAtFrontOfQueue(syncQueueItem);
            maybeExecuteBackgroundRunnable();
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void loadTile(int i, int i2) {
            sendMessage(SyncQueueItem.obtainMessage(3, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void recycleTile(TileList.Tile<T> tile) {
            sendMessage(SyncQueueItem.obtainMessage(4, 0, tile));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void refresh(int i) {
            sendMessageAtFrontOfQueue(SyncQueueItem.obtainMessage(1, i, (Object) null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void updateRange(int i, int i2, int i3, int i4, int i5) {
            sendMessageAtFrontOfQueue(SyncQueueItem.obtainMessage(2, i, i2, i3, i4, i5, null));
        }
    }

    public static class MessageQueue {
        public SyncQueueItem a;

        public synchronized SyncQueueItem next() {
            SyncQueueItem syncQueueItem = this.a;
            if (syncQueueItem == null) {
                return null;
            }
            this.a = syncQueueItem.a;
            return syncQueueItem;
        }

        public synchronized void removeMessages(int i) {
            SyncQueueItem syncQueueItem;
            while (true) {
                try {
                    syncQueueItem = this.a;
                    if (syncQueueItem == null || syncQueueItem.b != i) {
                        break;
                    }
                    this.a = syncQueueItem.a;
                    syncQueueItem.recycle();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (syncQueueItem != null) {
                SyncQueueItem syncQueueItem2 = syncQueueItem.a;
                while (syncQueueItem2 != null) {
                    SyncQueueItem syncQueueItem3 = syncQueueItem2.a;
                    if (syncQueueItem2.b == i) {
                        syncQueueItem.a = syncQueueItem3;
                        syncQueueItem2.recycle();
                    } else {
                        syncQueueItem = syncQueueItem2;
                    }
                    syncQueueItem2 = syncQueueItem3;
                }
            }
        }

        public synchronized void sendMessage(SyncQueueItem syncQueueItem) {
            SyncQueueItem syncQueueItem2 = this.a;
            if (syncQueueItem2 == null) {
                this.a = syncQueueItem;
                return;
            }
            while (true) {
                SyncQueueItem syncQueueItem3 = syncQueueItem2.a;
                if (syncQueueItem3 == null) {
                    syncQueueItem2.a = syncQueueItem;
                    return;
                }
                syncQueueItem2 = syncQueueItem3;
            }
        }

        public synchronized void sendMessageAtFrontOfQueue(SyncQueueItem syncQueueItem) {
            syncQueueItem.a = this.a;
            this.a = syncQueueItem;
        }
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    public ThreadUtil.BackgroundCallback<T> getBackgroundProxy(ThreadUtil.BackgroundCallback<T> backgroundCallback) {
        return new AnonymousClass2(backgroundCallback);
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    public ThreadUtil.MainThreadCallback<T> getMainThreadProxy(ThreadUtil.MainThreadCallback<T> mainThreadCallback) {
        return new AnonymousClass1(mainThreadCallback);
    }

    public static class SyncQueueItem {
        public static SyncQueueItem i;
        public static final Object j = new Object();
        public SyncQueueItem a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public Object h;

        public static SyncQueueItem obtainMessage(int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            SyncQueueItem syncQueueItem;
            synchronized (j) {
                try {
                    syncQueueItem = i;
                    if (syncQueueItem == null) {
                        syncQueueItem = new SyncQueueItem();
                    } else {
                        i = syncQueueItem.a;
                        syncQueueItem.a = null;
                    }
                    syncQueueItem.b = i2;
                    syncQueueItem.c = i3;
                    syncQueueItem.d = i4;
                    syncQueueItem.e = i5;
                    syncQueueItem.f = i6;
                    syncQueueItem.g = i7;
                    syncQueueItem.h = obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return syncQueueItem;
        }

        public void recycle() {
            this.a = null;
            this.g = 0;
            this.f = 0;
            this.e = 0;
            this.d = 0;
            this.c = 0;
            this.b = 0;
            this.h = null;
            synchronized (j) {
                try {
                    SyncQueueItem syncQueueItem = i;
                    if (syncQueueItem != null) {
                        this.a = syncQueueItem;
                    }
                    i = this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static SyncQueueItem obtainMessage(int i2, int i3, int i4) {
            return obtainMessage(i2, i3, i4, 0, 0, 0, null);
        }

        public static SyncQueueItem obtainMessage(int i2, int i3, Object obj) {
            return obtainMessage(i2, i3, 0, 0, 0, 0, obj);
        }
    }
}
