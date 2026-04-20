package com.qcwireless.smart.ui.base.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oudmon.ble.base.bluetooth.BleBaseControl;
import com.qcwireless.smart.QJavaApplication;

/* JADX INFO: loaded from: classes4.dex */
public class RebootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        BleBaseControl.getInstance(QJavaApplication.getInstance().getApplication()).setBluetoothTurnOff(true);
    }
}
