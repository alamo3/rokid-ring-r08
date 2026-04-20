package com.realsil.sdk.core.bluetooth.connection.legacy;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothSocket;
import com.realsil.sdk.core.bluetooth.BluetoothProfileManager;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.c.a;
import com.realsil.sdk.core.c.b;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class BluetoothSpp extends BluetoothClient {
    public boolean initialized;
    public boolean k;
    public SppConnParameters l;
    public UUID m;
    public a n;
    public b o;
    public int p;
    public final Object q;
    public volatile Boolean r;
    public static final UUID s = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public static boolean FLUSH_ENABLED = true;

    public BluetoothSpp(BluetoothSppCallback bluetoothSppCallback) {
        this(s, bluetoothSppCallback);
    }

    public static void i(BluetoothSpp bluetoothSpp) {
        ZLogger.v(bluetoothSpp.DBG, "connectionLost");
        bluetoothSpp.updateConnectionState(0);
        synchronized (bluetoothSpp.q) {
            bluetoothSpp.r = Boolean.FALSE;
        }
        bluetoothSpp.start();
    }

    public static void l(BluetoothSpp bluetoothSpp) {
        if (bluetoothSpp.k) {
            bluetoothSpp.k = false;
            int i = bluetoothSpp.c;
            if (i != 1) {
                ZLogger.v(bluetoothSpp.VDBG, String.format("mConnState=0x%04X", Integer.valueOf(i)));
            } else {
                int bondState = bluetoothSpp.getBondState();
                ZLogger.v(bluetoothSpp.VDBG, String.format("bondState=0x%02X", Integer.valueOf(bondState)));
                if (bondState == 12) {
                    int connectionState = BluetoothProfileManager.getInstance().getConnectionState(1, bluetoothSpp.mDeviceAddress);
                    ZLogger.v(bluetoothSpp.VDBG, String.format("hfpState=0x%02X", Integer.valueOf(connectionState)));
                    if (connectionState == 2) {
                        bluetoothSpp.e();
                        return;
                    }
                }
            }
        }
        ZLogger.v(bluetoothSpp.DBG, "connectionFailed");
        bluetoothSpp.updateConnectionState(0);
        synchronized (bluetoothSpp.q) {
            bluetoothSpp.r = Boolean.FALSE;
        }
        bluetoothSpp.start();
    }

    public synchronized boolean connect(SppConnParameters sppConnParameters) {
        if (sppConnParameters == null) {
            ZLogger.v("connParameters can not be null or empty");
            return false;
        }
        if (sppConnParameters.getDeviceAddress() == null) {
            ZLogger.v("device can not be null or empty");
            return false;
        }
        String str = this.mDeviceAddress;
        if (str != null) {
            if (str.equals(sppConnParameters.getDeviceAddress())) {
                int i = this.c;
                if (i == 2) {
                    ZLogger.v(this.DBG, "device already connected");
                    updateConnectionState(2);
                    return true;
                }
                if (i == 1) {
                    ZLogger.v(this.DBG, "device is already at connecting state");
                    updateConnectionState(1);
                    return true;
                }
            } else {
                int i2 = this.c;
                if (i2 == 2) {
                    ZLogger.v(this.DBG, "other device already connected");
                    d();
                    return false;
                }
                if (i2 == 1) {
                    ZLogger.v(this.DBG, "other device is at connecting state");
                    d();
                    return false;
                }
            }
        }
        this.k = true;
        return a(sppConnParameters);
    }

    public synchronized void connected(BluetoothSocket bluetoothSocket, String str) {
        ZLogger.d(this.DBG, "spp connected: " + str);
        this.mDeviceAddress = str;
        d();
        b bVar = new b(this, bluetoothSocket);
        this.o = bVar;
        bVar.start();
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public synchronized void destroy() {
        super.destroy();
        stop();
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public synchronized void disconnect() {
        try {
            super.disconnect();
            if (this.c == 2) {
                updateConnectionState(3);
            }
            a aVar = this.n;
            if (aVar != null) {
                aVar.a();
                this.n.interrupt();
                this.n = null;
            }
            b bVar = this.o;
            if (bVar != null) {
                bVar.a();
                this.o.interrupt();
                this.o = null;
            }
            synchronized (this.q) {
                this.r = Boolean.FALSE;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public boolean isConnected() {
        return this.c == 2;
    }

    public synchronized void start(boolean z) {
        try {
            ZLogger.v(this.DBG, "start secure: " + z);
            a aVar = this.n;
            if (aVar != null) {
                aVar.a();
                this.n.interrupt();
                this.n = null;
            }
            b bVar = this.o;
            if (bVar != null) {
                bVar.a();
                this.o.interrupt();
                this.o = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void stop() {
        ZLogger.v(this.VDBG, "stop");
        disconnect();
    }

    public boolean write(byte[] bArr) {
        return write(bArr, true);
    }

    public BluetoothSpp(UUID uuid, BluetoothSppCallback bluetoothSppCallback) {
        this.k = false;
        this.m = s;
        this.p = -1;
        this.q = new Object();
        this.r = Boolean.FALSE;
        this.m = uuid;
        this.mCallback = bluetoothSppCallback;
        ZLogger.v(this.DBG, "initialize...");
        c();
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null) {
            ZLogger.d("bluetoothAdapter not initialized ");
            this.initialized = false;
        } else if (bluetoothAdapter.isEnabled()) {
            this.initialized = true;
        } else {
            ZLogger.d("bluetooth is disabled");
            this.initialized = false;
        }
    }

    public final boolean a(SppConnParameters sppConnParameters) {
        synchronized (this.q) {
            try {
                if (this.r.booleanValue()) {
                    ZLogger.w("device is busy");
                    return false;
                }
                this.r = Boolean.TRUE;
                if (!this.initialized) {
                    ZLogger.v(this.DBG, "initialize...");
                    c();
                    BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
                    if (bluetoothAdapter == null) {
                        ZLogger.d("bluetoothAdapter not initialized ");
                        this.initialized = false;
                    } else if (bluetoothAdapter.isEnabled()) {
                        this.initialized = true;
                    } else {
                        ZLogger.d("bluetooth is disabled");
                        this.initialized = false;
                    }
                }
                ZLogger.v(this.DBG, "createNewConnection:" + sppConnParameters.toString());
                this.l = sppConnParameters;
                this.mDeviceAddress = sppConnParameters.getDeviceAddress();
                this.m = sppConnParameters.getUuid();
                if (sppConnParameters.getBluetoothSocket() != null) {
                    connected(sppConnParameters.getBluetoothSocket(), this.mDeviceAddress);
                } else {
                    d();
                    a aVar = new a(this, this.mDeviceAddress);
                    this.n = aVar;
                    aVar.start();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        ZLogger.v(this.VDBG, "cancelPreviousConnection");
        a aVar = this.n;
        if (aVar != null) {
            aVar.a();
            this.n.interrupt();
            this.n = null;
        }
        b bVar = this.o;
        if (bVar != null) {
            bVar.a();
            this.o.interrupt();
            this.o = null;
        }
    }

    public final void e() {
        Boolean bool;
        this.k = false;
        synchronized (this.q) {
            bool = Boolean.FALSE;
            this.r = bool;
        }
        this.c = 0;
        ZLogger.v(this.VDBG, "processAbnormalDisconnection ..");
        if (a(this.l)) {
            return;
        }
        ZLogger.v(this.DBG, "processAbnormalDisconnection failed");
        updateConnectionState(0);
        synchronized (this.q) {
            this.r = bool;
        }
        start();
    }

    public boolean write(byte[] bArr, boolean z) {
        synchronized (this) {
            try {
                if (this.c != 2) {
                    ZLogger.d(this.DBG, "not connected");
                    return false;
                }
                b bVar = this.o;
                if (bVar == null) {
                    ZLogger.d("ConnectedThread not created");
                    return false;
                }
                if (bVar.c == null) {
                    return false;
                }
                try {
                    BluetoothSpp bluetoothSpp = bVar.d;
                    if (bluetoothSpp.VDBG) {
                        Locale locale = Locale.US;
                        ZLogger.v("<< " + BluetoothHelper.formatAddress(bluetoothSpp.mDeviceAddress, true) + ": (" + bArr.length + ") " + DataConverter.bytes2Hex(bArr));
                    }
                    bVar.c.write(bArr);
                    if (z) {
                        bVar.c.flush();
                    }
                    return true;
                } catch (IOException e) {
                    ZLogger.w("Exception during write： " + e);
                    return false;
                }
            } finally {
            }
        }
    }

    public synchronized void start() {
        start(true);
    }
}
