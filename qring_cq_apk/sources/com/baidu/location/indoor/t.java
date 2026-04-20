package com.baidu.location.indoor;

import android.location.Location;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    private List<Location> a;
    private String b;
    private Location c = null;

    public t(String str, Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        a(locationArr);
        this.b = str;
    }

    public String a() {
        return this.b;
    }

    private void a(Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        if (this.a == null) {
            this.a = new ArrayList();
        }
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i = 0; i < locationArr.length; i++) {
            latitude += locationArr[i].getLatitude();
            longitude += locationArr[i].getLongitude();
            this.a.add(locationArr[i]);
        }
        if (this.c == null) {
            Location location = new Location("gps");
            this.c = location;
            location.setLatitude(latitude / ((double) locationArr.length));
            this.c.setLongitude(longitude / ((double) locationArr.length));
        }
    }
}
