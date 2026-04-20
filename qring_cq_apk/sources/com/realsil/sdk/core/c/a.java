package com.realsil.sdk.core.c;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.legacy.BluetoothSpp;
import com.realsil.sdk.core.logger.ZLogger;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Thread {
    public BluetoothSocket a;
    public final BluetoothDevice b;
    public final /* synthetic */ BluetoothSpp c;

    public a(BluetoothSpp bluetoothSpp, String str) {
        this.c = bluetoothSpp;
        UUID uuid = BluetoothSpp.s;
        BluetoothDevice bluetoothDeviceA = bluetoothSpp.a(str);
        this.b = bluetoothDeviceA;
        this.a = a(bluetoothDeviceA, true);
    }

    public final BluetoothSocket a(BluetoothDevice bluetoothDevice, boolean z) {
        BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord;
        ZLogger.v(((BluetoothClient) this.c).VDBG, "createBluetoothSocket:" + this.c.m);
        try {
            bluetoothSocketCreateRfcommSocketToServiceRecord = z ? bluetoothDevice.createRfcommSocketToServiceRecord(this.c.m) : bluetoothDevice.createInsecureRfcommSocketToServiceRecord(this.c.m);
        } catch (IOException e) {
            ZLogger.w("createBluetoothSocket failed: " + e.toString());
            bluetoothSocketCreateRfcommSocketToServiceRecord = null;
        }
        if (bluetoothSocketCreateRfcommSocketToServiceRecord != null) {
            this.c.p = bluetoothSocketCreateRfcommSocketToServiceRecord.getConnectionType();
        }
        return bluetoothSocketCreateRfcommSocketToServiceRecord;
    }

    public final void b() {
        if (this.b.getBondState() == 12) {
            this.a = a(this.b, false);
        }
        BluetoothSocket bluetoothSocket = this.a;
        if (bluetoothSocket == null) {
            ZLogger.d("create Insecure BluetoothSocket fail");
            this.c.updateConnectionState(0);
            synchronized (this.c.q) {
                this.c.r = Boolean.FALSE;
            }
            return;
        }
        if (bluetoothSocket.isConnected()) {
            ZLogger.d("socket already connected");
            return;
        }
        this.c.updateConnectionState(1);
        ZLogger.v(((BluetoothClient) this.c).VDBG, "refused, connect socket ...");
        try {
            this.a.connect();
        } catch (Exception e) {
            ZLogger.d("connect socket failed, " + e.toString());
            try {
                this.a.close();
            } catch (IOException e2) {
                ZLogger.w("unable to close socket during connection failure: " + e2);
            }
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e3) {
                ZLogger.v(((BluetoothClient) this.c).VDBG, e3.toString());
            }
            BluetoothSpp.l(this.c);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        BluetoothSpp bluetoothSpp;
        setName("ConnectThread:BluetoothSpp");
        if (((BluetoothClient) this.c).VDBG) {
            ZLogger.v("SocketConnectionType: " + this.c.p);
        }
        if (((BluetoothClient) this.c).mBluetoothAdapter != null) {
            ((BluetoothClient) this.c).mBluetoothAdapter.cancelDiscovery();
        }
        BluetoothSocket bluetoothSocket = this.a;
        if (bluetoothSocket == null) {
            ZLogger.w("create BluetoothSocket fail");
            this.c.updateConnectionState(0);
            synchronized (this.c.q) {
                this.c.r = Boolean.FALSE;
            }
            return;
        }
        if (bluetoothSocket.isConnected()) {
            ZLogger.d(((BluetoothClient) this.c).DBG, "socket already connected");
        } else {
            BluetoothSpp bluetoothSpp2 = this.c;
            if (bluetoothSpp2.c == 1) {
                ZLogger.i(((BluetoothClient) bluetoothSpp2).DBG, "is already in connecting, ignore connect req, and wait connect result");
                return;
            }
            bluetoothSpp2.updateConnectionState(1);
            ZLogger.v(((BluetoothClient) this.c).VDBG, "connect socket ...");
            try {
                this.a.connect();
            } catch (Exception e) {
                ZLogger.w("connect socket failed, " + e.toString());
                try {
                    this.a.close();
                } catch (IOException e2) {
                    ZLogger.w("unable to close socket during connection failure: " + e2);
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e3) {
                    ZLogger.v(((BluetoothClient) this.c).VDBG, e3.toString());
                }
                if ("Connect refused".equals(e.getMessage())) {
                    b();
                    return;
                } else {
                    BluetoothSpp.l(this.c);
                    return;
                }
            }
        }
        synchronized (this.c) {
            bluetoothSpp = this.c;
            bluetoothSpp.n = null;
        }
        bluetoothSpp.connected(this.a, this.b.getAddress());
    }

    public final void a() {
        try {
            BluetoothSocket bluetoothSocket = this.a;
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
            }
        } catch (IOException e) {
            ZLogger.w("close socket failed: " + e);
        }
    }
}
