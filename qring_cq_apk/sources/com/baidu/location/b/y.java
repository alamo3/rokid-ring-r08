package com.baidu.location.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class y {
    private static long j = 12000;
    public e a;
    private Context b;
    private WebView c;
    private LocationClient d;
    private a e;
    private List<b> f;
    private boolean g;
    private long h;
    private BDLocation i;
    private f k;
    private boolean l;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        private String a(BDLocation bDLocation) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", bDLocation.getLatitude());
                jSONObject.put("longitude", bDLocation.getLongitude());
                jSONObject.put("radius", bDLocation.getRadius());
                jSONObject.put("errorcode", 1);
                if (bDLocation.hasAltitude()) {
                    jSONObject.put("altitude", bDLocation.getAltitude());
                }
                if (bDLocation.hasSpeed()) {
                    jSONObject.put("speed", bDLocation.getSpeed() / 3.6f);
                }
                if (bDLocation.getLocType() == 61) {
                    jSONObject.put("direction", bDLocation.getDirection());
                }
                if (bDLocation.getBuildingName() != null) {
                    jSONObject.put("buildingname", bDLocation.getBuildingName());
                }
                if (bDLocation.getBuildingID() != null) {
                    jSONObject.put("buildingid", bDLocation.getBuildingID());
                }
                if (bDLocation.getFloor() != null) {
                    jSONObject.put("floor", bDLocation.getFloor());
                }
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.baidu.location.b.z] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string = 0;
            string = 0;
            switch (message.what) {
                case 1:
                    b bVar = (b) message.obj;
                    if (y.this.f != null) {
                        y.this.f.add(bVar);
                    }
                    if (y.this.d != null) {
                        if (y.this.d.requestLocation() != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - y.this.h;
                            if (y.this.i != null && jCurrentTimeMillis <= 10000) {
                                Message messageObtainMessage = y.this.e.obtainMessage(2);
                                messageObtainMessage.obj = y.this.i;
                                messageObtainMessage.sendToTarget();
                                return;
                            }
                        }
                        if (y.this.l) {
                            y.this.e.removeCallbacks(y.this.k);
                            y.this.l = false;
                        }
                        if (y.this.k == null) {
                            y yVar = y.this;
                            yVar.k = new f();
                        }
                        y.this.e.postDelayed(y.this.k, y.j);
                        y.this.l = true;
                        return;
                    }
                    return;
                case 2:
                    a(a((BDLocation) message.obj));
                    return;
                case 3:
                    if (y.this.f == null) {
                        y.this.f = new ArrayList();
                    } else {
                        y.this.f.clear();
                    }
                    y.this.d.registerLocationListener(y.this.a);
                    return;
                case 4:
                    if (y.this.f != null) {
                        y.this.f.clear();
                        y.this.f = null;
                    }
                    y.this.d.unRegisterLocationListener(y.this.a);
                    y.this.h = 0L;
                    y.this.i = null;
                    if (y.this.k != null && y.this.l) {
                        y.this.e.removeCallbacks(y.this.k);
                    }
                    y.this.l = false;
                    y.this.c.removeJavascriptInterface("BaiduLocAssistant");
                    return;
                case 5:
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("errorcode", 0);
                        string = jSONObject.toString();
                        break;
                    } catch (Exception unused) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                case 6:
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("errorcode", 2);
                        string = jSONObject2.toString();
                        break;
                    } catch (Exception unused2) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            a(string);
        }

        private void a(String str) {
            if (y.this.l) {
                y.this.e.removeCallbacks(y.this.k);
                y.this.l = false;
            }
            if (y.this.f == null || y.this.f.size() <= 0) {
                return;
            }
            Iterator it = y.this.f.iterator();
            while (it.hasNext()) {
                try {
                    b bVar = (b) it.next();
                    if (bVar.b() != null) {
                        y.this.c.loadUrl("javascript:" + bVar.b() + "('" + str + "')");
                    }
                    it.remove();
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    public class b {
        private String b;
        private String c;
        private long d;

        public b(String str) {
            this.b = null;
            this.c = null;
            this.d = 0L;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("action")) {
                    this.b = jSONObject.getString("action");
                }
                if (jSONObject.has("callback")) {
                    this.c = jSONObject.getString("callback");
                }
                if (jSONObject.has("timeout")) {
                    long j = jSONObject.getLong("timeout");
                    if (j >= 1000) {
                        long unused = y.j = j;
                    }
                }
                this.d = System.currentTimeMillis();
            } catch (Exception unused2) {
                this.b = null;
                this.c = null;
            }
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }
    }

    public static final class c {
        private static final y a = new y();
    }

    public class d {
        private d() {
        }

        @JavascriptInterface
        public void sendMessage(String str) {
            if (str == null || !y.this.g) {
                return;
            }
            b bVar = y.this.new b(str);
            if (bVar.a() == null || !bVar.a().equals("requestLoc") || y.this.e == null) {
                return;
            }
            Message messageObtainMessage = y.this.e.obtainMessage(1);
            messageObtainMessage.obj = bVar;
            messageObtainMessage.sendToTarget();
        }

        @JavascriptInterface
        public void showLog(String str) {
        }
    }

    public class e extends BDAbstractLocationListener {
        public e() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            Message messageObtainMessage;
            String str;
            if (!y.this.g || bDLocation == null) {
                return;
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            int locType = bDLocation2.getLocType();
            String coorType = bDLocation2.getCoorType();
            if (locType == 61 || locType == 161 || locType == 66) {
                if (coorType != null) {
                    if (coorType.equals(BDLocation.BDLOCATION_COOR_TYPE_GCJ02)) {
                        bDLocation2 = LocationClient.getBDLocationInCoorType(bDLocation2, "gcj2wgs");
                    } else {
                        if (coorType.equals("bd09")) {
                            str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                        } else if (coorType.equals(BDLocation.BDLOCATION_GCJ02_TO_BD09LL)) {
                            str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
                        }
                        bDLocation2 = LocationClient.getBDLocationInCoorType(LocationClient.getBDLocationInCoorType(bDLocation2, str), "gcj2wgs");
                    }
                }
                y.this.h = System.currentTimeMillis();
                y.this.i = new BDLocation(bDLocation2);
                messageObtainMessage = y.this.e.obtainMessage(2);
                messageObtainMessage.obj = bDLocation2;
            } else {
                messageObtainMessage = y.this.e.obtainMessage(5);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    public class f implements Runnable {
        private f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.l = false;
            y.this.e.obtainMessage(6).sendToTarget();
        }
    }

    private y() {
        this.b = null;
        this.d = null;
        this.a = new e();
        this.e = null;
        this.f = null;
        this.g = false;
        this.h = 0L;
        this.i = null;
        this.k = null;
        this.l = false;
    }

    public void b() {
        if (this.g) {
            this.e.obtainMessage(4).sendToTarget();
            this.g = false;
        }
    }

    public static y a() {
        return c.a;
    }

    public void a(Context context, WebView webView, LocationClient locationClient) {
        if (this.g) {
            return;
        }
        this.b = context;
        this.c = webView;
        this.d = locationClient;
        a aVar = new a(Looper.getMainLooper());
        this.e = aVar;
        aVar.obtainMessage(3).sendToTarget();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        this.c.removeJavascriptInterface("searchBoxJavaBridge_");
        this.c.removeJavascriptInterface("accessibility");
        this.c.removeJavascriptInterface("accessibilityTraversal");
        a(this.c);
        this.g = true;
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    private void a(WebView webView) {
        webView.addJavascriptInterface(new d(), "BaiduLocAssistant");
    }
}
