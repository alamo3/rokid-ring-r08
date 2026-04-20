package com.oudmon.ble.base.bluetooth.spp;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.elvishew.xlog.XLog;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class SerialSocket implements Runnable {
    public static final UUID d = UUID.fromString("FE010000-1234-5678-ABCD-00805F9B34FB");
    public static SerialSocket e;
    public SerialListener a;
    public BluetoothDevice b;
    public BluetoothSocket c;

    private SerialSocket() {
    }

    public static SerialSocket getInstance() {
        if (e == null) {
            synchronized (SerialSocket.class) {
                try {
                    if (e == null) {
                        e = new SerialSocket();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public void connect(SerialListener serialListener) {
        this.a = serialListener;
        Executors.newSingleThreadExecutor().submit(this);
    }

    public void disconnect() {
        try {
            this.a = null;
            BluetoothSocket bluetoothSocket = this.c;
            if (bluetoothSocket != null) {
                try {
                    bluetoothSocket.close();
                } catch (Exception unused) {
                }
                this.c = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean isConnected() {
        BluetoothSocket bluetoothSocket = this.c;
        if (bluetoothSocket == null) {
            return false;
        }
        return bluetoothSocket.isConnected();
    }

    @Override // java.lang.Runnable
    @SuppressLint({"MissingPermission"})
    public void run() {
        try {
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = this.b.createRfcommSocketToServiceRecord(d);
            this.c = bluetoothSocketCreateRfcommSocketToServiceRecord;
            bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
            SerialListener serialListener = this.a;
            if (serialListener != null) {
                serialListener.onSerialConnect();
            }
            try {
                byte[] bArr = new byte[EqConstants.CodeIndex.REALTIME_EQ_2];
                while (true) {
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, this.c.getInputStream().read(bArr));
                    SerialListener serialListener2 = this.a;
                    if (serialListener2 != null && bArrCopyOf.length > 0) {
                        serialListener2.onSerialRead(bArrCopyOf);
                    }
                }
            } catch (Exception e2) {
                SerialListener serialListener3 = this.a;
                if (serialListener3 != null) {
                    serialListener3.onSerialIoError(e2);
                }
                try {
                    this.c.close();
                } catch (Exception unused) {
                }
                this.c = null;
            }
        } catch (Exception e3) {
            SerialListener serialListener4 = this.a;
            if (serialListener4 != null) {
                serialListener4.onSerialConnectError(e3);
            }
            try {
                this.c.close();
            } catch (Exception unused2) {
            }
            this.c = null;
        }
    }

    public void setDevice(BluetoothDevice bluetoothDevice) {
        this.b = bluetoothDevice;
    }

    public void setListener(SerialListener serialListener) {
        this.a = serialListener;
    }

    public void write(byte[] bArr) {
        try {
            BluetoothSocket bluetoothSocket = this.c;
            if (bluetoothSocket != null) {
                bluetoothSocket.getOutputStream().write(bArr);
                return;
            }
            SerialListener serialListener = this.a;
            if (serialListener != null) {
                serialListener.onSerialConnect();
            }
            XLog.i("spp 断开了");
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void connect() {
        Executors.newSingleThreadExecutor().submit(this);
    }

    public void write(byte[] bArr, int i, int i2) {
        try {
            this.c.getOutputStream().write(bArr, i, i2);
        } catch (IOException e2) {
            SerialListener serialListener = this.a;
            if (serialListener != null) {
                serialListener.onSerialIoError(e2);
            }
            e2.printStackTrace();
        }
    }
}
