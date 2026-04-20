package com.baidu.location.f;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import com.baidu.location.b.ac;
import com.baidu.location.h.s;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public b a = null;
    public Location b = null;
    public Location c = null;
    public long d = 0;
    public long e = 0;
    private Timer f = null;
    private TimerTask g = null;

    public static class a {
        private static c a = new c();
    }

    public class b implements ac.c {
        private b() {
        }

        @Override // com.baidu.location.b.ac.c
        public void a(Location location) {
            if (location == null) {
                return;
            }
            c cVar = c.this;
            cVar.b = location;
            cVar.e = System.currentTimeMillis();
        }

        public /* synthetic */ b(c cVar, d dVar) {
            this();
        }
    }

    public static c a() {
        return a.a;
    }

    private synchronized void d() {
        try {
            TimerTask timerTask = this.g;
            if (timerTask != null) {
                timerTask.cancel();
                this.g = null;
            }
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
                this.f.purge();
                this.f = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String b(Location location) {
        if (location != null) {
            return String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d&ll_r=%d", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf((float) (((double) location.getSpeed()) * 3.6d)), Float.valueOf(location.getBearing()), 0, Long.valueOf(location.getTime() / 1000), Integer.valueOf((int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f)));
        }
        return null;
    }

    public Location c() {
        return System.currentTimeMillis() - this.d < 30000 ? this.c : System.currentTimeMillis() - this.e < 30000 ? this.b : null;
    }

    public void a(Context context) {
        if (Build.VERSION.SDK_INT >= 31 && s.aF != 0) {
            if (!s.i(context)) {
                b();
                return;
            }
            d();
            if (this.f == null && this.g == null) {
                this.f = new Timer();
                d dVar = new d(this);
                this.g = dVar;
                this.f.schedule(dVar, 60000L);
            }
            if (this.a == null) {
                this.a = new b(this, null);
                ac.a().a(this.a, context, Looper.myLooper());
            }
        }
    }

    public synchronized void b() {
        try {
            if (this.a != null) {
                ac.a().a(this.a);
                this.a = null;
            }
            d();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(Location location) {
        this.c = location;
        this.d = System.currentTimeMillis();
    }

    public void b(Context context) {
        if (Build.VERSION.SDK_INT >= 31 && com.baidu.location.b.a.a().q != 0 && s.i(context)) {
            if (this.a == null) {
                this.a = new b(this, null);
            }
            ac.a().a(this.a, context, Looper.getMainLooper());
        }
    }

    public boolean a(Location location, Location location2) {
        float[] fArr;
        if (location2 == null) {
            return false;
        }
        if (location == null) {
            return true;
        }
        try {
            fArr = new float[2];
            Location.distanceBetween(location.getLatitude(), location.getLongitude(), location2.getLatitude(), location2.getLongitude(), fArr);
        } catch (Exception unused) {
        }
        return fArr[0] >= 100.0f;
    }
}
