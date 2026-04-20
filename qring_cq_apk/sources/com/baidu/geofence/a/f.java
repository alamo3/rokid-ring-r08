package com.baidu.geofence.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.geofence.PoiItem;
import com.baidu.geofence.model.DPoint;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.b.al;
import com.baidu.location.h.s;
import com.bumptech.glide.load.Key;
import com.google.android.gms.actions.SearchIntents;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.baidu.location.h.h implements LBSAuthManagerListener {
    public String b0;
    public String c0;
    public String d0;
    public boolean e0;
    public DPoint f0;
    public float g0;
    public int h0;
    public String i0;
    public GeoFenceListener k0;
    public String l0;
    public ArrayList m0;
    public Context n0;
    public a o0;
    public final String a0 = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search";
    public boolean j0 = false;

    public interface a {
        void a(int i, ArrayList<PoiItem> arrayList);
    }

    public f(Context context, boolean z, GeoFenceListener geoFenceListener, ArrayList<GeoFence> arrayList) {
        this.el = new HashMap();
        this.e0 = z;
        this.m0 = arrayList;
        this.k0 = geoFenceListener;
        this.n0 = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    public void d(String str) {
        this.i0 = str;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i, String str) {
        GeoFenceListener geoFenceListener;
        if (i != 0 && (geoFenceListener = this.k0) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, this.l0);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.c0 = jSONObject.optString("token");
                    if (s.b() || TextUtils.isEmpty(this.c0)) {
                        return;
                    }
                    a();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void a() {
        if (this.j0) {
            return;
        }
        this.j0 = true;
        ExecutorService executorServiceC = al.a().c();
        if (executorServiceC != null) {
            a(executorServiceC);
        } else {
            c(true);
        }
    }

    @Override // com.baidu.location.h.h
    public void b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        HashMap map = new HashMap();
        map.put(SearchIntents.EXTRA_QUERY, this.b0);
        map.put("token", this.c0);
        map.put("tag", this.d0);
        map.put("output", "json");
        map.put("page_size", "20");
        map.put("ret_coordtype", "gcj02ll");
        try {
            stringBuffer.append("query=");
            stringBuffer.append(URLEncoder.encode(this.b0, Key.STRING_CHARSET_NAME));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", Key.STRING_CHARSET_NAME));
            stringBuffer.append("&ret_coordtype=");
            stringBuffer.append(URLEncoder.encode("gcj02ll", Key.STRING_CHARSET_NAME));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.c0, Key.STRING_CHARSET_NAME));
            stringBuffer.append("&tag=");
            stringBuffer.append(URLEncoder.encode(this.d0, Key.STRING_CHARSET_NAME));
            stringBuffer.append("&page_size=");
            stringBuffer.append(URLEncoder.encode("20", Key.STRING_CHARSET_NAME));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        if (this.e0) {
            try {
                stringBuffer.append("&location=");
                stringBuffer.append(URLEncoder.encode(this.f0.getLatitude() + "," + this.f0.getLongitude(), Key.STRING_CHARSET_NAME));
                stringBuffer.append("&coord_type=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(2), Key.STRING_CHARSET_NAME));
                stringBuffer.append("&radius=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(this.g0), Key.STRING_CHARSET_NAME));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
            map.put("location", this.f0.getLatitude() + "," + this.f0.getLongitude());
            map.put("coord_type", String.valueOf(2));
            map.put("radius", String.valueOf(this.g0));
        } else {
            stringBuffer.append("&region=");
            try {
                stringBuffer.append(URLEncoder.encode(this.i0, Key.STRING_CHARSET_NAME));
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
            map.put("region", this.i0);
        }
        String strA = com.baidu.geofence.a.a.a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strA);
        this.eh = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search?" + stringBuffer.toString();
    }

    public void c(String str) {
        this.d0 = str;
    }

    public void a(float f) {
        this.g0 = f;
    }

    public void b(String str) {
        this.b0 = str;
    }

    public void a(int i) {
        this.h0 = i;
    }

    public void a(a aVar) {
        this.o0 = aVar;
    }

    public void a(DPoint dPoint) {
        this.f0 = dPoint;
    }

    public void a(String str) {
        this.l0 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01b0 A[Catch: JSONException -> 0x0148, LOOP:0: B:24:0x006c->B:59:0x01b0, LOOP_END, TryCatch #1 {JSONException -> 0x0148, blocks: (B:56:0x01ab, B:61:0x01c0, B:59:0x01b0, B:48:0x012f, B:53:0x014f, B:62:0x01cf, B:64:0x01d4), top: B:76:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01af A[SYNTHETIC] */
    @Override // com.baidu.location.h.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r27) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.geofence.a.f.a(boolean):void");
    }
}
