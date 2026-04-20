package com.baidu.geofence;

import android.text.TextUtils;
import com.baidu.geofence.a.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class d implements b.a {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ GeoFenceClient c;

    public d(GeoFenceClient geoFenceClient, String str, String str2) {
        this.c = geoFenceClient;
        this.a = str;
        this.b = str2;
    }

    @Override // com.baidu.geofence.a.b.a
    public void a(int i) {
        if (i != 0) {
            if (this.c.d != null) {
                this.c.d.onGeoFenceCreateFinished(null, 13, this.a);
                return;
            }
            return;
        }
        GeoFence geoFence = new GeoFence();
        geoFence.setFenceType(23);
        geoFence.setRegion(this.b);
        geoFence.setKeyWord(this.b);
        geoFence.setCustomId(this.a);
        geoFence.setActivatesAction(this.c.b);
        if (!TextUtils.isEmpty(this.c.b) && this.c.b.contains("3")) {
            geoFence.setStayTime(this.c.c);
        }
        geoFence.setFenceId(String.valueOf(GeoFenceClient.e(this.c)));
        this.c.a(geoFence);
        this.c.e.add(geoFence);
        this.c.y.put(geoFence.getFenceId(), 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(geoFence);
        if (this.c.d != null) {
            this.c.d.onGeoFenceCreateFinished(arrayList, 7, this.a);
        }
        if (!TextUtils.equals(this.c.m.getAddrType(), "all") && this.c.f != null) {
            this.c.m.setIsNeedAddress(true);
            this.c.f.setLocOption(this.c.m);
        }
        this.c.o = false;
        this.c.a();
    }
}
