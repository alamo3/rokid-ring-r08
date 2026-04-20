package com.oudmon.ble.base.bluetooth;

/* JADX INFO: loaded from: classes4.dex */
public class SDKInit {
    public static SDKInit b;
    public int a = 1;

    public static SDKInit getInstance() {
        if (b == null) {
            synchronized (SDKInit.class) {
                try {
                    if (b == null) {
                        b = new SDKInit();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public int getSdkType() {
        return this.a;
    }

    public void setSDKType(int i) {
        this.a = i;
    }
}
