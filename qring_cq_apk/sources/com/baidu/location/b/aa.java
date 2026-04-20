package com.baidu.location.b;

import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.b.v;
import com.baidu.location.e.i;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class aa extends v {
    public static String h = "0";
    public static boolean j = false;
    private static aa k;
    private long B;
    private double F;
    private double G;
    public v.c g;
    private boolean l = true;
    private String m = null;
    private BDLocation n = null;
    private BDLocation o = null;
    private Location p = null;
    private com.baidu.location.f.p q = null;
    private com.baidu.location.f.a r = null;
    private HashSet<String> s = null;
    private com.baidu.location.f.p t = null;
    private com.baidu.location.f.a u = null;
    private boolean v = true;
    private volatile boolean w = false;
    private boolean x = false;
    private long y = 0;
    private long z = 0;
    private Address A = null;
    private String C = null;
    private List<Poi> D = null;
    private PoiRegion E = null;
    private boolean H = false;
    private long I = 0;
    private long J = 0;
    private a K = null;
    private boolean L = false;
    private boolean M = false;
    private boolean N = true;
    public final Handler i = new v.b();
    private boolean O = false;
    private boolean P = false;
    private b Q = null;
    private boolean R = false;
    private int S = 0;
    private long T = 0;
    private boolean U = false;
    private String V = null;
    private boolean W = false;
    private boolean X = false;
    private boolean Y = false;
    private long Z = 0;
    private Address aa = null;
    private boolean ab = true;

    public class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (aa.this.L) {
                aa.this.L = false;
                if (aa.this.M || com.baidu.location.f.e.a().k()) {
                    return;
                }
                aa.this.a(false, false);
            }
        }

        public /* synthetic */ a(aa aaVar, ab abVar) {
            this();
        }
    }

    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (aa.this.R) {
                aa.this.R = false;
            }
            if (aa.this.x) {
                aa.this.x = false;
                aa.this.h(null);
            }
        }

        public /* synthetic */ b(aa aaVar, ab abVar) {
            this();
        }
    }

    private aa() {
        this.g = null;
        this.g = new v.c();
        this.e = new v.a();
    }

    public static synchronized aa c() {
        try {
            if (k == null) {
                k = new aa();
            }
        } catch (Throwable th) {
            throw th;
        }
        return k;
    }

    private void m() {
        try {
            String str = null;
            String strA = af.a().a("FirstLocAddr", (String) null);
            if (strA != null) {
                String[] strArrSplit = new String(Base64.decode(strA.getBytes(), 0)).split("_");
                if (strArrSplit.length == 2) {
                    this.Z = Long.parseLong(strArrSplit[0]);
                    str = strArrSplit[1];
                }
                if (str != null) {
                    String[] strArrSplit2 = str.split(";");
                    if (strArrSplit2.length == 11) {
                        this.aa = new Address.Builder().country(strArrSplit2[0]).countryCode(strArrSplit2[1]).province(strArrSplit2[2]).city(strArrSplit2[3]).cityCode(strArrSplit2[4]).district(strArrSplit2[5]).street(strArrSplit2[6]).streetNumber(strArrSplit2[7]).adcode(strArrSplit2[8]).town(strArrSplit2[9]).townCode(strArrSplit2[10]).build();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean n() {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.aa.n():boolean");
    }

    private String[] o() {
        boolean z;
        String[] strArr = {"", "Location failed beacuse we can not get any loc information!"};
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("&apl=");
        int iB = com.baidu.location.h.s.b(com.baidu.location.f.getServiceContext());
        if (iB == 1) {
            strArr[1] = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        }
        stringBuffer.append(iB);
        String strE = com.baidu.location.h.s.e(com.baidu.location.f.getServiceContext());
        if (strE.contains("per=0|0|")) {
            strArr[1] = "Location failed beacuse we can not get any loc information without any location permission!";
        }
        stringBuffer.append(strE);
        stringBuffer.append("&loc=");
        int iC = com.baidu.location.h.s.c(com.baidu.location.f.getServiceContext());
        if (iC == 0) {
            strArr[1] = "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!";
            z = true;
        } else {
            z = false;
        }
        stringBuffer.append(iC);
        stringBuffer.append("&lmd=");
        int iC2 = com.baidu.location.h.s.c(com.baidu.location.f.getServiceContext());
        if (iC2 >= 0) {
            stringBuffer.append(iC2);
        }
        String strH = com.baidu.location.f.h.a().h();
        String strP = com.baidu.location.f.h.a().p();
        stringBuffer.append(strP);
        stringBuffer.append(strH);
        stringBuffer.append(com.baidu.location.h.s.f(com.baidu.location.f.getServiceContext()));
        if (iB == 1) {
            j.a().a(62, 7, "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!");
        } else if (strE.contains("per=0|0|")) {
            j.a().a(62, 4, "Location failed beacuse we can not get any loc information without any location permission!");
        } else if (z) {
            j.a().a(62, 5, "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!");
        } else if (strH != null && strP != null && strH.equals("&sim=1") && !strP.equals("&wifio=1")) {
            j.a().a(62, 6, "Location failed beacuse we can not get any loc information , you can insert a sim card or open wifi and try again!");
        } else if (!com.baidu.location.h.s.i(com.baidu.location.f.getServiceContext())) {
            j.a().a(62, 9, "Location failed beacuse we can not get any loc information!");
        }
        strArr[0] = stringBuffer.toString();
        return strArr;
    }

    private void p() {
        this.w = false;
        this.M = false;
        this.N = false;
        this.H = false;
        q();
        if (this.ab) {
            this.ab = false;
        }
    }

    private void q() {
        if (this.n == null || !com.baidu.location.f.h.a().m()) {
            return;
        }
        ap.a().d();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.baidu.location.Address a(com.baidu.location.BDLocation r12) {
        /*
            r11 = this;
            java.lang.String r0 = com.baidu.location.h.s.e
            java.lang.String r1 = "all"
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 != 0) goto L13
            boolean r0 = com.baidu.location.h.s.g
            if (r0 != 0) goto L13
            boolean r0 = com.baidu.location.h.s.i
            if (r0 == 0) goto L35
        L13:
            r0 = 2
            float[] r0 = new float[r0]
            double r2 = r11.G
            double r4 = r11.F
            double r6 = r12.getLatitude()
            double r8 = r12.getLongitude()
            r10 = r0
            android.location.Location.distanceBetween(r2, r4, r6, r8, r10)
            r12 = 0
            r12 = r0[r12]
            double r2 = (double) r12
            r4 = 4636737291354636288(0x4059000000000000, double:100.0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L36
            com.baidu.location.Address r12 = r11.A
            if (r12 == 0) goto L35
            return r12
        L35:
            return r1
        L36:
            com.baidu.location.Address r0 = r11.A
            if (r0 != 0) goto L4a
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r11.Z
            long r2 = r2 - r4
            r4 = 3000(0xbb8, double:1.482E-320)
            int r12 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r12 >= 0) goto La6
            com.baidu.location.Address r12 = r11.aa
            goto La7
        L4a:
            double r2 = (double) r12
            r4 = 4652007308841189376(0x408f400000000000, double:1000.0)
            int r12 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r12 >= 0) goto La6
            com.baidu.location.Address$Builder r12 = new com.baidu.location.Address$Builder
            r12.<init>()
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.country
            com.baidu.location.Address$Builder r12 = r12.country(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.countryCode
            com.baidu.location.Address$Builder r12 = r12.countryCode(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.province
            com.baidu.location.Address$Builder r12 = r12.province(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.city
            com.baidu.location.Address$Builder r12 = r12.city(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.cityCode
            com.baidu.location.Address$Builder r12 = r12.cityCode(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.district
            com.baidu.location.Address$Builder r12 = r12.district(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.adcode
            com.baidu.location.Address$Builder r12 = r12.adcode(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.town
            com.baidu.location.Address$Builder r12 = r12.town(r0)
            com.baidu.location.Address r0 = r11.A
            java.lang.String r0 = r0.townCode
            com.baidu.location.Address$Builder r12 = r12.townCode(r0)
            com.baidu.location.Address r12 = r12.build()
            goto La7
        La6:
            r12 = r1
        La7:
            r11.C = r1
            r11.D = r1
            r11.E = r1
            r0 = 1
            r11.H = r0
            android.os.Handler r0 = r11.i
            com.baidu.location.b.ab r1 = new com.baidu.location.b.ab
            r1.<init>(r11)
            r0.post(r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.aa.a(com.baidu.location.BDLocation):com.baidu.location.Address");
    }

    public void b(Message message) {
        if (this.O) {
            c(message);
        }
    }

    public void d() {
        this.v = true;
        this.w = false;
        this.O = true;
        m();
    }

    public void e() {
        this.w = false;
        this.x = false;
        this.M = false;
        this.N = true;
        l();
        this.O = false;
    }

    public String f() {
        return this.C;
    }

    public List<Poi> g() {
        return this.D;
    }

    public PoiRegion h() {
        return this.E;
    }

    public boolean i() {
        return this.l;
    }

    public void j() {
        if (!this.x) {
            com.baidu.location.c.b.a().d();
        } else {
            h(null);
            this.x = false;
        }
    }

    public boolean k() {
        return this.Y;
    }

    public void l() {
        this.n = null;
    }

    private void c(Message message) {
        if (com.baidu.location.h.s.ax && !com.baidu.location.h.s.d(com.baidu.location.f.getServiceContext())) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(62);
            c.a().a(bDLocation);
            return;
        }
        if (com.baidu.location.h.s.b()) {
            Log.d("baidu_location_service", "isInforbiddenTime on request location ...");
        }
        if (message.getData().getBoolean("isWaitingLocTag", false)) {
            j = true;
        }
        if (com.baidu.location.indoor.n.a().f()) {
            return;
        }
        com.baidu.location.f.c.a().a(com.baidu.location.f.getServiceContext());
        int iD = c.a().d(message);
        if (iD == 1) {
            d(message);
            return;
        }
        if (iD == 2) {
            if (com.baidu.location.f.e.a().k()) {
                e(message);
            }
        } else {
            if (iD != 3 && iD != 4) {
                throw new IllegalArgumentException(String.format("this type %d is illegal", Integer.valueOf(iD)));
            }
            g(message);
        }
    }

    private void d(Message message) {
        if (com.baidu.location.f.e.a().k()) {
            e(message);
            ah.a().c();
        } else {
            g(message);
            ah.a().b();
        }
    }

    private void e(Message message) {
        BDLocation bDLocation = new BDLocation(com.baidu.location.f.e.a().g());
        Location locationH = com.baidu.location.f.e.a().h();
        if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
            bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
        }
        if (locationH != null) {
            bDLocation.setExtrainfo(locationH.getExtras());
        }
        if (com.baidu.location.h.s.e.equals("all") || com.baidu.location.h.s.g || com.baidu.location.h.s.i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.G, this.F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0f) {
                Address address = this.A;
                if (address != null) {
                    bDLocation.setAddr(address);
                }
                String str = this.C;
                if (str != null) {
                    bDLocation.setLocationDescribe(str);
                }
                List<Poi> list = this.D;
                if (list != null) {
                    bDLocation.setPoiList(list);
                }
                PoiRegion poiRegion = this.E;
                if (poiRegion != null) {
                    bDLocation.setPoiRegion(poiRegion);
                }
            } else {
                this.H = true;
                g(null);
            }
        }
        this.n = bDLocation;
        this.o = null;
        d(bDLocation);
    }

    private void f(Message message) {
        b bVar;
        if (!com.baidu.location.f.h.a().k()) {
            h(message);
            return;
        }
        this.x = true;
        if (this.Q == null) {
            this.Q = new b(this, null);
        }
        if (this.R && (bVar = this.Q) != null) {
            this.i.removeCallbacks(bVar);
        }
        this.i.postDelayed(this.Q, 3500L);
        this.R = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Message message) {
        this.S = 0;
        if (!this.v) {
            f(message);
            this.J = SystemClock.uptimeMillis();
            return;
        }
        this.S = 1;
        this.J = SystemClock.uptimeMillis();
        if (com.baidu.location.f.h.a().b(com.baidu.location.h.s.af)) {
            f(message);
        } else {
            h(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(android.os.Message r19) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.aa.h(android.os.Message):void");
    }

    @Override // com.baidu.location.b.v
    public void a() {
        BDLocation bDLocation;
        a aVar = this.K;
        if (aVar != null && this.L) {
            this.L = false;
            this.i.removeCallbacks(aVar);
        }
        if (com.baidu.location.f.e.a().k()) {
            BDLocation bDLocation2 = new BDLocation(com.baidu.location.f.e.a().g());
            Location locationH = com.baidu.location.f.e.a().h();
            if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
                bDLocation2.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationH != null) {
                bDLocation2.setExtrainfo(locationH.getExtras());
            }
            if (com.baidu.location.h.s.e.equals("all") || com.baidu.location.h.s.g || com.baidu.location.h.s.i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.G, this.F, bDLocation2.getLatitude(), bDLocation2.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address = this.A;
                    if (address != null) {
                        bDLocation2.setAddr(address);
                    }
                    String str = this.C;
                    if (str != null) {
                        bDLocation2.setLocationDescribe(str);
                    }
                    List<Poi> list = this.D;
                    if (list != null) {
                        bDLocation2.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.E;
                    if (poiRegion != null) {
                        bDLocation2.setPoiRegion(poiRegion);
                    }
                }
            }
            c.a().a(bDLocation2);
        } else {
            if (this.M) {
                p();
                return;
            }
            if (com.baidu.location.e.i.a().d() && com.baidu.location.e.i.a().e()) {
                bDLocation = com.baidu.location.e.i.a().a(com.baidu.location.f.h.a().f(), com.baidu.location.f.h.a().u(), null, i.b.IS_NOT_MIX_MODE, i.a.NEED_TO_LOG);
                if (bDLocation != null && bDLocation.getLocType() == 66) {
                    c.a().a(bDLocation);
                }
            } else {
                bDLocation = null;
            }
            if (bDLocation == null || bDLocation.getLocType() == 67) {
                if (this.l || this.n == null) {
                    if (com.baidu.location.e.a.a().a) {
                        bDLocation = com.baidu.location.e.a.a().a(false);
                    } else if (bDLocation == null) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(67);
                    }
                    if (bDLocation != null) {
                        c.a().a(bDLocation);
                        if (bDLocation.getLocType() == 67 && !this.P) {
                            j.a().a(67, 3, "Offline location failed, please check the net (wifi/cell)!");
                        }
                        boolean z = (com.baidu.location.h.s.e.equals("all") && bDLocation.getAddrStr() == null) ? false : true;
                        if (com.baidu.location.h.s.g && bDLocation.getLocationDescribe() == null) {
                            z = false;
                        }
                        if (!((com.baidu.location.h.s.i && bDLocation.getPoiList() == null) ? false : z)) {
                            bDLocation.setLocType(67);
                        }
                    }
                } else {
                    c.a().a(this.n);
                }
            }
            this.o = null;
        }
        p();
    }

    public void b(BDLocation bDLocation) {
        j jVarA;
        int i;
        String str;
        String strP;
        BDLocation bDLocation2;
        String str2;
        BDLocation bDLocation3 = new BDLocation(bDLocation);
        if (bDLocation.hasAddr()) {
            Address address = bDLocation.getAddress();
            this.A = address;
            if (address != null && (str2 = address.cityCode) != null) {
                h = str2;
                this.B = System.currentTimeMillis();
            }
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        if (bDLocation.getLocationDescribe() != null) {
            this.C = bDLocation.getLocationDescribe();
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiList() != null) {
            this.D = bDLocation.getPoiList();
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiRegion() != null) {
            this.E = bDLocation.getPoiRegion();
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        boolean z = false;
        if (com.baidu.location.f.e.a().k()) {
            BDLocation bDLocation4 = new BDLocation(com.baidu.location.f.e.a().g());
            Location locationH = com.baidu.location.f.e.a().h();
            if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
                bDLocation4.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationH != null) {
                bDLocation4.setExtrainfo(locationH.getExtras());
            }
            if (com.baidu.location.h.s.e.equals("all") || com.baidu.location.h.s.g || com.baidu.location.h.s.i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.G, this.F, bDLocation4.getLatitude(), bDLocation4.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address2 = this.A;
                    if (address2 != null) {
                        bDLocation4.setAddr(address2);
                    }
                    String str3 = this.C;
                    if (str3 != null) {
                        bDLocation4.setLocationDescribe(str3);
                    }
                    List<Poi> list = this.D;
                    if (list != null) {
                        bDLocation4.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.E;
                    if (poiRegion != null) {
                        bDLocation4.setPoiRegion(poiRegion);
                    }
                }
            }
            d(bDLocation4);
            p();
            return;
        }
        if (this.M) {
            float[] fArr2 = new float[2];
            BDLocation bDLocation5 = this.n;
            if (bDLocation5 != null) {
                Location.distanceBetween(bDLocation5.getLatitude(), this.n.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr2);
            }
            if (fArr2[0] > 10.0f) {
                this.n = bDLocation;
                if (!this.N) {
                    this.N = false;
                    c.a().a(bDLocation);
                }
            } else if (bDLocation.getUserIndoorState() > -1) {
                this.n = bDLocation;
                c.a().a(bDLocation);
            }
            p();
            return;
        }
        if (bDLocation.getLocType() == 167) {
            j.a().a(BDLocation.TypeServerError, 8, "NetWork location failed because baidu location service can not caculate the location!");
        } else if (bDLocation.getLocType() == 161) {
            int iC = com.baidu.location.h.s.c(com.baidu.location.f.getServiceContext());
            if (iC == 0 || iC == 2) {
                j.a().a(BDLocation.TypeNetWorkLocation, 1, "NetWork location successful, open gps will be better!");
            } else if (bDLocation.getRadius() >= 100.0f && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && (strP = com.baidu.location.f.h.a().p()) != null && !strP.equals("&wifio=1")) {
                j.a().a(BDLocation.TypeNetWorkLocation, 2, "NetWork location successful, open wifi will be better!");
            }
        } else {
            int locType = bDLocation.getLocType();
            int i2 = BDLocation.TypeCoarseLocation;
            if (locType == 160) {
                jVarA = j.a();
                i = 10;
                str = "Coarse location successful, open Accurately locate permission will be better!";
            } else if (com.baidu.location.h.s.i(com.baidu.location.f.getServiceContext())) {
                i2 = 62;
                if (bDLocation.getLocType() == 62) {
                    jVarA = j.a();
                    i = 11;
                    str = "Coarse location failed because we can not get any loc result";
                }
            }
            jVarA.a(i2, i, str);
        }
        String strB = null;
        this.o = null;
        if (bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && (bDLocation2 = this.n) != null && bDLocation2.getLocType() == 161 && "wf".equals(this.n.getNetworkLocationType()) && System.currentTimeMillis() - this.z < 30000) {
            this.o = bDLocation;
            z = true;
        }
        c cVarA = c.a();
        if (z) {
            cVarA.a(this.n);
        } else {
            cVarA.a(bDLocation);
            this.z = System.currentTimeMillis();
        }
        if (!com.baidu.location.h.s.a(bDLocation)) {
            this.n = null;
        } else if (!z) {
            this.n = bDLocation;
        }
        int iA = com.baidu.location.h.s.a(v.d, "ssid\":\"", "\"");
        if (iA != Integer.MIN_VALUE && this.q != null) {
            strB = com.baidu.location.f.h.a().b(iA, this.q);
        }
        this.m = strB;
        if (com.baidu.location.e.i.a().d() && bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && a(this.r)) {
            com.baidu.location.e.i.a().a(this.r, null, bDLocation3, i.b.IS_NOT_MIX_MODE, i.a.NO_NEED_TO_LOG);
            this.u = this.r;
        }
        if (com.baidu.location.e.i.a().d() && bDLocation.getLocType() == 161 && "wf".equals(bDLocation.getNetworkLocationType())) {
            com.baidu.location.e.i.a().a(null, this.q, bDLocation3, i.b.IS_NOT_MIX_MODE, i.a.NO_NEED_TO_LOG);
            this.t = this.q;
        }
        if (this.r != null && this.q != null) {
            com.baidu.location.e.a.a().a(v.d, this.r, this.q, bDLocation3);
        }
        if (com.baidu.location.f.h.a().m()) {
            com.baidu.location.e.i.a().i();
            com.baidu.location.e.i.a().m();
        }
        p();
    }

    private void d(BDLocation bDLocation) {
        if (com.baidu.location.h.s.l || bDLocation.getMockGpsStrategy() <= 0) {
            c.a().a(bDLocation);
        } else {
            c.a().c(bDLocation);
        }
    }

    private void e(BDLocation bDLocation) {
        this.Y = bDLocation != null && bDLocation.isInIndoorPark();
    }

    @Override // com.baidu.location.b.v
    public void a(Message message) {
        a aVar = this.K;
        if (aVar != null && this.L) {
            this.L = false;
            this.i.removeCallbacks(aVar);
        }
        BDLocation bDLocation = (BDLocation) message.obj;
        int i = message.arg1;
        if (bDLocation != null && bDLocation.getLocType() == 161) {
            b(bDLocation.getTraffic());
            e(bDLocation);
            if (i == 1) {
                i.a().a(bDLocation, BDLocation.BDLOCATION_COOR_TYPE_GCJ02, null);
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 167 && this.P) {
            bDLocation.setLocType(62);
        }
        if (!this.U && bDLocation != null && bDLocation.getLocType() == 161) {
            String cityCode = bDLocation.getCityCode();
            if (!TextUtils.isEmpty(cityCode)) {
                af.a().b("mapcity", cityCode);
                e.a().a(cityCode);
                this.U = true;
            }
        }
        if (bDLocation != null) {
            t.a().a(bDLocation);
        }
        b(bDLocation);
    }

    public void c(BDLocation bDLocation) {
        this.n = new BDLocation(bDLocation);
    }

    private void b(String str) {
        this.X = str != null && "subway".equals(str.toLowerCase());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r9, boolean r10) {
        /*
            r8 = this;
            com.baidu.location.e.i r0 = com.baidu.location.e.i.a()
            boolean r0 = r0.d()
            r1 = 0
            if (r0 == 0) goto L4f
            com.baidu.location.e.i r0 = com.baidu.location.e.i.a()
            boolean r0 = r0.g()
            if (r0 == 0) goto L4f
            com.baidu.location.e.i r2 = com.baidu.location.e.i.a()
            com.baidu.location.f.h r0 = com.baidu.location.f.h.a()
            com.baidu.location.f.a r3 = r0.f()
            com.baidu.location.f.h r0 = com.baidu.location.f.h.a()
            com.baidu.location.f.p r4 = r0.u()
            com.baidu.location.e.i$b r6 = com.baidu.location.e.i.b.IS_NOT_MIX_MODE
            com.baidu.location.e.i$a r7 = com.baidu.location.e.i.a.NEED_TO_LOG
            r5 = 0
            com.baidu.location.BDLocation r0 = r2.a(r3, r4, r5, r6, r7)
            if (r0 == 0) goto L3c
            int r2 = r0.getLocType()
            r3 = 67
            if (r2 != r3) goto L5b
        L3c:
            if (r9 == 0) goto L5b
            com.baidu.location.e.a r9 = com.baidu.location.e.a.a()
            boolean r9 = r9.a
            if (r9 == 0) goto L5b
        L46:
            com.baidu.location.e.a r9 = com.baidu.location.e.a.a()
            com.baidu.location.BDLocation r0 = r9.a(r1)
            goto L5b
        L4f:
            if (r9 == 0) goto L5a
            com.baidu.location.e.a r9 = com.baidu.location.e.a.a()
            boolean r9 = r9.a
            if (r9 == 0) goto L5a
            goto L46
        L5a:
            r0 = 0
        L5b:
            if (r0 == 0) goto L9a
            int r9 = r0.getLocType()
            r2 = 66
            if (r9 != r2) goto L9a
            java.lang.String r9 = com.baidu.location.h.s.e
            java.lang.String r2 = "all"
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto L77
            java.lang.String r9 = r0.getAddrStr()
            if (r9 != 0) goto L77
            r9 = r1
            goto L78
        L77:
            r9 = 1
        L78:
            boolean r2 = com.baidu.location.h.s.g
            if (r2 == 0) goto L83
            java.lang.String r2 = r0.getLocationDescribe()
            if (r2 != 0) goto L83
            r9 = r1
        L83:
            boolean r2 = com.baidu.location.h.s.i
            if (r2 == 0) goto L8e
            java.util.List r2 = r0.getPoiList()
            if (r2 != 0) goto L8e
            goto L8f
        L8e:
            r1 = r9
        L8f:
            if (r1 != 0) goto L93
            if (r10 == 0) goto L9a
        L93:
            com.baidu.location.b.c r9 = com.baidu.location.b.c.a()
            r9.a(r0)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.aa.a(boolean, boolean):void");
    }

    private boolean a(com.baidu.location.f.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (this.u == null) {
            return true;
        }
        return !aVar.a(r0);
    }

    private boolean a(com.baidu.location.f.a aVar, com.baidu.location.f.a aVar2) {
        if (aVar2 == aVar) {
            return false;
        }
        if (aVar2 == null || aVar == null) {
            return true;
        }
        return !aVar.a(aVar2);
    }

    private boolean a(com.baidu.location.f.a aVar, HashSet<String> hashSet) {
        com.baidu.location.f.a aVarF = com.baidu.location.f.h.a().f();
        this.b = aVarF;
        boolean zA = a(aVar, aVarF);
        if (com.baidu.location.h.s.aG == 0) {
            return zA;
        }
        boolean z = zA || com.baidu.location.f.h.a().a(aVar, this.b);
        HashSet<String> hashSetC = com.baidu.location.f.h.a().c(this.b);
        this.c = hashSetC;
        return z || a(hashSet, hashSetC);
    }

    private boolean a(com.baidu.location.f.p pVar) {
        com.baidu.location.f.p pVarU = com.baidu.location.f.h.a().u();
        this.a = pVarU;
        if (pVar == pVarU) {
            return false;
        }
        if (pVarU == null || pVar == null) {
            return true;
        }
        return !com.baidu.location.f.h.a().a(this.a, pVar, com.baidu.location.h.s.aA);
    }

    private boolean a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        if ((hashSet == null || hashSet.isEmpty()) && (hashSet2 == null || hashSet2.isEmpty())) {
            return false;
        }
        if (hashSet == null || hashSet.isEmpty() || hashSet2 == null || hashSet2.isEmpty()) {
            return true;
        }
        int size = hashSet.size();
        Iterator<String> it = hashSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (hashSet2.contains(it.next())) {
                i++;
            }
        }
        return ((float) i) < ((float) size) * com.baidu.location.h.s.aH;
    }
}
