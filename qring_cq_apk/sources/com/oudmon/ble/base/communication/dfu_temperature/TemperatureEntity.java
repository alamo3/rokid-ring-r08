package com.oudmon.ble.base.communication.dfu_temperature;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class TemperatureEntity {
    public int a;
    public int b;
    public float[] c;

    public void clear() {
        this.a = 0;
        this.b = 0;
        this.c = null;
    }

    public String toString() {
        return "TemperatureEntity{mIndex=" + this.a + ", mTimeSpan=" + this.b + ", mValues=" + Arrays.toString(this.c) + '}';
    }
}
