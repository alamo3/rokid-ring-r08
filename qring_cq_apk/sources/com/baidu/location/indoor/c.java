package com.baidu.location.indoor;

import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import java.util.Arrays;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private double A;
    private boolean B;
    private double C;
    private boolean D;
    private boolean E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private String M;
    private String N;
    private int Q;
    private String R;
    private int S;
    public String a;
    public String b;
    public double c;
    public double d;
    public double e;
    public double f;
    public String g;
    public String[] h;
    public String i;
    public String j;
    public int k;
    public String l;
    public String m;
    public b n;
    private String[] o;
    private String[] p;
    private double q;
    private double r;
    private int s;
    private long t;
    private int u;
    private int v;
    private String w;
    private String x;
    private String y;
    private int z = 8;
    private double[] O = null;
    private double[] P = null;

    public enum a {
        UNKNOWN(0),
        NORMAL(1),
        AUTH(2),
        BIG_RECT(4),
        RING_RECT(8),
        AOA_RECT(16);

        private int g;

        a(int i) {
            this.g = i;
        }

        public int a() {
            return this.g;
        }
    }

    public class b {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public b() {
        }

        public void a(String str) {
            this.a = str;
        }

        public void b(String str) {
            this.b = str;
        }

        public void c(String str) {
            this.c = str;
        }

        public void d(String str) {
            this.d = str;
        }

        public void e(String str) {
            this.e = str;
        }

        public String toString() {
            return "OfflineFileInfo{fileUrl='" + this.a + "', zipMd5='" + this.b + "', modleMd5='" + this.c + "', dataMd5='" + this.d + "', dictMd5='" + this.e + "'}";
        }
    }

    public c(JSONObject jSONObject) {
        String string;
        String[] strArrSplit;
        JSONObject jSONObjectOptJSONObject;
        this.s = 100;
        this.t = 2500L;
        this.u = 20;
        this.v = 0;
        this.w = "default";
        this.x = "default";
        this.y = "0|0";
        this.A = 1.0d;
        this.B = true;
        this.C = 0.0d;
        this.D = false;
        this.E = false;
        this.F = 2;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = "";
        this.N = "";
        this.Q = 0;
        this.S = 0;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("rect_type")) {
                    this.H = jSONObject.optInt("rect_type");
                    if (jSONObject.has("aoa_device_path")) {
                        this.R = jSONObject.getString("aoa_device_path");
                    }
                    int i = this.H;
                    a aVar = a.AUTH;
                    if ((i & aVar.a()) == aVar.a()) {
                        this.I = 1;
                    } else {
                        this.I = 0;
                    }
                    int i2 = this.H;
                    a aVar2 = a.BIG_RECT;
                    if ((i2 & aVar2.a()) == aVar2.a()) {
                        this.J = 1;
                    } else {
                        this.J = 0;
                    }
                    int i3 = this.H;
                    a aVar3 = a.RING_RECT;
                    if ((i3 & aVar3.a()) == aVar3.a()) {
                        this.K = 1;
                    } else {
                        this.K = 0;
                    }
                    a aVar4 = a.NORMAL;
                    aVar4.a();
                    aVar4.a();
                }
                int i4 = this.H;
                a aVar5 = a.AOA_RECT;
                if ((i4 & aVar5.a()) == aVar5.a()) {
                    this.v = 1;
                } else {
                    this.v = 0;
                }
                if (jSONObject.has("bldg")) {
                    this.a = jSONObject.optString("bldg");
                }
                if (jSONObject.has("bid")) {
                    this.b = jSONObject.optString("bid");
                }
                if (jSONObject.has("inout_points")) {
                    this.l = jSONObject.optString("inout_points");
                }
                if (jSONObject.has("off_ble_ver")) {
                    this.m = jSONObject.optString("off_ble_ver");
                }
                if (jSONObject.has("max_scan_num")) {
                    this.s = jSONObject.optInt("max_scan_num");
                }
                if (jSONObject.has("scan_time_interval")) {
                    this.t = jSONObject.optInt("scan_time_interval");
                }
                if (jSONObject.has("offloc_top_count")) {
                    this.u = jSONObject.optInt("offloc_top_count");
                }
                if (jSONObject.has("scenario_detector")) {
                    this.w = jSONObject.optString("scenario_detector");
                }
                if (jSONObject.has("passageway_info")) {
                    this.x = jSONObject.optString("passageway_info");
                }
                if (jSONObject.has("offloc_parameter")) {
                    this.y = jSONObject.optString("offloc_parameter");
                }
                if (jSONObject.has("uuid")) {
                    this.g = jSONObject.getString("uuid").replace("-", "");
                }
                if (jSONObject.has("uuids")) {
                    String string2 = jSONObject.getString("uuids");
                    if (!"".equals(string2)) {
                        if (string2.contains("|")) {
                            String[] strArrSplit2 = string2.split("\\|");
                            for (int i5 = 0; i5 < strArrSplit2.length; i5++) {
                                strArrSplit2[i5] = strArrSplit2[i5].replace("-", "").toUpperCase();
                            }
                            this.h = strArrSplit2;
                        } else {
                            this.h = new String[]{string2.replace("-", "").toUpperCase()};
                        }
                    }
                }
                if (jSONObject.has("encrypt_uuids")) {
                    String strOptString = jSONObject.optString("encrypt_uuids");
                    if (!"".equals(strOptString)) {
                        if (strOptString.contains("|")) {
                            String[] strArrSplit3 = strOptString.split("\\|");
                            for (int i6 = 0; i6 < strArrSplit3.length; i6++) {
                                strArrSplit3[i6] = strArrSplit3[i6].replace("-", "").toUpperCase();
                            }
                            this.o = strArrSplit3;
                        } else {
                            this.o = new String[]{strOptString.replace("-", "").toUpperCase()};
                        }
                    }
                }
                a(this.h, this.o);
                if (jSONObject.has("support_types")) {
                    this.i = jSONObject.optString("support_types");
                }
                if (jSONObject.has("conf_type")) {
                    this.j = jSONObject.optString("conf_type");
                }
                if (jSONObject.has("offline_data_mode")) {
                    this.F = jSONObject.optInt("offline_data_mode");
                }
                if (jSONObject.has("algo_rects")) {
                    this.N = jSONObject.optString("algo_rects");
                    if ("zqxfbsd".equals(this.a)) {
                        a(this.N);
                    }
                }
                if (jSONObject.has("is_need_walk_navi_link")) {
                    this.Q = jSONObject.optInt("is_need_walk_navi_link");
                }
                String str = "indoor_file_info_v2";
                String str2 = "is_support_off_ble_v2";
                int i7 = this.F;
                if (i7 == 2) {
                    str = "indoor_file_info_v2";
                    str2 = "is_support_off_ble_v2";
                } else if (i7 == 3) {
                    str = "indoor_file_info_v3";
                    str2 = "is_support_off_ble_v3";
                }
                if (jSONObject.has(str2)) {
                    this.k = jSONObject.optInt(str2);
                }
                if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONArray(str).optJSONObject(0)) == null) {
                    this.E = false;
                } else {
                    this.n = new b();
                    this.E = true;
                    if (jSONObjectOptJSONObject.has("file_path")) {
                        this.n.a(jSONObjectOptJSONObject.optString("file_path"));
                    } else {
                        this.E = false;
                    }
                    if (jSONObjectOptJSONObject.has("zip_md5")) {
                        this.n.b(jSONObjectOptJSONObject.optString("zip_md5"));
                    } else {
                        this.E = false;
                    }
                    if (jSONObjectOptJSONObject.has("model_md5")) {
                        this.n.c(jSONObjectOptJSONObject.optString("model_md5"));
                    } else {
                        this.E = false;
                    }
                    if (jSONObjectOptJSONObject.has("data_md5")) {
                        this.n.d(jSONObjectOptJSONObject.optString("data_md5"));
                    } else {
                        this.E = false;
                    }
                    if (jSONObjectOptJSONObject.has("dict_md5")) {
                        this.n.e(jSONObjectOptJSONObject.optString("dict_md5"));
                    } else {
                        this.E = false;
                    }
                }
                if (jSONObject.has("rect") && (string = jSONObject.getString("rect")) != null && string.contains(",") && (strArrSplit = string.split(",")) != null && strArrSplit.length >= 4) {
                    this.c = Double.valueOf(strArrSplit[1]).doubleValue();
                    this.e = Double.valueOf(strArrSplit[0]).doubleValue();
                    this.d = Double.valueOf(strArrSplit[3]).doubleValue();
                    double dDoubleValue = Double.valueOf(strArrSplit[2]).doubleValue();
                    this.f = dDoubleValue;
                    double d = this.c;
                    this.q = (this.e + d) / 2.0d;
                    double d2 = this.d;
                    this.r = (dDoubleValue + d2) / 2.0d;
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(d, d2, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.c = dArrCoorEncrypt[0];
                    this.d = dArrCoorEncrypt[1];
                    double[] dArrCoorEncrypt2 = Jni.coorEncrypt(this.e, this.f, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.e = dArrCoorEncrypt2[0];
                    this.f = dArrCoorEncrypt2[1];
                }
                if (jSONObject.has("indoor_log_rate")) {
                    this.A = jSONObject.optDouble("indoor_log_rate");
                    if (new Random().nextDouble() <= this.A) {
                        this.B = true;
                    } else {
                        this.B = false;
                    }
                }
                if (jSONObject.has("sensor_log_rate")) {
                    this.C = jSONObject.optDouble("sensor_log_rate");
                    if (new Random().nextDouble() <= this.C) {
                        this.D = true;
                    } else {
                        this.D = false;
                    }
                }
                if (jSONObject.has("is_support_poi_data")) {
                    this.G = jSONObject.optInt("is_support_poi_data");
                }
                if (jSONObject.has("is_use_bms")) {
                    this.L = jSONObject.optInt("is_use_bms");
                }
                if (jSONObject.has("new_indoorloc_param")) {
                    this.M = jSONObject.optString("new_indoorloc_param");
                }
                if (jSONObject.has("is_support_reverse")) {
                    this.S = jSONObject.optInt("is_support_reverse");
                }
            } catch (Exception unused) {
            }
        }
    }

    public int a() {
        return this.s;
    }

    public String[] b() {
        return this.o;
    }

    public String[] c() {
        return this.p;
    }

    public int d() {
        return this.J;
    }

    public String toString() {
        return "BlePdrEffectArea{bldg='" + this.a + "', bid='" + this.b + "', lon0=" + this.c + ", lat0=" + this.d + ", lon1=" + this.e + ", lat1=" + this.f + ", uuid='" + this.g + "', uuids=" + Arrays.toString(this.h) + ", encryptUuids=" + Arrays.toString(this.o) + ", allUuids=" + Arrays.toString(this.p) + ", supportTypes='" + this.i + "', confType='" + this.j + "', isSupportOffBle=" + this.k + ", inoutPoints='" + this.l + "', offBleVer='" + this.m + "', offline_data_mode=" + this.F + ", offlineFileInfo=" + this.n + ", middlelon=" + this.q + ", middlelat=" + this.r + ", bleNumlimit=" + this.s + ", conf='" + this.w + "', passageWayInfo='" + this.x + "', offLocParameter='" + this.y + "', mThrYaw=" + this.z + ", mIndoorLogRate=" + this.A + ", isIndoorLogReport=" + this.B + ", mIndoorSensorLogRate=" + this.C + ", isIndoorSensorLogReport=" + this.D + ", isOfflineServerDataValid=" + this.E + ", isNeedCompanyAuth=" + this.I + ", rectType=" + this.H + ", isBigRect=" + this.J + ", isRingRect=" + this.K + ", isUseBMS=" + this.L + ", isSupportPoiData=" + this.G + ", algoRects=" + this.N + ", isNeedWalkNaviLink=" + this.Q + ", newIndoorLocParams=" + this.M + ", scanTimeInterval=" + this.t + ", offlocTopCount=" + this.u + ", isSupportReverse=" + this.S + '}';
    }

    private void a(String str) {
        if (str != null) {
            try {
                String[] strArrSplit = str.split(";");
                if (strArrSplit.length >= 3) {
                    int i = Integer.parseInt(strArrSplit[0]);
                    String str2 = strArrSplit[2];
                    if (i != 3 || str2 == null) {
                        return;
                    }
                    String[] strArrSplit2 = str2.split(",");
                    if (strArrSplit2.length >= 8) {
                        double d = Double.parseDouble(strArrSplit2[0]);
                        double d2 = Double.parseDouble(strArrSplit2[1]);
                        double d3 = Double.parseDouble(strArrSplit2[2]);
                        double d4 = Double.parseDouble(strArrSplit2[3]);
                        double d5 = Double.parseDouble(strArrSplit2[4]);
                        double d6 = Double.parseDouble(strArrSplit2[5]);
                        double d7 = Double.parseDouble(strArrSplit2[6]);
                        double d8 = Double.parseDouble(strArrSplit2[7]);
                        this.O = new double[]{d, d3, d5, d7};
                        this.P = new double[]{d2, d4, d6, d8};
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private void a(String[] strArr, String[] strArr2) {
        int length = (strArr == null || strArr.length <= 0) ? 0 : strArr.length;
        int length2 = (strArr2 == null || strArr2.length <= 0) ? 0 : strArr2.length;
        String[] strArr3 = new String[length + length2];
        this.p = strArr3;
        if (strArr != null) {
            System.arraycopy(strArr, 0, strArr3, 0, length);
        }
        if (strArr2 != null) {
            System.arraycopy(strArr2, 0, this.p, length, length2);
        }
    }
}
