package com.qcwireless.smart.ui.mine.guide.bean;

/* JADX INFO: loaded from: classes4.dex */
public class GlideBean {
    public String a;
    public String b;
    public boolean c;

    public String getImage() {
        return this.b;
    }

    public String getTitle() {
        return this.a;
    }

    public boolean isGoSetting() {
        return this.c;
    }

    public void setGoSetting(boolean z) {
        this.c = z;
    }

    public void setImage(String str) {
        this.b = str;
    }

    public void setTitle(String str) {
        this.a = str;
    }
}
