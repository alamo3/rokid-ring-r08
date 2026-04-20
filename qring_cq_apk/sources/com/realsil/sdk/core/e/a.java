package com.realsil.sdk.core.e;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.bluetooth.compat.BluetoothAdapterCompat;
import com.realsil.sdk.core.bluetooth.scanner.ScannerParams;
import com.realsil.sdk.core.d.j;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public final boolean a = RtkCore.DEBUG;
    public final boolean b = RtkCore.VDBG;
    public final boolean c = RtkCore.TDBG;
    public final BluetoothAdapter d;
    public boolean e;
    public ScannerParams f;
    public j g;

    public a(Context context) {
        this.d = BluetoothAdapterCompat.getBluetoothAdapter(context);
    }

    public final boolean a() {
        BluetoothAdapter bluetoothAdapter = this.d;
        if (bluetoothAdapter == null) {
            return false;
        }
        return bluetoothAdapter.isEnabled();
    }

    public abstract boolean a(ScannerParams scannerParams);

    public abstract boolean b();
}
