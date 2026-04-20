package com.realsil.sdk.core.c;

import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.legacy.BluetoothSppCallback;
import com.realsil.sdk.core.bluetooth.connection.legacy.BluetoothSppManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends BluetoothSppCallback {
    public final /* synthetic */ BluetoothSppManager a;

    public c(BluetoothSppManager bluetoothSppManager) {
        this.a = bluetoothSppManager;
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClientCallback
    public final void onConnectionStateChanged(BluetoothClient bluetoothClient, boolean z, int i) {
        super.onConnectionStateChanged(bluetoothClient, z, i);
        synchronized (this.a.a) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = this.a.a;
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = this.a.a.iterator();
                    while (it.hasNext()) {
                        ((BluetoothSppCallback) it.next()).onConnectionStateChanged(bluetoothClient, z, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClientCallback
    public final void onDataReceive(BluetoothClient bluetoothClient, byte[] bArr) {
        super.onDataReceive(bluetoothClient, bArr);
        synchronized (this.a.a) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = this.a.a;
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = this.a.a.iterator();
                    while (it.hasNext()) {
                        ((BluetoothSppCallback) it.next()).onDataReceive(bluetoothClient, bArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
