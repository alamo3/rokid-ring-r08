package com.baidu.lbsapi.auth;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Hashtable e;
    public final /* synthetic */ LBSAuthManager f;

    public m(LBSAuthManager lBSAuthManager, int i, boolean z, String str, String str2, Hashtable hashtable) {
        this.f = lBSAuthManager;
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = hashtable;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a("status = " + this.a + "; forced = " + this.b + "checkAK = " + this.f.b(this.c));
        int i = this.a;
        if (i != 601 && !this.b && i != -1 && !this.f.b(this.c)) {
            if (602 == this.a) {
                b.a("authenticate wait ");
                if (LBSAuthManager.k != null) {
                    LBSAuthManager.k.b();
                }
            } else {
                b.a("authenticate else");
            }
            this.f.a((String) null, this.c);
            return;
        }
        b.a("authenticate sendAuthRequest");
        String[] strArrB = d.b(LBSAuthManager.f);
        if (strArrB == null || strArrB.length <= 1) {
            this.f.a(this.b, this.d, this.e, this.c, LBSAuthManager.g, LBSAuthManager.h, LBSAuthManager.i, LBSAuthManager.j);
            return;
        }
        b.a("authStrings.length:" + strArrB.length);
        b.a("more sha1 auth");
        this.f.a(this.b, this.d, (Hashtable<String, String>) this.e, strArrB, this.c, LBSAuthManager.g, LBSAuthManager.h, LBSAuthManager.i, LBSAuthManager.j);
    }
}
