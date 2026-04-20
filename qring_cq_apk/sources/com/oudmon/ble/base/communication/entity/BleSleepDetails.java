package com.oudmon.ble.base.communication.entity;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class BleSleepDetails {
    private int day;
    private int month;
    private int[] sleepQualities;
    private int timeIndex;
    private int year;

    public int getDay() {
        return this.day;
    }

    public int getMonth() {
        return this.month;
    }

    public int[] getSleepQualities() {
        return this.sleepQualities;
    }

    public int getTimeIndex() {
        return this.timeIndex;
    }

    public int getYear() {
        return this.year;
    }

    public void setDay(int i) {
        this.day = i;
    }

    public void setMonth(int i) {
        this.month = i;
    }

    public void setSleepQualities(int[] iArr) {
        this.sleepQualities = iArr;
    }

    public void setTimeIndex(int i) {
        this.timeIndex = i;
    }

    public void setYear(int i) {
        this.year = i;
    }

    public String toString() {
        return "BleSleepDetails{year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", timeIndex=" + this.timeIndex + ", sleepQualities=" + Arrays.toString(this.sleepQualities) + '}';
    }
}
