package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.e;

/* JADX INFO: loaded from: classes2.dex */
class n implements e.a<String> {
    public final /* synthetic */ String a;
    public final /* synthetic */ LBSAuthManager b;

    public n(LBSAuthManager lBSAuthManager, String str) {
        this.b = lBSAuthManager;
        this.a = str;
    }

    @Override // com.baidu.lbsapi.auth.e.a
    public void a(String str) {
        this.b.a(str, this.a);
    }
}
