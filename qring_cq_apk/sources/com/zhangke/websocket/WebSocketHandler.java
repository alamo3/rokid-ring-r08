package com.zhangke.websocket;

import android.content.Context;
import android.content.IntentFilter;
import com.zhangke.websocket.dispatcher.ResponseProcessEngine;
import com.zhangke.websocket.util.LogImpl;
import com.zhangke.websocket.util.LogUtil;
import com.zhangke.websocket.util.Logable;
import com.zhangke.websocket.util.PermissionUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class WebSocketHandler {
    public static WebSocketEngine a;
    public static ResponseProcessEngine b;
    public static WebSocketManager c;
    public static final Object d = new HashMap();
    public static Map e;
    public static Logable f;

    private static void checkEngineNullAndInit() {
        if (a == null || b == null) {
            synchronized (WebSocketHandler.class) {
                try {
                    if (a == null) {
                        a = new WebSocketEngine();
                    }
                    if (b == null) {
                        b = new ResponseProcessEngine();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static void checkWebSocketMapNullAndInit() {
        if (e == null) {
            synchronized (d) {
                try {
                    if (e == null) {
                        e = new HashMap();
                    }
                } finally {
                }
            }
        }
    }

    public static Map<String, WebSocketManager> getAllWebSocket() {
        checkWebSocketMapNullAndInit();
        return e;
    }

    public static WebSocketManager getDefault() {
        return c;
    }

    public static Logable getLogable() {
        if (f == null) {
            f = new LogImpl();
        }
        return f;
    }

    public static WebSocketManager getWebSocket(String str) {
        checkWebSocketMapNullAndInit();
        if (e.containsKey(str)) {
            return (WebSocketManager) e.get(str);
        }
        return null;
    }

    public static WebSocketManager init(WebSocketSetting webSocketSetting) {
        if (c == null) {
            synchronized (WebSocketHandler.class) {
                try {
                    if (a == null) {
                        a = new WebSocketEngine();
                    }
                    if (b == null) {
                        b = new ResponseProcessEngine();
                    }
                    if (c == null) {
                        c = new WebSocketManager(webSocketSetting, a, b);
                    }
                } finally {
                }
            }
        } else {
            LogUtil.e("WebSocketHandler", "Default WebSocketManager exists!do not start again!");
        }
        return c;
    }

    public static WebSocketManager initGeneralWebSocket(String str, WebSocketSetting webSocketSetting) {
        checkEngineNullAndInit();
        checkWebSocketMapNullAndInit();
        synchronized (d) {
            try {
                if (e.containsKey(str)) {
                    LogUtil.e("WebSocketHandler", "WebSocketManager exists!do not start again!");
                    return (WebSocketManager) e.get(str);
                }
                WebSocketManager webSocketManager = new WebSocketManager(webSocketSetting, a, b);
                e.put(str, webSocketManager);
                return webSocketManager;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void registerNetworkChangedReceiver(Context context) {
        if (!PermissionUtil.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            LogUtil.e("WebSocketHandler", "未获取到网络状态权限，广播监听器无法注册");
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(new NetworkChangedReceiver(), intentFilter);
        } catch (Exception e2) {
            LogUtil.e("WebSocketHandler", "网络监听广播注册失败：", e2);
        }
    }

    public static WebSocketManager removeWebSocket(String str) {
        checkWebSocketMapNullAndInit();
        if (!e.containsKey(str)) {
            return null;
        }
        WebSocketManager webSocketManager = (WebSocketManager) e.get(str);
        synchronized (d) {
            e.remove(str);
        }
        return webSocketManager;
    }

    public static void setLogable(Logable logable) {
        f = logable;
    }
}
