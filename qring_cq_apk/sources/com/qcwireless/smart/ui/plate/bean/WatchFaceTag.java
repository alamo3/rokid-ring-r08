package com.qcwireless.smart.ui.plate.bean;

/* JADX INFO: loaded from: classes4.dex */
public class WatchFaceTag {
    public String a;
    public boolean b;

    public WatchFaceTag(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public String getTag() {
        return this.a;
    }

    public boolean isCheck() {
        return this.b;
    }

    public void setCheck(boolean z) {
        this.b = z;
    }

    public void setTag(String str) {
        this.a = str;
    }
}
