package com.oudmon.ble.base.communication.entity;

/* JADX INFO: loaded from: classes4.dex */
public class MessagePushBean {
    private String message;
    private long time;

    public MessagePushBean(String str, long j) {
        this.message = str;
        this.time = j;
    }

    public String getMessage() {
        return this.message;
    }

    public long getTime() {
        return this.time;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setTime(long j) {
        this.time = j;
    }
}
