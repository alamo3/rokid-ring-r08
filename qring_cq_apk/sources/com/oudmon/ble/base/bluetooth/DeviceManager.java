package com.oudmon.ble.base.bluetooth;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceManager {
    public static DeviceManager c;
    public String a = "";
    public String b = "";

    public static DeviceManager getInstance() {
        if (c == null) {
            synchronized (DeviceManager.class) {
                try {
                    if (c == null) {
                        c = new DeviceManager();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public String getDeviceAddress() {
        return this.b;
    }

    public String getDeviceName() {
        return this.a;
    }

    public void reSet() {
        c = null;
        this.a = "";
        this.b = null;
    }

    public void setDeviceAddress(String str) {
        this.b = str;
    }

    public void setDeviceName(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        this.a = str;
    }
}
