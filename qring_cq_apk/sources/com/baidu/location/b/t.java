package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.a.a;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    private boolean a;
    private long b;
    private Context c;
    private com.baidu.a.a d;

    public static class a {
        private static final t a = new t();
    }

    public static class b implements Dns {
        private static b a;
        private com.baidu.a.a b;

        private b(com.baidu.a.a aVar) {
            this.b = aVar;
        }

        public static b a(com.baidu.a.a aVar) {
            if (a == null) {
                a = new b(aVar);
            }
            return a;
        }

        @Override // okhttp3.Dns
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            String str2;
            if (!com.baidu.location.h.e.a.equals(str)) {
                return Dns.c.lookup(str);
            }
            com.baidu.a.b bVarA = this.b.a(str, true);
            ArrayList<String> arrayListD = bVarA.d();
            ArrayList<String> arrayListC = bVarA.c();
            if (arrayListD == null || arrayListD.isEmpty()) {
                str2 = (arrayListC == null || arrayListC.isEmpty()) ? null : arrayListC.get(0);
            } else {
                str2 = "[" + arrayListD.get(0) + "]";
            }
            return str2 != null ? Arrays.asList(InetAddress.getAllByName(str2)) : Dns.c.lookup(str);
        }
    }

    private t() {
        this.a = true;
        this.b = 0L;
    }

    public static t a() {
        return a.a;
    }

    public int b() {
        return this.a ? 1 : 0;
    }

    public Dns c() {
        return this.a ? Dns.c : b.a(this.d);
    }

    public void a(Context context) {
        if (e.a().eb == 0) {
            return;
        }
        this.c = context;
        this.a = af.a(context).getBoolean("IsDomestic", true);
        this.b = af.a(context).getLong("update_result_time", 0L);
        if (this.a) {
            com.baidu.location.h.e.a();
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList("loc.map.baidu.com"));
        com.baidu.a.a aVarA = com.baidu.a.a.a(context);
        this.d = aVarA;
        try {
            aVarA.a("110001");
            this.d.b("nHpsFU98hcqhzFWY17Ht");
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        this.d.a(true);
        this.d.a(true, true);
        this.d.a(a.EnumC0015a.POLICY_TOLERANT);
        this.d.a(arrayList);
    }

    public String b(String str) {
        String str2;
        if (this.a) {
            return str;
        }
        try {
            String host = new URL(str).getHost();
            if (host != null && !host.isEmpty()) {
                com.baidu.a.b bVarA = this.d.a(host, true);
                ArrayList<String> arrayListD = bVarA.d();
                ArrayList<String> arrayListC = bVarA.c();
                if (arrayListD == null || arrayListD.isEmpty()) {
                    str2 = (arrayListC == null || arrayListC.isEmpty()) ? null : arrayListC.get(0);
                } else {
                    str2 = "[" + arrayListD.get(0) + "]";
                }
                return str2 != null ? str.replaceFirst(host, str2) : str;
            }
            return str;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return str;
        }
    }

    public void a(BDLocation bDLocation) {
        if (e.a().eb != 1 || bDLocation.getLongitude() == Double.MIN_VALUE || bDLocation.getLatitude() == Double.MIN_VALUE || System.currentTimeMillis() - this.b <= e.a().ec) {
            return;
        }
        a(bDLocation, this.c);
    }

    private void a(BDLocation bDLocation, Context context) {
        double longitude;
        double latitude;
        String str;
        double[] dArrCoorEncrypt = new double[2];
        String coorType = bDLocation.getCoorType();
        if ("wgs84".equals(coorType)) {
            dArrCoorEncrypt[0] = bDLocation.getLongitude();
            dArrCoorEncrypt[1] = bDLocation.getLatitude();
        } else {
            double[] dArrCoorEncrypt2 = new double[2];
            if (BDLocation.BDLOCATION_GCJ02_TO_BD09LL.equals(coorType)) {
                longitude = bDLocation.getLongitude();
                latitude = bDLocation.getLatitude();
                str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
            } else if ("bd09".equals(coorType)) {
                longitude = bDLocation.getLongitude();
                latitude = bDLocation.getLatitude();
                str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
            } else {
                dArrCoorEncrypt2[0] = bDLocation.getLongitude();
                dArrCoorEncrypt2[1] = bDLocation.getLatitude();
                dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
            }
            dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, str);
            dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
        }
        boolean zA = com.baidu.location.h.g.a().a(dArrCoorEncrypt[0], dArrCoorEncrypt[1]);
        try {
            this.b = System.currentTimeMillis();
            SharedPreferences sharedPreferencesA = af.a(context);
            if (sharedPreferencesA != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                editorEdit.putBoolean("IsDomestic", zA);
                editorEdit.putLong("update_result_time", this.b);
                editorEdit.apply();
            }
        } catch (Exception unused) {
        }
    }

    public boolean a(String str) {
        try {
            String host = new URL(str).getHost();
            if (this.a) {
                return false;
            }
            return com.baidu.location.h.e.a.equals(host);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
