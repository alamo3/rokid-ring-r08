package com.liulishuo.okdownload;

import android.os.SystemClock;
import com.liulishuo.okdownload.core.Util;

/* JADX INFO: loaded from: classes4.dex */
public class SpeedCalculator {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;

    private static String humanReadableSpeed(long j, boolean z) {
        return Util.humanReadableBytes(j, z) + "/s";
    }

    public String averageSpeed() {
        return speedFromBegin();
    }

    public synchronized void downloading(long j) {
        try {
            if (this.a == 0) {
                long jNowMillis = nowMillis();
                this.a = jNowMillis;
                this.d = jNowMillis;
            }
            this.b += j;
            this.f += j;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void endTask() {
        this.e = nowMillis();
    }

    public synchronized void flush() {
        long jNowMillis = nowMillis();
        long j = this.b;
        long jMax = Math.max(1L, jNowMillis - this.a);
        this.b = 0L;
        this.a = jNowMillis;
        this.c = (long) ((j / jMax) * 1000.0f);
    }

    public synchronized long getBytesPerSecondAndFlush() {
        long jNowMillis = nowMillis() - this.a;
        if (jNowMillis < 1000) {
            long j = this.c;
            if (j != 0) {
                return j;
            }
        }
        if (this.c == 0 && jNowMillis < 500) {
            return 0L;
        }
        return getInstantBytesPerSecondAndFlush();
    }

    public synchronized long getBytesPerSecondFromBegin() {
        long jNowMillis;
        try {
            jNowMillis = this.e;
            if (jNowMillis == 0) {
                jNowMillis = nowMillis();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (long) ((this.f / Math.max(1L, jNowMillis - this.d)) * 1000.0f);
    }

    public long getInstantBytesPerSecondAndFlush() {
        flush();
        return this.c;
    }

    public synchronized long getInstantSpeedDurationMillis() {
        return nowMillis() - this.a;
    }

    public String getSpeedWithBinaryAndFlush() {
        return humanReadableSpeed(getInstantBytesPerSecondAndFlush(), false);
    }

    public String getSpeedWithSIAndFlush() {
        return humanReadableSpeed(getInstantBytesPerSecondAndFlush(), true);
    }

    public String instantSpeed() {
        return getSpeedWithSIAndFlush();
    }

    public String lastSpeed() {
        return humanReadableSpeed(this.c, true);
    }

    public long nowMillis() {
        return SystemClock.uptimeMillis();
    }

    public synchronized void reset() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
    }

    public String speed() {
        return humanReadableSpeed(getBytesPerSecondAndFlush(), true);
    }

    public String speedFromBegin() {
        return humanReadableSpeed(getBytesPerSecondFromBegin(), true);
    }
}
