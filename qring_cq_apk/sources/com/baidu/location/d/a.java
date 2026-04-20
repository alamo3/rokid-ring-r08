package com.baidu.location.d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.os.Build;
import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.BDNotifyListener;
import com.baidu.location.Jni;
import com.baidu.location.LocationClient;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private LocationClient e;
    private Context f;
    private AlarmManager k;
    private C0020a l;
    private b m;
    private boolean n;
    private ArrayList<BDNotifyListener> a = null;
    private float b = Float.MAX_VALUE;
    private BDLocation c = null;
    private long d = 0;
    private int g = 0;
    private long h = 0;
    private boolean i = false;
    private PendingIntent j = null;

    /* JADX INFO: renamed from: com.baidu.location.d.a$a, reason: collision with other inner class name */
    public class C0020a extends BroadcastReceiver {
        public C0020a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (a.this.a == null || a.this.a.isEmpty()) {
                return;
            }
            a.this.e.requestNotifyLocation();
        }
    }

    public class b implements BDLocationListener {
        public b() {
        }

        @Override // com.baidu.location.BDLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            if (a.this.a == null || a.this.a.size() <= 0) {
                return;
            }
            a.this.a(bDLocation);
        }
    }

    public a(Context context, LocationClient locationClient) {
        this.e = null;
        this.f = null;
        this.k = null;
        this.l = null;
        b bVar = new b();
        this.m = bVar;
        this.n = false;
        this.f = context;
        this.e = locationClient;
        locationClient.registerNotifyLocationListener(bVar);
        this.k = (AlarmManager) this.f.getSystemService("alarm");
        this.l = new C0020a();
        this.n = false;
    }

    public int a(BDNotifyListener bDNotifyListener) {
        if (this.a == null) {
            this.a = new ArrayList<>();
        }
        this.a.add(bDNotifyListener);
        bDNotifyListener.isAdded = true;
        bDNotifyListener.mNotifyCache = this;
        if (!this.n) {
            if (Build.VERSION.SDK_INT > 33) {
                this.f.registerReceiver(this.l, new IntentFilter("android.com.baidu.location.TIMER.NOTIFY"), "android.permission.ACCESS_FINE_LOCATION", null, 2);
            } else {
                this.f.registerReceiver(this.l, new IntentFilter("android.com.baidu.location.TIMER.NOTIFY"), "android.permission.ACCESS_FINE_LOCATION", null);
            }
            this.n = true;
        }
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return 1;
        }
        if (!str.equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02)) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, bDNotifyListener.mCoorType + "2gcj");
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.c == null || System.currentTimeMillis() - this.d > 30000) {
            this.e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.c.getLatitude(), this.c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.c.getRadius();
            if (radius <= 0.0f) {
                int i = bDNotifyListener.mNotified;
                if (i < 3) {
                    bDNotifyListener.mNotified = i + 1;
                    bDNotifyListener.onNotify(this.c, fArr[0]);
                    if (bDNotifyListener.mNotified < 3) {
                        this.i = true;
                    }
                }
            } else if (radius < this.b) {
                this.b = radius;
            }
        }
        c();
        return 1;
    }

    public int c(BDNotifyListener bDNotifyListener) {
        PendingIntent pendingIntent;
        ArrayList<BDNotifyListener> arrayList = this.a;
        if (arrayList == null) {
            return 0;
        }
        if (arrayList.contains(bDNotifyListener)) {
            this.a.remove(bDNotifyListener);
        }
        if (this.a.size() != 0 || (pendingIntent = this.j) == null) {
            return 1;
        }
        this.k.cancel(pendingIntent);
        return 1;
    }

    private void c() {
        if (b()) {
            float f = this.b;
            int i = 10000;
            int i2 = f > 5000.0f ? 600000 : f > 1000.0f ? 120000 : f > 500.0f ? 60000 : 10000;
            if (this.i) {
                this.i = false;
            } else {
                i = i2;
            }
            int i3 = this.g;
            if (i3 != 0) {
                if (i > (this.h + ((long) i3)) - System.currentTimeMillis()) {
                    return;
                }
            }
            this.g = i;
            this.h = System.currentTimeMillis();
            a(this.g);
        }
    }

    public void b(BDNotifyListener bDNotifyListener) {
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return;
        }
        if (!str.equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02)) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, bDNotifyListener.mCoorType + "2gcj");
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.c == null || System.currentTimeMillis() - this.d > 300000) {
            this.e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.c.getLatitude(), this.c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.c.getRadius();
            if (radius <= 0.0f) {
                int i = bDNotifyListener.mNotified;
                if (i < 3) {
                    bDNotifyListener.mNotified = i + 1;
                    bDNotifyListener.onNotify(this.c, fArr[0]);
                    if (bDNotifyListener.mNotified < 3) {
                        this.i = true;
                    }
                }
            } else if (radius < this.b) {
                this.b = radius;
            }
        }
        c();
    }

    private boolean b() {
        ArrayList<BDNotifyListener> arrayList = this.a;
        boolean z = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<BDNotifyListener> it = this.a.iterator();
            while (it.hasNext()) {
                if (it.next().mNotified < 3) {
                    z = true;
                }
            }
        }
        return z;
    }

    public void a() {
        PendingIntent pendingIntent = this.j;
        if (pendingIntent != null) {
            this.k.cancel(pendingIntent);
        }
        this.c = null;
        this.d = 0L;
        if (this.n) {
            this.f.unregisterReceiver(this.l);
        }
        this.n = false;
    }

    private void a(long j) {
        try {
            PendingIntent pendingIntent = this.j;
            if (pendingIntent != null) {
                this.k.cancel(pendingIntent);
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.f, 0, new Intent("android.com.baidu.location.TIMER.NOTIFY"), 201326592);
            this.j = broadcast;
            if (broadcast == null) {
                return;
            }
            this.k.set(0, System.currentTimeMillis() + j, this.j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation) {
        if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 65) {
            if (System.currentTimeMillis() - this.d < DeviceOrientationRequest.OUTPUT_PERIOD_FAST || this.a == null) {
                return;
            }
            this.c = bDLocation;
            this.d = System.currentTimeMillis();
            float[] fArr = new float[1];
            float f = Float.MAX_VALUE;
            for (BDNotifyListener bDNotifyListener : this.a) {
                Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
                float radius = (fArr[0] - bDNotifyListener.mRadius) - bDLocation.getRadius();
                if (radius <= 0.0f) {
                    int i = bDNotifyListener.mNotified;
                    if (i < 3) {
                        bDNotifyListener.mNotified = i + 1;
                        bDNotifyListener.onNotify(bDLocation, fArr[0]);
                        if (bDNotifyListener.mNotified < 3) {
                            this.i = true;
                        }
                    }
                } else if (radius < f) {
                    f = radius;
                }
            }
            if (f < this.b) {
                this.b = f;
            }
            this.g = 0;
            c();
            return;
        }
        a(120000L);
    }
}
