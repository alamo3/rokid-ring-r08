package com.oudmon.ble.base.communication.bigData.bean;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class IntervalHeartRateEntity {
    public int a;
    public int b;
    public List c;

    public List<Integer> getArray() {
        return this.c;
    }

    public int getDayIndex() {
        return this.a;
    }

    public int getInterval() {
        return this.b;
    }

    public void setArray(List<Integer> list) {
        this.c = list;
    }

    public void setDayIndex(int i) {
        this.a = i;
    }

    public void setInterval(int i) {
        this.b = i;
    }

    public String toString() {
        return "IntervalHeartRateEntity{dayIndex=" + this.a + ", interval=" + this.b + ", array=" + this.c + '}';
    }
}
