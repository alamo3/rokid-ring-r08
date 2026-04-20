package com.realsil.sdk.bbpro;

import android.content.Context;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralManager;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralParameters;
import com.realsil.sdk.bbpro.i.b;
import com.realsil.sdk.bbpro.k.c;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MultiPeripheralConnectionManager {
    public static BeeProParams c;
    public static volatile MultiPeripheralConnectionManager d;
    public Context a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public MultiPeripheralConnectionManager(Context context) {
        this.a = context;
        c.a(this.a);
        com.realsil.sdk.bbpro.d.c.a(this.a);
        b.a(this.a);
    }

    public static BeeProParams getBeeProParams() {
        if (c == null) {
            c = new BeeProParams();
        }
        return c;
    }

    public static synchronized MultiPeripheralConnectionManager getInstance(Context context) {
        try {
            if (d == null) {
                synchronized (MultiPeripheralConnectionManager.class) {
                    try {
                        if (d == null) {
                            d = new MultiPeripheralConnectionManager(context.getApplicationContext());
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    public final synchronized PeripheralConnectionManager a(String str) {
        PeripheralConnectionManager peripheralConnectionManager;
        ZLogger.v("addPeripheralConnectionManager:" + str);
        peripheralConnectionManager = new PeripheralConnectionManager(this.a, str);
        peripheralConnectionManager.initialize(getBeeProParams());
        this.b.put(str, peripheralConnectionManager);
        return peripheralConnectionManager;
    }

    public synchronized PeripheralConnectionManager getPeripheralConnectionManager(String str) {
        if (this.b.containsKey(str)) {
            return (PeripheralConnectionManager) this.b.get(str);
        }
        return a(str);
    }

    public boolean initialize(BeeProParams beeProParams) {
        c = beeProParams;
        ZLogger.d("initialize MultiPeripheralConnectionManager:" + getBeeProParams().toString());
        PeripheralManager.getInstance().setupPeripheralParameters(new PeripheralParameters.Builder().serverEnabled(beeProParams.isServerEnabled()).listenA2dp(beeProParams.isListenA2dp()).listenHfp(beeProParams.isListenHfp()).connectA2dp(beeProParams.isConnectA2dp()).syncDataWhenConnected(beeProParams.isSyncDataWhenConnected()).bindHfpDisconnection(beeProParams.isBindHfpDisconnection()).uuid(beeProParams.getUuid()).transport(beeProParams.getTransport()).build());
        return true;
    }

    public synchronized void removePeripheralConnectionManager(String str) {
        PeripheralConnectionManager peripheralConnectionManager;
        try {
            ZLogger.v("removePeripheralConnectionManager:" + str);
            if (this.b.containsKey(str) && (peripheralConnectionManager = (PeripheralConnectionManager) this.b.get(str)) != null) {
                peripheralConnectionManager.destroy();
            }
            this.b.remove(str);
        } catch (Throwable th) {
            throw th;
        }
    }
}
