package com.baidu.location.b;

import android.location.Location;
import android.os.Bundle;
import com.baidu.location.h.b.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private static String b = "NULL";
    private boolean a = false;
    private long c = -1;
    private int d = -1;

    public static class a {
        private static final n a = new n();
    }

    private String b(Location location) {
        StringBuilder sb = new StringBuilder();
        sb.append(location.getAccuracy());
        sb.append("|");
        sb.append(com.baidu.location.f.e.a);
        sb.append("|");
        Bundle extras = location.getExtras();
        if (extras == null || !extras.containsKey("meanCn0")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("meanCn0"));
        }
        sb.append("|");
        if (extras == null || !extras.containsKey("SourceType")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("SourceType"));
        }
        sb.append("|");
        sb.append(b);
        return sb.toString();
    }

    private void d() {
        String strA = com.baidu.location.h.b.b.a().a(b.EnumC0028b.GPS_CHECKER_STATUS);
        if (strA != null && h.a(strA, e.a().ca) == 0) {
            this.a = true;
        }
    }

    public int a(Location location) {
        if (location == null) {
            return -1;
        }
        this.c = System.currentTimeMillis() / 1000;
        if (!b()) {
            d();
        }
        int iA = b() ? a(b(location)) : -1;
        this.d = iA;
        return iA;
    }

    public void c() {
        h.b();
        this.a = false;
        b = "";
        this.c = -1L;
        this.d = -1;
    }

    private int a(String str) {
        return h.a(str);
    }

    public boolean b() {
        return this.a;
    }

    public static n a() {
        return a.a;
    }

    public void a(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        StringBuilder sb = new StringBuilder();
        if (arrayList.size() == 0) {
            string = "NULL";
        } else {
            boolean z = true;
            for (ArrayList<Float> arrayList2 : arrayList) {
                if (arrayList2.size() == 6) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(";");
                    }
                    sb.append(String.format("%.1f,", arrayList2.get(2)));
                    sb.append(String.format("%.0f", arrayList2.get(3)));
                }
            }
            string = sb.toString();
        }
        b = string;
    }
}
