package com.qcwireless.smart.base.dialog.bean;

/* JADX INFO: loaded from: classes4.dex */
public class ListDataBean {
    public String a;
    public boolean b;

    public ListDataBean(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public String getLeftText() {
        return this.a;
    }

    public boolean isChecked() {
        return this.b;
    }

    public void setChecked(boolean z) {
        this.b = z;
    }

    public void setLeftText(String str) {
        this.a = str;
    }
}
