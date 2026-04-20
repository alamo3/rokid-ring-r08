package com.realsil.sdk.bbpro.core.peripheral;

import android.content.Context;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralParameters;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayer;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Peripheral {
    public static boolean DBG = true;
    public static boolean VDBG = true;
    public PeripheralParameters f;
    public Context mContext;
    public String mDeviceAddress;
    public TransportLayer mTransportLayer;
    public int b;
    public int c = this.b;
    public boolean connectProcedureRunning = false;
    public final Object d = new Object();
    public final TransportLayerCallback mTransportCallback = new TransportLayerCallback() { // from class: com.realsil.sdk.bbpro.core.peripheral.Peripheral.1
        @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback
        public void onAckReceive(AckPacket ackPacket) {
            super.onAckReceive(ackPacket);
            Peripheral.this.processAckPacket(ackPacket);
        }

        @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback
        public void onConnectionStateChanged(String str, int i) {
            super.onConnectionStateChanged(str, i);
            if (Peripheral.this.isDeviceChanged(str)) {
                ZLogger.d("device changed, just ignore here");
            } else {
                Peripheral.this.updateConnectionState(i);
            }
        }

        @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback
        public void onDataReceive(TransportLayerPacket transportLayerPacket) {
            super.onDataReceive(transportLayerPacket);
            Peripheral.this.processEventPacket(transportLayerPacket);
        }
    };
    public List e = new CopyOnWriteArrayList();
    public ThreadPoolExecutor a = new ThreadPoolExecutor(10, 10, 1000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.AbortPolicy());

    public Peripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        this.mDeviceAddress = "";
        this.mContext = context;
        this.mDeviceAddress = str;
        this.f = peripheralParameters;
    }

    public boolean a(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = this.a;
        if (threadPoolExecutor == null) {
            ZLogger.d("syncExecutor == null");
            return false;
        }
        threadPoolExecutor.execute(runnable);
        return true;
    }

    public boolean addIgnoreAckEvent(int i) {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return false;
        }
        transportLayer.addIgnoreAckEvent(i);
        return true;
    }

    public void destroy() {
        ZLogger.v(VDBG, "destroy peripheral...");
        disconnect();
        ThreadPoolExecutor threadPoolExecutor = this.a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer != null) {
            transportLayer.destroy();
            this.mTransportLayer = null;
        }
    }

    public abstract BeeError disconnect();

    public abstract int getChannelType();

    public int getConnState() {
        return this.b;
    }

    public abstract int getConnectState();

    public String getDeviceAddress() {
        return this.mDeviceAddress;
    }

    public PeripheralParameters getPeripheralParameters() {
        if (this.f == null) {
            this.f = new PeripheralParameters.Builder().build();
        }
        return this.f;
    }

    public abstract boolean isConnected();

    public boolean isConnectionStateChanged() {
        return this.b != this.c;
    }

    public boolean isDeviceChanged(String str) {
        if (str == null) {
            return false;
        }
        if (this.mDeviceAddress != null) {
            return !r0.equals(str);
        }
        return true;
    }

    public abstract boolean isDisConnected();

    public void processAckPacket(AckPacket ackPacket) {
        synchronized (this.d) {
            try {
                List list = this.e;
                if (list == null || list.isEmpty()) {
                    ZLogger.v(VDBG, "no callback registered");
                } else {
                    Iterator it = this.e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onAckReceive(this, ackPacket);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void processEventPacket(TransportLayerPacket transportLayerPacket) {
        synchronized (this.d) {
            try {
                List list = this.e;
                if (list == null || list.isEmpty()) {
                    ZLogger.v(VDBG, "no callback registered");
                } else {
                    Iterator it = this.e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onDataReceive(this, transportLayerPacket);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int reconnect() {
        return 17;
    }

    public void registerPeripheralCallback(@NonNull PeripheralCallback peripheralCallback) {
        synchronized (this.d) {
            try {
                if (this.e == null) {
                    this.e = new CopyOnWriteArrayList();
                }
                if (!this.e.contains(peripheralCallback)) {
                    this.e.add(peripheralCallback);
                }
                if (VDBG) {
                    ZLogger.v("callback's size=" + this.e.size());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean removeIgnoreAckEvent(int i) {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return false;
        }
        transportLayer.removeIgnoreAckEvent(i);
        return true;
    }

    public abstract BeeError sendVendorCommand(Command command);

    public BeeError sendVendorPayload(byte[] bArr) {
        return sendVendorCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public void unregisterPeripheralCallback(PeripheralCallback peripheralCallback) {
        synchronized (this.d) {
            try {
                List list = this.e;
                if (list != null) {
                    list.remove(peripheralCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void updateConnectionState(int i) {
        int i2 = this.b;
        if (i != i2) {
            ZLogger.v(DBG, String.format(Locale.US, "connect state 0x%04X -> 0x%04X", Integer.valueOf(i2), Integer.valueOf(i)));
        }
        this.c = this.b;
        this.b = i;
        a(i);
    }

    public void a(int i) {
        synchronized (this.d) {
            try {
                List list = this.e;
                if (list != null && !list.isEmpty()) {
                    Iterator it = this.e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onConnectionStateChanged(this, i);
                    }
                } else {
                    ZLogger.v(VDBG, "no callback registered");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
