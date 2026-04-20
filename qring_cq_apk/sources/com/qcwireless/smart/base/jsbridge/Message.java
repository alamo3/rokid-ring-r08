package com.qcwireless.smart.base.jsbridge;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Message {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public static List<Message> toArrayList(String str) {
        return (List) new Gson().fromJson(str, new TypeToken<List<Message>>() { // from class: com.qcwireless.smart.base.jsbridge.Message.1
        }.getType());
    }

    public String getCallbackId() {
        return this.c;
    }

    public String getData() {
        return this.d;
    }

    public String getHandlerName() {
        return this.e;
    }

    public String getResponseData() {
        return this.b;
    }

    public String getResponseId() {
        return this.a;
    }

    public void setCallbackId(String str) {
        this.c = str;
    }

    public void setData(String str) {
        this.d = str;
    }

    public void setHandlerName(String str) {
        this.e = str;
    }

    public void setResponseData(String str) {
        this.b = str;
    }

    public void setResponseId(String str) {
        this.a = str;
    }

    public String toJson() {
        return new Gson().toJson(this);
    }
}
