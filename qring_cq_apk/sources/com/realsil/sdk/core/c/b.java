package com.realsil.sdk.core.c;

import android.bluetooth.BluetoothSocket;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.legacy.BluetoothSpp;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Thread {
    public final BluetoothSocket a;
    public final BufferedInputStream b;
    public final BufferedOutputStream c;
    public final /* synthetic */ BluetoothSpp d;

    public b(BluetoothSpp bluetoothSpp, BluetoothSocket bluetoothSocket) {
        BufferedInputStream bufferedInputStream;
        this.d = bluetoothSpp;
        BufferedOutputStream bufferedOutputStream = null;
        this.b = null;
        this.c = null;
        ZLogger.d("create ConnectedThread");
        this.a = bluetoothSocket;
        try {
            bufferedInputStream = new BufferedInputStream(bluetoothSocket.getInputStream());
            try {
                bufferedOutputStream = new BufferedOutputStream(bluetoothSocket.getOutputStream());
            } catch (IOException e) {
                e = e;
                ZLogger.w("temp sockets not created: " + e);
            }
        } catch (IOException e2) {
            e = e2;
            bufferedInputStream = null;
        }
        this.b = bufferedInputStream;
        this.c = bufferedOutputStream;
    }

    public final void a() {
        BluetoothSocket bluetoothSocket = this.a;
        if (bluetoothSocket == null) {
            return;
        }
        try {
            bluetoothSocket.close();
        } catch (IOException e) {
            ZLogger.w("close socket failed: " + e);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        byte[] bArr = new byte[EqConstants.CodeIndex.REALTIME_EQ_2];
        this.d.updateConnectionState(2);
        synchronized (this.d.q) {
            this.d.r = Boolean.FALSE;
        }
        while (!Thread.currentThread().isInterrupted() && this.d.c == 2) {
            try {
                int i = this.b.read(bArr);
                if (i > 0) {
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    if (((BluetoothClient) this.d).VDBG) {
                        Locale locale = Locale.US;
                        ZLogger.v(">> (" + i + ") " + DataConverter.bytes2Hex(bArr2));
                    }
                    this.d.dispatchDataReceived(bArr2);
                }
            } catch (IOException e) {
                ZLogger.w("connectionLost: " + e.toString());
                if (this.a != null) {
                    ZLogger.v("isConnected:" + this.a.isConnected());
                }
                BluetoothSpp.i(this.d);
            }
        }
        if (this.d.c == 3) {
            a();
            BluetoothSpp.i(this.d);
        }
    }
}
