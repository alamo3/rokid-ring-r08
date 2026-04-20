package com.baidu.geofence;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.geofence.a.f;
import com.baidu.geofence.a.j;
import com.baidu.geofence.model.DPoint;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.location.h.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GeoFenceClient extends BDAbstractLocationListener implements j.a {
    public static Handler z;
    public String b;
    public GeoFenceListener d;
    public LocationClient f;
    public Intent g;
    public PendingIntent h;
    public Context i;
    public LocationClientOption m;
    public long p;
    public int c = 600;
    public int j = 1;
    public int k = 1;
    public boolean l = true;
    public boolean n = false;
    public boolean o = false;
    public int v = Integer.MAX_VALUE;
    public int w = Integer.MAX_VALUE;
    public int x = Integer.MAX_VALUE;
    public ArrayList e = new ArrayList();
    public Map y = new HashMap();
    public StringBuilder q = new StringBuilder();
    public StringBuilder r = new StringBuilder();
    public StringBuilder s = new StringBuilder();
    public StringBuilder t = new StringBuilder();
    public StringBuilder u = new StringBuilder();

    public GeoFenceClient(Context context) {
        this.i = context;
        z = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(Looper.myLooper());
        try {
            this.f = new LocationClient(this.i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        LocationClientOption locationClientOption = new LocationClientOption();
        this.m = locationClientOption;
        locationClientOption.setScanSpan(5000);
        this.m.setIsNeedAddress(true);
        LocationClient locationClient = this.f;
        if (locationClient != null) {
            locationClient.setLocOption(this.m);
            this.f.registerLocationListener(this);
        }
        this.p = System.currentTimeMillis();
        com.baidu.location.h.b.a().a(this.m.prodName, this.i.getPackageName());
    }

    private long a(long j, long j2) {
        return (j2 - j) / 1000;
    }

    private int b(String str) {
        return this.i.getApplicationContext().getSharedPreferences("geofence", 0).getInt(str, 0);
    }

    public static /* synthetic */ int e(GeoFenceClient geoFenceClient) {
        int i = geoFenceClient.k;
        geoFenceClient.k = i + 1;
        return i;
    }

    public static Handler getHandlerInstance() {
        if (z == null) {
            z = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(Looper.myLooper());
        }
        return z;
    }

    public void addGeoFence(DPoint dPoint, String str, float f, String str2) {
        if (dPoint == null) {
            return;
        }
        StringBuilder sb = this.q;
        sb.append("[");
        sb.append(dPoint.getLatitude());
        sb.append(",");
        sb.append(dPoint.getLongitude());
        sb.append(",");
        sb.append(str);
        sb.append(",");
        sb.append(f);
        sb.append(",");
        sb.append(str2);
        sb.append("]");
        a("1", b("1") + 1);
        if (TextUtils.isEmpty(str) || !a(str) || f <= 0.0f || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.d;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        BDLocation bDLocationA = a(dPoint, str);
        if (Math.abs(bDLocationA.getLatitude()) > 90.0d || Math.abs(bDLocationA.getLongitude()) > 180.0d) {
            GeoFenceListener geoFenceListener2 = this.d;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        DPoint dPoint2 = new DPoint(bDLocationA.getLatitude(), bDLocationA.getLongitude());
        for (GeoFence geoFence : this.e) {
            if (geoFence.getType() == 20 && geoFence.getCenter().getLatitude() == dPoint2.getLatitude() && geoFence.getCenter().getLongitude() == dPoint2.getLongitude() && geoFence.getRadius() == f) {
                this.d.onGeoFenceCreateFinished(this.e, 14, str2);
                return;
            }
        }
        GeoFence geoFence2 = new GeoFence();
        geoFence2.setFenceType(20);
        geoFence2.setActivatesAction(this.b);
        if (!TextUtils.isEmpty(this.b) && this.b.contains("3")) {
            geoFence2.setStayTime(this.c);
        }
        geoFence2.setCustomId(str2);
        int i = this.k;
        this.k = i + 1;
        geoFence2.setFenceId(String.valueOf(i));
        geoFence2.setCenter(dPoint2);
        geoFence2.setRadius(f);
        a(geoFence2);
        this.e.add(geoFence2);
        this.y.put(geoFence2.getFenceId(), 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(geoFence2);
        GeoFenceListener geoFenceListener3 = this.d;
        if (geoFenceListener3 != null) {
            geoFenceListener3.onGeoFenceCreateFinished(arrayList, 7, str2);
        }
        this.o = false;
        a();
    }

    @Override // com.baidu.geofence.a.j.a
    public void clear() {
        c();
    }

    public void createPendingIntent(String str) {
        this.g = new Intent(str);
    }

    public List<GeoFence> getAllGeoFence() {
        return this.e;
    }

    public void isHighAccuracyLoc(boolean z2) {
        this.n = z2;
    }

    public boolean isPause() {
        LocationClient locationClient = this.f;
        return (locationClient == null || this.l || locationClient.isStarted()) ? false : true;
    }

    @Override // com.baidu.location.BDAbstractLocationListener
    public void onReceiveLocation(BDLocation bDLocation) {
        LocationClientOption locationClientOption;
        LocationClientOption.LocationMode locationMode;
        int i;
        d();
        if (this.l) {
            if (bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66 || bDLocation.getLocType() == 61) {
                for (GeoFence geoFence : this.e) {
                    if (geoFence.isAble() && !TextUtils.isEmpty(geoFence.getActivatesAction())) {
                        if (geoFence.getType() == 20 || geoFence.getType() == 22) {
                            a(1, bDLocation, geoFence);
                        } else {
                            if (geoFence.getType() == 21) {
                                i = 2;
                            } else if (geoFence.getType() == 23) {
                                i = 3;
                            }
                            a(i, bDLocation, geoFence);
                        }
                    }
                }
            } else {
                for (GeoFence geoFence2 : this.e) {
                    if (!geoFence2.isSend() || !TextUtils.isEmpty(geoFence2.getActivatesAction())) {
                        a(18, geoFence2, bDLocation.getLocType());
                    }
                }
            }
        }
        if (this.o) {
            return;
        }
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = true;
        for (GeoFence geoFence3 : this.e) {
            if (!TextUtils.isEmpty(geoFence3.getActivatesAction())) {
                z4 = false;
            }
            if (geoFence3.getType() == 23 && !TextUtils.isEmpty(geoFence3.getActivatesAction())) {
                z2 = true;
            }
            if (geoFence3.isOneSecond()) {
                z3 = true;
            }
        }
        if (z4) {
            pauseGeoFence();
            return;
        }
        this.l = true;
        this.o = false;
        LocationClientOption locationClientOption2 = this.m;
        if (!z2) {
            locationClientOption2.setIsNeedAddress(false);
        } else if (!TextUtils.equals(locationClientOption2.getAddrType(), "all")) {
            this.m.setIsNeedAddress(true);
        }
        LocationClientOption locationClientOption3 = this.m;
        if (z3) {
            locationClientOption3.setScanSpan(1000);
            if (this.n) {
                LocationClientOption.LocationMode locationMode2 = this.m.getLocationMode();
                locationMode = LocationClientOption.LocationMode.Hight_Accuracy;
                if (locationMode2 != locationMode) {
                    locationClientOption = this.m;
                    locationClientOption.setLocationMode(locationMode);
                }
            }
        } else {
            locationClientOption3.setScanSpan(5000);
            if (this.m.getLocationMode() == LocationClientOption.LocationMode.Hight_Accuracy) {
                locationClientOption = this.m;
                locationMode = LocationClientOption.LocationMode.Battery_Saving;
                locationClientOption.setLocationMode(locationMode);
            }
        }
        LocationClient locationClient = this.f;
        if (locationClient != null) {
            locationClient.setLocOption(this.m);
        }
        a();
    }

    public void pauseGeoFence() {
        this.o = true;
        this.l = false;
        LocationClient locationClient = this.f;
        if (locationClient == null || !locationClient.isStarted()) {
            return;
        }
        this.f.stop();
    }

    public void removeGeoFence() {
        ArrayList arrayList = this.e;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.e.clear();
        this.l = false;
        this.k = 1;
        this.y.clear();
        LocationClient locationClient = this.f;
        if (locationClient == null || !locationClient.isStarted()) {
            return;
        }
        this.f.stop();
    }

    public void resumeGeoFence() {
        ArrayList arrayList = this.e;
        if (arrayList == null || arrayList.size() == 0 || b() || !isPause()) {
            return;
        }
        this.l = true;
        this.o = false;
        a();
    }

    public void setActivateAction(int i) {
        String str;
        if (i == 1) {
            str = "1";
        } else if (i == 2) {
            str = "2";
        } else if (i == 3) {
            str = "3";
        } else if (i == 4) {
            str = "12";
        } else if (i == 5) {
            str = "13";
        } else {
            if (i != 6) {
                if (i == 7) {
                    str = "123";
                }
                TextUtils.isEmpty(this.b);
            }
            str = "23";
        }
        this.b = str;
        TextUtils.isEmpty(this.b);
    }

    public void setGeoFenceAble(String str, boolean z2) {
        ArrayList arrayList;
        if (TextUtils.isEmpty(str) || (arrayList = this.e) == null || arrayList.size() == 0) {
            return;
        }
        for (GeoFence geoFence : this.e) {
            if (TextUtils.equals(geoFence.getFenceId(), str)) {
                geoFence.setAble(z2);
            }
        }
    }

    public void setGeoFenceListener(GeoFenceListener geoFenceListener) {
        this.d = geoFenceListener;
    }

    public void setStayTime(int i) {
        this.c = i;
    }

    public void setTriggerCount(int i, int i2, int i3) {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        if (this.b.contains("1")) {
            if (i < 1) {
                this.v = 1;
            } else {
                this.v = i;
            }
        }
        if (this.b.contains("2")) {
            if (i2 < 1) {
                this.w = 1;
            } else {
                this.w = i2;
            }
        }
        if (this.b.contains("3")) {
            if (i3 < 1) {
                this.x = 1;
            } else {
                this.x = i3;
            }
        }
    }

    private void c() {
        SharedPreferences.Editor editorEdit = this.i.getApplicationContext().getSharedPreferences("geofence", 0).edit();
        editorEdit.putInt("1", 0);
        editorEdit.putInt("2", 0);
        editorEdit.putInt("3", 0);
        editorEdit.putInt("4", 0);
        editorEdit.putInt("5", 0);
        editorEdit.apply();
    }

    private void d() {
        if (!(b("1") == 0 && b("2") == 0 && b("3") == 0 && b("4") == 0 && b("5") == 0) && a(this.p, System.currentTimeMillis()) > 60) {
            ArrayList<StringBuilder> arrayList = new ArrayList<>();
            arrayList.add(this.q);
            arrayList.add(this.r);
            arrayList.add(this.s);
            arrayList.add(this.t);
            arrayList.add(this.u);
            j jVar = new j();
            jVar.a(arrayList);
            jVar.a(this);
            jVar.a(new String[]{"circleFence:" + b("1"), "polygonFence:" + b("2"), "poiCircleFence:" + b("3"), "poiRegionFence:" + b("4"), "regionFence:" + b("5")});
            this.p = System.currentTimeMillis();
        }
    }

    private void e(GeoFence geoFence, BDLocation bDLocation) {
        if (geoFence.isIn() && !geoFence.isOut()) {
            geoFence.setEndTimeMillis(System.currentTimeMillis());
            geoFence.setOut(true);
        }
        if (!geoFence.isSend()) {
            a(25, geoFence, bDLocation.getLocType());
            if (geoFence.getActivatesAction().contains("2")) {
                b(geoFence, bDLocation);
            }
            geoFence.setStatus(25);
            geoFence.setSend(true);
            return;
        }
        if (((Integer) this.y.get(geoFence.getFenceId())).intValue() != 1 && geoFence.getActivatesAction().contains("2")) {
            b(geoFence, bDLocation);
        }
        if (geoFence.getActivatesAction().contains("3") && geoFence.isIn() && a(geoFence.getStartTimeMillis(), geoFence.getEndTimeMillis()) > geoFence.getStayTime()) {
            d(geoFence, bDLocation);
        }
    }

    public void addGeoFence(String str, String str2) {
        StringBuilder sb = this.u;
        sb.append("[");
        sb.append(str);
        sb.append(",");
        sb.append(str2);
        sb.append("]");
        a("5", b("5") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.d;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        for (GeoFence geoFence : this.e) {
            if (geoFence.getType() == 23 && TextUtils.equals(geoFence.getRegion(), str)) {
                GeoFenceListener geoFenceListener2 = this.d;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 14, str2);
                    return;
                }
                return;
            }
        }
        com.baidu.geofence.a.b bVar = new com.baidu.geofence.a.b(str, this.i);
        bVar.a(this.d);
        bVar.a(new d(this, str2, str));
    }

    public boolean removeGeoFence(GeoFence geoFence) {
        ArrayList arrayList;
        if (geoFence != null && (arrayList = this.e) != null && !arrayList.isEmpty()) {
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((GeoFence) it.next()).getFenceId(), geoFence.getFenceId())) {
                    this.e.remove(geoFence);
                    return true;
                }
            }
        }
        return false;
    }

    private BDLocation a(DPoint dPoint, String str) {
        String str2;
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLatitude(dPoint.getLatitude());
        bDLocation.setLongitude(dPoint.getLongitude());
        if (TextUtils.equals(BDLocation.BDLOCATION_COOR_TYPE_BD09MC, str)) {
            str2 = BDLocation.BDLOCATION_BD09_TO_GCJ02;
        } else if (TextUtils.equals(BDLocation.BDLOCATION_GCJ02_TO_BD09LL, str)) {
            str2 = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
        } else {
            if (!TextUtils.equals("wgs84", str)) {
                if (!TextUtils.equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02, str)) {
                    return null;
                }
                BDLocation bDLocation2 = new BDLocation();
                bDLocation2.setLatitude(dPoint.getLatitude());
                bDLocation2.setLongitude(dPoint.getLongitude());
                return bDLocation2;
            }
            str2 = BDLocation.BDLOCATION_WGS84_TO_GCJ02;
        }
        return LocationClient.getBDLocationInCoorType(bDLocation, str2);
    }

    private void b(GeoFence geoFence) {
        if (this.m.getScanSpan() != 1000) {
            this.m.setScanSpan(1000);
            if (this.n) {
                LocationClientOption.LocationMode locationMode = this.m.getLocationMode();
                LocationClientOption.LocationMode locationMode2 = LocationClientOption.LocationMode.Hight_Accuracy;
                if (locationMode != locationMode2) {
                    this.m.setLocationMode(locationMode2);
                }
            }
            LocationClient locationClient = this.f;
            if (locationClient != null) {
                locationClient.setLocOption(this.m);
            }
            geoFence.setOneSecond(true);
        }
    }

    private void c(GeoFence geoFence) {
        geoFence.setIn(false);
        geoFence.setOut(false);
        geoFence.setStartTimeMillis(0L);
        geoFence.setEndTimeMillis(0L);
    }

    private void d(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(17);
        if (a(17, geoFence, bDLocation.getLocType())) {
            geoFence.setStayTriggerCount(geoFence.getStayTriggerCount() - 1);
            c(geoFence);
        }
        if (geoFence.getStayTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("3", ""));
    }

    public void addGeoFence(String str, String str2, DPoint dPoint, String str3, float f, int i, String str4) {
        if (dPoint == null) {
            return;
        }
        StringBuilder sb = this.s;
        sb.append("[");
        sb.append(str);
        sb.append(",");
        sb.append(str2);
        sb.append(",");
        sb.append("(");
        sb.append(dPoint.getLatitude());
        sb.append(",");
        sb.append(dPoint.getLongitude());
        sb.append(")");
        sb.append(",");
        sb.append(str3);
        sb.append(",");
        sb.append(f);
        sb.append(",");
        sb.append(i);
        sb.append(",");
        sb.append(str4);
        sb.append("]");
        a("3", b("3") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || f < 1.0f || f > 5000.0f || i <= 0 || i > 25 || TextUtils.isEmpty(str4) || !a(str3)) {
            GeoFenceListener geoFenceListener = this.d;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        BDLocation bDLocationA = a(dPoint, str3);
        if (Math.abs(bDLocationA.getLatitude()) > 90.0d || Math.abs(bDLocationA.getLongitude()) > 180.0d) {
            GeoFenceListener geoFenceListener2 = this.d;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        if (!s.a(this.i)) {
            GeoFenceListener geoFenceListener3 = this.d;
            if (geoFenceListener3 != null) {
                geoFenceListener3.onGeoFenceCreateFinished(null, 9, str4);
                return;
            }
            return;
        }
        DPoint dPoint2 = new DPoint(bDLocationA.getLatitude(), bDLocationA.getLongitude());
        f fVar = new f(this.i, true, this.d, this.e);
        fVar.a(i);
        fVar.b(str);
        fVar.c(str2);
        fVar.a(dPoint2);
        fVar.a(f);
        fVar.a(str4);
        fVar.a(new b(this, str4, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.l = true;
        LocationClient locationClient = this.f;
        if (locationClient == null || locationClient.isStarted()) {
            return;
        }
        this.f.start();
    }

    private void b(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(16);
        if (a(16, geoFence, bDLocation.getLocType())) {
            geoFence.setOutTriggerCount(geoFence.getOutTriggerCount() - 1);
        }
        if (geoFence.getOutTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("2", ""));
    }

    private void c(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(15);
        if (a(15, geoFence, bDLocation.getLocType())) {
            geoFence.setInTriggerCount(geoFence.getInTriggerCount() - 1);
        }
        if (geoFence.getInTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("1", ""));
    }

    public void addGeoFence(String str, String str2, String str3, int i, String str4) {
        StringBuilder sb = this.t;
        sb.append("[");
        sb.append(str);
        sb.append(",");
        sb.append(str2);
        sb.append(",");
        sb.append(str3);
        sb.append(",");
        sb.append(i);
        sb.append(",");
        sb.append(str4);
        sb.append("]");
        a("4", b("4") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || i == 0 || TextUtils.isEmpty(str4)) {
            GeoFenceListener geoFenceListener = this.d;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        if (!s.a(this.i)) {
            GeoFenceListener geoFenceListener2 = this.d;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 9, str4);
                return;
            }
            return;
        }
        f fVar = new f(this.i, false, this.d, this.e);
        fVar.b(str);
        fVar.d(str3);
        fVar.c(str2);
        fVar.a(i);
        fVar.a(str4);
        fVar.a(new c(this, str4, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(int r19, com.baidu.location.BDLocation r20, com.baidu.geofence.GeoFence r21) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.geofence.GeoFenceClient.a(int, com.baidu.location.BDLocation, com.baidu.geofence.GeoFence):void");
    }

    private boolean b() {
        ArrayList arrayList = this.e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(((GeoFence) it.next()).getActivatesAction())) {
                    return false;
                }
            }
        }
        return true;
    }

    public void addGeoFence(ArrayList<DPoint> arrayList, String str, String str2) {
        StringBuilder sb = this.r;
        sb.append("[");
        sb.append(str);
        sb.append(",");
        sb.append(str2);
        if (arrayList != null && !arrayList.isEmpty()) {
            for (DPoint dPoint : arrayList) {
                StringBuilder sb2 = this.r;
                sb2.append(",");
                sb2.append("(");
                sb2.append(dPoint.getLatitude());
                sb2.append(",");
                sb2.append(dPoint.getLongitude());
                sb2.append(")");
            }
        }
        this.r.append("]");
        a("2", b("2") + 1);
        if (arrayList == null || arrayList.size() < 3 || TextUtils.isEmpty(str) || !a(str) || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.d;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        ArrayList<DPoint> arrayList2 = new ArrayList<>();
        Iterator<DPoint> it = arrayList.iterator();
        while (it.hasNext()) {
            BDLocation bDLocationA = a(it.next(), str);
            if (Math.abs(bDLocationA.getLatitude()) > 90.0d || Math.abs(bDLocationA.getLongitude()) > 180.0d) {
                GeoFenceListener geoFenceListener2 = this.d;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 8, str2);
                    return;
                }
                return;
            }
            arrayList2.add(new DPoint(bDLocationA.getLatitude(), bDLocationA.getLongitude()));
        }
        Iterator it2 = this.e.iterator();
        while (true) {
            if (!it2.hasNext()) {
                GeoFence geoFence = new GeoFence();
                geoFence.setPoints(arrayList2);
                geoFence.setFenceType(21);
                geoFence.setActivatesAction(this.b);
                if (!TextUtils.isEmpty(this.b) && this.b.contains("3")) {
                    geoFence.setStayTime(this.c);
                }
                geoFence.setCustomId(str2);
                int i = this.k;
                this.k = i + 1;
                geoFence.setFenceId(String.valueOf(i));
                a(geoFence);
                this.e.add(geoFence);
                this.y.put(geoFence.getFenceId(), 2);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(geoFence);
                GeoFenceListener geoFenceListener3 = this.d;
                if (geoFenceListener3 != null) {
                    geoFenceListener3.onGeoFenceCreateFinished(arrayList3, 7, str2);
                }
                this.o = false;
                a();
                return;
            }
            GeoFence geoFence2 = (GeoFence) it2.next();
            if (geoFence2.getType() == 21 && geoFence2.getPoints().size() == arrayList2.size()) {
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList2.size() && arrayList2.get(i3).getLatitude() == geoFence2.getPoints().get(i3).getLatitude() && arrayList2.get(i3).getLongitude() == geoFence2.getPoints().get(i3).getLongitude(); i3++) {
                    i2++;
                }
                if (i2 == arrayList2.size()) {
                    GeoFenceListener geoFenceListener4 = this.d;
                    if (geoFenceListener4 != null) {
                        geoFenceListener4.onGeoFenceCreateFinished(null, 14, str2);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GeoFence geoFence) {
        String activatesAction = geoFence.getActivatesAction();
        if (TextUtils.isEmpty(activatesAction)) {
            return;
        }
        if (activatesAction.contains("1")) {
            int i = this.v;
            if (i < 1) {
                geoFence.setInTriggerCount(1);
            } else {
                geoFence.setInTriggerCount(i);
            }
        }
        if (activatesAction.contains("2")) {
            int i2 = this.w;
            if (i2 < 1) {
                geoFence.setOutTriggerCount(1);
            } else {
                geoFence.setOutTriggerCount(i2);
            }
        }
        if (activatesAction.contains("3")) {
            int i3 = this.x;
            if (i3 < 1) {
                geoFence.setStayTriggerCount(1);
            } else {
                geoFence.setStayTriggerCount(i3);
            }
        }
    }

    private void a(GeoFence geoFence, BDLocation bDLocation) {
        if (geoFence.getActivatesAction().contains("3") && !geoFence.isIn()) {
            geoFence.setStartTimeMillis(System.currentTimeMillis());
            geoFence.setIn(true);
        }
        if (!geoFence.isSend()) {
            a(24, geoFence, bDLocation.getLocType());
            if (geoFence.getActivatesAction().contains("1")) {
                c(geoFence, bDLocation);
            }
            geoFence.setStatus(24);
            geoFence.setSend(true);
            return;
        }
        if (((Integer) this.y.get(geoFence.getFenceId())).intValue() != 0 && geoFence.getActivatesAction().contains("1")) {
            c(geoFence, bDLocation);
        }
        if (!geoFence.getActivatesAction().contains("3") || !geoFence.isIn() || geoFence.isOut() || a(geoFence.getStartTimeMillis(), System.currentTimeMillis()) <= geoFence.getStayTime()) {
            return;
        }
        d(geoFence, bDLocation);
    }

    private void a(String str, int i) {
        SharedPreferences.Editor editorEdit = this.i.getApplicationContext().getSharedPreferences("geofence", 0).edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    private boolean a(int i, GeoFence geoFence, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("3", i);
        bundle.putString("2", geoFence.getCustomId());
        bundle.putParcelable("5", geoFence);
        bundle.putInt("4", i2);
        bundle.putString("1", geoFence.getFenceId());
        this.g.setExtrasClassLoader(GeoFence.class.getClassLoader());
        this.g.putExtras(bundle);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.i, this.j, this.g, 201326592);
        this.h = broadcast;
        this.j++;
        try {
            broadcast.send();
            return true;
        } catch (PendingIntent.CanceledException unused) {
            return false;
        }
    }

    private boolean a(String str) {
        return BDLocation.BDLOCATION_COOR_TYPE_GCJ02.equalsIgnoreCase(str) || BDLocation.BDLOCATION_GCJ02_TO_BD09LL.equalsIgnoreCase(str) || BDLocation.BDLOCATION_COOR_TYPE_BD09MC.equalsIgnoreCase(str) || "wgs84".equalsIgnoreCase(str);
    }
}
