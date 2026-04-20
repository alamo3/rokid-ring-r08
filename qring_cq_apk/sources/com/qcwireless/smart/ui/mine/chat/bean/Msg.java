package com.qcwireless.smart.ui.mine.chat.bean;

/* JADX INFO: loaded from: classes4.dex */
public class Msg {
    public String a;
    public int b;

    public Msg(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public String getContent() {
        return this.a;
    }

    public int getType() {
        return this.b;
    }
}
