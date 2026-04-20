package com.baidu.geofence;

import android.text.TextUtils;
import com.baidu.geofence.a.f;
import com.baidu.geofence.model.DPoint;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class b implements f.a {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ GeoFenceClient c;

    public b(GeoFenceClient geoFenceClient, String str, String str2) {
        this.c = geoFenceClient;
        this.a = str;
        this.b = str2;
    }

    @Override // com.baidu.geofence.a.f.a
    public void a(int i, ArrayList<PoiItem> arrayList) {
        GeoFence geoFence;
        if (i != 0) {
            if (this.c.d != null) {
                this.c.d.onGeoFenceCreateFinished(null, 13, this.a);
                return;
            }
            return;
        }
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        Iterator<PoiItem> it = arrayList.iterator();
        ArrayList arrayList2 = null;
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            PoiItem next = it.next();
            if (this.c.e == null || this.c.e.size() == 0) {
                geoFence = new GeoFence();
                geoFence.setFenceType(22);
                geoFence.setPoiItem(next);
                geoFence.setRadius(200.0f);
                geoFence.setKeyWord(this.b);
                geoFence.setActivatesAction(this.c.b);
                if (!TextUtils.isEmpty(this.c.b) && this.c.b.contains("3")) {
                    geoFence.setStayTime(this.c.c);
                }
                geoFence.setCustomId(this.a);
                geoFence.setFenceId(String.valueOf(GeoFenceClient.e(this.c)));
                this.c.y.put(geoFence.getFenceId(), 2);
                geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                this.c.a(geoFence);
                arrayList2.add(geoFence);
            } else {
                for (GeoFence geoFence2 : this.c.e) {
                    if (geoFence2.getType() == 22 && next.getLatitude() == geoFence2.getPoiItem().getLatitude() && next.getLongitude() == geoFence2.getPoiItem().getLongitude()) {
                        if (this.c.d != null) {
                            this.c.d.onGeoFenceCreateFinished(null, 14, this.a);
                        }
                        z = true;
                    }
                }
                if (!z) {
                    geoFence = new GeoFence();
                    geoFence.setFenceType(22);
                    geoFence.setPoiItem(next);
                    geoFence.setRadius(200.0f);
                    geoFence.setKeyWord(this.b);
                    geoFence.setActivatesAction(this.c.b);
                    if (!TextUtils.isEmpty(this.c.b) && this.c.b.contains("3")) {
                        geoFence.setStayTime(this.c.c);
                    }
                    geoFence.setCustomId(this.a);
                    geoFence.setFenceId(String.valueOf(GeoFenceClient.e(this.c)));
                    this.c.y.put(geoFence.getFenceId(), 2);
                    geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    this.c.a(geoFence);
                    arrayList2.add(geoFence);
                }
            }
        }
        if (arrayList2 == null) {
            if (this.c.d != null) {
                this.c.d.onGeoFenceCreateFinished(null, 13, this.a);
            }
        } else {
            if (arrayList2.isEmpty() || this.c.e == null) {
                return;
            }
            this.c.e.addAll(arrayList2);
            if (this.c.d != null) {
                this.c.d.onGeoFenceCreateFinished(arrayList2, 7, this.a);
            }
            this.c.o = false;
            this.c.a();
        }
    }
}
