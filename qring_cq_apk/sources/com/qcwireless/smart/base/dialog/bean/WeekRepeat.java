package com.qcwireless.smart.base.dialog.bean;

/* JADX INFO: loaded from: classes4.dex */
public class WeekRepeat {
    public String a;
    public boolean b;
    public int c;

    public WeekRepeat(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public String getDay() {
        return this.a;
    }

    public int getRepeat() {
        return this.c;
    }

    public boolean isCheck() {
        return this.b;
    }

    public void setCheck(boolean z) {
        this.b = z;
    }

    public void setDay(String str) {
        this.a = str;
    }

    public void setRepeat(int i) {
        this.c = i;
    }

    public WeekRepeat(String str, boolean z, int i) {
        this.a = str;
        this.b = z;
        this.c = i;
    }
}
