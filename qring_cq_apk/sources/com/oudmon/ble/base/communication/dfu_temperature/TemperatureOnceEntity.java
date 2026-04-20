package com.oudmon.ble.base.communication.dfu_temperature;

/* JADX INFO: loaded from: classes4.dex */
public class TemperatureOnceEntity {
    public long a;
    public float b;

    public void clear() {
        this.a = 0L;
        this.b = 0.0f;
    }

    public String toString() {
        return "TemperatureOnceEntity{mTime=" + this.a + ", mValue=" + this.b + '}';
    }
}
