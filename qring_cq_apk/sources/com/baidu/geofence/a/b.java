package com.baidu.geofence.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.b.al;
import com.baidu.location.h.s;
import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.baidu.location.h.h implements LBSAuthManagerListener {
    public String b0;
    public String c0;
    public GeoFenceListener e0;
    public a f0;
    public final String a0 = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/";
    public boolean d0 = false;

    public interface a {
        void a(int i);
    }

    public b(String str, Context context) {
        this.c0 = str;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i, String str) {
        GeoFenceListener geoFenceListener;
        if (i != 0 && (geoFenceListener = this.e0) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, null);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.b0 = jSONObject.optString("token");
                    if (s.b() || TextUtils.isEmpty(this.b0)) {
                        return;
                    }
                    a();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void a() {
        if (this.d0) {
            return;
        }
        this.d0 = true;
        ExecutorService executorServiceC = al.a().c();
        if (executorServiceC != null) {
            a(executorServiceC);
        } else {
            c(false);
        }
    }

    @Override // com.baidu.location.h.h
    public void b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        try {
            stringBuffer.append("address=");
            stringBuffer.append(URLEncoder.encode(this.c0, Key.STRING_CHARSET_NAME));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.b0, Key.STRING_CHARSET_NAME));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode("json", Key.STRING_CHARSET_NAME));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put("address", this.c0);
        map.put("token", this.b0);
        map.put("output", "json");
        String strA = com.baidu.geofence.a.a.a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strA);
        this.eh = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/?" + stringBuffer.toString();
    }

    public void a(GeoFenceListener geoFenceListener) {
        this.e0 = geoFenceListener;
    }

    public void a(a aVar) {
        this.f0 = aVar;
    }

    @Override // com.baidu.location.h.h
    public void a(boolean z) {
        if (z && TextUtils.isEmpty(this.ej)) {
            GeoFenceClient.getHandlerInstance().post(new c(this));
            return;
        }
        if (!z) {
            GeoFenceClient.getHandlerInstance().post(new d(this));
            return;
        }
        if (z && this.ej != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.ej);
                if (jSONObject.has("status")) {
                    GeoFenceClient.getHandlerInstance().post(new e(this, jSONObject.optInt("status")));
                }
            } catch (JSONException unused) {
                GeoFenceListener geoFenceListener = this.e0;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished(null, 10, null);
                }
            }
        }
        this.d0 = false;
    }
}
