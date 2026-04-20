package com.oudmon.ble.base.communication.bigData.bean;

/* JADX INFO: loaded from: classes4.dex */
public class ClassicBluetooth extends BaseBean {
    public String b;
    public String c;

    public String getDeviceMac() {
        return this.b;
    }

    public String getDeviceName() {
        return this.c;
    }

    public void setDeviceMac(String str) {
        this.b = str;
    }

    public void setDeviceName(String str) {
        this.c = str;
    }
}
