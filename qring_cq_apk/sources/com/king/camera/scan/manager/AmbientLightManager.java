package com.king.camera.scan.manager;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes4.dex */
public class AmbientLightManager implements SensorEventListener {
    public float a = 45.0f;
    public float b = 100.0f;
    public final SensorManager c;
    public final Sensor d;
    public long e;
    public boolean f;
    public OnLightSensorEventListener g;

    public interface OnLightSensorEventListener {
        default void onSensorChanged(float f) {
        }

        void onSensorChanged(boolean z, float f);
    }

    public AmbientLightManager(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.c = sensorManager;
        this.d = sensorManager.getDefaultSensor(5);
        this.f = true;
    }

    public boolean isLightSensorEnabled() {
        return this.f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.e < 150) {
                return;
            }
            this.e = jCurrentTimeMillis;
            OnLightSensorEventListener onLightSensorEventListener = this.g;
            if (onLightSensorEventListener != null) {
                float f = sensorEvent.values[0];
                onLightSensorEventListener.onSensorChanged(f);
                if (f <= this.a) {
                    this.g.onSensorChanged(true, f);
                } else if (f >= this.b) {
                    this.g.onSensorChanged(false, f);
                }
            }
        }
    }

    public void register() {
        Sensor sensor;
        SensorManager sensorManager = this.c;
        if (sensorManager == null || (sensor = this.d) == null) {
            return;
        }
        sensorManager.registerListener(this, sensor, 3);
    }

    public void setBrightLightLux(float f) {
        this.b = f;
    }

    public void setDarkLightLux(float f) {
        this.a = f;
    }

    public void setLightSensorEnabled(boolean z) {
        this.f = z;
    }

    public void setOnLightSensorEventListener(OnLightSensorEventListener onLightSensorEventListener) {
        this.g = onLightSensorEventListener;
    }

    public void unregister() {
        SensorManager sensorManager = this.c;
        if (sensorManager == null || this.d == null) {
            return;
        }
        sensorManager.unregisterListener(this);
    }
}
