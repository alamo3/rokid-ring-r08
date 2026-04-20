package com.qcwireless.smart.ui.home.sport.bean;

/* JADX INFO: loaded from: classes4.dex */
public class ItemStatus {
    public int a;
    public int b;
    public int c = -1;

    public int getGroupItemIndex() {
        return this.b;
    }

    public int getSubItemIndex() {
        return this.c;
    }

    public int getViewType() {
        return this.a;
    }

    public void setGroupItemIndex(int i) {
        this.b = i;
    }

    public void setSubItemIndex(int i) {
        this.c = i;
    }

    public void setViewType(int i) {
        this.a = i;
    }
}
