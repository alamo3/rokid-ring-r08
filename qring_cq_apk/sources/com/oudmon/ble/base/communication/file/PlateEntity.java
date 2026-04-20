package com.oudmon.ble.base.communication.file;

/* JADX INFO: loaded from: classes4.dex */
public class PlateEntity {
    public boolean a;
    public String b;

    public PlateEntity(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public String toString() {
        return "PlateEntity{mDelete=" + this.a + ", mPlateName='" + this.b + "'}";
    }
}
