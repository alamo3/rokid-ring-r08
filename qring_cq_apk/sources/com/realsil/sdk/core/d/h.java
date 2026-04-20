package com.realsil.sdk.core.d;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.realsil.sdk.core.logger.ZLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends BroadcastReceiver {
    public final /* synthetic */ i a;

    public h(i iVar) {
        this.a = iVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.bluetooth.device.action.FOUND".equals(action) || "android.bluetooth.device.action.CLASS_CHANGED".equals(action)) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) com.realsil.sdk.core.f.a.a(intent, BluetoothDevice.class);
            short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", Short.MIN_VALUE);
            if (bluetoothDevice == null) {
                if (this.a.b) {
                    ZLogger.v(action);
                    return;
                }
                return;
            }
            if (this.a.b) {
                ZLogger.v(action + " " + bluetoothDevice.toString());
            }
            this.a.a(bluetoothDevice, shortExtra, null);
            return;
        }
        if (!"android.bluetooth.device.action.NAME_CHANGED".equals(action) && !"android.bluetooth.device.action.UUID".equals(action)) {
            if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action)) {
                this.a.a(2);
                return;
            } else {
                if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                    this.a.a(3);
                    return;
                }
                return;
            }
        }
        BluetoothDevice bluetoothDevice2 = (BluetoothDevice) com.realsil.sdk.core.f.a.a(intent, BluetoothDevice.class);
        short shortExtra2 = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
        if (bluetoothDevice2 == null) {
            if (this.a.b) {
                ZLogger.v(action);
                return;
            }
            return;
        }
        if (this.a.b) {
            ZLogger.v(action + " " + bluetoothDevice2.toString());
        }
        i iVar = this.a;
        if (iVar.j == 2) {
            iVar.a(bluetoothDevice2, shortExtra2, null);
        }
    }
}
