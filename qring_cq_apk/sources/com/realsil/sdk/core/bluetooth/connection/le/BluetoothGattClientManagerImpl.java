package com.realsil.sdk.core.bluetooth.connection.le;

import android.annotation.TargetApi;
import android.content.Context;
import com.realsil.sdk.core.b.c;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public final class BluetoothGattClientManagerImpl extends c {
    public static BluetoothGattClientManagerImpl p;

    public BluetoothGattClientManagerImpl(Context context) {
        super(context);
    }

    public static BluetoothGattClientManagerImpl getInstance() {
        return p;
    }

    public static synchronized void initial(Context context) {
        if (p == null) {
            synchronized (BluetoothGattClientManagerImpl.class) {
                try {
                    if (p == null) {
                        p = new BluetoothGattClientManagerImpl(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
