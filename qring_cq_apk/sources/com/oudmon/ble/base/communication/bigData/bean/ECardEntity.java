package com.oudmon.ble.base.communication.bigData.bean;

/* JADX INFO: loaded from: classes4.dex */
public class ECardEntity {
    public int a;
    public String b;
    public boolean c;
    public int d;
    public int e;

    public int getDeviceError() {
        return this.d;
    }

    public int getReadOrWrite() {
        return this.e;
    }

    public int getType() {
        return this.a;
    }

    public String getUrl() {
        return this.b;
    }

    public boolean isSupport() {
        return this.c;
    }

    public void setDeviceError(int i) {
        this.d = i;
    }

    public void setReadOrWrite(int i) {
        this.e = i;
    }

    public void setSupport(boolean z) {
        this.c = z;
    }

    public void setType(int i) {
        this.a = i;
    }

    public void setUrl(String str) {
        this.b = str;
    }
}
