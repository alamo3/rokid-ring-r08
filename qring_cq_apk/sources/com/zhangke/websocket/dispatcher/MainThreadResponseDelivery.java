package com.zhangke.websocket.dispatcher;

import android.text.TextUtils;
import com.zhangke.websocket.SocketListener;
import com.zhangke.websocket.response.ErrorResponse;
import com.zhangke.websocket.util.ThreadUtil;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import org.java_websocket.framing.Framedata;

/* JADX INFO: loaded from: classes4.dex */
public class MainThreadResponseDelivery implements ResponseDelivery {
    public static final Object b = new Object();
    public static Queue c;
    public final List a = new ArrayList();

    /* JADX INFO: renamed from: com.zhangke.websocket.dispatcher.MainThreadResponseDelivery$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RUNNABLE_TYPE.values().length];
            a = iArr;
            try {
                iArr[RUNNABLE_TYPE.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RUNNABLE_TYPE.CONNECT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RUNNABLE_TYPE.DISCONNECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RUNNABLE_TYPE.SEND_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RUNNABLE_TYPE.STRING_MSG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RUNNABLE_TYPE.BYTE_BUFFER_MSG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RUNNABLE_TYPE.PING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RUNNABLE_TYPE.PONG.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum RUNNABLE_TYPE {
        NON,
        CONNECTED,
        CONNECT_FAILED,
        DISCONNECT,
        SEND_ERROR,
        STRING_MSG,
        BYTE_BUFFER_MSG,
        PING,
        PONG
    }

    private CallbackRunnable getRunnable() {
        if (c == null) {
            c = new ArrayDeque(5);
        }
        CallbackRunnable callbackRunnable = (CallbackRunnable) c.poll();
        return callbackRunnable == null ? new CallbackRunnable(null) : callbackRunnable;
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery
    public void addListener(SocketListener socketListener) {
        if (socketListener == null || this.a.contains(socketListener)) {
            return;
        }
        synchronized (b) {
            this.a.add(socketListener);
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery
    public void clear() {
        if (this.a.isEmpty()) {
            return;
        }
        synchronized (b) {
            this.a.clear();
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public void onConnectFailed(Throwable th) {
        if (isEmpty()) {
            return;
        }
        if (!ThreadUtil.checkMainThread()) {
            CallbackRunnable runnable = getRunnable();
            runnable.h = RUNNABLE_TYPE.CONNECT_FAILED;
            runnable.c = th;
            runnable.a = this.a;
            ThreadUtil.runOnMainThread(runnable);
            return;
        }
        synchronized (b) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((SocketListener) it.next()).onConnectFailed(th);
                }
            } finally {
            }
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public void onConnected() {
        if (isEmpty()) {
            return;
        }
        if (!ThreadUtil.checkMainThread()) {
            CallbackRunnable runnable = getRunnable();
            runnable.h = RUNNABLE_TYPE.CONNECTED;
            runnable.a = this.a;
            ThreadUtil.runOnMainThread(runnable);
            return;
        }
        synchronized (b) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((SocketListener) it.next()).onConnected();
                }
            } finally {
            }
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public void onDisconnect() {
        if (isEmpty()) {
            return;
        }
        if (!ThreadUtil.checkMainThread()) {
            CallbackRunnable runnable = getRunnable();
            runnable.h = RUNNABLE_TYPE.DISCONNECT;
            runnable.a = this.a;
            ThreadUtil.runOnMainThread(runnable);
            return;
        }
        synchronized (b) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((SocketListener) it.next()).onDisconnect();
                }
            } finally {
            }
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public <T> void onMessage(String str, T t) {
        if (isEmpty() || str == null) {
            return;
        }
        if (ThreadUtil.checkMainThread()) {
            synchronized (b) {
                try {
                    Iterator it = this.a.iterator();
                    while (it.hasNext()) {
                        ((SocketListener) it.next()).onMessage(str, t);
                    }
                } finally {
                }
            }
            return;
        }
        CallbackRunnable runnable = getRunnable();
        runnable.h = RUNNABLE_TYPE.STRING_MSG;
        runnable.d = str;
        runnable.g = t;
        runnable.a = this.a;
        ThreadUtil.runOnMainThread(runnable);
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public void onPing(Framedata framedata) {
        if (isEmpty()) {
            return;
        }
        if (!ThreadUtil.checkMainThread()) {
            CallbackRunnable runnable = getRunnable();
            runnable.h = RUNNABLE_TYPE.PING;
            runnable.f = framedata;
            runnable.a = this.a;
            ThreadUtil.runOnMainThread(runnable);
            return;
        }
        synchronized (b) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((SocketListener) it.next()).onPing(framedata);
                }
            } finally {
            }
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public void onPong(Framedata framedata) {
        if (isEmpty()) {
            return;
        }
        if (!ThreadUtil.checkMainThread()) {
            CallbackRunnable runnable = getRunnable();
            runnable.h = RUNNABLE_TYPE.PONG;
            runnable.f = framedata;
            runnable.a = this.a;
            ThreadUtil.runOnMainThread(runnable);
            return;
        }
        synchronized (b) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((SocketListener) it.next()).onPong(framedata);
                }
            } finally {
            }
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public void onSendDataError(ErrorResponse errorResponse) {
        if (isEmpty() || errorResponse == null) {
            return;
        }
        if (!ThreadUtil.checkMainThread()) {
            CallbackRunnable runnable = getRunnable();
            runnable.h = RUNNABLE_TYPE.SEND_ERROR;
            runnable.b = errorResponse;
            runnable.a = this.a;
            ThreadUtil.runOnMainThread(runnable);
            return;
        }
        synchronized (b) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((SocketListener) it.next()).onSendDataError(errorResponse);
                }
            } finally {
            }
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery
    public void removeListener(SocketListener socketListener) {
        if (socketListener == null || isEmpty() || !this.a.contains(socketListener)) {
            return;
        }
        synchronized (b) {
            this.a.remove(socketListener);
        }
    }

    public static class CallbackRunnable<T> implements Runnable {
        public List a;
        public ErrorResponse b;
        public Throwable c;
        public String d;
        public ByteBuffer e;
        public Framedata f;
        public Object g;
        public RUNNABLE_TYPE h;

        private CallbackRunnable() {
            this.h = RUNNABLE_TYPE.NON;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            List list;
            RUNNABLE_TYPE runnable_type;
            RUNNABLE_TYPE runnable_type2;
            try {
                if (this.h != RUNNABLE_TYPE.NON && (list = this.a) != null && !list.isEmpty() && (((runnable_type = this.h) != RUNNABLE_TYPE.CONNECT_FAILED || this.c != null) && ((runnable_type != RUNNABLE_TYPE.SEND_ERROR || this.b != null) && ((runnable_type != RUNNABLE_TYPE.STRING_MSG || !TextUtils.isEmpty(this.d)) && (((runnable_type2 = this.h) != RUNNABLE_TYPE.BYTE_BUFFER_MSG || this.e != null) && ((runnable_type2 != RUNNABLE_TYPE.PING || this.f != null) && (runnable_type2 != RUNNABLE_TYPE.PONG || this.f != null))))))) {
                    synchronized (MainThreadResponseDelivery.b) {
                        try {
                            switch (AnonymousClass1.a[this.h.ordinal()]) {
                                case 1:
                                    Iterator it = this.a.iterator();
                                    while (it.hasNext()) {
                                        ((SocketListener) it.next()).onConnected();
                                    }
                                    break;
                                case 2:
                                    Iterator it2 = this.a.iterator();
                                    while (it2.hasNext()) {
                                        ((SocketListener) it2.next()).onConnectFailed(this.c);
                                    }
                                    break;
                                case 3:
                                    Iterator it3 = this.a.iterator();
                                    while (it3.hasNext()) {
                                        ((SocketListener) it3.next()).onDisconnect();
                                    }
                                    break;
                                case 4:
                                    Iterator it4 = this.a.iterator();
                                    while (it4.hasNext()) {
                                        ((SocketListener) it4.next()).onSendDataError(this.b);
                                    }
                                    break;
                                case 5:
                                    Iterator it5 = this.a.iterator();
                                    while (it5.hasNext()) {
                                        ((SocketListener) it5.next()).onMessage(this.d, this.g);
                                    }
                                    break;
                                case 6:
                                    Iterator it6 = this.a.iterator();
                                    while (it6.hasNext()) {
                                        ((SocketListener) it6.next()).onMessage(this.e, this.g);
                                    }
                                    break;
                                case 7:
                                    Iterator it7 = this.a.iterator();
                                    while (it7.hasNext()) {
                                        ((SocketListener) it7.next()).onPing(this.f);
                                    }
                                    break;
                                case 8:
                                    Iterator it8 = this.a.iterator();
                                    while (it8.hasNext()) {
                                        ((SocketListener) it8.next()).onPong(this.f);
                                    }
                                    break;
                            }
                            this.a = null;
                            this.b = null;
                            this.c = null;
                            this.d = null;
                            this.e = null;
                            this.f = null;
                            this.g = null;
                        } finally {
                        }
                    }
                }
            } finally {
                MainThreadResponseDelivery.c.offer(this);
            }
        }

        public /* synthetic */ CallbackRunnable(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    @Override // com.zhangke.websocket.dispatcher.ResponseDelivery, com.zhangke.websocket.SocketListener
    public <T> void onMessage(ByteBuffer byteBuffer, T t) {
        if (isEmpty() || byteBuffer == null) {
            return;
        }
        if (ThreadUtil.checkMainThread()) {
            synchronized (b) {
                try {
                    Iterator it = this.a.iterator();
                    while (it.hasNext()) {
                        ((SocketListener) it.next()).onMessage(byteBuffer, t);
                    }
                } finally {
                }
            }
            return;
        }
        CallbackRunnable runnable = getRunnable();
        runnable.h = RUNNABLE_TYPE.BYTE_BUFFER_MSG;
        runnable.e = byteBuffer;
        runnable.g = t;
        runnable.a = this.a;
        ThreadUtil.runOnMainThread(runnable);
    }
}
