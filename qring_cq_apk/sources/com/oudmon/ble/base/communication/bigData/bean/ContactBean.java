package com.oudmon.ble.base.communication.bigData.bean;

/* JADX INFO: loaded from: classes4.dex */
public class ContactBean {
    public String a;
    public String b;

    public String getContactName() {
        return this.b;
    }

    public String getPhoneNumber() {
        return this.a;
    }

    public void setContactName(String str) {
        this.b = str;
    }

    public void setPhoneNumber(String str) {
        this.a = str;
    }
}
