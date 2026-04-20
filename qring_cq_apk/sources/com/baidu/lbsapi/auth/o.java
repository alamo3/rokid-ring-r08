package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.g;

/* JADX INFO: loaded from: classes2.dex */
class o implements g.a<String> {
    public final /* synthetic */ String a;
    public final /* synthetic */ LBSAuthManager b;

    public o(LBSAuthManager lBSAuthManager, String str) {
        this.b = lBSAuthManager;
        this.a = str;
    }

    @Override // com.baidu.lbsapi.auth.g.a
    public void a(String str) {
        this.b.a(str, this.a);
    }
}
