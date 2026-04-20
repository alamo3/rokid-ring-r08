package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class UiMessageUtils implements Handler.Callback {
    public static final boolean f = UtilsBridge.isAppDebug();
    public final Handler a;
    public final UiMessage b;
    public final SparseArray c;
    public final List d;
    public final List e;

    public static final class LazyHolder {
        public static final UiMessageUtils a = new UiMessageUtils();

        private LazyHolder() {
        }
    }

    public static final class UiMessage {
        public Message a;

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(Message message) {
            this.a = message;
        }

        public int getId() {
            return this.a.what;
        }

        public Object getObject() {
            return this.a.obj;
        }

        public String toString() {
            return "{ id=" + getId() + ", obj=" + getObject() + " }";
        }

        private UiMessage(Message message) {
            this.a = message;
        }
    }

    public interface UiMessageCallback {
        void handleMessage(@NonNull UiMessage uiMessage);
    }

    public static UiMessageUtils getInstance() {
        return LazyHolder.a;
    }

    private void logMessageHandling(@NonNull UiMessage uiMessage) {
        if (uiMessage == null) {
            throw new NullPointerException("Argument 'msg' of type UiMessage (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        List list = (List) this.c.get(uiMessage.getId());
        if ((list == null || list.size() == 0) && this.d.size() == 0) {
            Log.w("UiMessageUtils", "Delivering FAILED for message ID " + uiMessage.getId() + ". No listeners. " + uiMessage.toString());
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Delivering message ID ");
        sb.append(uiMessage.getId());
        sb.append(", Specific listeners: ");
        if (list == null || list.size() == 0) {
            sb.append(0);
        } else {
            sb.append(list.size());
            sb.append(" [");
            for (int i = 0; i < list.size(); i++) {
                sb.append(((UiMessageCallback) list.get(i)).getClass().getSimpleName());
                if (i < list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
        }
        sb.append(", Universal listeners: ");
        synchronized (this.d) {
            try {
                if (this.d.size() == 0) {
                    sb.append(0);
                } else {
                    sb.append(this.d.size());
                    sb.append(" [");
                    for (int i2 = 0; i2 < this.d.size(); i2++) {
                        sb.append(((UiMessageCallback) this.d.get(i2)).getClass().getSimpleName());
                        if (i2 < this.d.size() - 1) {
                            sb.append(",");
                        }
                    }
                    sb.append("], Message: ");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append(uiMessage.toString());
        Log.v("UiMessageUtils", sb.toString());
    }

    public void addListener(int i, @NonNull UiMessageCallback uiMessageCallback) {
        if (uiMessageCallback == null) {
            throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        synchronized (this.c) {
            try {
                List arrayList = (List) this.c.get(i);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.c.put(i, arrayList);
                }
                if (!arrayList.contains(uiMessageCallback)) {
                    arrayList.add(uiMessageCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        this.b.setMessage(message);
        if (f) {
            logMessageHandling(this.b);
        }
        synchronized (this.c) {
            try {
                List list = (List) this.c.get(message.what);
                if (list != null) {
                    if (list.size() == 0) {
                        this.c.remove(message.what);
                    } else {
                        this.e.addAll(list);
                        Iterator it = this.e.iterator();
                        while (it.hasNext()) {
                            ((UiMessageCallback) it.next()).handleMessage(this.b);
                        }
                        this.e.clear();
                    }
                }
            } finally {
            }
        }
        synchronized (this.d) {
            try {
                if (this.d.size() > 0) {
                    this.e.addAll(this.d);
                    Iterator it2 = this.e.iterator();
                    while (it2.hasNext()) {
                        ((UiMessageCallback) it2.next()).handleMessage(this.b);
                    }
                    this.e.clear();
                }
            } finally {
            }
        }
        this.b.setMessage(null);
        return true;
    }

    public void removeListener(@NonNull UiMessageCallback uiMessageCallback) {
        if (uiMessageCallback == null) {
            throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        synchronized (this.d) {
            try {
                if (f && !this.d.contains(uiMessageCallback)) {
                    Log.w("UiMessageUtils", "Trying to remove a listener that is not registered. " + uiMessageCallback.toString());
                }
                this.d.remove(uiMessageCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeListeners(int i) {
        List list;
        if (f && ((list = (List) this.c.get(i)) == null || list.size() == 0)) {
            Log.w("UiMessageUtils", "Trying to remove specific listeners that are not registered. ID " + i);
        }
        synchronized (this.c) {
            this.c.delete(i);
        }
    }

    public final void send(int i) {
        this.a.sendEmptyMessage(i);
    }

    private UiMessageUtils() {
        this.a = new Handler(Looper.getMainLooper(), this);
        this.b = new UiMessage(null);
        this.c = new SparseArray();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final void send(int i, @NonNull Object obj) {
        if (obj == null) {
            throw new NullPointerException("Argument 'obj' of type Object (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        Handler handler = this.a;
        handler.sendMessage(handler.obtainMessage(i, obj));
    }

    public void removeListener(int i, @NonNull UiMessageCallback uiMessageCallback) {
        if (uiMessageCallback != null) {
            synchronized (this.c) {
                try {
                    List list = (List) this.c.get(i);
                    if (list != null && !list.isEmpty()) {
                        if (f && !list.contains(uiMessageCallback)) {
                            Log.w("UiMessageUtils", "Trying to remove specific listener that is not registered. ID " + i + ", " + uiMessageCallback);
                            return;
                        }
                        list.remove(uiMessageCallback);
                    } else if (f) {
                        Log.w("UiMessageUtils", "Trying to remove specific listener that is not registered. ID " + i + ", " + uiMessageCallback);
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void addListener(@NonNull UiMessageCallback uiMessageCallback) {
        if (uiMessageCallback != null) {
            synchronized (this.d) {
                try {
                    if (!this.d.contains(uiMessageCallback)) {
                        this.d.add(uiMessageCallback);
                    } else if (f) {
                        Log.w("UiMessageUtils", "Listener is already added. " + uiMessageCallback.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'listener' of type UiMessageCallback (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
