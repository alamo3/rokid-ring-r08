package com.realsil.sdk.core.b;

import com.realsil.sdk.core.bluetooth.RtkBluetoothManagerCallback;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends RtkBluetoothManagerCallback {
    public final /* synthetic */ c a;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // com.realsil.sdk.core.bluetooth.RtkBluetoothManagerCallback
    public final void onBluetoothStateChanged(int i) {
        super.onBluetoothStateChanged(i);
        c.a(this.a, i);
    }
}
