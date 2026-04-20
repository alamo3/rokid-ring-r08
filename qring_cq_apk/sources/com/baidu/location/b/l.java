package com.baidu.location.b;

import com.baidu.location.b.k;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
class l implements Comparator<k.c> {
    final /* synthetic */ k a;

    public l(k kVar) {
        this.a = kVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(k.c cVar, k.c cVar2) {
        int i = cVar.b;
        int i2 = cVar2.b;
        if (i > i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }
}
