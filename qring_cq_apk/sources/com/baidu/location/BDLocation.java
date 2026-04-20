package com.baidu.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.location.Address;
import com.baidu.location.h.s;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class BDLocation implements Parcelable {
    public static final String BDLOCATION_BD09LL_TO_GCJ02 = "bd09ll2gcj";
    public static final String BDLOCATION_BD09_TO_GCJ02 = "bd092gcj";
    public static final String BDLOCATION_COOR_TYPE_BD09LL = "bd09";
    public static final String BDLOCATION_COOR_TYPE_BD09MC = "bd09mc";
    public static final String BDLOCATION_COOR_TYPE_GCJ02 = "gcj02";
    public static final String BDLOCATION_COOR_TYPE_GCJ03 = "gcj03";
    public static final String BDLOCATION_COOR_TYPE_WGS84 = "wgs84";
    public static final String BDLOCATION_GCJ02_TO_BD09 = "bd09";
    public static final String BDLOCATION_GCJ02_TO_BD09LL = "bd09ll";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU = "bd_beidou";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM = "system";
    public static final String BDLOCATION_WGS84_TO_GCJ02 = "gps2gcj";
    public static final Parcelable.Creator<BDLocation> CREATOR = new b();
    public static final int GNSS_ACCURACY_BAD = 3;
    public static final int GNSS_ACCURACY_GOOD = 1;
    public static final int GNSS_ACCURACY_MID = 2;
    public static final int GNSS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_ACCURACY_BAD = 3;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_MID = 2;
    public static final int GPS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_RECTIFY_INDOOR = 1;
    public static final int GPS_RECTIFY_NONE = 0;
    public static final int GPS_RECTIFY_OUTDOOR = 2;
    public static final int INDOOR_LOCATION_NEARBY_SURPPORT_TRUE = 2;
    public static final int INDOOR_LOCATION_SOURCE_BLUETOOTH = 4;
    public static final int INDOOR_LOCATION_SOURCE_MAGNETIC = 2;
    public static final int INDOOR_LOCATION_SOURCE_SMALLCELLSTATION = 8;
    public static final int INDOOR_LOCATION_SOURCE_UNKNOWN = 0;
    public static final int INDOOR_LOCATION_SOURCE_WIFI = 1;
    public static final int INDOOR_LOCATION_SURPPORT_FALSE = 0;
    public static final int INDOOR_LOCATION_SURPPORT_TRUE = 1;
    public static final int INDOOR_NETWORK_STATE_HIGH = 2;
    public static final int INDOOR_NETWORK_STATE_LOW = 0;
    public static final int INDOOR_NETWORK_STATE_MIDDLE = 1;
    public static final int LOCATION_WHERE_IN_CN = 1;
    public static final int LOCATION_WHERE_OUT_CN = 0;
    public static final int LOCATION_WHERE_UNKNOW = 2;
    public static final int MOCK_GNSS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GNSS_PROBABILITY_LOW = 1;
    public static final int MOCK_GNSS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GNSS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GNSS_PROBABILITY_ZERO = 0;
    public static final int MOCK_GPS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GPS_PROBABILITY_LOW = 1;
    public static final int MOCK_GPS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GPS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GPS_PROBABILITY_ZERO = 0;
    public static final int OPERATORS_TYPE_MOBILE = 1;
    public static final int OPERATORS_TYPE_TELECOMU = 3;
    public static final int OPERATORS_TYPE_UNICOM = 2;
    public static final int OPERATORS_TYPE_UNKONW = 0;
    public static final int TYPE_BMS_HD_LOCATION = 602;
    public static final int TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL = 69;
    public static final int TYPE_HD_LOCATION = 601;
    public static final int TYPE_LANE_HD_LOCATION = 603;
    public static final int TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL = 71;
    public static final int TYPE_NO_PERMISSION_LOCATION_FAIL = 70;
    public static final int TypeCacheLocation = 65;
    public static final int TypeCoarseLocation = 160;
    public static final int TypeCriteriaException = 62;
    public static final int TypeGnssLocation = 61;
    public static final int TypeGpsLocation = 61;
    public static final int TypeNetWorkException = 63;
    public static final int TypeNetWorkLocation = 161;
    public static final int TypeNone = 0;
    public static final int TypeOffLineLocation = 66;
    public static final int TypeOffLineLocationFail = 67;
    public static final int TypeOffLineLocationNetworkFail = 68;
    public static final int TypeServerCheckFlowError = 506;
    public static final int TypeServerCheckKeyError = 505;
    public static final int TypeServerDecryptError = 162;
    public static final int TypeServerError = 167;
    public static final int USER_INDDOR_TRUE = 1;
    public static final int USER_INDOOR_FALSE = 0;
    public static final int USER_INDOOR_UNKNOW = -1;
    private String A;
    private String B;
    private String C;
    private double D;
    private boolean E;
    private int F;
    private int G;
    private String H;
    private int I;
    private String J;
    private int K;
    private int L;
    private int M;
    private int N;
    private String O;
    private String P;
    private String Q;
    private int R;
    private List<Poi> S;
    private String T;
    private String U;
    private String V;
    private Bundle W;
    private int X;
    private int Y;
    private long Z;
    private int a;
    private String aa;
    private String ab;
    private double ac;
    private double ad;
    private boolean ae;
    private PoiRegion af;
    private float ag;
    private double ah;
    private int ai;
    private int aj;
    private BDLocation ak;
    private Bundle al;
    private String am;
    private long an;
    private String b;
    private double c;
    private double d;
    private boolean e;
    private double f;
    private boolean g;
    private float h;
    private boolean i;
    private float j;
    private String k;
    private float l;
    private int m;
    private float n;
    private boolean o;
    private int p;
    private float q;
    private String r;
    private boolean s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private boolean y;
    private Address z;

    public BDLocation() {
        this.a = 0;
        this.b = null;
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.e = false;
        this.f = Double.MIN_VALUE;
        this.g = false;
        this.h = 0.0f;
        this.i = false;
        this.j = 0.0f;
        this.l = 0.0f;
        this.m = -1;
        this.n = 0.0f;
        this.o = false;
        this.p = -1;
        this.q = -1.0f;
        this.r = null;
        this.s = false;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.z = new Address.Builder().build();
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = false;
        this.F = 0;
        this.G = 1;
        this.H = null;
        this.J = "";
        this.K = -1;
        this.L = 0;
        this.M = 2;
        this.N = 0;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = new Bundle();
        this.X = 0;
        this.Y = 0;
        this.Z = 0L;
        this.aa = null;
        this.ab = null;
        this.ac = Double.MIN_VALUE;
        this.ad = Double.MIN_VALUE;
        this.ae = false;
        this.af = null;
        this.ag = -1.0f;
        this.ah = -1.0d;
        this.ai = 0;
        this.aj = -1;
        this.al = null;
        this.am = null;
        this.an = -1L;
    }

    private void a(Boolean bool) {
        this.y = bool.booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAcc() {
        return this.D;
    }

    public String getAdCode() {
        return this.z.adcode;
    }

    public String getAddrStr() {
        return this.z.address;
    }

    public Address getAddress() {
        return this.z;
    }

    public double getAltitude() {
        return this.f;
    }

    public String getBuildingID() {
        return this.B;
    }

    public String getBuildingName() {
        return this.C;
    }

    public String getCity() {
        return this.z.city;
    }

    public String getCityCode() {
        return this.z.cityCode;
    }

    public String getCoorType() {
        return this.r;
    }

    public String getCountry() {
        return this.z.country;
    }

    public String getCountryCode() {
        return this.z.countryCode;
    }

    public long getDelayTime() {
        return this.Z;
    }

    @Deprecated
    public float getDerect() {
        return this.q;
    }

    public float getDirection() {
        return this.q;
    }

    public double getDisToRealLocation() {
        return this.ah;
    }

    public String getDistrict() {
        return this.z.district;
    }

    public Bundle getExtraInfo() {
        return this.al;
    }

    public Location getExtraLocation(String str) {
        Bundle bundle = this.W;
        if (bundle == null) {
            return null;
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (parcelable instanceof Location) {
            return (Location) parcelable;
        }
        return null;
    }

    public String getFloor() {
        return this.A;
    }

    public double[] getFusionLocInfo(String str) {
        return this.W.getDoubleArray(str);
    }

    public int getGnssAccuracyStatus() {
        return this.X;
    }

    public float getGnssBiasProb() {
        return this.ag;
    }

    public int getGnssCheckStatus() {
        return this.Y;
    }

    public String getGnssProvider() {
        return this.am;
    }

    @Deprecated
    public int getGpsAccuracyStatus() {
        return this.X;
    }

    @Deprecated
    public float getGpsBiasProb() {
        return this.ag;
    }

    @Deprecated
    public int getGpsCheckStatus() {
        return this.Y;
    }

    public int getInOutStatus() {
        return this.R;
    }

    public int getIndoorLocationSource() {
        return this.N;
    }

    public int getIndoorLocationSurpport() {
        return this.L;
    }

    public String getIndoorLocationSurpportBuidlingID() {
        return this.P;
    }

    public String getIndoorLocationSurpportBuidlingName() {
        return this.O;
    }

    public int getIndoorNetworkState() {
        return this.M;
    }

    public String getIndoorSurpportPolygon() {
        return this.Q;
    }

    public double getLatitude() {
        return this.c;
    }

    public int getLocType() {
        return this.a;
    }

    public String getLocTypeDescription() {
        return this.T;
    }

    public String getLocationDescribe() {
        return this.v;
    }

    public String getLocationID() {
        return this.U;
    }

    public int getLocationWhere() {
        return this.G;
    }

    public double getLongitude() {
        return this.d;
    }

    public int getMockGnssProbability() {
        return this.aj;
    }

    public int getMockGnssStrategy() {
        return this.ai;
    }

    @Deprecated
    public int getMockGpsProbability() {
        return this.aj;
    }

    @Deprecated
    public int getMockGpsStrategy() {
        return this.ai;
    }

    public String getNetworkLocationType() {
        return this.H;
    }

    public double getNrlLat() {
        return this.ac;
    }

    public double getNrlLon() {
        return this.ad;
    }

    public String getNrlResult() {
        return this.aa;
    }

    @Deprecated
    public int getOperators() {
        return this.I;
    }

    public List<Poi> getPoiList() {
        return this.S;
    }

    public PoiRegion getPoiRegion() {
        return this.af;
    }

    public String getProvince() {
        return this.z.province;
    }

    public float getRadius() {
        return this.j;
    }

    public BDLocation getReallLocation() {
        if (getMockGpsStrategy() > 0) {
            return this.ak;
        }
        return null;
    }

    public String getRetFields(String str) {
        return this.W.getString(str);
    }

    public String getRoadLocString() {
        return this.V;
    }

    public int getSatelliteNumber() {
        this.o = true;
        return this.p;
    }

    @Deprecated
    public String getSemaAptag() {
        return this.v;
    }

    public String getSemanticParams() {
        return this.u;
    }

    public float getSpeed() {
        return this.h;
    }

    public String getStreet() {
        return this.z.street;
    }

    public String getStreetNumber() {
        return this.z.streetNumber;
    }

    public String getTime() {
        return this.b;
    }

    public long getTimeStamp() {
        return this.an;
    }

    public String getTown() {
        return this.z.town;
    }

    public String getTownCode() {
        return this.z.townCode;
    }

    public String getTraffic() {
        return this.k;
    }

    public float getTrafficConfidence() {
        return this.l;
    }

    public float getTrafficSkipProb() {
        return this.n;
    }

    public int getUserIndoorState() {
        return this.K;
    }

    public String getVdrJsonString() {
        Bundle bundle = this.W;
        if (bundle == null || !bundle.containsKey("vdr")) {
            return null;
        }
        return this.W.getString("vdr");
    }

    public String getViaductResult() {
        return this.ab;
    }

    public boolean hasAddr() {
        return this.s;
    }

    public boolean hasAltitude() {
        return this.e;
    }

    public boolean hasRadius() {
        return this.i;
    }

    public boolean hasSateNumber() {
        return this.o;
    }

    public boolean hasSpeed() {
        return this.g;
    }

    public boolean isCellChangeFlag() {
        return this.y;
    }

    public boolean isInIndoorPark() {
        return this.ae;
    }

    public boolean isIndoorLocMode() {
        return this.E;
    }

    public boolean isNrlAvailable() {
        return (this.ad == Double.MIN_VALUE || this.ac == Double.MIN_VALUE) ? false : true;
    }

    public int isParkAvailable() {
        return this.F;
    }

    public int isTrafficStation() {
        return this.m;
    }

    public void setAcc(double d) {
        this.D = d;
    }

    public void setAddr(Address address) {
        if (address != null) {
            this.z = address;
            this.s = true;
        }
    }

    public void setAddrStr(String str) {
        this.t = str;
        this.s = str != null;
    }

    public void setAltitude(double d) {
        if (d < 9999.0d) {
            this.f = d;
            this.e = true;
        }
    }

    public void setBuildingID(String str) {
        this.B = str;
    }

    public void setBuildingName(String str) {
        this.C = str;
    }

    public void setCoorType(String str) {
        this.r = str;
    }

    public void setDelayTime(long j) {
        this.Z = j;
    }

    public void setDirection(float f) {
        this.q = f;
    }

    public void setDisToRealLocation(double d) {
        this.ah = d;
    }

    public void setExtraLocation(String str, Location location) {
        if (this.W == null) {
            this.W = new Bundle();
        }
        this.W.putParcelable(str, location);
    }

    public void setExtrainfo(Bundle bundle) {
        this.al = bundle == null ? null : new Bundle(bundle);
    }

    public void setFloor(String str) {
        this.A = str;
    }

    public void setFusionLocInfo(String str, double[] dArr) {
        if (this.W == null) {
            this.W = new Bundle();
        }
        this.W.putDoubleArray(str, dArr);
    }

    public void setGnssAccuracyStatus(int i) {
        this.X = i;
    }

    public void setGnssBiasProb(float f) {
        this.ag = f;
    }

    public void setGnssCheckStatus(int i) {
        this.Y = i;
    }

    public void setGnssProvider(String str) {
        this.am = str;
    }

    @Deprecated
    public void setGpsAccuracyStatus(int i) {
        this.X = i;
    }

    @Deprecated
    public void setGpsBiasProb(float f) {
        this.ag = f;
    }

    @Deprecated
    public void setGpsCheckStatus(int i) {
        this.Y = i;
    }

    public void setInOutStatus(int i) {
        this.R = i;
    }

    public void setIndoorLocMode(boolean z) {
        this.E = z;
    }

    public void setIndoorLocationSource(int i) {
        this.N = i;
    }

    public void setIndoorLocationSurpport(int i) {
        this.L = i;
    }

    public void setIndoorNetworkState(int i) {
        this.M = i;
    }

    public void setIndoorSurpportPolygon(String str) {
        this.Q = str;
    }

    public void setIsInIndoorPark(boolean z) {
        this.ae = z;
    }

    public void setIsTrafficStation(int i) {
        this.m = i;
    }

    public void setLatitude(double d) {
        this.c = d;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setLocType(int r2) {
        /*
            r1 = this;
            r1.a = r2
            r0 = 66
            if (r2 == r0) goto L4e
            r0 = 67
            if (r2 == r0) goto L4b
            r0 = 167(0xa7, float:2.34E-43)
            if (r2 == r0) goto L48
            r0 = 505(0x1f9, float:7.08E-43)
            if (r2 == r0) goto L45
            switch(r2) {
                case 61: goto L36;
                case 62: goto L33;
                case 63: goto L4b;
                default: goto L15;
            }
        L15:
            switch(r2) {
                case 69: goto L30;
                case 70: goto L2d;
                case 71: goto L2a;
                default: goto L18;
            }
        L18:
            switch(r2) {
                case 160: goto L27;
                case 161: goto L24;
                case 162: goto L21;
                default: goto L1b;
            }
        L1b:
            java.lang.String r2 = "UnKnown!"
        L1d:
            r1.setLocTypeDescription(r2)
            goto L51
        L21:
            java.lang.String r2 = "NetWork location failed because baidu location service can not decrypt the request query, please check the so file !"
            goto L1d
        L24:
            java.lang.String r2 = "NetWork location successful!"
            goto L1d
        L27:
            java.lang.String r2 = "Coarse location successful"
            goto L1d
        L2a:
            java.lang.String r2 = "Location failed because the location service switch is not on and the location permission is not enabled"
            goto L1d
        L2d:
            java.lang.String r2 = "Location failed because the location permission is not enabled"
            goto L1d
        L30:
            java.lang.String r2 = "Location failed because the location service switch is not on"
            goto L1d
        L33:
            java.lang.String r2 = "Location failed beacuse we can not get any loc information!"
            goto L1d
        L36:
            java.lang.String r2 = "GPS location successful!"
            r1.setLocTypeDescription(r2)
            r2 = 0
            r1.setUserIndoorState(r2)
            java.lang.String r2 = "system"
            r1.setGnssProvider(r2)
            goto L51
        L45:
            java.lang.String r2 = "NetWork location failed because baidu location service check the key is unlegal, please check the key in AndroidManifest.xml !"
            goto L1d
        L48:
            java.lang.String r2 = "NetWork location failed because baidu location service can not caculate the location!"
            goto L1d
        L4b:
            java.lang.String r2 = "Offline location failed, please check the net (wifi/cell)!"
            goto L1d
        L4e:
            java.lang.String r2 = "Offline location successful!"
            goto L1d
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.BDLocation.setLocType(int):void");
    }

    public void setLocTypeDescription(String str) {
        this.T = str;
    }

    public void setLocationDescribe(String str) {
        this.v = str;
    }

    public void setLocationID(String str) {
        this.U = str;
    }

    public void setLocationWhere(int i) {
        this.G = i;
    }

    public void setLongitude(double d) {
        this.d = d;
    }

    public void setMockGnssProbability(int i) {
        this.aj = i;
    }

    public void setMockGnssStrategy(int i) {
        this.ai = i;
    }

    @Deprecated
    public void setMockGpsProbability(int i) {
        this.aj = i;
    }

    @Deprecated
    public void setMockGpsStrategy(int i) {
        this.ai = i;
    }

    public void setNetworkLocationType(String str) {
        this.H = str;
    }

    public void setNrlData(String str) {
        this.aa = str;
    }

    public void setOperators(int i) {
        this.I = i;
    }

    public void setParkAvailable(int i) {
        this.F = i;
    }

    public void setPoiList(List<Poi> list) {
        this.S = list;
    }

    public void setPoiRegion(PoiRegion poiRegion) {
        this.af = poiRegion;
    }

    public void setRadius(float f) {
        this.j = f;
        this.i = true;
    }

    public void setReallLocation(BDLocation bDLocation) {
        if (getMockGpsStrategy() > 0) {
            this.ak = bDLocation;
        }
    }

    public void setRetFields(String str, String str2) {
        if (this.W == null) {
            this.W = new Bundle();
        }
        this.W.putString(str, str2);
    }

    public void setRoadLocString(float f, float f2, String str, String str2) {
        String str3;
        String str4 = ((double) f) > 0.001d ? String.format("%.2f", Float.valueOf(f)) : "";
        String str5 = ((double) f2) > 0.001d ? String.format("%.2f", Float.valueOf(f2)) : "";
        String str6 = this.aa;
        if (str6 != null) {
            Locale locale = Locale.US;
            str3 = String.format(locale, "%s|%s,%s", str6, str4, str5);
            String str7 = this.ab;
            if (str7 != null) {
                str3 = String.format(locale, "%s|%s", str3, str7);
            }
        } else {
            str3 = null;
        }
        if (str == null) {
            str = str3;
        } else if (str3 != null) {
            str = String.format(Locale.US, "%s|%s", str3, str);
        }
        if (str2 == null) {
            str2 = str;
        } else if (str != null) {
            str2 = String.format(Locale.US, "%s|%s", str, str2);
        }
        this.V = str2;
    }

    public void setSatelliteNumber(int i) {
        this.p = i;
    }

    public void setSemanticParams(String str) {
        this.u = str;
    }

    public void setSpeed(float f) {
        this.h = f;
        this.g = true;
    }

    public void setTime(String str) {
        this.b = str;
        setLocationID(s.a(str));
    }

    public void setTimeStamp(long j) {
        this.an = j;
    }

    public void setTraffic(String str) {
        this.k = str;
    }

    public void setTrafficConfidence(float f) {
        this.l = f;
    }

    public void setTrafficSkipProb(float f) {
        this.n = f;
    }

    public void setUserIndoorState(int i) {
        this.K = i;
    }

    public void setVdrJsonValue(String str) {
        try {
            if (this.W == null) {
                this.W = new Bundle();
            }
            this.W.putString("vdr", str);
        } catch (Exception unused) {
        }
    }

    public void setViaductData(String str) {
        this.ab = str;
    }

    public String toString() {
        return "&loctype=" + getLocType() + "&lat=" + getLatitude() + "&lon=" + getLongitude() + "&radius=" + getRadius() + "&biasprob=" + getGpsBiasProb() + "&altitude=" + getAltitude() + "&speed=" + getSpeed() + "&time=" + getTimeStamp() + "&extrainfo=" + getExtraInfo();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.an);
        parcel.writeDouble(this.c);
        parcel.writeDouble(this.d);
        parcel.writeDouble(this.f);
        parcel.writeFloat(this.h);
        parcel.writeFloat(this.j);
        parcel.writeString(this.k);
        parcel.writeFloat(this.l);
        parcel.writeInt(this.m);
        parcel.writeFloat(this.n);
        parcel.writeInt(this.p);
        parcel.writeFloat(this.q);
        parcel.writeString(this.A);
        parcel.writeInt(this.F);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeDouble(this.D);
        parcel.writeString(this.H);
        parcel.writeString(this.z.province);
        parcel.writeString(this.z.city);
        parcel.writeString(this.z.district);
        parcel.writeString(this.z.street);
        parcel.writeString(this.z.streetNumber);
        parcel.writeString(this.z.cityCode);
        parcel.writeString(this.z.address);
        parcel.writeString(this.z.country);
        parcel.writeString(this.z.countryCode);
        parcel.writeString(this.z.adcode);
        parcel.writeString(this.z.town);
        parcel.writeString(this.z.townCode);
        parcel.writeInt(this.I);
        parcel.writeString(this.J);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x);
        parcel.writeInt(this.G);
        parcel.writeString(this.T);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeInt(this.N);
        parcel.writeString(this.O);
        parcel.writeString(this.P);
        parcel.writeString(this.Q);
        parcel.writeInt(this.R);
        parcel.writeInt(this.X);
        parcel.writeString(this.U);
        parcel.writeInt(this.Y);
        parcel.writeString(this.V);
        parcel.writeString(this.aa);
        parcel.writeString(this.ab);
        parcel.writeLong(this.Z);
        parcel.writeDouble(this.ac);
        parcel.writeDouble(this.ad);
        parcel.writeFloat(this.ag);
        parcel.writeDouble(this.ah);
        parcel.writeInt(this.ai);
        parcel.writeInt(this.aj);
        parcel.writeString(this.r);
        parcel.writeString(this.am);
        parcel.writeString(this.u);
        parcel.writeParcelable(this.ak, i);
        parcel.writeBooleanArray(new boolean[]{this.e, this.g, this.i, this.o, this.s, this.y, this.E, this.ae});
        parcel.writeList(this.S);
        parcel.writeBundle(this.W);
        parcel.writeBundle(this.al);
        parcel.writeParcelable(this.af, i);
    }

    private BDLocation(Parcel parcel) {
        this.a = 0;
        this.b = null;
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.e = false;
        this.f = Double.MIN_VALUE;
        this.g = false;
        this.h = 0.0f;
        this.i = false;
        this.j = 0.0f;
        this.l = 0.0f;
        this.m = -1;
        this.n = 0.0f;
        this.o = false;
        this.p = -1;
        this.q = -1.0f;
        this.r = null;
        this.s = false;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.z = new Address.Builder().build();
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = false;
        this.F = 0;
        this.G = 1;
        this.H = null;
        this.J = "";
        this.K = -1;
        this.L = 0;
        this.M = 2;
        this.N = 0;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = new Bundle();
        this.X = 0;
        this.Y = 0;
        this.Z = 0L;
        this.aa = null;
        this.ab = null;
        this.ac = Double.MIN_VALUE;
        this.ad = Double.MIN_VALUE;
        this.ae = false;
        this.af = null;
        this.ag = -1.0f;
        this.ah = -1.0d;
        this.ai = 0;
        this.aj = -1;
        this.al = null;
        this.am = null;
        this.an = -1L;
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.an = parcel.readLong();
        this.c = parcel.readDouble();
        this.d = parcel.readDouble();
        this.f = parcel.readDouble();
        this.h = parcel.readFloat();
        this.j = parcel.readFloat();
        this.k = parcel.readString();
        this.l = parcel.readFloat();
        this.m = parcel.readInt();
        this.n = parcel.readFloat();
        this.p = parcel.readInt();
        this.q = parcel.readFloat();
        this.A = parcel.readString();
        this.F = parcel.readInt();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readDouble();
        this.H = parcel.readString();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        this.z = new Address.Builder().country(string7).countryCode(string8).province(string).city(string2).cityCode(string6).district(string3).street(string4).streetNumber(string5).adcode(string9).town(string10).townCode(parcel.readString()).build();
        boolean[] zArr = new boolean[8];
        this.I = parcel.readInt();
        this.J = parcel.readString();
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.x = parcel.readString();
        this.G = parcel.readInt();
        this.T = parcel.readString();
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readInt();
        this.O = parcel.readString();
        this.P = parcel.readString();
        this.Q = parcel.readString();
        this.R = parcel.readInt();
        this.X = parcel.readInt();
        this.U = parcel.readString();
        this.Y = parcel.readInt();
        this.V = parcel.readString();
        this.aa = parcel.readString();
        this.ab = parcel.readString();
        this.Z = parcel.readLong();
        this.ac = parcel.readDouble();
        this.ad = parcel.readDouble();
        this.ag = parcel.readFloat();
        this.ah = parcel.readDouble();
        this.ai = parcel.readInt();
        this.aj = parcel.readInt();
        this.r = parcel.readString();
        this.am = parcel.readString();
        this.u = parcel.readString();
        try {
            this.ak = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e) {
            this.ak = null;
            e.printStackTrace();
        }
        try {
            parcel.readBooleanArray(zArr);
            this.e = zArr[0];
            this.g = zArr[1];
            this.i = zArr[2];
            this.o = zArr[3];
            this.s = zArr[4];
            this.y = zArr[5];
            this.E = zArr[6];
            this.ae = zArr[7];
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        try {
            parcel.readList(arrayList, Poi.class.getClassLoader());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.S = null;
        } else {
            this.S = arrayList;
        }
        try {
            this.W = parcel.readBundle();
        } catch (Exception e3) {
            e3.printStackTrace();
            this.W = new Bundle();
        }
        try {
            this.al = parcel.readBundle();
        } catch (Exception e4) {
            e4.printStackTrace();
            this.al = new Bundle();
        }
        try {
            this.af = (PoiRegion) parcel.readParcelable(PoiRegion.class.getClassLoader());
        } catch (Exception e5) {
            this.af = null;
            e5.printStackTrace();
        }
    }

    public /* synthetic */ BDLocation(Parcel parcel, b bVar) {
        this(parcel);
    }

    public BDLocation(BDLocation bDLocation) {
        this.a = 0;
        ArrayList arrayList = null;
        this.b = null;
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.e = false;
        this.f = Double.MIN_VALUE;
        this.g = false;
        this.h = 0.0f;
        this.i = false;
        this.j = 0.0f;
        this.l = 0.0f;
        this.m = -1;
        this.n = 0.0f;
        this.o = false;
        this.p = -1;
        this.q = -1.0f;
        this.r = null;
        this.s = false;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.z = new Address.Builder().build();
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = false;
        this.F = 0;
        this.G = 1;
        this.H = null;
        this.J = "";
        this.K = -1;
        this.L = 0;
        this.M = 2;
        this.N = 0;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = new Bundle();
        this.X = 0;
        this.Y = 0;
        this.Z = 0L;
        this.aa = null;
        this.ab = null;
        this.ac = Double.MIN_VALUE;
        this.ad = Double.MIN_VALUE;
        this.ae = false;
        this.af = null;
        this.ag = -1.0f;
        this.ah = -1.0d;
        this.ai = 0;
        this.aj = -1;
        this.al = null;
        this.am = null;
        this.an = -1L;
        this.a = bDLocation.a;
        this.b = bDLocation.b;
        this.an = bDLocation.an;
        this.c = bDLocation.c;
        this.d = bDLocation.d;
        this.e = bDLocation.e;
        this.f = bDLocation.f;
        this.g = bDLocation.g;
        this.h = bDLocation.h;
        this.i = bDLocation.i;
        this.j = bDLocation.j;
        this.k = bDLocation.k;
        this.l = bDLocation.l;
        this.m = bDLocation.m;
        this.n = bDLocation.n;
        this.o = bDLocation.o;
        this.p = bDLocation.p;
        this.q = bDLocation.q;
        this.r = bDLocation.r;
        this.s = bDLocation.s;
        this.t = bDLocation.t;
        this.y = bDLocation.y;
        this.z = new Address.Builder().country(bDLocation.z.country).countryCode(bDLocation.z.countryCode).province(bDLocation.z.province).city(bDLocation.z.city).cityCode(bDLocation.z.cityCode).district(bDLocation.z.district).street(bDLocation.z.street).streetNumber(bDLocation.z.streetNumber).adcode(bDLocation.z.adcode).town(bDLocation.z.town).townCode(bDLocation.z.townCode).build();
        this.A = bDLocation.A;
        this.B = bDLocation.B;
        this.C = bDLocation.C;
        this.D = bDLocation.D;
        this.G = bDLocation.G;
        this.F = bDLocation.F;
        this.E = bDLocation.E;
        this.H = bDLocation.H;
        this.I = bDLocation.I;
        this.J = bDLocation.J;
        this.v = bDLocation.v;
        this.w = bDLocation.w;
        this.x = bDLocation.x;
        this.K = bDLocation.K;
        this.L = bDLocation.L;
        this.M = bDLocation.L;
        this.N = bDLocation.N;
        this.O = bDLocation.O;
        this.P = bDLocation.P;
        this.Q = bDLocation.Q;
        this.R = bDLocation.R;
        this.X = bDLocation.X;
        this.V = bDLocation.V;
        this.aa = bDLocation.aa;
        this.ab = bDLocation.ab;
        this.ac = bDLocation.ac;
        this.ad = bDLocation.ad;
        this.Z = bDLocation.Z;
        this.ah = bDLocation.ah;
        this.ai = bDLocation.ai;
        this.aj = bDLocation.aj;
        this.ak = bDLocation.ak;
        this.U = bDLocation.U;
        if (bDLocation.S != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < bDLocation.S.size(); i++) {
                Poi poi = bDLocation.S.get(i);
                arrayList.add(new Poi(poi.getId(), poi.getName(), poi.getRank(), poi.getTags(), poi.getAddr()));
            }
        }
        this.S = arrayList;
        this.T = bDLocation.T;
        this.W = bDLocation.W;
        this.Y = bDLocation.Y;
        this.ae = bDLocation.ae;
        this.af = bDLocation.af;
        this.ag = bDLocation.ag;
        this.al = bDLocation.al;
        this.am = bDLocation.am;
        this.u = bDLocation.u;
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x0504 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x055d A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0576 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0595 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05ae A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05c7 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05e0 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x05f0 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06f3 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06fd A[Catch: Error -> 0x0148, Exception -> 0x014c, TRY_LEAVE, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0707 A[Catch: Error -> 0x0148, Exception -> 0x0717, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:20:0x0157, B:21:0x015e, B:23:0x0164, B:24:0x0170, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:105:0x0338, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:273:0x061b, B:275:0x0629, B:277:0x0639, B:282:0x0645, B:283:0x0648, B:285:0x0650, B:286:0x0661, B:288:0x0669, B:289:0x0671, B:291:0x0679, B:292:0x0681, B:294:0x0689, B:295:0x0692, B:297:0x069a, B:299:0x06aa, B:301:0x06b4, B:303:0x06b8, B:305:0x06c6, B:307:0x06ce, B:309:0x06da, B:310:0x06de, B:311:0x06e3, B:314:0x06eb, B:316:0x06f3, B:318:0x0701, B:320:0x0707, B:321:0x0713, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:154:0x0445, B:156:0x0450, B:168:0x0468, B:174:0x0474, B:182:0x0480, B:190:0x048c, B:198:0x049b, B:206:0x04ab, B:214:0x04bb, B:222:0x04cd, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:387:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0713 A[Catch: Error -> 0x0148, Exception -> 0x0717, TRY_LEAVE, TryCatch #4 {Error -> 0x0148, blocks: (B:7:0x00b3, B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:20:0x0157, B:21:0x015e, B:23:0x0164, B:24:0x0170, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:105:0x0338, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:273:0x061b, B:275:0x0629, B:277:0x0639, B:282:0x0645, B:283:0x0648, B:285:0x0650, B:286:0x0661, B:288:0x0669, B:289:0x0671, B:291:0x0679, B:292:0x0681, B:294:0x0689, B:295:0x0692, B:297:0x069a, B:299:0x06aa, B:301:0x06b4, B:303:0x06b8, B:305:0x06c6, B:307:0x06ce, B:309:0x06da, B:310:0x06de, B:311:0x06e3, B:314:0x06eb, B:316:0x06f3, B:318:0x0701, B:320:0x0707, B:321:0x0713, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:154:0x0445, B:156:0x0450, B:168:0x0468, B:174:0x0474, B:182:0x0480, B:190:0x048c, B:198:0x049b, B:206:0x04ab, B:214:0x04bb, B:222:0x04cd, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:387:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x071b A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0721 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x072e A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x073e A[Catch: Error -> 0x0148, Exception -> 0x014c, TRY_LEAVE, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x076f A[Catch: all -> 0x0772, TRY_LEAVE, TryCatch #13 {all -> 0x0772, blocks: (B:334:0x0748, B:336:0x074e, B:338:0x0754, B:340:0x0758, B:342:0x076f), top: B:402:0x0748 }] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x07b8 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x077f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x061b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:423:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x022c A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0293 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a9 A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x031f A[Catch: Error -> 0x0148, Exception -> 0x014c, TryCatch #3 {Exception -> 0x014c, blocks: (B:8:0x00b5, B:11:0x00ea, B:13:0x0140, B:18:0x0151, B:25:0x0174, B:27:0x0178, B:28:0x017d, B:31:0x0186, B:33:0x01b5, B:34:0x01bc, B:36:0x01c4, B:37:0x01d1, B:39:0x01d9, B:40:0x01e2, B:42:0x01ea, B:43:0x01f7, B:46:0x0201, B:48:0x020f, B:50:0x021b, B:52:0x0220, B:53:0x0224, B:55:0x022c, B:56:0x023e, B:58:0x0244, B:60:0x0262, B:62:0x026d, B:64:0x0273, B:66:0x027c, B:67:0x0289, B:68:0x028b, B:70:0x0293, B:72:0x029f, B:73:0x02a1, B:75:0x02a9, B:77:0x02b7, B:79:0x02c2, B:81:0x02ca, B:83:0x02d5, B:85:0x02dd, B:87:0x02e8, B:89:0x02f0, B:91:0x02fb, B:93:0x0303, B:95:0x030e, B:96:0x0317, B:98:0x031f, B:100:0x032b, B:102:0x0330, B:109:0x0342, B:111:0x034a, B:113:0x0352, B:115:0x035a, B:117:0x0362, B:119:0x036a, B:121:0x0372, B:123:0x037a, B:125:0x0386, B:127:0x038e, B:129:0x0399, B:131:0x03a1, B:133:0x03ac, B:135:0x03b4, B:137:0x03bf, B:139:0x03c7, B:141:0x03d2, B:143:0x03da, B:145:0x03e5, B:147:0x03ed, B:149:0x03f8, B:151:0x0400, B:231:0x0504, B:234:0x0555, B:236:0x055d, B:238:0x056b, B:239:0x056e, B:241:0x0576, B:243:0x0582, B:244:0x058d, B:246:0x0595, B:248:0x05a3, B:249:0x05a6, B:251:0x05ae, B:253:0x05bc, B:254:0x05bf, B:256:0x05c7, B:258:0x05d5, B:259:0x05d8, B:261:0x05e0, B:262:0x05e8, B:264:0x05f0, B:266:0x05fc, B:267:0x0600, B:270:0x0609, B:271:0x0613, B:314:0x06eb, B:316:0x06f3, B:322:0x0717, B:324:0x071b, B:326:0x0726, B:328:0x072e, B:329:0x0736, B:331:0x073e, B:346:0x0774, B:347:0x0777, B:357:0x07b0, B:359:0x07b8, B:356:0x07ac, B:325:0x0721, B:317:0x06fd, B:313:0x06e8, B:229:0x04ed, B:233:0x0544, B:367:0x07d2, B:368:0x07d7), top: B:386:0x00b5 }] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BDLocation(java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 2086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.BDLocation.<init>(java.lang.String):void");
    }
}
