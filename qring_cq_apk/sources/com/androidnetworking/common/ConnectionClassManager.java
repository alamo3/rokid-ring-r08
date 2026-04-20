package com.androidnetworking.common;

import com.androidnetworking.core.Core;
import com.androidnetworking.interfaces.ConnectionQualityChangeListener;
import com.google.android.gms.location.DeviceOrientationRequest;

/* JADX INFO: loaded from: classes2.dex */
public class ConnectionClassManager {
    public static ConnectionClassManager f;
    public ConnectionQuality a = ConnectionQuality.UNKNOWN;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public ConnectionQualityChangeListener e;

    public static ConnectionClassManager getInstance() {
        if (f == null) {
            synchronized (ConnectionClassManager.class) {
                try {
                    if (f == null) {
                        f = new ConnectionClassManager();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public static void shutDown() {
        if (f != null) {
            f = null;
        }
    }

    public int getCurrentBandwidth() {
        return this.d;
    }

    public ConnectionQuality getCurrentConnectionQuality() {
        return this.a;
    }

    public void removeListener() {
        this.e = null;
    }

    public void setListener(ConnectionQualityChangeListener connectionQualityChangeListener) {
        this.e = connectionQualityChangeListener;
    }

    public synchronized void updateBandwidth(long j, long j2) {
        if (j2 != 0 && j >= DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT) {
            double d = ((j * 1.0d) / j2) * 8.0d;
            if (d >= 10.0d) {
                try {
                    int i = this.b;
                    int i2 = this.c;
                    int i3 = (int) ((((double) (i * i2)) + d) / ((double) (i2 + 1)));
                    this.b = i3;
                    int i4 = i2 + 1;
                    this.c = i4;
                    if (i4 == 5 || (this.a == ConnectionQuality.UNKNOWN && i4 == 2)) {
                        ConnectionQuality connectionQuality = this.a;
                        this.d = i3;
                        if (i3 <= 0) {
                            this.a = ConnectionQuality.UNKNOWN;
                        } else if (i3 < 150) {
                            this.a = ConnectionQuality.POOR;
                        } else if (i3 < 550) {
                            this.a = ConnectionQuality.MODERATE;
                        } else if (i3 < 2000) {
                            this.a = ConnectionQuality.GOOD;
                        } else if (i3 > 2000) {
                            this.a = ConnectionQuality.EXCELLENT;
                        }
                        if (i4 == 5) {
                            this.b = 0;
                            this.c = 0;
                        }
                        if (this.a != connectionQuality && this.e != null) {
                            Core.getInstance().getExecutorSupplier().forMainThreadTasks().execute(new Runnable() { // from class: com.androidnetworking.common.ConnectionClassManager.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ConnectionClassManager.this.e.onChange(ConnectionClassManager.this.a, ConnectionClassManager.this.d);
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
