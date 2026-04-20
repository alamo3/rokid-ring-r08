package com.realsil.sdk.core.bluetooth.connection.legacy;

import android.bluetooth.BluetoothSocket;
import androidx.annotation.NonNull;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.legacy.SppConnParameters;
import com.realsil.sdk.core.c.c;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class BluetoothSppManager {
    public static UUID UUID_SECURE = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public static volatile BluetoothSppManager f;
    public BluetoothSpp b;
    public volatile boolean c;
    public final Object d = new Object();
    public final c e = new c(this);
    public CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public static BluetoothSppManager getInstance() {
        return f;
    }

    public static synchronized void initialize() {
        if (f == null) {
            synchronized (BluetoothSppManager.class) {
                try {
                    if (f == null) {
                        f = new BluetoothSppManager();
                    }
                } finally {
                }
            }
        }
    }

    public final BluetoothSpp a() {
        if (this.b == null) {
            this.b = new BluetoothSpp(UUID_SECURE, this.e);
        }
        return this.b;
    }

    public synchronized boolean connect(@NonNull String str, BluetoothSocket bluetoothSocket, @NonNull BluetoothSppCallback bluetoothSppCallback) {
        register(bluetoothSppCallback);
        if (getConnectionState() == 2) {
            String deviceAddress = a().getDeviceAddress();
            if (deviceAddress != null && deviceAddress.equals(str)) {
                bluetoothSppCallback.onConnectionStateChanged((BluetoothClient) a(), true, 2);
                return true;
            }
            ZLogger.d("current connected device is conflict with the connecting device");
        }
        boolean zConnect = a().connect(new SppConnParameters.Builder(str).bluetoothSocket(bluetoothSocket).build());
        if (zConnect) {
            return zConnect;
        }
        unregister(bluetoothSppCallback);
        return zConnect;
    }

    public void destroy() {
        synchronized (this.a) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = this.a;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        disconnect();
    }

    public void disconnect() {
        a().stop();
    }

    public int getConnectionState() {
        return a().getConnectionState();
    }

    public void notifyAck() {
        synchronized (this.d) {
            this.c = true;
            this.d.notifyAll();
        }
    }

    public void register(BluetoothSppCallback bluetoothSppCallback) {
        synchronized (this.a) {
            try {
                if (this.a == null) {
                    this.a = new CopyOnWriteArrayList();
                }
                if (!this.a.contains(bluetoothSppCallback)) {
                    this.a.add(bluetoothSppCallback);
                }
                ZLogger.v("callback's size=" + this.a.size());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized boolean sendPacket(byte[] bArr, boolean z) {
        if (bArr == null) {
            return false;
        }
        if (!z) {
            try {
                this.c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!a().write(bArr)) {
            ZLogger.w("send spp data failed");
            return false;
        }
        if (z) {
            return true;
        }
        synchronized (this.d) {
            if (this.c) {
                return true;
            }
            try {
                this.d.wait(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return this.c;
        }
    }

    public void unregister(BluetoothSppCallback bluetoothSppCallback) {
        synchronized (this.a) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = this.a;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(bluetoothSppCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean write(byte[] bArr) {
        return a().write(bArr);
    }

    public synchronized boolean connect(@NonNull String str, @NonNull BluetoothSppCallback bluetoothSppCallback) {
        register(bluetoothSppCallback);
        if (getConnectionState() == 2) {
            String deviceAddress = a().getDeviceAddress();
            if (deviceAddress != null && deviceAddress.equals(str)) {
                ZLogger.d("connection already connected");
                bluetoothSppCallback.onConnectionStateChanged((BluetoothClient) a(), true, 2);
                return true;
            }
            ZLogger.d("current connected device is conflict with the connecting device");
        }
        boolean zConnect = a().connect(new SppConnParameters.Builder(str).build());
        if (zConnect) {
            return zConnect;
        }
        unregister(bluetoothSppCallback);
        return zConnect;
    }
}
