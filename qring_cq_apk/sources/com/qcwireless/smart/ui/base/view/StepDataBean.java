package com.qcwireless.smart.ui.base.view;

/* JADX INFO: loaded from: classes4.dex */
public class StepDataBean {
    public long a;
    public int b;
    public int c;
    public int d;

    public StepDataBean(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public int getCalorie() {
        return this.d;
    }

    public int getDistance() {
        return this.c;
    }

    public int getSteps() {
        return this.b;
    }

    public long getTimeStamp() {
        return this.a;
    }

    public void setCalorie(int i) {
        this.d = i;
    }

    public void setDistance(int i) {
        this.c = i;
    }

    public void setSteps(int i) {
        this.b = i;
    }

    public void setTimeStamp(long j) {
        this.a = j;
    }

    public StepDataBean(long j, int i, int i2, int i3) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
