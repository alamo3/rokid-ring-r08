package com.baidu.location.h;

import com.baidu.location.b.ae;

/* JADX INFO: loaded from: classes2.dex */
class j implements ae.a {
    final /* synthetic */ long a;
    final /* synthetic */ h b;

    public j(h hVar, long j) {
        this.b = hVar;
        this.a = j;
    }

    @Override // com.baidu.location.b.ae.a
    public void a(int i, String str) {
        h hVar = this.b;
        hVar.ej = null;
        hVar.a(false);
    }

    @Override // com.baidu.location.b.ae.a
    public void a(int i, String str, byte[] bArr) {
        h hVar;
        boolean z;
        if (i == 200) {
            this.b.es = System.currentTimeMillis() - this.a;
            hVar = this.b;
            hVar.ej = str;
            hVar.ek = bArr;
            z = true;
        } else {
            hVar = this.b;
            hVar.ej = null;
            z = false;
        }
        hVar.a(z);
    }
}
